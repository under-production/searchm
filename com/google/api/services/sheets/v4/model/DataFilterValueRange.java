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
public final class DataFilterValueRange
extends GenericJson {
    @Key
    private DataFilter dataFilter;
    @Key
    private String majorDimension;
    @Key
    private List<List<Object>> values;

    public DataFilter getDataFilter() {
        return this.dataFilter;
    }

    public DataFilterValueRange setDataFilter(DataFilter dataFilter) {
        this.dataFilter = dataFilter;
        return this;
    }

    public String getMajorDimension() {
        return this.majorDimension;
    }

    public DataFilterValueRange setMajorDimension(String string) {
        this.majorDimension = string;
        return this;
    }

    public List<List<Object>> getValues() {
        return this.values;
    }

    public DataFilterValueRange setValues(List<List<Object>> list) {
        this.values = list;
        return this;
    }

    @Override
    public DataFilterValueRange set(String string, Object object) {
        return (DataFilterValueRange)super.set(string, object);
    }

    @Override
    public DataFilterValueRange clone() {
        return (DataFilterValueRange)super.clone();
    }
}

