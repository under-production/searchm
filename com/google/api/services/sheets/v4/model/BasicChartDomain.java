/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartData;

public final class BasicChartDomain
extends GenericJson {
    @Key
    private ChartData domain;
    @Key
    private Boolean reversed;

    public ChartData getDomain() {
        return this.domain;
    }

    public BasicChartDomain setDomain(ChartData chartData) {
        this.domain = chartData;
        return this;
    }

    public Boolean getReversed() {
        return this.reversed;
    }

    public BasicChartDomain setReversed(Boolean bl) {
        this.reversed = bl;
        return this;
    }

    public BasicChartDomain set(String string, Object object) {
        return (BasicChartDomain)super.set(string, object);
    }

    public BasicChartDomain clone() {
        return (BasicChartDomain)super.clone();
    }
}

