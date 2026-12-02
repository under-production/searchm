/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.MatchedValueRange;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchGetValuesByDataFilterResponse
extends GenericJson {
    @Key
    private String spreadsheetId;
    @Key
    private List<MatchedValueRange> valueRanges;

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public BatchGetValuesByDataFilterResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public List<MatchedValueRange> getValueRanges() {
        return this.valueRanges;
    }

    public BatchGetValuesByDataFilterResponse setValueRanges(List<MatchedValueRange> list) {
        this.valueRanges = list;
        return this;
    }

    @Override
    public BatchGetValuesByDataFilterResponse set(String string, Object object) {
        return (BatchGetValuesByDataFilterResponse)super.set(string, object);
    }

    @Override
    public BatchGetValuesByDataFilterResponse clone() {
        return (BatchGetValuesByDataFilterResponse)super.clone();
    }
}

