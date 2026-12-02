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
public final class PivotFilterCriteria
extends GenericJson {
    @Key
    private List<String> visibleValues;

    public List<String> getVisibleValues() {
        return this.visibleValues;
    }

    public PivotFilterCriteria setVisibleValues(List<String> list) {
        this.visibleValues = list;
        return this;
    }

    @Override
    public PivotFilterCriteria set(String string, Object object) {
        return (PivotFilterCriteria)super.set(string, object);
    }

    @Override
    public PivotFilterCriteria clone() {
        return (PivotFilterCriteria)super.clone();
    }
}

