/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadataLocation;

public final class DeveloperMetadata
extends GenericJson {
    @Key
    private DeveloperMetadataLocation location;
    @Key
    private Integer metadataId;
    @Key
    private String metadataKey;
    @Key
    private String metadataValue;
    @Key
    private String visibility;

    public DeveloperMetadataLocation getLocation() {
        return this.location;
    }

    public DeveloperMetadata setLocation(DeveloperMetadataLocation developerMetadataLocation) {
        this.location = developerMetadataLocation;
        return this;
    }

    public Integer getMetadataId() {
        return this.metadataId;
    }

    public DeveloperMetadata setMetadataId(Integer n) {
        this.metadataId = n;
        return this;
    }

    public String getMetadataKey() {
        return this.metadataKey;
    }

    public DeveloperMetadata setMetadataKey(String string) {
        this.metadataKey = string;
        return this;
    }

    public String getMetadataValue() {
        return this.metadataValue;
    }

    public DeveloperMetadata setMetadataValue(String string) {
        this.metadataValue = string;
        return this;
    }

    public String getVisibility() {
        return this.visibility;
    }

    public DeveloperMetadata setVisibility(String string) {
        this.visibility = string;
        return this;
    }

    public DeveloperMetadata set(String string, Object object) {
        return (DeveloperMetadata)super.set(string, object);
    }

    public DeveloperMetadata clone() {
        return (DeveloperMetadata)super.clone();
    }
}

