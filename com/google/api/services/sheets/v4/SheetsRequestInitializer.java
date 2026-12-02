/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4;

import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import com.google.api.client.googleapis.services.json.CommonGoogleJsonClientRequestInitializer;
import com.google.api.services.sheets.v4.SheetsRequest;
import java.io.IOException;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class SheetsRequestInitializer
extends CommonGoogleJsonClientRequestInitializer {
    public SheetsRequestInitializer() {
    }

    public SheetsRequestInitializer(String string) {
        super(string);
    }

    public SheetsRequestInitializer(String string, String string2) {
        super(string, string2);
    }

    @Override
    public final void initializeJsonRequest(AbstractGoogleJsonClientRequest<?> abstractGoogleJsonClientRequest) throws IOException {
        super.initializeJsonRequest(abstractGoogleJsonClientRequest);
        this.initializeSheetsRequest((SheetsRequest)abstractGoogleJsonClientRequest);
    }

    protected void initializeSheetsRequest(SheetsRequest<?> sheetsRequest) throws IOException {
    }
}

