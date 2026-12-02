/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JvmPackageScope;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment$WhenMappings;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryPackageSourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LazyJavaPackageFragment
extends PackageFragmentDescriptorImpl {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final LazyJavaResolverContext c;
    @NotNull
    private final NotNullLazyValue binaryClasses$delegate;
    private final JvmPackageScope scope;
    private final NotNullLazyValue<List<FqName>> subPackages;
    @NotNull
    private final Annotations annotations;
    private final NotNullLazyValue partToFacade$delegate;
    private final JavaPackage jPackage;

    static {
        $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};
    }

    @NotNull
    public final Map<String, KotlinJvmBinaryClass> getBinaryClasses$descriptors_jvm() {
        return (Map)StorageKt.getValue(this.binaryClasses$delegate, (Object)this, $$delegatedProperties[0]);
    }

    @Override
    @NotNull
    public Annotations getAnnotations() {
        return this.annotations;
    }

    @NotNull
    public final List<FqName> getSubPackageFqNames$descriptors_jvm() {
        return (List)this.subPackages.invoke();
    }

    @Nullable
    public final ClassDescriptor findClassifierByJavaClass$descriptors_jvm(@NotNull JavaClass jClass) {
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        return this.scope.getJavaScope$descriptors_jvm().findClassifierByJavaClass$descriptors_jvm(jClass);
    }

    @Override
    @NotNull
    public JvmPackageScope getMemberScope() {
        return this.scope;
    }

    @Override
    @NotNull
    public String toString() {
        return "Lazy Java package fragment: " + this.getFqName();
    }

    @Override
    @NotNull
    public SourceElement getSource() {
        return new KotlinJvmBinaryPackageSourceElement(this);
    }

    public LazyJavaPackageFragment(@NotNull LazyJavaResolverContext outerContext, @NotNull JavaPackage jPackage) {
        Intrinsics.checkParameterIsNotNull(outerContext, "outerContext");
        Intrinsics.checkParameterIsNotNull(jPackage, "jPackage");
        super(outerContext.getModule(), jPackage.getFqName());
        this.jPackage = jPackage;
        this.c = ContextKt.childForClassOrPackage$default(outerContext, this, null, 0, 6, null);
        this.binaryClasses$delegate = this.c.getStorageManager().createLazyValue((Function0)new Function0<Map<String, ? extends KotlinJvmBinaryClass>>(this){
            final /* synthetic */ LazyJavaPackageFragment this$0;

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final Map<String, KotlinJvmBinaryClass> invoke() {
                void var3_3;
                void $receiver$iv$iv;
                Iterable $receiver$iv;
                PackagePartProvider packagePartProvider = LazyJavaPackageFragment.access$getC$p(this.this$0).getComponents().getPackageMapper();
                String string = this.this$0.getFqName().asString();
                Intrinsics.checkExpressionValueIsNotNull(string, "fqName.asString()");
                Iterable iterable = $receiver$iv = (Iterable)packagePartProvider.findPackageParts(string);
                Collection destination$iv$iv = new ArrayList<E>();
                void $receiver$iv$iv$iv = $receiver$iv$iv;
                Iterator<T> iterator2 = $receiver$iv$iv$iv.iterator();
                while (iterator2.hasNext()) {
                    Pair<String, KotlinJvmBinaryClass> pair;
                    Pair<String, KotlinJvmBinaryClass> pair2;
                    T element$iv$iv$iv;
                    T element$iv$iv = element$iv$iv$iv = iterator2.next();
                    String partName = (String)element$iv$iv;
                    JvmClassName jvmClassName = JvmClassName.byInternalName(partName);
                    Intrinsics.checkExpressionValueIsNotNull(jvmClassName, "JvmClassName.byInternalName(partName)");
                    ClassId classId = ClassId.topLevel(jvmClassName.getFqNameForTopLevelClassMaybeWithDollars());
                    KotlinClassFinder kotlinClassFinder = LazyJavaPackageFragment.access$getC$p(this.this$0).getComponents().getKotlinClassFinder();
                    ClassId classId2 = classId;
                    Intrinsics.checkExpressionValueIsNotNull(classId2, "classId");
                    if (kotlinClassFinder.findKotlinClass(classId2) != null) {
                        KotlinJvmBinaryClass kotlinJvmBinaryClass;
                        KotlinJvmBinaryClass it = kotlinJvmBinaryClass;
                        pair2 = TuplesKt.to(partName, it);
                    } else {
                        pair2 = null;
                    }
                    if (pair2 == null) continue;
                    Pair<String, KotlinJvmBinaryClass> it$iv$iv = pair = pair2;
                    destination$iv$iv.add(it$iv$iv);
                }
                return MapsKt.toMap((List)var3_3);
            }
            {
                this.this$0 = lazyJavaPackageFragment;
                super(0);
            }
        });
        this.scope = new JvmPackageScope(this.c, this.jPackage, this);
        Function0 function0 = new Function0<List<? extends FqName>>(this){
            final /* synthetic */ LazyJavaPackageFragment this$0;

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final List<FqName> invoke() {
                void var3_3;
                void $receiver$iv$iv;
                Iterable $receiver$iv;
                Iterable iterable = $receiver$iv = (Iterable)LazyJavaPackageFragment.access$getJPackage$p(this.this$0).getSubPackages();
                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                Iterator<T> iterator2 = $receiver$iv$iv.iterator();
                while (iterator2.hasNext()) {
                    void receiver;
                    T item$iv$iv;
                    T t = item$iv$iv = iterator2.next();
                    Collection collection = destination$iv$iv;
                    FqName fqName2 = ((JavaPackage)receiver).getFqName();
                    collection.add(fqName2);
                }
                return (List)var3_3;
            }
            {
                this.this$0 = lazyJavaPackageFragment;
                super(0);
            }
        };
        StorageManager storageManager = this.c.getStorageManager();
        LazyJavaPackageFragment lazyJavaPackageFragment = this;
        List list = CollectionsKt.emptyList();
        lazyJavaPackageFragment.subPackages = storageManager.createRecursionTolerantLazyValue(function0, list);
        this.annotations = this.c.getComponents().getAnnotationTypeQualifierResolver().getDisabled() ? Annotations.Companion.getEMPTY() : LazyJavaAnnotationsKt.resolveAnnotations(this.c, this.jPackage);
        this.partToFacade$delegate = this.c.getStorageManager().createLazyValue((Function0)new Function0<HashMap<JvmClassName, JvmClassName>>(this){
            final /* synthetic */ LazyJavaPackageFragment this$0;

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final HashMap<JvmClassName, JvmClassName> invoke() {
                void var1_1;
                HashMap<K, V> result = new HashMap<K, V>();
                Map<String, KotlinJvmBinaryClass> map2 = this.this$0.getBinaryClasses$descriptors_jvm();
                Iterator<Map.Entry<String, KotlinJvmBinaryClass>> iterator2 = map2.entrySet().iterator();
                while (iterator2.hasNext()) {
                    Map.Entry<String, KotlinJvmBinaryClass> entry;
                    Map.Entry<String, KotlinJvmBinaryClass> entry2 = entry = iterator2.next();
                    String partInternalName = entry2.getKey();
                    entry2 = entry;
                    KotlinJvmBinaryClass kotlinClass2 = entry2.getValue();
                    JvmClassName partName = JvmClassName.byInternalName(partInternalName);
                    KotlinClassHeader header = kotlinClass2.getClassHeader();
                    switch (LazyJavaPackageFragment$WhenMappings.$EnumSwitchMapping$0[header.getKind().ordinal()]) {
                        case 1: {
                            JvmClassName jvmClassName;
                            JvmClassName jvmClassName2;
                            Map map3 = result;
                            Intrinsics.checkExpressionValueIsNotNull(partName, "partName");
                            String string = header.getMultifileClassName();
                            if (string == null) {
                                break;
                            }
                            Intrinsics.checkExpressionValueIsNotNull(JvmClassName.byInternalName(string), "JvmClassName.byInternalN\u2026: continue@kotlinClasses)");
                            map3.put(jvmClassName2, jvmClassName);
                            break;
                        }
                        case 2: {
                            JvmClassName jvmClassName2;
                            Map map3 = result;
                            Intrinsics.checkExpressionValueIsNotNull(partName, "partName");
                            JvmClassName jvmClassName = partName;
                            map3.put(jvmClassName2, jvmClassName);
                        }
                    }
                }
                return var1_1;
            }
            {
                this.this$0 = lazyJavaPackageFragment;
                super(0);
            }
        });
    }

    @NotNull
    public static final /* synthetic */ LazyJavaResolverContext access$getC$p(LazyJavaPackageFragment $this) {
        return $this.c;
    }

    @NotNull
    public static final /* synthetic */ JavaPackage access$getJPackage$p(LazyJavaPackageFragment $this) {
        return $this.jPackage;
    }
}

