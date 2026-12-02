/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;

public abstract class MultiTargetPlatform
implements Comparable<MultiTargetPlatform> {
    @JvmField
    @NotNull
    public static final ModuleDescriptor.Capability<MultiTargetPlatform> CAPABILITY;
    public static final Companion Companion;

    private MultiTargetPlatform() {
    }

    static {
        Companion = new Companion(null);
        CAPABILITY = new ModuleDescriptor.Capability("MULTI_TARGET_PLATFORM");
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

