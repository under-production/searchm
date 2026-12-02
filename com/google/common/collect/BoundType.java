/*
 * Decompiled with CFR 0.152.
 */
package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@GwtCompatible
public enum BoundType {
    OPEN{

        BoundType flip() {
            return CLOSED;
        }
    }
    ,
    CLOSED{

        BoundType flip() {
            return OPEN;
        }
    };


    static BoundType forBoolean(boolean inclusive) {
        return inclusive ? CLOSED : OPEN;
    }

    abstract BoundType flip();
}

