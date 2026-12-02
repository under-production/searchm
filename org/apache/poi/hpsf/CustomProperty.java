/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.hpsf.MutableProperty;
import org.apache.poi.hpsf.Property;

public class CustomProperty
extends MutableProperty {
    private String name;

    public CustomProperty() {
        this.name = null;
    }

    public CustomProperty(Property property) {
        this(property, null);
    }

    public CustomProperty(Property property, String name) {
        super(property);
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean equalsContents(Object o) {
        CustomProperty c = (CustomProperty)o;
        String name1 = c.getName();
        String name2 = this.getName();
        boolean equalNames = true;
        equalNames = name1 == null ? name2 == null : name1.equals(name2);
        return equalNames && c.getID() == this.getID() && c.getType() == this.getType() && c.getValue().equals(this.getValue());
    }

    public int hashCode() {
        return (int)this.getID();
    }
}

