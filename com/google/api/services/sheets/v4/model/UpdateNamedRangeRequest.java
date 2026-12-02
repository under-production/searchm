/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.NamedRange;

public final class UpdateNamedRangeRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private NamedRange namedRange;

    public String getFields() {
        return this.fields;
    }

    public UpdateNamedRangeRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public NamedRange getNamedRange() {
        return this.namedRange;
    }

    public UpdateNamedRangeRequest setNamedRange(NamedRange namedRange) {
        this.namedRange = namedRange;
        return this;
    }

    public UpdateNamedRangeRequest set(String string, Object object) {
        return (UpdateNamedRangeRequest)super.set(string, object);
    }

    public UpdateNamedRangeRequest clone() {
        return (UpdateNamedRangeRequest)super.clone();
    }
}

