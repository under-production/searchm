/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckerContext;

public final class NewKotlinTypeChecker$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;
    public static final /* synthetic */ int[] $EnumSwitchMapping$2;

    static {
        $EnumSwitchMapping$0 = new int[TypeCheckerContext.LowerCapturedTypePolicy.values().length];
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$0[TypeCheckerContext.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$0[TypeCheckerContext.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$0[TypeCheckerContext.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
        $EnumSwitchMapping$1 = new int[TypeCheckerContext.SeveralSupertypesWithSameConstructorPolicy.values().length];
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$1[TypeCheckerContext.SeveralSupertypesWithSameConstructorPolicy.FORCE_NOT_SUBTYPE.ordinal()] = 1;
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$1[TypeCheckerContext.SeveralSupertypesWithSameConstructorPolicy.TAKE_FIRST_FOR_SUBTYPING.ordinal()] = 2;
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$1[TypeCheckerContext.SeveralSupertypesWithSameConstructorPolicy.CHECK_ANY_OF_THEM.ordinal()] = 3;
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$1[TypeCheckerContext.SeveralSupertypesWithSameConstructorPolicy.INTERSECT_ARGUMENTS_AND_CHECK_AGAIN.ordinal()] = 4;
        $EnumSwitchMapping$2 = new int[Variance.values().length];
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$2[Variance.INVARIANT.ordinal()] = 1;
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$2[Variance.OUT_VARIANCE.ordinal()] = 2;
        NewKotlinTypeChecker$WhenMappings.$EnumSwitchMapping$2[Variance.IN_VARIANCE.ordinal()] = 3;
    }
}

