/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class NumberFormat
extends GenericJson {
    @Key
    private String pattern;
    @Key
    private String type;

    public String getPattern() {
        return this.pattern;
    }

    public NumberFormat setPattern(String string) {
        this.pattern = string;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public NumberFormat setType(String string) {
        this.type = string;
        return this;
    }

    public NumberFormat set(String string, Object object) {
        return (NumberFormat)super.set(string, object);
    }

    public NumberFormat clone() {
        return (NumberFormat)super.clone();
    }
}

