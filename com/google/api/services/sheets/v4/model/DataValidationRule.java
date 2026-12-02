/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BooleanCondition;

public final class DataValidationRule
extends GenericJson {
    @Key
    private BooleanCondition condition;
    @Key
    private String inputMessage;
    @Key
    private Boolean showCustomUi;
    @Key
    private Boolean strict;

    public BooleanCondition getCondition() {
        return this.condition;
    }

    public DataValidationRule setCondition(BooleanCondition booleanCondition) {
        this.condition = booleanCondition;
        return this;
    }

    public String getInputMessage() {
        return this.inputMessage;
    }

    public DataValidationRule setInputMessage(String string) {
        this.inputMessage = string;
        return this;
    }

    public Boolean getShowCustomUi() {
        return this.showCustomUi;
    }

    public DataValidationRule setShowCustomUi(Boolean bl) {
        this.showCustomUi = bl;
        return this;
    }

    public Boolean getStrict() {
        return this.strict;
    }

    public DataValidationRule setStrict(Boolean bl) {
        this.strict = bl;
        return this;
    }

    public DataValidationRule set(String string, Object object) {
        return (DataValidationRule)super.set(string, object);
    }

    public DataValidationRule clone() {
        return (DataValidationRule)super.clone();
    }
}

