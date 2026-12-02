/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ValueRange;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchGetValuesResponse
extends GenericJson {
    @Key
    private String spreadsheetId;
    @Key
    private List<ValueRange> valueRanges;

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public BatchGetValuesResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public List<ValueRange> getValueRanges() {
        return this.valueRanges;
    }

    public BatchGetValuesResponse setValueRanges(List<ValueRange> list) {
        this.valueRanges = list;
        return this;
    }

    @Override
    public BatchGetValuesResponse set(String string, Object object) {
        return (BatchGetValuesResponse)super.set(string, object);
    }

    @Override
    public BatchGetValuesResponse clone() {
        return (BatchGetValuesResponse)super.clone();
    }
}

