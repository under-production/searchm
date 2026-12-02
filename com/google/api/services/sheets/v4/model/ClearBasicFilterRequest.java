/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class ClearBasicFilterRequest
extends GenericJson {
    @Key
    private Integer sheetId;

    public Integer getSheetId() {
        return this.sheetId;
    }

    public ClearBasicFilterRequest setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public ClearBasicFilterRequest set(String string, Object object) {
        return (ClearBasicFilterRequest)super.set(string, object);
    }

    public ClearBasicFilterRequest clone() {
        return (ClearBasicFilterRequest)super.clone();
    }
}

