/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4;

import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.Sheets;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public abstract class SheetsRequest<T>
extends AbstractGoogleJsonClientRequest<T> {
    @Key(value="$.xgafv")
    private String $Xgafv;
    @Key(value="access_token")
    private String accessToken;
    @Key
    private String alt;
    @Key(value="bearer_token")
    private String bearerToken;
    @Key
    private String callback;
    @Key
    private String fields;
    @Key
    private String key;
    @Key(value="oauth_token")
    private String oauthToken;
    @Key
    private Boolean pp;
    @Key
    private Boolean prettyPrint;
    @Key
    private String quotaUser;
    @Key
    private String uploadType;
    @Key(value="upload_protocol")
    private String uploadProtocol;

    public SheetsRequest(Sheets sheets, String string, String string2, Object object, Class<T> clazz) {
        super(sheets, string, string2, object, clazz);
    }

    public String get$Xgafv() {
        return this.$Xgafv;
    }

    public SheetsRequest<T> set$Xgafv(String string) {
        this.$Xgafv = string;
        return this;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public SheetsRequest<T> setAccessToken(String string) {
        this.accessToken = string;
        return this;
    }

    public String getAlt() {
        return this.alt;
    }

    public SheetsRequest<T> setAlt(String string) {
        this.alt = string;
        return this;
    }

    public String getBearerToken() {
        return this.bearerToken;
    }

    public SheetsRequest<T> setBearerToken(String string) {
        this.bearerToken = string;
        return this;
    }

    public String getCallback() {
        return this.callback;
    }

    public SheetsRequest<T> setCallback(String string) {
        this.callback = string;
        return this;
    }

    public String getFields() {
        return this.fields;
    }

    public SheetsRequest<T> setFields(String string) {
        this.fields = string;
        return this;
    }

    public String getKey() {
        return this.key;
    }

    public SheetsRequest<T> setKey(String string) {
        this.key = string;
        return this;
    }

    public String getOauthToken() {
        return this.oauthToken;
    }

    public SheetsRequest<T> setOauthToken(String string) {
        this.oauthToken = string;
        return this;
    }

    public Boolean getPp() {
        return this.pp;
    }

    public SheetsRequest<T> setPp(Boolean bl) {
        this.pp = bl;
        return this;
    }

    public Boolean getPrettyPrint() {
        return this.prettyPrint;
    }

    public SheetsRequest<T> setPrettyPrint(Boolean bl) {
        this.prettyPrint = bl;
        return this;
    }

    public String getQuotaUser() {
        return this.quotaUser;
    }

    public SheetsRequest<T> setQuotaUser(String string) {
        this.quotaUser = string;
        return this;
    }

    public String getUploadType() {
        return this.uploadType;
    }

    public SheetsRequest<T> setUploadType(String string) {
        this.uploadType = string;
        return this;
    }

    public String getUploadProtocol() {
        return this.uploadProtocol;
    }

    public SheetsRequest<T> setUploadProtocol(String string) {
        this.uploadProtocol = string;
        return this;
    }

    @Override
    public final Sheets getAbstractGoogleClient() {
        return (Sheets)super.getAbstractGoogleClient();
    }

    @Override
    public SheetsRequest<T> setDisableGZipContent(boolean bl) {
        return (SheetsRequest)super.setDisableGZipContent(bl);
    }

    @Override
    public SheetsRequest<T> setRequestHeaders(HttpHeaders httpHeaders) {
        return (SheetsRequest)super.setRequestHeaders(httpHeaders);
    }

    @Override
    public SheetsRequest<T> set(String string, Object object) {
        return (SheetsRequest)super.set(string, object);
    }
}

