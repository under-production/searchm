/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SignatureEnhancementKt {
    private static final JavaTypeQualifiers createJavaTypeQualifiers(NullabilityQualifier nullability, MutabilityQualifier mutability, boolean forWarning, boolean isAnyNonNullTypeParameter) {
        if (!isAnyNonNullTypeParameter || nullability != NullabilityQualifier.NOT_NULL) {
            return new JavaTypeQualifiers(nullability, mutability, false, forWarning);
        }
        return new JavaTypeQualifiers(nullability, mutability, true, forWarning);
    }

    private static final <T> T select(@NotNull Set<? extends T> $receiver, T low, T high, T own, boolean isCovariant) {
        Object object;
        block8: {
            block7: {
                T t;
                if (isCovariant) {
                    T t2;
                    T supertypeQualifier;
                    Object object2 = $receiver.contains(low) ? low : (supertypeQualifier = $receiver.contains(high) ? high : null);
                    if (Intrinsics.areEqual(supertypeQualifier, low) && Intrinsics.areEqual(own, high)) {
                        t2 = null;
                    } else {
                        t2 = own;
                        if (t2 == null) {
                            t2 = supertypeQualifier;
                        }
                    }
                    return t2;
                }
                object = own;
                if (object == null) break block7;
                T it = t = object;
                object = CollectionsKt.toSet((Iterable)SetsKt.plus($receiver, own));
                if (object != null) break block8;
            }
            object = $receiver;
        }
        Object effectiveSet = object;
        return CollectionsKt.singleOrNull((Iterable)effectiveSet);
    }

    private static final NullabilityQualifier select(@NotNull Set<? extends NullabilityQualifier> $receiver, NullabilityQualifier own, boolean isCovariant) {
        return own == NullabilityQualifier.FORCE_FLEXIBILITY ? NullabilityQualifier.FORCE_FLEXIBILITY : SignatureEnhancementKt.select($receiver, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, own, isCovariant);
    }

    @Nullable
    public static final /* synthetic */ NullabilityQualifier access$select(@NotNull Set $receiver, @Nullable NullabilityQualifier own, boolean isCovariant) {
        return SignatureEnhancementKt.select($receiver, own, isCovariant);
    }

    @Nullable
    public static final /* synthetic */ Object access$select(@NotNull Set $receiver, @NotNull Object low, @NotNull Object high, @Nullable Object own, boolean isCovariant) {
        return SignatureEnhancementKt.select($receiver, low, high, own, isCovariant);
    }

    @NotNull
    public static final /* synthetic */ JavaTypeQualifiers access$createJavaTypeQualifiers(@Nullable NullabilityQualifier nullability, @Nullable MutabilityQualifier mutability, boolean forWarning, boolean isAnyNonNullTypeParameter) {
        return SignatureEnhancementKt.createJavaTypeQualifiers(nullability, mutability, forWarning, isAnyNonNullTypeParameter);
    }
}

