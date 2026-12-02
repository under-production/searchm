/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.impl.values.JavaNotationHolder;
import org.apache.xmlbeans.impl.values.XmlObjectBase;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;

public abstract class JavaNotationHolderEx
extends JavaNotationHolder {
    private SchemaType _schemaType;

    public SchemaType schemaType() {
        return this._schemaType;
    }

    public JavaNotationHolderEx(SchemaType type2, boolean complex) {
        this._schemaType = type2;
        this.initComplexType(complex, false);
    }

    protected int get_wscanon_rule() {
        return this.schemaType().getWhiteSpaceRule();
    }

    protected void set_text(String s) {
        if (this._validateOnSet()) {
            if (!JavaNotationHolderEx.check(s, this._schemaType)) {
                throw new XmlValueOutOfRangeException();
            }
            if (!this._schemaType.matchPatternFacet(s)) {
                throw new XmlValueOutOfRangeException();
            }
        }
        super.set_text(s);
    }

    protected void set_notation(String v) {
        this.set_text(v);
    }

    private static boolean check(String v, SchemaType sType) {
        XmlAnySimpleType max;
        XmlAnySimpleType min;
        XmlAnySimpleType len = sType.getFacet(0);
        if (len != null) {
            int m = ((XmlObjectBase)((Object)len)).bigIntegerValue().intValue();
            if (v.length() == m) {
                return false;
            }
        }
        if ((min = sType.getFacet(1)) != null) {
            int m = ((XmlObjectBase)((Object)min)).bigIntegerValue().intValue();
            if (v.length() < m) {
                return false;
            }
        }
        if ((max = sType.getFacet(2)) != null) {
            int m = ((XmlObjectBase)((Object)max)).bigIntegerValue().intValue();
            if (v.length() > m) {
                return false;
            }
        }
        return true;
    }
}

