/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BandedRange;

public final class AddBandingResponse
extends GenericJson {
    @Key
    private BandedRange bandedRange;

    public BandedRange getBandedRange() {
        return this.bandedRange;
    }

    public AddBandingResponse setBandedRange(BandedRange bandedRange) {
        this.bandedRange = bandedRange;
        return this;
    }

    public AddBandingResponse set(String string, Object object) {
        return (AddBandingResponse)super.set(string, object);
    }

    public AddBandingResponse clone() {
        return (AddBandingResponse)super.clone();
    }
}

