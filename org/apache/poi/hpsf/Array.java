/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.hpsf.IllegalPropertySetDataException;
import org.apache.poi.hpsf.TypedPropertyValue;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

@Internal
class Array {
    private ArrayHeader _header;
    private TypedPropertyValue[] _values;

    Array() {
    }

    Array(byte[] data2, int offset) {
        this.read(data2, offset);
    }

    int read(byte[] data2, int startOffset) {
        int offset = startOffset;
        this._header = new ArrayHeader(data2, offset);
        offset += this._header.getSize();
        long numberOfScalarsLong = this._header.getNumberOfScalarValues();
        if (numberOfScalarsLong > Integer.MAX_VALUE) {
            throw new UnsupportedOperationException("Sorry, but POI can't store array of properties with size of " + numberOfScalarsLong + " in memory");
        }
        int numberOfScalars = (int)numberOfScalarsLong;
        this._values = new TypedPropertyValue[numberOfScalars];
        int type2 = this._header._type;
        if (type2 == 12) {
            for (int i = 0; i < numberOfScalars; ++i) {
                TypedPropertyValue typedPropertyValue = new TypedPropertyValue();
                offset += typedPropertyValue.read(data2, offset);
            }
        } else {
            for (int i = 0; i < numberOfScalars; ++i) {
                TypedPropertyValue typedPropertyValue = new TypedPropertyValue(type2, null);
                offset += typedPropertyValue.readValuePadded(data2, offset);
            }
        }
        return offset - startOffset;
    }

    static class ArrayHeader {
        private ArrayDimension[] _dimensions;
        private int _type;

        ArrayHeader(byte[] data2, int startOffset) {
            int offset = startOffset;
            this._type = LittleEndian.getInt(data2, offset);
            long numDimensionsUnsigned = LittleEndian.getUInt(data2, offset += 4);
            offset += 4;
            if (1L > numDimensionsUnsigned || numDimensionsUnsigned > 31L) {
                throw new IllegalPropertySetDataException("Array dimension number " + numDimensionsUnsigned + " is not in [1; 31] range");
            }
            int numDimensions = (int)numDimensionsUnsigned;
            this._dimensions = new ArrayDimension[numDimensions];
            for (int i = 0; i < numDimensions; ++i) {
                this._dimensions[i] = new ArrayDimension(data2, offset);
                offset += 8;
            }
        }

        long getNumberOfScalarValues() {
            long result = 1L;
            for (ArrayDimension dimension : this._dimensions) {
                result *= dimension._size;
            }
            return result;
        }

        int getSize() {
            return 8 + this._dimensions.length * 8;
        }

        int getType() {
            return this._type;
        }
    }

    static class ArrayDimension {
        static final int SIZE = 8;
        private int _indexOffset;
        private long _size;

        ArrayDimension(byte[] data2, int offset) {
            this._size = LittleEndian.getUInt(data2, offset);
            this._indexOffset = LittleEndian.getInt(data2, offset + 4);
        }
    }
}

