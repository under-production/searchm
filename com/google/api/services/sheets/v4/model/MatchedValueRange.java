/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DataFilter;
import com.google.api.services.sheets.v4.model.ValueRange;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class MatchedValueRange
extends GenericJson {
    @Key
    private List<DataFilter> dataFilters;
    @Key
    private ValueRange valueRange;

    public List<DataFilter> getDataFilters() {
        return this.dataFilters;
    }

    public MatchedValueRange setDataFilters(List<DataFilter> list) {
        this.dataFilters = list;
        return this;
    }

    public ValueRange getValueRange() {
        return this.valueRange;
    }

    public MatchedValueRange setValueRange(ValueRange valueRange) {
        this.valueRange = valueRange;
        return this;
    }

    @Override
    public MatchedValueRange set(String string, Object object) {
        return (MatchedValueRange)super.set(string, object);
    }

    @Override
    public MatchedValueRange clone() {
        return (MatchedValueRange)super.clone();
    }
}

