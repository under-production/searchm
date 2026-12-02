/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.components.RuntimePackagePartProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryPackageSourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001,B\u001d\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\b2\u0006\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(H\u0016J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\b2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010*\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0018\u0012\u0014\u0012\u0012 \u000f*\b\u0018\u00010\u000eR\u00020\u00000\u000eR\u00020\u00000\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0018\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00038TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006-"}, d2={"Lkotlin/reflect/jvm/internal/KPackageImpl;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "jClass", "Ljava/lang/Class;", "usageModuleName", "", "(Ljava/lang/Class;Ljava/lang/String;)V", "constructorDescriptors", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "data", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Lkotlin/reflect/jvm/internal/KPackageImpl$Data;", "kotlin.jvm.PlatformType", "getJClass", "()Ljava/lang/Class;", "members", "Lkotlin/reflect/KCallable;", "getMembers", "methodOwner", "getMethodOwner", "scope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "getUsageModuleName", "()Ljava/lang/String;", "equals", "", "other", "", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getLocalProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "index", "", "getProperties", "hashCode", "toString", "Data", "kotlin-reflection"})
public final class KPackageImpl
extends KDeclarationContainerImpl {
    private final ReflectProperties.LazyVal<Data> data;
    @NotNull
    private final Class<?> jClass;
    @Nullable
    private final String usageModuleName;

    @Override
    @NotNull
    protected Class<?> getMethodOwner() {
        return this.data.invoke().getMethodOwner();
    }

    private final MemberScope getScope() {
        return this.data.invoke().getDescriptor().getMemberScope();
    }

    @Override
    @NotNull
    public Collection<KCallable<?>> getMembers() {
        return this.data.invoke().getMembers();
    }

    @Override
    @NotNull
    public Collection<ConstructorDescriptor> getConstructorDescriptors() {
        return CollectionsKt.emptyList();
    }

    @Override
    @NotNull
    public Collection<PropertyDescriptor> getProperties(@NotNull Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return this.getScope().getContributedVariables(name, NoLookupLocation.FROM_REFLECTION);
    }

    @Override
    @NotNull
    public Collection<FunctionDescriptor> getFunctions(@NotNull Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return this.getScope().getContributedFunctions(name, NoLookupLocation.FROM_REFLECTION);
    }

    @Override
    @Nullable
    public PropertyDescriptor getLocalProperty(int index) {
        PropertyDescriptor propertyDescriptor;
        Pair<JvmNameResolver, ProtoBuf.Package> pair = this.data.invoke().getMetadata();
        if (pair != null) {
            Pair<JvmNameResolver, ProtoBuf.Package> pair2;
            Pair<JvmNameResolver, ProtoBuf.Package> $nameResolver_packageProto = pair2 = pair;
            JvmNameResolver nameResolver = $nameResolver_packageProto.component1();
            ProtoBuf.Package packageProto = $nameResolver_packageProto.component2();
            ProtoBuf.Property proto = packageProto.getExtension(JvmProtoBuf.packageLocalVariable, index);
            Class<?> clazz = this.getJClass();
            MessageLite messageLite = proto;
            NameResolver nameResolver2 = nameResolver;
            ProtoBuf.TypeTable typeTable = packageProto.getTypeTable();
            Intrinsics.checkExpressionValueIsNotNull(typeTable, "packageProto.typeTable");
            propertyDescriptor = (PropertyDescriptor)UtilKt.deserializeToDescriptor(clazz, messageLite, nameResolver2, new TypeTable(typeTable), getLocalProperty.1.1.INSTANCE);
        } else {
            propertyDescriptor = null;
        }
        return propertyDescriptor;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof KPackageImpl && Intrinsics.areEqual(this.getJClass(), ((KPackageImpl)other).getJClass());
    }

    public int hashCode() {
        return this.getJClass().hashCode();
    }

    @NotNull
    public String toString() {
        String string;
        FqName fqName2 = ReflectClassUtilKt.getClassId(this.getJClass()).getPackageFqName();
        StringBuilder stringBuilder = new StringBuilder().append("package ");
        FqName fqName3 = fqName2;
        Intrinsics.checkExpressionValueIsNotNull(fqName3, "fqName");
        if (fqName3.isRoot()) {
            string = "<default>";
        } else {
            String string2 = fqName2.asString();
            string = string2;
            Intrinsics.checkExpressionValueIsNotNull(string2, "fqName.asString()");
        }
        return stringBuilder.append(string).toString();
    }

    @Override
    @NotNull
    public Class<?> getJClass() {
        return this.jClass;
    }

    public KPackageImpl(@NotNull Class<?> jClass, @Nullable String usageModuleName) {
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        this.jClass = jClass;
        this.usageModuleName = usageModuleName;
        this.data = ReflectProperties.lazy((Function0)new Function0<Data>(this){
            final /* synthetic */ KPackageImpl this$0;

            @NotNull
            public final Data invoke() {
                return this.this$0.new Data();
            }
            {
                this.this$0 = kPackageImpl;
                super(0);
            }
        });
    }

    public /* synthetic */ KPackageImpl(Class clazz, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = null;
        }
        this(clazz, string);
    }

    @NotNull
    public static final /* synthetic */ MemberScope access$getScope$p(KPackageImpl $this) {
        return $this.getScope();
    }

    @Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR%\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00108FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0012\u0010\u0013R)\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00168FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u001f\u0010 \u00a8\u0006\""}, d2={"Lkotlin/reflect/jvm/internal/KPackageImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "(Lkotlin/reflect/jvm/internal/KPackageImpl;)V", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PackageViewDescriptor;", "descriptor$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "kotlinClass", "Lkotlin/reflect/jvm/internal/components/ReflectKotlinClass;", "getKotlinClass", "()Lkotlin/reflect/jvm/internal/components/ReflectKotlinClass;", "kotlinClass$delegate", "members", "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "getMembers", "()Ljava/util/Collection;", "members$delegate", "metadata", "Lkotlin/Pair;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;", "Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;", "getMetadata", "()Lkotlin/Pair;", "metadata$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "methodOwner", "Ljava/lang/Class;", "getMethodOwner", "()Ljava/lang/Class;", "methodOwner$delegate", "kotlin-reflection"})
    private final class Data
    extends KDeclarationContainerImpl.Data {
        static final /* synthetic */ KProperty[] $$delegatedProperties;
        private final ReflectProperties.LazySoftVal kotlinClass$delegate = ReflectProperties.lazySoft((Function0)new Function0<ReflectKotlinClass>(this){
            final /* synthetic */ Data this$0;

            @Nullable
            public final ReflectKotlinClass invoke() {
                return ReflectKotlinClass.Factory.create(this.this$0.KPackageImpl.this.getJClass());
            }
            {
                this.this$0 = data2;
                super(0);
            }
        });
        @NotNull
        private final ReflectProperties.LazySoftVal descriptor$delegate = ReflectProperties.lazySoft((Function0)new Function0<PackageViewDescriptor>(this){
            final /* synthetic */ Data this$0;

            @NotNull
            public final PackageViewDescriptor invoke() {
                RuntimeModuleData runtimeModuleData;
                RuntimeModuleData $receiver = runtimeModuleData = this.this$0.getModuleData();
                Object object = Data.access$getKotlinClass$p(this.this$0);
                if (object != null && (object = UtilKt.getPackageModuleName((ReflectKotlinClass)object)) != null) {
                    Object object2 = object;
                    RuntimePackagePartProvider runtimePackagePartProvider = $receiver.getPackagePartProvider();
                    Object p1 = object2;
                    runtimePackagePartProvider.registerModule((String)p1);
                }
                ModuleDescriptor moduleDescriptor = $receiver.getModule();
                FqName fqName2 = ReflectClassUtilKt.getClassId(this.this$0.KPackageImpl.this.getJClass()).getPackageFqName();
                Intrinsics.checkExpressionValueIsNotNull(fqName2, "jClass.classId.packageFqName");
                return moduleDescriptor.getPackage(fqName2);
            }
            {
                this.this$0 = data2;
                super(0);
            }
        });
        @NotNull
        private final ReflectProperties.LazyVal methodOwner$delegate = ReflectProperties.lazy(new Function0<Class<?>>(this){
            final /* synthetic */ Data this$0;

            public final Class<?> invoke() {
                CharSequence charSequence;
                String facadeName;
                Object object = Data.access$getKotlinClass$p(this.this$0);
                String string = object != null && (object = ((ReflectKotlinClass)object).getClassHeader()) != null ? ((KotlinClassHeader)object).getMultifileClassName() : (facadeName = null);
                return facadeName != null && (charSequence = (CharSequence)facadeName).length() > 0 ? this.this$0.KPackageImpl.this.getJClass().getClassLoader().loadClass(StringsKt.replace$default(facadeName, '/', '.', false, 4, null)) : this.this$0.KPackageImpl.this.getJClass();
            }
            {
                this.this$0 = data2;
                super(0);
            }
        });
        @Nullable
        private final ReflectProperties.LazyVal metadata$delegate = ReflectProperties.lazy((Function0)new Function0<Pair<? extends JvmNameResolver, ? extends ProtoBuf.Package>>(this){
            final /* synthetic */ Data this$0;

            @Nullable
            public final Pair<JvmNameResolver, ProtoBuf.Package> invoke() {
                Pair<JvmNameResolver, ProtoBuf.Package> pair;
                Object object = Data.access$getKotlinClass$p(this.this$0);
                if (object != null && (object = ((ReflectKotlinClass)object).getClassHeader()) != null) {
                    Object object2;
                    Object header = object2 = object;
                    String[] data2 = ((KotlinClassHeader)header).getData();
                    String[] strings = ((KotlinClassHeader)header).getStrings();
                    pair = data2 != null && strings != null ? JvmProtoBufUtil.readPackageDataFrom(data2, strings) : null;
                } else {
                    pair = null;
                }
                return pair;
            }
            {
                this.this$0 = data2;
                super(0);
            }
        });
        @NotNull
        private final ReflectProperties.LazySoftVal members$delegate = ReflectProperties.lazySoft(new Function0<List<? extends KCallableImpl<?>>>(this){
            final /* synthetic */ Data this$0;

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final List<KCallableImpl<?>> invoke() {
                void var3_3;
                void $receiver$iv$iv;
                Iterable $receiver$iv;
                Iterable iterable = $receiver$iv = (Iterable)this.this$0.KPackageImpl.this.getMembers(KPackageImpl.access$getScope$p(this.this$0.KPackageImpl.this), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
                Collection destination$iv$iv = new ArrayList<E>();
                for (T element$iv$iv : $receiver$iv$iv) {
                    KotlinJvmBinaryPackageSourceElement source;
                    KCallableImpl member = (KCallableImpl)element$iv$iv;
                    CallableMemberDescriptor callableMemberDescriptor = member.getDescriptor();
                    if (callableMemberDescriptor == null) {
                        throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor");
                    }
                    DeserializedCallableMemberDescriptor callableDescriptor = (DeserializedCallableMemberDescriptor)callableMemberDescriptor;
                    DeclarationDescriptor declarationDescriptor = callableDescriptor.getContainingDeclaration();
                    if (declarationDescriptor == null) {
                        throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.PackageFragmentDescriptor");
                    }
                    PackageFragmentDescriptor packageFragment = (PackageFragmentDescriptor)declarationDescriptor;
                    PackageFragmentDescriptor packageFragmentDescriptor = packageFragment;
                    if (!(packageFragmentDescriptor instanceof LazyJavaPackageFragment)) {
                        packageFragmentDescriptor = null;
                    }
                    LazyJavaPackageFragment lazyJavaPackageFragment = (LazyJavaPackageFragment)packageFragmentDescriptor;
                    SourceElement sourceElement = lazyJavaPackageFragment != null ? lazyJavaPackageFragment.getSource() : null;
                    if (!(sourceElement instanceof KotlinJvmBinaryPackageSourceElement)) {
                        sourceElement = null;
                    }
                    KotlinJvmBinaryPackageSourceElement kotlinJvmBinaryPackageSourceElement = source = (KotlinJvmBinaryPackageSourceElement)sourceElement;
                    KotlinJvmBinaryClass kotlinJvmBinaryClass = kotlinJvmBinaryPackageSourceElement != null ? kotlinJvmBinaryPackageSourceElement.getContainingBinaryClass(callableDescriptor) : null;
                    if (!(kotlinJvmBinaryClass instanceof ReflectKotlinClass)) {
                        kotlinJvmBinaryClass = null;
                    }
                    ReflectKotlinClass reflectKotlinClass = (ReflectKotlinClass)kotlinJvmBinaryClass;
                    Class<Object> clazz = reflectKotlinClass != null ? reflectKotlinClass.getKlass() : null;
                    if (!Intrinsics.areEqual(clazz, this.this$0.KPackageImpl.this.getJClass())) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                return (List)var3_3;
            }
            {
                this.this$0 = data2;
                super(0);
            }
        });

        static {
            $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "kotlinClass", "getKotlinClass()Lkotlin/reflect/jvm/internal/components/ReflectKotlinClass;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PackageViewDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "methodOwner", "getMethodOwner()Ljava/lang/Class;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "metadata", "getMetadata()Lkotlin/Pair;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "members", "getMembers()Ljava/util/Collection;"))};
        }

        private final ReflectKotlinClass getKotlinClass() {
            return (ReflectKotlinClass)this.kotlinClass$delegate.getValue(this, $$delegatedProperties[0]);
        }

        @NotNull
        public final PackageViewDescriptor getDescriptor() {
            return (PackageViewDescriptor)this.descriptor$delegate.getValue(this, $$delegatedProperties[1]);
        }

        @NotNull
        public final Class<?> getMethodOwner() {
            return (Class)this.methodOwner$delegate.getValue(this, $$delegatedProperties[2]);
        }

        @Nullable
        public final Pair<JvmNameResolver, ProtoBuf.Package> getMetadata() {
            return (Pair)this.metadata$delegate.getValue(this, $$delegatedProperties[3]);
        }

        @NotNull
        public final Collection<KCallableImpl<?>> getMembers() {
            return (Collection)this.members$delegate.getValue(this, $$delegatedProperties[4]);
        }

        @Nullable
        public static final /* synthetic */ ReflectKotlinClass access$getKotlinClass$p(Data $this) {
            return $this.getKotlinClass();
        }
    }
}

