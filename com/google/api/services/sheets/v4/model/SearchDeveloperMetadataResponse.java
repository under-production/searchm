/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.MatchedDeveloperMetadata;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class SearchDeveloperMetadataResponse
extends GenericJson {
    @Key
    private List<MatchedDeveloperMetadata> matchedDeveloperMetadata;

    public List<MatchedDeveloperMetadata> getMatchedDeveloperMetadata() {
        return this.matchedDeveloperMetadata;
    }

    public SearchDeveloperMetadataResponse setMatchedDeveloperMetadata(List<MatchedDeveloperMetadata> list) {
        this.matchedDeveloperMetadata = list;
        return this;
    }

    @Override
    public SearchDeveloperMetadataResponse set(String string, Object object) {
        return (SearchDeveloperMetadataResponse)super.set(string, object);
    }

    @Override
    public SearchDeveloperMetadataResponse clone() {
        return (SearchDeveloperMetadataResponse)super.clone();
    }

    static {
        Data.nullOf(MatchedDeveloperMetadata.class);
    }
}

