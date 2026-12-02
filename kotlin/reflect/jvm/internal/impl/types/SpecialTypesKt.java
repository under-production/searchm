/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SpecialTypesKt {
    @Nullable
    public static final AbbreviatedType getAbbreviatedType(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        UnwrappedType unwrappedType = $receiver.unwrap();
        if (!(unwrappedType instanceof AbbreviatedType)) {
            unwrappedType = null;
        }
        return (AbbreviatedType)unwrappedType;
    }

    @Nullable
    public static final SimpleType getAbbreviation(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        AbbreviatedType abbreviatedType = SpecialTypesKt.getAbbreviatedType($receiver);
        return abbreviatedType != null ? abbreviatedType.getAbbreviation() : null;
    }

    @NotNull
    public static final SimpleType withAbbreviation(@NotNull SimpleType $receiver, @NotNull SimpleType abbreviatedType) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(abbreviatedType, "abbreviatedType");
        if (KotlinTypeKt.isError($receiver)) {
            return $receiver;
        }
        return new AbbreviatedType($receiver, abbreviatedType);
    }

    public static final boolean isDefinitelyNotNullType(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return $receiver.unwrap() instanceof DefinitelyNotNullType;
    }

    @NotNull
    public static final SimpleType makeSimpleTypeDefinitelyNotNullOrNotNull(@NotNull SimpleType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        DefinitelyNotNullType definitelyNotNullType = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$descriptors($receiver);
        return definitelyNotNullType != null ? (SimpleType)definitelyNotNullType : $receiver.makeNullableAsSpecified(false);
    }

    @NotNull
    public static final UnwrappedType makeDefinitelyNotNullOrNotNull(@NotNull UnwrappedType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        DefinitelyNotNullType definitelyNotNullType = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$descriptors($receiver);
        return definitelyNotNullType != null ? (UnwrappedType)definitelyNotNullType : $receiver.makeNullableAsSpecified(false);
    }
}

