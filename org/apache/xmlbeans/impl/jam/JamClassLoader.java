/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam;

import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JPackage;

public interface JamClassLoader {
    public JClass loadClass(String var1);

    public JPackage getPackage(String var1);
}

