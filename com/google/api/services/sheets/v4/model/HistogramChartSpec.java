/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.HistogramSeries;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class HistogramChartSpec
extends GenericJson {
    @Key
    private Double bucketSize;
    @Key
    private String legendPosition;
    @Key
    private Double outlierPercentile;
    @Key
    private List<HistogramSeries> series;
    @Key
    private Boolean showItemDividers;

    public Double getBucketSize() {
        return this.bucketSize;
    }

    public HistogramChartSpec setBucketSize(Double d) {
        this.bucketSize = d;
        return this;
    }

    public String getLegendPosition() {
        return this.legendPosition;
    }

    public HistogramChartSpec setLegendPosition(String string) {
        this.legendPosition = string;
        return this;
    }

    public Double getOutlierPercentile() {
        return this.outlierPercentile;
    }

    public HistogramChartSpec setOutlierPercentile(Double d) {
        this.outlierPercentile = d;
        return this;
    }

    public List<HistogramSeries> getSeries() {
        return this.series;
    }

    public HistogramChartSpec setSeries(List<HistogramSeries> list) {
        this.series = list;
        return this;
    }

    public Boolean getShowItemDividers() {
        return this.showItemDividers;
    }

    public HistogramChartSpec setShowItemDividers(Boolean bl) {
        this.showItemDividers = bl;
        return this;
    }

    @Override
    public HistogramChartSpec set(String string, Object object) {
        return (HistogramChartSpec)super.set(string, object);
    }

    @Override
    public HistogramChartSpec clone() {
        return (HistogramChartSpec)super.clone();
    }
}

