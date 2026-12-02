/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ProtectedRange;

public final class AddProtectedRangeRequest
extends GenericJson {
    @Key
    private ProtectedRange protectedRange;

    public ProtectedRange getProtectedRange() {
        return this.protectedRange;
    }

    public AddProtectedRangeRequest setProtectedRange(ProtectedRange protectedRange) {
        this.protectedRange = protectedRange;
        return this;
    }

    public AddProtectedRangeRequest set(String string, Object object) {
        return (AddProtectedRangeRequest)super.set(string, object);
    }

    public AddProtectedRangeRequest clone() {
        return (AddProtectedRangeRequest)super.clone();
    }
}

