/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ProtectedRange;

public final class UpdateProtectedRangeRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private ProtectedRange protectedRange;

    public String getFields() {
        return this.fields;
    }

    public UpdateProtectedRangeRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public ProtectedRange getProtectedRange() {
        return this.protectedRange;
    }

    public UpdateProtectedRangeRequest setProtectedRange(ProtectedRange protectedRange) {
        this.protectedRange = protectedRange;
        return this;
    }

    public UpdateProtectedRangeRequest set(String string, Object object) {
        return (UpdateProtectedRangeRequest)super.set(string, object);
    }

    public UpdateProtectedRangeRequest clone() {
        return (UpdateProtectedRangeRequest)super.clone();
    }
}

