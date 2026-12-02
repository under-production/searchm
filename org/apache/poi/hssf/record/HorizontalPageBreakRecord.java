/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.record;

import java.util.Iterator;
import org.apache.poi.hssf.record.PageBreakRecord;
import org.apache.poi.hssf.record.RecordInputStream;

public final class HorizontalPageBreakRecord
extends PageBreakRecord {
    public static final short sid = 27;

    public HorizontalPageBreakRecord() {
    }

    public HorizontalPageBreakRecord(RecordInputStream in) {
        super(in);
    }

    public short getSid() {
        return 27;
    }

    public Object clone() {
        HorizontalPageBreakRecord result = new HorizontalPageBreakRecord();
        Iterator<PageBreakRecord.Break> iterator2 = this.getBreaksIterator();
        while (iterator2.hasNext()) {
            PageBreakRecord.Break original = iterator2.next();
            result.addBreak(original.main, original.subFrom, original.subTo);
        }
        return result;
    }
}

