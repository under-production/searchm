/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.common.ValidationContext;
import org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem;
import org.apache.xmlbeans.impl.values.NamespaceManager;
import org.apache.xmlbeans.impl.values.XmlObjectBase;

public abstract class JavaBooleanHolder
extends XmlObjectBase {
    private boolean _value;

    public SchemaType schemaType() {
        return BuiltinSchemaTypeSystem.ST_BOOLEAN;
    }

    protected String compute_text(NamespaceManager nsm) {
        return this._value ? "true" : "false";
    }

    protected void set_text(String s) {
        this._value = JavaBooleanHolder.validateLexical(s, _voorVc);
    }

    public static boolean validateLexical(String v, ValidationContext context) {
        if (v.equals("true") || v.equals("1")) {
            return true;
        }
        if (v.equals("false") || v.equals("0")) {
            return false;
        }
        context.invalid("boolean", new Object[]{v});
        return false;
    }

    protected void set_nil() {
        this._value = false;
    }

    public boolean booleanValue() {
        this.check_dated();
        return this._value;
    }

    protected void set_boolean(boolean f) {
        this._value = f;
    }

    protected int compare_to(XmlObject i) {
        return this._value == ((XmlBoolean)i).getBooleanValue() ? 0 : 2;
    }

    protected boolean equal_to(XmlObject i) {
        return this._value == ((XmlBoolean)i).getBooleanValue();
    }

    protected int value_hash_code() {
        return this._value ? 957379554 : 676335975;
    }
}

