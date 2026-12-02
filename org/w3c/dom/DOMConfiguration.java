/*
 * Decompiled with CFR 0.152.
 */
package org.w3c.dom;

import org.w3c.dom.DOMStringList;

public interface DOMConfiguration {
    public boolean canSetParameter(String var1, Object var2);

    public Object getParameter(String var1);

    public DOMStringList getParameterNames();

    public void setParameter(String var1, Object var2);
}

