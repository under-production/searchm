/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.utils.NumberWithRadix;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class NumbersKt {
    @NotNull
    public static final NumberWithRadix extractRadix(@NotNull String value) {
        NumberWithRadix numberWithRadix;
        Intrinsics.checkParameterIsNotNull(value, "value");
        if (StringsKt.startsWith$default(value, "0x", false, 2, null) || StringsKt.startsWith$default(value, "0X", false, 2, null)) {
            String string = value;
            int n = 2;
            String string2 = string.substring(n);
            Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.String).substring(startIndex)");
            String string3 = string2;
            int n2 = 16;
            String string4 = string3;
            numberWithRadix = new NumberWithRadix(string4, n2);
        } else if (StringsKt.startsWith$default(value, "0b", false, 2, null) || StringsKt.startsWith$default(value, "0B", false, 2, null)) {
            String string = value;
            int n = 2;
            String string5 = string.substring(n);
            Intrinsics.checkExpressionValueIsNotNull(string5, "(this as java.lang.String).substring(startIndex)");
            String string6 = string5;
            int n3 = 2;
            String string7 = string6;
            numberWithRadix = new NumberWithRadix(string7, n3);
        } else {
            numberWithRadix = new NumberWithRadix(value, 10);
        }
        return numberWithRadix;
    }
}

