/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Color;

public final class TreemapChartColorScale
extends GenericJson {
    @Key
    private Color maxValueColor;
    @Key
    private Color midValueColor;
    @Key
    private Color minValueColor;
    @Key
    private Color noDataColor;

    public Color getMaxValueColor() {
        return this.maxValueColor;
    }

    public TreemapChartColorScale setMaxValueColor(Color color) {
        this.maxValueColor = color;
        return this;
    }

    public Color getMidValueColor() {
        return this.midValueColor;
    }

    public TreemapChartColorScale setMidValueColor(Color color) {
        this.midValueColor = color;
        return this;
    }

    public Color getMinValueColor() {
        return this.minValueColor;
    }

    public TreemapChartColorScale setMinValueColor(Color color) {
        this.minValueColor = color;
        return this;
    }

    public Color getNoDataColor() {
        return this.noDataColor;
    }

    public TreemapChartColorScale setNoDataColor(Color color) {
        this.noDataColor = color;
        return this;
    }

    public TreemapChartColorScale set(String string, Object object) {
        return (TreemapChartColorScale)super.set(string, object);
    }

    public TreemapChartColorScale clone() {
        return (TreemapChartColorScale)super.clone();
    }
}

