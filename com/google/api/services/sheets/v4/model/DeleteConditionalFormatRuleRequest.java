/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DeleteConditionalFormatRuleRequest
extends GenericJson {
    @Key
    private Integer index;
    @Key
    private Integer sheetId;

    public Integer getIndex() {
        return this.index;
    }

    public DeleteConditionalFormatRuleRequest setIndex(Integer n) {
        this.index = n;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public DeleteConditionalFormatRuleRequest setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public DeleteConditionalFormatRuleRequest set(String string, Object object) {
        return (DeleteConditionalFormatRuleRequest)super.set(string, object);
    }

    public DeleteConditionalFormatRuleRequest clone() {
        return (DeleteConditionalFormatRuleRequest)super.clone();
    }
}

