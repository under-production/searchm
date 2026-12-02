/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerValueTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.checker.IntersectionTypeKt;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker$WhenMappings;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeCheckerKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.StrictEqualityTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckerContext;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NewKotlinTypeChecker
implements KotlinTypeChecker {
    public static final NewKotlinTypeChecker INSTANCE;

    @Override
    public boolean isSubtypeOf(@NotNull KotlinType subtype, @NotNull KotlinType supertype) {
        Intrinsics.checkParameterIsNotNull(subtype, "subtype");
        Intrinsics.checkParameterIsNotNull(supertype, "supertype");
        return this.isSubtypeOf(new TypeCheckerContext(true, false, 2, null), subtype.unwrap(), supertype.unwrap());
    }

    @Override
    public boolean equalTypes(@NotNull KotlinType a, @NotNull KotlinType b) {
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        return this.equalTypes(new TypeCheckerContext(false, false, 2, null), a.unwrap(), b.unwrap());
    }

    public final boolean equalTypes(@NotNull TypeCheckerContext $receiver, @NotNull UnwrappedType a, @NotNull UnwrappedType b) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        if (a == b) {
            return true;
        }
        if (this.isCommonDenotableType(a) && this.isCommonDenotableType(b)) {
            if (!$receiver.areEqualTypeConstructors(a.getConstructor(), b.getConstructor())) {
                return false;
            }
            if (a.getArguments().isEmpty()) {
                if (this.hasFlexibleNullability(a) || this.hasFlexibleNullability(b)) {
                    return true;
                }
                return a.isMarkedNullable() == b.isMarkedNullable();
            }
        }
        return this.isSubtypeOf($receiver, a, b) && this.isSubtypeOf($receiver, b, a);
    }

    private final boolean hasFlexibleNullability(@NotNull KotlinType $receiver) {
        return FlexibleTypesKt.lowerIfFlexible($receiver).isMarkedNullable() != FlexibleTypesKt.upperIfFlexible($receiver).isMarkedNullable();
    }

    private final boolean isCommonDenotableType(KotlinType type2) {
        return type2.getConstructor().isDenotable() && !DynamicTypesKt.isDynamic(type2) && !SpecialTypesKt.isDefinitelyNotNullType(type2) && Intrinsics.areEqual(FlexibleTypesKt.lowerIfFlexible(type2).getConstructor(), FlexibleTypesKt.upperIfFlexible(type2).getConstructor());
    }

    public final boolean isSubtypeOf(@NotNull TypeCheckerContext $receiver, @NotNull UnwrappedType subType, @NotNull UnwrappedType superType) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(subType, "subType");
        Intrinsics.checkParameterIsNotNull(superType, "superType");
        if (subType == superType) {
            return true;
        }
        UnwrappedType newSubType = this.transformToNewType(subType);
        UnwrappedType newSuperType = this.transformToNewType(superType);
        Boolean bl = this.checkSubtypeForSpecialCases($receiver, FlexibleTypesKt.lowerIfFlexible(newSubType), FlexibleTypesKt.upperIfFlexible(newSuperType));
        if (bl != null) {
            Boolean bl2 = bl;
            boolean it = bl2;
            $receiver.addSubtypeConstraint(newSubType, newSuperType);
            return it;
        }
        Boolean bl3 = $receiver.addSubtypeConstraint(newSubType, newSuperType);
        if (bl3 != null) {
            Boolean bl4 = bl3;
            boolean it = bl4;
            return it;
        }
        return this.isSubtypeOfForSingleClassifierType($receiver, FlexibleTypesKt.lowerIfFlexible(newSubType), FlexibleTypesKt.upperIfFlexible(newSuperType));
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final SimpleType transformToNewType(@NotNull SimpleType type2) {
        TypeConstructor constructor;
        Intrinsics.checkParameterIsNotNull(type2, "type");
        TypeConstructor typeConstructor2 = constructor = type2.getConstructor();
        if (typeConstructor2 instanceof CapturedTypeConstructor) {
            UnwrappedType lowerType;
            Object object = ((CapturedTypeConstructor)constructor).getTypeProjection();
            Object it = object;
            Object object2 = it.getProjectionKind() == Variance.IN_VARIANCE ? object : null;
            UnwrappedType unwrappedType = object2 != null && (object2 = object2.getType()) != null ? ((KotlinType)object2).unwrap() : (lowerType = null);
            if (((CapturedTypeConstructor)constructor).getNewTypeConstructor() == null) {
                Collection<UnwrappedType> collection;
                void $receiver$iv$iv;
                void $receiver$iv;
                object = ((CapturedTypeConstructor)constructor).getSupertypes();
                TypeProjection typeProjection = ((CapturedTypeConstructor)constructor).getTypeProjection();
                CapturedTypeConstructor capturedTypeConstructor = (CapturedTypeConstructor)constructor;
                it = $receiver$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                for (Object item$iv$iv : $receiver$iv$iv) {
                    void it2;
                    KotlinType kotlinType = (KotlinType)item$iv$iv;
                    collection = destination$iv$iv;
                    UnwrappedType unwrappedType2 = it2.unwrap();
                    collection.add(unwrappedType2);
                }
                collection = (List)destination$iv$iv;
                List list = collection;
                TypeProjection typeProjection2 = typeProjection;
                capturedTypeConstructor.setNewTypeConstructor(new NewCapturedTypeConstructor(typeProjection2, list));
            }
            NewCapturedTypeConstructor newCapturedTypeConstructor = ((CapturedTypeConstructor)constructor).getNewTypeConstructor();
            if (newCapturedTypeConstructor == null) {
                Intrinsics.throwNpe();
            }
            return new NewCapturedType(CaptureStatus.FOR_SUBTYPING, newCapturedTypeConstructor, lowerType, type2.getAnnotations(), type2.isMarkedNullable());
        }
        if (typeConstructor2 instanceof IntegerValueTypeConstructor) {
            Collection<KotlinType> collection;
            Iterable $receiver$iv;
            Iterable $receiver$iv$iv = $receiver$iv = (Iterable)((IntegerValueTypeConstructor)constructor).getSupertypes();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
            for (Object item$iv$iv : $receiver$iv$iv) {
                KotlinType it2 = (KotlinType)item$iv$iv;
                collection = destination$iv$iv;
                KotlinType kotlinType = TypeUtils.makeNullableAsSpecified(it2, type2.isMarkedNullable());
                collection.add(kotlinType);
            }
            collection = (List)destination$iv$iv;
            Collection collection2 = collection;
            IntersectionTypeConstructor newConstructor = new IntersectionTypeConstructor(collection2);
            TypeConstructor typeConstructor3 = newConstructor;
            Annotations annotations2 = type2.getAnnotations();
            collection = CollectionsKt.emptyList();
            return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(annotations2, typeConstructor3, collection, false, type2.getMemberScope());
        }
        if (typeConstructor2 instanceof IntersectionTypeConstructor && type2.isMarkedNullable()) {
            Object object;
            Iterable iterable;
            Iterable $receiver$iv;
            Collection<KotlinType> collection = ((IntersectionTypeConstructor)constructor).getSupertypes();
            Intrinsics.checkExpressionValueIsNotNull(collection, "constructor.supertypes");
            Iterable $receiver$iv$iv = $receiver$iv = (Iterable)collection;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
            for (Object item$iv$iv : $receiver$iv$iv) {
                KotlinType it = (KotlinType)item$iv$iv;
                iterable = destination$iv$iv;
                KotlinType kotlinType = it;
                Intrinsics.checkExpressionValueIsNotNull(kotlinType, "it");
                object = TypeUtilsKt.makeNullable(kotlinType);
                iterable.add(object);
            }
            List newSuperTypes = (List)destination$iv$iv;
            IntersectionTypeConstructor newConstructor = new IntersectionTypeConstructor(newSuperTypes);
            object = newConstructor;
            iterable = type2.getAnnotations();
            List list = CollectionsKt.emptyList();
            MemberScope memberScope2 = newConstructor.createScopeForKotlinType();
            Intrinsics.checkExpressionValueIsNotNull(memberScope2, "newConstructor.createScopeForKotlinType()");
            return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope((Annotations)iterable, (TypeConstructor)object, list, false, memberScope2);
        }
        return type2;
    }

    @NotNull
    public final UnwrappedType transformToNewType(@NotNull UnwrappedType type2) {
        UnwrappedType unwrappedType;
        Intrinsics.checkParameterIsNotNull(type2, "type");
        UnwrappedType unwrappedType2 = type2;
        if (unwrappedType2 instanceof SimpleType) {
            unwrappedType = this.transformToNewType((SimpleType)type2);
        } else if (unwrappedType2 instanceof FlexibleType) {
            SimpleType newLower = this.transformToNewType(((FlexibleType)type2).getLowerBound());
            SimpleType newUpper = this.transformToNewType(((FlexibleType)type2).getUpperBound());
            unwrappedType = newLower != ((FlexibleType)type2).getLowerBound() || newUpper != ((FlexibleType)type2).getUpperBound() ? KotlinTypeFactory.flexibleType(newLower, newUpper) : type2;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return TypeWithEnhancementKt.inheritEnhancement(unwrappedType, type2);
    }

    private final Boolean checkSubtypeForSpecialCases(@NotNull TypeCheckerContext $receiver, SimpleType subType, SimpleType superType) {
        TypeConstructor typeConstructor2;
        if (KotlinTypeKt.isError(subType) || KotlinTypeKt.isError(superType)) {
            if ($receiver.getErrorTypeEqualsToAnything()) {
                return true;
            }
            if (subType.isMarkedNullable() && !superType.isMarkedNullable()) {
                return false;
            }
            return StrictEqualityTypeChecker.INSTANCE.strictEqualTypes(subType.makeNullableAsSpecified(false), superType.makeNullableAsSpecified(false));
        }
        if (subType instanceof StubType || superType instanceof StubType) {
            return true;
        }
        if (superType instanceof NewCapturedType && ((NewCapturedType)superType).getLowerType() != null) {
            switch (NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$0[$receiver.getLowerCapturedTypePolicy(subType, (NewCapturedType)superType).ordinal()]) {
                case 1: {
                    return this.isSubtypeOf($receiver, subType, ((NewCapturedType)superType).getLowerType());
                }
                case 2: {
                    if (!this.isSubtypeOf($receiver, subType, ((NewCapturedType)superType).getLowerType())) break;
                    return true;
                }
            }
        }
        if (!((typeConstructor2 = superType.getConstructor()) instanceof IntersectionTypeConstructor)) {
            typeConstructor2 = null;
        }
        IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor)typeConstructor2;
        if (intersectionTypeConstructor != null) {
            boolean bl;
            block15: {
                boolean bl2;
                IntersectionTypeConstructor intersectionTypeConstructor2;
                IntersectionTypeConstructor it = intersectionTypeConstructor2 = intersectionTypeConstructor;
                boolean bl3 = bl2 = !superType.isMarkedNullable();
                if (_Assertions.ENABLED && !bl2) {
                    String string = "Intersection type should not be marked nullable!: " + superType;
                    throw (Throwable)((Object)new AssertionError((Object)string));
                }
                Collection<KotlinType> collection = it.getSupertypes();
                Intrinsics.checkExpressionValueIsNotNull(collection, "it.supertypes");
                Iterable $receiver$iv = collection;
                if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                    bl = true;
                } else {
                    for (Object element$iv : $receiver$iv) {
                        KotlinType it2 = (KotlinType)element$iv;
                        if (INSTANCE.isSubtypeOf($receiver, subType, it2.unwrap())) continue;
                        bl = false;
                        break block15;
                    }
                    bl = true;
                }
            }
            return bl;
        }
        return null;
    }

    private final boolean hasNothingSupertype(@NotNull TypeCheckerContext $receiver, SimpleType type2) {
        boolean bl;
        block9: {
            TypeCheckerContext this_$iv = $receiver;
            KotlinType p1 = type2;
            if (KotlinBuiltIns.isNothingOrNullableNothing(p1)) {
                bl = true;
            } else {
                Object object;
                TypeCheckerContext.access$initialize(this_$iv);
                ArrayDeque arrayDeque = TypeCheckerContext.access$getSupertypesDeque$p(this_$iv);
                if (arrayDeque == null) {
                    Intrinsics.throwNpe();
                }
                ArrayDeque deque$iv = arrayDeque;
                Set set = TypeCheckerContext.access$getSupertypesSet$p(this_$iv);
                if (set == null) {
                    Intrinsics.throwNpe();
                }
                Set visitedSupertypes$iv = set;
                deque$iv.push(type2);
                while (!(object = (Collection)deque$iv).isEmpty()) {
                    TypeCheckerContext.SupertypesPolicy policy$iv;
                    SimpleType current$iv;
                    if (visitedSupertypes$iv.size() > 1000) {
                        object = "Too many supertypes for type: " + type2 + ". Supertypes = " + CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null);
                        throw (Throwable)new IllegalStateException(object.toString());
                    }
                    SimpleType simpleType2 = current$iv = (SimpleType)deque$iv.pop();
                    Intrinsics.checkExpressionValueIsNotNull(simpleType2, "current");
                    if (!visitedSupertypes$iv.add(simpleType2)) continue;
                    SimpleType it = current$iv;
                    TypeCheckerContext.SupertypesPolicy supertypesPolicy = NewKotlinTypeCheckerKt.isClassType(it) ? (TypeCheckerContext.SupertypesPolicy)TypeCheckerContext.SupertypesPolicy.None.INSTANCE : (TypeCheckerContext.SupertypesPolicy)TypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                    TypeCheckerContext.SupertypesPolicy it$iv = supertypesPolicy;
                    if ((Intrinsics.areEqual(it$iv, TypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true ? supertypesPolicy : null) == null) {
                        continue;
                    }
                    policy$iv = policy$iv;
                    Iterator<KotlinType> iterator2 = current$iv.getConstructor().getSupertypes().iterator();
                    while (iterator2.hasNext()) {
                        KotlinType supertype$iv;
                        KotlinType kotlinType = supertype$iv = iterator2.next();
                        Intrinsics.checkExpressionValueIsNotNull(kotlinType, "supertype");
                        SimpleType newType$iv = policy$iv.transformType(kotlinType);
                        p1 = newType$iv;
                        if (KotlinBuiltIns.isNothingOrNullableNothing(p1)) {
                            TypeCheckerContext.access$clear(this_$iv);
                            bl = true;
                            break block9;
                        }
                        deque$iv.add(newType$iv);
                    }
                }
                TypeCheckerContext.access$clear(this_$iv);
                bl = false;
            }
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isSubtypeOfForSingleClassifierType(@NotNull TypeCheckerContext $receiver, SimpleType subType, SimpleType superType) {
        Iterable $receiver$iv;
        boolean bl;
        boolean bl2 = bl = NewKotlinTypeCheckerKt.isSingleClassifierType(subType) || NewKotlinTypeCheckerKt.isIntersectionType(subType) || $receiver.isAllowedTypeVariable(subType);
        if (_Assertions.ENABLED && !bl) {
            String string = "Not singleClassifierType and not intersection subType: " + subType;
            throw (Throwable)((Object)new AssertionError((Object)string));
        }
        boolean bl3 = bl = NewKotlinTypeCheckerKt.isSingleClassifierType(superType) || $receiver.isAllowedTypeVariable(superType);
        if (_Assertions.ENABLED && !bl) {
            String string = "Not singleClassifierType superType: " + superType;
            throw (Throwable)((Object)new AssertionError((Object)string));
        }
        if (!NullabilityChecker.INSTANCE.isPossibleSubtype($receiver, subType, superType)) {
            return false;
        }
        TypeConstructor superConstructor = superType.getConstructor();
        if (Intrinsics.areEqual(subType.getConstructor(), superConstructor) && superConstructor.getParameters().isEmpty()) {
            return true;
        }
        if (TypeUtilsKt.isAnyOrNullableAny(superType)) {
            return true;
        }
        List<SimpleType> supertypesWithSameConstructor = this.findCorrespondingSupertypes($receiver, subType, superConstructor);
        switch (supertypesWithSameConstructor.size()) {
            case 0: {
                return this.hasNothingSupertype($receiver, subType);
            }
            case 1: {
                return this.isSubtypeForSameConstructor($receiver, CollectionsKt.first(supertypesWithSameConstructor).getArguments(), superType);
            }
        }
        switch (NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$1[$receiver.getSameConstructorPolicy().ordinal()]) {
            case 1: {
                return false;
            }
            case 2: {
                return this.isSubtypeForSameConstructor($receiver, CollectionsKt.first(supertypesWithSameConstructor).getArguments(), superType);
            }
            case 3: 
            case 4: {
                boolean bl4;
                Iterable $receiver$iv2 = supertypesWithSameConstructor;
                if ($receiver$iv2 instanceof Collection && ((Collection)$receiver$iv2).isEmpty()) {
                    bl4 = false;
                } else {
                    for (Object t : $receiver$iv2) {
                        SimpleType it = (SimpleType)t;
                        if (!INSTANCE.isSubtypeForSameConstructor($receiver, it.getArguments(), superType)) continue;
                        return true;
                    }
                    bl4 = false;
                }
                if (!bl4) break;
                return true;
            }
        }
        if ($receiver.getSameConstructorPolicy() != TypeCheckerContext.SeveralSupertypesWithSameConstructorPolicy.INTERSECT_ARGUMENTS_AND_CHECK_AGAIN) {
            return false;
        }
        List<TypeParameterDescriptor> list = superConstructor.getParameters();
        Intrinsics.checkExpressionValueIsNotNull(list, "superConstructor.parameters");
        Iterable iterable = $receiver$iv = (Iterable)list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : iterable) {
            void $receiver$iv$iv;
            Iterable $receiver$iv3;
            int n = index$iv$iv++;
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor)item$iv$iv;
            int n2 = n;
            Collection collection = destination$iv$iv;
            Iterable iterable2 = $receiver$iv3 = (Iterable)supertypesWithSameConstructor;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv3, 10));
            for (Object item$iv$iv2 : $receiver$iv$iv) {
                Object object;
                TypeProjection it;
                void index;
                void it2;
                SimpleType simpleType2 = (SimpleType)item$iv$iv2;
                Collection collection2 = destination$iv$iv2;
                Object object2 = CollectionsKt.getOrNull(it2.getArguments(), (int)index);
                if (object2 == null || (object2 = (it = (object = object2)).getProjectionKind() == Variance.INVARIANT ? object : null) == null || (object2 = object2.getType()) == null || (object2 = ((KotlinType)object2).unwrap()) == null) {
                    object = "Incorrect type: " + it2 + ", subType: " + subType + ", superType: " + superType;
                    throw (Throwable)new IllegalStateException(object.toString());
                }
                Object object3 = object2;
                collection2.add(object3);
            }
            List allProjections = (List)destination$iv$iv2;
            TypeProjection typeProjection = TypeUtilsKt.asTypeProjection(IntersectionTypeKt.intersectTypes(allProjections));
            collection.add(typeProjection);
        }
        List newArguments = (List)destination$iv$iv;
        return this.isSubtypeForSameConstructor($receiver, newArguments, superType);
    }

    private final List<SimpleType> collectAndFilter(@NotNull TypeCheckerContext $receiver, SimpleType classType, TypeConstructor constructor) {
        return this.selectOnlyPureKotlinSupertypes(this.collectAllSupertypesWithGivenTypeConstructor($receiver, classType, constructor));
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<SimpleType> findCorrespondingSupertypes(@NotNull TypeCheckerContext $receiver, @NotNull SimpleType baseType, @NotNull TypeConstructor constructor) {
        void $receiver$iv$iv;
        Object it;
        SmartList<Object> classTypeSupertypes;
        block13: {
            Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
            Intrinsics.checkParameterIsNotNull(baseType, "baseType");
            Intrinsics.checkParameterIsNotNull(constructor, "constructor");
            if (NewKotlinTypeCheckerKt.isClassType(baseType)) {
                return this.collectAndFilter($receiver, baseType, constructor);
            }
            if (!(constructor.getDeclarationDescriptor() instanceof ClassDescriptor)) {
                return this.collectAllSupertypesWithGivenTypeConstructor($receiver, baseType, constructor);
            }
            classTypeSupertypes = new SmartList<Object>();
            TypeCheckerContext this_$iv = $receiver;
            it = baseType;
            if (!false) {
                Object object;
                TypeCheckerContext.access$initialize(this_$iv);
                ArrayDeque arrayDeque = TypeCheckerContext.access$getSupertypesDeque$p(this_$iv);
                if (arrayDeque == null) {
                    Intrinsics.throwNpe();
                }
                ArrayDeque deque$iv = arrayDeque;
                Set set = TypeCheckerContext.access$getSupertypesSet$p(this_$iv);
                if (set == null) {
                    Intrinsics.throwNpe();
                }
                Set visitedSupertypes$iv = set;
                deque$iv.push(baseType);
                while (!(object = (Collection)deque$iv).isEmpty()) {
                    TypeCheckerContext.SupertypesPolicy policy$iv;
                    TypeCheckerContext.SupertypesPolicy supertypesPolicy;
                    SimpleType current$iv;
                    if (visitedSupertypes$iv.size() > 1000) {
                        object = "Too many supertypes for type: " + baseType + ". Supertypes = " + CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null);
                        throw (Throwable)new IllegalStateException(object.toString());
                    }
                    SimpleType simpleType2 = current$iv = (SimpleType)deque$iv.pop();
                    Intrinsics.checkExpressionValueIsNotNull(simpleType2, "current");
                    if (!visitedSupertypes$iv.add(simpleType2)) continue;
                    it = current$iv;
                    if (NewKotlinTypeCheckerKt.isClassType((SimpleType)it)) {
                        classTypeSupertypes.add(it);
                        supertypesPolicy = TypeCheckerContext.SupertypesPolicy.None.INSTANCE;
                    } else {
                        supertypesPolicy = TypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                    }
                    TypeCheckerContext.SupertypesPolicy supertypesPolicy2 = supertypesPolicy;
                    Object it$iv = supertypesPolicy2;
                    if ((Intrinsics.areEqual(it$iv, TypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true ? supertypesPolicy2 : null) == null) {
                        continue;
                    }
                    policy$iv = policy$iv;
                    it$iv = current$iv.getConstructor().getSupertypes().iterator();
                    while (it$iv.hasNext()) {
                        KotlinType supertype$iv;
                        KotlinType kotlinType = supertype$iv = (KotlinType)it$iv.next();
                        Intrinsics.checkExpressionValueIsNotNull(kotlinType, "supertype");
                        SimpleType newType$iv = policy$iv.transformType(kotlinType);
                        it = newType$iv;
                        if (false) {
                            TypeCheckerContext.access$clear(this_$iv);
                            break block13;
                        }
                        deque$iv.add(newType$iv);
                    }
                }
                TypeCheckerContext.access$clear(this_$iv);
            }
        }
        Iterable $receiver$iv = classTypeSupertypes;
        it = $receiver$iv;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            SimpleType it2;
            SimpleType simpleType3 = it2 = (SimpleType)element$iv$iv;
            Intrinsics.checkExpressionValueIsNotNull(simpleType3, "it");
            Iterable list$iv$iv = INSTANCE.collectAndFilter($receiver, simpleType3, constructor);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    private final List<SimpleType> collectAllSupertypesWithGivenTypeConstructor(@NotNull TypeCheckerContext $receiver, SimpleType baseType, TypeConstructor constructor) {
        List result;
        block17: {
            ClassifierDescriptor $receiver$iv = constructor.getDeclarationDescriptor();
            ClassifierDescriptor classifierDescriptor = $receiver$iv;
            if (!(classifierDescriptor instanceof ClassDescriptor)) {
                classifierDescriptor = null;
            }
            ClassDescriptor classDescriptor = (ClassDescriptor)classifierDescriptor;
            if (classDescriptor != null) {
                if (this.isCommonFinalClass(classDescriptor)) {
                    List<SimpleType> list;
                    if ($receiver.areEqualTypeConstructors(baseType.getConstructor(), constructor)) {
                        SimpleType simpleType2 = NewCapturedTypeKt.captureFromArguments$default(baseType, CaptureStatus.FOR_SUBTYPING, null, 4, null);
                        if (simpleType2 == null) {
                            simpleType2 = baseType;
                        }
                        list = CollectionsKt.listOf(simpleType2);
                    } else {
                        list = CollectionsKt.emptyList();
                    }
                    return list;
                }
            }
            result = new SmartList();
            TypeCheckerContext this_$iv = $receiver;
            SimpleType it = baseType;
            if (!false) {
                Object object;
                TypeCheckerContext.access$initialize(this_$iv);
                ArrayDeque arrayDeque = TypeCheckerContext.access$getSupertypesDeque$p(this_$iv);
                if (arrayDeque == null) {
                    Intrinsics.throwNpe();
                }
                ArrayDeque deque$iv = arrayDeque;
                Set set = TypeCheckerContext.access$getSupertypesSet$p(this_$iv);
                if (set == null) {
                    Intrinsics.throwNpe();
                }
                Set visitedSupertypes$iv = set;
                deque$iv.push(baseType);
                while (!(object = (Collection)deque$iv).isEmpty()) {
                    TypeCheckerContext.SupertypesPolicy policy$iv;
                    TypeCheckerContext.SupertypesPolicy supertypesPolicy;
                    TypeCheckerContext.SupertypesPolicy it$iv;
                    TypeCheckerContext.SupertypesPolicy supertypesPolicy2;
                    SimpleType current;
                    SimpleType current$iv;
                    if (visitedSupertypes$iv.size() > 1000) {
                        object = "Too many supertypes for type: " + baseType + ". Supertypes = " + CollectionsKt.joinToString$default(visitedSupertypes$iv, null, null, null, 0, null, null, 63, null);
                        throw (Throwable)new IllegalStateException(object.toString());
                    }
                    SimpleType simpleType3 = current$iv = (SimpleType)deque$iv.pop();
                    Intrinsics.checkExpressionValueIsNotNull(simpleType3, "current");
                    if (!visitedSupertypes$iv.add(simpleType3)) continue;
                    it = current$iv;
                    SimpleType simpleType4 = NewCapturedTypeKt.captureFromArguments$default(it, CaptureStatus.FOR_SUBTYPING, null, 4, null);
                    if (simpleType4 == null) {
                        simpleType4 = current = it;
                    }
                    if ($receiver.areEqualTypeConstructors(current.getConstructor(), constructor)) {
                        result.add(current);
                        supertypesPolicy2 = TypeCheckerContext.SupertypesPolicy.None.INSTANCE;
                    } else {
                        supertypesPolicy2 = current.getArguments().isEmpty() ? (TypeCheckerContext.SupertypesPolicy)TypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE : (TypeCheckerContext.SupertypesPolicy)new TypeCheckerContext.SupertypesPolicy.LowerIfFlexibleWithCustomSubstitutor(TypeConstructorSubstitution.Companion.create(current).buildSubstitutor());
                    }
                    if ((Intrinsics.areEqual(it$iv = (supertypesPolicy = supertypesPolicy2), TypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true ? supertypesPolicy : null) == null) {
                        continue;
                    }
                    policy$iv = policy$iv;
                    Iterator<KotlinType> iterator2 = current$iv.getConstructor().getSupertypes().iterator();
                    while (iterator2.hasNext()) {
                        SimpleType newType$iv;
                        KotlinType supertype$iv;
                        KotlinType kotlinType = supertype$iv = iterator2.next();
                        Intrinsics.checkExpressionValueIsNotNull(kotlinType, "supertype");
                        it = newType$iv = policy$iv.transformType(kotlinType);
                        if (false) {
                            TypeCheckerContext.access$clear(this_$iv);
                            break block17;
                        }
                        deque$iv.add(newType$iv);
                    }
                }
                TypeCheckerContext.access$clear(this_$iv);
            }
        }
        return result;
    }

    private final boolean isCommonFinalClass(@NotNull ClassDescriptor $receiver) {
        return ModalityKt.isFinalClass($receiver) && $receiver.getKind() != ClassKind.ENUM_ENTRY && $receiver.getKind() != ClassKind.ANNOTATION_CLASS;
    }

    /*
     * WARNING - void declaration
     */
    private final List<SimpleType> selectOnlyPureKotlinSupertypes(List<? extends SimpleType> supertypes2) {
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        if (supertypes2.size() < 2) {
            return supertypes2;
        }
        Iterable iterable = $receiver$iv = (Iterable)supertypes2;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            boolean bl;
            block5: {
                SimpleType it = (SimpleType)element$iv$iv;
                Iterable $receiver$iv2 = it.getArguments();
                if ($receiver$iv2 instanceof Collection && ((Collection)$receiver$iv2).isEmpty()) {
                    bl = true;
                } else {
                    for (Object element$iv : $receiver$iv2) {
                        TypeProjection it2 = (TypeProjection)element$iv;
                        KotlinType kotlinType = it2.getType();
                        Intrinsics.checkExpressionValueIsNotNull(kotlinType, "it.type");
                        if (!FlexibleTypesKt.isFlexible(kotlinType)) continue;
                        bl = false;
                        break block5;
                    }
                    bl = true;
                }
            }
            if (!bl) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List<SimpleType> allPureSupertypes = (List<SimpleType>)destination$iv$iv;
        Collection collection = allPureSupertypes;
        return !collection.isEmpty() ? allPureSupertypes : supertypes2;
    }

    @Nullable
    public final Variance effectiveVariance(@NotNull Variance declared, @NotNull Variance useSite) {
        Intrinsics.checkParameterIsNotNull((Object)declared, "declared");
        Intrinsics.checkParameterIsNotNull((Object)useSite, "useSite");
        if (declared == Variance.INVARIANT) {
            return useSite;
        }
        if (useSite == Variance.INVARIANT) {
            return declared;
        }
        if (declared == useSite) {
            return declared;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean isSubtypeForSameConstructor(@NotNull TypeCheckerContext $receiver, List<? extends TypeProjection> capturedSubArguments, SimpleType superType) {
        if (capturedSubArguments == superType.getArguments()) {
            return true;
        }
        List<TypeParameterDescriptor> parameters2 = superType.getConstructor().getParameters();
        int n = 0;
        List<TypeParameterDescriptor> list = parameters2;
        Intrinsics.checkExpressionValueIsNotNull(list, "parameters");
        int n2 = ((Collection)list).size();
        while (n < n2) {
            void index;
            TypeProjection superProjection = superType.getArguments().get((int)index);
            if (!superProjection.isStarProjection()) {
                boolean bl;
                Variance variance;
                boolean bl2;
                UnwrappedType superArgumentType = superProjection.getType().unwrap();
                TypeProjection typeProjection = capturedSubArguments.get((int)index);
                TypeProjection it = typeProjection;
                boolean bl3 = bl2 = it.getProjectionKind() == Variance.INVARIANT;
                if (_Assertions.ENABLED && !bl2) {
                    String string = "Incorrect sub argument: " + it;
                    throw (Throwable)((Object)new AssertionError((Object)string));
                }
                UnwrappedType subArgumentType = it.getType().unwrap();
                TypeParameterDescriptor typeParameterDescriptor = parameters2.get((int)index);
                Intrinsics.checkExpressionValueIsNotNull(typeParameterDescriptor, "parameters[index]");
                Variance variance2 = typeParameterDescriptor.getVariance();
                Intrinsics.checkExpressionValueIsNotNull((Object)variance2, "parameters[index].variance");
                Variance variance3 = superProjection.getProjectionKind();
                Intrinsics.checkExpressionValueIsNotNull((Object)variance3, "superProjection.projectionKind");
                if (this.effectiveVariance(variance2, variance3) == null) {
                    return $receiver.getErrorTypeEqualsToAnything();
                }
                TypeCheckerContext this_$iv = $receiver;
                if (TypeCheckerContext.access$getArgumentsDepth$p(this_$iv) > 100) {
                    String string = "Arguments depth is too high. Some related argument: " + subArgumentType;
                    throw (Throwable)new IllegalStateException(string.toString());
                }
                TypeCheckerContext typeCheckerContext = this_$iv;
                int n3 = TypeCheckerContext.access$getArgumentsDepth$p(typeCheckerContext);
                TypeCheckerContext.access$setArgumentsDepth$p(typeCheckerContext, n3 + 1);
                TypeCheckerContext $receiver2 = this_$iv;
                switch (NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$2[variance.ordinal()]) {
                    case 1: {
                        bl = INSTANCE.equalTypes($receiver2, subArgumentType, superArgumentType);
                        break;
                    }
                    case 2: {
                        bl = INSTANCE.isSubtypeOf($receiver2, subArgumentType, superArgumentType);
                        break;
                    }
                    case 3: {
                        bl = INSTANCE.isSubtypeOf($receiver2, superArgumentType, subArgumentType);
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                boolean result$iv = bl;
                TypeCheckerContext typeCheckerContext2 = this_$iv;
                int n4 = TypeCheckerContext.access$getArgumentsDepth$p(typeCheckerContext2);
                TypeCheckerContext.access$setArgumentsDepth$p(typeCheckerContext2, n4 + -1);
                boolean correctArgument = result$iv;
                if (!correctArgument) {
                    return false;
                }
            }
            ++index;
        }
        return true;
    }

    private NewKotlinTypeChecker() {
    }

    static {
        NewKotlinTypeChecker newKotlinTypeChecker;
        INSTANCE = newKotlinTypeChecker = new NewKotlinTypeChecker();
    }
}

