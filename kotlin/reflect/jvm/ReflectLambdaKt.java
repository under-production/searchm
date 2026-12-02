/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.jvm.ReflectLambdaKt;
import kotlin.reflect.jvm.internal.EmptyContainerForLocal;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=2, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u00a8\u0006\u0004"}, d2={"reflect", "Lkotlin/reflect/KFunction;", "R", "Lkotlin/Function;", "kotlin-reflection"})
public final class ReflectLambdaKt {
    /*
     * WARNING - void declaration
     */
    @Nullable
    public static final <R> KFunction<R> reflect(@NotNull Function<? extends R> $receiver) {
        void nameResolver;
        Object object;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Metadata metadata2 = $receiver.getClass().getAnnotation(Metadata.class);
        if (metadata2 == null) {
            return null;
        }
        Metadata annotation = metadata2;
        String[] p1 = object = annotation.d1();
        Object object2 = p1;
        Object object3 = !(((String[])object2).length == 0) ? object : null;
        if (object3 == null) {
            return null;
        }
        String[] data2 = object3;
        object2 = JvmProtoBufUtil.readFunctionDataFrom(data2, annotation.d2());
        object = (JvmNameResolver)((Pair)object2).component1();
        ProtoBuf.Function proto = (ProtoBuf.Function)((Pair)object2).component2();
        Class<?> clazz = $receiver.getClass();
        MessageLite messageLite = proto;
        NameResolver nameResolver2 = (NameResolver)nameResolver;
        ProtoBuf.TypeTable typeTable = proto.getTypeTable();
        Intrinsics.checkExpressionValueIsNotNull(typeTable, "proto.typeTable");
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor)UtilKt.deserializeToDescriptor(clazz, messageLite, nameResolver2, new TypeTable(typeTable), reflect.descriptor.1.INSTANCE);
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        SimpleFunctionDescriptor descriptor2 = simpleFunctionDescriptor;
        return new KFunctionImpl(EmptyContainerForLocal.INSTANCE, descriptor2);
    }
}

