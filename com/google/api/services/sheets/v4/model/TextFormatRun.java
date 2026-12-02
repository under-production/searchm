/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.TextFormat;

public final class TextFormatRun
extends GenericJson {
    @Key
    private TextFormat format;
    @Key
    private Integer startIndex;

    public TextFormat getFormat() {
        return this.format;
    }

    public TextFormatRun setFormat(TextFormat textFormat) {
        this.format = textFormat;
        return this;
    }

    public Integer getStartIndex() {
        return this.startIndex;
    }

    public TextFormatRun setStartIndex(Integer n) {
        this.startIndex = n;
        return this;
    }

    public TextFormatRun set(String string, Object object) {
        return (TextFormatRun)super.set(string, object);
    }

    public TextFormatRun clone() {
        return (TextFormatRun)super.clone();
    }
}

