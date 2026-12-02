/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

public final class PngUtils {
    private static final byte[] PNG_FILE_HEADER = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};

    private PngUtils() {
    }

    public static boolean matchesPngHeader(byte[] data2, int offset) {
        if (data2 == null || data2.length - offset < PNG_FILE_HEADER.length) {
            return false;
        }
        for (int i = 0; i < PNG_FILE_HEADER.length; ++i) {
            if (PNG_FILE_HEADER[i] == data2[i + offset]) continue;
            return false;
        }
        return true;
    }
}

