/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class GridProperties
extends GenericJson {
    @Key
    private Integer columnCount;
    @Key
    private Integer frozenColumnCount;
    @Key
    private Integer frozenRowCount;
    @Key
    private Boolean hideGridlines;
    @Key
    private Integer rowCount;

    public Integer getColumnCount() {
        return this.columnCount;
    }

    public GridProperties setColumnCount(Integer n) {
        this.columnCount = n;
        return this;
    }

    public Integer getFrozenColumnCount() {
        return this.frozenColumnCount;
    }

    public GridProperties setFrozenColumnCount(Integer n) {
        this.frozenColumnCount = n;
        return this;
    }

    public Integer getFrozenRowCount() {
        return this.frozenRowCount;
    }

    public GridProperties setFrozenRowCount(Integer n) {
        this.frozenRowCount = n;
        return this;
    }

    public Boolean getHideGridlines() {
        return this.hideGridlines;
    }

    public GridProperties setHideGridlines(Boolean bl) {
        this.hideGridlines = bl;
        return this;
    }

    public Integer getRowCount() {
        return this.rowCount;
    }

    public GridProperties setRowCount(Integer n) {
        this.rowCount = n;
        return this;
    }

    public GridProperties set(String string, Object object) {
        return (GridProperties)super.set(string, object);
    }

    public GridProperties clone() {
        return (GridProperties)super.clone();
    }
}

