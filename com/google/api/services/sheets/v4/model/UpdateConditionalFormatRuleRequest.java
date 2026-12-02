/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ConditionalFormatRule;

public final class UpdateConditionalFormatRuleRequest
extends GenericJson {
    @Key
    private Integer index;
    @Key
    private Integer newIndex;
    @Key
    private ConditionalFormatRule rule;
    @Key
    private Integer sheetId;

    public Integer getIndex() {
        return this.index;
    }

    public UpdateConditionalFormatRuleRequest setIndex(Integer n) {
        this.index = n;
        return this;
    }

    public Integer getNewIndex() {
        return this.newIndex;
    }

    public UpdateConditionalFormatRuleRequest setNewIndex(Integer n) {
        this.newIndex = n;
        return this;
    }

    public ConditionalFormatRule getRule() {
        return this.rule;
    }

    public UpdateConditionalFormatRuleRequest setRule(ConditionalFormatRule conditionalFormatRule) {
        this.rule = conditionalFormatRule;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public UpdateConditionalFormatRuleRequest setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public UpdateConditionalFormatRuleRequest set(String string, Object object) {
        return (UpdateConditionalFormatRuleRequest)super.set(string, object);
    }

    public UpdateConditionalFormatRuleRequest clone() {
        return (UpdateConditionalFormatRuleRequest)super.clone();
    }
}

