/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.record;

import java.io.ByteArrayInputStream;
import org.apache.poi.hssf.record.AbstractEscherHolderRecord;
import org.apache.poi.hssf.record.DrawingRecord;
import org.apache.poi.hssf.record.RecordInputStream;

public final class DrawingRecordForBiffViewer
extends AbstractEscherHolderRecord {
    public static final short sid = 236;

    public DrawingRecordForBiffViewer() {
    }

    public DrawingRecordForBiffViewer(RecordInputStream in) {
        super(in);
    }

    public DrawingRecordForBiffViewer(DrawingRecord r) {
        super(DrawingRecordForBiffViewer.convertToInputStream(r));
        this.convertRawBytesToEscherRecords();
    }

    private static RecordInputStream convertToInputStream(DrawingRecord r) {
        byte[] data2 = r.serialize();
        RecordInputStream rinp = new RecordInputStream(new ByteArrayInputStream(data2));
        rinp.nextRecord();
        return rinp;
    }

    protected String getRecordName() {
        return "MSODRAWING";
    }

    public short getSid() {
        return 236;
    }
}

