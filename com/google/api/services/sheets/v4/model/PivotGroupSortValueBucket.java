/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ExtendedValue;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class PivotGroupSortValueBucket
extends GenericJson {
    @Key
    private List<ExtendedValue> buckets;
    @Key
    private Integer valuesIndex;

    public List<ExtendedValue> getBuckets() {
        return this.buckets;
    }

    public PivotGroupSortValueBucket setBuckets(List<ExtendedValue> list) {
        this.buckets = list;
        return this;
    }

    public Integer getValuesIndex() {
        return this.valuesIndex;
    }

    public PivotGroupSortValueBucket setValuesIndex(Integer n) {
        this.valuesIndex = n;
        return this;
    }

    @Override
    public PivotGroupSortValueBucket set(String string, Object object) {
        return (PivotGroupSortValueBucket)super.set(string, object);
    }

    @Override
    public PivotGroupSortValueBucket clone() {
        return (PivotGroupSortValueBucket)super.clone();
    }
}

