/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Color;

public final class WaterfallChartColumnStyle
extends GenericJson {
    @Key
    private Color color;
    @Key
    private String label;

    public Color getColor() {
        return this.color;
    }

    public WaterfallChartColumnStyle setColor(Color color) {
        this.color = color;
        return this;
    }

    public String getLabel() {
        return this.label;
    }

    public WaterfallChartColumnStyle setLabel(String string) {
        this.label = string;
        return this;
    }

    public WaterfallChartColumnStyle set(String string, Object object) {
        return (WaterfallChartColumnStyle)super.set(string, object);
    }

    public WaterfallChartColumnStyle clone() {
        return (WaterfallChartColumnStyle)super.clone();
    }
}

