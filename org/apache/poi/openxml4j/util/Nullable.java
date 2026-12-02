/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.util;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class Nullable<E> {
    private E value;

    public Nullable() {
    }

    public Nullable(E value) {
        this.value = value;
    }

    public E getValue() {
        return this.value;
    }

    public boolean hasValue() {
        return this.value != null;
    }

    public void nullify() {
        this.value = null;
    }
}

