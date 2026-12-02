/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Response;
import com.google.api.services.sheets.v4.model.Spreadsheet;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchUpdateSpreadsheetResponse
extends GenericJson {
    @Key
    private List<Response> replies;
    @Key
    private String spreadsheetId;
    @Key
    private Spreadsheet updatedSpreadsheet;

    public List<Response> getReplies() {
        return this.replies;
    }

    public BatchUpdateSpreadsheetResponse setReplies(List<Response> list) {
        this.replies = list;
        return this;
    }

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public BatchUpdateSpreadsheetResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public Spreadsheet getUpdatedSpreadsheet() {
        return this.updatedSpreadsheet;
    }

    public BatchUpdateSpreadsheetResponse setUpdatedSpreadsheet(Spreadsheet spreadsheet) {
        this.updatedSpreadsheet = spreadsheet;
        return this;
    }

    @Override
    public BatchUpdateSpreadsheetResponse set(String string, Object object) {
        return (BatchUpdateSpreadsheetResponse)super.set(string, object);
    }

    @Override
    public BatchUpdateSpreadsheetResponse clone() {
        return (BatchUpdateSpreadsheetResponse)super.clone();
    }
}

