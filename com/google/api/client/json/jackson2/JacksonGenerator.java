/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.json.jackson2;

import com.google.api.client.json.JsonGenerator;
import com.google.api.client.json.jackson2.JacksonFactory;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

final class JacksonGenerator
extends JsonGenerator {
    private final com.fasterxml.jackson.core.JsonGenerator generator;
    private final JacksonFactory factory;

    @Override
    public JacksonFactory getFactory() {
        return this.factory;
    }

    JacksonGenerator(JacksonFactory factory, com.fasterxml.jackson.core.JsonGenerator generator) {
        this.factory = factory;
        this.generator = generator;
    }

    @Override
    public void flush() throws IOException {
        this.generator.flush();
    }

    @Override
    public void close() throws IOException {
        this.generator.close();
    }

    @Override
    public void writeBoolean(boolean state) throws IOException {
        this.generator.writeBoolean(state);
    }

    @Override
    public void writeEndArray() throws IOException {
        this.generator.writeEndArray();
    }

    @Override
    public void writeEndObject() throws IOException {
        this.generator.writeEndObject();
    }

    @Override
    public void writeFieldName(String name) throws IOException {
        this.generator.writeFieldName(name);
    }

    @Override
    public void writeNull() throws IOException {
        this.generator.writeNull();
    }

    @Override
    public void writeNumber(int v) throws IOException {
        this.generator.writeNumber(v);
    }

    @Override
    public void writeNumber(long v) throws IOException {
        this.generator.writeNumber(v);
    }

    @Override
    public void writeNumber(BigInteger v) throws IOException {
        this.generator.writeNumber(v);
    }

    @Override
    public void writeNumber(double v) throws IOException {
        this.generator.writeNumber(v);
    }

    @Override
    public void writeNumber(float v) throws IOException {
        this.generator.writeNumber(v);
    }

    @Override
    public void writeNumber(BigDecimal v) throws IOException {
        this.generator.writeNumber(v);
    }

    @Override
    public void writeNumber(String encodedValue) throws IOException {
        this.generator.writeNumber(encodedValue);
    }

    @Override
    public void writeStartArray() throws IOException {
        this.generator.writeStartArray();
    }

    @Override
    public void writeStartObject() throws IOException {
        this.generator.writeStartObject();
    }

    @Override
    public void writeString(String value) throws IOException {
        this.generator.writeString(value);
    }

    @Override
    public void enablePrettyPrint() throws IOException {
        this.generator.useDefaultPrettyPrinter();
    }
}

