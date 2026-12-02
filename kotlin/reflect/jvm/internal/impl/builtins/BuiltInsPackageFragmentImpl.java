/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.builtins;

import java.io.Closeable;
import java.io.InputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInSerializerProtocol;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsBinaryVersion;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

public final class BuiltInsPackageFragmentImpl
extends DeserializedPackageFragmentImpl
implements BuiltInsPackageFragment {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public BuiltInsPackageFragmentImpl(@NotNull FqName fqName2, @NotNull StorageManager storageManager, @NotNull ModuleDescriptor module, @NotNull InputStream inputStream) {
        ProtoBuf.PackageFragment packageFragment;
        ProtoBuf.PackageFragment packageFragment2;
        Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Closeable closeable = inputStream;
        ModuleDescriptor moduleDescriptor = module;
        StorageManager storageManager2 = storageManager;
        FqName fqName3 = fqName2;
        BuiltInsPackageFragmentImpl builtInsPackageFragmentImpl = this;
        Throwable throwable = null;
        try {
            InputStream stream = (InputStream)closeable;
            BuiltInsBinaryVersion version = BuiltInsBinaryVersion.Companion.readFrom(stream);
            if (!version.isCompatible()) {
                throw (Throwable)new UnsupportedOperationException("Kotlin built-in definition format version is not supported: " + "expected " + BuiltInsBinaryVersion.INSTANCE + ", actual " + version + ". " + "Please update Kotlin");
            }
            packageFragment2 = ProtoBuf.PackageFragment.parseFrom(stream, BuiltInSerializerProtocol.INSTANCE.getExtensionRegistry());
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
        ProtoBuf.PackageFragment packageFragment3 = packageFragment = packageFragment2;
        Intrinsics.checkExpressionValueIsNotNull(packageFragment3, "inputStream.use { stream\u2026ocol.extensionRegistry)\n}");
        super(fqName3, storageManager2, moduleDescriptor, packageFragment3, null);
    }
}

