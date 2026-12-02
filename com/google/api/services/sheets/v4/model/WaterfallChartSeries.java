/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartData;
import com.google.api.services.sheets.v4.model.WaterfallChartColumnStyle;
import com.google.api.services.sheets.v4.model.WaterfallChartCustomSubtotal;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class WaterfallChartSeries
extends GenericJson {
    @Key
    private List<WaterfallChartCustomSubtotal> customSubtotals;
    @Key
    private ChartData data;
    @Key
    private Boolean hideTrailingSubtotal;
    @Key
    private WaterfallChartColumnStyle negativeColumnsStyle;
    @Key
    private WaterfallChartColumnStyle positiveColumnsStyle;
    @Key
    private WaterfallChartColumnStyle subtotalColumnsStyle;

    public List<WaterfallChartCustomSubtotal> getCustomSubtotals() {
        return this.customSubtotals;
    }

    public WaterfallChartSeries setCustomSubtotals(List<WaterfallChartCustomSubtotal> list) {
        this.customSubtotals = list;
        return this;
    }

    public ChartData getData() {
        return this.data;
    }

    public WaterfallChartSeries setData(ChartData chartData) {
        this.data = chartData;
        return this;
    }

    public Boolean getHideTrailingSubtotal() {
        return this.hideTrailingSubtotal;
    }

    public WaterfallChartSeries setHideTrailingSubtotal(Boolean bl) {
        this.hideTrailingSubtotal = bl;
        return this;
    }

    public WaterfallChartColumnStyle getNegativeColumnsStyle() {
        return this.negativeColumnsStyle;
    }

    public WaterfallChartSeries setNegativeColumnsStyle(WaterfallChartColumnStyle waterfallChartColumnStyle) {
        this.negativeColumnsStyle = waterfallChartColumnStyle;
        return this;
    }

    public WaterfallChartColumnStyle getPositiveColumnsStyle() {
        return this.positiveColumnsStyle;
    }

    public WaterfallChartSeries setPositiveColumnsStyle(WaterfallChartColumnStyle waterfallChartColumnStyle) {
        this.positiveColumnsStyle = waterfallChartColumnStyle;
        return this;
    }

    public WaterfallChartColumnStyle getSubtotalColumnsStyle() {
        return this.subtotalColumnsStyle;
    }

    public WaterfallChartSeries setSubtotalColumnsStyle(WaterfallChartColumnStyle waterfallChartColumnStyle) {
        this.subtotalColumnsStyle = waterfallChartColumnStyle;
        return this;
    }

    @Override
    public WaterfallChartSeries set(String string, Object object) {
        return (WaterfallChartSeries)super.set(string, object);
    }

    @Override
    public WaterfallChartSeries clone() {
        return (WaterfallChartSeries)super.clone();
    }
}

