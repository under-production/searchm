/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import org.jetbrains.annotations.NotNull;

public abstract class DeclarationDescriptorImpl
extends AnnotatedImpl
implements DeclarationDescriptor {
    @NotNull
    private final Name name;

    public DeclarationDescriptorImpl(@NotNull Annotations annotations2, @NotNull Name name) {
        super(annotations2);
        this.name = name;
    }

    @Override
    @NotNull
    public Name getName() {
        return this.name;
    }

    @Override
    @NotNull
    public DeclarationDescriptor getOriginal() {
        return this;
    }

    public String toString() {
        return DeclarationDescriptorImpl.toString(this);
    }

    @NotNull
    public static String toString(@NotNull DeclarationDescriptor descriptor2) {
        try {
            return DescriptorRenderer.DEBUG_TEXT.render(descriptor2) + "[" + descriptor2.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(descriptor2)) + "]";
        }
        catch (Throwable e) {
            return descriptor2.getClass().getSimpleName() + " " + descriptor2.getName();
        }
    }
}

