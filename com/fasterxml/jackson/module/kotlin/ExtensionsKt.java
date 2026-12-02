/*
 * Decompiled with CFR 0.152.
 */
package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 10}, bv={1, 0, 2}, k=2, d1={"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001H\u0086\b\u001a\"\u0010\u0005\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\b\u00a2\u0006\u0002\u0010\b\u001a\"\u0010\t\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0086\b\u00a2\u0006\u0002\u0010\f\u001a\"\u0010\t\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0086\b\u00a2\u0006\u0002\u0010\u000f\u001a\"\u0010\t\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u0010H\u0086\b\u00a2\u0006\u0002\u0010\u0011\u001a\"\u0010\t\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u0012H\u0086\b\u00a2\u0006\u0002\u0010\u0013\u001a\"\u0010\t\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u0014H\u0086\b\u00a2\u0006\u0002\u0010\u0015\u001a\"\u0010\t\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u0016H\u0086\b\u00a2\u0006\u0002\u0010\u0017\u001a\"\u0010\t\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0019H\u0086\b\u00a2\u0006\u0002\u0010\u001a\u001a\"\u0010\u001b\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u001c2\u0006\u0010\n\u001a\u00020\u000bH\u0086\b\u00a2\u0006\u0002\u0010\u001d\u001a#\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00040\u001f\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0086\b\u001a#\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00040!\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u001c2\u0006\u0010\n\u001a\u00020\u000bH\u0086\b\u001a\n\u0010\"\u001a\u00020\u0001*\u00020\u0001\u001a\"\u0010#\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\u0006\u0010$\u001a\u00020%H\u0086\b\u00a2\u0006\u0002\u0010&\u001a\"\u0010#\u001a\u0002H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u00020\u001c2\u0006\u0010$\u001a\u00020%H\u0086\b\u00a2\u0006\u0002\u0010'\u001a&\u0010(\u001a\n **\u0004\u0018\u00010)0)*\u00020)2\b\u0010+\u001a\u0004\u0018\u00010\u00072\u0006\u0010,\u001a\u00020-H\u0000\u001a&\u0010(\u001a\n **\u0004\u0018\u00010)0)*\u00020)2\b\u0010+\u001a\u0004\u0018\u00010\u00072\u0006\u0010.\u001a\u00020\u0019H\u0000\u00a8\u0006/"}, d2={"jacksonObjectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "jacksonTypeRef", "Lcom/fasterxml/jackson/core/type/TypeReference;", "T", "convertValue", "from", "", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/Object;)Ljava/lang/Object;", "readValue", "jp", "Lcom/fasterxml/jackson/core/JsonParser;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object;", "src", "Ljava/io/File;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/File;)Ljava/lang/Object;", "Ljava/io/InputStream;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/InputStream;)Ljava/lang/Object;", "Ljava/io/Reader;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/io/Reader;)Ljava/lang/Object;", "Ljava/net/URL;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/net/URL;)Ljava/lang/Object;", "", "(Lcom/fasterxml/jackson/databind/ObjectMapper;[B)Ljava/lang/Object;", "content", "", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/String;)Ljava/lang/Object;", "readValueTyped", "Lcom/fasterxml/jackson/databind/ObjectReader;", "(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object;", "readValues", "Lcom/fasterxml/jackson/databind/MappingIterator;", "readValuesTyped", "", "registerKotlinModule", "treeToValue", "n", "Lcom/fasterxml/jackson/core/TreeNode;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/core/TreeNode;)Ljava/lang/Object;", "(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/TreeNode;)Ljava/lang/Object;", "wrapWithPath", "Lcom/fasterxml/jackson/databind/JsonMappingException;", "kotlin.jvm.PlatformType", "refFrom", "index", "", "refFieldName", "jackson-module-kotlin"})
public final class ExtensionsKt {
    @NotNull
    public static final ObjectMapper jacksonObjectMapper() {
        return ExtensionsKt.registerKotlinModule(new ObjectMapper());
    }

