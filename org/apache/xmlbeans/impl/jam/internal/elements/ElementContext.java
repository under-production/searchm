/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam.internal.elements;

import org.apache.xmlbeans.impl.jam.JamClassLoader;
import org.apache.xmlbeans.impl.jam.annotation.AnnotationProxy;
import org.apache.xmlbeans.impl.jam.provider.JamLogger;

public interface ElementContext
extends JamLogger {
    public JamLogger getLogger();

    public JamClassLoader getClassLoader();

    public AnnotationProxy createAnnotationProxy(String var1);
}

