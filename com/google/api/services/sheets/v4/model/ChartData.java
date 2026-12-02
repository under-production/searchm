/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartSourceRange;

public final class ChartData
extends GenericJson {
    @Key
    private ChartSourceRange sourceRange;

    public ChartSourceRange getSourceRange() {
        return this.sourceRange;
    }

    public ChartData setSourceRange(ChartSourceRange chartSourceRange) {
        this.sourceRange = chartSourceRange;
        return this;
    }

    public ChartData set(String string, Object object) {
        return (ChartData)super.set(string, object);
    }

    public ChartData clone() {
        return (ChartData)super.clone();
    }
}

