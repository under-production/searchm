/*
 * Decompiled with CFR 0.152.
 */
package org.dom4j.tree;

import java.util.Map;
import org.dom4j.Element;
import org.dom4j.tree.FlyweightProcessingInstruction;

public class DefaultProcessingInstruction
extends FlyweightProcessingInstruction {
    private Element parent;

    public DefaultProcessingInstruction(String target, Map values2) {
        super(target, values2);
    }

    public DefaultProcessingInstruction(String target, String values2) {
        super(target, values2);
    }

    public DefaultProcessingInstruction(Element parent, String target, String values2) {
        super(target, values2);
        this.parent = parent;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public void setText(String text) {
        this.text = text;
        this.values = this.parseValues(text);
    }

    public void setValues(Map values2) {
        this.values = values2;
        this.text = this.toString(values2);
    }

    public void setValue(String name, String value) {
        this.values.put(name, value);
    }

    public Element getParent() {
        return this.parent;
    }

    public void setParent(Element parent) {
        this.parent = parent;
    }

    public boolean supportsParent() {
        return true;
    }

    public boolean isReadOnly() {
        return false;
    }
}

