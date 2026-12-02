/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DataFilterValueRange;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchUpdateValuesByDataFilterRequest
extends GenericJson {
    @Key
    private List<DataFilterValueRange> data;
    @Key
    private Boolean includeValuesInResponse;
    @Key
    private String responseDateTimeRenderOption;
    @Key
    private String responseValueRenderOption;
    @Key
    private String valueInputOption;

    public List<DataFilterValueRange> getData() {
        return this.data;
    }

    public BatchUpdateValuesByDataFilterRequest setData(List<DataFilterValueRange> list) {
        this.data = list;
        return this;
    }

    public Boolean getIncludeValuesInResponse() {
        return this.includeValuesInResponse;
    }

    public BatchUpdateValuesByDataFilterRequest setIncludeValuesInResponse(Boolean bl) {
        this.includeValuesInResponse = bl;
        return this;
    }

    public String getResponseDateTimeRenderOption() {
        return this.responseDateTimeRenderOption;
    }

    public BatchUpdateValuesByDataFilterRequest setResponseDateTimeRenderOption(String string) {
        this.responseDateTimeRenderOption = string;
        return this;
    }

    public String getResponseValueRenderOption() {
        return this.responseValueRenderOption;
    }

    public BatchUpdateValuesByDataFilterRequest setResponseValueRenderOption(String string) {
        this.responseValueRenderOption = string;
        return this;
    }

    public String getValueInputOption() {
        return this.valueInputOption;
    }

    public BatchUpdateValuesByDataFilterRequest setValueInputOption(String string) {
        this.valueInputOption = string;
        return this;
    }

    @Override
    public BatchUpdateValuesByDataFilterRequest set(String string, Object object) {
        return (BatchUpdateValuesByDataFilterRequest)super.set(string, object);
    }

    @Override
    public BatchUpdateValuesByDataFilterRequest clone() {
        return (BatchUpdateValuesByDataFilterRequest)super.clone();
    }
}

