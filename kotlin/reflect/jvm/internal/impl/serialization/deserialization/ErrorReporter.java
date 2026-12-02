/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;

public interface ErrorReporter {
    public static final ErrorReporter DO_NOTHING = new ErrorReporter(){

        @Override
        public void reportIncompleteHierarchy(@NotNull ClassDescriptor descriptor2, @NotNull List<String> unresolvedSuperClasses) {
        }

        @Override
        public void reportCannotInferVisibility(@NotNull CallableMemberDescriptor descriptor2) {
        }
    };

    public void reportIncompleteHierarchy(@NotNull ClassDescriptor var1, @NotNull List<String> var2);

    public void reportCannotInferVisibility(@NotNull CallableMemberDescriptor var1);
}

