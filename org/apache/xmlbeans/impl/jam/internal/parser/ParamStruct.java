/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam.internal.parser;

import org.apache.xmlbeans.impl.jam.mutable.MInvokable;
import org.apache.xmlbeans.impl.jam.mutable.MParameter;

class ParamStruct {
    private String mName;
    private String mType;

    public ParamStruct(String type2, String name) {
        this.init(type2, name);
    }

    public void init(String type2, String name) {
        this.mType = type2;
        this.mName = name;
    }

    public MParameter createParameter(MInvokable e) {
        if (e == null) {
            throw new IllegalArgumentException("null invokable");
        }
        MParameter param = e.addNewParameter();
        param.setSimpleName(this.mName);
        param.setUnqualifiedType(this.mType);
        return param;
    }
}

