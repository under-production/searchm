/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartData;

public final class WaterfallChartDomain
extends GenericJson {
    @Key
    private ChartData data;
    @Key
    private Boolean reversed;

    public ChartData getData() {
        return this.data;
    }

    public WaterfallChartDomain setData(ChartData chartData) {
        this.data = chartData;
        return this;
    }

    public Boolean getReversed() {
        return this.reversed;
    }

    public WaterfallChartDomain setReversed(Boolean bl) {
        this.reversed = bl;
        return this;
    }

    public WaterfallChartDomain set(String string, Object object) {
        return (WaterfallChartDomain)super.set(string, object);
    }

    public WaterfallChartDomain clone() {
        return (WaterfallChartDomain)super.clone();
    }
}

