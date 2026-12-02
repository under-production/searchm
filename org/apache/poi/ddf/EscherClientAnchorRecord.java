/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ddf;

import java.io.ByteArrayOutputStream;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.ddf.EscherSerializationListener;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

public class EscherClientAnchorRecord
extends EscherRecord {
    public static final short RECORD_ID = -4080;
    public static final String RECORD_DESCRIPTION = "MsofbtClientAnchor";
    private short field_1_flag;
    private short field_2_col1;
    private short field_3_dx1;
    private short field_4_row1;
    private short field_5_dy1;
    private short field_6_col2;
    private short field_7_dx2;
    private short field_8_row2;
    private short field_9_dy2;
    private byte[] remainingData;
    private boolean shortRecord = false;

    public int fillFields(byte[] data2, int offset, EscherRecordFactory recordFactory) {
        int bytesRemaining = this.readHeader(data2, offset);
        int pos = offset + 8;
        int size = 0;
        if (bytesRemaining != 4) {
            this.field_1_flag = LittleEndian.getShort(data2, pos + size);
            this.field_2_col1 = LittleEndian.getShort(data2, pos + (size += 2));
            this.field_3_dx1 = LittleEndian.getShort(data2, pos + (size += 2));
            this.field_4_row1 = LittleEndian.getShort(data2, pos + (size += 2));
            size += 2;
            if (bytesRemaining >= 18) {
                this.field_5_dy1 = LittleEndian.getShort(data2, pos + size);
                this.field_6_col2 = LittleEndian.getShort(data2, pos + (size += 2));
                this.field_7_dx2 = LittleEndian.getShort(data2, pos + (size += 2));
                this.field_8_row2 = LittleEndian.getShort(data2, pos + (size += 2));
                this.field_9_dy2 = LittleEndian.getShort(data2, pos + (size += 2));
                size += 2;
                this.shortRecord = false;
            } else {
                this.shortRecord = true;
            }
        }
        this.remainingData = new byte[bytesRemaining -= size];
        System.arraycopy(data2, pos + size, this.remainingData, 0, bytesRemaining);
        return 8 + size + bytesRemaining;
    }

    public int serialize(int offset, byte[] data2, EscherSerializationListener listener) {
        listener.beforeRecordSerialize(offset, this.getRecordId(), this);
        if (this.remainingData == null) {
            this.remainingData = new byte[0];
        }
        LittleEndian.putShort(data2, offset, this.getOptions());
        LittleEndian.putShort(data2, offset + 2, this.getRecordId());
        int remainingBytes = this.remainingData.length + (this.shortRecord ? 8 : 18);
        LittleEndian.putInt(data2, offset + 4, remainingBytes);
        LittleEndian.putShort(data2, offset + 8, this.field_1_flag);
        LittleEndian.putShort(data2, offset + 10, this.field_2_col1);
        LittleEndian.putShort(data2, offset + 12, this.field_3_dx1);
        LittleEndian.putShort(data2, offset + 14, this.field_4_row1);
        if (!this.shortRecord) {
            LittleEndian.putShort(data2, offset + 16, this.field_5_dy1);
            LittleEndian.putShort(data2, offset + 18, this.field_6_col2);
            LittleEndian.putShort(data2, offset + 20, this.field_7_dx2);
            LittleEndian.putShort(data2, offset + 22, this.field_8_row2);
            LittleEndian.putShort(data2, offset + 24, this.field_9_dy2);
        }
        System.arraycopy(this.remainingData, 0, data2, offset + (this.shortRecord ? 16 : 26), this.remainingData.length);
        int pos = offset + 8 + (this.shortRecord ? 8 : 18) + this.remainingData.length;
        listener.afterRecordSerialize(pos, this.getRecordId(), pos - offset, this);
        return pos - offset;
    }

    public int getRecordSize() {
        return 8 + (this.shortRecord ? 8 : 18) + (this.remainingData == null ? 0 : this.remainingData.length);
    }

    public short getRecordId() {
        return -4080;
    }

    public String getRecordName() {
        return "ClientAnchor";
    }

    public String toString() {
        String extraData;
        String nl = System.getProperty("line.separator");
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        try {
            HexDump.dump(this.remainingData, 0L, b, 0);
            extraData = b.toString();
        }
        catch (Exception e) {
            extraData = "error\n";
        }
        return this.getClass().getName() + ":" + nl + "  RecordId: 0x" + HexDump.toHex((short)-4080) + nl + "  Version: 0x" + HexDump.toHex(this.getVersion()) + nl + "  Instance: 0x" + HexDump.toHex(this.getInstance()) + nl + "  Flag: " + this.field_1_flag + nl + "  Col1: " + this.field_2_col1 + nl + "  DX1: " + this.field_3_dx1 + nl + "  Row1: " + this.field_4_row1 + nl + "  DY1: " + this.field_5_dy1 + nl + "  Col2: " + this.field_6_col2 + nl + "  DX2: " + this.field_7_dx2 + nl + "  Row2: " + this.field_8_row2 + nl + "  DY2: " + this.field_9_dy2 + nl + "  Extra Data:" + nl + extraData;
    }

    public String toXml(String tab) {
        String extraData;
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        try {
            HexDump.dump(this.remainingData, 0L, b, 0);
            extraData = b.toString();
        }
        catch (Exception e) {
            extraData = "error\n";
        }
        if (extraData.contains("No Data")) {
            extraData = "No Data";
        }
        StringBuilder builder = new StringBuilder();
        builder.append(tab).append(this.formatXmlRecordHeader(this.getClass().getSimpleName(), HexDump.toHex(this.getRecordId()), HexDump.toHex(this.getVersion()), HexDump.toHex(this.getInstance()))).append(tab).append("\t").append("<Flag>").append(this.field_1_flag).append("</Flag>\n").append(tab).append("\t").append("<Col1>").append(this.field_2_col1).append("</Col1>\n").append(tab).append("\t").append("<DX1>").append(this.field_3_dx1).append("</DX1>\n").append(tab).append("\t").append("<Row1>").append(this.field_4_row1).append("</Row1>\n").append(tab).append("\t").append("<DY1>").append(this.field_5_dy1).append("</DY1>\n").append(tab).append("\t").append("<Col2>").append(this.field_6_col2).append("</Col2>\n").append(tab).append("\t").append("<DX2>").append(this.field_7_dx2).append("</DX2>\n").append(tab).append("\t").append("<Row2>").append(this.field_8_row2).append("</Row2>\n").append(tab).append("\t").append("<DY2>").append(this.field_9_dy2).append("</DY2>\n").append(tab).append("\t").append("<ExtraData>").append(extraData).append("</ExtraData>\n");
        builder.append(tab).append("</").append(this.getClass().getSimpleName()).append(">\n");
        return builder.toString();
    }

    public short getFlag() {
        return this.field_1_flag;
    }

    public void setFlag(short field_1_flag) {
        this.field_1_flag = field_1_flag;
    }

    public short getCol1() {
        return this.field_2_col1;
    }

    public void setCol1(short field_2_col1) {
        this.field_2_col1 = field_2_col1;
    }

    public short getDx1() {
        return this.field_3_dx1;
    }

    public void setDx1(short field_3_dx1) {
        this.field_3_dx1 = field_3_dx1;
    }

    public short getRow1() {
        return this.field_4_row1;
    }

    public void setRow1(short field_4_row1) {
        this.field_4_row1 = field_4_row1;
    }

    public short getDy1() {
        return this.field_5_dy1;
    }

    public void setDy1(short field_5_dy1) {
        this.shortRecord = false;
        this.field_5_dy1 = field_5_dy1;
    }

    public short getCol2() {
        return this.field_6_col2;
    }

    public void setCol2(short field_6_col2) {
        this.shortRecord = false;
        this.field_6_col2 = field_6_col2;
    }

    public short getDx2() {
        return this.field_7_dx2;
    }

    public void setDx2(short field_7_dx2) {
        this.shortRecord = false;
        this.field_7_dx2 = field_7_dx2;
    }

    public short getRow2() {
        return this.field_8_row2;
    }

    public void setRow2(short field_8_row2) {
        this.shortRecord = false;
        this.field_8_row2 = field_8_row2;
    }

    public short getDy2() {
        return this.field_9_dy2;
    }

    public void setDy2(short field_9_dy2) {
        this.shortRecord = false;
        this.field_9_dy2 = field_9_dy2;
    }

    public byte[] getRemainingData() {
        return this.remainingData;
    }

    public void setRemainingData(byte[] remainingData) {
        this.remainingData = remainingData;
    }
}

