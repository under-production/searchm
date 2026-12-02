/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.NamedRange;

public final class AddNamedRangeRequest
extends GenericJson {
    @Key
    private NamedRange namedRange;

    public NamedRange getNamedRange() {
        return this.namedRange;
    }

    public AddNamedRangeRequest setNamedRange(NamedRange namedRange) {
        this.namedRange = namedRange;
        return this;
    }

    public AddNamedRangeRequest set(String string, Object object) {
        return (AddNamedRangeRequest)super.set(string, object);
    }

    public AddNamedRangeRequest clone() {
        return (AddNamedRangeRequest)super.clone();
    }
}

