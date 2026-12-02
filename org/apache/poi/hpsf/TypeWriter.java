/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.hpsf.ClassID;
import org.apache.poi.hpsf.IllegalPropertySetDataException;
import org.apache.poi.hpsf.Property;
import org.apache.poi.hpsf.UnsupportedVariantTypeException;
import org.apache.poi.hpsf.VariantSupport;
import org.apache.poi.util.LittleEndian;

public class TypeWriter {
    public static int writeToStream(OutputStream out, short n) throws IOException {
        LittleEndian.putShort(out, n);
        return 2;
    }

    public static int writeToStream(OutputStream out, int n) throws IOException {
        LittleEndian.putInt(n, out);
        return 4;
    }

    public static int writeToStream(OutputStream out, long n) throws IOException {
        LittleEndian.putLong(n, out);
        return 8;
    }

    public static void writeUShortToStream(OutputStream out, int n) throws IOException {
        int high = n & 0xFFFF0000;
        if (high != 0) {
            throw new IllegalPropertySetDataException("Value " + n + " cannot be represented by 2 bytes.");
        }
        LittleEndian.putUShort(n, out);
    }

    public static int writeUIntToStream(OutputStream out, long n) throws IOException {
        long high = n & 0xFFFFFFFF00000000L;
        if (high != 0L && high != -4294967296L) {
            throw new IllegalPropertySetDataException("Value " + n + " cannot be represented by 4 bytes.");
        }
        LittleEndian.putUInt(n, out);
        return 4;
    }

    public static int writeToStream(OutputStream out, ClassID n) throws IOException {
        byte[] b = new byte[16];
        n.write(b, 0);
        out.write(b, 0, b.length);
        return b.length;
    }

    public static void writeToStream(OutputStream out, Property[] properties2, int codepage) throws IOException, UnsupportedVariantTypeException {
        Property p;
        int i;
        if (properties2 == null) {
            return;
        }
        for (i = 0; i < properties2.length; ++i) {
            p = properties2[i];
            TypeWriter.writeUIntToStream(out, p.getID());
            TypeWriter.writeUIntToStream(out, p.getSize());
        }
        for (i = 0; i < properties2.length; ++i) {
            p = properties2[i];
            long type2 = p.getType();
            TypeWriter.writeUIntToStream(out, type2);
            VariantSupport.write(out, (int)type2, p.getValue(), codepage);
        }
    }

    public static int writeToStream(OutputStream out, double n) throws IOException {
        LittleEndian.putDouble(n, out);
        return 8;
    }
}

