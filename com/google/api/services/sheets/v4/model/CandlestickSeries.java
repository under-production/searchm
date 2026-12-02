/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartData;

public final class CandlestickSeries
extends GenericJson {
    @Key
    private ChartData data;

    public ChartData getData() {
        return this.data;
    }

    public CandlestickSeries setData(ChartData chartData) {
        this.data = chartData;
        return this;
    }

    public CandlestickSeries set(String string, Object object) {
        return (CandlestickSeries)super.set(string, object);
    }

    public CandlestickSeries clone() {
        return (CandlestickSeries)super.clone();
    }
}

