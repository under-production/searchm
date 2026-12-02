/*
 * Decompiled with CFR 0.152.
 */
package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import com.fasterxml.jackson.module.kotlin.KotlinModuleKt;
import com.fasterxml.jackson.module.kotlin.KotlinNamesAnnotationIntrospector;
import com.fasterxml.jackson.module.kotlin.ReflectionCache;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0004J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0014H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/fasterxml/jackson/module/kotlin/KotlinNamesAnnotationIntrospector;", "Lcom/fasterxml/jackson/databind/introspect/NopAnnotationIntrospector;", "module", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "cache", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "(Lcom/fasterxml/jackson/module/kotlin/KotlinModule;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;)V", "getCache", "()Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "getModule", "()Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "findImplicitPropertyName", "", "member", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", "findKotlinParameterName", "param", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;", "hasCreatorAnnotation", "", "Lcom/fasterxml/jackson/databind/introspect/Annotated;", "jackson-module-kotlin"})
public final class KotlinNamesAnnotationIntrospector
extends NopAnnotationIntrospector {
    @NotNull
    private final KotlinModule module;
    @NotNull
    private final ReflectionCache cache;

    @Override
    @Nullable
    public String findImplicitPropertyName(@NotNull AnnotatedMember member) {
        Intrinsics.checkParameterIsNotNull(member, "member");
        if (member instanceof AnnotatedParameter) {
            return this.findKotlinParameterName((AnnotatedParameter)member);
        }
        return null;
    }

    @Override
    public boolean hasCreatorAnnotation(@NotNull Annotated member) {
        Intrinsics.checkParameterIsNotNull(member, "member");
        if (member instanceof AnnotatedConstructor) {
            Class<?> clazz = ((AnnotatedConstructor)member).getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(clazz, "member.declaringClass");
            if (!clazz.isEnum() && ((AnnotatedConstructor)member).getParameterCount() > 0) {
                Class<?> clazz2 = ((AnnotatedConstructor)member).getDeclaringClass();
                Intrinsics.checkExpressionValueIsNotNull(clazz2, "member.getDeclaringClass()");
                if (KotlinModuleKt.isKotlinClass(clazz2)) {
                    return this.cache.checkConstructorIsCreatorAnnotated((AnnotatedConstructor)member, (Function1<? super AnnotatedConstructor, Boolean>)new Function1<AnnotatedConstructor, Boolean>(this, member){
                        final /* synthetic */ KotlinNamesAnnotationIntrospector this$0;
                        final /* synthetic */ Annotated $member;

                        /*
                         * Unable to fully structure code
                         * Could not resolve type clashes
                         */
                        public final boolean invoke(@NotNull AnnotatedConstructor it) {
                            block29: {
                                block26: {
                                    block25: {
                                        block27: {
                                            block28: {
                                                block22: {
                                                    Intrinsics.checkParameterIsNotNull(it, "it");
                                                    v0 = ((AnnotatedConstructor)this.$member).getDeclaringClass();
                                                    if (v0 == null) {
                                                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
                                                    }
                                                    kClass = this.this$0.getCache().kotlinFromJava(v0);
                                                    v1 = ((AnnotatedConstructor)this.$member).getAnnotated();
                                                    if (v1 == null) {
                                                        throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>");
                                                    }
                                                    kConstructor = this.this$0.getCache().kotlinFromJava((Constructor<Object>)v1);
                                                    if (kConstructor == null) break block26;
                                                    isPrimaryConstructor = Intrinsics.areEqual(KClasses.getPrimaryConstructor(kClass), kConstructor) != false || KClasses.getPrimaryConstructor(kClass) == null && kClass.getConstructors().size() == 1;
                                                    var7_6 = $receiver$iv = (Iterable)KClasses.getMemberProperties(kClass);
                                                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                                                    for (Object item$iv$iv : $receiver$iv$iv) {
                                                        var11_13 = (KProperty1)item$iv$iv;
                                                        var22_15 = destination$iv$iv;
                                                        var23_17 = it.getName();
                                                        var22_15.add(var23_17);
                                                    }
                                                    propertyNames = CollectionsKt.toSet((List)destination$iv$iv);
                                                    isPossibleSingleString$ = new Function1<KFunction<?>, Boolean>(propertyNames){
                                                        final /* synthetic */ Set $propertyNames;

                                                        /*
                                                         * Enabled force condition propagation
                                                         * Lifted jumps to return sites
                                                         */
                                                        public final boolean invoke(@NotNull KFunction<?> $receiver) {
                                                            T element$iv;
                                                            Annotation it;
                                                            Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
                                                            if ($receiver.getParameters().size() != 1) return false;
                                                            if (CollectionsKt.contains(this.$propertyNames, $receiver.getParameters().get(0).getName())) return false;
                                                            if (!Intrinsics.areEqual(ReflectJvmMapping.getJavaType($receiver.getParameters().get(0).getType()), String.class)) return false;
                                                            Iterable $receiver$iv = $receiver.getParameters().get(0).getAnnotations();
                                                            if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                                                                return true;
                                                            }
                                                            Iterator<T> iterator2 = $receiver$iv.iterator();
                                                            do {
                                                                if (!iterator2.hasNext()) return true;
                                                            } while (!Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it = (Annotation)(element$iv = iterator2.next()))), JsonProperty.class));
                                                            return false;
                                                        }
                                                        {
                                                            this.$propertyNames = set;
                                                            super(1);
                                                        }
                                                    };
                                                    filterOutSingleStringCallables$ = new Function1<Collection<? extends KFunction<?>>, Collection<? extends KFunction<?>>>(isPossibleSingleString$){
                                                        final /* synthetic */ hasCreatorAnnotation.1 $isPossibleSingleString$1;

                                                        /*
                                                         * WARNING - void declaration
                                                         */
                                                        @NotNull
                                                        public final Collection<KFunction<?>> invoke(@NotNull Collection<? extends KFunction<?>> $receiver) {
                                                            void $receiver$iv$iv;
                                                            Iterable $receiver$iv;
                                                            Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
                                                            Iterable iterable = $receiver$iv = (Iterable)$receiver;
                                                            Collection destination$iv$iv = new ArrayList<E>();
                                                            for (T element$iv$iv : $receiver$iv$iv) {
                                                                KFunction it = (KFunction)element$iv$iv;
                                                                if (!(!this.$isPossibleSingleString$1.invoke(it))) continue;
                                                                destination$iv$iv.add(element$iv$iv);
                                                            }
                                                            return (List)destination$iv$iv;
                                                        }
                                                        {
                                                            this.$isPossibleSingleString$1 = var1_1;
                                                            super(1);
                                                        }
                                                    };
                                                    var9_9 = filterOutSingleStringCallables$.invoke(kClass.getConstructors());
                                                    if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                                                        v2 = false;
                                                    } else {
                                                        for (E element$iv : $receiver$iv) {
                                                            block21: {
                                                                it = (KFunction)element$iv /* !! */ ;
                                                                $receiver$iv = it.getAnnotations();
                                                                if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                                                                    v3 = false;
                                                                } else {
                                                                    for (T element$iv : $receiver$iv) {
                                                                        it = (Annotation)element$iv /* !! */ ;
                                                                        if (!Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it)), JsonCreator.class)) continue;
                                                                        v3 = true;
                                                                        break block21;
                                                                    }
                                                                    v3 = false;
                                                                }
                                                            }
                                                            if (!v3) continue;
                                                            v2 = true;
                                                            break block22;
                                                        }
                                                        v2 = false;
                                                    }
                                                }
                                                anyConstructorHasJsonCreator = v2;
                                                v4 = ((AnnotatedConstructor)this.$member).getType();
                                                Intrinsics.checkExpressionValueIsNotNull(v4, "member.type");
                                                v5 = v4.getRawClass();
                                                Intrinsics.checkExpressionValueIsNotNull(v5, "member.type.rawClass");
                                                v6 = KClasses.getCompanionObject(JvmClassMappingKt.getKotlinClass(v5));
                                                if (v6 == null || (v6 = KClasses.getDeclaredFunctions(v6)) == null || (v6 = filterOutSingleStringCallables$.invoke((Collection<KFunction<?>>)v6)) == null) break block27;
                                                $receiver$iv = (Iterable)v6;
                                                if (!($receiver$iv instanceof Collection) || !((Collection)$receiver$iv).isEmpty()) break block28;
                                                v7 = false;
                                                break block25;
                                            }
                                            for (E element$iv : $receiver$iv) {
                                                block24: {
                                                    block23: {
                                                        it = (KFunction)element$iv;
                                                        $receiver$iv = it.getAnnotations();
                                                        if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                                                            v8 = false;
                                                        } else {
                                                            for (E element$iv : $receiver$iv) {
                                                                it = (Annotation)element$iv;
                                                                if (!Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it)), JvmStatic.class)) continue;
                                                                v8 = true;
                                                                break block23;
                                                            }
                                                            v8 = false;
                                                        }
                                                    }
                                                    if (!v8) ** GOTO lbl-1000
                                                    $receiver$iv = it.getAnnotations();
                                                    if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                                                        v9 = false;
                                                    } else {
                                                        for (E element$iv : $receiver$iv) {
                                                            it = (Annotation)element$iv;
                                                            if (!Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it)), JsonCreator.class)) continue;
                                                            v9 = true;
                                                            break block24;
                                                        }
                                                        v9 = false;
                                                    }
                                                }
                                                if (v9) {
                                                    v10 = true;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    v10 = false;
                                                }
                                                if (!v10) continue;
                                                v7 = true;
                                                break block25;
                                            }
                                            v7 = false;
                                            break block25;
                                        }
                                        v7 = false;
                                    }
                                    anyCompanionMethodIsJsonCreator = v7;
                                    element$iv /* !! */  = kConstructor.getParameters();
                                    var22_16 = kConstructor.getParameters().size();
                                    if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                                        v11 = 0;
                                    } else {
                                        count$iv = 0;
                                        for (T element$iv : $receiver$iv) {
                                            it = (KParameter)element$iv;
                                            if (!(it.getName() != null)) continue;
                                            ++count$iv;
                                        }
                                        v11 = count$iv;
                                    }
                                    var23_18 = v11;
                                    areAllParametersValid = var22_16 == var23_18;
                                    isSingleStringConstructor = isPossibleSingleString$.invoke((KFunction<?>)kConstructor);
                                    v12 = implyCreatorAnnotation = isPrimaryConstructor != false && anyConstructorHasJsonCreator == false && anyCompanionMethodIsJsonCreator == false && areAllParametersValid != false && isSingleStringConstructor == false;
                                    break block29;
                                }
                                v12 = false;
                            }
                            return v12;
                        }
                        {
                            this.this$0 = kotlinNamesAnnotationIntrospector;
                            this.$member = annotated;
                            super(1);
                        }
                    });
                }
            }
        }
        return false;
    }

    @Nullable
    protected final String findKotlinParameterName(@NotNull AnnotatedParameter param) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Class<?> clazz = param.getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(clazz, "param.getDeclaringClass()");
        if (KotlinModuleKt.isKotlinClass(clazz)) {
            String string;
            Member member = param.getOwner().getMember();
            if (member instanceof Constructor) {
                Object object;
                int n;
                Constructor ctor = (Constructor)member;
                int ctorParmCount = ctor.getParameterTypes().length;
                try {
                    KFunction kFunction = ReflectJvmMapping.getKotlinFunction(ctor);
                    n = kFunction != null && (kFunction = kFunction.getParameters()) != null ? kFunction.size() : 0;
                }
                catch (KotlinReflectionInternalError ex) {
                    n = 0;
                }
                int ktorParmCount = n;
                string = ktorParmCount > 0 && ktorParmCount == ctorParmCount ? ((object = ReflectJvmMapping.getKotlinFunction(ctor)) != null && (object = object.getParameters()) != null && (object = (KParameter)object.get(param.getIndex())) != null ? object.getName() : null) : null;
            } else if (member instanceof Method) {
                String string2;
                try {
                    Object object;
                    int parmCount;
                    KFunction<?> temp = ReflectJvmMapping.getKotlinFunction((Method)member);
                    KFunction<?> kFunction = temp;
                    KParameter.Kind firstParamKind = kFunction != null && (kFunction = kFunction.getParameters()) != null && (kFunction = (KParameter)CollectionsKt.firstOrNull(kFunction)) != null ? kFunction.getKind() : null;
                    int idx = firstParamKind != KParameter.Kind.VALUE ? param.getIndex() + 1 : param.getIndex();
                    KFunction<?> kFunction2 = temp;
                    int n = kFunction2 != null && (kFunction2 = kFunction2.getParameters()) != null ? kFunction2.size() : (parmCount = 0);
                    string2 = parmCount > idx ? ((object = temp) != null && (object = object.getParameters()) != null && (object = (KParameter)object.get(idx)) != null ? object.getName() : null) : null;
                }
                catch (KotlinReflectionInternalError ex) {
                    string2 = null;
                }
                string = string2;
            } else {
                string = null;
            }
            String name = string;
            return name;
        }
        return null;
    }

    @NotNull
    public final KotlinModule getModule() {
        return this.module;
    }

    @NotNull
    public final ReflectionCache getCache() {
        return this.cache;
    }

    public KotlinNamesAnnotationIntrospector(@NotNull KotlinModule module, @NotNull ReflectionCache cache) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(cache, "cache");
        this.module = module;
        this.cache = cache;
    }
}

