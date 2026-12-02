/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam;

import java.net.URI;

public interface JSourcePosition {
    public int getColumn();

    public int getLine();

    public URI getSourceURI();
}

