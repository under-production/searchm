/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TypeUtilsKt {
    @NotNull
    public static final KotlinBuiltIns getBuiltIns(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        KotlinBuiltIns kotlinBuiltIns = $receiver.getConstructor().getBuiltIns();
        Intrinsics.checkExpressionValueIsNotNull(kotlinBuiltIns, "constructor.builtIns");
        return kotlinBuiltIns;
    }

    @NotNull
    public static final KotlinType makeNullable(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return TypeUtils.makeNullable($receiver);
    }

    @NotNull
    public static final KotlinType makeNotNullable(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return TypeUtils.makeNotNullable($receiver);
    }

    public static final boolean isAnyOrNullableAny(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return KotlinBuiltIns.isAnyOrNullableAny($receiver);
    }

    public static final boolean isTypeParameter(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return TypeUtils.isTypeParameter($receiver);
    }

    public static final boolean isSubtypeOf(@NotNull KotlinType $receiver, @NotNull KotlinType superType) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(superType, "superType");
        return KotlinTypeChecker.DEFAULT.isSubtypeOf($receiver, superType);
    }

    @NotNull
    public static final KotlinType replaceAnnotations(@NotNull KotlinType $receiver, @NotNull Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        if ($receiver.getAnnotations().isEmpty() && newAnnotations.isEmpty()) {
            return $receiver;
        }
        return $receiver.unwrap().replaceAnnotations(newAnnotations);
    }

    @NotNull
    public static final TypeProjection createProjection(@NotNull KotlinType type2, @NotNull Variance projectionKind, @Nullable TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkParameterIsNotNull(type2, "type");
        Intrinsics.checkParameterIsNotNull((Object)projectionKind, "projectionKind");
        TypeParameterDescriptor typeParameterDescriptor2 = typeParameterDescriptor;
        return new TypeProjectionImpl((typeParameterDescriptor2 != null ? typeParameterDescriptor2.getVariance() : null) == projectionKind ? Variance.INVARIANT : projectionKind, type2);
    }

    @NotNull
    public static final TypeProjection asTypeProjection(@NotNull KotlinType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return new TypeProjectionImpl($receiver);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final KotlinType replaceArgumentsWithStarProjections(@NotNull KotlinType $receiver) {
        UnwrappedType unwrappedType;
        UnwrappedType unwrapped$iv;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        KotlinType $receiver$iv = $receiver;
        UnwrappedType unwrappedType2 = unwrapped$iv = $receiver$iv.unwrap();
        if (unwrappedType2 instanceof FlexibleType) {
            SimpleType simpleType2;
            List newArguments$iv$iv;
            StarProjectionImpl starProjectionImpl;
            Collection collection;
            Annotated annotated;
            Iterable $receiver$iv$iv$iv$iv;
            Collection destination$iv$iv$iv$iv;
            Iterable $receiver$iv$iv$iv;
            SimpleType simpleType3;
            SimpleType $receiver$iv$iv = ((FlexibleType)unwrapped$iv).getLowerBound();
            if ($receiver$iv$iv.getConstructor().getParameters().isEmpty() || $receiver$iv$iv.getConstructor().getDeclarationDescriptor() == null) {
                simpleType3 = $receiver$iv$iv;
            } else {
                List<TypeParameterDescriptor> list = $receiver$iv$iv.getConstructor().getParameters();
                Intrinsics.checkExpressionValueIsNotNull(list, "constructor.parameters");
                Iterable iterable = $receiver$iv$iv$iv = (Iterable)list;
                destination$iv$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv$iv$iv, 10));
                for (Object item$iv$iv$iv$iv : $receiver$iv$iv$iv$iv) {
                    void p1;
                    annotated = (TypeParameterDescriptor)item$iv$iv$iv$iv;
                    collection = destination$iv$iv$iv$iv;
                    starProjectionImpl = new StarProjectionImpl((TypeParameterDescriptor)p1);
                    collection.add(starProjectionImpl);
                }
                newArguments$iv$iv = (List)destination$iv$iv$iv$iv;
                simpleType3 = TypeSubstitutionKt.replace$default($receiver$iv$iv, newArguments$iv$iv, null, 2, null);
            }
            $receiver$iv$iv = ((FlexibleType)unwrapped$iv).getUpperBound();
            annotated = simpleType3;
            if ($receiver$iv$iv.getConstructor().getParameters().isEmpty() || $receiver$iv$iv.getConstructor().getDeclarationDescriptor() == null) {
                simpleType2 = $receiver$iv$iv;
            } else {
                List<TypeParameterDescriptor> list = $receiver$iv$iv.getConstructor().getParameters();
                Intrinsics.checkExpressionValueIsNotNull(list, "constructor.parameters");
                $receiver$iv$iv$iv$iv = $receiver$iv$iv$iv = (Iterable)list;
                destination$iv$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv$iv$iv, 10));
                for (Object item$iv$iv$iv$iv : $receiver$iv$iv$iv$iv) {
                    void p1;
                    TypeParameterDescriptor $i$a$1$unknown = (TypeParameterDescriptor)item$iv$iv$iv$iv;
                    collection = destination$iv$iv$iv$iv;
                    starProjectionImpl = new StarProjectionImpl((TypeParameterDescriptor)p1);
                    collection.add(starProjectionImpl);
                }
                newArguments$iv$iv = (List)destination$iv$iv$iv$iv;
                simpleType2 = TypeSubstitutionKt.replace$default($receiver$iv$iv, newArguments$iv$iv, null, 2, null);
            }
            SimpleType simpleType4 = simpleType2;
            unwrappedType = KotlinTypeFactory.flexibleType(annotated, simpleType4);
        } else if (unwrappedType2 instanceof SimpleType) {
            SimpleType simpleType5;
            SimpleType $receiver$iv$iv = (SimpleType)unwrapped$iv;
            if ($receiver$iv$iv.getConstructor().getParameters().isEmpty() || $receiver$iv$iv.getConstructor().getDeclarationDescriptor() == null) {
                simpleType5 = $receiver$iv$iv;
            } else {
                Iterable $receiver$iv$iv$iv;
                List<TypeParameterDescriptor> list = $receiver$iv$iv.getConstructor().getParameters();
                Intrinsics.checkExpressionValueIsNotNull(list, "constructor.parameters");
                Iterable $receiver$iv$iv$iv$iv = $receiver$iv$iv$iv = (Iterable)list;
                Collection destination$iv$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv$iv$iv, 10));
                for (Object item$iv$iv$iv$iv : $receiver$iv$iv$iv$iv) {
                    void p1;
                    TypeParameterDescriptor $i$a$1$unknown = (TypeParameterDescriptor)item$iv$iv$iv$iv;
                    Collection collection = destination$iv$iv$iv$iv;
                    StarProjectionImpl starProjectionImpl = new StarProjectionImpl((TypeParameterDescriptor)p1);
                    collection.add(starProjectionImpl);
                }
                List newArguments$iv$iv = (List)destination$iv$iv$iv$iv;
                simpleType5 = TypeSubstitutionKt.replace$default($receiver$iv$iv, newArguments$iv$iv, null, 2, null);
            }
            unwrappedType = simpleType5;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return TypeWithEnhancementKt.inheritEnhancement(unwrappedType, unwrapped$iv);
    }

    public static final boolean canHaveUndefinedNullability(@NotNull UnwrappedType $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return $receiver.getConstructor() instanceof NewTypeVariableConstructor || $receiver.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor || $receiver instanceof NewCapturedType;
    }
}

