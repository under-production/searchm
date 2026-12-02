/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.record;

import org.apache.poi.hssf.record.RecordInputStream;

public final class UnicodeString
extends org.apache.poi.hssf.record.common.UnicodeString {
    public UnicodeString(RecordInputStream in) {
        super(in);
    }

    public UnicodeString(String str) {
        super(str);
    }
}

