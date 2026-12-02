/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.formula.functions;

import java.math.BigDecimal;
import java.math.RoundingMode;

final class MathX {
    private MathX() {
    }

    public static double round(double n, int p) {
        double retval = Double.isNaN(n) || Double.isInfinite(n) ? Double.NaN : BigDecimal.valueOf(n).setScale(p, RoundingMode.HALF_UP).doubleValue();
        return retval;
    }

    public static double roundUp(double n, int p) {
        double retval = Double.isNaN(n) || Double.isInfinite(n) ? Double.NaN : BigDecimal.valueOf(n).setScale(p, RoundingMode.UP).doubleValue();
        return retval;
    }

    public static double roundDown(double n, int p) {
        double retval = Double.isNaN(n) || Double.isInfinite(n) ? Double.NaN : BigDecimal.valueOf(n).setScale(p, RoundingMode.DOWN).doubleValue();
        return retval;
    }

    public static short sign(double d) {
        return (short)(d == 0.0 ? 0 : (d < 0.0 ? -1 : 1));
    }

    public static double average(double[] values2) {
        double ave = 0.0;
        double sum = 0.0;
        int iSize = values2.length;
        for (int i = 0; i < iSize; ++i) {
            sum += values2[i];
        }
        ave = sum / (double)values2.length;
        return ave;
    }

    public static double sum(double[] values2) {
        double sum = 0.0;
        int iSize = values2.length;
        for (int i = 0; i < iSize; ++i) {
            sum += values2[i];
        }
        return sum;
    }

    public static double sumsq(double[] values2) {
        double sumsq = 0.0;
        int iSize = values2.length;
        for (int i = 0; i < iSize; ++i) {
            sumsq += values2[i] * values2[i];
        }
        return sumsq;
    }

    public static double product(double[] values2) {
        double product = 0.0;
        if (values2 != null && values2.length > 0) {
            product = 1.0;
            int iSize = values2.length;
            for (int i = 0; i < iSize; ++i) {
                product *= values2[i];
            }
        }
        return product;
    }

    public static double min(double[] values2) {
        double min = Double.POSITIVE_INFINITY;
        int iSize = values2.length;
        for (int i = 0; i < iSize; ++i) {
            min = Math.min(min, values2[i]);
        }
        return min;
    }

    public static double max(double[] values2) {
        double max = Double.NEGATIVE_INFINITY;
        int iSize = values2.length;
        for (int i = 0; i < iSize; ++i) {
            max = Math.max(max, values2[i]);
        }
        return max;
    }

    public static double floor(double n, double s) {
        double f = n < 0.0 && s > 0.0 || n > 0.0 && s < 0.0 || s == 0.0 && n != 0.0 ? Double.NaN : (n == 0.0 || s == 0.0 ? 0.0 : Math.floor(n / s) * s);
        return f;
    }

    public static double ceiling(double n, double s) {
        double c = n < 0.0 && s > 0.0 || n > 0.0 && s < 0.0 ? Double.NaN : (n == 0.0 || s == 0.0 ? 0.0 : Math.ceil(n / s) * s);
        return c;
    }

    public static double factorial(int n) {
        double d = 1.0;
        if (n >= 0) {
            if (n <= 170) {
                for (int i = 1; i <= n; ++i) {
                    d *= (double)i;
                }
            } else {
                d = Double.POSITIVE_INFINITY;
            }
        } else {
            d = Double.NaN;
        }
        return d;
    }

    public static double mod(double n, double d) {
        double result = 0.0;
        result = d == 0.0 ? Double.NaN : (MathX.sign(n) == MathX.sign(d) ? n % d : (n % d + d) % d);
        return result;
    }

    public static double acosh(double d) {
        return Math.log(Math.sqrt(Math.pow(d, 2.0) - 1.0) + d);
    }

    public static double asinh(double d) {
        return Math.log(Math.sqrt(d * d + 1.0) + d);
    }

    public static double atanh(double d) {
        return Math.log((1.0 + d) / (1.0 - d)) / 2.0;
    }

    public static double cosh(double d) {
        double ePowX = Math.pow(Math.E, d);
        double ePowNegX = Math.pow(Math.E, -d);
        return (ePowX + ePowNegX) / 2.0;
    }

    public static double sinh(double d) {
        double ePowX = Math.pow(Math.E, d);
        double ePowNegX = Math.pow(Math.E, -d);
        return (ePowX - ePowNegX) / 2.0;
    }

    public static double tanh(double d) {
        double ePowX = Math.pow(Math.E, d);
        double ePowNegX = Math.pow(Math.E, -d);
        return (ePowX - ePowNegX) / (ePowX + ePowNegX);
    }

    public static double nChooseK(int n, int k) {
        double d = 1.0;
        if (n < 0 || k < 0 || n < k) {
            d = Double.NaN;
        } else {
            int maxnk;
            int minnk = Math.min(n - k, k);
            for (int i = maxnk = Math.max(n - k, k); i < n; ++i) {
                d *= (double)(i + 1);
            }
            d /= MathX.factorial(minnk);
        }
        return d;
    }
}

