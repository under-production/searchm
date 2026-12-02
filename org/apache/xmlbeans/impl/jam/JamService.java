/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam;

import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JamClassIterator;
import org.apache.xmlbeans.impl.jam.JamClassLoader;

public interface JamService {
    public JamClassLoader getClassLoader();

    public String[] getClassNames();

    public JamClassIterator getClasses();

    public JClass[] getAllClasses();
}

