/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ddf;

import org.apache.poi.ddf.EscherBlipRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.ddf.EscherSerializationListener;
import org.apache.poi.ddf.NullEscherSerializationListener;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

public final class EscherBSERecord
extends EscherRecord {
    public static final short RECORD_ID = -4089;
    public static final String RECORD_DESCRIPTION = "MsofbtBSE";
    public static final byte BT_ERROR = 0;
    public static final byte BT_UNKNOWN = 1;
    public static final byte BT_EMF = 2;
    public static final byte BT_WMF = 3;
    public static final byte BT_PICT = 4;
    public static final byte BT_JPEG = 5;
    public static final byte BT_PNG = 6;
    public static final byte BT_DIB = 7;
    private byte field_1_blipTypeWin32;
    private byte field_2_blipTypeMacOS;
    private byte[] field_3_uid;
    private short field_4_tag;
    private int field_5_size;
    private int field_6_ref;
    private int field_7_offset;
    private byte field_8_usage;
    private byte field_9_name;
    private byte field_10_unused2;
    private byte field_11_unused3;
    private EscherBlipRecord field_12_blipRecord;
    private byte[] _remainingData;

    public int fillFields(byte[] data2, int offset, EscherRecordFactory recordFactory) {
        int bytesRemaining = this.readHeader(data2, offset);
        int pos = offset + 8;
        this.field_1_blipTypeWin32 = data2[pos];
        this.field_2_blipTypeMacOS = data2[pos + 1];
        this.field_3_uid = new byte[16];
        System.arraycopy(data2, pos + 2, this.field_3_uid, 0, 16);
        this.field_4_tag = LittleEndian.getShort(data2, pos + 18);
        this.field_5_size = LittleEndian.getInt(data2, pos + 20);
        this.field_6_ref = LittleEndian.getInt(data2, pos + 24);
        this.field_7_offset = LittleEndian.getInt(data2, pos + 28);
        this.field_8_usage = data2[pos + 32];
        this.field_9_name = data2[pos + 33];
        this.field_10_unused2 = data2[pos + 34];
        this.field_11_unused3 = data2[pos + 35];
        int bytesRead = 0;
        if ((bytesRemaining -= 36) > 0) {
            this.field_12_blipRecord = (EscherBlipRecord)recordFactory.createRecord(data2, pos + 36);
            bytesRead = this.field_12_blipRecord.fillFields(data2, pos + 36, recordFactory);
        }
        this._remainingData = new byte[bytesRemaining -= bytesRead];
        System.arraycopy(data2, pos += 36 + bytesRead, this._remainingData, 0, bytesRemaining);
        return bytesRemaining + 8 + 36 + (this.field_12_blipRecord == null ? 0 : this.field_12_blipRecord.getRecordSize());
    }

    public int serialize(int offset, byte[] data2, EscherSerializationListener listener) {
        listener.beforeRecordSerialize(offset, this.getRecordId(), this);
        if (this._remainingData == null) {
            this._remainingData = new byte[0];
        }
        LittleEndian.putShort(data2, offset, this.getOptions());
        LittleEndian.putShort(data2, offset + 2, this.getRecordId());
        if (this._remainingData == null) {
            this._remainingData = new byte[0];
        }
        int blipSize = this.field_12_blipRecord == null ? 0 : this.field_12_blipRecord.getRecordSize();
        int remainingBytes = this._remainingData.length + 36 + blipSize;
        LittleEndian.putInt(data2, offset + 4, remainingBytes);
        data2[offset + 8] = this.field_1_blipTypeWin32;
        data2[offset + 9] = this.field_2_blipTypeMacOS;
        for (int i = 0; i < 16; ++i) {
            data2[offset + 10 + i] = this.field_3_uid[i];
        }
        LittleEndian.putShort(data2, offset + 26, this.field_4_tag);
        LittleEndian.putInt(data2, offset + 28, this.field_5_size);
        LittleEndian.putInt(data2, offset + 32, this.field_6_ref);
        LittleEndian.putInt(data2, offset + 36, this.field_7_offset);
        data2[offset + 40] = this.field_8_usage;
        data2[offset + 41] = this.field_9_name;
        data2[offset + 42] = this.field_10_unused2;
        data2[offset + 43] = this.field_11_unused3;
        int bytesWritten = 0;
        if (this.field_12_blipRecord != null) {
            bytesWritten = this.field_12_blipRecord.serialize(offset + 44, data2, new NullEscherSerializationListener());
        }
        if (this._remainingData == null) {
            this._remainingData = new byte[0];
        }
        System.arraycopy(this._remainingData, 0, data2, offset + 44 + bytesWritten, this._remainingData.length);
        int pos = offset + 8 + 36 + this._remainingData.length + bytesWritten;
        listener.afterRecordSerialize(pos, this.getRecordId(), pos - offset, this);
        return pos - offset;
    }

    public int getRecordSize() {
        int field_12_size = 0;
        if (this.field_12_blipRecord != null) {
            field_12_size = this.field_12_blipRecord.getRecordSize();
        }
        int remaining_size = 0;
        if (this._remainingData != null) {
            remaining_size = this._remainingData.length;
        }
        return 44 + field_12_size + remaining_size;
    }

    public String getRecordName() {
        return "BSE";
    }

    public byte getBlipTypeWin32() {
        return this.field_1_blipTypeWin32;
    }

    public void setBlipTypeWin32(byte blipTypeWin32) {
        this.field_1_blipTypeWin32 = blipTypeWin32;
    }

    public byte getBlipTypeMacOS() {
        return this.field_2_blipTypeMacOS;
    }

    public void setBlipTypeMacOS(byte blipTypeMacOS) {
        this.field_2_blipTypeMacOS = blipTypeMacOS;
    }

    public byte[] getUid() {
        return this.field_3_uid;
    }

    public void setUid(byte[] uid) {
        this.field_3_uid = uid;
    }

    public short getTag() {
        return this.field_4_tag;
    }

    public void setTag(short tag) {
        this.field_4_tag = tag;
    }

    public int getSize() {
        return this.field_5_size;
    }

    public void setSize(int size) {
        this.field_5_size = size;
    }

    public int getRef() {
        return this.field_6_ref;
    }

    public void setRef(int ref) {
        this.field_6_ref = ref;
    }

    public int getOffset() {
        return this.field_7_offset;
    }

    public void setOffset(int offset) {
        this.field_7_offset = offset;
    }

    public byte getUsage() {
        return this.field_8_usage;
    }

    public void setUsage(byte usage) {
        this.field_8_usage = usage;
    }

    public byte getName() {
        return this.field_9_name;
    }

    public void setName(byte name) {
        this.field_9_name = name;
    }

    public byte getUnused2() {
        return this.field_10_unused2;
    }

    public void setUnused2(byte unused2) {
        this.field_10_unused2 = unused2;
    }

    public byte getUnused3() {
        return this.field_11_unused3;
    }

    public void setUnused3(byte unused3) {
        this.field_11_unused3 = unused3;
    }

    public EscherBlipRecord getBlipRecord() {
        return this.field_12_blipRecord;
    }

    public void setBlipRecord(EscherBlipRecord blipRecord) {
        this.field_12_blipRecord = blipRecord;
    }

    public byte[] getRemainingData() {
        return this._remainingData;
    }

    public void setRemainingData(byte[] remainingData) {
        this._remainingData = remainingData;
    }

    public String toString() {
        String extraData = this._remainingData == null ? null : HexDump.toHex(this._remainingData, 32);
        return this.getClass().getName() + ":" + '\n' + "  RecordId: 0x" + HexDump.toHex((short)-4089) + '\n' + "  Version: 0x" + HexDump.toHex(this.getVersion()) + '\n' + "  Instance: 0x" + HexDump.toHex(this.getInstance()) + '\n' + "  BlipTypeWin32: " + this.field_1_blipTypeWin32 + '\n' + "  BlipTypeMacOS: " + this.field_2_blipTypeMacOS + '\n' + "  SUID: " + (this.field_3_uid == null ? "" : HexDump.toHex(this.field_3_uid)) + '\n' + "  Tag: " + this.field_4_tag + '\n' + "  Size: " + this.field_5_size + '\n' + "  Ref: " + this.field_6_ref + '\n' + "  Offset: " + this.field_7_offset + '\n' + "  Usage: " + this.field_8_usage + '\n' + "  Name: " + this.field_9_name + '\n' + "  Unused2: " + this.field_10_unused2 + '\n' + "  Unused3: " + this.field_11_unused3 + '\n' + "  blipRecord: " + this.field_12_blipRecord + '\n' + "  Extra Data:" + '\n' + extraData;
    }

    public String toXml(String tab) {
        StringBuilder builder = new StringBuilder();
        builder.append(tab).append(this.formatXmlRecordHeader(this.getClass().getSimpleName(), HexDump.toHex(this.getRecordId()), HexDump.toHex(this.getVersion()), HexDump.toHex(this.getInstance()))).append(tab).append("\t").append("<BlipTypeWin32>").append(this.field_1_blipTypeWin32).append("</BlipTypeWin32>\n").append(tab).append("\t").append("<BlipTypeMacOS>").append(this.field_2_blipTypeMacOS).append("</BlipTypeMacOS>\n").append(tab).append("\t").append("<SUID>").append(this.field_3_uid == null ? "" : HexDump.toHex(this.field_3_uid)).append("</SUID>\n").append(tab).append("\t").append("<Tag>").append(this.field_4_tag).append("</Tag>\n").append(tab).append("\t").append("<Size>").append(this.field_5_size).append("</Size>\n").append(tab).append("\t").append("<Ref>").append(this.field_6_ref).append("</Ref>\n").append(tab).append("\t").append("<Offset>").append(this.field_7_offset).append("</Offset>\n").append(tab).append("\t").append("<Usage>").append(this.field_8_usage).append("</Usage>\n").append(tab).append("\t").append("<Name>").append(this.field_9_name).append("</Name>\n").append(tab).append("\t").append("<Unused2>").append(this.field_10_unused2).append("</Unused2>\n").append(tab).append("\t").append("<Unused3>").append(this.field_11_unused3).append("</Unused3>\n");
        builder.append(tab).append("</").append(this.getClass().getSimpleName()).append(">\n");
        return builder.toString();
    }

    public static String getBlipType(byte b) {
        switch (b) {
            case 0: {
                return " ERROR";
            }
            case 1: {
                return " UNKNOWN";
            }
            case 2: {
                return " EMF";
            }
            case 3: {
                return " WMF";
            }
            case 4: {
                return " PICT";
            }
            case 5: {
                return " JPEG";
            }
            case 6: {
                return " PNG";
            }
            case 7: {
                return " DIB";
            }
        }
        if (b < 32) {
            return " NotKnown";
        }
        return " Client";
    }
}

