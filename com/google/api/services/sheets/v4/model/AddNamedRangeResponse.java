/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.NamedRange;

public final class AddNamedRangeResponse
extends GenericJson {
    @Key
    private NamedRange namedRange;

    public NamedRange getNamedRange() {
        return this.namedRange;
    }

    public AddNamedRangeResponse setNamedRange(NamedRange namedRange) {
        this.namedRange = namedRange;
        return this;
    }

    public AddNamedRangeResponse set(String string, Object object) {
        return (AddNamedRangeResponse)super.set(string, object);
    }

    public AddNamedRangeResponse clone() {
        return (AddNamedRangeResponse)super.clone();
    }
}

