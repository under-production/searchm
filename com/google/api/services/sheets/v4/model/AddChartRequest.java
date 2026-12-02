/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.EmbeddedChart;

public final class AddChartRequest
extends GenericJson {
    @Key
    private EmbeddedChart chart;

    public EmbeddedChart getChart() {
        return this.chart;
    }

    public AddChartRequest setChart(EmbeddedChart embeddedChart) {
        this.chart = embeddedChart;
        return this;
    }

    public AddChartRequest set(String string, Object object) {
        return (AddChartRequest)super.set(string, object);
    }

    public AddChartRequest clone() {
        return (AddChartRequest)super.clone();
    }
}

