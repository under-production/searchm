/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ConditionalFormatRule;

public final class DeleteConditionalFormatRuleResponse
extends GenericJson {
    @Key
    private ConditionalFormatRule rule;

    public ConditionalFormatRule getRule() {
        return this.rule;
    }

    public DeleteConditionalFormatRuleResponse setRule(ConditionalFormatRule conditionalFormatRule) {
        this.rule = conditionalFormatRule;
        return this;
    }

    public DeleteConditionalFormatRuleResponse set(String string, Object object) {
        return (DeleteConditionalFormatRuleResponse)super.set(string, object);
    }

    public DeleteConditionalFormatRuleResponse clone() {
        return (DeleteConditionalFormatRuleResponse)super.clone();
    }
}

