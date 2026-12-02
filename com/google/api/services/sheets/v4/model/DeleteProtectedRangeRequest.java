/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DeleteProtectedRangeRequest
extends GenericJson {
    @Key
    private Integer protectedRangeId;

    public Integer getProtectedRangeId() {
        return this.protectedRangeId;
    }

    public DeleteProtectedRangeRequest setProtectedRangeId(Integer n) {
        this.protectedRangeId = n;
        return this;
    }

    public DeleteProtectedRangeRequest set(String string, Object object) {
        return (DeleteProtectedRangeRequest)super.set(string, object);
    }

    public DeleteProtectedRangeRequest clone() {
        return (DeleteProtectedRangeRequest)super.clone();
    }
}

