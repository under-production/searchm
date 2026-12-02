/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypeWithEnhancement;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SimpleTypeWithEnhancement;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancement;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TypeWithEnhancementKt {
    @Nullable
    public static final KotlinType getEnhancement(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        KotlinType kotlinType = $receiver;
        return kotlinType instanceof TypeWithEnhancement ? ((TypeWithEnhancement)((Object)$receiver)).getEnhancement() : null;
    }

    @NotNull
    public static final KotlinType unwrapEnhancement(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        KotlinType kotlinType = TypeWithEnhancementKt.getEnhancement($receiver);
        if (kotlinType == null) {
            kotlinType = $receiver;
        }
        return kotlinType;
    }

    @NotNull
    public static final UnwrappedType inheritEnhancement(@NotNull UnwrappedType $receiver, @NotNull KotlinType origin) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(origin, "origin");
        return TypeWithEnhancementKt.wrapEnhancement($receiver, TypeWithEnhancementKt.getEnhancement(origin));
    }

    @NotNull
    public static final UnwrappedType wrapEnhancement(@NotNull UnwrappedType $receiver, @Nullable KotlinType enhancement2) {
        UnwrappedType unwrappedType;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        if (enhancement2 == null) {
            return $receiver;
        }
        UnwrappedType unwrappedType2 = $receiver;
        if (unwrappedType2 instanceof SimpleType) {
            unwrappedType = new SimpleTypeWithEnhancement((SimpleType)$receiver, enhancement2);
        } else if (unwrappedType2 instanceof FlexibleType) {
            unwrappedType = new FlexibleTypeWithEnhancement((FlexibleType)$receiver, enhancement2);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return unwrappedType;
    }
}

