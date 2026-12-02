/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchClearValuesResponse
extends GenericJson {
    @Key
    private List<String> clearedRanges;
    @Key
    private String spreadsheetId;

    public List<String> getClearedRanges() {
        return this.clearedRanges;
    }

    public BatchClearValuesResponse setClearedRanges(List<String> list) {
        this.clearedRanges = list;
        return this;
    }

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public BatchClearValuesResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    @Override
    public BatchClearValuesResponse set(String string, Object object) {
        return (BatchClearValuesResponse)super.set(string, object);
    }

    @Override
    public BatchClearValuesResponse clone() {
        return (BatchClearValuesResponse)super.clone();
    }
}

