/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.AbstractReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TransientReceiver
extends AbstractReceiverValue {
    public TransientReceiver(@NotNull KotlinType type2) {
        this(type2, null);
    }

    private TransientReceiver(@NotNull KotlinType type2, @Nullable ReceiverValue original) {
        super(type2, original);
    }

    public String toString() {
        return "{Transient} : " + this.getType();
    }
}

