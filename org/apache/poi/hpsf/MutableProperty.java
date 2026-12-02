/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.poi.hpsf.Property;
import org.apache.poi.hpsf.TypeWriter;
import org.apache.poi.hpsf.VariantSupport;
import org.apache.poi.hpsf.WritingNotSupportedException;

public class MutableProperty
extends Property {
    public MutableProperty() {
    }

    public MutableProperty(Property p) {
        this.setID(p.getID());
        this.setType(p.getType());
        this.setValue(p.getValue());
    }

    public void setID(long id) {
        this.id = id;
    }

    public void setType(long type2) {
        this.type = type2;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public int write(OutputStream out, int codepage) throws IOException, WritingNotSupportedException {
        int length = 0;
        long variantType = this.getType();
        if (codepage == 1200 && variantType == 30L) {
            variantType = 31L;
        }
        length += TypeWriter.writeUIntToStream(out, variantType);
        return length += VariantSupport.write(out, variantType, this.getValue(), codepage);
    }
}

