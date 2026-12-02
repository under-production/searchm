/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;
import com.google.api.services.sheets.v4.model.SourceAndDestination;

public final class AutoFillRequest
extends GenericJson {
    @Key
    private GridRange range;
    @Key
    private SourceAndDestination sourceAndDestination;
    @Key
    private Boolean useAlternateSeries;

    public GridRange getRange() {
        return this.range;
    }

    public AutoFillRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public SourceAndDestination getSourceAndDestination() {
        return this.sourceAndDestination;
    }

    public AutoFillRequest setSourceAndDestination(SourceAndDestination sourceAndDestination) {
        this.sourceAndDestination = sourceAndDestination;
        return this;
    }

    public Boolean getUseAlternateSeries() {
        return this.useAlternateSeries;
    }

    public AutoFillRequest setUseAlternateSeries(Boolean bl) {
        this.useAlternateSeries = bl;
        return this;
    }

    public AutoFillRequest set(String string, Object object) {
        return (AutoFillRequest)super.set(string, object);
    }

    public AutoFillRequest clone() {
        return (AutoFillRequest)super.clone();
    }
}

