/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ConditionalFormatRule;

public final class AddConditionalFormatRuleRequest
extends GenericJson {
    @Key
    private Integer index;
    @Key
    private ConditionalFormatRule rule;

    public Integer getIndex() {
        return this.index;
    }

    public AddConditionalFormatRuleRequest setIndex(Integer n) {
        this.index = n;
        return this;
    }

    public ConditionalFormatRule getRule() {
        return this.rule;
    }

    public AddConditionalFormatRuleRequest setRule(ConditionalFormatRule conditionalFormatRule) {
        this.rule = conditionalFormatRule;
        return this;
    }

    public AddConditionalFormatRuleRequest set(String string, Object object) {
        return (AddConditionalFormatRuleRequest)super.set(string, object);
    }

    public AddConditionalFormatRuleRequest clone() {
        return (AddConditionalFormatRuleRequest)super.clone();
    }
}

