/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JavaAnnotationTargetMapper {
    private static final Map<String, EnumSet<KotlinTarget>> targetNameLists;
    private static final Map<String, KotlinRetention> retentionNameList;
    public static final JavaAnnotationTargetMapper INSTANCE;

    @NotNull
    public final Set<KotlinTarget> mapJavaTargetArgumentByName(@Nullable String argumentName) {
        Map<String, EnumSet<KotlinTarget>> map2 = targetNameLists;
        EnumSet<KotlinTarget> enumSet = map2.get(argumentName);
        return enumSet != null ? (Set<KotlinTarget>)enumSet : SetsKt.emptySet();
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final ConstantValue<?> mapJavaTargetArguments$descriptors_jvm(@NotNull List<? extends JavaAnnotationArgument> arguments2) {
        Object it;
        Iterable $receiver$iv$iv;
        Iterable $receiver$iv;
        Intrinsics.checkParameterIsNotNull(arguments2, "arguments");
        Iterable iterable = $receiver$iv = (Iterable)arguments2;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            if (!(element$iv$iv instanceof JavaEnumValueAnnotationArgument)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $receiver$iv = (List)destination$iv$iv;
        $receiver$iv$iv = $receiver$iv;
        destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            it = (JavaEnumValueAnnotationArgument)element$iv$iv;
            Name name = it.getEntryName();
            Iterable list$iv$iv = INSTANCE.mapJavaTargetArgumentByName(name != null ? name.asString() : null);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        $receiver$iv = (List)destination$iv$iv;
        $receiver$iv$iv = $receiver$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            void kotlinTarget;
            it = (KotlinTarget)((Object)item$iv$iv);
            Collection collection = destination$iv$iv;
            ClassId classId = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.annotationTarget);
            Intrinsics.checkExpressionValueIsNotNull(classId, "ClassId.topLevel(KotlinB\u2026Q_NAMES.annotationTarget)");
            Name name = Name.identifier(kotlinTarget.name());
            Intrinsics.checkExpressionValueIsNotNull(name, "Name.identifier(kotlinTarget.name)");
            EnumValue enumValue = new EnumValue(classId, name);
            collection.add(enumValue);
        }
        List kotlinTargets = (List)destination$iv$iv;
        return new ArrayValue(kotlinTargets, mapJavaTargetArguments.1.INSTANCE);
    }

    @Nullable
    public final ConstantValue<?> mapJavaRetentionArgument$descriptors_jvm(@Nullable JavaAnnotationArgument element) {
        EnumValue enumValue;
        JavaAnnotationArgument javaAnnotationArgument = element;
        if (!(javaAnnotationArgument instanceof JavaEnumValueAnnotationArgument)) {
            javaAnnotationArgument = null;
        }
        JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = (JavaEnumValueAnnotationArgument)javaAnnotationArgument;
        if (javaEnumValueAnnotationArgument != null) {
            JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument2;
            JavaEnumValueAnnotationArgument it = javaEnumValueAnnotationArgument2 = javaEnumValueAnnotationArgument;
            Object object = retentionNameList;
            Name name = it.getEntryName();
            String string = name != null ? name.asString() : null;
            KotlinRetention kotlinRetention = object.get(string);
            if (kotlinRetention != null) {
                Object retention = object = kotlinRetention;
                ClassId classId = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.annotationRetention);
                Intrinsics.checkExpressionValueIsNotNull(classId, "ClassId.topLevel(KotlinB\u2026AMES.annotationRetention)");
                Name name2 = Name.identifier(((Enum)retention).name());
                Intrinsics.checkExpressionValueIsNotNull(name2, "Name.identifier(retention.name)");
                enumValue = new EnumValue(classId, name2);
            } else {
                enumValue = null;
            }
        } else {
            enumValue = null;
        }
        return enumValue;
    }

    private JavaAnnotationTargetMapper() {
    }

    static {
        JavaAnnotationTargetMapper javaAnnotationTargetMapper;
        INSTANCE = javaAnnotationTargetMapper = new JavaAnnotationTargetMapper();
        targetNameLists = MapsKt.mapOf(TuplesKt.to("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), TuplesKt.to("TYPE", EnumSet.of((Enum)KotlinTarget.CLASS, (Enum)KotlinTarget.FILE)), TuplesKt.to("ANNOTATION_TYPE", EnumSet.of((Enum)KotlinTarget.ANNOTATION_CLASS)), TuplesKt.to("TYPE_PARAMETER", EnumSet.of((Enum)KotlinTarget.TYPE_PARAMETER)), TuplesKt.to("FIELD", EnumSet.of((Enum)KotlinTarget.FIELD)), TuplesKt.to("LOCAL_VARIABLE", EnumSet.of((Enum)KotlinTarget.LOCAL_VARIABLE)), TuplesKt.to("PARAMETER", EnumSet.of((Enum)KotlinTarget.VALUE_PARAMETER)), TuplesKt.to("CONSTRUCTOR", EnumSet.of((Enum)KotlinTarget.CONSTRUCTOR)), TuplesKt.to("METHOD", EnumSet.of((Enum)KotlinTarget.FUNCTION, (Enum)KotlinTarget.PROPERTY_GETTER, (Enum)KotlinTarget.PROPERTY_SETTER)), TuplesKt.to("TYPE_USE", EnumSet.of((Enum)KotlinTarget.TYPE)));
        retentionNameList = MapsKt.mapOf(TuplesKt.to("RUNTIME", KotlinRetention.RUNTIME), TuplesKt.to("CLASS", KotlinRetention.BINARY), TuplesKt.to("SOURCE", KotlinRetention.SOURCE));
    }
}

