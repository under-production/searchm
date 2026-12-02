/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xssf.util;

public class NumericRanges {
    public static int NO_OVERLAPS = -1;
    public static int OVERLAPS_1_MINOR = 0;
    public static int OVERLAPS_2_MINOR = 1;
    public static int OVERLAPS_1_WRAPS = 2;
    public static int OVERLAPS_2_WRAPS = 3;

    public static long[] getOverlappingRange(long[] range1, long[] range2) {
        int overlappingType = NumericRanges.getOverlappingType(range1, range2);
        if (overlappingType == OVERLAPS_1_MINOR) {
            return new long[]{range2[0], range1[1]};
        }
        if (overlappingType == OVERLAPS_2_MINOR) {
            return new long[]{range1[0], range2[1]};
        }
        if (overlappingType == OVERLAPS_2_WRAPS) {
            return range1;
        }
        if (overlappingType == OVERLAPS_1_WRAPS) {
            return range2;
        }
        return new long[]{-1L, -1L};
    }

    public static int getOverlappingType(long[] range1, long[] range2) {
        long min1 = range1[0];
        long max1 = range1[1];
        long min2 = range2[0];
        long max2 = range2[1];
        if (min1 >= min2 && max1 <= max2) {
            return OVERLAPS_2_WRAPS;
        }
        if (min2 >= min1 && max2 <= max1) {
            return OVERLAPS_1_WRAPS;
        }
        if (min2 >= min1 && min2 <= max1 && max2 >= max1) {
            return OVERLAPS_1_MINOR;
        }
        if (min1 >= min2 && min1 <= max2 && max1 >= max2) {
            return OVERLAPS_2_MINOR;
        }
        return NO_OVERLAPS;
    }
}

