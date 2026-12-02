/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel.charts;

import java.util.List;
import org.apache.poi.ss.usermodel.charts.ChartData;
import org.apache.poi.ss.usermodel.charts.ChartDataSource;
import org.apache.poi.ss.usermodel.charts.ScatterChartSerie;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface ScatterChartData
extends ChartData {
    public ScatterChartSerie addSerie(ChartDataSource<?> var1, ChartDataSource<? extends Number> var2);

    public List<? extends ScatterChartSerie> getSeries();
}

