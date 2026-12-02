/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.functions.NumericFunction;

public final class Odd
extends NumericFunction.OneArg {
    private static final long PARITY_MASK = -2L;

    protected double evaluate(double d) {
        if (d == 0.0) {
            return 1.0;
        }
        if (d > 0.0) {
            return Odd.calcOdd(d);
        }
        return -Odd.calcOdd(-d);
    }

    private static long calcOdd(double d) {
        double dpm1 = d + 1.0;
        long x = (long)dpm1 & 0xFFFFFFFFFFFFFFFEL;
        if ((double)x == dpm1) {
            return x - 1L;
        }
        return x + 1L;
    }
}

