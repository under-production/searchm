/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

public final class VersionRequirementTable {
    private final List<ProtoBuf.VersionRequirement> infos;
    @NotNull
    private static final VersionRequirementTable EMPTY;
    public static final Companion Companion;

    private VersionRequirementTable(List<ProtoBuf.VersionRequirement> infos) {
        this.infos = infos;
    }

    static {
        Companion = new Companion(null);
        EMPTY = new VersionRequirementTable(CollectionsKt.<ProtoBuf.VersionRequirement>emptyList());
    }

    public /* synthetic */ VersionRequirementTable(@NotNull List infos, DefaultConstructorMarker $constructor_marker) {
        this(infos);
    }

    public static final class Companion {
        @NotNull
        public final VersionRequirementTable getEMPTY() {
            return EMPTY;
        }

        @NotNull
        public final VersionRequirementTable create(@NotNull ProtoBuf.VersionRequirementTable table) {
            VersionRequirementTable versionRequirementTable;
            Intrinsics.checkParameterIsNotNull(table, "table");
            if (table.getRequirementCount() == 0) {
                versionRequirementTable = this.getEMPTY();
            } else {
                List<ProtoBuf.VersionRequirement> list = table.getRequirementList();
                Intrinsics.checkExpressionValueIsNotNull(list, "table.requirementList");
                versionRequirementTable = new VersionRequirementTable(list, null);
            }
            return versionRequirementTable;
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

