/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.java.JvmBytecodeBinaryVersion;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmMetadataVersion;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class KotlinClassHeader {
    @NotNull
    private final Kind kind;
    @NotNull
    private final JvmMetadataVersion metadataVersion;
    @NotNull
    private final JvmBytecodeBinaryVersion bytecodeVersion;
    @Nullable
    private final String[] data;
    @Nullable
    private final String[] incompatibleData;
    @Nullable
    private final String[] strings;
    @Nullable
    private final String extraString;
    private final int extraInt;
    @Nullable
    private final String packageName;

    @Nullable
    public final String getMultifileClassName() {
        String string;
        String it = string = this.extraString;
        return this.kind == Kind.MULTIFILE_CLASS_PART ? string : null;
    }

    @NotNull
    public final List<String> getMultifilePartNames() {
        Object object;
        String[] it = object = this.data;
        Object object2 = this.kind == Kind.MULTIFILE_CLASS ? object : null;
        Object object3 = object = object2 != null ? ArraysKt.asList(object2) : null;
        if (object == null) {
            object3 = CollectionsKt.emptyList();
        }
        return object3;
    }

    public final boolean isPreRelease() {
        return (this.extraInt & 2) != 0;
    }

    @NotNull
    public String toString() {
        return (Object)((Object)this.kind) + " version=" + this.metadataVersion;
    }

    @NotNull
    public final Kind getKind() {
        return this.kind;
    }

    @NotNull
    public final JvmMetadataVersion getMetadataVersion() {
        return this.metadataVersion;
    }

    @Nullable
    public final String[] getData() {
        return this.data;
    }

    @Nullable
    public final String[] getIncompatibleData() {
        return this.incompatibleData;
    }

    @Nullable
    public final String[] getStrings() {
        return this.strings;
    }

    public KotlinClassHeader(@NotNull Kind kind, @NotNull JvmMetadataVersion metadataVersion, @NotNull JvmBytecodeBinaryVersion bytecodeVersion, @Nullable String[] data2, @Nullable String[] incompatibleData, @Nullable String[] strings, @Nullable String extraString, int extraInt, @Nullable String packageName) {
        Intrinsics.checkParameterIsNotNull((Object)kind, "kind");
        Intrinsics.checkParameterIsNotNull(metadataVersion, "metadataVersion");
        Intrinsics.checkParameterIsNotNull(bytecodeVersion, "bytecodeVersion");
        this.kind = kind;
        this.metadataVersion = metadataVersion;
        this.bytecodeVersion = bytecodeVersion;
        this.data = data2;
        this.incompatibleData = incompatibleData;
        this.strings = strings;
        this.extraString = extraString;
        this.extraInt = extraInt;
        this.packageName = packageName;
    }

    public static final class Kind
    extends Enum<Kind> {
        public static final /* enum */ Kind UNKNOWN;
        public static final /* enum */ Kind CLASS;
        public static final /* enum */ Kind FILE_FACADE;
        public static final /* enum */ Kind SYNTHETIC_CLASS;
        public static final /* enum */ Kind MULTIFILE_CLASS;
        public static final /* enum */ Kind MULTIFILE_CLASS_PART;
        private static final /* synthetic */ Kind[] $VALUES;
        private final int id;
        private static final Map<Integer, Kind> entryById;
        public static final Companion Companion;

        /*
         * WARNING - void declaration
         */
        static {
            void var3_4;
            Map map2;
            void $receiver$iv$iv;
            void $receiver$iv;
            UNKNOWN = new Kind(0);
            CLASS = new Kind(1);
            FILE_FACADE = new Kind(2);
            SYNTHETIC_CLASS = new Kind(3);
            MULTIFILE_CLASS = new Kind(4);
            MULTIFILE_CLASS_PART = new Kind(5);
            $VALUES = new Kind[]{UNKNOWN, CLASS, FILE_FACADE, SYNTHETIC_CLASS, MULTIFILE_CLASS, MULTIFILE_CLASS_PART};
            Companion = new Companion(null);
            Kind[] kindArray = Kind.values();
            Kind[] kindArray2 = $VALUES;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(((void)$receiver$iv).length), 16);
            void var2_3 = $receiver$iv;
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            int n = ((void)$receiver$iv$iv).length;
            for (int i = 0; i < n; ++i) {
                void receiver;
                void element$iv$iv;
                void var7_8 = element$iv$iv = $receiver$iv$iv[i];
                map2 = destination$iv$iv;
                Integer n2 = receiver.id;
                map2.put(n2, element$iv$iv);
            }
            map2 = var3_4;
            Kind[] kindArray3 = kindArray2;
            entryById = map2;
        }

        protected Kind(int id) {
            this.id = id;
        }

        public static Kind[] values() {
            return (Kind[])$VALUES.clone();
        }

        public static Kind valueOf(String string) {
            return Enum.valueOf(Kind.class, string);
        }

        @JvmStatic
        @NotNull
        public static final Kind getById(int id) {
            return Companion.getById(id);
        }

        public static final class Companion {
            @JvmStatic
            @NotNull
            public final Kind getById(int id) {
                Kind kind = (Kind)((Object)entryById.get(id));
                if (kind == null) {
                    kind = UNKNOWN;
                }
                return kind;
            }

            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }
}

