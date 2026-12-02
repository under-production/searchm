/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;

public final class OverridingUtilsKt {
    @NotNull
    public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(@NotNull Collection<? extends H> $receiver, @NotNull Function1<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        Collection collection;
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(descriptorByHandle, "descriptorByHandle");
        if ($receiver.size() <= 1) {
            return $receiver;
        }
        LinkedList<? extends H> queue = new LinkedList<H>($receiver);
        SmartSet<Object> result = SmartSet.Companion.create();
        while (!(collection = (Collection)queue).isEmpty()) {
            H mostSpecific;
            SmartSet conflictedHandles;
            Object nextHandle = CollectionsKt.first((List)queue);
            Collection<H> overridableGroup2 = OverridingUtil.extractMembersOverridableInBothWays(nextHandle, (Collection)queue, descriptorByHandle, new Function1<H, Unit>(conflictedHandles = SmartSet.Companion.create()){
                final /* synthetic */ SmartSet $conflictedHandles;

                public final void invoke(H it) {
                    H h = it;
                    Intrinsics.checkExpressionValueIsNotNull(h, "it");
                    this.$conflictedHandles.add(h);
                }
                {
                    this.$conflictedHandles = smartSet;
                    super(1);
                }
            });
            if (overridableGroup2.size() == 1 && conflictedHandles.isEmpty()) {
                Collection<H> collection2 = overridableGroup2;
                Intrinsics.checkExpressionValueIsNotNull(collection2, "overridableGroup");
                Object t = CollectionsKt.single((Iterable)collection2);
                Intrinsics.checkExpressionValueIsNotNull(t, "overridableGroup.single()");
                result.add(t);
                continue;
            }
            H h = mostSpecific = OverridingUtil.selectMostSpecificMember(overridableGroup2, descriptorByHandle);
            Intrinsics.checkExpressionValueIsNotNull(h, "mostSpecific");
            CallableDescriptor mostSpecificDescriptor = descriptorByHandle.invoke(h);
            Collection<H> collection3 = overridableGroup2;
            Intrinsics.checkExpressionValueIsNotNull(collection3, "overridableGroup");
            Iterable $receiver$iv = collection3;
            Iterator iterator2 = $receiver$iv.iterator();
            while (iterator2.hasNext()) {
                Object element$iv;
                Object it;
                Object t = it = (element$iv = iterator2.next());
                Intrinsics.checkExpressionValueIsNotNull(t, "it");
                if (OverridingUtil.isMoreSpecific(mostSpecificDescriptor, descriptorByHandle.invoke(t))) continue;
                ((Collection)conflictedHandles).add(element$iv);
            }
            Collection collection4 = conflictedHandles;
            if (!collection4.isEmpty()) {
                result.addAll(conflictedHandles);
            }
            result.add(mostSpecific);
        }
        return result;
    }

    public static final <D extends CallableDescriptor> void retainMostSpecificInEachOverridableGroup(@NotNull Collection<D> $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Collection<D> newResult2 = OverridingUtilsKt.selectMostSpecificInEachOverridableGroup($receiver, retainMostSpecificInEachOverridableGroup.newResult.1.INSTANCE);
        if ($receiver.size() == newResult2.size()) {
            return;
        }
        $receiver.retainAll(newResult2);
    }
}

