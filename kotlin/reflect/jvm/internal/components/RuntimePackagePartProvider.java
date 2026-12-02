/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.components;

import java.io.Closeable;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.load.kotlin.ModuleMappingUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ModuleMapping;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.PackageParts;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lkotlin/reflect/jvm/internal/components/RuntimePackagePartProvider;", "Lkotlin/reflect/jvm/internal/impl/descriptors/PackagePartProvider;", "classLoader", "Ljava/lang/ClassLoader;", "(Ljava/lang/ClassLoader;)V", "module2Mapping", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/ModuleMapping;", "findMetadataPackageParts", "", "packageFqName", "findPackageParts", "getAnnotationsOnBinaryModule", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "moduleName", "registerModule", "", "descriptors.runtime"})
public final class RuntimePackagePartProvider
implements PackagePartProvider {
    private final ConcurrentHashMap<String, ModuleMapping> module2Mapping;
    private final ClassLoader classLoader;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void registerModule(@NotNull String moduleName) {
        ModuleMapping mapping;
        ModuleMapping moduleMapping;
        ModuleMapping moduleMapping2;
        Intrinsics.checkParameterIsNotNull(moduleName, "moduleName");
        try {
            ModuleMapping moduleMapping3;
            String resourcePath = "META-INF/" + moduleName + '.' + ModuleMapping.MAPPING_FILE_EXT;
            InputStream inputStream = this.classLoader.getResourceAsStream(resourcePath);
            if (inputStream != null) {
                Closeable closeable = inputStream;
                Throwable throwable = null;
                try {
                    InputStream stream = (InputStream)closeable;
                    ModuleMapping moduleMapping4 = ModuleMappingUtilKt.loadModuleMapping(ModuleMapping.Companion, ByteStreamsKt.readBytes$default(stream, 0, 1, null), resourcePath, DeserializationConfiguration.Default.INSTANCE);
                    moduleMapping3 = moduleMapping4;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    CloseableKt.closeFinally(closeable, throwable);
                }
            } else {
                moduleMapping3 = null;
            }
            moduleMapping2 = moduleMapping3;
        }
        catch (Exception e) {
            moduleMapping2 = null;
        }
        if ((moduleMapping = (mapping = moduleMapping2)) == null) {
            moduleMapping = ModuleMapping.EMPTY;
        }
        this.module2Mapping.putIfAbsent(moduleName, moduleMapping);
    }

    @Override
    @NotNull
    public List<String> findPackageParts(@NotNull String packageFqName) {
        Iterable $receiver$iv$iv;
        Iterable $receiver$iv;
        Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
        Collection<ModuleMapping> collection = this.module2Mapping.values();
        Intrinsics.checkExpressionValueIsNotNull(collection, "module2Mapping.values");
        Iterable iterable = $receiver$iv = (Iterable)collection;
        Collection destination$iv$iv = new ArrayList();
        void $receiver$iv$iv$iv = $receiver$iv$iv;
        for (Object element$iv$iv$iv : $receiver$iv$iv$iv) {
            PackageParts packageParts;
            Object element$iv$iv = element$iv$iv$iv;
            ModuleMapping it = (ModuleMapping)element$iv$iv;
            if (it.findPackageParts(packageFqName) == null) continue;
            PackageParts it$iv$iv = packageParts;
            destination$iv$iv.add(it$iv$iv);
        }
        $receiver$iv = (List)destination$iv$iv;
        $receiver$iv$iv = $receiver$iv;
        destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            PackageParts it = (PackageParts)element$iv$iv;
            Iterable list$iv$iv = it.getParts();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return CollectionsKt.distinct((List)destination$iv$iv);
    }

    public RuntimePackagePartProvider(@NotNull ClassLoader classLoader) {
        Intrinsics.checkParameterIsNotNull(classLoader, "classLoader");
        this.classLoader = classLoader;
        this.module2Mapping = new ConcurrentHashMap();
    }
}

