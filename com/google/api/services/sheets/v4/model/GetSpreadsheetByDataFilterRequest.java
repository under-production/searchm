/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DataFilter;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class GetSpreadsheetByDataFilterRequest
extends GenericJson {
    @Key
    private List<DataFilter> dataFilters;
    @Key
    private Boolean includeGridData;

    public List<DataFilter> getDataFilters() {
        return this.dataFilters;
    }

    public GetSpreadsheetByDataFilterRequest setDataFilters(List<DataFilter> list) {
        this.dataFilters = list;
        return this;
    }

    public Boolean getIncludeGridData() {
        return this.includeGridData;
    }

    public GetSpreadsheetByDataFilterRequest setIncludeGridData(Boolean bl) {
        this.includeGridData = bl;
        return this;
    }

    @Override
    public GetSpreadsheetByDataFilterRequest set(String string, Object object) {
        return (GetSpreadsheetByDataFilterRequest)super.set(string, object);
    }

    @Override
    public GetSpreadsheetByDataFilterRequest clone() {
        return (GetSpreadsheetByDataFilterRequest)super.clone();
    }
}

