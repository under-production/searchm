/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.storage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.poi.poifs.common.POIFSBigBlockSize;
import org.apache.poi.poifs.storage.BlockWritable;
import org.apache.poi.poifs.storage.DataInputBlock;
import org.apache.poi.poifs.storage.ListManagedBlock;

public final class SmallDocumentBlock
implements BlockWritable,
ListManagedBlock {
    private static final int BLOCK_SHIFT = 6;
    private byte[] _data;
    private static final byte _default_fill = -1;
    private static final int _block_size = 64;
    private static final int BLOCK_MASK = 63;
    private final int _blocks_per_big_block;
    private final POIFSBigBlockSize _bigBlockSize;

    private SmallDocumentBlock(POIFSBigBlockSize bigBlockSize, byte[] data2, int index) {
        this(bigBlockSize);
        System.arraycopy(data2, index * 64, this._data, 0, 64);
    }

    private SmallDocumentBlock(POIFSBigBlockSize bigBlockSize) {
        this._bigBlockSize = bigBlockSize;
        this._blocks_per_big_block = SmallDocumentBlock.getBlocksPerBigBlock(bigBlockSize);
        this._data = new byte[64];
    }

    private static int getBlocksPerBigBlock(POIFSBigBlockSize bigBlockSize) {
        return bigBlockSize.getBigBlockSize() / 64;
    }

    public static SmallDocumentBlock[] convert(POIFSBigBlockSize bigBlockSize, byte[] array, int size) {
        SmallDocumentBlock[] rval = new SmallDocumentBlock[(size + 64 - 1) / 64];
        int offset = 0;
        for (int k = 0; k < rval.length; ++k) {
            rval[k] = new SmallDocumentBlock(bigBlockSize);
            if (offset < array.length) {
                int length = Math.min(64, array.length - offset);
                System.arraycopy(array, offset, rval[k]._data, 0, length);
                if (length != 64) {
                    Arrays.fill(rval[k]._data, length, 64, (byte)-1);
                }
            } else {
                Arrays.fill(rval[k]._data, (byte)-1);
            }
            offset += 64;
        }
        return rval;
    }

    public static int fill(POIFSBigBlockSize bigBlockSize, List blocks) {
        int count;
        int _blocks_per_big_block = SmallDocumentBlock.getBlocksPerBigBlock(bigBlockSize);
        int big_block_count = (count + _blocks_per_big_block - 1) / _blocks_per_big_block;
        int full_count = big_block_count * _blocks_per_big_block;
        for (count = blocks.size(); count < full_count; ++count) {
            blocks.add(SmallDocumentBlock.makeEmptySmallDocumentBlock(bigBlockSize));
        }
        return big_block_count;
    }

    public static SmallDocumentBlock[] convert(POIFSBigBlockSize bigBlockSize, BlockWritable[] store, int size) throws IOException, ArrayIndexOutOfBoundsException {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        for (int j = 0; j < store.length; ++j) {
            store[j].writeBlocks(stream);
        }
        byte[] data2 = stream.toByteArray();
        SmallDocumentBlock[] rval = new SmallDocumentBlock[SmallDocumentBlock.convertToBlockCount(size)];
        for (int index = 0; index < rval.length; ++index) {
            rval[index] = new SmallDocumentBlock(bigBlockSize, data2, index);
        }
        return rval;
    }

    public static List extract(POIFSBigBlockSize bigBlockSize, ListManagedBlock[] blocks) throws IOException {
        int _blocks_per_big_block = SmallDocumentBlock.getBlocksPerBigBlock(bigBlockSize);
        ArrayList<SmallDocumentBlock> sdbs = new ArrayList<SmallDocumentBlock>();
        for (int j = 0; j < blocks.length; ++j) {
            byte[] data2 = blocks[j].getData();
            for (int k = 0; k < _blocks_per_big_block; ++k) {
                sdbs.add(new SmallDocumentBlock(bigBlockSize, data2, k));
            }
        }
        return sdbs;
    }

    public static DataInputBlock getDataInputBlock(SmallDocumentBlock[] blocks, int offset) {
        int firstBlockIndex = offset >> 6;
        int firstBlockOffset = offset & 0x3F;
        return new DataInputBlock(blocks[firstBlockIndex]._data, firstBlockOffset);
    }

    public static int calcSize(int size) {
        return size * 64;
    }

    private static SmallDocumentBlock makeEmptySmallDocumentBlock(POIFSBigBlockSize bigBlockSize) {
        SmallDocumentBlock block = new SmallDocumentBlock(bigBlockSize);
        Arrays.fill(block._data, (byte)-1);
        return block;
    }

    private static int convertToBlockCount(int size) {
        return (size + 64 - 1) / 64;
    }

    public void writeBlocks(OutputStream stream) throws IOException {
        stream.write(this._data);
    }

    public byte[] getData() {
        return this._data;
    }

    public POIFSBigBlockSize getBigBlockSize() {
        return this._bigBlockSize;
    }
}

