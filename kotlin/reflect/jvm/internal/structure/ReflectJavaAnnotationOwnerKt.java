/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.structure;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.structure.ReflectJavaAnnotation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=2, d1={"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b*\b\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"findAnnotation", "Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;", "", "", "fqName", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "([Ljava/lang/annotation/Annotation;Lorg/jetbrains/kotlin/name/FqName;)Lkotlin/reflect/jvm/internal/structure/ReflectJavaAnnotation;", "getAnnotations", "", "([Ljava/lang/annotation/Annotation;)Ljava/util/List;", "descriptors.runtime"})
public final class ReflectJavaAnnotationOwnerKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final List<ReflectJavaAnnotation> getAnnotations(@NotNull Annotation[] $receiver) {
        void var3_3;
        void $receiver$iv$iv;
        Annotation[] $receiver$iv;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Annotation[] annotationArray = $receiver$iv = $receiver;
        Collection destination$iv$iv = new ArrayList($receiver$iv.length);
        int n = ((void)$receiver$iv$iv).length;
        for (int i = 0; i < n; ++i) {
            void p1;
            void item$iv$iv;
            void var7_7 = item$iv$iv = $receiver$iv$iv[i];
            Collection collection = destination$iv$iv;
            ReflectJavaAnnotation reflectJavaAnnotation = new ReflectJavaAnnotation((Annotation)p1);
            collection.add(reflectJavaAnnotation);
        }
        return (List)var3_3;
    }

    @Nullable
    public static final ReflectJavaAnnotation findAnnotation(@NotNull Annotation[] $receiver, @NotNull FqName fqName2) {
        ReflectJavaAnnotation reflectJavaAnnotation;
        Annotation annotation;
        block3: {
            Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
            Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
            for (Annotation element$iv : $receiver) {
                Annotation it = element$iv;
                if (!Intrinsics.areEqual(ReflectClassUtilKt.getClassId(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it))).asSingleFqName(), fqName2)) continue;
                annotation = element$iv;
                break block3;
            }
            annotation = null;
        }
        if (annotation != null) {
            Annotation annotation2;
            Annotation p1 = annotation2 = annotation;
            reflectJavaAnnotation = new ReflectJavaAnnotation(p1);
        } else {
            reflectJavaAnnotation = null;
        }
        return reflectJavaAnnotation;
    }
}

