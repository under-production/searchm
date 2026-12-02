/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.schema;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public class XmlValueRef {
    XmlAnySimpleType _obj;
    SchemaType.Ref _typeref;
    Object _initVal;

    XmlValueRef(XmlAnySimpleType xobj) {
        if (xobj == null) {
            throw new IllegalArgumentException();
        }
        this._obj = xobj;
    }

    XmlValueRef(SchemaType.Ref typeref, Object initVal) {
        if (typeref == null) {
            throw new IllegalArgumentException();
        }
        this._typeref = typeref;
        this._initVal = initVal;
    }

    synchronized XmlAnySimpleType get() {
        if (this._obj == null) {
            SchemaType type2 = this._typeref.get();
            if (type2.getSimpleVariety() != 3) {
                this._obj = type2.newValue(this._initVal);
            } else {
                ArrayList<XmlAnySimpleType> actualVals = new ArrayList<XmlAnySimpleType>();
                Iterator i = ((List)this._initVal).iterator();
                while (i.hasNext()) {
                    XmlValueRef ref = (XmlValueRef)i.next();
                    actualVals.add(ref.get());
                }
                this._obj = type2.newValue(actualVals);
            }
        }
        return this._obj;
    }
}

