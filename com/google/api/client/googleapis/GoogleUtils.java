/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis;

import com.google.api.client.util.SecurityUtils;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;

public final class GoogleUtils {
    public static final Integer MAJOR_VERSION = 1;
    public static final Integer MINOR_VERSION = 23;
    public static final Integer BUGFIX_VERSION = 0;
    public static final String VERSION;
    static KeyStore certTrustStore;

    public static synchronized KeyStore getCertificateTrustStore() throws IOException, GeneralSecurityException {
        if (certTrustStore == null) {
            certTrustStore = SecurityUtils.getJavaKeyStore();
            InputStream keyStoreStream = GoogleUtils.class.getResourceAsStream("google.jks");
            SecurityUtils.loadKeyStore(certTrustStore, keyStoreStream, "notasecret");
        }
        return certTrustStore;
    }

    private GoogleUtils() {
    }

    static {
        String string = String.valueOf(String.valueOf(MAJOR_VERSION));
        String string2 = String.valueOf(String.valueOf(MINOR_VERSION));
        String string3 = String.valueOf(String.valueOf(BUGFIX_VERSION));
        VERSION = new StringBuilder(2 + string.length() + string2.length() + string3.length()).append(string).append(".").append(string2).append(".").append(string3).toString().toString();
    }
}

