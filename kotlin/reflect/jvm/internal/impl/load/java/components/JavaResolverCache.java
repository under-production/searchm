/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface JavaResolverCache {
    public static final JavaResolverCache EMPTY = new JavaResolverCache(){

        @Override
        @Nullable
        public ClassDescriptor getClassResolvedFromSource(@NotNull FqName fqName2) {
            return null;
        }

        @Override
        public void recordMethod(@NotNull JavaMethod method, @NotNull SimpleFunctionDescriptor descriptor2) {
        }

        @Override
        public void recordConstructor(@NotNull JavaElement element, @NotNull ConstructorDescriptor descriptor2) {
        }

        @Override
        public void recordField(@NotNull JavaField field, @NotNull PropertyDescriptor descriptor2) {
        }

        @Override
        public void recordClass(@NotNull JavaClass javaClass, @NotNull ClassDescriptor descriptor2) {
        }
    };

    @Nullable
    public ClassDescriptor getClassResolvedFromSource(@NotNull FqName var1);

    public void recordMethod(@NotNull JavaMethod var1, @NotNull SimpleFunctionDescriptor var2);

    public void recordConstructor(@NotNull JavaElement var1, @NotNull ConstructorDescriptor var2);

    public void recordField(@NotNull JavaField var1, @NotNull PropertyDescriptor var2);

    public void recordClass(@NotNull JavaClass var1, @NotNull ClassDescriptor var2);
}

