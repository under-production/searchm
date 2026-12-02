/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface AnnotationDescriptor {
    @NotNull
    public KotlinType getType();

    @Nullable
    public FqName getFqName();

    @NotNull
    public Map<Name, ConstantValue<?>> getAllValueArguments();

    @NotNull
    public SourceElement getSource();

    public static final class DefaultImpls {
        @Nullable
        public static FqName getFqName(AnnotationDescriptor $this) {
            Object object;
            Object p1;
            Object object2 = DescriptorUtilsKt.getAnnotationClass($this);
            return object2 != null && (object2 = !ErrorUtils.isError((DeclarationDescriptor)(p1 = (DeclarationDescriptor)(object = object2))) ? object : null) != null && (object2 = DescriptorUtilsKt.getFqNameUnsafe((DeclarationDescriptor)object2)) != null && (object2 = ((FqNameUnsafe)(p1 = (object = object2))).isSafe() ? object : null) != null ? ((FqNameUnsafe)object2).toSafe() : null;
        }
    }
}

