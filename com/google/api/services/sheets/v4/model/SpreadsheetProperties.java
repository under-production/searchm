/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.CellFormat;
import com.google.api.services.sheets.v4.model.IterativeCalculationSettings;

public final class SpreadsheetProperties
extends GenericJson {
    @Key
    private String autoRecalc;
    @Key
    private CellFormat defaultFormat;
    @Key
    private IterativeCalculationSettings iterativeCalculationSettings;
    @Key
    private String locale;
    @Key
    private String timeZone;
    @Key
    private String title;

    public String getAutoRecalc() {
        return this.autoRecalc;
    }

    public SpreadsheetProperties setAutoRecalc(String string) {
        this.autoRecalc = string;
        return this;
    }

    public CellFormat getDefaultFormat() {
        return this.defaultFormat;
    }

    public SpreadsheetProperties setDefaultFormat(CellFormat cellFormat) {
        this.defaultFormat = cellFormat;
        return this;
    }

    public IterativeCalculationSettings getIterativeCalculationSettings() {
        return this.iterativeCalculationSettings;
    }

    public SpreadsheetProperties setIterativeCalculationSettings(IterativeCalculationSettings iterativeCalculationSettings) {
        this.iterativeCalculationSettings = iterativeCalculationSettings;
        return this;
    }

    public String getLocale() {
        return this.locale;
    }

    public SpreadsheetProperties setLocale(String string) {
        this.locale = string;
        return this;
    }

    public String getTimeZone() {
        return this.timeZone;
    }

    public SpreadsheetProperties setTimeZone(String string) {
        this.timeZone = string;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public SpreadsheetProperties setTitle(String string) {
        this.title = string;
        return this;
    }

    public SpreadsheetProperties set(String string, Object object) {
        return (SpreadsheetProperties)super.set(string, object);
    }

    public SpreadsheetProperties clone() {
        return (SpreadsheetProperties)super.clone();
    }
}

