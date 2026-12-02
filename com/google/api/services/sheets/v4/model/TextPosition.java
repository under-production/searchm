/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class TextPosition
extends GenericJson {
    @Key
    private String horizontalAlignment;

    public String getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    public TextPosition setHorizontalAlignment(String string) {
        this.horizontalAlignment = string;
        return this;
    }

    public TextPosition set(String string, Object object) {
        return (TextPosition)super.set(string, object);
    }

    public TextPosition clone() {
        return (TextPosition)super.clone();
    }
}

