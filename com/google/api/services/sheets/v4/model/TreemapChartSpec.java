/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartData;
import com.google.api.services.sheets.v4.model.Color;
import com.google.api.services.sheets.v4.model.TextFormat;
import com.google.api.services.sheets.v4.model.TreemapChartColorScale;

public final class TreemapChartSpec
extends GenericJson {
    @Key
    private ChartData colorData;
    @Key
    private TreemapChartColorScale colorScale;
    @Key
    private Color headerColor;
    @Key
    private Boolean hideTooltips;
    @Key
    private Integer hintedLevels;
    @Key
    private ChartData labels;
    @Key
    private Integer levels;
    @Key
    private Double maxValue;
    @Key
    private Double minValue;
    @Key
    private ChartData parentLabels;
    @Key
    private ChartData sizeData;
    @Key
    private TextFormat textFormat;

    public ChartData getColorData() {
        return this.colorData;
    }

    public TreemapChartSpec setColorData(ChartData chartData) {
        this.colorData = chartData;
        return this;
    }

    public TreemapChartColorScale getColorScale() {
        return this.colorScale;
    }

    public TreemapChartSpec setColorScale(TreemapChartColorScale treemapChartColorScale) {
        this.colorScale = treemapChartColorScale;
        return this;
    }

    public Color getHeaderColor() {
        return this.headerColor;
    }

    public TreemapChartSpec setHeaderColor(Color color) {
        this.headerColor = color;
        return this;
    }

    public Boolean getHideTooltips() {
        return this.hideTooltips;
    }

    public TreemapChartSpec setHideTooltips(Boolean bl) {
        this.hideTooltips = bl;
        return this;
    }

    public Integer getHintedLevels() {
        return this.hintedLevels;
    }

    public TreemapChartSpec setHintedLevels(Integer n) {
        this.hintedLevels = n;
        return this;
    }

    public ChartData getLabels() {
        return this.labels;
    }

    public TreemapChartSpec setLabels(ChartData chartData) {
        this.labels = chartData;
        return this;
    }

    public Integer getLevels() {
        return this.levels;
    }

    public TreemapChartSpec setLevels(Integer n) {
        this.levels = n;
        return this;
    }

    public Double getMaxValue() {
        return this.maxValue;
    }

    public TreemapChartSpec setMaxValue(Double d) {
        this.maxValue = d;
        return this;
    }

    public Double getMinValue() {
        return this.minValue;
    }

    public TreemapChartSpec setMinValue(Double d) {
        this.minValue = d;
        return this;
    }

    public ChartData getParentLabels() {
        return this.parentLabels;
    }

    public TreemapChartSpec setParentLabels(ChartData chartData) {
        this.parentLabels = chartData;
        return this;
    }

    public ChartData getSizeData() {
        return this.sizeData;
    }

    public TreemapChartSpec setSizeData(ChartData chartData) {
        this.sizeData = chartData;
        return this;
    }

    public TextFormat getTextFormat() {
        return this.textFormat;
    }

    public TreemapChartSpec setTextFormat(TextFormat textFormat) {
        this.textFormat = textFormat;
        return this;
    }

    public TreemapChartSpec set(String string, Object object) {
        return (TreemapChartSpec)super.set(string, object);
    }

    public TreemapChartSpec clone() {
        return (TreemapChartSpec)super.clone();
    }
}

