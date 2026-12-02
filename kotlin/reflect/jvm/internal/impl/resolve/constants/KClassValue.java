/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public final class KClassValue
extends ConstantValue<KotlinType> {
    private final KotlinType type;

    @Override
    @NotNull
    public KotlinType getType(@NotNull ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        return this.type;
    }

    @Override
    @NotNull
    public KotlinType getValue() {
        KotlinType kotlinType = CollectionsKt.single(this.type.getArguments()).getType();
        Intrinsics.checkExpressionValueIsNotNull(kotlinType, "type.arguments.single().type");
        return kotlinType;
    }

    public KClassValue(@NotNull KotlinType type2) {
        Intrinsics.checkParameterIsNotNull(type2, "type");
        super(type2);
        this.type = type2;
    }
}

