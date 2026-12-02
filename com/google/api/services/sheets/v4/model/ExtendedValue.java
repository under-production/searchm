/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ErrorValue;

public final class ExtendedValue
extends GenericJson {
    @Key
    private Boolean boolValue;
    @Key
    private ErrorValue errorValue;
    @Key
    private String formulaValue;
    @Key
    private Double numberValue;
    @Key
    private String stringValue;

    public Boolean getBoolValue() {
        return this.boolValue;
    }

    public ExtendedValue setBoolValue(Boolean bl) {
        this.boolValue = bl;
        return this;
    }

    public ErrorValue getErrorValue() {
        return this.errorValue;
    }

    public ExtendedValue setErrorValue(ErrorValue errorValue) {
        this.errorValue = errorValue;
        return this;
    }

    public String getFormulaValue() {
        return this.formulaValue;
    }

    public ExtendedValue setFormulaValue(String string) {
        this.formulaValue = string;
        return this;
    }

    public Double getNumberValue() {
        return this.numberValue;
    }

    public ExtendedValue setNumberValue(Double d) {
        this.numberValue = d;
        return this;
    }

    public String getStringValue() {
        return this.stringValue;
    }

    public ExtendedValue setStringValue(String string) {
        this.stringValue = string;
        return this;
    }

    public ExtendedValue set(String string, Object object) {
        return (ExtendedValue)super.set(string, object);
    }

    public ExtendedValue clone() {
        return (ExtendedValue)super.clone();
    }
}

