/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.AnnotationConstructorCallerKt;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=2, d1={"\u00000\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a6\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH\u0002\u001a$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u00a8\u0006\u0012\u00b2\u0006\r\u0010\u0013\u001a\u00020\rX\u008a\u0084\u0002\u00a2\u0006\u0000\u00b2\u0006\r\u0010\u0014\u001a\u00020\tX\u008a\u0084\u0002\u00a2\u0006\u0000"}, d2={"createAnnotationInstance", "", "annotationClass", "Ljava/lang/Class;", "methods", "", "Ljava/lang/reflect/Method;", "values", "", "", "throwIllegalArgumentType", "", "index", "", "name", "expectedJvmType", "transformKotlinToJvm", "expectedType", "kotlin-reflection", "hashCode", "toString"})
public final class AnnotationConstructorCallerKt {
    static final /* synthetic */ KProperty[] $$delegatedProperties;

    static {
        $$delegatedProperties = new KProperty[]{Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(AnnotationConstructorCallerKt.class, "kotlin-reflection"), "hashCode", "<v#0>")), Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(AnnotationConstructorCallerKt.class, "kotlin-reflection"), "toString", "<v#1>"))};
    }

    /*
     * WARNING - void declaration
     */
    private static final Object transformKotlinToJvm(@Nullable Object $receiver, Class<?> expectedType) {
        Object[] objectArray;
        Object object = $receiver;
        if (object instanceof Class) {
            return null;
        }
        if (object instanceof KClass) {
            objectArray = JvmClassMappingKt.getJavaClass((KClass)$receiver);
        } else if (object instanceof Object[]) {
            if ((Object[])$receiver instanceof Class[]) {
                return null;
            }
            if ((Object[])$receiver instanceof KClass[]) {
                void $receiver$iv$iv;
                Object object2 = $receiver;
                if (object2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                }
                Object $receiver$iv = (KClass[])object2;
                KClass[] kClassArray = $receiver$iv;
                Collection destination$iv$iv = new ArrayList(((KClass[])$receiver$iv).length);
                int n = ((void)$receiver$iv$iv).length;
                for (int i = 0; i < n; ++i) {
                    void receiver;
                    void item$iv$iv;
                    void var10_9 = item$iv$iv = $receiver$iv$iv[i];
                    Collection collection = destination$iv$iv;
                    Class<void> clazz = JvmClassMappingKt.getJavaClass(receiver);
                    collection.add(clazz);
                }
                $receiver$iv = (List)destination$iv$iv;
                Object thisCollection$iv = $receiver$iv;
                objectArray = thisCollection$iv.toArray(new Class[0]);
                if (objectArray == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } else {
                objectArray = (Object[])$receiver;
            }
        } else {
            objectArray = $receiver;
        }
        Object[] result = objectArray;
        return expectedType.isInstance(result) ? result : null;
    }

    private static final Void throwIllegalArgumentType(int index, String name, Class<?> expectedJvmType) {
        String string;
        KClass kotlinClass2;
        KClass kClass = Intrinsics.areEqual(expectedJvmType, Class.class) ? Reflection.getOrCreateKotlinClass(KClass.class) : (kotlinClass2 = expectedJvmType.isArray() && Intrinsics.areEqual(expectedJvmType.getComponentType(), Class.class) ? Reflection.getOrCreateKotlinClass(KClass[].class) : JvmClassMappingKt.getKotlinClass(expectedJvmType));
        if (Intrinsics.areEqual(kotlinClass2.getQualifiedName(), Reflection.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
            StringBuilder stringBuilder = new StringBuilder().append(kotlinClass2.getQualifiedName()).append('<');
            Class<?> clazz = JvmClassMappingKt.getJavaClass(kotlinClass2).getComponentType();
            Intrinsics.checkExpressionValueIsNotNull(clazz, "kotlinClass.java.componentType");
            string = stringBuilder.append(JvmClassMappingKt.getKotlinClass(clazz).getQualifiedName()).append('>').toString();
        } else {
            string = kotlinClass2.getQualifiedName();
        }
        String typeString = string;
        throw (Throwable)new IllegalArgumentException("Argument #" + index + ' ' + name + " is not of the required type " + typeString);
    }

    private static final Object createAnnotationInstance(Class<?> annotationClass, List<Method> methods2, Map<String, ? extends Object> values2) {
        Function1<Object, Boolean> equals$ = new Function1<Object, Boolean>(annotationClass, methods2, values2){
            final /* synthetic */ Class $annotationClass;
            final /* synthetic */ List $methods;
            final /* synthetic */ Map $values;

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final boolean invoke(@Nullable Object other) {
                boolean bl;
                Object object;
                Object object2 = other;
                if (!(object2 instanceof Annotation)) {
                    object2 = null;
                }
                if (!Intrinsics.areEqual((object = (Annotation)object2) != null && (object = JvmClassMappingKt.getAnnotationClass(object)) != null ? JvmClassMappingKt.getJavaClass(object) : null, this.$annotationClass)) return false;
                Iterable $receiver$iv = this.$methods;
                if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                    return true;
                }
                Iterator<T> iterator2 = $receiver$iv.iterator();
                do {
                    if (!iterator2.hasNext()) return true;
                    T element$iv = iterator2.next();
                    Method method = (Method)element$iv;
                    V ours = this.$values.get(method.getName());
                    Object theirs = method.invoke(other, new Object[0]);
                    V v = ours;
                    if (v instanceof boolean[]) {
                        Object object3 = theirs;
                        if (object3 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.BooleanArray");
                        }
                        bl = Arrays.equals((boolean[])ours, (boolean[])object3);
                        continue;
                    }
                    if (v instanceof char[]) {
                        Object object4 = theirs;
                        if (object4 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharArray");
                        }
                        bl = Arrays.equals((char[])ours, (char[])object4);
                        continue;
                    }
                    if (v instanceof byte[]) {
                        Object object5 = theirs;
                        if (object5 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.ByteArray");
                        }
                        bl = Arrays.equals((byte[])ours, (byte[])object5);
                        continue;
                    }
                    if (v instanceof short[]) {
                        Object object6 = theirs;
                        if (object6 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.ShortArray");
                        }
                        bl = Arrays.equals((short[])ours, (short[])object6);
                        continue;
                    }
                    if (v instanceof int[]) {
                        Object object7 = theirs;
                        if (object7 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.IntArray");
                        }
                        bl = Arrays.equals((int[])ours, (int[])object7);
                        continue;
                    }
                    if (v instanceof float[]) {
                        Object object8 = theirs;
                        if (object8 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.FloatArray");
                        }
                        bl = Arrays.equals((float[])ours, (float[])object8);
                        continue;
                    }
                    if (v instanceof long[]) {
                        Object object9 = theirs;
                        if (object9 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.LongArray");
                        }
                        bl = Arrays.equals((long[])ours, (long[])object9);
                        continue;
                    }
                    if (v instanceof double[]) {
                        Object object10 = theirs;
                        if (object10 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.DoubleArray");
                        }
                        bl = Arrays.equals((double[])ours, (double[])object10);
                        continue;
                    }
                    if (v instanceof Object[]) {
                        Object object11 = theirs;
                        if (object11 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<*>");
                        }
                        bl = Arrays.equals((Object[])ours, (Object[])object11);
                        continue;
                    }
                    bl = Intrinsics.areEqual(ours, theirs);
                } while (bl);
                return false;
            }
            {
                this.$annotationClass = clazz;
                this.$methods = list;
                this.$values = map2;
                super(1);
            }
        };
        KProperty kProperty = $$delegatedProperties[0];
        Lazy hashCode2 = LazyKt.lazy((Function0)new Function0<Integer>(values2){
            final /* synthetic */ Map $values;

            /*
             * WARNING - void declaration
             */
            public final int invoke() {
                void var2_2;
                Iterable $receiver$iv = this.$values.entrySet();
                int sum$iv = 0;
                for (T element$iv : $receiver$iv) {
                    void key;
                    void entry;
                    Map.Entry entry2 = (Map.Entry)element$iv;
                    int n = sum$iv;
                    void var6_7 = entry;
                    V v = var6_7;
                    String string = (String)v.getKey();
                    v = var6_7;
                    V value = v.getValue();
                    int valueHash = (v = value) instanceof boolean[] ? Arrays.hashCode((boolean[])value) : (v instanceof char[] ? Arrays.hashCode((char[])value) : (v instanceof byte[] ? Arrays.hashCode((byte[])value) : (v instanceof short[] ? Arrays.hashCode((short[])value) : (v instanceof int[] ? Arrays.hashCode((int[])value) : (v instanceof float[] ? Arrays.hashCode((float[])value) : (v instanceof long[] ? Arrays.hashCode((long[])value) : (v instanceof double[] ? Arrays.hashCode((double[])value) : (v instanceof Object[] ? Arrays.hashCode((Object[])value) : value.hashCode()))))))));
                    int n2 = 127 * key.hashCode() ^ valueHash;
                    sum$iv = n + n2;
                }
                return (int)var2_2;
            }
            {
                this.$values = map2;
                super(0);
            }
        });
        KProperty kProperty2 = $$delegatedProperties[1];
        Lazy toString2 = LazyKt.lazy((Function0)new Function0<String>(annotationClass, values2){
            final /* synthetic */ Class $annotationClass;
            final /* synthetic */ Map $values;

            @NotNull
            public final String invoke() {
                StringBuilder stringBuilder;
                StringBuilder $receiver = stringBuilder = new StringBuilder();
                $receiver.append('@');
                $receiver.append(this.$annotationClass.getCanonicalName());
                CollectionsKt.joinTo$default(this.$values.entrySet(), $receiver, ", ", "(", ")", 0, null, createAnnotationInstance.toString.1.1.INSTANCE, 48, null);
                String string = stringBuilder.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            {
                this.$annotationClass = clazz;
                this.$values = map2;
                super(0);
            }
        });
        Object object = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new InvocationHandler(annotationClass, toString2, kProperty2, hashCode2, kProperty, equals$, values2){
            final /* synthetic */ Class $annotationClass;
            final /* synthetic */ Lazy $toString;
            final /* synthetic */ KProperty $toString$metadata;
            final /* synthetic */ Lazy $hashCode;
            final /* synthetic */ KProperty $hashCode$metadata;
            final /* synthetic */ createAnnotationInstance.1 $equals$1;
            final /* synthetic */ Map $values;

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            @Nullable
            public final Object invoke(Object proxy, Method method, Object[] args) {
                block13: {
                    block10: {
                        block11: {
                            block12: {
                                v0 = method;
                                Intrinsics.checkExpressionValueIsNotNull(v0, "method");
                                v1 = var5_5 = (name = v0.getName());
                                if (v1 == null) break block10;
                                switch (v1.hashCode()) {
                                    case 147696667: {
                                        if (!var5_5.equals("hashCode")) ** break;
                                        break block11;
                                    }
                                    case 1444986633: {
                                        if (!var5_5.equals("annotationType")) ** break;
                                        break;
                                    }
                                    case -1776922004: {
                                        if (!var5_5.equals("toString")) ** break;
                                        break block12;
                                    }
                                }
                                v2 /* !! */  = this.$annotationClass;
                                break block13;
                            }
                            var6_6 = this.$toString;
                            var7_9 = null;
                            var8_11 = this.$toString$metadata;
                            v2 /* !! */  = var6_6.getValue();
                            break block13;
                        }
                        var6_7 = this.$hashCode;
                        var7_10 = null;
                        var8_12 = this.$hashCode$metadata;
                        v2 /* !! */  = var6_7.getValue();
                        break block13;
                    }
                    if (!Intrinsics.areEqual(name, "equals")) ** GOTO lbl-1000
                    if (args == null) ** GOTO lbl-1000
                    if (args.length == 1) {
                        v2 /* !! */  = Boolean.valueOf(this.$equals$1.invoke(ArraysKt.single(args)));
                    } else if (this.$values.containsKey(name)) {
                        v2 /* !! */  = this.$values.get(name);
                    } else {
                        var6_8 = args;
                        var11_13 = new StringBuilder().append("Method is not supported: ").append(method).append(" (args: ");
                        v3 = $receiver$iv;
                        if (v3 == null) {
                            v3 = new Object[]{};
                        }
                        var12_14 = v3;
                        var13_15 = var11_13.append(ArraysKt.toList(var12_14)).append(')').toString();
                        throw (Throwable)new KotlinReflectionInternalError(var13_15);
                    }
                }
                return v2 /* !! */ ;
            }
            {
                this.$annotationClass = clazz;
                this.$toString = lazy;
                this.$toString$metadata = kProperty;
                this.$hashCode = lazy2;
                this.$hashCode$metadata = kProperty2;
                this.$equals$1 = var6_6;
                this.$values = map2;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(object, "Proxy.newProxyInstance(a\u2026        }\n        }\n    }");
        return object;
    }

    @Nullable
    public static final /* synthetic */ Object access$transformKotlinToJvm(@Nullable Object $receiver, @NotNull Class expectedType) {
        return AnnotationConstructorCallerKt.transformKotlinToJvm($receiver, expectedType);
    }

    @NotNull
    public static final /* synthetic */ Void access$throwIllegalArgumentType(int index, @NotNull String name, @NotNull Class expectedJvmType) {
        return AnnotationConstructorCallerKt.throwIllegalArgumentType(index, name, expectedJvmType);
    }

    @NotNull
    public static final /* synthetic */ Object access$createAnnotationInstance(@NotNull Class annotationClass, @NotNull List methods2, @NotNull Map values2) {
        return AnnotationConstructorCallerKt.createAnnotationInstance(annotationClass, methods2, values2);
    }
}

