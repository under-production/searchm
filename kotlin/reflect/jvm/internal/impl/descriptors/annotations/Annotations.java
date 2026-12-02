/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationWithTarget;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Annotations
extends Iterable<AnnotationDescriptor>,
KMappedMarker {
    public static final Companion Companion = kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations$Companion.$$INSTANCE;

    public boolean isEmpty();

    @Nullable
    public AnnotationDescriptor findAnnotation(@NotNull FqName var1);

    public boolean hasAnnotation(@NotNull FqName var1);

    @NotNull
    public List<AnnotationWithTarget> getUseSiteTargetedAnnotations();

    @NotNull
    public List<AnnotationWithTarget> getAllAnnotations();

    public static final class DefaultImpls {
        @Nullable
        public static AnnotationDescriptor findAnnotation(Annotations $this, @NotNull FqName fqName2) {
            Object v0;
            block1: {
                Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
                Iterable $receiver$iv = $this;
                for (Object element$iv : $receiver$iv) {
                    AnnotationDescriptor it = (AnnotationDescriptor)element$iv;
                    if (!Intrinsics.areEqual(it.getFqName(), fqName2)) continue;
                    v0 = element$iv;
                    break block1;
                }
                v0 = null;
            }
            return v0;
        }

        public static boolean hasAnnotation(Annotations $this, @NotNull FqName fqName2) {
            Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
            return $this.findAnnotation(fqName2) != null;
        }
    }

    public static final class Companion {
        @NotNull
        private static final Annotations EMPTY;
        static final /* synthetic */ Companion $$INSTANCE;

        @NotNull
        public final Annotations getEMPTY() {
            return EMPTY;
        }

        @Nullable
        public final AnnotationDescriptor findUseSiteTargetedAnnotation(@NotNull Annotations annotations2, @NotNull AnnotationUseSiteTarget target, @NotNull FqName fqName2) {
            Object v0;
            block1: {
                Intrinsics.checkParameterIsNotNull(annotations2, "annotations");
                Intrinsics.checkParameterIsNotNull((Object)target, "target");
                Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
                Iterable $receiver$iv = this.getUseSiteTargetedAnnotations(annotations2, target);
                for (Object element$iv : $receiver$iv) {
                    AnnotationDescriptor it = (AnnotationDescriptor)element$iv;
                    if (!Intrinsics.areEqual(it.getFqName(), fqName2)) continue;
                    v0 = element$iv;
                    break block1;
                }
                v0 = null;
            }
            return v0;
        }

        /*
         * WARNING - void declaration
         */
        private final List<AnnotationDescriptor> getUseSiteTargetedAnnotations(Annotations annotations2, AnnotationUseSiteTarget target) {
            void $receiver$iv$iv;
            Iterable $receiver$iv;
            Iterable iterable = $receiver$iv = (Iterable)annotations2.getUseSiteTargetedAnnotations();
            Collection destination$iv$iv = new ArrayList();
            void $receiver$iv$iv$iv = $receiver$iv$iv;
            Iterator iterator2 = $receiver$iv$iv$iv.iterator();
            while (iterator2.hasNext()) {
                AnnotationDescriptor annotationDescriptor;
                AnnotationDescriptor annotationDescriptor2;
                Object element$iv$iv$iv;
                Object element$iv$iv = element$iv$iv$iv = iterator2.next();
                AnnotationWithTarget $annotation_annotationTarget = (AnnotationWithTarget)element$iv$iv;
                AnnotationDescriptor annotation = $annotation_annotationTarget.component1();
                AnnotationUseSiteTarget annotationTarget = $annotation_annotationTarget.component2();
                AnnotationDescriptor it = annotationDescriptor2 = annotation;
                AnnotationDescriptor annotationDescriptor3 = target == annotationTarget ? annotationDescriptor2 : null;
                if (annotationDescriptor3 == null) continue;
                AnnotationDescriptor it$iv$iv = annotationDescriptor = annotationDescriptor3;
                destination$iv$iv.add(it$iv$iv);
            }
            return (List)destination$iv$iv;
        }

        private Companion() {
        }

        static {
            Companion companion;
            $$INSTANCE = companion = new Companion();
            EMPTY = new Annotations(){

                public boolean isEmpty() {
                    return true;
                }

                @Nullable
                public Void findAnnotation(@NotNull FqName fqName2) {
                    Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
                    return null;
                }

                @NotNull
                public List<AnnotationWithTarget> getUseSiteTargetedAnnotations() {
                    return CollectionsKt.emptyList();
                }

                @NotNull
                public List<AnnotationWithTarget> getAllAnnotations() {
                    return CollectionsKt.emptyList();
                }

                @NotNull
                public Iterator<AnnotationDescriptor> iterator() {
                    return CollectionsKt.emptyList().iterator();
                }

                @NotNull
                public String toString() {
                    return "EMPTY";
                }

                public boolean hasAnnotation(@NotNull FqName fqName2) {
                    Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
                    return DefaultImpls.hasAnnotation(this, fqName2);
                }
            };
        }
    }
}

