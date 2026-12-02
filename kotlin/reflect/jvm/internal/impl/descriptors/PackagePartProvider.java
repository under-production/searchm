/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface PackagePartProvider {
    @NotNull
    public List<String> findPackageParts(@NotNull String var1);
}

