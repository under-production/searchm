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
public final class Editors
extends GenericJson {
    @Key
    private Boolean domainUsersCanEdit;
    @Key
    private List<String> groups;
    @Key
    private List<String> users;

    public Boolean getDomainUsersCanEdit() {
        return this.domainUsersCanEdit;
    }

    public Editors setDomainUsersCanEdit(Boolean bl) {
        this.domainUsersCanEdit = bl;
        return this;
    }

    public List<String> getGroups() {
        return this.groups;
    }

    public Editors setGroups(List<String> list) {
        this.groups = list;
        return this;
    }

    public List<String> getUsers() {
        return this.users;
    }

    public Editors setUsers(List<String> list) {
        this.users = list;
        return this;
    }

    @Override
    public Editors set(String string, Object object) {
        return (Editors)super.set(string, object);
    }

    @Override
    public Editors clone() {
        return (Editors)super.clone();
    }
}

