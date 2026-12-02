/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DeleteSheetRequest
extends GenericJson {
    @Key
    private Integer sheetId;

    public Integer getSheetId() {
        return this.sheetId;
    }

    public DeleteSheetRequest setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public DeleteSheetRequest set(String string, Object object) {
        return (DeleteSheetRequest)super.set(string, object);
    }

    public DeleteSheetRequest clone() {
        return (DeleteSheetRequest)super.clone();
    }
}

