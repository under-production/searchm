/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DuplicateSheetRequest
extends GenericJson {
    @Key
    private Integer insertSheetIndex;
    @Key
    private Integer newSheetId;
    @Key
    private String newSheetName;
    @Key
    private Integer sourceSheetId;

    public Integer getInsertSheetIndex() {
        return this.insertSheetIndex;
    }

    public DuplicateSheetRequest setInsertSheetIndex(Integer n) {
        this.insertSheetIndex = n;
        return this;
    }

    public Integer getNewSheetId() {
        return this.newSheetId;
    }

    public DuplicateSheetRequest setNewSheetId(Integer n) {
        this.newSheetId = n;
        return this;
    }

    public String getNewSheetName() {
        return this.newSheetName;
    }

    public DuplicateSheetRequest setNewSheetName(String string) {
        this.newSheetName = string;
        return this;
    }

    public Integer getSourceSheetId() {
        return this.sourceSheetId;
    }

    public DuplicateSheetRequest setSourceSheetId(Integer n) {
        this.sourceSheetId = n;
        return this;
    }

    public DuplicateSheetRequest set(String string, Object object) {
        return (DuplicateSheetRequest)super.set(string, object);
    }

    public DuplicateSheetRequest clone() {
        return (DuplicateSheetRequest)super.clone();
    }
}

