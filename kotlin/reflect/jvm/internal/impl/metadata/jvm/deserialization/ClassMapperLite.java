/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class ClassMapperLite {
    private static final Map<String, String> map;
    public static final ClassMapperLite INSTANCE;

    @JvmStatic
    @NotNull
    public static final String mapClass(@NotNull String classId) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        String string = map.get(classId);
        if (string == null) {
            string = 'L' + StringsKt.replace$default(classId, '.', '$', false, 4, null) + ';';
        }
        return string;
    }

    private ClassMapperLite() {
    }

    /*
     * WARNING - void declaration
     */
    static {
        Map map2;
        ClassMapperLite classMapperLite;
        INSTANCE = classMapperLite = new ClassMapperLite();
        Map $receiver = map2 = (Map)new LinkedHashMap();
        List<String> primitives = CollectionsKt.listOf("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        IntProgression intProgression = RangesKt.step(CollectionsKt.getIndices((Collection)primitives), 2);
        int n = intProgression.getFirst();
        int n2 = intProgression.getLast();
        int n3 = intProgression.getStep();
        int n4 = n;
        int n5 = n2;
        if (n3 > 0 ? n4 <= n5 : n4 >= n5) {
            while (true) {
                void i;
                $receiver.put("kotlin/" + primitives.get((int)i), primitives.get((int)(i + true)));
                $receiver.put("kotlin/" + primitives.get((int)i) + "Array", '[' + primitives.get((int)(i + true)));
                if (i == n2) break;
                i += n3;
            }
        }
        $receiver.put("kotlin/Unit", "V");
        Function2<String, String, Unit> add$ = new Function2<String, String, Unit>($receiver){
            final /* synthetic */ Map receiver$0;

            public final void invoke(@NotNull String kotlinSimpleName, @NotNull String javaInternalName) {
                Intrinsics.checkParameterIsNotNull(kotlinSimpleName, "kotlinSimpleName");
                Intrinsics.checkParameterIsNotNull(javaInternalName, "javaInternalName");
                this.receiver$0.put("kotlin/" + kotlinSimpleName, 'L' + javaInternalName + ';');
            }
            {
                this.receiver$0 = map2;
                super(2);
            }
        };
        add$.invoke("Any", "java/lang/Object");
        add$.invoke("Nothing", "java/lang/Void");
        add$.invoke("Annotation", "java/lang/annotation/Annotation");
        for (String klass : CollectionsKt.listOf("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            add$.invoke(klass, "java/lang/" + klass);
        }
        for (String klass : CollectionsKt.listOf("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            add$.invoke("collections/" + klass, "java/util/" + klass);
            add$.invoke("collections/Mutable" + klass, "java/util/" + klass);
        }
        add$.invoke("collections/Iterable", "java/lang/Iterable");
        add$.invoke("collections/MutableIterable", "java/lang/Iterable");
        add$.invoke("collections/Map.Entry", "java/util/Map$Entry");
        add$.invoke("collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        int klass = 0;
        int n6 = 22;
        while (klass <= n6) {
            void i;
            add$.invoke("Function" + (int)i, "kotlin/jvm/functions/Function" + (int)i);
            add$.invoke("reflect/KFunction" + (int)i, "kotlin/reflect/KFunction");
            ++i;
        }
        for (String klass2 : CollectionsKt.listOf("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            add$.invoke(klass2 + ".Companion", "kotlin/jvm/internal/" + klass2 + "CompanionObject");
        }
        map = map2;
    }
}

