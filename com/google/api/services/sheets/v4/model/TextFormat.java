/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Color;

public final class TextFormat
extends GenericJson {
    @Key
    private Boolean bold;
    @Key
    private String fontFamily;
    @Key
    private Integer fontSize;
    @Key
    private Color foregroundColor;
    @Key
    private Boolean italic;
    @Key
    private Boolean strikethrough;
    @Key
    private Boolean underline;

    public Boolean getBold() {
        return this.bold;
    }

    public TextFormat setBold(Boolean bl) {
        this.bold = bl;
        return this;
    }

    public String getFontFamily() {
        return this.fontFamily;
    }

    public TextFormat setFontFamily(String string) {
        this.fontFamily = string;
        return this;
    }

    public Integer getFontSize() {
        return this.fontSize;
    }

    public TextFormat setFontSize(Integer n) {
        this.fontSize = n;
        return this;
    }

    public Color getForegroundColor() {
        return this.foregroundColor;
    }

    public TextFormat setForegroundColor(Color color) {
        this.foregroundColor = color;
        return this;
    }

    public Boolean getItalic() {
        return this.italic;
    }

    public TextFormat setItalic(Boolean bl) {
        this.italic = bl;
        return this;
    }

    public Boolean getStrikethrough() {
        return this.strikethrough;
    }

    public TextFormat setStrikethrough(Boolean bl) {
        this.strikethrough = bl;
        return this;
    }

    public Boolean getUnderline() {
        return this.underline;
    }

    public TextFormat setUnderline(Boolean bl) {
        this.underline = bl;
        return this;
    }

    public TextFormat set(String string, Object object) {
        return (TextFormat)super.set(string, object);
    }

    public TextFormat clone() {
        return (TextFormat)super.clone();
    }
}

