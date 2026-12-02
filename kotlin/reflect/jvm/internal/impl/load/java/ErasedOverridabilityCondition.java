/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition$WhenMappings;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ErasedOverridabilityCondition
implements ExternalOverridabilityCondition {
    @Override
    @NotNull
    public ExternalOverridabilityCondition.Result isOverridable(@NotNull CallableDescriptor superDescriptor, @NotNull CallableDescriptor subDescriptor, @Nullable ClassDescriptor subClassDescriptor) {
        ExternalOverridabilityCondition.Result result;
        boolean bl;
        Object object;
        block14: {
            Sequence<KotlinType> signatureTypes2;
            OverridingUtil.OverrideCompatibilityInfo.Result basicOverridability;
            block16: {
                block15: {
                    Intrinsics.checkParameterIsNotNull(superDescriptor, "superDescriptor");
                    Intrinsics.checkParameterIsNotNull(subDescriptor, "subDescriptor");
                    if (!(subDescriptor instanceof JavaMethodDescriptor)) break block15;
                    List<TypeParameterDescriptor> list = ((JavaMethodDescriptor)subDescriptor).getTypeParameters();
                    Intrinsics.checkExpressionValueIsNotNull(list, "subDescriptor.typeParameters");
                    Collection collection = list;
                    if (!(!collection.isEmpty())) break block16;
                }
                return ExternalOverridabilityCondition.Result.UNKNOWN;
            }
            OverridingUtil.OverrideCompatibilityInfo overrideCompatibilityInfo = OverridingUtil.getBasicOverridabilityProblem(superDescriptor, subDescriptor);
            OverridingUtil.OverrideCompatibilityInfo.Result result2 = basicOverridability = overrideCompatibilityInfo != null ? overrideCompatibilityInfo.getResult() : null;
            if (basicOverridability != null) {
                return ExternalOverridabilityCondition.Result.UNKNOWN;
            }
            List<ValueParameterDescriptor> list = ((JavaMethodDescriptor)subDescriptor).getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(list, "subDescriptor.valueParameters");
            Sequence sequence = SequencesKt.map(CollectionsKt.asSequence((Iterable)list), isOverridable.signatureTypes.1.INSTANCE);
            KotlinType kotlinType = ((JavaMethodDescriptor)subDescriptor).getReturnType();
            if (kotlinType == null) {
                Intrinsics.throwNpe();
            }
            ReceiverParameterDescriptor receiverParameterDescriptor = ((JavaMethodDescriptor)subDescriptor).getExtensionReceiverParameter();
            Sequence<KotlinType> $receiver$iv = signatureTypes2 = SequencesKt.plus(SequencesKt.plus(sequence, kotlinType), (Iterable)CollectionsKt.listOfNotNull(receiverParameterDescriptor != null ? receiverParameterDescriptor.getType() : null));
            object = $receiver$iv.iterator();
            while (object.hasNext()) {
                KotlinType element$iv = object.next();
                KotlinType it = element$iv;
                Collection collection = it.getArguments();
                if (!(!collection.isEmpty() && !(it.unwrap() instanceof RawTypeImpl))) continue;
                bl = true;
                break block14;
            }
            bl = false;
        }
        if (bl) {
            return ExternalOverridabilityCondition.Result.UNKNOWN;
        }
        CallableDescriptor callableDescriptor = (CallableDescriptor)superDescriptor.substitute(RawSubstitution.INSTANCE.buildSubstitutor());
        if (callableDescriptor == null) {
            return ExternalOverridabilityCondition.Result.UNKNOWN;
        }
        CallableDescriptor erasedSuper = callableDescriptor;
        if (erasedSuper instanceof SimpleFunctionDescriptor) {
            List<TypeParameterDescriptor> list = ((SimpleFunctionDescriptor)erasedSuper).getTypeParameters();
            Intrinsics.checkExpressionValueIsNotNull(list, "erasedSuper.typeParameters");
            object = list;
            if (!object.isEmpty()) {
                SimpleFunctionDescriptor simpleFunctionDescriptor = ((SimpleFunctionDescriptor)erasedSuper).newCopyBuilder().setTypeParameters(CollectionsKt.<TypeParameterDescriptor>emptyList()).build();
                if (simpleFunctionDescriptor == null) {
                    Intrinsics.throwNpe();
                }
                erasedSuper = simpleFunctionDescriptor;
            }
        }
        OverridingUtil.OverrideCompatibilityInfo overrideCompatibilityInfo = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(erasedSuper, subDescriptor, false);
        Intrinsics.checkExpressionValueIsNotNull(overrideCompatibilityInfo, "OverridingUtil.DEFAULT.i\u2026er, subDescriptor, false)");
        OverridingUtil.OverrideCompatibilityInfo.Result overridabilityResult = overrideCompatibilityInfo.getResult();
        switch (ErasedOverridabilityCondition$WhenMappings.$EnumSwitchMapping$0[overridabilityResult.ordinal()]) {
            case 1: {
                result = ExternalOverridabilityCondition.Result.OVERRIDABLE;
                break;
            }
            default: {
                result = ExternalOverridabilityCondition.Result.UNKNOWN;
            }
        }
        return result;
    }

    @Override
    @NotNull
    public ExternalOverridabilityCondition.Contract getContract() {
        return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
    }
}

