/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DeleteBandingRequest
extends GenericJson {
    @Key
    private Integer bandedRangeId;

    public Integer getBandedRangeId() {
        return this.bandedRangeId;
    }

    public DeleteBandingRequest setBandedRangeId(Integer n) {
        this.bandedRangeId = n;
        return this;
    }

    public DeleteBandingRequest set(String string, Object object) {
        return (DeleteBandingRequest)super.set(string, object);
    }

    public DeleteBandingRequest clone() {
        return (DeleteBandingRequest)super.clone();
    }
}

