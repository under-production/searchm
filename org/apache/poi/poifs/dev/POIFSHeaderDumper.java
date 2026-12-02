/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.dev;

import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.apache.poi.poifs.common.POIFSBigBlockSize;
import org.apache.poi.poifs.property.PropertyTable;
import org.apache.poi.poifs.storage.BlockAllocationTableReader;
import org.apache.poi.poifs.storage.BlockList;
import org.apache.poi.poifs.storage.HeaderBlock;
import org.apache.poi.poifs.storage.ListManagedBlock;
import org.apache.poi.poifs.storage.RawDataBlockList;
import org.apache.poi.poifs.storage.SmallBlockTableReader;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.IntList;

public class POIFSHeaderDumper {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("Must specify at least one file to view");
            System.exit(1);
        }
        for (int j = 0; j < args.length; ++j) {
            POIFSHeaderDumper.viewFile(args[j]);
        }
    }

    public static void viewFile(String filename) throws Exception {
        FileInputStream inp = new FileInputStream(filename);
        HeaderBlock header_block = new HeaderBlock(inp);
        POIFSHeaderDumper.displayHeader(header_block);
        POIFSBigBlockSize bigBlockSize = header_block.getBigBlockSize();
        RawDataBlockList data_blocks = new RawDataBlockList(inp, bigBlockSize);
        POIFSHeaderDumper.displayRawBlocksSummary(data_blocks);
        BlockAllocationTableReader batReader = new BlockAllocationTableReader(header_block.getBigBlockSize(), header_block.getBATCount(), header_block.getBATArray(), header_block.getXBATCount(), header_block.getXBATIndex(), data_blocks);
        POIFSHeaderDumper.displayBATReader(batReader);
        PropertyTable properties2 = new PropertyTable(header_block, data_blocks);
        BlockList sbat = SmallBlockTableReader.getSmallDocumentBlocks(bigBlockSize, data_blocks, properties2.getRoot(), header_block.getSBATStart());
    }

    public static void displayHeader(HeaderBlock header_block) throws Exception {
        System.out.println("Header Details:");
        System.out.println(" Block size: " + header_block.getBigBlockSize().getBigBlockSize());
        System.out.println(" BAT (FAT) header blocks: " + header_block.getBATArray().length);
        System.out.println(" BAT (FAT) block count: " + header_block.getBATCount());
        System.out.println(" XBAT (FAT) block count: " + header_block.getXBATCount());
        System.out.println(" XBAT (FAT) block 1 at: " + header_block.getXBATIndex());
        System.out.println(" SBAT (MiniFAT) block count: " + header_block.getSBATCount());
        System.out.println(" SBAT (MiniFAT) block 1 at: " + header_block.getSBATStart());
        System.out.println(" Property table at: " + header_block.getPropertyStart());
        System.out.println("");
    }

    public static void displayRawBlocksSummary(RawDataBlockList data_blocks) throws Exception {
        System.out.println("Raw Blocks Details:");
        System.out.println(" Number of blocks: " + data_blocks.blockCount());
        Method gbm = data_blocks.getClass().getSuperclass().getDeclaredMethod("get", Integer.TYPE);
        gbm.setAccessible(true);
        for (int i = 0; i < Math.min(16, data_blocks.blockCount()); ++i) {
            ListManagedBlock block = (ListManagedBlock)gbm.invoke(data_blocks, i);
            byte[] data2 = new byte[Math.min(48, block.getData().length)];
            System.arraycopy(block.getData(), 0, data2, 0, data2.length);
            System.out.println(" Block #" + i + ":");
            System.out.println(HexDump.dump(data2, 0L, 0));
        }
        System.out.println("");
    }

    public static void displayBATReader(BlockAllocationTableReader batReader) throws Exception {
        System.out.println("Sectors, as referenced from the FAT:");
        Field entriesF = batReader.getClass().getDeclaredField("_entries");
        entriesF.setAccessible(true);
        IntList entries = (IntList)entriesF.get(batReader);
        for (int i = 0; i < entries.size(); ++i) {
            int bn = entries.get(i);
            String bnS = Integer.toString(bn);
            if (bn == -2) {
                bnS = "End Of Chain";
            } else if (bn == -4) {
                bnS = "DI Fat Block";
            } else if (bn == -3) {
                bnS = "Normal Fat Block";
            } else if (bn == -1) {
                bnS = "Block Not Used (Free)";
            }
            System.out.println("  Block  # " + i + " -> " + bnS);
        }
        System.out.println("");
    }
}

