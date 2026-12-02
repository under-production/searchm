/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.property;

import java.io.IOException;
import java.util.Iterator;
import org.apache.poi.poifs.property.Child;
import org.apache.poi.poifs.property.Property;

public interface Parent
extends Child {
    public Iterator getChildren();

    public void addChild(Property var1) throws IOException;

    public void setPreviousChild(Child var1);

    public void setNextChild(Child var1);
}

