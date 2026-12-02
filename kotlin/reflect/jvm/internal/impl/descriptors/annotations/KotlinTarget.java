/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import org.jetbrains.annotations.NotNull;

public final class KotlinTarget
extends Enum<KotlinTarget> {
    public static final /* enum */ KotlinTarget CLASS;
    public static final /* enum */ KotlinTarget ANNOTATION_CLASS;
    public static final /* enum */ KotlinTarget TYPE_PARAMETER;
    public static final /* enum */ KotlinTarget PROPERTY;
    public static final /* enum */ KotlinTarget FIELD;
    public static final /* enum */ KotlinTarget LOCAL_VARIABLE;
    public static final /* enum */ KotlinTarget VALUE_PARAMETER;
    public static final /* enum */ KotlinTarget CONSTRUCTOR;
    public static final /* enum */ KotlinTarget FUNCTION;
    public static final /* enum */ KotlinTarget PROPERTY_GETTER;
    public static final /* enum */ KotlinTarget PROPERTY_SETTER;
    public static final /* enum */ KotlinTarget TYPE;
    public static final /* enum */ KotlinTarget EXPRESSION;
    public static final /* enum */ KotlinTarget FILE;
    public static final /* enum */ KotlinTarget TYPEALIAS;
    public static final /* enum */ KotlinTarget TYPE_PROJECTION;
    public static final /* enum */ KotlinTarget STAR_PROJECTION;
    public static final /* enum */ KotlinTarget PROPERTY_PARAMETER;
    public static final /* enum */ KotlinTarget CLASS_ONLY;
    public static final /* enum */ KotlinTarget OBJECT;
    public static final /* enum */ KotlinTarget COMPANION_OBJECT;
    public static final /* enum */ KotlinTarget INTERFACE;
    public static final /* enum */ KotlinTarget ENUM_CLASS;
    public static final /* enum */ KotlinTarget ENUM_ENTRY;
    public static final /* enum */ KotlinTarget LOCAL_CLASS;
    public static final /* enum */ KotlinTarget LOCAL_FUNCTION;
    public static final /* enum */ KotlinTarget MEMBER_FUNCTION;
    public static final /* enum */ KotlinTarget TOP_LEVEL_FUNCTION;
    public static final /* enum */ KotlinTarget MEMBER_PROPERTY;
    public static final /* enum */ KotlinTarget MEMBER_PROPERTY_WITH_BACKING_FIELD;
    public static final /* enum */ KotlinTarget MEMBER_PROPERTY_WITH_DELEGATE;
    public static final /* enum */ KotlinTarget MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE;
    public static final /* enum */ KotlinTarget TOP_LEVEL_PROPERTY;
    public static final /* enum */ KotlinTarget TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD;
    public static final /* enum */ KotlinTarget TOP_LEVEL_PROPERTY_WITH_DELEGATE;
    public static final /* enum */ KotlinTarget TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE;
    public static final /* enum */ KotlinTarget INITIALIZER;
    public static final /* enum */ KotlinTarget DESTRUCTURING_DECLARATION;
    public static final /* enum */ KotlinTarget LAMBDA_EXPRESSION;
    public static final /* enum */ KotlinTarget ANONYMOUS_FUNCTION;
    public static final /* enum */ KotlinTarget OBJECT_LITERAL;
    private static final /* synthetic */ KotlinTarget[] $VALUES;
    @NotNull
    private final String description;
    private final boolean isDefault;
    private static final HashMap<String, KotlinTarget> map;
    @NotNull
    private static final Set<KotlinTarget> DEFAULT_TARGET_SET;
    @NotNull
    private static final Set<KotlinTarget> ALL_TARGET_SET;
    @NotNull
    private static final Map<AnnotationUseSiteTarget, KotlinTarget> USE_SITE_MAPPING;
    public static final Companion Companion;

    /*
     * WARNING - void declaration
     */
    static {
        KotlinTarget[] kotlinTargetArray;
        void $receiver$iv$iv;
        KotlinTarget[] kotlinTargetArray2;
        KotlinTarget[] kotlinTargetArray3 = new KotlinTarget[41];
        KotlinTarget[] kotlinTargetArray4 = kotlinTargetArray3;
        kotlinTargetArray3[0] = CLASS = new KotlinTarget("CLASS", 0, "class", false, 2, null);
        kotlinTargetArray3[1] = ANNOTATION_CLASS = new KotlinTarget("ANNOTATION_CLASS", 1, "annotation class", false, 2, null);
        kotlinTargetArray3[2] = TYPE_PARAMETER = new KotlinTarget("type parameter", false);
        kotlinTargetArray3[3] = PROPERTY = new KotlinTarget("PROPERTY", 3, "property", false, 2, null);
        kotlinTargetArray3[4] = FIELD = new KotlinTarget("FIELD", 4, "field", false, 2, null);
        kotlinTargetArray3[5] = LOCAL_VARIABLE = new KotlinTarget("LOCAL_VARIABLE", 5, "local variable", false, 2, null);
        kotlinTargetArray3[6] = VALUE_PARAMETER = new KotlinTarget("VALUE_PARAMETER", 6, "value parameter", false, 2, null);
        kotlinTargetArray3[7] = CONSTRUCTOR = new KotlinTarget("CONSTRUCTOR", 7, "constructor", false, 2, null);
        kotlinTargetArray3[8] = FUNCTION = new KotlinTarget("FUNCTION", 8, "function", false, 2, null);
        kotlinTargetArray3[9] = PROPERTY_GETTER = new KotlinTarget("PROPERTY_GETTER", 9, "getter", false, 2, null);
        kotlinTargetArray3[10] = PROPERTY_SETTER = new KotlinTarget("PROPERTY_SETTER", 10, "setter", false, 2, null);
        kotlinTargetArray3[11] = TYPE = new KotlinTarget("type usage", false);
        kotlinTargetArray3[12] = EXPRESSION = new KotlinTarget("expression", false);
        kotlinTargetArray3[13] = FILE = new KotlinTarget("file", false);
        kotlinTargetArray3[14] = TYPEALIAS = new KotlinTarget("typealias", false);
        kotlinTargetArray3[15] = TYPE_PROJECTION = new KotlinTarget("type projection", false);
        kotlinTargetArray3[16] = STAR_PROJECTION = new KotlinTarget("star projection", false);
        kotlinTargetArray3[17] = PROPERTY_PARAMETER = new KotlinTarget("property constructor parameter", false);
        kotlinTargetArray3[18] = CLASS_ONLY = new KotlinTarget("class", false);
        kotlinTargetArray3[19] = OBJECT = new KotlinTarget("object", false);
        kotlinTargetArray3[20] = COMPANION_OBJECT = new KotlinTarget("companion object", false);
        kotlinTargetArray3[21] = INTERFACE = new KotlinTarget("interface", false);
        kotlinTargetArray3[22] = ENUM_CLASS = new KotlinTarget("enum class", false);
        kotlinTargetArray3[23] = ENUM_ENTRY = new KotlinTarget("enum entry", false);
        kotlinTargetArray3[24] = LOCAL_CLASS = new KotlinTarget("local class", false);
        kotlinTargetArray3[25] = LOCAL_FUNCTION = new KotlinTarget("local function", false);
        kotlinTargetArray3[26] = MEMBER_FUNCTION = new KotlinTarget("member function", false);
        kotlinTargetArray3[27] = TOP_LEVEL_FUNCTION = new KotlinTarget("top level function", false);
        kotlinTargetArray3[28] = MEMBER_PROPERTY = new KotlinTarget("member property", false);
        kotlinTargetArray3[29] = MEMBER_PROPERTY_WITH_BACKING_FIELD = new KotlinTarget("member property with backing field", false);
        kotlinTargetArray3[30] = MEMBER_PROPERTY_WITH_DELEGATE = new KotlinTarget("member property with delegate", false);
        kotlinTargetArray3[31] = MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE = new KotlinTarget("member property without backing field or delegate", false);
        kotlinTargetArray3[32] = TOP_LEVEL_PROPERTY = new KotlinTarget("top level property", false);
        kotlinTargetArray3[33] = TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD = new KotlinTarget("top level property with backing field", false);
        kotlinTargetArray3[34] = TOP_LEVEL_PROPERTY_WITH_DELEGATE = new KotlinTarget("top level property with delegate", false);
        kotlinTargetArray3[35] = TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE = new KotlinTarget("top level property without backing field or delegate", false);
        kotlinTargetArray3[36] = INITIALIZER = new KotlinTarget("initializer", false);
        kotlinTargetArray3[37] = DESTRUCTURING_DECLARATION = new KotlinTarget("destructuring declaration", false);
        kotlinTargetArray3[38] = LAMBDA_EXPRESSION = new KotlinTarget("lambda expression", false);
        kotlinTargetArray3[39] = ANONYMOUS_FUNCTION = new KotlinTarget("anonymous function", false);
        kotlinTargetArray3[40] = OBJECT_LITERAL = new KotlinTarget("object literal", false);
        $VALUES = kotlinTargetArray3;
        Companion = new Companion(null);
        map = new HashMap();
        for (KotlinTarget kotlinTarget : KotlinTarget.values()) {
            Map i = map;
            String string = kotlinTarget.name();
            KotlinTarget kotlinTarget2 = kotlinTarget;
            kotlinTargetArray2 = kotlinTargetArray4;
            i.put(string, kotlinTarget2);
            kotlinTargetArray4 = kotlinTargetArray2;
        }
        KotlinTarget[] kotlinTargetArray5 = KotlinTarget.values();
        kotlinTargetArray2 = kotlinTargetArray4;
        KotlinTarget[] kotlinTargetArray6 = kotlinTargetArray5;
        Collection destination$iv$iv = new ArrayList();
        int n = ((void)$receiver$iv$iv).length;
        for (int i = 0; i < n; ++i) {
            void element$iv$iv;
            void it = element$iv$iv = $receiver$iv$iv[i];
            if (!it.isDefault) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List list = (List)kotlinTargetArray;
        KotlinTarget[] kotlinTargetArray7 = kotlinTargetArray2;
        DEFAULT_TARGET_SET = CollectionsKt.toSet(list);
        ALL_TARGET_SET = ArraysKt.toSet(KotlinTarget.values());
        USE_SITE_MAPPING = MapsKt.mapOf(TuplesKt.to(AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER, VALUE_PARAMETER), TuplesKt.to(AnnotationUseSiteTarget.FIELD, FIELD), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY, PROPERTY), TuplesKt.to(AnnotationUseSiteTarget.FILE, FILE), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_GETTER, PROPERTY_GETTER), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_SETTER, PROPERTY_SETTER), TuplesKt.to(AnnotationUseSiteTarget.RECEIVER, VALUE_PARAMETER), TuplesKt.to(AnnotationUseSiteTarget.SETTER_PARAMETER, VALUE_PARAMETER), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD, FIELD));
    }

    protected KotlinTarget(@NotNull String description2, boolean isDefault) {
        Intrinsics.checkParameterIsNotNull(description2, "description");
        this.description = description2;
        this.isDefault = isDefault;
    }

    /* synthetic */ KotlinTarget(String string, int n, String string2, boolean bl, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            bl = true;
        }
        this(string2, bl);
    }

    public static KotlinTarget[] values() {
        return (KotlinTarget[])$VALUES.clone();
    }

    public static KotlinTarget valueOf(String string) {
        return Enum.valueOf(KotlinTarget.class, string);
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

