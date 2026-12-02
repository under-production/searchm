/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

public interface DeserializationConfiguration {
    public boolean getSkipMetadataVersionCheck();

    public boolean getReportErrorsOnPreReleaseDependencies();

    public boolean getTypeAliasesAllowed();

    public boolean isJvmPackageNameSupported();

    public boolean getReleaseCoroutines();

    public static final class Default
    implements DeserializationConfiguration {
        public static final Default INSTANCE;

        private Default() {
        }

        static {
            Default default_;
            INSTANCE = default_ = new Default();
        }

        @Override
        public boolean getSkipMetadataVersionCheck() {
            return DefaultImpls.getSkipMetadataVersionCheck(this);
        }

        @Override
        public boolean getReportErrorsOnPreReleaseDependencies() {
            return DefaultImpls.getReportErrorsOnPreReleaseDependencies(this);
        }

        @Override
        public boolean getTypeAliasesAllowed() {
            return DefaultImpls.getTypeAliasesAllowed(this);
        }

        @Override
        public boolean isJvmPackageNameSupported() {
            return DefaultImpls.isJvmPackageNameSupported(this);
        }

        @Override
        public boolean getReleaseCoroutines() {
            return DefaultImpls.getReleaseCoroutines(this);
        }
    }

    public static final class DefaultImpls {
        public static boolean getSkipMetadataVersionCheck(DeserializationConfiguration $this) {
            return false;
        }

        public static boolean getReportErrorsOnPreReleaseDependencies(DeserializationConfiguration $this) {
            return false;
        }

        public static boolean getTypeAliasesAllowed(DeserializationConfiguration $this) {
            return true;
        }

        public static boolean isJvmPackageNameSupported(DeserializationConfiguration $this) {
            return true;
        }

        public static boolean getReleaseCoroutines(DeserializationConfiguration $this) {
            return false;
        }
    }
}

