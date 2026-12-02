/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ddf;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.InflaterInputStream;
import org.apache.poi.ddf.EscherBlipRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.ddf.EscherSerializationListener;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

public final class EscherMetafileBlip
extends EscherBlipRecord {
    private static final POILogger log = POILogFactory.getLogger(EscherMetafileBlip.class);
    public static final short RECORD_ID_EMF = -4070;
    public static final short RECORD_ID_WMF = -4069;
    public static final short RECORD_ID_PICT = -4068;
    public static final short SIGNATURE_EMF = 15680;
    public static final short SIGNATURE_WMF = 8544;
    public static final short SIGNATURE_PICT = 21536;
    private static final int HEADER_SIZE = 8;
    private byte[] field_1_UID;
    private byte[] field_2_UID;
    private int field_2_cb;
    private int field_3_rcBounds_x1;
    private int field_3_rcBounds_y1;
    private int field_3_rcBounds_x2;
    private int field_3_rcBounds_y2;
    private int field_4_ptSize_w;
    private int field_4_ptSize_h;
    private int field_5_cbSave;
    private byte field_6_fCompression;
    private byte field_7_fFilter;
    private byte[] raw_pictureData;
    private byte[] remainingData;

    public int fillFields(byte[] data2, int offset, EscherRecordFactory recordFactory) {
        int bytesAfterHeader = this.readHeader(data2, offset);
        int pos = offset + 8;
        this.field_1_UID = new byte[16];
        System.arraycopy(data2, pos, this.field_1_UID, 0, 16);
        pos += 16;
        if ((this.getOptions() ^ this.getSignature()) == 16) {
            this.field_2_UID = new byte[16];
            System.arraycopy(data2, pos, this.field_2_UID, 0, 16);
            pos += 16;
        }
        this.field_2_cb = LittleEndian.getInt(data2, pos);
        this.field_3_rcBounds_x1 = LittleEndian.getInt(data2, pos += 4);
        this.field_3_rcBounds_y1 = LittleEndian.getInt(data2, pos += 4);
        this.field_3_rcBounds_x2 = LittleEndian.getInt(data2, pos += 4);
        this.field_3_rcBounds_y2 = LittleEndian.getInt(data2, pos += 4);
        this.field_4_ptSize_w = LittleEndian.getInt(data2, pos += 4);
        this.field_4_ptSize_h = LittleEndian.getInt(data2, pos += 4);
        this.field_5_cbSave = LittleEndian.getInt(data2, pos += 4);
        this.field_6_fCompression = data2[pos += 4];
        this.field_7_fFilter = data2[++pos];
        this.raw_pictureData = new byte[this.field_5_cbSave];
        System.arraycopy(data2, ++pos, this.raw_pictureData, 0, this.field_5_cbSave);
        this.field_pictureData = this.field_6_fCompression == 0 ? EscherMetafileBlip.inflatePictureData(this.raw_pictureData) : this.raw_pictureData;
        int remaining = bytesAfterHeader - (pos += this.field_5_cbSave) + offset + 8;
        if (remaining > 0) {
            this.remainingData = new byte[remaining];
            System.arraycopy(data2, pos, this.remainingData, 0, remaining);
        }
        return bytesAfterHeader + 8;
    }

    public int serialize(int offset, byte[] data2, EscherSerializationListener listener) {
        listener.beforeRecordSerialize(offset, this.getRecordId(), this);
        int pos = offset;
        LittleEndian.putShort(data2, pos, this.getOptions());
        LittleEndian.putShort(data2, pos += 2, this.getRecordId());
        LittleEndian.putInt(data2, pos += 2, this.getRecordSize() - 8);
        System.arraycopy(this.field_1_UID, 0, data2, pos += 4, this.field_1_UID.length);
        pos += this.field_1_UID.length;
        if ((this.getOptions() ^ this.getSignature()) == 16) {
            System.arraycopy(this.field_2_UID, 0, data2, pos, this.field_2_UID.length);
            pos += this.field_2_UID.length;
        }
        LittleEndian.putInt(data2, pos, this.field_2_cb);
        LittleEndian.putInt(data2, pos += 4, this.field_3_rcBounds_x1);
        LittleEndian.putInt(data2, pos += 4, this.field_3_rcBounds_y1);
        LittleEndian.putInt(data2, pos += 4, this.field_3_rcBounds_x2);
        LittleEndian.putInt(data2, pos += 4, this.field_3_rcBounds_y2);
        LittleEndian.putInt(data2, pos += 4, this.field_4_ptSize_w);
        LittleEndian.putInt(data2, pos += 4, this.field_4_ptSize_h);
        LittleEndian.putInt(data2, pos += 4, this.field_5_cbSave);
        data2[pos += 4] = this.field_6_fCompression;
        data2[++pos] = this.field_7_fFilter;
        System.arraycopy(this.raw_pictureData, 0, data2, ++pos, this.raw_pictureData.length);
        pos += this.raw_pictureData.length;
        if (this.remainingData != null) {
            System.arraycopy(this.remainingData, 0, data2, pos, this.remainingData.length);
            pos += this.remainingData.length;
        }
        listener.afterRecordSerialize(offset + this.getRecordSize(), this.getRecordId(), this.getRecordSize(), this);
        return this.getRecordSize();
    }

    private static byte[] inflatePictureData(byte[] data2) {
        try {
            int readBytes;
            InflaterInputStream in = new InflaterInputStream(new ByteArrayInputStream(data2));
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            while ((readBytes = in.read(buf)) > 0) {
                out.write(buf, 0, readBytes);
            }
            return out.toByteArray();
        }
        catch (IOException e) {
            log.log(5, (Object)"Possibly corrupt compression or non-compressed data", e);
            return data2;
        }
    }

    public int getRecordSize() {
        int size = 58 + this.raw_pictureData.length;
        if (this.remainingData != null) {
            size += this.remainingData.length;
        }
        if ((this.getOptions() ^ this.getSignature()) == 16) {
            size += this.field_2_UID.length;
        }
        return size;
    }

    public byte[] getUID() {
        return this.field_1_UID;
    }

    public void setUID(byte[] uid) {
        this.field_1_UID = uid;
    }

    public byte[] getPrimaryUID() {
        return this.field_2_UID;
    }

    public void setPrimaryUID(byte[] primaryUID) {
        this.field_2_UID = primaryUID;
    }

    public int getUncompressedSize() {
        return this.field_2_cb;
    }

    public void setUncompressedSize(int uncompressedSize) {
        this.field_2_cb = uncompressedSize;
    }

    public Rectangle getBounds() {
        return new Rectangle(this.field_3_rcBounds_x1, this.field_3_rcBounds_y1, this.field_3_rcBounds_x2 - this.field_3_rcBounds_x1, this.field_3_rcBounds_y2 - this.field_3_rcBounds_y1);
    }

    public void setBounds(Rectangle bounds) {
        this.field_3_rcBounds_x1 = bounds.x;
        this.field_3_rcBounds_y1 = bounds.y;
        this.field_3_rcBounds_x2 = bounds.x + bounds.width;
        this.field_3_rcBounds_y2 = bounds.y + bounds.height;
    }

    public Dimension getSizeEMU() {
        return new Dimension(this.field_4_ptSize_w, this.field_4_ptSize_h);
    }

    public void setSizeEMU(Dimension sizeEMU) {
        this.field_4_ptSize_w = sizeEMU.width;
        this.field_4_ptSize_h = sizeEMU.height;
    }

    public int getCompressedSize() {
        return this.field_5_cbSave;
    }

    public void setCompressedSize(int compressedSize) {
        this.field_5_cbSave = compressedSize;
    }

    public boolean isCompressed() {
        return this.field_6_fCompression == 0;
    }

    public void setCompressed(boolean compressed) {
        this.field_6_fCompression = (byte)(compressed ? 0 : -2);
    }

    public byte[] getRemainingData() {
        return this.remainingData;
    }

    public String toString() {
        String extraData = "";
        return this.getClass().getName() + ":" + '\n' + "  RecordId: 0x" + HexDump.toHex(this.getRecordId()) + '\n' + "  Version: 0x" + HexDump.toHex(this.getVersion()) + '\n' + "  Instance: 0x" + HexDump.toHex(this.getInstance()) + '\n' + "  UID: 0x" + HexDump.toHex(this.field_1_UID) + '\n' + (this.field_2_UID == null ? "" : "  UID2: 0x" + HexDump.toHex(this.field_2_UID) + '\n') + "  Uncompressed Size: " + HexDump.toHex(this.field_2_cb) + '\n' + "  Bounds: " + this.getBounds() + '\n' + "  Size in EMU: " + this.getSizeEMU() + '\n' + "  Compressed Size: " + HexDump.toHex(this.field_5_cbSave) + '\n' + "  Compression: " + HexDump.toHex(this.field_6_fCompression) + '\n' + "  Filter: " + HexDump.toHex(this.field_7_fFilter) + '\n' + "  Extra Data:" + '\n' + extraData + (this.remainingData == null ? null : "\n Remaining Data: " + HexDump.toHex(this.remainingData, 32));
    }

    public String toXml(String tab) {
        String extraData = "";
        StringBuilder builder = new StringBuilder();
        builder.append(tab).append(this.formatXmlRecordHeader(this.getClass().getSimpleName(), HexDump.toHex(this.getRecordId()), HexDump.toHex(this.getVersion()), HexDump.toHex(this.getInstance()))).append(tab).append("\t").append("<UID>0x").append(HexDump.toHex(this.field_1_UID) + '\n' + (this.field_2_UID == null ? "" : "  UID2: 0x" + HexDump.toHex(this.field_2_UID) + '\n')).append("</UID>\n").append(tab).append("\t").append("<UncompressedSize>0x").append(HexDump.toHex(this.field_2_cb)).append("</UncompressedSize>\n").append(tab).append("\t").append("<Bounds>").append(this.getBounds()).append("</Bounds>\n").append(tab).append("\t").append("<SizeInEMU>").append(this.getSizeEMU()).append("</SizeInEMU>\n").append(tab).append("\t").append("<CompressedSize>0x").append(HexDump.toHex(this.field_5_cbSave)).append("</CompressedSize>\n").append(tab).append("\t").append("<Compression>0x").append(HexDump.toHex(this.field_6_fCompression)).append("</Compression>\n").append(tab).append("\t").append("<Filter>0x").append(HexDump.toHex(this.field_7_fFilter)).append("</Filter>\n").append(tab).append("\t").append("<ExtraData>").append(extraData).append("</ExtraData>\n").append(tab).append("\t").append("<RemainingData>0x").append(HexDump.toHex(this.remainingData, 32)).append("</RemainingData>\n");
        builder.append(tab).append("</").append(this.getClass().getSimpleName()).append(">\n");
        return builder.toString();
    }

    public short getSignature() {
        switch (this.getRecordId()) {
            case -4070: {
                return 15680;
            }
            case -4069: {
                return 8544;
            }
            case -4068: {
                return 21536;
            }
        }
        log.log(5, "Unknown metafile: " + this.getRecordId());
        return 0;
    }
}

