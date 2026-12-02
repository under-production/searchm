/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.BasicFilter;

public final class SetBasicFilterRequest
extends GenericJson {
    @Key
    private BasicFilter filter;

    public BasicFilter getFilter() {
        return this.filter;
    }

    public SetBasicFilterRequest setFilter(BasicFilter basicFilter) {
        this.filter = basicFilter;
        return this;
    }

    public SetBasicFilterRequest set(String string, Object object) {
        return (SetBasicFilterRequest)super.set(string, object);
    }

    public SetBasicFilterRequest clone() {
        return (SetBasicFilterRequest)super.clone();
    }
}

