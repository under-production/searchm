/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Request;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchUpdateSpreadsheetRequest
extends GenericJson {
    @Key
    private Boolean includeSpreadsheetInResponse;
    @Key
    private List<Request> requests;
    @Key
    private Boolean responseIncludeGridData;
    @Key
    private List<String> responseRanges;

    public Boolean getIncludeSpreadsheetInResponse() {
        return this.includeSpreadsheetInResponse;
    }

    public BatchUpdateSpreadsheetRequest setIncludeSpreadsheetInResponse(Boolean bl) {
        this.includeSpreadsheetInResponse = bl;
        return this;
    }

    public List<Request> getRequests() {
        return this.requests;
    }

    public BatchUpdateSpreadsheetRequest setRequests(List<Request> list) {
        this.requests = list;
        return this;
    }

    public Boolean getResponseIncludeGridData() {
        return this.responseIncludeGridData;
    }

    public BatchUpdateSpreadsheetRequest setResponseIncludeGridData(Boolean bl) {
        this.responseIncludeGridData = bl;
        return this;
    }

    public List<String> getResponseRanges() {
        return this.responseRanges;
    }

    public BatchUpdateSpreadsheetRequest setResponseRanges(List<String> list) {
        this.responseRanges = list;
        return this;
    }

    @Override
    public BatchUpdateSpreadsheetRequest set(String string, Object object) {
        return (BatchUpdateSpreadsheetRequest)super.set(string, object);
    }

    @Override
    public BatchUpdateSpreadsheetRequest clone() {
        return (BatchUpdateSpreadsheetRequest)super.clone();
    }

    static {
        Data.nullOf(Request.class);
    }
}

