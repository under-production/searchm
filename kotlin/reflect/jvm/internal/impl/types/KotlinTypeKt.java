/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;

public final class KotlinTypeKt {
    public static final boolean isError(@NotNull KotlinType $receiver) {
        UnwrappedType unwrappedType;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        UnwrappedType unwrapped = unwrappedType = $receiver.unwrap();
        return unwrapped instanceof ErrorType || unwrapped instanceof FlexibleType && ((FlexibleType)unwrapped).getDelegate() instanceof ErrorType;
    }
}

