/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationWithTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotationsWithPossibleTargets;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class DeserializedAnnotationsWithPossibleTargets
implements Annotations {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final NotNullLazyValue annotations$delegate;

    static {
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedAnnotationsWithPossibleTargets.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    private final List<AnnotationWithTarget> getAnnotations() {
        return (List)StorageKt.getValue(this.annotations$delegate, (Object)this, $$delegatedProperties[0]);
    }

    @Override
    public boolean isEmpty() {
        return this.getAnnotations().isEmpty();
    }

    @Override
    @Nullable
    public AnnotationDescriptor findAnnotation(@NotNull FqName fqName2) {
        Object v0;
        block1: {
            Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
            Iterable $receiver$iv = this.getAnnotations();
            for (Object element$iv : $receiver$iv) {
                AnnotationWithTarget $annotation_target = (AnnotationWithTarget)element$iv;
                AnnotationDescriptor annotation = $annotation_target.component1();
                AnnotationUseSiteTarget target = $annotation_target.component2();
                if (!(target == null && Intrinsics.areEqual(annotation.getFqName(), fqName2))) continue;
                v0 = element$iv;
                break block1;
            }
            v0 = null;
        }
        AnnotationWithTarget annotationWithTarget = v0;
        return annotationWithTarget != null ? annotationWithTarget.getAnnotation() : null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<AnnotationWithTarget> getUseSiteTargetedAnnotations() {
        void var3_3;
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        Iterable iterable = $receiver$iv = (Iterable)this.getAnnotations();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            AnnotationWithTarget it = (AnnotationWithTarget)element$iv$iv;
            if (!(it.getTarget() != null)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)var3_3;
    }

    @Override
    @NotNull
    public List<AnnotationWithTarget> getAllAnnotations() {
        return this.getAnnotations();
    }

    @Override
    @NotNull
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence((Iterable)this.getAnnotations()), iterator.1.INSTANCE), iterator.2.INSTANCE).iterator();
    }

    public DeserializedAnnotationsWithPossibleTargets(@NotNull StorageManager storageManager, @NotNull Function0<? extends List<AnnotationWithTarget>> compute) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(compute, "compute");
        this.annotations$delegate = storageManager.createLazyValue(compute);
    }

    @Override
    public boolean hasAnnotation(@NotNull FqName fqName2) {
        Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
        return Annotations.DefaultImpls.hasAnnotation(this, fqName2);
    }
}

