/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.record;

import java.util.Iterator;
import org.apache.poi.hssf.record.PageBreakRecord;
import org.apache.poi.hssf.record.RecordInputStream;

public final class VerticalPageBreakRecord
extends PageBreakRecord {
    public static final short sid = 26;

    public VerticalPageBreakRecord() {
    }

    public VerticalPageBreakRecord(RecordInputStream in) {
        super(in);
    }

    public short getSid() {
        return 26;
    }

    public Object clone() {
        VerticalPageBreakRecord result = new VerticalPageBreakRecord();
        Iterator<PageBreakRecord.Break> iterator2 = this.getBreaksIterator();
        while (iterator2.hasNext()) {
            PageBreakRecord.Break original = iterator2.next();
            result.addBreak(original.main, original.subFrom, original.subTo);
        }
        return result;
    }
}

