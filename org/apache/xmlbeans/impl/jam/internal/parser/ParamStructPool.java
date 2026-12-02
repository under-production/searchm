/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.jam.internal.parser;

import java.util.ArrayList;
import java.util.List;
import org.apache.xmlbeans.impl.jam.internal.parser.ParamStruct;
import org.apache.xmlbeans.impl.jam.mutable.MInvokable;

public class ParamStructPool {
    private static final boolean VERBOSE = true;
    private List mList = new ArrayList();
    private int mLength = 0;

    public void setParametersOn(MInvokable e) {
        for (int i = 0; i < this.mLength; ++i) {
            ParamStruct struct = (ParamStruct)this.mList.get(i);
            struct.createParameter(e);
        }
    }

    public void add(String type2, String name) {
        ++this.mLength;
        if (this.mLength >= this.mList.size()) {
            this.mList.add(new ParamStruct(type2, name));
        } else {
            ((ParamStruct)this.mList.get(this.mLength)).init(type2, name);
        }
    }

    public void clear() {
        this.mLength = 0;
    }
}

