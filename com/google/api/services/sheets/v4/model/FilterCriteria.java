/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BooleanCondition;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class FilterCriteria
extends GenericJson {
    @Key
    private BooleanCondition condition;
    @Key
    private List<String> hiddenValues;

    public BooleanCondition getCondition() {
        return this.condition;
    }

    public FilterCriteria setCondition(BooleanCondition booleanCondition) {
        this.condition = booleanCondition;
        return this;
    }

    public List<String> getHiddenValues() {
        return this.hiddenValues;
    }

    public FilterCriteria setHiddenValues(List<String> list) {
        this.hiddenValues = list;
        return this;
    }

    @Override
    public FilterCriteria set(String string, Object object) {
        return (FilterCriteria)super.set(string, object);
    }

    @Override
    public FilterCriteria clone() {
        return (FilterCriteria)super.clone();
    }
}

