/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ExtendedValue;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class ManualRuleGroup
extends GenericJson {
    @Key
    private ExtendedValue groupName;
    @Key
    private List<ExtendedValue> items;

    public ExtendedValue getGroupName() {
        return this.groupName;
    }

    public ManualRuleGroup setGroupName(ExtendedValue extendedValue) {
        this.groupName = extendedValue;
        return this;
    }

    public List<ExtendedValue> getItems() {
        return this.items;
    }

    public ManualRuleGroup setItems(List<ExtendedValue> list) {
        this.items = list;
        return this;
    }

    @Override
    public ManualRuleGroup set(String string, Object object) {
        return (ManualRuleGroup)super.set(string, object);
    }

    @Override
    public ManualRuleGroup clone() {
        return (ManualRuleGroup)super.clone();
    }

    static {
        Data.nullOf(ExtendedValue.class);
    }
}

