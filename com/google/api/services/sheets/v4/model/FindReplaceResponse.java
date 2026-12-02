/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class FindReplaceResponse
extends GenericJson {
    @Key
    private Integer formulasChanged;
    @Key
    private Integer occurrencesChanged;
    @Key
    private Integer rowsChanged;
    @Key
    private Integer sheetsChanged;
    @Key
    private Integer valuesChanged;

    public Integer getFormulasChanged() {
        return this.formulasChanged;
    }

    public FindReplaceResponse setFormulasChanged(Integer n) {
        this.formulasChanged = n;
        return this;
    }

    public Integer getOccurrencesChanged() {
        return this.occurrencesChanged;
    }

    public FindReplaceResponse setOccurrencesChanged(Integer n) {
        this.occurrencesChanged = n;
        return this;
    }

    public Integer getRowsChanged() {
        return this.rowsChanged;
    }

    public FindReplaceResponse setRowsChanged(Integer n) {
        this.rowsChanged = n;
        return this;
    }

    public Integer getSheetsChanged() {
        return this.sheetsChanged;
    }

    public FindReplaceResponse setSheetsChanged(Integer n) {
        this.sheetsChanged = n;
        return this;
    }

    public Integer getValuesChanged() {
        return this.valuesChanged;
    }

    public FindReplaceResponse setValuesChanged(Integer n) {
        this.valuesChanged = n;
        return this;
    }

    public FindReplaceResponse set(String string, Object object) {
        return (FindReplaceResponse)super.set(string, object);
    }

    public FindReplaceResponse clone() {
        return (FindReplaceResponse)super.clone();
    }
}

