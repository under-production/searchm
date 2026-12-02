/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.structure.ReflectJavaMember;
import kotlin.reflect.jvm.internal.structure.ReflectJavaTypeParameter;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u00a2\u0006\u0002\u0010\u0005R\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\f\u00a8\u0006\u0010"}, d2={"Lkotlin/reflect/jvm/internal/structure/ReflectJavaConstructor;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaMember;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaConstructor;", "member", "Ljava/lang/reflect/Constructor;", "(Ljava/lang/reflect/Constructor;)V", "getMember", "()Ljava/lang/reflect/Constructor;", "typeParameters", "", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaTypeParameter;", "getTypeParameters", "()Ljava/util/List;", "valueParameters", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;", "getValueParameters", "descriptors.runtime"})
public final class ReflectJavaConstructor
extends ReflectJavaMember
implements JavaConstructor {
    @NotNull
    private final Constructor<?> member;

    @Override
    @NotNull
    public List<JavaValueParameter> getValueParameters() {
        Annotation[][] annotationArray;
        Type[] typeArray;
        Class klass;
        Type[] types = ((Constructor)this.getMember()).getGenericParameterTypes();
        Intrinsics.checkExpressionValueIsNotNull(types, "types");
        Type[] typeArray2 = types;
        if (typeArray2.length == 0) {
            return CollectionsKt.emptyList();
        }
        Class clazz = klass = ((Constructor)this.getMember()).getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(clazz, "klass");
        if (clazz.getDeclaringClass() != null && !Modifier.isStatic(klass.getModifiers())) {
            Type[] typeArray3 = types;
            int n = 1;
            int n2 = types.length;
            Type[] typeArray4 = Arrays.copyOfRange(typeArray3, n, n2);
            Intrinsics.checkExpressionValueIsNotNull(typeArray4, "java.util.Arrays.copyOfR\u2026this, fromIndex, toIndex)");
            typeArray = typeArray4;
        } else {
            typeArray = types;
        }
        Type[] realTypes = typeArray;
        Annotation[][] annotations2 = ((Constructor)this.getMember()).getParameterAnnotations();
        if (((Object[])annotations2).length < realTypes.length) {
            throw (Throwable)new IllegalStateException("Illegal generic signature: " + this.getMember());
        }
        if (((Object[])annotations2).length > realTypes.length) {
            Intrinsics.checkExpressionValueIsNotNull(annotations2, "annotations");
            Object[] objectArray = (Object[])annotations2;
            int n = ((Object[])annotations2).length - realTypes.length;
            int n3 = ((Object[])annotations2).length;
            Object[] objectArray2 = Arrays.copyOfRange(objectArray, n, n3);
            Intrinsics.checkExpressionValueIsNotNull(objectArray2, "java.util.Arrays.copyOfR\u2026this, fromIndex, toIndex)");
            annotationArray = (Annotation[][])objectArray2;
        } else {
            annotationArray = annotations2;
        }
        Annotation[][] realAnnotations = annotationArray;
        Intrinsics.checkExpressionValueIsNotNull(realTypes, "realTypes");
        Intrinsics.checkExpressionValueIsNotNull(realAnnotations, "realAnnotations");
        return this.getValueParameters(realTypes, realAnnotations, ((Constructor)this.getMember()).isVarArgs());
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        void var3_3;
        void $receiver$iv$iv;
        TypeVariable<Constructor<T>>[] $receiver$iv;
        TypeVariable<Constructor<T>>[] typeVariableArray = ((Constructor)this.getMember()).getTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(typeVariableArray, "member.typeParameters");
        TypeVariable<Constructor<T>>[] typeVariableArray2 = $receiver$iv = typeVariableArray;
        Collection destination$iv$iv = new ArrayList($receiver$iv.length);
        int n = ((void)$receiver$iv$iv).length;
        for (int i = 0; i < n; ++i) {
            void p1;
            void item$iv$iv;
            void var7_7 = item$iv$iv = $receiver$iv$iv[i];
            Collection collection = destination$iv$iv;
            ReflectJavaTypeParameter reflectJavaTypeParameter = new ReflectJavaTypeParameter((TypeVariable<?>)p1);
            collection.add(reflectJavaTypeParameter);
        }
        return (List)var3_3;
    }

    @Override
    @NotNull
    public Constructor<?> getMember() {
        return this.member;
    }

    public ReflectJavaConstructor(@NotNull Constructor<?> member) {
        Intrinsics.checkParameterIsNotNull(member, "member");
        this.member = member;
    }
}

