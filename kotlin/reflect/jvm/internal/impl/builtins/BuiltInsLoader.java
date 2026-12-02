/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ServiceLoader;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

public interface BuiltInsLoader {
    public static final Companion Companion = kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader$Companion.$$INSTANCE;

    @NotNull
    public PackageFragmentProvider createPackageFragmentProvider(@NotNull StorageManager var1, @NotNull ModuleDescriptor var2, @NotNull Iterable<? extends ClassDescriptorFactory> var3, @NotNull PlatformDependentDeclarationFilter var4, @NotNull AdditionalClassPartsProvider var5);

    public static final class Companion {
        @NotNull
        private static final BuiltInsLoader Instance;
        static final /* synthetic */ Companion $$INSTANCE;

        @NotNull
        public final BuiltInsLoader getInstance() {
            return Instance;
        }

        private Companion() {
        }

        static {
            Companion companion;
            $$INSTANCE = companion = new Companion();
            ServiceLoader<BuiltInsLoader> serviceLoader = ServiceLoader.load(BuiltInsLoader.class, BuiltInsLoader.class.getClassLoader());
            Intrinsics.checkExpressionValueIsNotNull(serviceLoader, "ServiceLoader.load(Built\u2026::class.java.classLoader)");
            Object t = CollectionsKt.first((Iterable)serviceLoader);
            Intrinsics.checkExpressionValueIsNotNull(t, "ServiceLoader.load(Built\u2026java.classLoader).first()");
            Instance = (BuiltInsLoader)t;
        }
    }
}

