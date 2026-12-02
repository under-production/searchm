/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.ValidationContext;
import org.apache.xmlbeans.impl.values.JavaBooleanHolder;

public abstract class JavaBooleanHolderEx
extends JavaBooleanHolder {
    private SchemaType _schemaType;

    public SchemaType schemaType() {
        return this._schemaType;
    }

    public static boolean validateLexical(String v, SchemaType sType, ValidationContext context) {
        boolean b = JavaBooleanHolder.validateLexical(v, context);
        JavaBooleanHolderEx.validatePattern(v, sType, context);
        return b;
    }

    public static void validatePattern(String v, SchemaType sType, ValidationContext context) {
        if (!sType.matchPatternFacet(v)) {
            context.invalid("cvc-datatype-valid.1.1", new Object[]{"boolean", v, QNameHelper.readable(sType)});
        }
    }

    public JavaBooleanHolderEx(SchemaType type2, boolean complex) {
        this._schemaType = type2;
        this.initComplexType(complex, false);
    }

    protected void set_text(String s) {
        if (this._validateOnSet()) {
            JavaBooleanHolderEx.validatePattern(s, this._schemaType, _voorVc);
        }
        super.set_text(s);
    }

    protected void validate_simpleval(String lexical, ValidationContext ctx) {
        JavaBooleanHolderEx.validateLexical(lexical, this.schemaType(), ctx);
    }
}

