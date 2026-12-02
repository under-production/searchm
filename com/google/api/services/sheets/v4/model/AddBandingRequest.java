/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BandedRange;

public final class AddBandingRequest
extends GenericJson {
    @Key
    private BandedRange bandedRange;

    public BandedRange getBandedRange() {
        return this.bandedRange;
    }

    public AddBandingRequest setBandedRange(BandedRange bandedRange) {
        this.bandedRange = bandedRange;
        return this;
    }

    public AddBandingRequest set(String string, Object object) {
        return (AddBandingRequest)super.set(string, object);
    }

    public AddBandingRequest clone() {
        return (AddBandingRequest)super.clone();
    }
}

