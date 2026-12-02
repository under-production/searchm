/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import org.jetbrains.annotations.NotNull;

public final class NewKotlinTypeCheckerKt {
    public static final boolean isClassType(@NotNull SimpleType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return $receiver.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor;
    }

    public static final boolean isSingleClassifierType(@NotNull SimpleType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return !KotlinTypeKt.isError($receiver) && !($receiver.getConstructor().getDeclarationDescriptor() instanceof TypeAliasDescriptor) && ($receiver.getConstructor().getDeclarationDescriptor() != null || $receiver instanceof CapturedType || $receiver instanceof NewCapturedType || $receiver instanceof DefinitelyNotNullType);
    }

    public static final boolean isIntersectionType(@NotNull SimpleType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return $receiver.getConstructor() instanceof IntersectionTypeConstructor;
    }
}

