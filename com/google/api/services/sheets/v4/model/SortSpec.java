/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class SortSpec
extends GenericJson {
    @Key
    private Integer dimensionIndex;
    @Key
    private String sortOrder;

    public Integer getDimensionIndex() {
        return this.dimensionIndex;
    }

    public SortSpec setDimensionIndex(Integer n) {
        this.dimensionIndex = n;
        return this;
    }

    public String getSortOrder() {
        return this.sortOrder;
    }

    public SortSpec setSortOrder(String string) {
        this.sortOrder = string;
        return this;
    }

    public SortSpec set(String string, Object object) {
        return (SortSpec)super.set(string, object);
    }

    public SortSpec clone() {
        return (SortSpec)super.clone();
    }
}

