/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class CapitalizeDecapitalizeKt {
    @NotNull
    public static final String decapitalizeSmart(@NotNull String $receiver, boolean asciiOnly) {
        Object v0;
        Function1<String, String> toLowerCase$;
        block4: {
            Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
            Function1<Integer, Boolean> isUpperCaseCharAt$ = new Function1<Integer, Boolean>($receiver, asciiOnly){
                final /* synthetic */ String receiver$0;
                final /* synthetic */ boolean $asciiOnly;

                public final boolean invoke(int index) {
                    boolean bl;
                    char c = this.receiver$0.charAt(index);
                    if (this.$asciiOnly) {
                        char c2 = c;
                        bl = 'A' <= c2 && 'Z' >= c2;
                    } else {
                        char c3 = c;
                        bl = Character.isUpperCase(c3);
                    }
                    return bl;
                }
                {
                    this.receiver$0 = string;
                    this.$asciiOnly = bl;
                    super(1);
                }
            };
            CharSequence charSequence = $receiver;
            if (charSequence.length() == 0 || !isUpperCaseCharAt$.invoke(0)) {
                return $receiver;
            }
            if ($receiver.length() == 1 || !isUpperCaseCharAt$.invoke(1)) {
                return asciiOnly ? CapitalizeDecapitalizeKt.decapitalizeAsciiOnly($receiver) : StringsKt.decapitalize($receiver);
            }
            toLowerCase$ = new Function1<String, String>(asciiOnly){
                final /* synthetic */ boolean $asciiOnly;

                @NotNull
                public final String invoke(@NotNull String string) {
                    String string2;
                    Intrinsics.checkParameterIsNotNull(string, "string");
                    if (this.$asciiOnly) {
                        string2 = CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(string);
                    } else {
                        String string3 = string;
                        String string4 = string3.toLowerCase();
                        string2 = string4;
                        Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).toLowerCase()");
                    }
                    return string2;
                }
                {
                    this.$asciiOnly = bl;
                    super(1);
                }
            };
            Iterable $receiver$iv = StringsKt.getIndices($receiver);
            for (Object element$iv : $receiver$iv) {
                int it = ((Number)element$iv).intValue();
                if (!(!isUpperCaseCharAt$.invoke(it))) continue;
                v0 = element$iv;
                break block4;
            }
            v0 = null;
        }
        Integer n = v0;
        if (n == null) {
            return toLowerCase$.invoke($receiver);
        }
        int secondWordStart = n - 1;
        String string = $receiver;
        int n2 = 0;
        Object object = toLowerCase$;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = string.substring(n2, secondWordStart);
        Intrinsics.checkExpressionValueIsNotNull(string2, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
        String string3 = string2;
        string = $receiver;
        stringBuilder = stringBuilder.append(object.invoke(string3));
        String string4 = string.substring(secondWordStart);
        Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.String).substring(startIndex)");
        object = string4;
        return stringBuilder.append((String)object).toString();
    }

    @NotNull
    public static final String capitalizeAsciiOnly(@NotNull String $receiver) {
        String string;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        CharSequence charSequence = $receiver;
        if (charSequence.length() == 0) {
            return $receiver;
        }
        char c = $receiver.charAt(0);
        char c2 = c;
        if ('a' <= c2 && 'z' >= c2) {
            c2 = c;
            c2 = Character.toUpperCase(c2);
            String string2 = $receiver;
            int n = 1;
            String string3 = string2.substring(n);
            Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).substring(startIndex)");
            string2 = string3;
            string = String.valueOf(c2) + string2;
        } else {
            string = $receiver;
        }
        return string;
    }

    @NotNull
    public static final String decapitalizeAsciiOnly(@NotNull String $receiver) {
        String string;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        CharSequence charSequence = $receiver;
        if (charSequence.length() == 0) {
            return $receiver;
        }
        char c = $receiver.charAt(0);
        char c2 = c;
        if ('A' <= c2 && 'Z' >= c2) {
            c2 = c;
            c2 = Character.toLowerCase(c2);
            String string2 = $receiver;
            int n = 1;
            String string3 = string2.substring(n);
            Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).substring(startIndex)");
            string2 = string3;
            string = String.valueOf(c2) + string2;
        } else {
            string = $receiver;
        }
        return string;
    }

    @NotNull
    public static final String toLowerCaseAsciiOnly(@NotNull String $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        StringBuilder builder = new StringBuilder($receiver.length());
        String string = $receiver;
        int n = string.length();
        for (int i = 0; i < n; ++i) {
            char c;
            char c2 = string.charAt(i);
            StringBuilder stringBuilder = builder;
            char c3 = c2;
            if ('A' <= c3 && 'Z' >= c3) {
                c3 = c2;
                StringBuilder stringBuilder2 = stringBuilder;
                char c4 = Character.toLowerCase(c3);
                stringBuilder = stringBuilder2;
                c = c4;
            } else {
                c = c2;
            }
            stringBuilder.append(c);
        }
        String string2 = builder.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "builder.toString()");
        return string2;
    }
}

