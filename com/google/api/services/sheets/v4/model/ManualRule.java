/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ManualRuleGroup;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class ManualRule
extends GenericJson {
    @Key
    private List<ManualRuleGroup> groups;

    public List<ManualRuleGroup> getGroups() {
        return this.groups;
    }

    public ManualRule setGroups(List<ManualRuleGroup> list) {
        this.groups = list;
        return this;
    }

    @Override
    public ManualRule set(String string, Object object) {
        return (ManualRule)super.set(string, object);
    }

    @Override
    public ManualRule clone() {
        return (ManualRule)super.clone();
    }
}

