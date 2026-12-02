/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam;

import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JInvokable;

public interface JMethod
extends JInvokable {
    public JClass getReturnType();

    public boolean isFinal();

    public boolean isStatic();

    public boolean isAbstract();

    public boolean isNative();

    public boolean isSynchronized();

    public String getQualifiedName();
}

