/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.hpsf.Array;
import org.apache.poi.hpsf.Blob;
import org.apache.poi.hpsf.ClipboardData;
import org.apache.poi.hpsf.CodePageString;
import org.apache.poi.hpsf.Currency;
import org.apache.poi.hpsf.Date;
import org.apache.poi.hpsf.Decimal;
import org.apache.poi.hpsf.Filetime;
import org.apache.poi.hpsf.GUID;
import org.apache.poi.hpsf.IndirectPropertyName;
import org.apache.poi.hpsf.UnicodeString;
import org.apache.poi.hpsf.VariantBool;
import org.apache.poi.hpsf.Vector;
import org.apache.poi.hpsf.VersionedStream;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

@Internal
class TypedPropertyValue {
    private static final POILogger logger = POILogFactory.getLogger(TypedPropertyValue.class);
    private int _type;
    private Object _value;

    TypedPropertyValue() {
    }

    TypedPropertyValue(byte[] data2, int startOffset) {
        this.read(data2, startOffset);
    }

    TypedPropertyValue(int type2, Object value) {
        this._type = type2;
        this._value = value;
    }

    Object getValue() {
        return this._value;
    }

    int read(byte[] data2, int startOffset) {
        int offset = startOffset;
        this._type = LittleEndian.getShort(data2, offset);
        short padding = LittleEndian.getShort(data2, offset += 2);
        offset += 2;
        if (padding != 0) {
            logger.log(5, "TypedPropertyValue padding at offset " + offset + " MUST be 0, but it's value is " + padding);
        }
        offset += this.readValue(data2, offset);
        return offset - startOffset;
    }

    int readValue(byte[] data2, int offset) {
        switch (this._type) {
            case 0: 
            case 1: {
                this._value = null;
                return 0;
            }
            case 2: {
                this._value = LittleEndian.getShort(data2, offset);
                return 4;
            }
            case 3: {
                this._value = LittleEndian.getInt(data2, offset);
                return 4;
            }
            case 4: {
                this._value = LittleEndian.getShort(data2, offset);
                return 4;
            }
            case 5: {
                this._value = LittleEndian.getDouble(data2, offset);
                return 8;
            }
            case 6: {
                this._value = new Currency(data2, offset);
                return 8;
            }
            case 7: {
                this._value = new Date(data2, offset);
                return 8;
            }
            case 8: {
                this._value = new CodePageString(data2, offset);
                return ((CodePageString)this._value).getSize();
            }
            case 10: {
                this._value = LittleEndian.getUInt(data2, offset);
                return 4;
            }
            case 11: {
                this._value = new VariantBool(data2, offset);
                return 2;
            }
            case 14: {
                this._value = new Decimal(data2, offset);
                return 16;
            }
            case 16: {
                this._value = data2[offset];
                return 1;
            }
            case 17: {
                this._value = LittleEndian.getUByte(data2, offset);
                return 2;
            }
            case 18: {
                this._value = LittleEndian.getUShort(data2, offset);
                return 4;
            }
            case 19: {
                this._value = LittleEndian.getUInt(data2, offset);
                return 4;
            }
            case 20: {
                this._value = LittleEndian.getLong(data2, offset);
                return 8;
            }
            case 21: {
                this._value = LittleEndian.getByteArray(data2, offset, 8);
                return 8;
            }
            case 22: {
                this._value = LittleEndian.getInt(data2, offset);
                return 4;
            }
            case 23: {
                this._value = LittleEndian.getUInt(data2, offset);
                return 4;
            }
            case 30: {
                this._value = new CodePageString(data2, offset);
                return ((CodePageString)this._value).getSize();
            }
            case 31: {
                this._value = new UnicodeString(data2, offset);
                return ((UnicodeString)this._value).getSize();
            }
            case 64: {
                this._value = new Filetime(data2, offset);
                return 8;
            }
            case 65: {
                this._value = new Blob(data2, offset);
                return ((Blob)this._value).getSize();
            }
            case 66: 
            case 67: 
            case 68: 
            case 69: {
                this._value = new IndirectPropertyName(data2, offset);
                return ((IndirectPropertyName)this._value).getSize();
            }
            case 70: {
                this._value = new Blob(data2, offset);
                return ((Blob)this._value).getSize();
            }
            case 71: {
                this._value = new ClipboardData(data2, offset);
                return ((ClipboardData)this._value).getSize();
            }
            case 72: {
                this._value = new GUID(data2, offset);
                return 16;
            }
            case 73: {
                this._value = new VersionedStream(data2, offset);
                return ((VersionedStream)this._value).getSize();
            }
            case 4098: 
            case 4099: 
            case 4100: 
            case 4101: 
            case 4102: 
            case 4103: 
            case 4104: 
            case 4106: 
            case 4107: 
            case 4108: 
            case 4112: 
            case 4113: 
            case 4114: 
            case 4115: 
            case 4116: 
            case 4117: 
            case 4126: 
            case 4127: 
            case 4160: 
            case 4167: 
            case 4168: {
                this._value = new Vector((short)(this._type & 0xFFF));
                return ((Vector)this._value).read(data2, offset);
            }
            case 8194: 
            case 8195: 
            case 8196: 
            case 8197: 
            case 8198: 
            case 8199: 
            case 8200: 
            case 8202: 
            case 8203: 
            case 8204: 
            case 8206: 
            case 8208: 
            case 8209: 
            case 8210: 
            case 8211: 
            case 8214: 
            case 8215: {
                this._value = new Array();
                return ((Array)this._value).read(data2, offset);
            }
        }
        throw new UnsupportedOperationException("Unknown (possibly, incorrect) TypedPropertyValue type: " + this._type);
    }

    int readValuePadded(byte[] data2, int offset) {
        int nonPadded = this.readValue(data2, offset);
        return (nonPadded & 3) == 0 ? nonPadded : nonPadded + (4 - (nonPadded & 3));
    }
}

