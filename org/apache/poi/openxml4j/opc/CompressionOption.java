/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.opc;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum CompressionOption {
    FAST(1),
    MAXIMUM(9),
    NORMAL(-1),
    NOT_COMPRESSED(0);

    private final int value;

    private CompressionOption(int value) {
        this.value = value;
    }

    public int value() {
        return this.value;
    }
}

