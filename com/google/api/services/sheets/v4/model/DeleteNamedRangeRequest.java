/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DeleteNamedRangeRequest
extends GenericJson {
    @Key
    private String namedRangeId;

    public String getNamedRangeId() {
        return this.namedRangeId;
    }

    public DeleteNamedRangeRequest setNamedRangeId(String string) {
        this.namedRangeId = string;
        return this;
    }

    public DeleteNamedRangeRequest set(String string, Object object) {
        return (DeleteNamedRangeRequest)super.set(string, object);
    }

    public DeleteNamedRangeRequest clone() {
        return (DeleteNamedRangeRequest)super.clone();
    }
}

