/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadata;
import com.google.api.services.sheets.v4.model.NamedRange;
import com.google.api.services.sheets.v4.model.Sheet;
import com.google.api.services.sheets.v4.model.SpreadsheetProperties;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class Spreadsheet
extends GenericJson {
    @Key
    private List<DeveloperMetadata> developerMetadata;
    @Key
    private List<NamedRange> namedRanges;
    @Key
    private SpreadsheetProperties properties;
    @Key
    private List<Sheet> sheets;
    @Key
    private String spreadsheetId;
    @Key
    private String spreadsheetUrl;

    public List<DeveloperMetadata> getDeveloperMetadata() {
        return this.developerMetadata;
    }

    public Spreadsheet setDeveloperMetadata(List<DeveloperMetadata> list) {
        this.developerMetadata = list;
        return this;
    }

    public List<NamedRange> getNamedRanges() {
        return this.namedRanges;
    }

    public Spreadsheet setNamedRanges(List<NamedRange> list) {
        this.namedRanges = list;
        return this;
    }

    public SpreadsheetProperties getProperties() {
        return this.properties;
    }

    public Spreadsheet setProperties(SpreadsheetProperties spreadsheetProperties) {
        this.properties = spreadsheetProperties;
        return this;
    }

    public List<Sheet> getSheets() {
        return this.sheets;
    }

    public Spreadsheet setSheets(List<Sheet> list) {
        this.sheets = list;
        return this;
    }

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public Spreadsheet setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public String getSpreadsheetUrl() {
        return this.spreadsheetUrl;
    }

    public Spreadsheet setSpreadsheetUrl(String string) {
        this.spreadsheetUrl = string;
        return this;
    }

    @Override
    public Spreadsheet set(String string, Object object) {
        return (Spreadsheet)super.set(string, object);
    }

    @Override
    public Spreadsheet clone() {
        return (Spreadsheet)super.clone();
    }

    static {
        Data.nullOf(DeveloperMetadata.class);
    }
}

