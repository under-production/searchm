/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartData;
import com.google.api.services.sheets.v4.model.Color;
import com.google.api.services.sheets.v4.model.LineStyle;

public final class BasicChartSeries
extends GenericJson {
    @Key
    private Color color;
    @Key
    private LineStyle lineStyle;
    @Key
    private ChartData series;
    @Key
    private String targetAxis;
    @Key
    private String type;

    public Color getColor() {
        return this.color;
    }

    public BasicChartSeries setColor(Color color) {
        this.color = color;
        return this;
    }

    public LineStyle getLineStyle() {
        return this.lineStyle;
    }

    public BasicChartSeries setLineStyle(LineStyle lineStyle) {
        this.lineStyle = lineStyle;
        return this;
    }

    public ChartData getSeries() {
        return this.series;
    }

    public BasicChartSeries setSeries(ChartData chartData) {
        this.series = chartData;
        return this;
    }

    public String getTargetAxis() {
        return this.targetAxis;
    }

    public BasicChartSeries setTargetAxis(String string) {
        this.targetAxis = string;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public BasicChartSeries setType(String string) {
        this.type = string;
        return this;
    }

    public BasicChartSeries set(String string, Object object) {
        return (BasicChartSeries)super.set(string, object);
    }

    public BasicChartSeries clone() {
        return (BasicChartSeries)super.clone();
    }
}

