/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model;

import org.apache.poi.util.Internal;
import org.apache.poi.xslf.usermodel.XSLFSimpleShape;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@Internal
public abstract class PropertyFetcher<T> {
    private T _value;

    public abstract boolean fetch(XSLFSimpleShape var1);

    public T getValue() {
        return this._value;
    }

    public void setValue(T val) {
        this._value = val;
    }
}

