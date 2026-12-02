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
public final class BatchUpdateValuesRequest
extends GenericJson {
    @Key
    private List<ValueRange> data;
    @Key
    private Boolean includeValuesInResponse;
    @Key
    private String responseDateTimeRenderOption;
    @Key
    private String responseValueRenderOption;
    @Key
    private String valueInputOption;

    public List<ValueRange> getData() {
        return this.data;
    }

    public BatchUpdateValuesRequest setData(List<ValueRange> list) {
        this.data = list;
        return this;
    }

    public Boolean getIncludeValuesInResponse() {
        return this.includeValuesInResponse;
    }

    public BatchUpdateValuesRequest setIncludeValuesInResponse(Boolean bl) {
        this.includeValuesInResponse = bl;
        return this;
    }

    public String getResponseDateTimeRenderOption() {
        return this.responseDateTimeRenderOption;
    }

    public BatchUpdateValuesRequest setResponseDateTimeRenderOption(String string) {
        this.responseDateTimeRenderOption = string;
        return this;
    }

    public String getResponseValueRenderOption() {
        return this.responseValueRenderOption;
    }

    public BatchUpdateValuesRequest setResponseValueRenderOption(String string) {
        this.responseValueRenderOption = string;
        return this;
    }

    public String getValueInputOption() {
        return this.valueInputOption;
    }

    public BatchUpdateValuesRequest setValueInputOption(String string) {
        this.valueInputOption = string;
        return this;
    }

    @Override
    public BatchUpdateValuesRequest set(String string, Object object) {
        return (BatchUpdateValuesRequest)super.set(string, object);
    }

    @Override
    public BatchUpdateValuesRequest clone() {
        return (BatchUpdateValuesRequest)super.clone();
    }
}

