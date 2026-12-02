/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.LineStyle;
import com.google.api.services.sheets.v4.model.WaterfallChartDomain;
import com.google.api.services.sheets.v4.model.WaterfallChartSeries;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class WaterfallChartSpec
extends GenericJson {
    @Key
    private LineStyle connectorLineStyle;
    @Key
    private WaterfallChartDomain domain;
    @Key
    private Boolean firstValueIsTotal;
    @Key
    private Boolean hideConnectorLines;
    @Key
    private List<WaterfallChartSeries> series;
    @Key
    private String stackedType;

    public LineStyle getConnectorLineStyle() {
        return this.connectorLineStyle;
    }

    public WaterfallChartSpec setConnectorLineStyle(LineStyle lineStyle) {
        this.connectorLineStyle = lineStyle;
        return this;
    }

    public WaterfallChartDomain getDomain() {
        return this.domain;
    }

    public WaterfallChartSpec setDomain(WaterfallChartDomain waterfallChartDomain) {
        this.domain = waterfallChartDomain;
        return this;
    }

    public Boolean getFirstValueIsTotal() {
        return this.firstValueIsTotal;
    }

    public WaterfallChartSpec setFirstValueIsTotal(Boolean bl) {
        this.firstValueIsTotal = bl;
        return this;
    }

    public Boolean getHideConnectorLines() {
        return this.hideConnectorLines;
    }

    public WaterfallChartSpec setHideConnectorLines(Boolean bl) {
        this.hideConnectorLines = bl;
        return this;
    }

    public List<WaterfallChartSeries> getSeries() {
        return this.series;
    }

    public WaterfallChartSpec setSeries(List<WaterfallChartSeries> list) {
        this.series = list;
        return this;
    }

    public String getStackedType() {
        return this.stackedType;
    }

    public WaterfallChartSpec setStackedType(String string) {
        this.stackedType = string;
        return this;
    }

    @Override
    public WaterfallChartSpec set(String string, Object object) {
        return (WaterfallChartSpec)super.set(string, object);
    }

    @Override
    public WaterfallChartSpec clone() {
        return (WaterfallChartSpec)super.clone();
    }

    static {
        Data.nullOf(WaterfallChartSeries.class);
    }
}

