/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class ModuleMappingKt {
    private static final String internalNameOf(String packageFqName, String className) {
        CharSequence charSequence = packageFqName;
        return charSequence.length() == 0 ? className : StringsKt.replace$default(packageFqName, '.', '/', false, 4, null) + "/" + className;
    }

    @NotNull
    public static final /* synthetic */ String access$internalNameOf(@NotNull String packageFqName, @NotNull String className) {
        return ModuleMappingKt.internalNameOf(packageFqName, className);
    }
}

