/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

public class Units {
    public static final int EMU_PER_PIXEL = 9525;
    public static final int EMU_PER_POINT = 12700;

    public static int toEMU(double value) {
        return (int)Math.round(12700.0 * value);
    }

    public static double toPoints(long emu) {
        return (double)emu / 12700.0;
    }
}

