/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.Editors;
import com.google.api.services.sheets.v4.model.GridRange;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class ProtectedRange
extends GenericJson {
    @Key
    private String description;
    @Key
    private Editors editors;
    @Key
    private String namedRangeId;
    @Key
    private Integer protectedRangeId;
    @Key
    private GridRange range;
    @Key
    private Boolean requestingUserCanEdit;
    @Key
    private List<GridRange> unprotectedRanges;
    @Key
    private Boolean warningOnly;

    public String getDescription() {
        return this.description;
    }

    public ProtectedRange setDescription(String string) {
        this.description = string;
        return this;
    }

    public Editors getEditors() {
        return this.editors;
    }

    public ProtectedRange setEditors(Editors editors) {
        this.editors = editors;
        return this;
    }

    public String getNamedRangeId() {
        return this.namedRangeId;
    }

    public ProtectedRange setNamedRangeId(String string) {
        this.namedRangeId = string;
        return this;
    }

    public Integer getProtectedRangeId() {
        return this.protectedRangeId;
    }

    public ProtectedRange setProtectedRangeId(Integer n) {
        this.protectedRangeId = n;
        return this;
    }

    public GridRange getRange() {
        return this.range;
    }

    public ProtectedRange setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public Boolean getRequestingUserCanEdit() {
        return this.requestingUserCanEdit;
    }

    public ProtectedRange setRequestingUserCanEdit(Boolean bl) {
        this.requestingUserCanEdit = bl;
        return this;
    }

    public List<GridRange> getUnprotectedRanges() {
        return this.unprotectedRanges;
    }

    public ProtectedRange setUnprotectedRanges(List<GridRange> list) {
        this.unprotectedRanges = list;
        return this;
    }

    public Boolean getWarningOnly() {
        return this.warningOnly;
    }

    public ProtectedRange setWarningOnly(Boolean bl) {
        this.warningOnly = bl;
        return this;
    }

    @Override
    public ProtectedRange set(String string, Object object) {
        return (ProtectedRange)super.set(string, object);
    }

    @Override
    public ProtectedRange clone() {
        return (ProtectedRange)super.clone();
    }

    static {
        Data.nullOf(GridRange.class);
    }
}

