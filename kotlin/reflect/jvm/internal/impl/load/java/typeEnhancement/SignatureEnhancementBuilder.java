/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedFunctionEnhancementInfo;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementInfo;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

final class SignatureEnhancementBuilder {
    private final Map<String, PredefinedFunctionEnhancementInfo> signatures;

    @NotNull
    public final Map<String, PredefinedFunctionEnhancementInfo> build() {
        return this.signatures;
    }

    public SignatureEnhancementBuilder() {
        Map map2;
        SignatureEnhancementBuilder signatureEnhancementBuilder = this;
        signatureEnhancementBuilder.signatures = map2 = (Map)new LinkedHashMap();
    }

    public final class ClassEnhancementBuilder {
        @NotNull
        private final String className;

        public final void function(@NotNull String name, @NotNull Function1<? super FunctionEnhancementBuilder, Unit> block) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(block, "block");
            Map map2 = SignatureEnhancementBuilder.this.signatures;
            Object object = new FunctionEnhancementBuilder(name);
            block.invoke((FunctionEnhancementBuilder)object);
            object = ((FunctionEnhancementBuilder)object).build();
            map2.put(((Pair)object).getFirst(), ((Pair)object).getSecond());
        }

        @NotNull
        public final String getClassName() {
            return this.className;
        }

        public ClassEnhancementBuilder(@NotNull String className) {
            Intrinsics.checkParameterIsNotNull(className, "className");
            this.className = className;
        }

        public final class FunctionEnhancementBuilder {
            private final List<Pair<String, TypeEnhancementInfo>> parameters;
            private Pair<String, TypeEnhancementInfo> returnType;
            @NotNull
            private final String functionName;

            /*
             * WARNING - void declaration
             */
            public final void parameter(@NotNull String type2, JavaTypeQualifiers ... qualifiers) {
                TypeEnhancementInfo typeEnhancementInfo;
                Intrinsics.checkParameterIsNotNull(type2, "type");
                Intrinsics.checkParameterIsNotNull(qualifiers, "qualifiers");
                Collection collection = this.parameters;
                Object object = qualifiers;
                String string = type2;
                boolean bl = ((JavaTypeQualifiers[])object).length == 0;
                String string2 = string;
                if (bl) {
                    typeEnhancementInfo = null;
                } else {
                    Map map2;
                    void $receiver$iv$iv;
                    void $receiver$iv;
                    object = ArraysKt.withIndex(qualifiers);
                    string = string2;
                    int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10)), 16);
                    void var6_8 = $receiver$iv;
                    Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                    for (Object element$iv$iv : $receiver$iv$iv) {
                        IndexedValue it;
                        IndexedValue indexedValue = (IndexedValue)element$iv$iv;
                        map2 = destination$iv$iv;
                        Integer n = it.getIndex();
                        it = (IndexedValue)element$iv$iv;
                        JavaTypeQualifiers javaTypeQualifiers = (JavaTypeQualifiers)it.getValue();
                        map2.put(n, javaTypeQualifiers);
                    }
                    map2 = destination$iv$iv;
                    string2 = string;
                    Map map3 = map2;
                    typeEnhancementInfo = new TypeEnhancementInfo(map3);
                }
                object = TuplesKt.to(string2, typeEnhancementInfo);
                collection.add(object);
            }

            /*
             * WARNING - void declaration
             */
            public final void returns(@NotNull String type2, JavaTypeQualifiers ... qualifiers) {
                Map map2;
                void $receiver$iv$iv;
                void $receiver$iv;
                Intrinsics.checkParameterIsNotNull(type2, "type");
                Intrinsics.checkParameterIsNotNull(qualifiers, "qualifiers");
                Iterable<IndexedValue<JavaTypeQualifiers>> iterable = ArraysKt.withIndex(qualifiers);
                String string = type2;
                FunctionEnhancementBuilder functionEnhancementBuilder = this;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10)), 16);
                void var5_7 = $receiver$iv;
                Map destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $receiver$iv$iv) {
                    IndexedValue it;
                    IndexedValue indexedValue = (IndexedValue)element$iv$iv;
                    map2 = destination$iv$iv;
                    Integer n = it.getIndex();
                    it = (IndexedValue)element$iv$iv;
                    JavaTypeQualifiers javaTypeQualifiers = (JavaTypeQualifiers)it.getValue();
                    map2.put(n, javaTypeQualifiers);
                }
                Map map3 = map2 = destination$iv$iv;
                functionEnhancementBuilder.returnType = TuplesKt.to(string, new TypeEnhancementInfo(map3));
            }

            public final void returns(@NotNull JvmPrimitiveType type2) {
                Intrinsics.checkParameterIsNotNull((Object)type2, "type");
                this.returnType = TuplesKt.to(type2.getDesc(), null);
            }

            @NotNull
            public final Pair<String, PredefinedFunctionEnhancementInfo> build() {
                Object object;
                Pair it;
                Collection<Object> collection;
                Iterable $receiver$iv$iv;
                Iterable $receiver$iv;
                SignatureBuildingComponents signatureBuildingComponents;
                SignatureBuildingComponents $receiver = signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
                Iterable iterable = this.parameters;
                Object object2 = this.functionName;
                SignatureBuildingComponents signatureBuildingComponents2 = $receiver;
                String string = ClassEnhancementBuilder.this.getClassName();
                Object object3 = $receiver;
                void var8_8 = $receiver$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                for (Object item$iv$iv : $receiver$iv$iv) {
                    Pair pair = (Pair)item$iv$iv;
                    collection = destination$iv$iv;
                    object = (String)it.getFirst();
                    collection.add(object);
                }
                collection = (List)destination$iv$iv;
                String string2 = ((SignatureBuildingComponents)object3).signature(string, signatureBuildingComponents2.jvmDescriptor((String)object2, (List<String>)collection, this.returnType.getFirst()));
                $receiver$iv = this.parameters;
                object2 = this.returnType.getSecond();
                object3 = string2;
                $receiver$iv$iv = $receiver$iv;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                for (Object item$iv$iv : $receiver$iv$iv) {
                    it = (Pair)item$iv$iv;
                    collection = destination$iv$iv;
                    object = (TypeEnhancementInfo)it.getSecond();
                    collection.add(object);
                }
                Collection<Object> collection2 = collection = (List)destination$iv$iv;
                Object object4 = object2;
                return TuplesKt.to(object3, new PredefinedFunctionEnhancementInfo((TypeEnhancementInfo)object4, (List<TypeEnhancementInfo>)collection2));
            }

            public FunctionEnhancementBuilder(@NotNull String functionName) {
                List list;
                Intrinsics.checkParameterIsNotNull(functionName, "functionName");
                this.functionName = functionName;
                FunctionEnhancementBuilder functionEnhancementBuilder = this;
                functionEnhancementBuilder.parameters = list = (List)new ArrayList();
                this.returnType = TuplesKt.to("V", null);
            }
        }
    }
}

