/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.CandlestickData;
import com.google.api.services.sheets.v4.model.CandlestickDomain;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class CandlestickChartSpec
extends GenericJson {
    @Key
    private List<CandlestickData> data;
    @Key
    private CandlestickDomain domain;

    public List<CandlestickData> getData() {
        return this.data;
    }

    public CandlestickChartSpec setData(List<CandlestickData> list) {
        this.data = list;
        return this;
    }

    public CandlestickDomain getDomain() {
        return this.domain;
    }

    public CandlestickChartSpec setDomain(CandlestickDomain candlestickDomain) {
        this.domain = candlestickDomain;
        return this;
    }

    @Override
    public CandlestickChartSpec set(String string, Object object) {
        return (CandlestickChartSpec)super.set(string, object);
    }

    @Override
    public CandlestickChartSpec clone() {
        return (CandlestickChartSpec)super.clone();
    }
}

