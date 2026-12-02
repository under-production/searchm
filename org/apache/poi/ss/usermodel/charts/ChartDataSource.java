/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel.charts;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface ChartDataSource<T> {
    public int getPointCount();

    public T getPointAt(int var1);

    public boolean isReference();

    public boolean isNumeric();

    public String getFormulaString();
}

