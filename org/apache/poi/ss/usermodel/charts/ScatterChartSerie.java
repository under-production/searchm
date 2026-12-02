/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel.charts;

import org.apache.poi.ss.usermodel.charts.ChartDataSource;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface ScatterChartSerie {
    public ChartDataSource<?> getXValues();

    public ChartDataSource<? extends Number> getYValues();
}

