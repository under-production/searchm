/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class FindReplaceRequest
extends GenericJson {
    @Key
    private Boolean allSheets;
    @Key
    private String find;
    @Key
    private Boolean includeFormulas;
    @Key
    private Boolean matchCase;
    @Key
    private Boolean matchEntireCell;
    @Key
    private GridRange range;
    @Key
    private String replacement;
    @Key
    private Boolean searchByRegex;
    @Key
    private Integer sheetId;

    public Boolean getAllSheets() {
        return this.allSheets;
    }

    public FindReplaceRequest setAllSheets(Boolean bl) {
        this.allSheets = bl;
        return this;
    }

    public String getFind() {
        return this.find;
    }

    public FindReplaceRequest setFind(String string) {
        this.find = string;
        return this;
    }

    public Boolean getIncludeFormulas() {
        return this.includeFormulas;
    }

    public FindReplaceRequest setIncludeFormulas(Boolean bl) {
        this.includeFormulas = bl;
        return this;
    }

    public Boolean getMatchCase() {
        return this.matchCase;
    }

    public FindReplaceRequest setMatchCase(Boolean bl) {
        this.matchCase = bl;
        return this;
    }

    public Boolean getMatchEntireCell() {
        return this.matchEntireCell;
    }

    public FindReplaceRequest setMatchEntireCell(Boolean bl) {
        this.matchEntireCell = bl;
        return this;
    }

    public GridRange getRange() {
        return this.range;
    }

    public FindReplaceRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public String getReplacement() {
        return this.replacement;
    }

    public FindReplaceRequest setReplacement(String string) {
        this.replacement = string;
        return this;
    }

    public Boolean getSearchByRegex() {
        return this.searchByRegex;
    }

    public FindReplaceRequest setSearchByRegex(Boolean bl) {
        this.searchByRegex = bl;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public FindReplaceRequest setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public FindReplaceRequest set(String string, Object object) {
        return (FindReplaceRequest)super.set(string, object);
    }

    public FindReplaceRequest clone() {
        return (FindReplaceRequest)super.clone();
    }
}

