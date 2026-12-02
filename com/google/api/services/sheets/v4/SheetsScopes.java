/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class SheetsScopes {
    public static final String DRIVE = "https://www.googleapis.com/auth/drive";
    public static final String DRIVE_FILE = "https://www.googleapis.com/auth/drive.file";
    public static final String DRIVE_READONLY = "https://www.googleapis.com/auth/drive.readonly";
    public static final String SPREADSHEETS = "https://www.googleapis.com/auth/spreadsheets";
    public static final String SPREADSHEETS_READONLY = "https://www.googleapis.com/auth/spreadsheets.readonly";

    public static Set<String> all() {
        HashSet<String> hashSet = new HashSet<String>();
        hashSet.add(DRIVE);
        hashSet.add(DRIVE_FILE);
        hashSet.add(DRIVE_READONLY);
        hashSet.add(SPREADSHEETS);
        hashSet.add(SPREADSHEETS_READONLY);
        return Collections.unmodifiableSet(hashSet);
    }

    private SheetsScopes() {
    }
}

