/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ConditionValue;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BooleanCondition
extends GenericJson {
    @Key
    private String type;
    @Key
    private List<ConditionValue> values;

    public String getType() {
        return this.type;
    }

    public BooleanCondition setType(String string) {
        this.type = string;
        return this;
    }

    public List<ConditionValue> getValues() {
        return this.values;
    }

    public BooleanCondition setValues(List<ConditionValue> list) {
        this.values = list;
        return this;
    }

    @Override
    public BooleanCondition set(String string, Object object) {
        return (BooleanCondition)super.set(string, object);
    }

    @Override
    public BooleanCondition clone() {
        return (BooleanCondition)super.clone();
    }
}

