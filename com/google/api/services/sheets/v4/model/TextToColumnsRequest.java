/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class TextToColumnsRequest
extends GenericJson {
    @Key
    private String delimiter;
    @Key
    private String delimiterType;
    @Key
    private GridRange source;

    public String getDelimiter() {
        return this.delimiter;
    }

    public TextToColumnsRequest setDelimiter(String string) {
        this.delimiter = string;
        return this;
    }

    public String getDelimiterType() {
        return this.delimiterType;
    }

    public TextToColumnsRequest setDelimiterType(String string) {
        this.delimiterType = string;
        return this;
    }

    public GridRange getSource() {
        return this.source;
    }

    public TextToColumnsRequest setSource(GridRange gridRange) {
        this.source = gridRange;
        return this;
    }

    public TextToColumnsRequest set(String string, Object object) {
        return (TextToColumnsRequest)super.set(string, object);
    }

    public TextToColumnsRequest clone() {
        return (TextToColumnsRequest)super.clone();
    }
}

