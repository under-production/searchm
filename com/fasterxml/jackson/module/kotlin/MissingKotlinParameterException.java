/*
 * Decompiled with CFR 0.152.
 */
package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=1, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2={"Lcom/fasterxml/jackson/module/kotlin/MissingKotlinParameterException;", "Lcom/fasterxml/jackson/databind/JsonMappingException;", "parameter", "Lkotlin/reflect/KParameter;", "processor", "Ljava/io/Closeable;", "msg", "", "(Lkotlin/reflect/KParameter;Ljava/io/Closeable;Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "getParameter", "()Lkotlin/reflect/KParameter;", "getProcessor", "()Ljava/io/Closeable;", "jackson-module-kotlin"})
public final class MissingKotlinParameterException
extends JsonMappingException {
    @NotNull
    private final KParameter parameter;
    @Nullable
    private final Closeable processor;
    @NotNull
    private final String msg;

    @NotNull
    public final KParameter getParameter() {
        return this.parameter;
    }

    @Override
    @Nullable
    public final Closeable getProcessor() {
        return this.processor;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public MissingKotlinParameterException(@NotNull KParameter parameter, @Nullable Closeable processor, @NotNull String msg) {
        Intrinsics.checkParameterIsNotNull(parameter, "parameter");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        super(processor, msg);
        this.parameter = parameter;
        this.processor = processor;
        this.msg = msg;
    }

    public /* synthetic */ MissingKotlinParameterException(KParameter kParameter, Closeable closeable, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            closeable = null;
        }
        this(kParameter, closeable, string);
    }
}

