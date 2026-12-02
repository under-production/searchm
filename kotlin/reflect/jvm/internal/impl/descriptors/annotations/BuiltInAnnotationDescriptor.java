/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;

public final class BuiltInAnnotationDescriptor
implements AnnotationDescriptor {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final Lazy type$delegate;
    private final KotlinBuiltIns builtIns;
    @NotNull
    private final FqName fqName;
    @NotNull
    private final Map<Name, ConstantValue<?>> allValueArguments;

    static {
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BuiltInAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/KotlinType;"))};
    }

    @Override
    @NotNull
    public KotlinType getType() {
        Lazy lazy = this.type$delegate;
        BuiltInAnnotationDescriptor builtInAnnotationDescriptor = this;
        KProperty kProperty = $$delegatedProperties[0];
        return (KotlinType)lazy.getValue();
    }

    @Override
    @NotNull
    public SourceElement getSource() {
        SourceElement sourceElement = SourceElement.NO_SOURCE;
        Intrinsics.checkExpressionValueIsNotNull(sourceElement, "SourceElement.NO_SOURCE");
        return sourceElement;
    }

    @Override
    @NotNull
    public FqName getFqName() {
        return this.fqName;
    }

    @Override
    @NotNull
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return this.allValueArguments;
    }

    public BuiltInAnnotationDescriptor(@NotNull KotlinBuiltIns builtIns, @NotNull FqName fqName2, @NotNull Map<Name, ? extends ConstantValue<?>> allValueArguments2) {
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
        Intrinsics.checkParameterIsNotNull(allValueArguments2, "allValueArguments");
        this.builtIns = builtIns;
        this.fqName = fqName2;
        this.allValueArguments = allValueArguments2;
        this.type$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)new Function0<SimpleType>(this){
            final /* synthetic */ BuiltInAnnotationDescriptor this$0;

            @NotNull
            public final SimpleType invoke() {
                ClassDescriptor classDescriptor = BuiltInAnnotationDescriptor.access$getBuiltIns$p(this.this$0).getBuiltInClassByFqName(this.this$0.getFqName());
                Intrinsics.checkExpressionValueIsNotNull(classDescriptor, "builtIns.getBuiltInClassByFqName(fqName)");
                return classDescriptor.getDefaultType();
            }
            {
                this.this$0 = builtInAnnotationDescriptor;
                super(0);
            }
        });
    }

    @NotNull
    public static final /* synthetic */ KotlinBuiltIns access$getBuiltIns$p(BuiltInAnnotationDescriptor $this) {
        return $this.builtIns;
    }
}

