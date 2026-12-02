/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

public final class StringValue
extends ConstantValue<String> {
    @Override
    @NotNull
    public SimpleType getType(@NotNull ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        return module.getBuiltIns().getStringType();
    }

    @Override
    @NotNull
    public String toString() {
        return '\"' + (String)this.getValue() + '\"';
    }

    public StringValue(@NotNull String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        super(value);
    }
}

