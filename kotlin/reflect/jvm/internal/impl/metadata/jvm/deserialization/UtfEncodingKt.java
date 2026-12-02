/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class UtfEncodingKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final byte[] stringsToBytes(@NotNull String[] strings) {
        int n;
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        String[] $receiver$iv = strings;
        int sum$iv = 0;
        int n2 = $receiver$iv.length;
        for (n = 0; n < n2; ++n) {
            void it;
            String element$iv;
            String string = element$iv = $receiver$iv[n];
            int n3 = sum$iv;
            int n4 = it.length();
            sum$iv = n3 + n4;
        }
        int resultLength = sum$iv;
        byte[] result = new byte[resultLength];
        int i = 0;
        int n5 = strings.length;
        block1: for (n = 0; n < n5; ++n) {
            int it = 0;
            String s = strings[n];
            int n6 = s.length() - 1;
            if (it > n6) continue;
            while (true) {
                void si;
                result[i++] = (byte)s.charAt((int)si);
                if (si == n6) continue block1;
                ++si;
            }
        }
        int n7 = n2 = i == result.length ? 1 : 0;
        if (_Assertions.ENABLED && n2 == 0) {
            String string = "Should have reached the end";
            throw (Throwable)((Object)new AssertionError((Object)string));
        }
        return result;
    }
}

