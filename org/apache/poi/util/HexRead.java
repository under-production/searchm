/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class HexRead {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static byte[] readData(String filename) throws IOException {
        File file = new File(filename);
        FileInputStream stream = new FileInputStream(file);
        try {
            byte[] byArray = HexRead.readData((InputStream)stream, -1);
            return byArray;
        }
        finally {
            stream.close();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static byte[] readData(InputStream stream, String section) throws IOException {
        try {
            StringBuffer sectionText = new StringBuffer();
            boolean inSection = false;
            int c = stream.read();
            while (c != -1) {
                switch (c) {
                    case 91: {
                        inSection = true;
                        break;
                    }
                    case 10: 
                    case 13: {
                        inSection = false;
                        sectionText = new StringBuffer();
                        break;
                    }
                    case 93: {
                        inSection = false;
                        if (sectionText.toString().equals(section)) {
                            byte[] byArray = HexRead.readData(stream, 91);
                            return byArray;
                        }
                        sectionText = new StringBuffer();
                        break;
                    }
                    default: {
                        if (!inSection) break;
                        sectionText.append((char)c);
                    }
                }
                c = stream.read();
            }
        }
        finally {
            stream.close();
        }
        throw new IOException("Section '" + section + "' not found");
    }

    public static byte[] readData(String filename, String section) throws IOException {
        File file = new File(filename);
        FileInputStream stream = new FileInputStream(file);
        return HexRead.readData((InputStream)stream, section);
    }

    public static byte[] readData(InputStream stream, int eofChar) throws IOException {
        int characterCount = 0;
        byte b = 0;
        ArrayList<Byte> bytes = new ArrayList<Byte>();
        boolean done = false;
        while (!done) {
            int count = stream.read();
            int baseChar = 97;
            if (count == eofChar) break;
            switch (count) {
                case 35: {
                    HexRead.readToEOL(stream);
                    break;
                }
                case 48: 
                case 49: 
                case 50: 
                case 51: 
                case 52: 
                case 53: 
                case 54: 
                case 55: 
                case 56: 
                case 57: {
                    b = (byte)(b << 4);
                    b = (byte)(b + (byte)(count - 48));
                    if (++characterCount != 2) break;
                    bytes.add(b);
                    characterCount = 0;
                    b = 0;
                    break;
                }
                case 65: 
                case 66: 
                case 67: 
                case 68: 
                case 69: 
                case 70: {
                    baseChar = 65;
                }
                case 97: 
                case 98: 
                case 99: 
                case 100: 
                case 101: 
                case 102: {
                    b = (byte)(b << 4);
                    b = (byte)(b + (byte)(count + 10 - baseChar));
                    if (++characterCount != 2) break;
                    bytes.add(b);
                    characterCount = 0;
                    b = 0;
                    break;
                }
                case -1: {
                    done = true;
                    break;
                }
            }
        }
        Byte[] polished = bytes.toArray(new Byte[0]);
        byte[] rval = new byte[polished.length];
        for (int j = 0; j < polished.length; ++j) {
            rval[j] = polished[j];
        }
        return rval;
    }

    public static byte[] readFromString(String data2) {
        try {
            return HexRead.readData((InputStream)new ByteArrayInputStream(data2.getBytes()), -1);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void readToEOL(InputStream stream) throws IOException {
        int c = stream.read();
        while (c != -1 && c != 10 && c != 13) {
            c = stream.read();
        }
    }
}

