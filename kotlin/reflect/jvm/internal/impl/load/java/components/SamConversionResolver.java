/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.components;

public interface SamConversionResolver {

    public static final class Empty
    implements SamConversionResolver {
        public static final Empty INSTANCE;

        private Empty() {
        }

        static {
            Empty empty;
            INSTANCE = empty = new Empty();
        }
    }
}

