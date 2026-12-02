/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.load.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.PropertiesConventionUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.ValueParameterData;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.ClassDeclaredMemberIndex;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LazyJavaClassMemberScope
extends LazyJavaScope {
    @NotNull
    private final NotNullLazyValue<List<ClassConstructorDescriptor>> constructors;
    private final NotNullLazyValue<Set<Name>> nestedClassIndex;
    private final NotNullLazyValue<Map<Name, JavaField>> enumEntryIndex;
    private final MemoizedFunctionToNullable<Name, ClassDescriptorBase> nestedClasses;
    @NotNull
    private final ClassDescriptor ownerDescriptor;
    private final JavaClass jClass;

    @Override
    @NotNull
    protected ClassDeclaredMemberIndex computeMemberIndex() {
        return new ClassDeclaredMemberIndex(this.jClass, computeMemberIndex.1.INSTANCE);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    protected HashSet<Name> computeFunctionNames(@NotNull DescriptorKindFilter kindFilter, @Nullable Function1<? super Name, Boolean> nameFilter) {
        void $receiver$iv;
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        TypeConstructor typeConstructor2 = this.getOwnerDescriptor().getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor2, "ownerDescriptor.typeConstructor");
        Collection<KotlinType> collection = typeConstructor2.getSupertypes();
        Intrinsics.checkExpressionValueIsNotNull(collection, "ownerDescriptor.typeConstructor.supertypes");
        Iterable iterable = collection;
        Collection destination$iv = new HashSet();
        for (Object element$iv : $receiver$iv) {
            KotlinType it = (KotlinType)element$iv;
            Iterable list$iv = it.getMemberScope().getFunctionNames();
            CollectionsKt.addAll(destination$iv, list$iv);
        }
        iterable = destination$iv;
        HashSet $receiver = (HashSet)iterable;
        $receiver.addAll((Collection)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).getMethodNames());
        $receiver.addAll((Collection)this.computeClassNames(kindFilter, nameFilter));
        return (HashSet)iterable;
    }

    @NotNull
    public final NotNullLazyValue<List<ClassConstructorDescriptor>> getConstructors$descriptors_jvm() {
        return this.constructors;
    }

    @Override
    protected boolean isVisibleAsFunction(@NotNull JavaMethodDescriptor $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        if (this.jClass.isAnnotationType()) {
            return false;
        }
        return this.isVisibleAsFunctionInCurrentClass($receiver);
    }

    private final boolean isVisibleAsFunctionInCurrentClass(SimpleFunctionDescriptor function) {
        boolean bl;
        block8: {
            Name name = function.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "function.name");
            Iterable $receiver$iv = PropertiesConventionUtilKt.getPropertyNamesCandidatesByAccessorName(name);
            if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $receiver$iv) {
                    boolean bl2;
                    block7: {
                        Name propertyName = (Name)element$iv;
                        Iterable $receiver$iv2 = this.getPropertiesFromSupertypes(propertyName);
                        if ($receiver$iv2 instanceof Collection && ((Collection)$receiver$iv2).isEmpty()) {
                            bl2 = false;
                        } else {
                            for (Object element$iv2 : $receiver$iv2) {
                                PropertyDescriptor property = (PropertyDescriptor)element$iv2;
                                if (!(this.doesClassOverridesProperty(property, (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this, function){
                                    final /* synthetic */ LazyJavaClassMemberScope this$0;
                                    final /* synthetic */ SimpleFunctionDescriptor $function$inlined;
                                    {
                                        this.this$0 = lazyJavaClassMemberScope;
                                        this.$function$inlined = simpleFunctionDescriptor;
                                        super(1);
                                    }

                                    @NotNull
                                    public final Collection<SimpleFunctionDescriptor> invoke(@NotNull Name accessorName) {
                                        Intrinsics.checkParameterIsNotNull(accessorName, "accessorName");
                                        return Intrinsics.areEqual(this.$function$inlined.getName(), accessorName) ? (Collection)CollectionsKt.listOf(this.$function$inlined) : (Collection)CollectionsKt.plus(LazyJavaClassMemberScope.access$searchMethodsByNameWithoutBuiltinMagic(this.this$0, accessorName), (Iterable)LazyJavaClassMemberScope.access$searchMethodsInSupertypesWithoutBuiltinMagic(this.this$0, accessorName));
                                    }
                                }) && (property.isVar() || !JvmAbi.isSetterName(function.getName().asString())))) continue;
                                bl2 = true;
                                break block7;
                            }
                            bl2 = false;
                        }
                    }
                    if (!bl2) continue;
                    bl = true;
                    break block8;
                }
                bl = false;
            }
        }
        if (bl) {
            return false;
        }
        return !this.doesOverrideRenamedBuiltins(function) && !this.shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(function);
    }

    /*
     * WARNING - void declaration
     */
    private final boolean shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(@NotNull SimpleFunctionDescriptor $receiver) {
        boolean bl;
        block5: {
            void $receiver$iv$iv;
            Name name = $receiver.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            if (!BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
                return false;
            }
            Name name2 = $receiver.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "name");
            Iterable $receiver$iv = this.getFunctionsFromSupertypes(name2);
            Iterable iterable = $receiver$iv;
            Collection destination$iv$iv = new ArrayList();
            void $receiver$iv$iv$iv = $receiver$iv$iv;
            for (Object element$iv$iv$iv : $receiver$iv$iv$iv) {
                FunctionDescriptor functionDescriptor;
                Object element$iv$iv = element$iv$iv$iv;
                SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv$iv;
                if (BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(it) == null) continue;
                FunctionDescriptor it$iv$iv = functionDescriptor;
                destination$iv$iv.add(it$iv$iv);
            }
            List candidatesToOverride = (List)destination$iv$iv;
            $receiver$iv = candidatesToOverride;
            if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $receiver$iv) {
                    FunctionDescriptor candidate = (FunctionDescriptor)element$iv;
                    if (!this.hasSameJvmDescriptorButDoesNotOverride($receiver, candidate)) continue;
                    bl = true;
                    break block5;
                }
                bl = false;
            }
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private final Collection<SimpleFunctionDescriptor> searchMethodsByNameWithoutBuiltinMagic(Name name) {
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        Iterable iterable = $receiver$iv = (Iterable)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).findMethodsByName(name);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            void it;
            JavaMethod javaMethod = (JavaMethod)item$iv$iv;
            Collection collection = destination$iv$iv;
            JavaMethodDescriptor javaMethodDescriptor = this.resolveMethodToFunctionDescriptor((JavaMethod)it);
            collection.add(javaMethodDescriptor);
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final Collection<SimpleFunctionDescriptor> searchMethodsInSupertypesWithoutBuiltinMagic(Name name) {
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        Iterable iterable = $receiver$iv = (Iterable)this.getFunctionsFromSupertypes(name);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv$iv;
            if (SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName(it) || BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(it) != null) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean doesOverrideRenamedBuiltins(@NotNull SimpleFunctionDescriptor $receiver) {
        boolean bl;
        block10: {
            Name name = $receiver.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            Iterable $receiver$iv = BuiltinMethodsWithDifferentJvmName.INSTANCE.getBuiltinFunctionNamesByJvmName(name);
            if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $receiver$iv) {
                    boolean bl2;
                    block9: {
                        void $receiver$iv$iv;
                        Iterable $receiver$iv2;
                        Name builtinName = (Name)element$iv;
                        Iterable iterable = $receiver$iv2 = (Iterable)this.getFunctionsFromSupertypes(builtinName);
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $receiver$iv$iv) {
                            SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv$iv;
                            if (!SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName(it)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        List builtinSpecialFromSuperTypes = (List)destination$iv$iv;
                        if (builtinSpecialFromSuperTypes.isEmpty()) {
                            bl2 = false;
                        } else {
                            SimpleFunctionDescriptor methodDescriptor = this.createRenamedCopy($receiver, builtinName);
                            Iterable $receiver$iv3 = builtinSpecialFromSuperTypes;
                            if ($receiver$iv3 instanceof Collection && ((Collection)$receiver$iv3).isEmpty()) {
                                bl2 = false;
                            } else {
                                for (Object element$iv2 : $receiver$iv3) {
                                    SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv2;
                                    if (!this.doesOverrideRenamedDescriptor(it, methodDescriptor)) continue;
                                    bl2 = true;
                                    break block9;
                                }
                                bl2 = false;
                            }
                        }
                    }
                    if (!bl2) continue;
                    bl = true;
                    break block10;
                }
                bl = false;
            }
        }
        return bl;
    }

    private final SimpleFunctionDescriptor createRenamedCopy(@NotNull SimpleFunctionDescriptor $receiver, Name builtinName) {
        FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilder;
        FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> $receiver2 = copyBuilder = $receiver.newCopyBuilder();
        $receiver2.setName(builtinName);
        $receiver2.setSignatureChange();
        $receiver2.setPreserveSourceElement();
        SimpleFunctionDescriptor simpleFunctionDescriptor = copyBuilder.build();
        if (simpleFunctionDescriptor == null) {
            Intrinsics.throwNpe();
        }
        return simpleFunctionDescriptor;
    }

    private final boolean doesOverrideRenamedDescriptor(SimpleFunctionDescriptor superDescriptor, FunctionDescriptor subDescriptor) {
        FunctionDescriptor subDescriptorToCheck;
        FunctionDescriptor functionDescriptor = subDescriptorToCheck = BuiltinMethodsWithDifferentJvmName.INSTANCE.isRemoveAtByIndex(superDescriptor) ? subDescriptor.getOriginal() : subDescriptor;
        Intrinsics.checkExpressionValueIsNotNull(functionDescriptor, "subDescriptorToCheck");
        return this.doesOverride(functionDescriptor, superDescriptor);
    }

    private final boolean doesOverride(@NotNull CallableDescriptor $receiver, CallableDescriptor superDescriptor) {
        OverridingUtil.OverrideCompatibilityInfo overrideCompatibilityInfo = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(superDescriptor, $receiver, true);
        Intrinsics.checkExpressionValueIsNotNull(overrideCompatibilityInfo, "OverridingUtil.DEFAULT.i\u2026erDescriptor, this, true)");
        OverridingUtil.OverrideCompatibilityInfo.Result commonOverridabilityResult = overrideCompatibilityInfo.getResult();
        return commonOverridabilityResult == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !JavaIncompatibilityRulesOverridabilityCondition.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(superDescriptor, $receiver);
    }

    private final SimpleFunctionDescriptor findGetterOverride(@NotNull PropertyDescriptor $receiver, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions2) {
        String specialGetterName;
        PropertyGetterDescriptor overriddenBuiltinProperty;
        PropertyGetterDescriptor propertyGetterDescriptor = $receiver.getGetter();
        PropertyGetterDescriptor propertyGetterDescriptor2 = overriddenBuiltinProperty = propertyGetterDescriptor != null ? (PropertyGetterDescriptor)SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName((CallableMemberDescriptor)propertyGetterDescriptor) : null;
        String string = specialGetterName = propertyGetterDescriptor2 != null ? BuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(propertyGetterDescriptor2) : null;
        if (specialGetterName != null && !SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(this.getOwnerDescriptor(), overriddenBuiltinProperty)) {
            return this.findGetterByName($receiver, specialGetterName, functions2);
        }
        String string2 = JvmAbi.getterName($receiver.getName().asString());
        Intrinsics.checkExpressionValueIsNotNull(string2, "JvmAbi.getterName(name.asString())");
        return this.findGetterByName($receiver, string2, functions2);
    }

    private final SimpleFunctionDescriptor findGetterByName(@NotNull PropertyDescriptor $receiver, String getterName, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions2) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        block3: {
            Name name = Name.identifier(getterName);
            Intrinsics.checkExpressionValueIsNotNull(name, "Name.identifier(getterName)");
            Iterable $receiver$iv = functions2.invoke(name);
            for (Object element$iv : $receiver$iv) {
                SimpleFunctionDescriptor result$iv;
                SimpleFunctionDescriptor simpleFunctionDescriptor2;
                SimpleFunctionDescriptor descriptor2 = (SimpleFunctionDescriptor)element$iv;
                if (descriptor2.getValueParameters().size() != 0) {
                    simpleFunctionDescriptor2 = null;
                } else {
                    boolean bl;
                    SimpleFunctionDescriptor simpleFunctionDescriptor3;
                    SimpleFunctionDescriptor it = simpleFunctionDescriptor3 = descriptor2;
                    KotlinType kotlinType = descriptor2.getReturnType();
                    simpleFunctionDescriptor2 = (kotlinType == null ? (bl = false) : KotlinTypeChecker.DEFAULT.isSubtypeOf(kotlinType, $receiver.getType())) ? simpleFunctionDescriptor3 : null;
                }
                if ((result$iv = simpleFunctionDescriptor2) == null) continue;
                simpleFunctionDescriptor = result$iv;
                break block3;
            }
            simpleFunctionDescriptor = null;
        }
        return simpleFunctionDescriptor;
    }

    private final SimpleFunctionDescriptor findSetterOverride(@NotNull PropertyDescriptor $receiver, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions2) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        block7: {
            Name name = Name.identifier(JvmAbi.setterName($receiver.getName().asString()));
            Intrinsics.checkExpressionValueIsNotNull(name, "Name.identifier(JvmAbi.s\u2026terName(name.asString()))");
            Iterable $receiver$iv = functions2.invoke(name);
            for (Object element$iv : $receiver$iv) {
                SimpleFunctionDescriptor result$iv;
                SimpleFunctionDescriptor simpleFunctionDescriptor2;
                SimpleFunctionDescriptor descriptor2 = (SimpleFunctionDescriptor)element$iv;
                if (descriptor2.getValueParameters().size() != 1) {
                    simpleFunctionDescriptor2 = null;
                } else {
                    KotlinType kotlinType = descriptor2.getReturnType();
                    if (kotlinType == null) {
                        simpleFunctionDescriptor2 = null;
                    } else if (!KotlinBuiltIns.isUnit(kotlinType)) {
                        simpleFunctionDescriptor2 = null;
                    } else {
                        SimpleFunctionDescriptor simpleFunctionDescriptor3;
                        SimpleFunctionDescriptor it = simpleFunctionDescriptor3 = descriptor2;
                        List<ValueParameterDescriptor> list = descriptor2.getValueParameters();
                        Intrinsics.checkExpressionValueIsNotNull(list, "descriptor.valueParameters");
                        ValueParameterDescriptor valueParameterDescriptor = CollectionsKt.single(list);
                        Intrinsics.checkExpressionValueIsNotNull(valueParameterDescriptor, "descriptor.valueParameters.single()");
                        simpleFunctionDescriptor2 = KotlinTypeChecker.DEFAULT.equalTypes(valueParameterDescriptor.getType(), $receiver.getType()) ? simpleFunctionDescriptor3 : null;
                    }
                }
                if ((result$iv = simpleFunctionDescriptor2) == null) continue;
                simpleFunctionDescriptor = result$iv;
                break block7;
            }
            simpleFunctionDescriptor = null;
        }
        return simpleFunctionDescriptor;
    }

    private final boolean doesClassOverridesProperty(PropertyDescriptor property, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions2) {
        if (JavaDescriptorUtilKt.isJavaField(property)) {
            return false;
        }
        SimpleFunctionDescriptor getter = this.findGetterOverride(property, functions2);
        SimpleFunctionDescriptor setter = this.findSetterOverride(property, functions2);
        if (getter == null) {
            return false;
        }
        if (!property.isVar()) {
            return true;
        }
        return setter != null && setter.getModality() == getter.getModality();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void computeNonDeclaredFunctions(@NotNull Collection<SimpleFunctionDescriptor> result, @NotNull Name name) {
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        Collection mergedFunctionFromSuperTypes;
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Set<SimpleFunctionDescriptor> functionsFromSupertypes = this.getFunctionsFromSupertypes(name);
        if (!BuiltinMethodsWithDifferentJvmName.INSTANCE.getSameAsRenamedInJvmBuiltin(name) && !BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
            void $receiver$iv$iv2;
            void $receiver$iv2;
            Iterable iterable = functionsFromSupertypes;
            Name name2 = name;
            Collection<SimpleFunctionDescriptor> collection = result;
            LazyJavaClassMemberScope lazyJavaClassMemberScope = this;
            void var5_9 = $receiver$iv2;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $receiver$iv$iv2) {
                SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv$iv;
                if (!this.isVisibleAsFunctionInCurrentClass(it)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List list = (List)destination$iv$iv;
            lazyJavaClassMemberScope.addFunctionFromSupertypes(collection, name2, list, false);
            return;
        }
        SmartSet specialBuiltinsFromSuperTypes = SmartSet.Companion.create();
        Collection collection = mergedFunctionFromSuperTypes = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(name, (Collection)functionsFromSupertypes, CollectionsKt.emptyList(), this.getOwnerDescriptor(), ErrorReporter.DO_NOTHING);
        Intrinsics.checkExpressionValueIsNotNull(collection, "mergedFunctionFromSuperTypes");
        this.addOverriddenBuiltinMethods(name, result, collection, result, (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this){

            @NotNull
            public final Collection<SimpleFunctionDescriptor> invoke(@NotNull Name p1) {
                Intrinsics.checkParameterIsNotNull(p1, "p1");
                return LazyJavaClassMemberScope.access$searchMethodsByNameWithoutBuiltinMagic((LazyJavaClassMemberScope)this.receiver, p1);
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LazyJavaClassMemberScope.class);
            }

            public final String getName() {
                return "searchMethodsByNameWithoutBuiltinMagic";
            }

            public final String getSignature() {
                return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
            }
        });
        this.addOverriddenBuiltinMethods(name, result, mergedFunctionFromSuperTypes, specialBuiltinsFromSuperTypes, (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this){

            @NotNull
            public final Collection<SimpleFunctionDescriptor> invoke(@NotNull Name p1) {
                Intrinsics.checkParameterIsNotNull(p1, "p1");
                return LazyJavaClassMemberScope.access$searchMethodsInSupertypesWithoutBuiltinMagic((LazyJavaClassMemberScope)this.receiver, p1);
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(LazyJavaClassMemberScope.class);
            }

            public final String getName() {
                return "searchMethodsInSupertypesWithoutBuiltinMagic";
            }

            public final String getSignature() {
                return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
            }
        });
        Iterable element$iv$iv = $receiver$iv = (Iterable)functionsFromSupertypes;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv2 : $receiver$iv$iv) {
            SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv$iv2;
            if (!this.isVisibleAsFunctionInCurrentClass(it)) continue;
            destination$iv$iv.add(element$iv$iv2);
        }
        List visibleFunctionsFromSupertypes = CollectionsKt.plus((Collection)((List)destination$iv$iv), (Iterable)specialBuiltinsFromSuperTypes);
        this.addFunctionFromSupertypes(result, name, visibleFunctionsFromSupertypes, true);
    }

    /*
     * WARNING - void declaration
     */
    private final void addFunctionFromSupertypes(Collection<SimpleFunctionDescriptor> result, Name name, Collection<? extends SimpleFunctionDescriptor> functionsFromSupertypes, boolean isSpecialBuiltinName) {
        Collection<SimpleFunctionDescriptor> additionalOverrides = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(name, functionsFromSupertypes, result, this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter());
        if (!isSpecialBuiltinName) {
            Collection<SimpleFunctionDescriptor> collection = additionalOverrides;
            Intrinsics.checkExpressionValueIsNotNull(collection, "additionalOverrides");
            result.addAll(collection);
        } else {
            Collection<void> collection;
            void $receiver$iv$iv;
            void $receiver$iv;
            Collection<SimpleFunctionDescriptor> collection2 = additionalOverrides;
            Intrinsics.checkExpressionValueIsNotNull(collection2, "additionalOverrides");
            List<SimpleFunctionDescriptor> allDescriptors2 = CollectionsKt.plus(result, (Iterable)collection2);
            Iterable iterable = additionalOverrides;
            Collection<SimpleFunctionDescriptor> collection3 = result;
            void var8_9 = $receiver$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
            for (Object item$iv$iv : $receiver$iv$iv) {
                SimpleFunctionDescriptor simpleFunctionDescriptor;
                void resolvedOverride;
                SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor)item$iv$iv;
                collection = destination$iv$iv;
                if ((SimpleFunctionDescriptor)SpecialBuiltinMembers.getOverriddenSpecialBuiltin((CallableMemberDescriptor)resolvedOverride) == null) {
                    simpleFunctionDescriptor = resolvedOverride;
                } else {
                    SimpleFunctionDescriptor overriddenBuiltin;
                    void v3 = resolvedOverride;
                    Intrinsics.checkExpressionValueIsNotNull(v3, "resolvedOverride");
                    simpleFunctionDescriptor = this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden((SimpleFunctionDescriptor)v3, overriddenBuiltin, (Collection<? extends SimpleFunctionDescriptor>)allDescriptors2);
                }
                void var19_16 = simpleFunctionDescriptor;
                collection.add(var19_16);
            }
            collection = (List)destination$iv$iv;
            collection3.addAll((Collection<SimpleFunctionDescriptor>)collection);
        }
    }

    private final void addOverriddenBuiltinMethods(Name name, Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions, Collection<? extends SimpleFunctionDescriptor> candidatesForOverride, Collection<SimpleFunctionDescriptor> result, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions2) {
        FunctionDescriptor overriddenBuiltin;
        block0: for (SimpleFunctionDescriptor simpleFunctionDescriptor : candidatesForOverride) {
            String nameInJava;
            if ((SimpleFunctionDescriptor)SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName((CallableMemberDescriptor)simpleFunctionDescriptor) == null) {
                continue;
            }
            if (SpecialBuiltinMembers.getJvmMethodNameIfSpecial(overriddenBuiltin) == null) {
                Intrinsics.throwNpe();
            }
            Name name2 = Name.identifier(nameInJava);
            Intrinsics.checkExpressionValueIsNotNull(name2, "Name.identifier(nameInJava)");
            for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : functions2.invoke(name2)) {
                SimpleFunctionDescriptor renamedCopy = this.createRenamedCopy(simpleFunctionDescriptor2, name);
                if (!this.doesOverrideRenamedDescriptor((SimpleFunctionDescriptor)overriddenBuiltin, renamedCopy)) continue;
                result.add(this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(renamedCopy, overriddenBuiltin, alreadyDeclaredFunctions));
                continue block0;
            }
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : candidatesForOverride) {
            SimpleFunctionDescriptor simpleFunctionDescriptor3;
            if (BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(simpleFunctionDescriptor) == null) {
                continue;
            }
            if (this.createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(overriddenBuiltin, functions2) == null) continue;
            SimpleFunctionDescriptor simpleFunctionDescriptor4 = simpleFunctionDescriptor3;
            if (!this.isVisibleAsFunctionInCurrentClass(simpleFunctionDescriptor4)) continue;
            result.add(this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(simpleFunctionDescriptor4, overriddenBuiltin, alreadyDeclaredFunctions));
        }
    }

    private final SimpleFunctionDescriptor createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(@NotNull SimpleFunctionDescriptor $receiver, CallableDescriptor specialBuiltin, Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        boolean bl;
        block6: {
            Iterable $receiver$iv = alreadyDeclaredFunctions;
            if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                bl = true;
            } else {
                for (Object element$iv : $receiver$iv) {
                    SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv;
                    if (!(Intrinsics.areEqual($receiver, it) ^ true && it.getInitialSignatureDescriptor() == null && this.doesOverride(it, specialBuiltin))) continue;
                    bl = false;
                    break block6;
                }
                bl = true;
            }
        }
        if (bl) {
            simpleFunctionDescriptor = $receiver;
        } else {
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = $receiver.newCopyBuilder().setHiddenToOvercomeSignatureClash().build();
            if (simpleFunctionDescriptor2 == null) {
                Intrinsics.throwNpe();
            }
            simpleFunctionDescriptor = simpleFunctionDescriptor2;
        }
        return simpleFunctionDescriptor;
    }

    /*
     * WARNING - void declaration
     */
    private final SimpleFunctionDescriptor createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(FunctionDescriptor overridden, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions2) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        Object v1;
        block4: {
            Name name = overridden.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "overridden.name");
            Iterable $receiver$iv = functions2.invoke(name);
            for (Object element$iv : $receiver$iv) {
                SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv;
                if (!this.hasSameJvmDescriptorButDoesNotOverride(it, overridden)) continue;
                v1 = element$iv;
                break block4;
            }
            v1 = null;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor2 = v1;
        if (simpleFunctionDescriptor2 != null) {
            Collection<ValueParameterData> collection;
            void $receiver$iv$iv;
            void $receiver$iv;
            FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilder;
            SimpleFunctionDescriptor simpleFunctionDescriptor3;
            SimpleFunctionDescriptor override = simpleFunctionDescriptor3 = simpleFunctionDescriptor2;
            FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> $receiver = copyBuilder = override.newCopyBuilder();
            List<ValueParameterDescriptor> list = overridden.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(list, "overridden.valueParameters");
            Iterable $i$a$1$firstOrNull = list;
            FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilder2 = $receiver;
            void var9_9 = $receiver$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
            for (Object item$iv$iv : $receiver$iv$iv) {
                void it;
                ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor)item$iv$iv;
                collection = destination$iv$iv;
                void v4 = it;
                Intrinsics.checkExpressionValueIsNotNull(v4, "it");
                KotlinType kotlinType = v4.getType();
                Intrinsics.checkExpressionValueIsNotNull(kotlinType, "it.type");
                ValueParameterData valueParameterData = new ValueParameterData(kotlinType, it.declaresDefaultValue());
                collection.add(valueParameterData);
            }
            collection = (List)destination$iv$iv;
            Collection collection2 = collection;
            List<ValueParameterDescriptor> list2 = override.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(list2, "override.valueParameters");
            copyBuilder2.setValueParameters(UtilKt.copyValueParameters(collection2, (Collection<? extends ValueParameterDescriptor>)list2, overridden));
            $receiver.setSignatureChange();
            $receiver.setPreserveSourceElement();
            simpleFunctionDescriptor = copyBuilder.build();
        } else {
            simpleFunctionDescriptor = null;
        }
        return simpleFunctionDescriptor;
    }

    /*
     * WARNING - void declaration
     */
    private final Set<SimpleFunctionDescriptor> getFunctionsFromSupertypes(Name name) {
        void var3_3;
        void $receiver$iv;
        TypeConstructor typeConstructor2 = this.getOwnerDescriptor().getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor2, "ownerDescriptor.typeConstructor");
        Collection<KotlinType> collection = typeConstructor2.getSupertypes();
        Intrinsics.checkExpressionValueIsNotNull(collection, "ownerDescriptor.typeConstructor.supertypes");
        Iterable iterable = collection;
        Collection destination$iv = new LinkedHashSet();
        for (Object element$iv : $receiver$iv) {
            KotlinType it = (KotlinType)element$iv;
            Iterable list$iv = it.getMemberScope().getContributedFunctions(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            CollectionsKt.addAll(destination$iv, list$iv);
        }
        return (Set)var3_3;
    }

    @Override
    protected void computeNonDeclaredProperties(@NotNull Name name, @NotNull Collection<PropertyDescriptor> result) {
        Set<PropertyDescriptor> propertiesFromSupertypes2;
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(result, "result");
        if (this.jClass.isAnnotationType()) {
            this.computeAnnotationProperties(name, result);
        }
        if ((propertiesFromSupertypes2 = this.getPropertiesFromSupertypes(name)).isEmpty()) {
            return;
        }
        SmartSet propertiesOverridesFromSuperTypes = SmartSet.Companion.create();
        this.addPropertyOverrideByMethod(propertiesFromSupertypes2, result, (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this){
            final /* synthetic */ LazyJavaClassMemberScope this$0;

            @NotNull
            public final Collection<SimpleFunctionDescriptor> invoke(@NotNull Name it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return LazyJavaClassMemberScope.access$searchMethodsByNameWithoutBuiltinMagic(this.this$0, it);
            }
            {
                this.this$0 = lazyJavaClassMemberScope;
                super(1);
            }
        });
        this.addPropertyOverrideByMethod(propertiesFromSupertypes2, propertiesOverridesFromSuperTypes, (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this){
            final /* synthetic */ LazyJavaClassMemberScope this$0;

            @NotNull
            public final Collection<SimpleFunctionDescriptor> invoke(@NotNull Name it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return LazyJavaClassMemberScope.access$searchMethodsInSupertypesWithoutBuiltinMagic(this.this$0, it);
            }
            {
                this.this$0 = lazyJavaClassMemberScope;
                super(1);
            }
        });
        Collection<PropertyDescriptor> collection = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(name, (Collection)SetsKt.plus(propertiesFromSupertypes2, propertiesOverridesFromSuperTypes), result, this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter());
        Intrinsics.checkExpressionValueIsNotNull(collection, "resolveOverridesForNonSt\u2026components.errorReporter)");
        result.addAll(collection);
    }

    private final void addPropertyOverrideByMethod(Set<? extends PropertyDescriptor> propertiesFromSupertypes2, Collection<PropertyDescriptor> result, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions2) {
        for (PropertyDescriptor propertyDescriptor : propertiesFromSupertypes2) {
            JavaPropertyDescriptor newProperty = this.createPropertyDescriptorByMethods(propertyDescriptor, functions2);
            if (newProperty == null) continue;
            result.add(newProperty);
            break;
        }
    }

    private final void computeAnnotationProperties(Name name, Collection<PropertyDescriptor> result) {
        JavaMethod javaMethod = (JavaMethod)CollectionsKt.singleOrNull((Iterable)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).findMethodsByName(name));
        if (javaMethod == null) {
            return;
        }
        JavaMethod method = javaMethod;
        result.add(LazyJavaClassMemberScope.createPropertyDescriptorWithDefaultGetter$default(this, method, null, Modality.FINAL, 2, null));
    }

    private final JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter(JavaMethod method, KotlinType givenType, Modality modality) {
        KotlinType returnType;
        Annotations annotations2 = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), method);
        JavaPropertyDescriptor propertyDescriptor = JavaPropertyDescriptor.create(this.getOwnerDescriptor(), annotations2, modality, method.getVisibility(), false, method.getName(), this.getC().getComponents().getSourceElementFactory().source(method), false);
        PropertyGetterDescriptorImpl getter = DescriptorFactory.createDefaultGetter(propertyDescriptor, Annotations.Companion.getEMPTY());
        propertyDescriptor.initialize(getter, null);
        KotlinType kotlinType = givenType;
        if (kotlinType == null) {
            LazyJavaResolverContext lazyJavaResolverContext = this.getC();
            JavaPropertyDescriptor javaPropertyDescriptor = propertyDescriptor;
            Intrinsics.checkExpressionValueIsNotNull(javaPropertyDescriptor, "propertyDescriptor");
            kotlinType = this.computeMethodReturnType(method, ContextKt.childForMethod$default(lazyJavaResolverContext, javaPropertyDescriptor, method, 0, 4, null));
        }
        KotlinType kotlinType2 = returnType = kotlinType;
        JavaPropertyDescriptor javaPropertyDescriptor = propertyDescriptor;
        List list = CollectionsKt.emptyList();
        javaPropertyDescriptor.setType(kotlinType2, list, this.getDispatchReceiverParameter(), (KotlinType)null);
        getter.initialize(returnType);
        JavaPropertyDescriptor javaPropertyDescriptor2 = propertyDescriptor;
        Intrinsics.checkExpressionValueIsNotNull(javaPropertyDescriptor2, "propertyDescriptor");
        return javaPropertyDescriptor2;
    }

    static /* bridge */ /* synthetic */ JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter$default(LazyJavaClassMemberScope lazyJavaClassMemberScope, JavaMethod javaMethod, KotlinType kotlinType, Modality modality, int n, Object object) {
        if ((n & 2) != 0) {
            kotlinType = null;
        }
        return lazyJavaClassMemberScope.createPropertyDescriptorWithDefaultGetter(javaMethod, kotlinType, modality);
    }

    private final JavaPropertyDescriptor createPropertyDescriptorByMethods(PropertyDescriptor overriddenProperty, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions2) {
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        CallableMemberDescriptor callableMemberDescriptor;
        PropertyGetterDescriptorImpl $i$a$1$let2;
        boolean bl;
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        SimpleFunctionDescriptor it;
        SimpleFunctionDescriptor setterMethod;
        SimpleFunctionDescriptor simpleFunctionDescriptor2;
        if (!this.doesClassOverridesProperty(overriddenProperty, functions2)) {
            return null;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor3 = this.findGetterOverride(overriddenProperty, functions2);
        if (simpleFunctionDescriptor3 == null) {
            Intrinsics.throwNpe();
        }
        SimpleFunctionDescriptor getterMethod = simpleFunctionDescriptor3;
        if (overriddenProperty.isVar()) {
            simpleFunctionDescriptor2 = this.findSetterOverride(overriddenProperty, functions2);
            if (simpleFunctionDescriptor2 == null) {
                Intrinsics.throwNpe();
            }
        } else {
            simpleFunctionDescriptor2 = null;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor4 = setterMethod = simpleFunctionDescriptor2;
        boolean bl2 = simpleFunctionDescriptor4 != null ? (it = (simpleFunctionDescriptor = simpleFunctionDescriptor4)).getModality() == getterMethod.getModality() : (bl = true);
        if (_Assertions.ENABLED && !bl) {
            SimpleFunctionDescriptor simpleFunctionDescriptor5 = setterMethod;
            String $i$a$1$let2 = "Different accessors modalities when creating overrides for " + overriddenProperty + " in " + this.getOwnerDescriptor() + "for getter is " + (Object)((Object)getterMethod.getModality()) + ", but for setter is " + (Object)((Object)(simpleFunctionDescriptor5 != null ? simpleFunctionDescriptor5.getModality() : null));
            throw (Throwable)((Object)new AssertionError((Object)$i$a$1$let2));
        }
        JavaPropertyDescriptor propertyDescriptor = JavaPropertyDescriptor.create(this.getOwnerDescriptor(), Annotations.Companion.getEMPTY(), getterMethod.getModality(), getterMethod.getVisibility(), setterMethod != null, overriddenProperty.getName(), getterMethod.getSource(), false);
        KotlinType kotlinType = getterMethod.getReturnType();
        if (kotlinType == null) {
            Intrinsics.throwNpe();
        }
        KotlinType kotlinType2 = kotlinType;
        JavaPropertyDescriptor javaPropertyDescriptor = propertyDescriptor;
        List list = CollectionsKt.emptyList();
        javaPropertyDescriptor.setType(kotlinType2, list, this.getDispatchReceiverParameter(), (KotlinType)null);
        PropertyGetterDescriptorImpl $receiver = $i$a$1$let2 = DescriptorFactory.createGetter(propertyDescriptor, getterMethod.getAnnotations(), false, false, false, getterMethod.getSource());
        $receiver.setInitialSignatureDescriptor(getterMethod);
        JavaPropertyDescriptor javaPropertyDescriptor2 = propertyDescriptor;
        Intrinsics.checkExpressionValueIsNotNull(javaPropertyDescriptor2, "propertyDescriptor");
        $receiver.initialize(javaPropertyDescriptor2.getType());
        PropertyGetterDescriptorImpl getter = $i$a$1$let2;
        SimpleFunctionDescriptor simpleFunctionDescriptor6 = setterMethod;
        if (simpleFunctionDescriptor6 != null) {
            PropertySetterDescriptorImpl propertySetterDescriptorImpl2;
            callableMemberDescriptor = simpleFunctionDescriptor6;
            SimpleFunctionDescriptor setterMethod2 = callableMemberDescriptor;
            PropertySetterDescriptorImpl $receiver2 = propertySetterDescriptorImpl2 = DescriptorFactory.createSetter(propertyDescriptor, setterMethod2.getAnnotations(), false, false, false, setterMethod2.getVisibility(), setterMethod2.getSource());
            $receiver2.setInitialSignatureDescriptor(setterMethod2);
            propertySetterDescriptorImpl = propertySetterDescriptorImpl2;
        } else {
            propertySetterDescriptorImpl = null;
        }
        PropertySetterDescriptorImpl setter = propertySetterDescriptorImpl;
        CallableMemberDescriptor $receiver3 = callableMemberDescriptor = propertyDescriptor;
        ((PropertyDescriptorImpl)$receiver3).initialize(getter, setter);
        return callableMemberDescriptor;
    }

    /*
     * WARNING - void declaration
     */
    private final Set<PropertyDescriptor> getPropertiesFromSupertypes(Name name) {
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        TypeConstructor typeConstructor2 = this.getOwnerDescriptor().getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor2, "ownerDescriptor.typeConstructor");
        Collection<KotlinType> collection = typeConstructor2.getSupertypes();
        Intrinsics.checkExpressionValueIsNotNull(collection, "ownerDescriptor.typeConstructor.supertypes");
        Iterable iterable = $receiver$iv = (Iterable)collection;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            void $receiver$iv$iv2;
            Iterable $receiver$iv2;
            KotlinType it = (KotlinType)element$iv$iv;
            Iterable iterable2 = $receiver$iv2 = (Iterable)it.getMemberScope().getContributedVariables(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv2, 10));
            for (Object item$iv$iv : $receiver$iv$iv2) {
                void p;
                PropertyDescriptor propertyDescriptor = (PropertyDescriptor)item$iv$iv;
                Collection collection2 = destination$iv$iv2;
                void var15_15 = p;
                collection2.add(var15_15);
            }
            Iterable list$iv$iv = (List)destination$iv$iv2;
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return CollectionsKt.toSet((List)destination$iv$iv);
    }

    @Override
    @NotNull
    protected LazyJavaScope.MethodSignatureData resolveMethodSignature(@NotNull JavaMethod method, @NotNull List<? extends TypeParameterDescriptor> methodTypeParameters, @NotNull KotlinType returnType, @NotNull List<? extends ValueParameterDescriptor> valueParameters) {
        SignaturePropagator.PropagatedSignature propagated;
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkParameterIsNotNull(returnType, "returnType");
        Intrinsics.checkParameterIsNotNull(valueParameters, "valueParameters");
        SignaturePropagator.PropagatedSignature propagatedSignature = propagated = this.getC().getComponents().getSignaturePropagator().resolvePropagatedSignature(method, this.getOwnerDescriptor(), returnType, null, valueParameters, methodTypeParameters);
        Intrinsics.checkExpressionValueIsNotNull(propagatedSignature, "propagated");
        KotlinType kotlinType = propagatedSignature.getReturnType();
        Intrinsics.checkExpressionValueIsNotNull(kotlinType, "propagated.returnType");
        KotlinType kotlinType2 = propagated.getReceiverType();
        List<ValueParameterDescriptor> list = propagated.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(list, "propagated.valueParameters");
        List<TypeParameterDescriptor> list2 = propagated.getTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(list2, "propagated.typeParameters");
        boolean bl = propagated.hasStableParameterNames();
        List<String> list3 = propagated.getErrors();
        Intrinsics.checkExpressionValueIsNotNull(list3, "propagated.errors");
        return new LazyJavaScope.MethodSignatureData(kotlinType, kotlinType2, list, list2, bl, list3);
    }

    private final boolean hasSameJvmDescriptorButDoesNotOverride(@NotNull SimpleFunctionDescriptor $receiver, FunctionDescriptor builtinWithErasedParameters) {
        String string = MethodSignatureMappingKt.computeJvmDescriptor($receiver, false);
        FunctionDescriptor functionDescriptor = builtinWithErasedParameters.getOriginal();
        Intrinsics.checkExpressionValueIsNotNull(functionDescriptor, "builtinWithErasedParameters.original");
        return Intrinsics.areEqual(string, MethodSignatureMappingKt.computeJvmDescriptor(functionDescriptor, false)) && !this.doesOverride($receiver, builtinWithErasedParameters);
    }

    /*
     * WARNING - void declaration
     */
    private final JavaClassConstructorDescriptor resolveConstructor(JavaConstructor constructor) {
        Collection<TypeParameterDescriptor> collection;
        void $receiver$iv$iv;
        void $receiver$iv;
        ClassDescriptor classDescriptor = this.getOwnerDescriptor();
        JavaClassConstructorDescriptor constructorDescriptor = JavaClassConstructorDescriptor.createJavaConstructor(classDescriptor, LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), constructor), false, this.getC().getComponents().getSourceElementFactory().source(constructor));
        LazyJavaResolverContext lazyJavaResolverContext = this.getC();
        JavaClassConstructorDescriptor javaClassConstructorDescriptor = constructorDescriptor;
        Intrinsics.checkExpressionValueIsNotNull(javaClassConstructorDescriptor, "constructorDescriptor");
        LazyJavaResolverContext c = ContextKt.childForMethod(lazyJavaResolverContext, javaClassConstructorDescriptor, constructor, classDescriptor.getDeclaredTypeParameters().size());
        LazyJavaScope.ResolvedValueParameters valueParameters = this.resolveValueParameters(c, constructorDescriptor, constructor.getValueParameters());
        List<TypeParameterDescriptor> list = classDescriptor.getDeclaredTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(list, "classDescriptor.declaredTypeParameters");
        Iterable iterable = constructor.getTypeParameters();
        Collection collection2 = list;
        void var8_8 = $receiver$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
        for (Object item$iv$iv : $receiver$iv$iv) {
            TypeParameterDescriptor typeParameterDescriptor;
            void p;
            JavaTypeParameter javaTypeParameter = (JavaTypeParameter)item$iv$iv;
            collection = destination$iv$iv;
            if (c.getTypeParameterResolver().resolveTypeParameter((JavaTypeParameter)p) == null) {
                Intrinsics.throwNpe();
            }
            collection.add(typeParameterDescriptor);
        }
        collection = (List)destination$iv$iv;
        List<TypeParameterDescriptor> constructorTypeParameters = CollectionsKt.plus(collection2, (Iterable)collection);
        constructorDescriptor.initialize(valueParameters.getDescriptors(), constructor.getVisibility(), constructorTypeParameters);
        constructorDescriptor.setHasStableParameterNames(false);
        constructorDescriptor.setHasSynthesizedParameterNames(valueParameters.getHasSynthesizedNames());
        constructorDescriptor.setReturnType(classDescriptor.getDefaultType());
        c.getComponents().getJavaResolverCache().recordConstructor(constructor, constructorDescriptor);
        return constructorDescriptor;
    }

    private final ClassConstructorDescriptor createDefaultConstructor() {
        List<ValueParameterDescriptor> list;
        boolean isAnnotation = this.jClass.isAnnotationType();
        if (this.jClass.isInterface() && !isAnnotation) {
            return null;
        }
        ClassDescriptor classDescriptor = this.getOwnerDescriptor();
        JavaClassConstructorDescriptor constructorDescriptor = JavaClassConstructorDescriptor.createJavaConstructor(classDescriptor, Annotations.Companion.getEMPTY(), true, this.getC().getComponents().getSourceElementFactory().source(this.jClass));
        if (isAnnotation) {
            JavaClassConstructorDescriptor javaClassConstructorDescriptor = constructorDescriptor;
            Intrinsics.checkExpressionValueIsNotNull(javaClassConstructorDescriptor, "constructorDescriptor");
            list = this.createAnnotationConstructorParameters(javaClassConstructorDescriptor);
        } else {
            list = Collections.emptyList();
        }
        List<ValueParameterDescriptor> valueParameters = list;
        constructorDescriptor.setHasSynthesizedParameterNames(false);
        constructorDescriptor.initialize(valueParameters, this.getConstructorVisibility(classDescriptor));
        constructorDescriptor.setHasStableParameterNames(true);
        JavaClassConstructorDescriptor javaClassConstructorDescriptor = constructorDescriptor;
        Intrinsics.checkExpressionValueIsNotNull(javaClassConstructorDescriptor, "constructorDescriptor");
        javaClassConstructorDescriptor.setReturnType(classDescriptor.getDefaultType());
        this.getC().getComponents().getJavaResolverCache().recordConstructor(this.jClass, constructorDescriptor);
        return constructorDescriptor;
    }

    private final Visibility getConstructorVisibility(ClassDescriptor classDescriptor) {
        Visibility visibility = classDescriptor.getVisibility();
        if (Intrinsics.areEqual(visibility, JavaVisibilities.PROTECTED_STATIC_VISIBILITY)) {
            Visibility visibility2 = JavaVisibilities.PROTECTED_AND_PACKAGE;
            Intrinsics.checkExpressionValueIsNotNull(visibility2, "JavaVisibilities.PROTECTED_AND_PACKAGE");
            return visibility2;
        }
        Visibility visibility3 = visibility;
        Intrinsics.checkExpressionValueIsNotNull(visibility3, "visibility");
        return visibility3;
    }

    /*
     * WARNING - void declaration
     */
    private final List<ValueParameterDescriptor> createAnnotationConstructorParameters(ClassConstructorDescriptorImpl constructor) {
        void methodsNamedValue;
        boolean bl;
        void $receiver$iv;
        Collection<JavaMethod> methods2 = this.jClass.getMethods();
        ArrayList result = new ArrayList(methods2.size());
        JavaTypeAttributes attr = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, true, null, 2, null);
        Iterable iterable = methods2;
        Object first$iv = new ArrayList();
        ArrayList second$iv = new ArrayList();
        for (Object element$iv : $receiver$iv) {
            JavaMethod it = (JavaMethod)element$iv;
            if (Intrinsics.areEqual(it.getName(), JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME)) {
                ((ArrayList)first$iv).add(element$iv);
                continue;
            }
            second$iv.add(element$iv);
        }
        Pair pair = new Pair(first$iv, second$iv);
        List list = pair.component1();
        List otherMethods = pair.component2();
        boolean bl2 = bl = methodsNamedValue.size() <= 1;
        if (_Assertions.ENABLED && !bl) {
            first$iv = "There can't be more than one method named 'value' in annotation class: " + this.jClass;
            throw (Throwable)((Object)new AssertionError(first$iv));
        }
        JavaMethod methodNamedValue = (JavaMethod)CollectionsKt.firstOrNull(methodsNamedValue);
        if (methodNamedValue != null) {
            void parameterType;
            JavaType parameterNamedValueJavaType = methodNamedValue.getReturnType();
            Pair<KotlinType, KotlinType> pair2 = parameterNamedValueJavaType instanceof JavaArrayType ? new Pair<KotlinType, KotlinType>(this.getC().getTypeResolver().transformArrayType((JavaArrayType)parameterNamedValueJavaType, attr, true), this.getC().getTypeResolver().transformJavaType(((JavaArrayType)parameterNamedValueJavaType).getComponentType(), attr)) : new Pair<KotlinType, Object>(this.getC().getTypeResolver().transformJavaType(parameterNamedValueJavaType, attr), null);
            first$iv = (KotlinType)pair2.component1();
            KotlinType varargType = (KotlinType)pair2.component2();
            this.addAnnotationValueParameter(result, constructor, 0, methodNamedValue, (KotlinType)parameterType, varargType);
        }
        boolean startIndex = methodNamedValue != null;
        boolean parameterType = false;
        for (JavaMethod method : (Iterable)otherMethods) {
            void index;
            KotlinType parameterType2 = this.getC().getTypeResolver().transformJavaType(method.getReturnType(), attr);
            this.addAnnotationValueParameter(result, constructor, (int)(index + startIndex), method, parameterType2, null);
            ++index;
        }
        return result;
    }

    private final void addAnnotationValueParameter(@NotNull List<ValueParameterDescriptor> $receiver, ConstructorDescriptor constructor, int index, JavaMethod method, KotlinType returnType, KotlinType varargElementType) {
        KotlinType kotlinType;
        List<ValueParameterDescriptor> list = $receiver;
        CallableDescriptor callableDescriptor = constructor;
        ValueParameterDescriptor valueParameterDescriptor = null;
        int n = index;
        Annotations annotations2 = Annotations.Companion.getEMPTY();
        Name name = method.getName();
        KotlinType kotlinType2 = TypeUtils.makeNotNullable(returnType);
        KotlinType kotlinType3 = kotlinType2;
        Intrinsics.checkExpressionValueIsNotNull(kotlinType2, "TypeUtils.makeNotNullable(returnType)");
        boolean bl = method.getHasAnnotationParameterDefaultValue();
        boolean bl2 = false;
        boolean bl3 = false;
        KotlinType kotlinType4 = varargElementType;
        if (kotlinType4 != null) {
            KotlinType kotlinType5 = kotlinType4;
            boolean bl4 = bl3;
            boolean bl5 = bl2;
            boolean bl6 = bl;
            KotlinType kotlinType6 = kotlinType3;
            Name name2 = name;
            Annotations annotations3 = annotations2;
            int n2 = n;
            ValueParameterDescriptor valueParameterDescriptor2 = valueParameterDescriptor;
            CallableDescriptor callableDescriptor2 = callableDescriptor;
            List<ValueParameterDescriptor> list2 = list;
            KotlinType it = kotlinType5;
            KotlinType kotlinType7 = TypeUtils.makeNotNullable(it);
            list = list2;
            callableDescriptor = callableDescriptor2;
            valueParameterDescriptor = valueParameterDescriptor2;
            n = n2;
            annotations2 = annotations3;
            name = name2;
            kotlinType3 = kotlinType6;
            bl = bl6;
            bl2 = bl5;
            bl3 = bl4;
            kotlinType = kotlinType7;
        } else {
            kotlinType = null;
        }
        SourceElement sourceElement = this.getC().getComponents().getSourceElementFactory().source(method);
        KotlinType kotlinType8 = kotlinType;
        boolean bl7 = bl3;
        boolean bl8 = bl2;
        boolean bl9 = bl;
        KotlinType kotlinType9 = kotlinType3;
        Name name3 = name;
        Annotations annotations4 = annotations2;
        int n3 = n;
        ValueParameterDescriptor valueParameterDescriptor3 = valueParameterDescriptor;
        CallableDescriptor callableDescriptor3 = callableDescriptor;
        list.add(new ValueParameterDescriptorImpl(callableDescriptor3, valueParameterDescriptor3, n3, annotations4, name3, kotlinType9, bl9, bl8, bl7, kotlinType8, sourceElement));
    }

    @Override
    @Nullable
    protected ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return DescriptorUtils.getDispatchReceiverParameterIfNeeded(this.getOwnerDescriptor());
    }

    @Override
    @Nullable
    public ClassifierDescriptor getContributedClassifier(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        this.recordLookup(name, location);
        return (ClassifierDescriptor)this.nestedClasses.invoke(name);
    }

    @Override
    @NotNull
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        this.recordLookup(name, location);
        return super.getContributedFunctions(name, location);
    }

    @Override
    @NotNull
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        this.recordLookup(name, location);
        return super.getContributedVariables(name, location);
    }

    @Override
    @NotNull
    protected Set<Name> computeClassNames(@NotNull DescriptorKindFilter kindFilter, @Nullable Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        return SetsKt.plus((Set)this.nestedClassIndex.invoke(), ((Map)this.enumEntryIndex.invoke()).keySet());
    }

    @Override
    @NotNull
    protected Set<Name> computePropertyNames(@NotNull DescriptorKindFilter kindFilter, @Nullable Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        if (this.jClass.isAnnotationType()) {
            return this.getFunctionNames();
        }
        LinkedHashSet result = new LinkedHashSet(((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).getFieldNames());
        TypeConstructor typeConstructor2 = this.getOwnerDescriptor().getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor2, "ownerDescriptor.typeConstructor");
        Collection<KotlinType> collection = typeConstructor2.getSupertypes();
        Intrinsics.checkExpressionValueIsNotNull(collection, "ownerDescriptor.typeConstructor.supertypes");
        Iterable $receiver$iv = collection;
        for (Object element$iv : $receiver$iv) {
            KotlinType supertype = (KotlinType)element$iv;
            Iterable list$iv = supertype.getMemberScope().getVariableNames();
            CollectionsKt.addAll((Collection)result, list$iv);
        }
        return (Set)((Collection)result);
    }

    @Override
    public void recordLookup(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        UtilsKt.record(this.getC().getComponents().getLookupTracker(), location, this.getOwnerDescriptor(), name);
    }

    @Override
    @NotNull
    public String toString() {
        return "Lazy Java member scope for " + this.jClass.getFqName();
    }

    @Override
    @NotNull
    protected ClassDescriptor getOwnerDescriptor() {
        return this.ownerDescriptor;
    }

    public LazyJavaClassMemberScope(@NotNull LazyJavaResolverContext c, @NotNull ClassDescriptor ownerDescriptor, @NotNull JavaClass jClass) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        super(c);
        this.ownerDescriptor = ownerDescriptor;
        this.jClass = jClass;
        this.constructors = c.getStorageManager().createLazyValue((Function0)new Function0<List<? extends ClassConstructorDescriptor>>(this, c){
            final /* synthetic */ LazyJavaClassMemberScope this$0;
            final /* synthetic */ LazyJavaResolverContext $c;

            @NotNull
            public final List<ClassConstructorDescriptor> invoke() {
                Collection<JavaConstructor> constructors2 = LazyJavaClassMemberScope.access$getJClass$p(this.this$0).getConstructors();
                ArrayList<JavaClassConstructorDescriptor> result = new ArrayList<JavaClassConstructorDescriptor>(constructors2.size());
                for (JavaConstructor javaConstructor : constructors2) {
                    JavaClassConstructorDescriptor descriptor2 = LazyJavaClassMemberScope.access$resolveConstructor(this.this$0, javaConstructor);
                    result.add(descriptor2);
                }
                Collection collection = result;
                LazyJavaResolverContext lazyJavaResolverContext = this.$c;
                SignatureEnhancement signatureEnhancement = this.$c.getComponents().getSignatureEnhancement();
                Collection collection2 = collection.isEmpty() ? (Collection)CollectionsKt.listOfNotNull(LazyJavaClassMemberScope.access$createDefaultConstructor(this.this$0)) : collection;
                return CollectionsKt.toList((Iterable)signatureEnhancement.enhanceSignatures(lazyJavaResolverContext, collection2));
            }
            {
                this.this$0 = lazyJavaClassMemberScope;
                this.$c = lazyJavaResolverContext;
                super(0);
            }
        });
        this.nestedClassIndex = c.getStorageManager().createLazyValue((Function0)new Function0<Set<? extends Name>>(this){
            final /* synthetic */ LazyJavaClassMemberScope this$0;

            @NotNull
            public final Set<Name> invoke() {
                return CollectionsKt.toSet((Iterable)LazyJavaClassMemberScope.access$getJClass$p(this.this$0).getInnerClassNames());
            }
            {
                this.this$0 = lazyJavaClassMemberScope;
                super(0);
            }
        });
        this.enumEntryIndex = c.getStorageManager().createLazyValue((Function0)new Function0<Map<Name, ? extends JavaField>>(this){
            final /* synthetic */ LazyJavaClassMemberScope this$0;

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final Map<Name, JavaField> invoke() {
                void $receiver$iv$iv;
                void $receiver$iv$iv2;
                Iterable $receiver$iv;
                Iterable iterable = $receiver$iv = (Iterable)LazyJavaClassMemberScope.access$getJClass$p(this.this$0).getFields();
                Iterable<E> destination$iv$iv = new ArrayList<E>();
                for (T element$iv$iv : $receiver$iv$iv2) {
                    JavaField it = (JavaField)element$iv$iv;
                    if (!it.isEnumEntry()) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $receiver$iv = (List)destination$iv$iv;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10)), 16);
                destination$iv$iv = $receiver$iv;
                Map destination$iv$iv2 = new LinkedHashMap<K, V>(capacity$iv);
                for (T element$iv$iv : $receiver$iv$iv) {
                    void f;
                    JavaField $i$a$1$filter = (JavaField)element$iv$iv;
                    Map map2 = destination$iv$iv2;
                    Name name = f.getName();
                    map2.put(name, element$iv$iv);
                }
                return destination$iv$iv2;
            }
            {
                this.this$0 = lazyJavaClassMemberScope;
                super(0);
            }
        });
        this.nestedClasses = c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)new Function1<Name, ClassDescriptorBase>(this, c){
            final /* synthetic */ LazyJavaClassMemberScope this$0;
            final /* synthetic */ LazyJavaResolverContext $c;

            @Nullable
            public final ClassDescriptorBase invoke(@NotNull Name name) {
                ClassDescriptorBase classDescriptorBase;
                Intrinsics.checkParameterIsNotNull(name, "name");
                if (!((Set)LazyJavaClassMemberScope.access$getNestedClassIndex$p(this.this$0).invoke()).contains(name)) {
                    EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor;
                    JavaField field = (JavaField)((Map)LazyJavaClassMemberScope.access$getEnumEntryIndex$p(this.this$0).invoke()).get(name);
                    if (field != null) {
                        NotNullLazyValue<Set<Name>> enumMemberNames2 = this.$c.getStorageManager().createLazyValue((Function0)new Function0<Set<? extends Name>>(this){
                            final /* synthetic */ nestedClasses.1 this$0;

                            @NotNull
                            public final Set<Name> invoke() {
                                return SetsKt.plus(this.this$0.this$0.getFunctionNames(), (Iterable)this.this$0.this$0.getVariableNames());
                            }
                            {
                                this.this$0 = var1_1;
                                super(0);
                            }
                        });
                        enumEntrySyntheticClassDescriptor = EnumEntrySyntheticClassDescriptor.create(this.$c.getStorageManager(), this.this$0.getOwnerDescriptor(), name, enumMemberNames2, LazyJavaAnnotationsKt.resolveAnnotations(this.$c, field), this.$c.getComponents().getSourceElementFactory().source(field));
                    } else {
                        enumEntrySyntheticClassDescriptor = null;
                    }
                    classDescriptorBase = enumEntrySyntheticClassDescriptor;
                } else {
                    LazyJavaClassDescriptor lazyJavaClassDescriptor;
                    JavaClassFinder javaClassFinder = this.$c.getComponents().getFinder();
                    ClassId classId = DescriptorUtilsKt.getClassId(this.this$0.getOwnerDescriptor());
                    if (classId == null) {
                        Intrinsics.throwNpe();
                    }
                    JavaClass javaClass = javaClassFinder.findClass(classId.createNestedClassId(name));
                    if (javaClass != null) {
                        JavaClass javaClass2;
                        JavaClass it = javaClass2 = javaClass;
                        DeclarationDescriptor declarationDescriptor = this.this$0.getOwnerDescriptor();
                        JavaClass javaClass3 = it;
                        Intrinsics.checkExpressionValueIsNotNull(javaClass3, "it");
                        LazyJavaClassDescriptor lazyJavaClassDescriptor2 = new LazyJavaClassDescriptor(this.$c, declarationDescriptor, javaClass3, null, 8, null);
                        JavaClassesTracker javaClassesTracker = this.$c.getComponents().getJavaClassesTracker();
                        JavaClassDescriptor p1 = lazyJavaClassDescriptor2;
                        javaClassesTracker.reportClass(p1);
                        lazyJavaClassDescriptor = lazyJavaClassDescriptor2;
                    } else {
                        lazyJavaClassDescriptor = null;
                    }
                    classDescriptorBase = lazyJavaClassDescriptor;
                }
                return classDescriptorBase;
            }
            {
                this.this$0 = lazyJavaClassMemberScope;
                this.$c = lazyJavaResolverContext;
                super(1);
            }
        });
    }

    @NotNull
    public static final /* synthetic */ Collection access$searchMethodsByNameWithoutBuiltinMagic(LazyJavaClassMemberScope $this, @NotNull Name name) {
        return $this.searchMethodsByNameWithoutBuiltinMagic(name);
    }

    @NotNull
    public static final /* synthetic */ Collection access$searchMethodsInSupertypesWithoutBuiltinMagic(LazyJavaClassMemberScope $this, @NotNull Name name) {
        return $this.searchMethodsInSupertypesWithoutBuiltinMagic(name);
    }

    @NotNull
    public static final /* synthetic */ JavaClass access$getJClass$p(LazyJavaClassMemberScope $this) {
        return $this.jClass;
    }

    @NotNull
    public static final /* synthetic */ JavaClassConstructorDescriptor access$resolveConstructor(LazyJavaClassMemberScope $this, @NotNull JavaConstructor constructor) {
        return $this.resolveConstructor(constructor);
    }

    @Nullable
    public static final /* synthetic */ ClassConstructorDescriptor access$createDefaultConstructor(LazyJavaClassMemberScope $this) {
        return $this.createDefaultConstructor();
    }

    @NotNull
    public static final /* synthetic */ NotNullLazyValue access$getNestedClassIndex$p(LazyJavaClassMemberScope $this) {
        return $this.nestedClassIndex;
    }

    @NotNull
    public static final /* synthetic */ NotNullLazyValue access$getEnumEntryIndex$p(LazyJavaClassMemberScope $this) {
        return $this.enumEntryIndex;
    }
}

