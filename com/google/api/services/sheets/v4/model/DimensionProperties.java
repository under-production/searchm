/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadata;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class DimensionProperties
extends GenericJson {
    @Key
    private List<DeveloperMetadata> developerMetadata;
    @Key
    private Boolean hiddenByFilter;
    @Key
    private Boolean hiddenByUser;
    @Key
    private Integer pixelSize;

    public List<DeveloperMetadata> getDeveloperMetadata() {
        return this.developerMetadata;
    }

    public DimensionProperties setDeveloperMetadata(List<DeveloperMetadata> list) {
        this.developerMetadata = list;
        return this;
    }

    public Boolean getHiddenByFilter() {
        return this.hiddenByFilter;
    }

    public DimensionProperties setHiddenByFilter(Boolean bl) {
        this.hiddenByFilter = bl;
        return this;
    }

    public Boolean getHiddenByUser() {
        return this.hiddenByUser;
    }

    public DimensionProperties setHiddenByUser(Boolean bl) {
        this.hiddenByUser = bl;
        return this;
    }

    public Integer getPixelSize() {
        return this.pixelSize;
    }

    public DimensionProperties setPixelSize(Integer n) {
        this.pixelSize = n;
        return this;
    }

    @Override
    public DimensionProperties set(String string, Object object) {
        return (DimensionProperties)super.set(string, object);
    }

    @Override
    public DimensionProperties clone() {
        return (DimensionProperties)super.clone();
    }

    static {
        Data.nullOf(DeveloperMetadata.class);
    }
}

