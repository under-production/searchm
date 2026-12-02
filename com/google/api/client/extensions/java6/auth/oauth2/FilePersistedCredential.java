/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.extensions.java6.auth.oauth2;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.auth.oauth2.StoredCredential;
import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Key;

@Deprecated
@Beta
public class FilePersistedCredential
extends GenericJson {
    @Key(value="access_token")
    private String accessToken;
    @Key(value="refresh_token")
    private String refreshToken;
    @Key(value="expiration_time_millis")
    private Long expirationTimeMillis;

    void store(Credential credential) {
        this.accessToken = credential.getAccessToken();
        this.refreshToken = credential.getRefreshToken();
        this.expirationTimeMillis = credential.getExpirationTimeMilliseconds();
    }

    void load(Credential credential) {
        credential.setAccessToken(this.accessToken);
        credential.setRefreshToken(this.refreshToken);
        credential.setExpirationTimeMilliseconds(this.expirationTimeMillis);
    }

    public FilePersistedCredential set(String fieldName, Object value) {
        return (FilePersistedCredential)super.set(fieldName, value);
    }

    public FilePersistedCredential clone() {
        return (FilePersistedCredential)super.clone();
    }

    StoredCredential toStoredCredential() {
        return new StoredCredential().setAccessToken(this.accessToken).setRefreshToken(this.refreshToken).setExpirationTimeMilliseconds(this.expirationTimeMillis);
    }
}

