/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class WaterfallChartCustomSubtotal
extends GenericJson {
    @Key
    private Boolean dataIsSubtotal;
    @Key
    private String label;
    @Key
    private Integer subtotalIndex;

    public Boolean getDataIsSubtotal() {
        return this.dataIsSubtotal;
    }

    public WaterfallChartCustomSubtotal setDataIsSubtotal(Boolean bl) {
        this.dataIsSubtotal = bl;
        return this;
    }

    public String getLabel() {
        return this.label;
    }

    public WaterfallChartCustomSubtotal setLabel(String string) {
        this.label = string;
        return this;
    }

    public Integer getSubtotalIndex() {
        return this.subtotalIndex;
    }

    public WaterfallChartCustomSubtotal setSubtotalIndex(Integer n) {
        this.subtotalIndex = n;
        return this;
    }

    public WaterfallChartCustomSubtotal set(String string, Object object) {
        return (WaterfallChartCustomSubtotal)super.set(string, object);
    }

    public WaterfallChartCustomSubtotal clone() {
        return (WaterfallChartCustomSubtotal)super.clone();
    }
}

