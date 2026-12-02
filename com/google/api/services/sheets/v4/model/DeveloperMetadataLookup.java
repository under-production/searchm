/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadataLocation;

public final class DeveloperMetadataLookup
extends GenericJson {
    @Key
    private String locationMatchingStrategy;
    @Key
    private String locationType;
    @Key
    private Integer metadataId;
    @Key
    private String metadataKey;
    @Key
    private DeveloperMetadataLocation metadataLocation;
    @Key
    private String metadataValue;
    @Key
    private String visibility;

    public String getLocationMatchingStrategy() {
        return this.locationMatchingStrategy;
    }

    public DeveloperMetadataLookup setLocationMatchingStrategy(String string) {
        this.locationMatchingStrategy = string;
        return this;
    }

    public String getLocationType() {
        return this.locationType;
    }

    public DeveloperMetadataLookup setLocationType(String string) {
        this.locationType = string;
        return this;
    }

    public Integer getMetadataId() {
        return this.metadataId;
    }

    public DeveloperMetadataLookup setMetadataId(Integer n) {
        this.metadataId = n;
        return this;
    }

    public String getMetadataKey() {
        return this.metadataKey;
    }

    public DeveloperMetadataLookup setMetadataKey(String string) {
        this.metadataKey = string;
        return this;
    }

    public DeveloperMetadataLocation getMetadataLocation() {
        return this.metadataLocation;
    }

    public DeveloperMetadataLookup setMetadataLocation(DeveloperMetadataLocation developerMetadataLocation) {
        this.metadataLocation = developerMetadataLocation;
        return this;
    }

    public String getMetadataValue() {
        return this.metadataValue;
    }

    public DeveloperMetadataLookup setMetadataValue(String string) {
        this.metadataValue = string;
        return this;
    }

    public String getVisibility() {
        return this.visibility;
    }

    public DeveloperMetadataLookup setVisibility(String string) {
        this.visibility = string;
        return this;
    }

    public DeveloperMetadataLookup set(String string, Object object) {
        return (DeveloperMetadataLookup)super.set(string, object);
    }

    public DeveloperMetadataLookup clone() {
        return (DeveloperMetadataLookup)super.clone();
    }
}

