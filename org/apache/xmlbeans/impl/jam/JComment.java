/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam;

import org.apache.xmlbeans.impl.jam.JElement;
import org.apache.xmlbeans.impl.jam.JSourcePosition;

public interface JComment
extends JElement {
    public String getText();

    public JSourcePosition getSourcePosition();
}

