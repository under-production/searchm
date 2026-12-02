/*
 * Decompiled with CFR 0.152.
 */
package org.dom4j.bean;

import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.bean.BeanAttributeList;
import org.dom4j.tree.AbstractAttribute;

public class BeanAttribute
extends AbstractAttribute {
    private final BeanAttributeList beanList;
    private final int index;

    public BeanAttribute(BeanAttributeList beanList, int index) {
        this.beanList = beanList;
        this.index = index;
    }

    public QName getQName() {
        return this.beanList.getQName(this.index);
    }

    public Element getParent() {
        return this.beanList.getParent();
    }

    public String getValue() {
        Object data2 = this.getData();
        return data2 != null ? data2.toString() : null;
    }

    public void setValue(String data2) {
        this.beanList.setData(this.index, data2);
    }

    public Object getData() {
        return this.beanList.getData(this.index);
    }

    public void setData(Object data2) {
        this.beanList.setData(this.index, data2);
    }
}

