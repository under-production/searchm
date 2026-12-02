/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class CopySheetToAnotherSpreadsheetRequest
extends GenericJson {
    @Key
    private String destinationSpreadsheetId;

    public String getDestinationSpreadsheetId() {
        return this.destinationSpreadsheetId;
    }

    public CopySheetToAnotherSpreadsheetRequest setDestinationSpreadsheetId(String string) {
        this.destinationSpreadsheetId = string;
        return this;
    }

    public CopySheetToAnotherSpreadsheetRequest set(String string, Object object) {
        return (CopySheetToAnotherSpreadsheetRequest)super.set(string, object);
    }

    public CopySheetToAnotherSpreadsheetRequest clone() {
        return (CopySheetToAnotherSpreadsheetRequest)super.clone();
    }
}