    @NotNull
    public static final ObjectMapper registerKotlinModule(@NotNull ObjectMapper $receiver) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        ObjectMapper objectMapper = $receiver.registerModule(new KotlinModule(0, false, false, 7, null));
        Intrinsics.checkExpressionValueIsNotNull(objectMapper, "this.registerModule(KotlinModule())");
        return objectMapper;
    }

    private static final <T> TypeReference<T> jacksonTypeRef() {
        Intrinsics.needClassReification();
        return new TypeReference<T>(){};
    }

    private static final <T> T readValue(@NotNull ObjectMapper $receiver, JsonParser jp) {
        JsonParser jsonParser = jp;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectMapper.readValue(jsonParser, typeReference);
    }

    private static final <T> MappingIterator<T> readValues(@NotNull ObjectMapper $receiver, JsonParser jp) {
        JsonParser jsonParser = jp;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        Iterator iterator2 = objectMapper.readValues(jsonParser, typeReference);
        Intrinsics.checkExpressionValueIsNotNull(iterator2, "readValues(jp, jacksonTypeRef<T>())");
        return iterator2;
    }

    private static final <T> T readValue(@NotNull ObjectMapper $receiver, File src) {
        File file = src;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectMapper.readValue(file, typeReference);
    }

    private static final <T> T readValue(@NotNull ObjectMapper $receiver, URL src) {
        URL uRL = src;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectMapper.readValue(uRL, typeReference);
    }

    private static final <T> T readValue(@NotNull ObjectMapper $receiver, String content) {
        String string = content;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectMapper.readValue(string, typeReference);
    }

    private static final <T> T readValue(@NotNull ObjectMapper $receiver, Reader src) {
        Reader reader = src;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectMapper.readValue(reader, typeReference);
    }

    private static final <T> T readValue(@NotNull ObjectMapper $receiver, InputStream src) {
        InputStream inputStream = src;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectMapper.readValue(inputStream, typeReference);
    }

    private static final <T> T readValue(@NotNull ObjectMapper $receiver, byte[] src) {
        byte[] byArray = src;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectMapper.readValue(byArray, typeReference);
    }

    private static final <T> T treeToValue(@NotNull ObjectMapper $receiver, TreeNode n) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T)$receiver.treeToValue(n, Object.class);
    }

    private static final <T> T convertValue(@NotNull ObjectMapper $receiver, Object from) {
        Object object = from;
        ObjectMapper objectMapper = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectMapper.convertValue(object, typeReference);
    }

    private static final <T> T readValueTyped(@NotNull ObjectReader $receiver, JsonParser jp) {
        JsonParser jsonParser = jp;
        ObjectReader objectReader = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        return objectReader.readValue(jsonParser, typeReference);
    }

    private static final <T> Iterator<T> readValuesTyped(@NotNull ObjectReader $receiver, JsonParser jp) {
        JsonParser jsonParser = jp;
        ObjectReader objectReader = $receiver;
        Intrinsics.needClassReification();
        TypeReference typeReference = new TypeReference<T>(){};
        Iterator iterator2 = objectReader.readValues(jsonParser, typeReference);
        Intrinsics.checkExpressionValueIsNotNull(iterator2, "readValues(jp, jacksonTypeRef<T>())");
        return iterator2;
    }

    private static final <T> T treeToValue(@NotNull ObjectReader $receiver, TreeNode n) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T)$receiver.treeToValue(n, Object.class);
    }

    public static final JsonMappingException wrapWithPath(@NotNull JsonMappingException $receiver, @Nullable Object refFrom, @NotNull String refFieldName) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull(refFieldName, "refFieldName");
        return JsonMappingException.wrapWithPath((Throwable)$receiver, refFrom, refFieldName);
    }

    public static final JsonMappingException wrapWithPath(@NotNull JsonMappingException $receiver, @Nullable Object refFrom, int index) {
        Intrinsics.checkParameterIsNotNull($receiver, "$receiver");
        return JsonMappingException.wrapWithPath((Throwable)$receiver, refFrom, index);
    }
}

