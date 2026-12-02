/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class ConditionValue
extends GenericJson {
    @Key
    private String relativeDate;
    @Key
    private String userEnteredValue;

    public String getRelativeDate() {
        return this.relativeDate;
    }

    public ConditionValue setRelativeDate(String string) {
        this.relativeDate = string;
        return this;
    }

    public String getUserEnteredValue() {
        return this.userEnteredValue;
    }

    public ConditionValue setUserEnteredValue(String string) {
        this.userEnteredValue = string;
        return this;
    }

    public ConditionValue set(String string, Object object) {
        return (ConditionValue)super.set(string, object);
    }

    public ConditionValue clone() {
        return (ConditionValue)super.clone();
    }
}

