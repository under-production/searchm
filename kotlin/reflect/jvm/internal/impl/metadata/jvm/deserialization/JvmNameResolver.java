/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver$WhenMappings;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class JvmNameResolver
implements NameResolver {
    private final Set<Integer> localNameIndices;
    @NotNull
    private final List<JvmProtoBuf.StringTableTypes.Record> records;
    @NotNull
    private final JvmProtoBuf.StringTableTypes types;
    @NotNull
    private final String[] strings;
    @NotNull
    private static final List<String> PREDEFINED_STRINGS;
    private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;
    public static final Companion Companion;

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public String getString(int index) {
        JvmProtoBuf.StringTableTypes.Record.Operation operation;
        Object object;
        int n;
        String string;
        JvmProtoBuf.StringTableTypes.Record record = this.records.get(index);
        String string2 = record.hasString() ? record.getString() : (string = record.hasPredefinedIndex() && 0 <= (n = record.getPredefinedIndex()) && ((Collection)PREDEFINED_STRINGS).size() > n ? PREDEFINED_STRINGS.get(record.getPredefinedIndex()) : this.strings[index]);
        if (record.getSubstringIndexCount() >= 2) {
            void begin;
            object = record.getSubstringIndexList();
            List<Integer> list = object;
            Integer n2 = list.get(0);
            list = object;
            Integer end = list.get(1);
            void v1 = begin;
            Intrinsics.checkExpressionValueIsNotNull(v1, "begin");
            if (Intrinsics.compare(0, v1.intValue()) <= 0) {
                int n3 = begin.intValue();
                Integer n4 = end;
                Intrinsics.checkExpressionValueIsNotNull(n4, "end");
                if (Intrinsics.compare(n3, n4) <= 0 && Intrinsics.compare(end, string.length()) <= 0) {
                    String string3 = string;
                    Intrinsics.checkExpressionValueIsNotNull(string3, "string");
                    object = string3;
                    int n5 = begin.intValue();
                    int n6 = end;
                    Object object2 = object;
                    if (object2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string4 = ((String)object2).substring(n5, n6);
                    Intrinsics.checkExpressionValueIsNotNull(string4, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                    string = string4;
                }
            }
        }
        if (record.getReplaceCharCount() >= 2) {
            void from;
            object = record.getReplaceCharList();
            List<Integer> list = object;
            Integer begin = list.get(0);
            list = object;
            Integer to = list.get(1);
            String string5 = string;
            Intrinsics.checkExpressionValueIsNotNull(string5, "string");
            string = StringsKt.replace$default(string5, (char)from.intValue(), (char)to.intValue(), false, 4, null);
        }
        if ((operation = record.getOperation()) == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        switch (JvmNameResolver$WhenMappings.$EnumSwitchMapping$0[operation.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                String string6 = string;
                Intrinsics.checkExpressionValueIsNotNull(string6, "string");
                string = StringsKt.replace$default(string6, '$', '.', false, 4, null);
                break;
            }
            case 3: {
                if (string.length() >= 2) {
                    String string7 = string;
                    Intrinsics.checkExpressionValueIsNotNull(string7, "string");
                    String string8 = string7;
                    int n7 = 1;
                    int n8 = string.length() - 1;
                    String string9 = string8;
                    if (string9 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String string10 = string9.substring(n7, n8);
                    Intrinsics.checkExpressionValueIsNotNull(string10, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                    string = string10;
                }
                String string11 = string;
                Intrinsics.checkExpressionValueIsNotNull(string11, "string");
                string = StringsKt.replace$default(string11, '$', '.', false, 4, null);
            }
        }
        String string12 = string;
        Intrinsics.checkExpressionValueIsNotNull(string12, "string");
        return string12;
    }

    @Override
    @NotNull
    public String getQualifiedClassName(int index) {
        return this.getString(index);
    }

    @Override
    public boolean isLocalClassName(int index) {
        return this.localNameIndices.contains(index);
    }

    public JvmNameResolver(@NotNull JvmProtoBuf.StringTableTypes types, @NotNull String[] strings) {
        Intrinsics.checkParameterIsNotNull(types, "types");
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        this.types = types;
        this.strings = strings;
        List<Integer> list = this.types.getLocalNameList();
        JvmNameResolver jvmNameResolver = this;
        List<Integer> $receiver = list;
        Collection<Object> collection = $receiver.isEmpty() ? SetsKt.emptySet() : CollectionsKt.toSet((Iterable)$receiver);
        jvmNameResolver.localNameIndices = collection;
        list = new ArrayList<Integer>();
        jvmNameResolver = this;
        $receiver = list;
        List<JvmProtoBuf.StringTableTypes.Record> records = this.types.getRecordList();
        ((ArrayList)$receiver).ensureCapacity(records.size());
        Iterator<JvmProtoBuf.StringTableTypes.Record> iterator2 = records.iterator();
        while (iterator2.hasNext()) {
            JvmProtoBuf.StringTableTypes.Record record;
            JvmProtoBuf.StringTableTypes.Record record2 = record = iterator2.next();
            Intrinsics.checkExpressionValueIsNotNull(record2, "record");
            int n = record2.getRange();
            int n2 = 0;
            int n3 = n;
            while (n2 < n3) {
                int it = n2++;
                ((ArrayList)$receiver).add((Integer)((Object)record));
            }
        }
        ((ArrayList)$receiver).trimToSize();
        collection = list;
        jvmNameResolver.records = (List)collection;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void var3_3;
        void $receiver$iv$iv;
        Companion = new Companion(null);
        PREDEFINED_STRINGS = CollectionsKt.listOf("kotlin/Any", "kotlin/Nothing", "kotlin/Unit", "kotlin/Throwable", "kotlin/Number", "kotlin/Byte", "kotlin/Double", "kotlin/Float", "kotlin/Int", "kotlin/Long", "kotlin/Short", "kotlin/Boolean", "kotlin/Char", "kotlin/CharSequence", "kotlin/String", "kotlin/Comparable", "kotlin/Enum", "kotlin/Array", "kotlin/ByteArray", "kotlin/DoubleArray", "kotlin/FloatArray", "kotlin/IntArray", "kotlin/LongArray", "kotlin/ShortArray", "kotlin/BooleanArray", "kotlin/CharArray", "kotlin/Cloneable", "kotlin/Annotation", "kotlin/collections/Iterable", "kotlin/collections/MutableIterable", "kotlin/collections/Collection", "kotlin/collections/MutableCollection", "kotlin/collections/List", "kotlin/collections/MutableList", "kotlin/collections/Set", "kotlin/collections/MutableSet", "kotlin/collections/Map", "kotlin/collections/MutableMap", "kotlin/collections/Map.Entry", "kotlin/collections/MutableMap.MutableEntry", "kotlin/collections/Iterator", "kotlin/collections/MutableIterator", "kotlin/collections/ListIterator", "kotlin/collections/MutableListIterator");
        Iterable $receiver$iv = CollectionsKt.withIndex((Iterable)PREDEFINED_STRINGS);
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10)), 16);
        Iterable iterable = $receiver$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $receiver$iv$iv) {
            IndexedValue it;
            IndexedValue indexedValue = (IndexedValue)element$iv$iv;
            Map map2 = destination$iv$iv;
            String string = (String)it.getValue();
            it = (IndexedValue)element$iv$iv;
            Integer n = it.getIndex();
            map2.put(string, n);
        }
        PREDEFINED_STRINGS_MAP = var3_3;
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

