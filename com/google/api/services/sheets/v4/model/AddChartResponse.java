/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.EmbeddedChart;

public final class AddChartResponse
extends GenericJson {
    @Key
    private EmbeddedChart chart;

    public EmbeddedChart getChart() {
        return this.chart;
    }

    public AddChartResponse setChart(EmbeddedChart embeddedChart) {
        this.chart = embeddedChart;
        return this;
    }

    public AddChartResponse set(String string, Object object) {
        return (AddChartResponse)super.set(string, object);
    }

    public AddChartResponse clone() {
        return (AddChartResponse)super.clone();
    }
}

