/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin._Assertions;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleException;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.CompositePackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependenciesImpl;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.MultiTargetPlatform;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ModuleDescriptorImpl
extends DeclarationDescriptorImpl
implements ModuleDescriptor {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Map<ModuleDescriptor.Capability<? extends Object>, Object> capabilities;
    private ModuleDependencies dependencies;
    private PackageFragmentProvider packageFragmentProviderForModuleContent;
    private boolean isValid;
    private final MemoizedFunctionToNotNull<FqName, PackageViewDescriptor> packages;
    private final Lazy packageFragmentProviderForWholeModuleWithDependencies$delegate;
    private final StorageManager storageManager;
    @NotNull
    private final KotlinBuiltIns builtIns;

    static {
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ModuleDescriptorImpl.class), "packageFragmentProviderForWholeModuleWithDependencies", "getPackageFragmentProviderForWholeModuleWithDependencies()Lorg/jetbrains/kotlin/descriptors/impl/CompositePackageFragmentProvider;"))};
    }

    public boolean isValid() {
        return this.isValid;
    }

    public void assertValid() {
        if (!this.isValid()) {
            throw (Throwable)new InvalidModuleException("Accessing invalid module descriptor " + this);
        }
    }

    @NotNull
    public List<ModuleDescriptor> getExpectedByModules() {
        ModuleDependencies $receiver$iv;
        ModuleDependencies moduleDependencies = $receiver$iv = this.dependencies;
        if (moduleDependencies == null) {
            String string;
            String string2 = string = "Dependencies of module " + this.getId() + " were not set";
            throw (Throwable)((Object)new AssertionError((Object)string2));
        }
        return moduleDependencies.getExpectedByDependencies();
    }

    @Override
    @NotNull
    public PackageViewDescriptor getPackage(@NotNull FqName fqName2) {
        Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
        this.assertValid();
        return (PackageViewDescriptor)this.packages.invoke(fqName2);
    }

    @Override
    @NotNull
    public Collection<FqName> getSubPackagesOf(@NotNull FqName fqName2, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        this.assertValid();
        return this.getPackageFragmentProvider().getSubPackagesOf(fqName2, nameFilter);
    }

    private final CompositePackageFragmentProvider getPackageFragmentProviderForWholeModuleWithDependencies() {
        Lazy lazy = this.packageFragmentProviderForWholeModuleWithDependencies$delegate;
        ModuleDescriptorImpl moduleDescriptorImpl = this;
        KProperty kProperty = $$delegatedProperties[0];
        return (CompositePackageFragmentProvider)lazy.getValue();
    }

    private final boolean isInitialized() {
        return this.packageFragmentProviderForModuleContent != null;
    }

    public final void setDependencies(@NotNull ModuleDependencies dependencies) {
        boolean bl;
        Intrinsics.checkParameterIsNotNull(dependencies, "dependencies");
        boolean bl2 = bl = this.dependencies == null;
        if (_Assertions.ENABLED && !bl) {
            String string = "Dependencies of " + this.getId() + " were already set";
            throw (Throwable)((Object)new AssertionError((Object)string));
        }
        this.dependencies = dependencies;
    }

    public final void setDependencies(ModuleDescriptorImpl ... descriptors) {
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
        this.setDependencies(ArraysKt.toList(descriptors));
    }

    public final void setDependencies(@NotNull List<ModuleDescriptorImpl> descriptors) {
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
        this.setDependencies(descriptors, SetsKt.<ModuleDescriptorImpl>emptySet());
    }

    public final void setDependencies(@NotNull List<ModuleDescriptorImpl> descriptors, @NotNull Set<ModuleDescriptorImpl> friends) {
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
        Intrinsics.checkParameterIsNotNull(friends, "friends");
        this.setDependencies(new ModuleDependenciesImpl(descriptors, friends, CollectionsKt.<ModuleDescriptorImpl>emptyList()));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean shouldSeeInternalsOf(@NotNull ModuleDescriptor targetModule) {
        Intrinsics.checkParameterIsNotNull(targetModule, "targetModule");
        if (Intrinsics.areEqual(this, targetModule)) return true;
        ModuleDependencies moduleDependencies = this.dependencies;
        if (moduleDependencies == null) {
            Intrinsics.throwNpe();
        }
        if (CollectionsKt.contains((Iterable)moduleDependencies.getModulesWhoseInternalsAreVisible(), targetModule)) return true;
        if (!this.getExpectedByModules().contains(targetModule)) return false;
        return true;
    }

    private final String getId() {
        String string = this.getName().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "name.toString()");
        return string;
    }

    public final void initialize(@NotNull PackageFragmentProvider providerForModuleContent) {
        boolean bl;
        Intrinsics.checkParameterIsNotNull(providerForModuleContent, "providerForModuleContent");
        boolean bl2 = bl = !this.isInitialized();
        if (_Assertions.ENABLED && !bl) {
            String string = "Attempt to initialize module " + this.getId() + " twice";
            throw (Throwable)((Object)new AssertionError((Object)string));
        }
        this.packageFragmentProviderForModuleContent = providerForModuleContent;
    }

    @NotNull
    public final PackageFragmentProvider getPackageFragmentProvider() {
        this.assertValid();
        return this.getPackageFragmentProviderForWholeModuleWithDependencies();
    }

    @Override
    @NotNull
    public KotlinBuiltIns getBuiltIns() {
        return this.builtIns;
    }

    @JvmOverloads
    public ModuleDescriptorImpl(@NotNull Name moduleName, @NotNull StorageManager storageManager, @NotNull KotlinBuiltIns builtIns, @Nullable MultiTargetPlatform multiTargetPlatform, @NotNull Map<ModuleDescriptor.Capability<?>, ? extends Object> capabilities) {
        Map<ModuleDescriptor.Capability<MultiTargetPlatform>, MultiTargetPlatform> map2;
        Map<ModuleDescriptor.Capability<?>, Object> map3;
        block5: {
            block4: {
                Intrinsics.checkParameterIsNotNull(moduleName, "moduleName");
                Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
                Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
                Intrinsics.checkParameterIsNotNull(capabilities, "capabilities");
                super(Annotations.Companion.getEMPTY(), moduleName);
                this.storageManager = storageManager;
                this.builtIns = builtIns;
                if (!moduleName.isSpecial()) {
                    throw (Throwable)new IllegalArgumentException("Module name must be special: " + moduleName);
                }
                ModuleDescriptorImpl moduleDescriptorImpl = this;
                map3 = capabilities;
                map2 = multiTargetPlatform;
                if (map2 == null) break block4;
                MultiTargetPlatform multiTargetPlatform2 = map2;
                Map<ModuleDescriptor.Capability<?>, Object> map4 = map3;
                ModuleDescriptorImpl moduleDescriptorImpl2 = moduleDescriptorImpl;
                MultiTargetPlatform it = multiTargetPlatform2;
                Map<ModuleDescriptor.Capability<MultiTargetPlatform>, MultiTargetPlatform> map5 = MapsKt.mapOf(TuplesKt.to(MultiTargetPlatform.CAPABILITY, it));
                moduleDescriptorImpl = moduleDescriptorImpl2;
                map3 = map4;
                map2 = map5;
                if (map2 != null) break block5;
            }
            map2 = MapsKt.emptyMap();
        }
        moduleDescriptorImpl.capabilities = MapsKt.plus(map3, map2);
        this.isValid = true;
        this.packages = this.storageManager.createMemoizedFunction((Function1)new Function1<FqName, LazyPackageViewDescriptorImpl>(this){
            final /* synthetic */ ModuleDescriptorImpl this$0;

            @NotNull
            public final LazyPackageViewDescriptorImpl invoke(@NotNull FqName fqName2) {
                Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
                return new LazyPackageViewDescriptorImpl(this.this$0, fqName2, ModuleDescriptorImpl.access$getStorageManager$p(this.this$0));
            }
            {
                this.this$0 = moduleDescriptorImpl;
                super(1);
            }
        });
        this.packageFragmentProviderForWholeModuleWithDependencies$delegate = LazyKt.lazy((Function0)new Function0<CompositePackageFragmentProvider>(this){
            final /* synthetic */ ModuleDescriptorImpl this$0;

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final CompositePackageFragmentProvider invoke() {
                Collection<PackageFragmentProvider> collection;
                void $receiver$iv$iv;
                ModuleDependencies $receiver$iv;
                ModuleDependencies moduleDependencies = $receiver$iv = ModuleDescriptorImpl.access$getDependencies$p(this.this$0);
                if (moduleDependencies == null) {
                    String string;
                    String string2 = string = "Dependencies of module " + ModuleDescriptorImpl.access$getId$p(this.this$0) + " were not set before querying module content";
                    throw (Throwable)((Object)new AssertionError((Object)string2));
                }
                ModuleDependencies moduleDependencies2 = moduleDependencies;
                List<ModuleDescriptorImpl> dependenciesDescriptors = moduleDependencies2.getAllDependencies();
                boolean $i$a$1$sure = dependenciesDescriptors.contains(this.this$0);
                if (_Assertions.ENABLED && !$i$a$1$sure) {
                    String string = "Module " + ModuleDescriptorImpl.access$getId$p(this.this$0) + " is not contained in his own dependencies, this is probably a misconfiguration";
                    throw (Throwable)((Object)new AssertionError((Object)string));
                }
                Iterable $receiver$iv2 = dependenciesDescriptors;
                for (T element$iv : $receiver$iv2) {
                    ModuleDescriptorImpl dependency = (ModuleDescriptorImpl)element$iv;
                    boolean bl = ModuleDescriptorImpl.access$isInitialized$p(dependency);
                    if (!_Assertions.ENABLED || bl) continue;
                    String string = "Dependency module " + ModuleDescriptorImpl.access$getId$p(dependency) + " was not initialized by the time contents of dependent module " + ModuleDescriptorImpl.access$getId$p(this.this$0) + " were queried";
                    throw (Throwable)((Object)new AssertionError((Object)string));
                }
                $receiver$iv2 = dependenciesDescriptors;
                Iterable $i$a$1$assert = $receiver$iv2;
                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv2, 10));
                for (T item$iv$iv : $receiver$iv$iv) {
                    PackageFragmentProvider packageFragmentProvider;
                    void it;
                    ModuleDescriptorImpl moduleDescriptorImpl = (ModuleDescriptorImpl)item$iv$iv;
                    collection = destination$iv$iv;
                    if (ModuleDescriptorImpl.access$getPackageFragmentProviderForModuleContent$p((ModuleDescriptorImpl)it) == null) {
                        Intrinsics.throwNpe();
                    }
                    collection.add(packageFragmentProvider);
                }
                collection = (List)destination$iv$iv;
                List list = collection;
                return new CompositePackageFragmentProvider(list);
            }
            {
                this.this$0 = moduleDescriptorImpl;
                super(0);
            }
        });
    }

    @JvmOverloads
    public /* synthetic */ ModuleDescriptorImpl(Name name, StorageManager storageManager, KotlinBuiltIns kotlinBuiltIns, MultiTargetPlatform multiTargetPlatform, Map map2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            multiTargetPlatform = null;
        }
        if ((n & 0x10) != 0) {
            map2 = MapsKt.emptyMap();
        }
        this(name, storageManager, kotlinBuiltIns, multiTargetPlatform, map2);
    }

    @JvmOverloads
    public ModuleDescriptorImpl(@NotNull Name moduleName, @NotNull StorageManager storageManager, @NotNull KotlinBuiltIns builtIns, @Nullable MultiTargetPlatform multiTargetPlatform) {
        this(moduleName, storageManager, builtIns, multiTargetPlatform, null, 16, null);
    }

    @Override
    @Nullable
    public DeclarationDescriptor getContainingDeclaration() {
        return ModuleDescriptor.DefaultImpls.getContainingDeclaration(this);
    }

    @Override
    public <R, D> R accept(@NotNull DeclarationDescriptorVisitor<R, D> visitor2, D data2) {
        Intrinsics.checkParameterIsNotNull(visitor2, "visitor");
        return ModuleDescriptor.DefaultImpls.accept(this, visitor2, data2);
    }

    @NotNull
    public static final /* synthetic */ StorageManager access$getStorageManager$p(ModuleDescriptorImpl $this) {
        return $this.storageManager;
    }

    @Nullable
    public static final /* synthetic */ ModuleDependencies access$getDependencies$p(ModuleDescriptorImpl $this) {
        return $this.dependencies;
    }

    @NotNull
    public static final /* synthetic */ String access$getId$p(ModuleDescriptorImpl $this) {
        return $this.getId();
    }

    public static final /* synthetic */ boolean access$isInitialized$p(ModuleDescriptorImpl $this) {
        return $this.isInitialized();
    }

    @Nullable
    public static final /* synthetic */ PackageFragmentProvider access$getPackageFragmentProviderForModuleContent$p(ModuleDescriptorImpl $this) {
        return $this.packageFragmentProviderForModuleContent;
    }
}

