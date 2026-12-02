/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragment;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoBasedClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class DeserializedPackageFragmentImpl
extends DeserializedPackageFragment {
    @NotNull
    private final NameResolverImpl nameResolver;
    @NotNull
    private final ProtoBasedClassDataFinder classDataFinder;
    @NotNull
    private final ProtoBuf.PackageFragment proto;
    private final DeserializedContainerSource containerSource;

    @Override
    @NotNull
    public ProtoBasedClassDataFinder getClassDataFinder() {
        return this.classDataFinder;
    }

    @Override
    @NotNull
    protected DeserializedPackageMemberScope computeMemberScope() {
        PackageFragmentDescriptor packageFragmentDescriptor = this;
        ProtoBuf.Package package_ = this.proto.getPackage();
        Intrinsics.checkExpressionValueIsNotNull(package_, "proto.`package`");
        return new DeserializedPackageMemberScope(packageFragmentDescriptor, package_, this.nameResolver, this.containerSource, this.getComponents(), (Function0<? extends Collection<Name>>)new Function0<List<? extends Name>>(this){
            final /* synthetic */ DeserializedPackageFragmentImpl this$0;

            /*
             * WARNING - void declaration
             */
            @NotNull
            public final List<Name> invoke() {
                void var3_3;
                ClassId classId;
                Iterable $receiver$iv$iv;
                Iterable $receiver$iv;
                Iterable iterable = $receiver$iv = (Iterable)this.this$0.getClassDataFinder().getAllClassIds$deserialization();
                Collection destination$iv$iv = new ArrayList<E>();
                for (T element$iv$iv : $receiver$iv$iv) {
                    classId = (ClassId)element$iv$iv;
                    if (!(!classId.isNestedClass() && !ClassDeserializer.Companion.getBLACK_LIST().contains(classId))) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $receiver$iv = (List)destination$iv$iv;
                $receiver$iv$iv = $receiver$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($receiver$iv, 10));
                for (T item$iv$iv : $receiver$iv$iv) {
                    void it;
                    classId = (ClassId)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    Name name = it.getShortClassName();
                    collection.add(name);
                }
                return (List)var3_3;
            }
            {
                this.this$0 = deserializedPackageFragmentImpl;
                super(0);
            }
        });
    }

    public DeserializedPackageFragmentImpl(@NotNull FqName fqName2, @NotNull StorageManager storageManager, @NotNull ModuleDescriptor module, @NotNull ProtoBuf.PackageFragment proto, @Nullable DeserializedContainerSource containerSource) {
        Intrinsics.checkParameterIsNotNull(fqName2, "fqName");
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        super(fqName2, storageManager, module);
        this.proto = proto;
        this.containerSource = containerSource;
        ProtoBuf.StringTable stringTable = this.proto.getStrings();
        Intrinsics.checkExpressionValueIsNotNull(stringTable, "proto.strings");
        ProtoBuf.QualifiedNameTable qualifiedNameTable = this.proto.getQualifiedNames();
        Intrinsics.checkExpressionValueIsNotNull(qualifiedNameTable, "proto.qualifiedNames");
        this.nameResolver = new NameResolverImpl(stringTable, qualifiedNameTable);
        this.classDataFinder = new ProtoBasedClassDataFinder(this.proto, this.nameResolver, (Function1<? super ClassId, ? extends SourceElement>)new Function1<ClassId, SourceElement>(this){
            final /* synthetic */ DeserializedPackageFragmentImpl this$0;

            @NotNull
            public final SourceElement invoke(@NotNull ClassId it) {
                SourceElement sourceElement;
                Intrinsics.checkParameterIsNotNull(it, "it");
                DeserializedContainerSource deserializedContainerSource = DeserializedPackageFragmentImpl.access$getContainerSource$p(this.this$0);
                if (deserializedContainerSource != null) {
                    sourceElement = deserializedContainerSource;
                } else {
                    SourceElement sourceElement2 = SourceElement.NO_SOURCE;
                    sourceElement = sourceElement2;
                    Intrinsics.checkExpressionValueIsNotNull(sourceElement2, "SourceElement.NO_SOURCE");
                }
                return sourceElement;
            }
            {
                this.this$0 = deserializedPackageFragmentImpl;
                super(1);
            }
        });
    }

    @Nullable
    public static final /* synthetic */ DeserializedContainerSource access$getContainerSource$p(DeserializedPackageFragmentImpl $this) {
        return $this.containerSource;
    }
}

