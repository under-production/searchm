/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.extensions.java6.auth.oauth2;

import java.io.IOException;

public interface VerificationCodeReceiver {
    public String getRedirectUri() throws IOException;

    public String waitForCode() throws IOException;

    public void stop() throws IOException;
}

