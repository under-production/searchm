/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam.internal.elements;

import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JPackage;
import org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl;
import org.apache.xmlbeans.impl.jam.internal.elements.ElementContext;

public final class UnresolvedClassImpl
extends BuiltinClassImpl {
    private String mPackageName;

    public UnresolvedClassImpl(String packageName, String simpleName2, ElementContext ctx) {
        super(ctx);
        if (packageName == null) {
            throw new IllegalArgumentException("null pkg");
        }
        this.mPackageName = packageName;
        this.reallySetSimpleName(simpleName2);
    }

    public String getQualifiedName() {
        return (this.mPackageName.length() > 0 ? this.mPackageName + '.' : "") + this.mSimpleName;
    }

    public String getFieldDescriptor() {
        return this.getQualifiedName();
    }

    public JPackage getContainingPackage() {
        return null;
    }

    public boolean isAssignableFrom(JClass c) {
        return false;
    }

    public boolean isUnresolvedType() {
        return true;
    }
}

