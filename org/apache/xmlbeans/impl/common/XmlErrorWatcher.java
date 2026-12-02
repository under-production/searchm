/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.common;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import org.apache.xmlbeans.XmlError;

public class XmlErrorWatcher
extends AbstractCollection {
    private Collection _underlying;
    private XmlError _firstError;

    public XmlErrorWatcher(Collection underlying) {
        this._underlying = underlying;
    }

    public boolean add(Object o) {
        if (this._firstError == null && o instanceof XmlError && ((XmlError)o).getSeverity() == 0) {
            this._firstError = (XmlError)o;
        }
        if (this._underlying == null) {
            return false;
        }
        return this._underlying.add(o);
    }

    public Iterator iterator() {
        if (this._underlying == null) {
            return Collections.EMPTY_LIST.iterator();
        }
        return this._underlying.iterator();
    }

    public int size() {
        if (this._underlying == null) {
            return 0;
        }
        return this._underlying.size();
    }

    public boolean hasError() {
        return this._firstError != null;
    }

    public XmlError firstError() {
        return this._firstError;
    }
}

