/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam.internal.elements;

import org.apache.xmlbeans.impl.jam.JAnnotationValue;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.annotation.AnnotationProxy;
import org.apache.xmlbeans.impl.jam.internal.elements.ElementContext;
import org.apache.xmlbeans.impl.jam.internal.elements.ElementImpl;
import org.apache.xmlbeans.impl.jam.mutable.MAnnotation;
import org.apache.xmlbeans.impl.jam.visitor.JVisitor;
import org.apache.xmlbeans.impl.jam.visitor.MVisitor;

public final class AnnotationImpl
extends ElementImpl
implements MAnnotation {
    private AnnotationProxy mProxy;
    private Object mAnnotationInstance = null;
    private String mQualifiedName = null;

    AnnotationImpl(ElementContext ctx, AnnotationProxy proxy, String qualifiedName2) {
        super(ctx);
        if (proxy == null) {
            throw new IllegalArgumentException("null proxy");
        }
        if (qualifiedName2 == null) {
            throw new IllegalArgumentException("null qn");
        }
        this.mProxy = proxy;
        this.setSimpleName(qualifiedName2.substring(qualifiedName2.lastIndexOf(46) + 1));
        this.mQualifiedName = qualifiedName2;
    }

    public Object getProxy() {
        return this.mProxy;
    }

    public JAnnotationValue[] getValues() {
        return this.mProxy.getValues();
    }

    public JAnnotationValue getValue(String name) {
        return this.mProxy.getValue(name);
    }

    public Object getAnnotationInstance() {
        return this.mAnnotationInstance;
    }

    public void setAnnotationInstance(Object o) {
        this.mAnnotationInstance = o;
    }

    public void setSimpleValue(String name, Object value, JClass type2) {
        if (name == null) {
            throw new IllegalArgumentException("null name");
        }
        if (type2 == null) {
            throw new IllegalArgumentException("null type");
        }
        if (value == null) {
            throw new IllegalArgumentException("null value");
        }
        this.mProxy.setValue(name, value, type2);
    }

    public MAnnotation createNestedValue(String name, String annTypeName) {
        if (name == null) {
            throw new IllegalArgumentException("null name");
        }
        if (annTypeName == null) {
            throw new IllegalArgumentException("null typename");
        }
        AnnotationProxy p = this.getContext().createAnnotationProxy(annTypeName);
        AnnotationImpl out = new AnnotationImpl(this.getContext(), p, annTypeName);
        JClass type2 = this.getContext().getClassLoader().loadClass(annTypeName);
        this.mProxy.setValue(name, out, type2);
        return out;
    }

    public MAnnotation[] createNestedValueArray(String name, String annComponentTypeName, int dimensions) {
        if (name == null) {
            throw new IllegalArgumentException("null name");
        }
        if (annComponentTypeName == null) {
            throw new IllegalArgumentException("null typename");
        }
        if (dimensions < 0) {
            throw new IllegalArgumentException("dimensions = " + dimensions);
        }
        MAnnotation[] out = new MAnnotation[dimensions];
        for (int i = 0; i < out.length; ++i) {
            AnnotationProxy p = this.getContext().createAnnotationProxy(annComponentTypeName);
            out[i] = new AnnotationImpl(this.getContext(), p, annComponentTypeName);
        }
        JClass type2 = this.getContext().getClassLoader().loadClass("[L" + annComponentTypeName + ";");
        this.mProxy.setValue(name, out, type2);
        return out;
    }

    public String getQualifiedName() {
        return this.mQualifiedName;
    }

    public void accept(MVisitor visitor2) {
        visitor2.visit(this);
    }

    public void accept(JVisitor visitor2) {
        visitor2.visit(this);
    }
}

