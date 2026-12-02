/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.extensions.java6.auth.oauth2;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.auth.oauth2.StoredCredential;
import com.google.api.client.extensions.java6.auth.oauth2.FilePersistedCredential;
import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Key;
import com.google.api.client.util.Maps;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.store.DataStore;
import java.io.IOException;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@Deprecated
@Beta
public class FilePersistedCredentials
extends GenericJson {
    @Key
    private Map<String, FilePersistedCredential> credentials = Maps.newHashMap();

    void store(String userId, Credential credential) {
        Preconditions.checkNotNull(userId);
        FilePersistedCredential fileCredential = this.credentials.get(userId);
        if (fileCredential == null) {
            fileCredential = new FilePersistedCredential();
            this.credentials.put(userId, fileCredential);
        }
        fileCredential.store(credential);
    }

    boolean load(String userId, Credential credential) {
        Preconditions.checkNotNull(userId);
        FilePersistedCredential fileCredential = this.credentials.get(userId);
        if (fileCredential == null) {
            return false;
        }
        fileCredential.load(credential);
        return true;
    }

    void delete(String userId) {
        Preconditions.checkNotNull(userId);
        this.credentials.remove(userId);
    }

    @Override
    public FilePersistedCredentials set(String fieldName, Object value) {
        return (FilePersistedCredentials)super.set(fieldName, value);
    }

    @Override
    public FilePersistedCredentials clone() {
        return (FilePersistedCredentials)super.clone();
    }

    void migrateTo(DataStore<StoredCredential> typedDataStore) throws IOException {
        for (Map.Entry<String, FilePersistedCredential> entry : this.credentials.entrySet()) {
            typedDataStore.set(entry.getKey(), entry.getValue().toStoredCredential());
        }
    }
}

