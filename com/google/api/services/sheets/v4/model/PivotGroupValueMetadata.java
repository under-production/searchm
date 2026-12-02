/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ExtendedValue;

public final class PivotGroupValueMetadata
extends GenericJson {
    @Key
    private Boolean collapsed;
    @Key
    private ExtendedValue value;

    public Boolean getCollapsed() {
        return this.collapsed;
    }

    public PivotGroupValueMetadata setCollapsed(Boolean bl) {
        this.collapsed = bl;
        return this;
    }

    public ExtendedValue getValue() {
        return this.value;
    }

    public PivotGroupValueMetadata setValue(ExtendedValue extendedValue) {
        this.value = extendedValue;
        return this;
    }

    public PivotGroupValueMetadata set(String string, Object object) {
        return (PivotGroupValueMetadata)super.set(string, object);
    }

    public PivotGroupValueMetadata clone() {
        return (PivotGroupValueMetadata)super.clone();
    }
}

