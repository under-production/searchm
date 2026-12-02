/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.UpdateValuesResponse;

public final class AppendValuesResponse
extends GenericJson {
    @Key
    private String spreadsheetId;
    @Key
    private String tableRange;
    @Key
    private UpdateValuesResponse updates;

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public AppendValuesResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public String getTableRange() {
        return this.tableRange;
    }

    public AppendValuesResponse setTableRange(String string) {
        this.tableRange = string;
        return this;
    }

    public UpdateValuesResponse getUpdates() {
        return this.updates;
    }

    public AppendValuesResponse setUpdates(UpdateValuesResponse updateValuesResponse) {
        this.updates = updateValuesResponse;
        return this;
    }

    public AppendValuesResponse set(String string, Object object) {
        return (AppendValuesResponse)super.set(string, object);
    }

    public AppendValuesResponse clone() {
        return (AppendValuesResponse)super.clone();
    }
}

