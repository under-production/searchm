/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BuiltInFictitiousFunctionClassFactory
implements ClassDescriptorFactory {
    private final StorageManager storageManager;
    private final ModuleDescriptor module;
    public static final Companion Companion = new Companion(null);

    @Override
    public boolean shouldCreateClass(@NotNull FqName packageFqName, @NotNull Name name) {
        String string;
        Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
        Intrinsics.checkParameterIsNotNull(name, "name");
        String string2 = string = name.asString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "string");
        return (StringsKt.startsWith$default(string2, "Function", false, 2, null) || StringsKt.startsWith$default(string, "KFunction", false, 2, null)) && BuiltInFictitiousFunctionClassFactory.Companion.parseClassName(string, packageFqName) != null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @Nullable
    public ClassDescriptor createClass(@NotNull ClassId classId) {
        void $receiver$iv$iv;
        Iterable $receiver$iv;
        void kind;
        FqName packageFqName;
        String className;
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        if (classId.isLocal() || classId.isNestedClass()) {
            return null;
        }
        String string = className = classId.getRelativeClassName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "className");
        if (!StringsKt.contains$default((CharSequence)string, "Function", false, 2, null)) {
            return null;
        }
        FqName fqName2 = packageFqName = classId.getPackageFqName();
        Intrinsics.checkExpressionValueIsNotNull(fqName2, "packageFqName");
        KindWithArity kindWithArity = BuiltInFictitiousFunctionClassFactory.Companion.parseClassName(className, fqName2);
        if (kindWithArity == null) {
            return null;
        }
        KindWithArity kindWithArity2 = kindWithArity;
        FunctionClassDescriptor.Kind kind2 = kindWithArity2.component1();
        int arity = kindWithArity2.component2();
        if (kind == FunctionClassDescriptor.Kind.SuspendFunction) {
            return null;
        }
        Iterable iterable = $receiver$iv = (Iterable)this.module.getPackage(packageFqName).getFragments();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $receiver$iv$iv) {
            if (!(element$iv$iv instanceof BuiltInsPackageFragment)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        BuiltInsPackageFragment containingPackageFragment = (BuiltInsPackageFragment)CollectionsKt.first((List)destination$iv$iv);
        return new FunctionClassDescriptor(this.storageManager, containingPackageFragment, (FunctionClassDescriptor.Kind)kind, arity);
    }

    @Override
    @NotNull
    public Collection<ClassDescriptor> getAllContributedClassesIfPossible(@NotNull FqName packageFqName) {
        Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
        return SetsKt.emptySet();
    }

    public BuiltInFictitiousFunctionClassFactory(@NotNull StorageManager storageManager, @NotNull ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(module, "module");
        this.storageManager = storageManager;
        this.module = module;
    }

    private static final class KindWithArity {
        @NotNull
        private final FunctionClassDescriptor.Kind kind;
        private final int arity;

        @NotNull
        public final FunctionClassDescriptor.Kind getKind() {
            return this.kind;
        }

        public KindWithArity(@NotNull FunctionClassDescriptor.Kind kind, int arity) {
            Intrinsics.checkParameterIsNotNull((Object)kind, "kind");
            this.kind = kind;
            this.arity = arity;
        }

        @NotNull
        public final FunctionClassDescriptor.Kind component1() {
            return this.kind;
        }

        public final int component2() {
            return this.arity;
        }

        public String toString() {
            return "KindWithArity(kind=" + (Object)((Object)this.kind) + ", arity=" + this.arity + ")";
        }

        public int hashCode() {
            FunctionClassDescriptor.Kind kind = this.kind;
            return (kind != null ? ((Object)((Object)kind)).hashCode() : 0) * 31 + this.arity;
        }

        public boolean equals(Object object) {
            block3: {
                block2: {
                    if (this == object) break block2;
                    if (!(object instanceof KindWithArity)) break block3;
                    KindWithArity kindWithArity = (KindWithArity)object;
                    if (!Intrinsics.areEqual((Object)this.kind, (Object)kindWithArity.kind) || !(this.arity == kindWithArity.arity)) break block3;
                }
                return true;
            }
            return false;
        }
    }

    public static final class Companion {
        private final KindWithArity parseClassName(String className, FqName packageFqName) {
            FunctionClassDescriptor.Kind kind = FunctionClassDescriptor.Kind.Companion.byClassNamePrefix(packageFqName, className);
            if (kind == null) {
                return null;
            }
            FunctionClassDescriptor.Kind kind2 = kind;
            String prefix = kind2.getClassNamePrefix();
            String string = className;
            int n = prefix.length();
            Companion companion = this;
            String string2 = string;
            if (string2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String string3 = string2.substring(n);
            Intrinsics.checkExpressionValueIsNotNull(string3, "(this as java.lang.String).substring(startIndex)");
            String string4 = string3;
            Integer n2 = companion.toInt(string4);
            if (n2 == null) {
                return null;
            }
            int arity = n2;
            return new KindWithArity(kind2, arity);
        }

        @JvmStatic
        @Nullable
        public final FunctionClassDescriptor.Kind getFunctionalClassKind(@NotNull String className, @NotNull FqName packageFqName) {
            Intrinsics.checkParameterIsNotNull(className, "className");
            Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
            KindWithArity kindWithArity = this.parseClassName(className, packageFqName);
            return kindWithArity != null ? kindWithArity.getKind() : null;
        }

        private final Integer toInt(String s) {
            CharSequence charSequence = s;
            if (charSequence.length() == 0) {
                return null;
            }
            int result = 0;
            String string = s;
            int n = string.length();
            for (int i = 0; i < n; ++i) {
                char c = string.charAt(i);
                int d = c - 48;
                int n2 = d;
                if (0 > n2 || 9 < n2) {
                    return null;
                }
                result = result * 10 + d;
            }
            return result;
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

