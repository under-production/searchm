/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartData;

public final class CandlestickDomain
extends GenericJson {
    @Key
    private ChartData data;
    @Key
    private Boolean reversed;

    public ChartData getData() {
        return this.data;
    }

    public CandlestickDomain setData(ChartData chartData) {
        this.data = chartData;
        return this;
    }

    public Boolean getReversed() {
        return this.reversed;
    }

    public CandlestickDomain setReversed(Boolean bl) {
        this.reversed = bl;
        return this;
    }

    public CandlestickDomain set(String string, Object object) {
        return (CandlestickDomain)super.set(string, object);
    }

    public CandlestickDomain clone() {
        return (CandlestickDomain)super.clone();
    }
}

