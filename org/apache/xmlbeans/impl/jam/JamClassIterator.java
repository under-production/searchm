/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam;

import java.util.Iterator;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JamClassLoader;

public class JamClassIterator
implements Iterator {
    private JamClassLoader mLoader;
    private String[] mClassNames;
    private int mIndex = 0;

    public JamClassIterator(JamClassLoader loader, String[] classes2) {
        if (loader == null) {
            throw new IllegalArgumentException("null loader");
        }
        if (classes2 == null) {
            throw new IllegalArgumentException("null classes");
        }
        this.mLoader = loader;
        this.mClassNames = classes2;
    }

    public JClass nextClass() {
        if (!this.hasNext()) {
            throw new IndexOutOfBoundsException();
        }
        ++this.mIndex;
        return this.mLoader.loadClass(this.mClassNames[this.mIndex - 1]);
    }

    public boolean hasNext() {
        return this.mIndex < this.mClassNames.length;
    }

    public Object next() {
        return this.nextClass();
    }

    public int getSize() {
        return this.mClassNames.length;
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}

