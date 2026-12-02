/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ConditionalFormatRule;

public final class UpdateConditionalFormatRuleResponse
extends GenericJson {
    @Key
    private Integer newIndex;
    @Key
    private ConditionalFormatRule newRule;
    @Key
    private Integer oldIndex;
    @Key
    private ConditionalFormatRule oldRule;

    public Integer getNewIndex() {
        return this.newIndex;
    }

    public UpdateConditionalFormatRuleResponse setNewIndex(Integer n) {
        this.newIndex = n;
        return this;
    }

    public ConditionalFormatRule getNewRule() {
        return this.newRule;
    }

    public UpdateConditionalFormatRuleResponse setNewRule(ConditionalFormatRule conditionalFormatRule) {
        this.newRule = conditionalFormatRule;
        return this;
    }

    public Integer getOldIndex() {
        return this.oldIndex;
    }

    public UpdateConditionalFormatRuleResponse setOldIndex(Integer n) {
        this.oldIndex = n;
        return this;
    }

    public ConditionalFormatRule getOldRule() {
        return this.oldRule;
    }

    public UpdateConditionalFormatRuleResponse setOldRule(ConditionalFormatRule conditionalFormatRule) {
        this.oldRule = conditionalFormatRule;
        return this;
    }

    public UpdateConditionalFormatRuleResponse set(String string, Object object) {
        return (UpdateConditionalFormatRuleResponse)super.set(string, object);
    }

    public UpdateConditionalFormatRuleResponse clone() {
        return (UpdateConditionalFormatRuleResponse)super.clone();
    }
}

