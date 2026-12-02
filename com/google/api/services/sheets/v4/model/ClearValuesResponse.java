/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class ClearValuesResponse
extends GenericJson {
    @Key
    private String clearedRange;
    @Key
    private String spreadsheetId;

    public String getClearedRange() {
        return this.clearedRange;
    }

    public ClearValuesResponse setClearedRange(String string) {
        this.clearedRange = string;
        return this;
    }

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public ClearValuesResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public ClearValuesResponse set(String string, Object object) {
        return (ClearValuesResponse)super.set(string, object);
    }

    public ClearValuesResponse clone() {
        return (ClearValuesResponse)super.clone();
    }
}

