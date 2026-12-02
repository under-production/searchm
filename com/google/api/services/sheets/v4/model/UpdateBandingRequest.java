/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BandedRange;

public final class UpdateBandingRequest
extends GenericJson {
    @Key
    private BandedRange bandedRange;
    @Key
    private String fields;

    public BandedRange getBandedRange() {
        return this.bandedRange;
    }

    public UpdateBandingRequest setBandedRange(BandedRange bandedRange) {
        this.bandedRange = bandedRange;
        return this;
    }

    public String getFields() {
        return this.fields;
    }

    public UpdateBandingRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public UpdateBandingRequest set(String string, Object object) {
        return (UpdateBandingRequest)super.set(string, object);
    }

    public UpdateBandingRequest clone() {
        return (UpdateBandingRequest)super.clone();
    }
}

