/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.structure.ReflectJavaType;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0001X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2={"Lkotlin/reflect/jvm/internal/structure/ReflectJavaArrayType;", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;", "reflectType", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)V", "componentType", "getComponentType", "()Lkotlin/reflect/jvm/internal/structure/ReflectJavaType;", "getReflectType", "()Ljava/lang/reflect/Type;", "descriptors.runtime"})
public final class ReflectJavaArrayType
extends ReflectJavaType
implements JavaArrayType {
    @NotNull
    private final ReflectJavaType componentType;
    @NotNull
    private final Type reflectType;

    @Override
    @NotNull
    public ReflectJavaType getComponentType() {
        return this.componentType;
    }

    @Override
    @NotNull
    protected Type getReflectType() {
        return this.reflectType;
    }

    public ReflectJavaArrayType(@NotNull Type reflectType) {
        ReflectJavaType reflectJavaType;
        ReflectJavaType reflectJavaType2;
        Intrinsics.checkParameterIsNotNull(reflectType, "reflectType");
        this.reflectType = reflectType;
        Type type2 = this.getReflectType();
        ReflectJavaArrayType reflectJavaArrayType = this;
        Type $receiver = type2;
        if ($receiver instanceof GenericArrayType) {
            Type type3 = ((GenericArrayType)$receiver).getGenericComponentType();
            Intrinsics.checkExpressionValueIsNotNull(type3, "genericComponentType");
            reflectJavaType2 = ReflectJavaType.Factory.create(type3);
        } else if ($receiver instanceof Class && ((Class)$receiver).isArray()) {
            Class<?> clazz = ((Class)$receiver).getComponentType();
            Intrinsics.checkExpressionValueIsNotNull(clazz, "getComponentType()");
            reflectJavaType2 = ReflectJavaType.Factory.create(clazz);
        } else {
            throw (Throwable)new IllegalArgumentException("Not an array type (" + this.getReflectType().getClass() + "): " + this.getReflectType());
        }
        reflectJavaArrayType.componentType = reflectJavaType = reflectJavaType2;
    }
}

