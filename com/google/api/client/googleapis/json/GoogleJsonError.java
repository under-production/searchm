/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.json;

import com.google.api.client.http.HttpResponse;
import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class GoogleJsonError
extends GenericJson {
    @Key
    private List<ErrorInfo> errors;
    @Key
    private int code;
    @Key
    private String message;

    public static GoogleJsonError parse(JsonFactory jsonFactory, HttpResponse response) throws IOException {
        JsonObjectParser jsonObjectParser = new JsonObjectParser.Builder(jsonFactory).setWrapperKeys(Collections.singleton("error")).build();
        return jsonObjectParser.parseAndClose(response.getContent(), response.getContentCharset(), GoogleJsonError.class);
    }

    public final List<ErrorInfo> getErrors() {
        return this.errors;
    }

    public final void setErrors(List<ErrorInfo> errors) {
        this.errors = errors;
    }

    public final int getCode() {
        return this.code;
    }

    public final void setCode(int code) {
        this.code = code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(String message) {
        this.message = message;
    }

    @Override
    public GoogleJsonError set(String fieldName, Object value) {
        return (GoogleJsonError)super.set(fieldName, value);
    }

    @Override
    public GoogleJsonError clone() {
        return (GoogleJsonError)super.clone();
    }

    static {
        Data.nullOf(ErrorInfo.class);
    }

    public static class ErrorInfo
    extends GenericJson {
        @Key
        private String domain;
        @Key
        private String reason;
        @Key
        private String message;
        @Key
        private String location;
        @Key
        private String locationType;

        public final String getDomain() {
            return this.domain;
        }

        public final void setDomain(String domain) {
            this.domain = domain;
        }

        public final String getReason() {
            return this.reason;
        }

        public final void setReason(String reason) {
            this.reason = reason;
        }

        public final String getMessage() {
            return this.message;
        }

        public final void setMessage(String message) {
            this.message = message;
        }

        public final String getLocation() {
            return this.location;
        }

        public final void setLocation(String location) {
            this.location = location;
        }

        public final String getLocationType() {
            return this.locationType;
        }

        public final void setLocationType(String locationType) {
            this.locationType = locationType;
        }

        public ErrorInfo set(String fieldName, Object value) {
            return (ErrorInfo)super.set(fieldName, value);
        }

        public ErrorInfo clone() {
            return (ErrorInfo)super.clone();
        }
    }
}

