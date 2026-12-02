/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ChartSpec;

public final class UpdateChartSpecRequest
extends GenericJson {
    @Key
    private Integer chartId;
    @Key
    private ChartSpec spec;

    public Integer getChartId() {
        return this.chartId;
    }

    public UpdateChartSpecRequest setChartId(Integer n) {
        this.chartId = n;
        return this;
    }

    public ChartSpec getSpec() {
        return this.spec;
    }

    public UpdateChartSpecRequest setSpec(ChartSpec chartSpec) {
        this.spec = chartSpec;
        return this;
    }

    public UpdateChartSpecRequest set(String string, Object object) {
        return (UpdateChartSpecRequest)super.set(string, object);
    }

    public UpdateChartSpecRequest clone() {
        return (UpdateChartSpecRequest)super.clone();
    }
}

