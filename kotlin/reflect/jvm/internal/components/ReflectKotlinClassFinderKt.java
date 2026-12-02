/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.components;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=2, d1={"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u00a8\u0006\u0003"}, d2={"toRuntimeFqName", "", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "descriptors.runtime"})
public final class ReflectKotlinClassFinderKt {
    private static final String toRuntimeFqName(@NotNull ClassId $receiver) {
        String string = $receiver.getRelativeClassName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "relativeClassName.asString()");
        String className = StringsKt.replace$default(string, '.', '$', false, 4, null);
        FqName fqName2 = $receiver.getPackageFqName();
        Intrinsics.checkExpressionValueIsNotNull(fqName2, "packageFqName");
        return fqName2.isRoot() ? className : $receiver.getPackageFqName() + '.' + className;
    }

    @NotNull
    public static final /* synthetic */ String access$toRuntimeFqName(@NotNull ClassId $receiver) {
        return ReflectKotlinClassFinderKt.toRuntimeFqName($receiver);
    }
}

