/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class PivotValue
extends GenericJson {
    @Key
    private String calculatedDisplayType;
    @Key
    private String formula;
    @Key
    private String name;
    @Key
    private Integer sourceColumnOffset;
    @Key
    private String summarizeFunction;

    public String getCalculatedDisplayType() {
        return this.calculatedDisplayType;
    }

    public PivotValue setCalculatedDisplayType(String string) {
        this.calculatedDisplayType = string;
        return this;
    }

    public String getFormula() {
        return this.formula;
    }

    public PivotValue setFormula(String string) {
        this.formula = string;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public PivotValue setName(String string) {
        this.name = string;
        return this;
    }

    public Integer getSourceColumnOffset() {
        return this.sourceColumnOffset;
    }

    public PivotValue setSourceColumnOffset(Integer n) {
        this.sourceColumnOffset = n;
        return this;
    }

    public String getSummarizeFunction() {
        return this.summarizeFunction;
    }

    public PivotValue setSummarizeFunction(String string) {
        this.summarizeFunction = string;
        return this;
    }

    public PivotValue set(String string, Object object) {
        return (PivotValue)super.set(string, object);
    }

    public PivotValue clone() {
        return (PivotValue)super.clone();
    }
}

