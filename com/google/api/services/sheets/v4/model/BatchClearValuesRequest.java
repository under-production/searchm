/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchClearValuesRequest
extends GenericJson {
    @Key
    private List<String> ranges;

    public List<String> getRanges() {
        return this.ranges;
    }

    public BatchClearValuesRequest setRanges(List<String> list) {
        this.ranges = list;
        return this;
    }

    @Override
    public BatchClearValuesRequest set(String string, Object object) {
        return (BatchClearValuesRequest)super.set(string, object);
    }

    @Override
    public BatchClearValuesRequest clone() {
        return (BatchClearValuesRequest)super.clone();
    }
}

