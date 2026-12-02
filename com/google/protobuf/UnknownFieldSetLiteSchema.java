/*
 * Decompiled with CFR 0.152.
 */
package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.CheckReturnValue;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Reader;
import com.google.protobuf.UnknownFieldSchema;
import com.google.protobuf.UnknownFieldSetLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import java.io.IOException;

@CheckReturnValue
class UnknownFieldSetLiteSchema
extends UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> {
    UnknownFieldSetLiteSchema() {
    }

    @Override
    boolean shouldDiscardUnknownFields(Reader reader) {
        return false;
    }

    @Override
    UnknownFieldSetLite newBuilder() {
        return UnknownFieldSetLite.newInstance();
    }

    @Override
    void addVarint(UnknownFieldSetLite fields2, int number, long value) {
        fields2.storeField(WireFormat.makeTag(number, 0), value);
    }

    @Override
    void addFixed32(UnknownFieldSetLite fields2, int number, int value) {
        fields2.storeField(WireFormat.makeTag(number, 5), value);
    }

    @Override
    void addFixed64(UnknownFieldSetLite fields2, int number, long value) {
        fields2.storeField(WireFormat.makeTag(number, 1), value);
    }

    @Override
    void addLengthDelimited(UnknownFieldSetLite fields2, int number, ByteString value) {
        fields2.storeField(WireFormat.makeTag(number, 2), value);
    }

    @Override
    void addGroup(UnknownFieldSetLite fields2, int number, UnknownFieldSetLite subFieldSet) {
        fields2.storeField(WireFormat.makeTag(number, 3), subFieldSet);
    }

    @Override
    UnknownFieldSetLite toImmutable(UnknownFieldSetLite fields2) {
        fields2.makeImmutable();
        return fields2;
    }

    @Override
    void setToMessage(Object message, UnknownFieldSetLite fields2) {
        ((GeneratedMessageLite)message).unknownFields = fields2;
    }

    @Override
    UnknownFieldSetLite getFromMessage(Object message) {
        return ((GeneratedMessageLite)message).unknownFields;
    }

    @Override
    UnknownFieldSetLite getBuilderFromMessage(Object message) {
        UnknownFieldSetLite unknownFields = this.getFromMessage(message);
        if (unknownFields == UnknownFieldSetLite.getDefaultInstance()) {
            unknownFields = UnknownFieldSetLite.newInstance();
            this.setToMessage(message, unknownFields);
        }
        return unknownFields;
    }

    @Override
    void setBuilderToMessage(Object message, UnknownFieldSetLite fields2) {
        this.setToMessage(message, fields2);
    }

    @Override
    void makeImmutable(Object message) {
        this.getFromMessage(message).makeImmutable();
    }

    @Override
    void writeTo(UnknownFieldSetLite fields2, Writer writer) throws IOException {
        fields2.writeTo(writer);
    }

    @Override
    void writeAsMessageSetTo(UnknownFieldSetLite fields2, Writer writer) throws IOException {
        fields2.writeAsMessageSetTo(writer);
    }

    @Override
    UnknownFieldSetLite merge(UnknownFieldSetLite target, UnknownFieldSetLite source) {
        if (UnknownFieldSetLite.getDefaultInstance().equals(source)) {
            return target;
        }
        if (UnknownFieldSetLite.getDefaultInstance().equals(target)) {
            return UnknownFieldSetLite.mutableCopyOf(target, source);
        }
        return target.mergeFrom(source);
    }

    @Override
    int getSerializedSize(UnknownFieldSetLite unknowns) {
        return unknowns.getSerializedSize();
    }

    @Override
    int getSerializedSizeAsMessageSet(UnknownFieldSetLite unknowns) {
        return unknowns.getSerializedSizeAsMessageSet();
    }
}

