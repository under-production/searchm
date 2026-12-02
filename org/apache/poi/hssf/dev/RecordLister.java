/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.dev;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.RecordFactory;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

public class RecordLister {
    String file;

    public void run() throws IOException {
        FileInputStream fin = new FileInputStream(this.file);
        POIFSFileSystem poifs = new POIFSFileSystem(fin);
        DocumentInputStream din = poifs.createDocumentInputStream("Workbook");
        RecordInputStream rinp = new RecordInputStream(din);
        while (rinp.hasNextRecord()) {
            int sid = rinp.getNextSid();
            rinp.nextRecord();
            int size = rinp.available();
            Class<? extends Record> clz = RecordFactory.getRecordClass(sid);
            System.out.print(RecordLister.formatSID(sid) + " - " + RecordLister.formatSize(size) + " bytes");
            if (clz != null) {
                System.out.print("  \t");
                System.out.print(clz.getName().replace("org.apache.poi.hssf.record.", ""));
            }
            System.out.println();
            byte[] data2 = rinp.readRemainder();
            if (data2.length <= 0) continue;
            System.out.print("   ");
            System.out.println(RecordLister.formatData(data2));
        }
    }

    private static String formatSID(int sid) {
        int i;
        String hex = Integer.toHexString(sid);
        String dec = Integer.toString(sid);
        StringBuffer s = new StringBuffer();
        s.append("0x");
        for (i = hex.length(); i < 4; ++i) {
            s.append('0');
        }
        s.append(hex);
        s.append(" (");
        for (i = dec.length(); i < 4; ++i) {
            s.append('0');
        }
        s.append(dec);
        s.append(")");
        return s.toString();
    }

    private static String formatSize(int size) {
        int i;
        String hex = Integer.toHexString(size);
        String dec = Integer.toString(size);
        StringBuffer s = new StringBuffer();
        for (i = hex.length(); i < 3; ++i) {
            s.append('0');
        }
        s.append(hex);
        s.append(" (");
        for (i = dec.length(); i < 3; ++i) {
            s.append('0');
        }
        s.append(dec);
        s.append(")");
        return s.toString();
    }

    private static String formatData(byte[] data2) {
        if (data2 == null || data2.length == 0) {
            return "";
        }
        StringBuffer s = new StringBuffer();
        if (data2.length > 9) {
            s.append(RecordLister.byteToHex(data2[0]));
            s.append(' ');
            s.append(RecordLister.byteToHex(data2[1]));
            s.append(' ');
            s.append(RecordLister.byteToHex(data2[2]));
            s.append(' ');
            s.append(RecordLister.byteToHex(data2[3]));
            s.append(' ');
            s.append(" .... ");
            s.append(' ');
            s.append(RecordLister.byteToHex(data2[data2.length - 4]));
            s.append(' ');
            s.append(RecordLister.byteToHex(data2[data2.length - 3]));
            s.append(' ');
            s.append(RecordLister.byteToHex(data2[data2.length - 2]));
            s.append(' ');
            s.append(RecordLister.byteToHex(data2[data2.length - 1]));
        } else {
            for (int i = 0; i < data2.length; ++i) {
                s.append(RecordLister.byteToHex(data2[i]));
                s.append(' ');
            }
        }
        return s.toString();
    }

    private static String byteToHex(byte b) {
        int i = b;
        if (i < 0) {
            i += 256;
        }
        String s = Integer.toHexString(i);
        if (i < 16) {
            return "0" + s;
        }
        return s;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public static void main(String[] args) {
        if (args.length == 1 && !args[0].equals("--help")) {
            try {
                RecordLister viewer = new RecordLister();
                viewer.setFile(args[0]);
                viewer.run();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("RecordLister");
            System.out.println("Outputs the summary of the records in file order");
            System.out.println("usage: java org.apache.poi.hssf.dev.RecordLister filename");
        }
    }
}

