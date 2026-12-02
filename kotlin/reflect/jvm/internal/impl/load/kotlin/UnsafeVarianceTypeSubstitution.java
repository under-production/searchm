/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.UnsafeVarianceTypeSubstitution;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeHolder;
import kotlin.reflect.jvm.internal.impl.types.TypeHolderArgument;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.VarianceCheckerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UnsafeVarianceTypeSubstitution
extends TypeSubstitution {
    private final AnnotationsImpl unsafeVarianceAnnotations;

    @Nullable
    public Void get(@NotNull KotlinType key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return null;
    }

    @Override
    @NotNull
    public KotlinType prepareTopLevelType(@NotNull KotlinType topLevelType, @NotNull Variance position) {
        Intrinsics.checkParameterIsNotNull(topLevelType, "topLevelType");
        Intrinsics.checkParameterIsNotNull((Object)position, "position");
        List unsafeVariancePaths = new ArrayList();
        VarianceCheckerKt.checkTypePosition((TypeHolder)new IndexedTypeHolder(topLevelType, null, 2, null), position, (Function3)new Function3<TypeParameterDescriptor, IndexedTypeHolder, Variance, Unit>(unsafeVariancePaths){
            final /* synthetic */ List $unsafeVariancePaths;

            public final void invoke(@NotNull TypeParameterDescriptor $noName_0, @NotNull IndexedTypeHolder indexedTypeHolder, @NotNull Variance $noName_2) {
                Intrinsics.checkParameterIsNotNull($noName_0, "<anonymous parameter 0>");
                Intrinsics.checkParameterIsNotNull(indexedTypeHolder, "indexedTypeHolder");
                Intrinsics.checkParameterIsNotNull((Object)((Object)$noName_2), "<anonymous parameter 2>");
                this.$unsafeVariancePaths.add(indexedTypeHolder.getArgumentIndices());
            }
            {
                this.$unsafeVariancePaths = list;
                super(3);
            }
        }, prepareTopLevelType.2.INSTANCE);
        return this.annotatePartsWithUnsafeVariance(topLevelType.unwrap(), (Collection<? extends List<Integer>>)unsafeVariancePaths);
    }

    private final UnwrappedType annotatePartsWithUnsafeVariance(@NotNull UnwrappedType $receiver, Collection<? extends List<Integer>> unsafeVariancePaths) {
        UnwrappedType unwrappedType;
        if (unsafeVariancePaths.isEmpty()) {
            return $receiver;
        }
        UnwrappedType unwrappedType2 = $receiver;
        if (unwrappedType2 instanceof FlexibleType) {
            unwrappedType = TypeWithEnhancementKt.inheritEnhancement(KotlinTypeFactory.flexibleType(this.annotatePartsWithUnsafeVariance(((FlexibleType)$receiver).getLowerBound(), (Collection<? extends List<Integer>>)this.subPathsWithIndex(unsafeVariancePaths, 0)), this.annotatePartsWithUnsafeVariance(((FlexibleType)$receiver).getUpperBound(), (Collection<? extends List<Integer>>)this.subPathsWithIndex(unsafeVariancePaths, 1))), $receiver);
        } else if (unwrappedType2 instanceof SimpleType) {
            unwrappedType = this.annotatePartsWithUnsafeVariance((SimpleType)$receiver, unsafeVariancePaths);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return unwrappedType;
    }

    /*
     * WARNING - void declaration
     */
    private final SimpleType annotatePartsWithUnsafeVariance(@NotNull SimpleType $receiver, Collection<? extends List<Integer>> unsafeVariancePaths) {
        Collection<TypeProjection> collection;
        void $receiver$iv$iv;
        void $receiver$iv;
        if (unsafeVariancePaths.isEmpty()) {
            return $receiver;
        }
        if (unsafeVariancePaths.contains(CollectionsKt.emptyList())) {
            return $receiver.replaceAnnotations(AnnotationsKt.composeAnnotations($receiver.getAnnotations(), this.unsafeVarianceAnnotations));
        }
        Iterable iterable = CollectionsKt.withIndex((Iterable)$receiver.getArguments());
        SimpleType simpleType2 = $receiver;
        void var4_5 = $receiver$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            void index;
            void it;
            IndexedValue indexedValue = (IndexedValue)item$iv$iv;
            collection = destination$iv$iv;
            void var9_10 = it;
            int n = var9_10.component1();
            TypeProjection argument = (TypeProjection)var9_10.component2();
            TypeProjection typeProjection = argument.isStarProjection() ? argument : (TypeProjection)new TypeProjectionImpl(argument.getProjectionKind(), this.annotatePartsWithUnsafeVariance(argument.getType().unwrap(), (Collection<? extends List<Integer>>)this.subPathsWithIndex(unsafeVariancePaths, (int)index)));
            collection.add(typeProjection);
        }
        collection = (List)destination$iv$iv;
        return TypeSubstitutionKt.replace$default(simpleType2, (List)collection, null, 2, null);
    }

    private final List<List<Integer>> subPathsWithIndex(Collection<? extends List<Integer>> paths, int index) {
        List it;
        Iterable $receiver$iv$iv;
        Iterable $receiver$iv;
        Iterable iterable = $receiver$iv = (Iterable)paths;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            it = (List)element$iv$iv;
            if (!(((Number)it.get(0)).intValue() == index)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $receiver$iv = (List)destination$iv$iv;
        $receiver$iv$iv = $receiver$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            it = (List)item$iv$iv;
            Collection collection = destination$iv$iv;
            List list = it.subList(1, it.size());
            collection.add(list);
        }
        return (List)destination$iv$iv;
    }

    public UnsafeVarianceTypeSubstitution(@NotNull KotlinBuiltIns builtIns) {
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        FqName fqName2 = KotlinBuiltIns.FQ_NAMES.unsafeVariance;
        Intrinsics.checkExpressionValueIsNotNull(fqName2, "KotlinBuiltIns.FQ_NAMES.unsafeVariance");
        this.unsafeVarianceAnnotations = new AnnotationsImpl(CollectionsKt.listOf(new BuiltInAnnotationDescriptor(builtIns, fqName2, MapsKt.emptyMap())));
    }

    private static final class IndexedTypeHolder
    implements TypeHolder<IndexedTypeHolder> {
        @NotNull
        private final KotlinType type;
        @NotNull
        private final List<Integer> argumentIndices;

        @Override
        @Nullable
        public Pair<IndexedTypeHolder, IndexedTypeHolder> getFlexibleBounds() {
            return FlexibleTypesKt.isFlexible(this.getType()) ? new Pair<IndexedTypeHolder, IndexedTypeHolder>(new IndexedTypeHolder(FlexibleTypesKt.lowerIfFlexible(this.getType()), CollectionsKt.plus((Collection)this.argumentIndices, Integer.valueOf(0))), new IndexedTypeHolder(FlexibleTypesKt.upperIfFlexible(this.getType()), CollectionsKt.plus((Collection)this.argumentIndices, Integer.valueOf(1)))) : null;
        }

        /*
         * WARNING - void declaration
         */
        @Override
        @NotNull
        public List<TypeHolderArgument<IndexedTypeHolder>> getArguments() {
            void var3_3;
            void $receiver$iv$iv;
            Iterable $receiver$iv;
            Iterable iterable = $receiver$iv = CollectionsKt.withIndex((Iterable)this.getType().getArguments());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
            for (Object item$iv$iv : $receiver$iv$iv) {
                void index;
                void projectionWithIndex;
                IndexedValue indexedValue = (IndexedValue)item$iv$iv;
                Collection collection = destination$iv$iv;
                void var7_7 = projectionWithIndex;
                int n = var7_7.component1();
                TypeProjection projection = (TypeProjection)var7_7.component2();
                TypeHolderArgument<IndexedTypeHolder> typeHolderArgument = new TypeHolderArgument<IndexedTypeHolder>(projection, (int)index, this){
                    final /* synthetic */ TypeProjection $projection;
                    final /* synthetic */ int $index;
                    final /* synthetic */ IndexedTypeHolder this$0;
                    {
                        this.$projection = $captured_local_variable$1;
                        this.$index = $captured_local_variable$2;
                        this.this$0 = indexedTypeHolder;
                    }

                    @NotNull
                    public TypeProjection getProjection() {
                        return this.$projection;
                    }

                    @Nullable
                    public TypeParameterDescriptor getTypeParameter() {
                        return this.this$0.getType().getConstructor().getParameters().get(this.$index);
                    }

                    @NotNull
                    public IndexedTypeHolder getHolder() {
                        KotlinType kotlinType = this.$projection.getType();
                        Intrinsics.checkExpressionValueIsNotNull(kotlinType, "projection.type");
                        return new IndexedTypeHolder(kotlinType, CollectionsKt.plus((Collection)this.this$0.getArgumentIndices(), Integer.valueOf(this.$index)));
                    }
                };
                collection.add(typeHolderArgument);
            }
            return (List)var3_3;
        }

        @Override
        @NotNull
        public KotlinType getType() {
            return this.type;
        }

        @NotNull
        public final List<Integer> getArgumentIndices() {
            return this.argumentIndices;
        }

        public IndexedTypeHolder(@NotNull KotlinType type2, @NotNull List<Integer> argumentIndices) {
            Intrinsics.checkParameterIsNotNull(type2, "type");
            Intrinsics.checkParameterIsNotNull(argumentIndices, "argumentIndices");
            this.type = type2;
            this.argumentIndices = argumentIndices;
        }

        public /* synthetic */ IndexedTypeHolder(KotlinType kotlinType, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 2) != 0) {
                list = CollectionsKt.emptyList();
            }
            this(kotlinType, list);
        }
    }
}

