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
public final class ValueRange
extends GenericJson {
    @Key
    private String majorDimension;
    @Key
    private String range;
    @Key
    private List<List<Object>> values;

    public String getMajorDimension() {
        return this.majorDimension;
    }

    public ValueRange setMajorDimension(String string) {
        this.majorDimension = string;
        return this;
    }

    public String getRange() {
        return this.range;
    }

    public ValueRange setRange(String string) {
        this.range = string;
        return this;
    }

    public List<List<Object>> getValues() {
        return this.values;
    }

    public ValueRange setValues(List<List<Object>> list) {
        this.values = list;
        return this;
    }

    @Override
    public ValueRange set(String string, Object object) {
        return (ValueRange)super.set(string, object);
    }

    @Override
    public ValueRange clone() {
        return (ValueRange)super.clone();
    }
}

