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
public final class BatchGetValuesByDataFilterRequest
extends GenericJson {
    @Key
    private List<DataFilter> dataFilters;
    @Key
    private String dateTimeRenderOption;
    @Key
    private String majorDimension;
    @Key
    private String valueRenderOption;

    public List<DataFilter> getDataFilters() {
        return this.dataFilters;
    }

    public BatchGetValuesByDataFilterRequest setDataFilters(List<DataFilter> list) {
        this.dataFilters = list;
        return this;
    }

    public String getDateTimeRenderOption() {
        return this.dateTimeRenderOption;
    }

    public BatchGetValuesByDataFilterRequest setDateTimeRenderOption(String string) {
        this.dateTimeRenderOption = string;
        return this;
    }

    public String getMajorDimension() {
        return this.majorDimension;
    }

    public BatchGetValuesByDataFilterRequest setMajorDimension(String string) {
        this.majorDimension = string;
        return this;
    }

    public String getValueRenderOption() {
        return this.valueRenderOption;
    }

    public BatchGetValuesByDataFilterRequest setValueRenderOption(String string) {
        this.valueRenderOption = string;
        return this;
    }

    @Override
    public BatchGetValuesByDataFilterRequest set(String string, Object object) {
        return (BatchGetValuesByDataFilterRequest)super.set(string, object);
    }

    @Override
    public BatchGetValuesByDataFilterRequest clone() {
        return (BatchGetValuesByDataFilterRequest)super.clone();
    }
}

