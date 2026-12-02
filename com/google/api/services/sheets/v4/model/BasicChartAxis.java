/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.TextFormat;
import com.google.api.services.sheets.v4.model.TextPosition;

public final class BasicChartAxis
extends GenericJson {
    @Key
    private TextFormat format;
    @Key
    private String position;
    @Key
    private String title;
    @Key
    private TextPosition titleTextPosition;

    public TextFormat getFormat() {
        return this.format;
    }

    public BasicChartAxis setFormat(TextFormat textFormat) {
        this.format = textFormat;
        return this;
    }

    public String getPosition() {
        return this.position;
    }

    public BasicChartAxis setPosition(String string) {
        this.position = string;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public BasicChartAxis setTitle(String string) {
        this.title = string;
        return this;
    }

    public TextPosition getTitleTextPosition() {
        return this.titleTextPosition;
    }

    public BasicChartAxis setTitleTextPosition(TextPosition textPosition) {
        this.titleTextPosition = textPosition;
        return this;
    }

    public BasicChartAxis set(String string, Object object) {
        return (BasicChartAxis)super.set(string, object);
    }

    public BasicChartAxis clone() {
        return (BasicChartAxis)super.clone();
    }
}

