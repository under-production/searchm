/*
 * Decompiled with CFR 0.152.
 */
package net.hbr.mercariproto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.TimestampProto;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Items {
    private static final Descriptors.Descriptor internal_static_mercari_ItemContext_ItemContext_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_mercari_ItemContext_ItemContext_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_mercari_ItemContext_SearchEntitiesResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_mercari_ItemContext_SearchEntitiesResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_mercari_ItemContext_Meta_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_mercari_ItemContext_Meta_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private Items() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite registry) {
    }

    public static void registerAllExtensions(ExtensionRegistry registry) {
        Items.registerAllExtensions((ExtensionRegistryLite)registry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] descriptorData = new String[]{"\n\u000bitems.proto\u0012\u0013mercari.ItemContext\u001a\u001fgoogle/protobuf/timestamp.proto\"\u00d1\u0002\n\u000bItemContext\u0012\n\n\u0002id\u0018\u0001 \u0001(\t\u0012\u0011\n\tseller_id\u0018\u0002 \u0001(\t\u0012\u0010\n\bbuyer_id\u0018\u0003 \u0001(\t\u0012\u000e\n\u0006status\u0018\u0004 \u0001(\u0005\u0012\f\n\u0004name\u0018\u0005 \u0001(\t\u0012\r\n\u0005price\u0018\u0006 \u0001(\u0003\u0012\u000f\n\u0007created\u0018\u0007 \u0001(\u0003\u0012\u000f\n\u0007updated\u0018\b \u0001(\u0003\u0012\u0012\n\nthumbnails\u0018\t \u0003(\t\u0012\u0011\n\titem_type\u0018\n \u0001(\u0005\u0012\u0019\n\u0011item_condition_id\u0018\u000b \u0001(\u0003\u0012\u0019\n\u0011shipping_payer_id\u0018\f \u0001(\u0003\u0012\u0012\n\nitem_sizes\u0018\r \u0001(\t\u0012\u0012\n\nitem_brand\u0018\u000e \u0001(\t\u0012\u0017\n\u000fitem_promotions\u0018\u000f \u0001(\t\u0012\u0011\n\tshop_name\u0018\u0010 \u0001(\t\u0012\u0011\n\titem_size\u0018\u0011 \u0001(\t\"r\n\u0016SearchEntitiesResponse\u0012'\n\u0004meta\u0018\u0001 \u0001(\u000b2\u0019.mercari.ItemContext.Meta\u0012/\n\u0005items\u0018\u0002 \u0003(\u000b2 .mercari.ItemContext.ItemContext\"C\n\u0004Meta\u0012\u0015\n\rnextPageToken\u0018\u0001 \u0001(\t\u0012\u0010\n\bnumFound\u0018\u0002 \u0001(\u0003\u0012\u0012\n\ncomponents\u0018\u0003 \u0001(\tB,\n\u0014net.hbr.mercariprotoZ\u0014.mercari;ItemContextb\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new Descriptors.FileDescriptor[]{TimestampProto.getDescriptor()});
        internal_static_mercari_ItemContext_ItemContext_descriptor = Items.getDescriptor().getMessageTypes().get(0);
        internal_static_mercari_ItemContext_ItemContext_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_mercari_ItemContext_ItemContext_descriptor, new String[]{"Id", "SellerId", "BuyerId", "Status", "Name", "Price", "Created", "Updated", "Thumbnails", "ItemType", "ItemConditionId", "ShippingPayerId", "ItemSizes", "ItemBrand", "ItemPromotions", "ShopName", "ItemSize"});
        internal_static_mercari_ItemContext_SearchEntitiesResponse_descriptor = Items.getDescriptor().getMessageTypes().get(1);
        internal_static_mercari_ItemContext_SearchEntitiesResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_mercari_ItemContext_SearchEntitiesResponse_descriptor, new String[]{"Meta", "Items"});
        internal_static_mercari_ItemContext_Meta_descriptor = Items.getDescriptor().getMessageTypes().get(2);
        internal_static_mercari_ItemContext_Meta_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_mercari_ItemContext_Meta_descriptor, new String[]{"NextPageToken", "NumFound", "Components"});
        TimestampProto.getDescriptor();
    }

    public static final class Meta
    extends GeneratedMessageV3
    implements MetaOrBuilder {
        private static final long serialVersionUID = 0L;
        public static final int NEXTPAGETOKEN_FIELD_NUMBER = 1;
        private volatile Object nextPageToken_ = "";
        public static final int NUMFOUND_FIELD_NUMBER = 2;
        private long numFound_ = 0L;
        public static final int COMPONENTS_FIELD_NUMBER = 3;
        private volatile Object components_ = "";
        private byte memoizedIsInitialized = (byte)-1;
        private static final Meta DEFAULT_INSTANCE = new Meta();
        private static final Parser<Meta> PARSER = new AbstractParser<Meta>(){

            @Override
            public Meta parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                Builder builder = Meta.newBuilder();
                try {
                    builder.mergeFrom(input, extensionRegistry);
                }
                catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builder.buildPartial());
                }
                catch (UninitializedMessageException e) {
                    throw e.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
                }
                catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builder.buildPartial());
                }
                return builder.buildPartial();
            }
        };

        private Meta(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private Meta() {
            this.nextPageToken_ = "";
            this.components_ = "";
        }

        @Override
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused) {
            return new Meta();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return internal_static_mercari_ItemContext_Meta_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return internal_static_mercari_ItemContext_Meta_fieldAccessorTable.ensureFieldAccessorsInitialized(Meta.class, Builder.class);
        }

        @Override
        public String getNextPageToken() {
            Object ref = this.nextPageToken_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.nextPageToken_ = s;
            return s;
        }

        @Override
        public ByteString getNextPageTokenBytes() {
            Object ref = this.nextPageToken_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.nextPageToken_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public long getNumFound() {
            return this.numFound_;
        }

        @Override
        public String getComponents() {
            Object ref = this.components_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.components_ = s;
            return s;
        }

        @Override
        public ByteString getComponentsBytes() {
            Object ref = this.components_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.components_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public final boolean isInitialized() {
            byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws IOException {
            if (!GeneratedMessageV3.isStringEmpty(this.nextPageToken_)) {
                GeneratedMessageV3.writeString(output, 1, this.nextPageToken_);
            }
            if (this.numFound_ != 0L) {
                output.writeInt64(2, this.numFound_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.components_)) {
                GeneratedMessageV3.writeString(output, 3, this.components_);
            }
            this.getUnknownFields().writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = this.memoizedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.nextPageToken_)) {
                size += GeneratedMessageV3.computeStringSize(1, this.nextPageToken_);
            }
            if (this.numFound_ != 0L) {
                size += CodedOutputStream.computeInt64Size(2, this.numFound_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.components_)) {
                size += GeneratedMessageV3.computeStringSize(3, this.components_);
            }
            this.memoizedSize = size += this.getUnknownFields().getSerializedSize();
            return size;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Meta)) {
                return super.equals(obj);
            }
            Meta other = (Meta)obj;
            if (!this.getNextPageToken().equals(other.getNextPageToken())) {
                return false;
            }
            if (this.getNumFound() != other.getNumFound()) {
                return false;
            }
            if (!this.getComponents().equals(other.getComponents())) {
                return false;
            }
            return this.getUnknownFields().equals(other.getUnknownFields());
        }

        @Override
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int hash = 41;
            hash = 19 * hash + Meta.getDescriptor().hashCode();
            hash = 37 * hash + 1;
            hash = 53 * hash + this.getNextPageToken().hashCode();
            hash = 37 * hash + 2;
            hash = 53 * hash + Internal.hashLong(this.getNumFound());
            hash = 37 * hash + 3;
            hash = 53 * hash + this.getComponents().hashCode();
            this.memoizedHashCode = hash = 29 * hash + this.getUnknownFields().hashCode();
            return hash;
        }

        public static Meta parseFrom(ByteBuffer data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static Meta parseFrom(ByteBuffer data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static Meta parseFrom(ByteString data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static Meta parseFrom(ByteString data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static Meta parseFrom(byte[] data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static Meta parseFrom(byte[] data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static Meta parseFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static Meta parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static Meta parseDelimitedFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static Meta parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static Meta parseFrom(CodedInputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static Meta parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return Meta.newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Meta prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent parent) {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static Meta getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Meta> parser() {
            return PARSER;
        }

        public Parser<Meta> getParserForType() {
            return PARSER;
        }

        @Override
        public Meta getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static final class Builder
        extends GeneratedMessageV3.Builder<Builder>
        implements MetaOrBuilder {
            private int bitField0_;
            private Object nextPageToken_ = "";
            private long numFound_;
            private Object components_ = "";

            public static final Descriptors.Descriptor getDescriptor() {
                return internal_static_mercari_ItemContext_Meta_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return internal_static_mercari_ItemContext_Meta_fieldAccessorTable.ensureFieldAccessorsInitialized(Meta.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent parent) {
                super(parent);
            }

            @Override
            public Builder clear() {
                super.clear();
                this.bitField0_ = 0;
                this.nextPageToken_ = "";
                this.numFound_ = 0L;
                this.components_ = "";
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return internal_static_mercari_ItemContext_Meta_descriptor;
            }

            @Override
            public Meta getDefaultInstanceForType() {
                return Meta.getDefaultInstance();
            }

            @Override
            public Meta build() {
                Meta result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw Builder.newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public Meta buildPartial() {
                Meta result = new Meta(this);
                if (this.bitField0_ != 0) {
                    this.buildPartial0(result);
                }
                this.onBuilt();
                return result;
            }

            private void buildPartial0(Meta result) {
                int from_bitField0_ = this.bitField0_;
                if ((from_bitField0_ & 1) != 0) {
                    result.nextPageToken_ = this.nextPageToken_;
                }
                if ((from_bitField0_ & 2) != 0) {
                    result.numFound_ = this.numFound_;
                }
                if ((from_bitField0_ & 4) != 0) {
                    result.components_ = this.components_;
                }
            }

            @Override
            public Builder clone() {
                return (Builder)super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return (Builder)super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return (Builder)super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return (Builder)super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return (Builder)super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof Meta) {
                    return this.mergeFrom((Meta)other);
                }
                super.mergeFrom(other);
                return this;
            }

            public Builder mergeFrom(Meta other) {
                if (other == Meta.getDefaultInstance()) {
                    return this;
                }
                if (!other.getNextPageToken().isEmpty()) {
                    this.nextPageToken_ = other.nextPageToken_;
                    this.bitField0_ |= 1;
                    this.onChanged();
                }
                if (other.getNumFound() != 0L) {
                    this.setNumFound(other.getNumFound());
                }
                if (!other.getComponents().isEmpty()) {
                    this.components_ = other.components_;
                    this.bitField0_ |= 4;
                    this.onChanged();
                }
                this.mergeUnknownFields(other.getUnknownFields());
                this.onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
                if (extensionRegistry == null) {
                    throw new NullPointerException();
                }
                try {
                    boolean done = false;
                    block11: while (!done) {
                        int tag = input.readTag();
                        switch (tag) {
                            case 0: {
                                done = true;
                                continue block11;
                            }
                            case 10: {
                                this.nextPageToken_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                                continue block11;
                            }
                            case 16: {
                                this.numFound_ = input.readInt64();
                                this.bitField0_ |= 2;
                                continue block11;
                            }
                            case 26: {
                                this.components_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 4;
                                continue block11;
                            }
                        }
                        if (super.parseUnknownField(input, extensionRegistry, tag)) continue;
                        done = true;
                    }
                }
                catch (InvalidProtocolBufferException e) {
                    throw e.unwrapIOException();
                }
                finally {
                    this.onChanged();
                }
                return this;
            }

            @Override
            public String getNextPageToken() {
                Object ref = this.nextPageToken_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.nextPageToken_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getNextPageTokenBytes() {
                Object ref = this.nextPageToken_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.nextPageToken_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setNextPageToken(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.nextPageToken_ = value;
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder clearNextPageToken() {
                this.nextPageToken_ = Meta.getDefaultInstance().getNextPageToken();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
                return this;
            }

            public Builder setNextPageTokenBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                Meta.checkByteStringIsUtf8(value);
                this.nextPageToken_ = value;
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            @Override
            public long getNumFound() {
                return this.numFound_;
            }

            public Builder setNumFound(long value) {
                this.numFound_ = value;
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            public Builder clearNumFound() {
                this.bitField0_ &= 0xFFFFFFFD;
                this.numFound_ = 0L;
                this.onChanged();
                return this;
            }

            @Override
            public String getComponents() {
                Object ref = this.components_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.components_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getComponentsBytes() {
                Object ref = this.components_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.components_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setComponents(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.components_ = value;
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            public Builder clearComponents() {
                this.components_ = Meta.getDefaultInstance().getComponents();
                this.bitField0_ &= 0xFFFFFFFB;
                this.onChanged();
                return this;
            }

            public Builder setComponentsBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                Meta.checkByteStringIsUtf8(value);
                this.components_ = value;
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            @Override
            public final Builder setUnknownFields(UnknownFieldSet unknownFields) {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            @Override
            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields) {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }
        }
    }

    public static interface MetaOrBuilder
    extends MessageOrBuilder {
        public String getNextPageToken();

        public ByteString getNextPageTokenBytes();

        public long getNumFound();

        public String getComponents();

        public ByteString getComponentsBytes();
    }

    public static final class SearchEntitiesResponse
    extends GeneratedMessageV3
    implements SearchEntitiesResponseOrBuilder {
        private static final long serialVersionUID = 0L;
        public static final int META_FIELD_NUMBER = 1;
        private Meta meta_;
        public static final int ITEMS_FIELD_NUMBER = 2;
        private List<ItemContext> items_;
        private byte memoizedIsInitialized = (byte)-1;
        private static final SearchEntitiesResponse DEFAULT_INSTANCE = new SearchEntitiesResponse();
        private static final Parser<SearchEntitiesResponse> PARSER = new AbstractParser<SearchEntitiesResponse>(){

            @Override
            public SearchEntitiesResponse parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                Builder builder = SearchEntitiesResponse.newBuilder();
                try {
                    builder.mergeFrom(input, extensionRegistry);
                }
                catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builder.buildPartial());
                }
                catch (UninitializedMessageException e) {
                    throw e.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
                }
                catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builder.buildPartial());
                }
                return builder.buildPartial();
            }
        };

        private SearchEntitiesResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private SearchEntitiesResponse() {
            this.items_ = Collections.emptyList();
        }

        @Override
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused) {
            return new SearchEntitiesResponse();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return internal_static_mercari_ItemContext_SearchEntitiesResponse_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return internal_static_mercari_ItemContext_SearchEntitiesResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(SearchEntitiesResponse.class, Builder.class);
        }

        @Override
        public boolean hasMeta() {
            return this.meta_ != null;
        }

        @Override
        public Meta getMeta() {
            return this.meta_ == null ? Meta.getDefaultInstance() : this.meta_;
        }

        @Override
        public MetaOrBuilder getMetaOrBuilder() {
            return this.meta_ == null ? Meta.getDefaultInstance() : this.meta_;
        }

        @Override
        public List<ItemContext> getItemsList() {
            return this.items_;
        }

        @Override
        public List<? extends ItemContextOrBuilder> getItemsOrBuilderList() {
            return this.items_;
        }

        @Override
        public int getItemsCount() {
            return this.items_.size();
        }

        @Override
        public ItemContext getItems(int index) {
            return this.items_.get(index);
        }

        @Override
        public ItemContextOrBuilder getItemsOrBuilder(int index) {
            return this.items_.get(index);
        }

        @Override
        public final boolean isInitialized() {
            byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws IOException {
            if (this.meta_ != null) {
                output.writeMessage(1, this.getMeta());
            }
            for (int i = 0; i < this.items_.size(); ++i) {
                output.writeMessage(2, this.items_.get(i));
            }
            this.getUnknownFields().writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = this.memoizedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if (this.meta_ != null) {
                size += CodedOutputStream.computeMessageSize(1, this.getMeta());
            }
            for (int i = 0; i < this.items_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(2, this.items_.get(i));
            }
            this.memoizedSize = size += this.getUnknownFields().getSerializedSize();
            return size;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SearchEntitiesResponse)) {
                return super.equals(obj);
            }
            SearchEntitiesResponse other = (SearchEntitiesResponse)obj;
            if (this.hasMeta() != other.hasMeta()) {
                return false;
            }
            if (this.hasMeta() && !this.getMeta().equals(other.getMeta())) {
                return false;
            }
            if (!this.getItemsList().equals(other.getItemsList())) {
                return false;
            }
            return this.getUnknownFields().equals(other.getUnknownFields());
        }

        @Override
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int hash = 41;
            hash = 19 * hash + SearchEntitiesResponse.getDescriptor().hashCode();
            if (this.hasMeta()) {
                hash = 37 * hash + 1;
                hash = 53 * hash + this.getMeta().hashCode();
            }
            if (this.getItemsCount() > 0) {
                hash = 37 * hash + 2;
                hash = 53 * hash + this.getItemsList().hashCode();
            }
            this.memoizedHashCode = hash = 29 * hash + this.getUnknownFields().hashCode();
            return hash;
        }

        public static SearchEntitiesResponse parseFrom(ByteBuffer data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchEntitiesResponse parseFrom(ByteBuffer data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchEntitiesResponse parseFrom(ByteString data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchEntitiesResponse parseFrom(ByteString data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchEntitiesResponse parseFrom(byte[] data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchEntitiesResponse parseFrom(byte[] data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchEntitiesResponse parseFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SearchEntitiesResponse parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SearchEntitiesResponse parseDelimitedFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static SearchEntitiesResponse parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SearchEntitiesResponse parseFrom(CodedInputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SearchEntitiesResponse parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return SearchEntitiesResponse.newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SearchEntitiesResponse prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent parent) {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static SearchEntitiesResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SearchEntitiesResponse> parser() {
            return PARSER;
        }

        public Parser<SearchEntitiesResponse> getParserForType() {
            return PARSER;
        }

        @Override
        public SearchEntitiesResponse getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static final class Builder
        extends GeneratedMessageV3.Builder<Builder>
        implements SearchEntitiesResponseOrBuilder {
            private int bitField0_;
            private Meta meta_;
            private SingleFieldBuilderV3<Meta, Meta.Builder, MetaOrBuilder> metaBuilder_;
            private List<ItemContext> items_ = Collections.emptyList();
            private RepeatedFieldBuilderV3<ItemContext, ItemContext.Builder, ItemContextOrBuilder> itemsBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return internal_static_mercari_ItemContext_SearchEntitiesResponse_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return internal_static_mercari_ItemContext_SearchEntitiesResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(SearchEntitiesResponse.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent parent) {
                super(parent);
            }

            @Override
            public Builder clear() {
                super.clear();
                this.bitField0_ = 0;
                this.meta_ = null;
                if (this.metaBuilder_ != null) {
                    this.metaBuilder_.dispose();
                    this.metaBuilder_ = null;
                }
                if (this.itemsBuilder_ == null) {
                    this.items_ = Collections.emptyList();
                } else {
                    this.items_ = null;
                    this.itemsBuilder_.clear();
                }
                this.bitField0_ &= 0xFFFFFFFD;
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return internal_static_mercari_ItemContext_SearchEntitiesResponse_descriptor;
            }

            @Override
            public SearchEntitiesResponse getDefaultInstanceForType() {
                return SearchEntitiesResponse.getDefaultInstance();
            }

            @Override
            public SearchEntitiesResponse build() {
                SearchEntitiesResponse result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw Builder.newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SearchEntitiesResponse buildPartial() {
                SearchEntitiesResponse result = new SearchEntitiesResponse(this);
                this.buildPartialRepeatedFields(result);
                if (this.bitField0_ != 0) {
                    this.buildPartial0(result);
                }
                this.onBuilt();
                return result;
            }

            private void buildPartialRepeatedFields(SearchEntitiesResponse result) {
                if (this.itemsBuilder_ == null) {
                    if ((this.bitField0_ & 2) != 0) {
                        this.items_ = Collections.unmodifiableList(this.items_);
                        this.bitField0_ &= 0xFFFFFFFD;
                    }
                    result.items_ = this.items_;
                } else {
                    result.items_ = this.itemsBuilder_.build();
                }
            }

            private void buildPartial0(SearchEntitiesResponse result) {
                int from_bitField0_ = this.bitField0_;
                if ((from_bitField0_ & 1) != 0) {
                    result.meta_ = this.metaBuilder_ == null ? this.meta_ : this.metaBuilder_.build();
                }
            }

            @Override
            public Builder clone() {
                return (Builder)super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return (Builder)super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return (Builder)super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return (Builder)super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return (Builder)super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SearchEntitiesResponse) {
                    return this.mergeFrom((SearchEntitiesResponse)other);
                }
                super.mergeFrom(other);
                return this;
            }

            public Builder mergeFrom(SearchEntitiesResponse other) {
                if (other == SearchEntitiesResponse.getDefaultInstance()) {
                    return this;
                }
                if (other.hasMeta()) {
                    this.mergeMeta(other.getMeta());
                }
                if (this.itemsBuilder_ == null) {
                    if (!other.items_.isEmpty()) {
                        if (this.items_.isEmpty()) {
                            this.items_ = other.items_;
                            this.bitField0_ &= 0xFFFFFFFD;
                        } else {
                            this.ensureItemsIsMutable();
                            this.items_.addAll(other.items_);
                        }
                        this.onChanged();
                    }
                } else if (!other.items_.isEmpty()) {
                    if (this.itemsBuilder_.isEmpty()) {
                        this.itemsBuilder_.dispose();
                        this.itemsBuilder_ = null;
                        this.items_ = other.items_;
                        this.bitField0_ &= 0xFFFFFFFD;
                        this.itemsBuilder_ = alwaysUseFieldBuilders ? this.getItemsFieldBuilder() : null;
                    } else {
                        this.itemsBuilder_.addAllMessages(other.items_);
                    }
                }
                this.mergeUnknownFields(other.getUnknownFields());
                this.onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
                if (extensionRegistry == null) {
                    throw new NullPointerException();
                }
                try {
                    boolean done = false;
                    block10: while (!done) {
                        int tag = input.readTag();
                        switch (tag) {
                            case 0: {
                                done = true;
                                continue block10;
                            }
                            case 10: {
                                input.readMessage(this.getMetaFieldBuilder().getBuilder(), extensionRegistry);
                                this.bitField0_ |= 1;
                                continue block10;
                            }
                            case 18: {
                                ItemContext m = input.readMessage(ItemContext.parser(), extensionRegistry);
                                if (this.itemsBuilder_ == null) {
                                    this.ensureItemsIsMutable();
                                    this.items_.add(m);
                                    continue block10;
                                }
                                this.itemsBuilder_.addMessage(m);
                                continue block10;
                            }
                        }
                        if (super.parseUnknownField(input, extensionRegistry, tag)) continue;
                        done = true;
                    }
                }
                catch (InvalidProtocolBufferException e) {
                    throw e.unwrapIOException();
                }
                finally {
                    this.onChanged();
                }
                return this;
            }

            @Override
            public boolean hasMeta() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override
            public Meta getMeta() {
                if (this.metaBuilder_ == null) {
                    return this.meta_ == null ? Meta.getDefaultInstance() : this.meta_;
                }
                return this.metaBuilder_.getMessage();
            }

            public Builder setMeta(Meta value) {
                if (this.metaBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.meta_ = value;
                } else {
                    this.metaBuilder_.setMessage(value);
                }
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder setMeta(Meta.Builder builderForValue) {
                if (this.metaBuilder_ == null) {
                    this.meta_ = builderForValue.build();
                } else {
                    this.metaBuilder_.setMessage(builderForValue.build());
                }
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder mergeMeta(Meta value) {
                if (this.metaBuilder_ == null) {
                    if ((this.bitField0_ & 1) != 0 && this.meta_ != null && this.meta_ != Meta.getDefaultInstance()) {
                        this.getMetaBuilder().mergeFrom(value);
                    } else {
                        this.meta_ = value;
                    }
                } else {
                    this.metaBuilder_.mergeFrom(value);
                }
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder clearMeta() {
                this.bitField0_ &= 0xFFFFFFFE;
                this.meta_ = null;
                if (this.metaBuilder_ != null) {
                    this.metaBuilder_.dispose();
                    this.metaBuilder_ = null;
                }
                this.onChanged();
                return this;
            }

            public Meta.Builder getMetaBuilder() {
                this.bitField0_ |= 1;
                this.onChanged();
                return this.getMetaFieldBuilder().getBuilder();
            }

            @Override
            public MetaOrBuilder getMetaOrBuilder() {
                if (this.metaBuilder_ != null) {
                    return this.metaBuilder_.getMessageOrBuilder();
                }
                return this.meta_ == null ? Meta.getDefaultInstance() : this.meta_;
            }

            private SingleFieldBuilderV3<Meta, Meta.Builder, MetaOrBuilder> getMetaFieldBuilder() {
                if (this.metaBuilder_ == null) {
                    this.metaBuilder_ = new SingleFieldBuilderV3(this.getMeta(), this.getParentForChildren(), this.isClean());
                    this.meta_ = null;
                }
                return this.metaBuilder_;
            }

            private void ensureItemsIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.items_ = new ArrayList<ItemContext>(this.items_);
                    this.bitField0_ |= 2;
                }
            }

            @Override
            public List<ItemContext> getItemsList() {
                if (this.itemsBuilder_ == null) {
                    return Collections.unmodifiableList(this.items_);
                }
                return this.itemsBuilder_.getMessageList();
            }

            @Override
            public int getItemsCount() {
                if (this.itemsBuilder_ == null) {
                    return this.items_.size();
                }
                return this.itemsBuilder_.getCount();
            }

            @Override
            public ItemContext getItems(int index) {
                if (this.itemsBuilder_ == null) {
                    return this.items_.get(index);
                }
                return this.itemsBuilder_.getMessage(index);
            }

            public Builder setItems(int index, ItemContext value) {
                if (this.itemsBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.ensureItemsIsMutable();
                    this.items_.set(index, value);
                    this.onChanged();
                } else {
                    this.itemsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setItems(int index, ItemContext.Builder builderForValue) {
                if (this.itemsBuilder_ == null) {
                    this.ensureItemsIsMutable();
                    this.items_.set(index, builderForValue.build());
                    this.onChanged();
                } else {
                    this.itemsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addItems(ItemContext value) {
                if (this.itemsBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.ensureItemsIsMutable();
                    this.items_.add(value);
                    this.onChanged();
                } else {
                    this.itemsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addItems(int index, ItemContext value) {
                if (this.itemsBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.ensureItemsIsMutable();
                    this.items_.add(index, value);
                    this.onChanged();
                } else {
                    this.itemsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addItems(ItemContext.Builder builderForValue) {
                if (this.itemsBuilder_ == null) {
                    this.ensureItemsIsMutable();
                    this.items_.add(builderForValue.build());
                    this.onChanged();
                } else {
                    this.itemsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addItems(int index, ItemContext.Builder builderForValue) {
                if (this.itemsBuilder_ == null) {
                    this.ensureItemsIsMutable();
                    this.items_.add(index, builderForValue.build());
                    this.onChanged();
                } else {
                    this.itemsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllItems(Iterable<? extends ItemContext> values2) {
                if (this.itemsBuilder_ == null) {
                    this.ensureItemsIsMutable();
                    AbstractMessageLite.Builder.addAll(values2, this.items_);
                    this.onChanged();
                } else {
                    this.itemsBuilder_.addAllMessages(values2);
                }
                return this;
            }

            public Builder clearItems() {
                if (this.itemsBuilder_ == null) {
                    this.items_ = Collections.emptyList();
                    this.bitField0_ &= 0xFFFFFFFD;
                    this.onChanged();
                } else {
                    this.itemsBuilder_.clear();
                }
                return this;
            }

            public Builder removeItems(int index) {
                if (this.itemsBuilder_ == null) {
                    this.ensureItemsIsMutable();
                    this.items_.remove(index);
                    this.onChanged();
                } else {
                    this.itemsBuilder_.remove(index);
                }
                return this;
            }

            public ItemContext.Builder getItemsBuilder(int index) {
                return this.getItemsFieldBuilder().getBuilder(index);
            }

            @Override
            public ItemContextOrBuilder getItemsOrBuilder(int index) {
                if (this.itemsBuilder_ == null) {
                    return this.items_.get(index);
                }
                return this.itemsBuilder_.getMessageOrBuilder(index);
            }

            @Override
            public List<? extends ItemContextOrBuilder> getItemsOrBuilderList() {
                if (this.itemsBuilder_ != null) {
                    return this.itemsBuilder_.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.items_);
            }

            public ItemContext.Builder addItemsBuilder() {
                return this.getItemsFieldBuilder().addBuilder(ItemContext.getDefaultInstance());
            }

            public ItemContext.Builder addItemsBuilder(int index) {
                return this.getItemsFieldBuilder().addBuilder(index, ItemContext.getDefaultInstance());
            }

            public List<ItemContext.Builder> getItemsBuilderList() {
                return this.getItemsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<ItemContext, ItemContext.Builder, ItemContextOrBuilder> getItemsFieldBuilder() {
                if (this.itemsBuilder_ == null) {
                    this.itemsBuilder_ = new RepeatedFieldBuilderV3(this.items_, (this.bitField0_ & 2) != 0, this.getParentForChildren(), this.isClean());
                    this.items_ = null;
                }
                return this.itemsBuilder_;
            }

            @Override
            public final Builder setUnknownFields(UnknownFieldSet unknownFields) {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            @Override
            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields) {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }
        }
    }

    public static interface SearchEntitiesResponseOrBuilder
    extends MessageOrBuilder {
        public boolean hasMeta();

        public Meta getMeta();

        public MetaOrBuilder getMetaOrBuilder();

        public List<ItemContext> getItemsList();

        public ItemContext getItems(int var1);

        public int getItemsCount();

        public List<? extends ItemContextOrBuilder> getItemsOrBuilderList();

        public ItemContextOrBuilder getItemsOrBuilder(int var1);
    }

    public static final class ItemContext
    extends GeneratedMessageV3
    implements ItemContextOrBuilder {
        private static final long serialVersionUID = 0L;
        public static final int ID_FIELD_NUMBER = 1;
        private volatile Object id_ = "";
        public static final int SELLER_ID_FIELD_NUMBER = 2;
        private volatile Object sellerId_ = "";
        public static final int BUYER_ID_FIELD_NUMBER = 3;
        private volatile Object buyerId_ = "";
        public static final int STATUS_FIELD_NUMBER = 4;
        private int status_ = 0;
        public static final int NAME_FIELD_NUMBER = 5;
        private volatile Object name_ = "";
        public static final int PRICE_FIELD_NUMBER = 6;
        private long price_ = 0L;
        public static final int CREATED_FIELD_NUMBER = 7;
        private long created_ = 0L;
        public static final int UPDATED_FIELD_NUMBER = 8;
        private long updated_ = 0L;
        public static final int THUMBNAILS_FIELD_NUMBER = 9;
        private LazyStringArrayList thumbnails_ = LazyStringArrayList.emptyList();
        public static final int ITEM_TYPE_FIELD_NUMBER = 10;
        private int itemType_ = 0;
        public static final int ITEM_CONDITION_ID_FIELD_NUMBER = 11;
        private long itemConditionId_ = 0L;
        public static final int SHIPPING_PAYER_ID_FIELD_NUMBER = 12;
        private long shippingPayerId_ = 0L;
        public static final int ITEM_SIZES_FIELD_NUMBER = 13;
        private volatile Object itemSizes_ = "";
        public static final int ITEM_BRAND_FIELD_NUMBER = 14;
        private volatile Object itemBrand_ = "";
        public static final int ITEM_PROMOTIONS_FIELD_NUMBER = 15;
        private volatile Object itemPromotions_ = "";
        public static final int SHOP_NAME_FIELD_NUMBER = 16;
        private volatile Object shopName_ = "";
        public static final int ITEM_SIZE_FIELD_NUMBER = 17;
        private volatile Object itemSize_ = "";
        private byte memoizedIsInitialized = (byte)-1;
        private static final ItemContext DEFAULT_INSTANCE = new ItemContext();
        private static final Parser<ItemContext> PARSER = new AbstractParser<ItemContext>(){

            @Override
            public ItemContext parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                Builder builder = ItemContext.newBuilder();
                try {
                    builder.mergeFrom(input, extensionRegistry);
                }
                catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builder.buildPartial());
                }
                catch (UninitializedMessageException e) {
                    throw e.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
                }
                catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builder.buildPartial());
                }
                return builder.buildPartial();
            }
        };

        private ItemContext(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private ItemContext() {
            this.id_ = "";
            this.sellerId_ = "";
            this.buyerId_ = "";
            this.name_ = "";
            this.thumbnails_ = LazyStringArrayList.emptyList();
            this.itemSizes_ = "";
            this.itemBrand_ = "";
            this.itemPromotions_ = "";
            this.shopName_ = "";
            this.itemSize_ = "";
        }

        @Override
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused) {
            return new ItemContext();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return internal_static_mercari_ItemContext_ItemContext_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return internal_static_mercari_ItemContext_ItemContext_fieldAccessorTable.ensureFieldAccessorsInitialized(ItemContext.class, Builder.class);
        }

        @Override
        public String getId() {
            Object ref = this.id_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.id_ = s;
            return s;
        }

        @Override
        public ByteString getIdBytes() {
            Object ref = this.id_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.id_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public String getSellerId() {
            Object ref = this.sellerId_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.sellerId_ = s;
            return s;
        }

        @Override
        public ByteString getSellerIdBytes() {
            Object ref = this.sellerId_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.sellerId_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public String getBuyerId() {
            Object ref = this.buyerId_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.buyerId_ = s;
            return s;
        }

        @Override
        public ByteString getBuyerIdBytes() {
            Object ref = this.buyerId_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.buyerId_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public int getStatus() {
            return this.status_;
        }

        @Override
        public String getName() {
            Object ref = this.name_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.name_ = s;
            return s;
        }

        @Override
        public ByteString getNameBytes() {
            Object ref = this.name_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.name_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public long getPrice() {
            return this.price_;
        }

        @Override
        public long getCreated() {
            return this.created_;
        }

        @Override
        public long getUpdated() {
            return this.updated_;
        }

        public ProtocolStringList getThumbnailsList() {
            return this.thumbnails_;
        }

        @Override
        public int getThumbnailsCount() {
            return this.thumbnails_.size();
        }

        @Override
        public String getThumbnails(int index) {
            return this.thumbnails_.get(index);
        }

        @Override
        public ByteString getThumbnailsBytes(int index) {
            return this.thumbnails_.getByteString(index);
        }

        @Override
        public int getItemType() {
            return this.itemType_;
        }

        @Override
        public long getItemConditionId() {
            return this.itemConditionId_;
        }

        @Override
        public long getShippingPayerId() {
            return this.shippingPayerId_;
        }

        @Override
        public String getItemSizes() {
            Object ref = this.itemSizes_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.itemSizes_ = s;
            return s;
        }

        @Override
        public ByteString getItemSizesBytes() {
            Object ref = this.itemSizes_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.itemSizes_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public String getItemBrand() {
            Object ref = this.itemBrand_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.itemBrand_ = s;
            return s;
        }

        @Override
        public ByteString getItemBrandBytes() {
            Object ref = this.itemBrand_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.itemBrand_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public String getItemPromotions() {
            Object ref = this.itemPromotions_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.itemPromotions_ = s;
            return s;
        }

        @Override
        public ByteString getItemPromotionsBytes() {
            Object ref = this.itemPromotions_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.itemPromotions_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public String getShopName() {
            Object ref = this.shopName_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.shopName_ = s;
            return s;
        }

        @Override
        public ByteString getShopNameBytes() {
            Object ref = this.shopName_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.shopName_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public String getItemSize() {
            Object ref = this.itemSize_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.itemSize_ = s;
            return s;
        }

        @Override
        public ByteString getItemSizeBytes() {
            Object ref = this.itemSize_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.itemSize_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public final boolean isInitialized() {
            byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws IOException {
            if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
                GeneratedMessageV3.writeString(output, 1, this.id_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sellerId_)) {
                GeneratedMessageV3.writeString(output, 2, this.sellerId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.buyerId_)) {
                GeneratedMessageV3.writeString(output, 3, this.buyerId_);
            }
            if (this.status_ != 0) {
                output.writeInt32(4, this.status_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                GeneratedMessageV3.writeString(output, 5, this.name_);
            }
            if (this.price_ != 0L) {
                output.writeInt64(6, this.price_);
            }
            if (this.created_ != 0L) {
                output.writeInt64(7, this.created_);
            }
            if (this.updated_ != 0L) {
                output.writeInt64(8, this.updated_);
            }
            for (int i = 0; i < this.thumbnails_.size(); ++i) {
                GeneratedMessageV3.writeString(output, 9, this.thumbnails_.getRaw(i));
            }
            if (this.itemType_ != 0) {
                output.writeInt32(10, this.itemType_);
            }
            if (this.itemConditionId_ != 0L) {
                output.writeInt64(11, this.itemConditionId_);
            }
            if (this.shippingPayerId_ != 0L) {
                output.writeInt64(12, this.shippingPayerId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.itemSizes_)) {
                GeneratedMessageV3.writeString(output, 13, this.itemSizes_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.itemBrand_)) {
                GeneratedMessageV3.writeString(output, 14, this.itemBrand_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.itemPromotions_)) {
                GeneratedMessageV3.writeString(output, 15, this.itemPromotions_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.shopName_)) {
                GeneratedMessageV3.writeString(output, 16, this.shopName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.itemSize_)) {
                GeneratedMessageV3.writeString(output, 17, this.itemSize_);
            }
            this.getUnknownFields().writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = this.memoizedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
                size += GeneratedMessageV3.computeStringSize(1, this.id_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sellerId_)) {
                size += GeneratedMessageV3.computeStringSize(2, this.sellerId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.buyerId_)) {
                size += GeneratedMessageV3.computeStringSize(3, this.buyerId_);
            }
            if (this.status_ != 0) {
                size += CodedOutputStream.computeInt32Size(4, this.status_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                size += GeneratedMessageV3.computeStringSize(5, this.name_);
            }
            if (this.price_ != 0L) {
                size += CodedOutputStream.computeInt64Size(6, this.price_);
            }
            if (this.created_ != 0L) {
                size += CodedOutputStream.computeInt64Size(7, this.created_);
            }
            if (this.updated_ != 0L) {
                size += CodedOutputStream.computeInt64Size(8, this.updated_);
            }
            int dataSize = 0;
            for (int i = 0; i < this.thumbnails_.size(); ++i) {
                dataSize += ItemContext.computeStringSizeNoTag(this.thumbnails_.getRaw(i));
            }
            size += dataSize;
            size += 1 * this.getThumbnailsList().size();
            if (this.itemType_ != 0) {
                size += CodedOutputStream.computeInt32Size(10, this.itemType_);
            }
            if (this.itemConditionId_ != 0L) {
                size += CodedOutputStream.computeInt64Size(11, this.itemConditionId_);
            }
            if (this.shippingPayerId_ != 0L) {
                size += CodedOutputStream.computeInt64Size(12, this.shippingPayerId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.itemSizes_)) {
                size += GeneratedMessageV3.computeStringSize(13, this.itemSizes_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.itemBrand_)) {
                size += GeneratedMessageV3.computeStringSize(14, this.itemBrand_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.itemPromotions_)) {
                size += GeneratedMessageV3.computeStringSize(15, this.itemPromotions_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.shopName_)) {
                size += GeneratedMessageV3.computeStringSize(16, this.shopName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.itemSize_)) {
                size += GeneratedMessageV3.computeStringSize(17, this.itemSize_);
            }
            this.memoizedSize = size += this.getUnknownFields().getSerializedSize();
            return size;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemContext)) {
                return super.equals(obj);
            }
            ItemContext other = (ItemContext)obj;
            if (!this.getId().equals(other.getId())) {
                return false;
            }
            if (!this.getSellerId().equals(other.getSellerId())) {
                return false;
            }
            if (!this.getBuyerId().equals(other.getBuyerId())) {
                return false;
            }
            if (this.getStatus() != other.getStatus()) {
                return false;
            }
            if (!this.getName().equals(other.getName())) {
                return false;
            }
            if (this.getPrice() != other.getPrice()) {
                return false;
            }
            if (this.getCreated() != other.getCreated()) {
                return false;
            }
            if (this.getUpdated() != other.getUpdated()) {
                return false;
            }
            if (!this.getThumbnailsList().equals(other.getThumbnailsList())) {
                return false;
            }
            if (this.getItemType() != other.getItemType()) {
                return false;
            }
            if (this.getItemConditionId() != other.getItemConditionId()) {
                return false;
            }
            if (this.getShippingPayerId() != other.getShippingPayerId()) {
                return false;
            }
            if (!this.getItemSizes().equals(other.getItemSizes())) {
                return false;
            }
            if (!this.getItemBrand().equals(other.getItemBrand())) {
                return false;
            }
            if (!this.getItemPromotions().equals(other.getItemPromotions())) {
                return false;
            }
            if (!this.getShopName().equals(other.getShopName())) {
                return false;
            }
            if (!this.getItemSize().equals(other.getItemSize())) {
                return false;
            }
            return this.getUnknownFields().equals(other.getUnknownFields());
        }

        @Override
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int hash = 41;
            hash = 19 * hash + ItemContext.getDescriptor().hashCode();
            hash = 37 * hash + 1;
            hash = 53 * hash + this.getId().hashCode();
            hash = 37 * hash + 2;
            hash = 53 * hash + this.getSellerId().hashCode();
            hash = 37 * hash + 3;
            hash = 53 * hash + this.getBuyerId().hashCode();
            hash = 37 * hash + 4;
            hash = 53 * hash + this.getStatus();
            hash = 37 * hash + 5;
            hash = 53 * hash + this.getName().hashCode();
            hash = 37 * hash + 6;
            hash = 53 * hash + Internal.hashLong(this.getPrice());
            hash = 37 * hash + 7;
            hash = 53 * hash + Internal.hashLong(this.getCreated());
            hash = 37 * hash + 8;
            hash = 53 * hash + Internal.hashLong(this.getUpdated());
            if (this.getThumbnailsCount() > 0) {
                hash = 37 * hash + 9;
                hash = 53 * hash + this.getThumbnailsList().hashCode();
            }
            hash = 37 * hash + 10;
            hash = 53 * hash + this.getItemType();
            hash = 37 * hash + 11;
            hash = 53 * hash + Internal.hashLong(this.getItemConditionId());
            hash = 37 * hash + 12;
            hash = 53 * hash + Internal.hashLong(this.getShippingPayerId());
            hash = 37 * hash + 13;
            hash = 53 * hash + this.getItemSizes().hashCode();
            hash = 37 * hash + 14;
            hash = 53 * hash + this.getItemBrand().hashCode();
            hash = 37 * hash + 15;
            hash = 53 * hash + this.getItemPromotions().hashCode();
            hash = 37 * hash + 16;
            hash = 53 * hash + this.getShopName().hashCode();
            hash = 37 * hash + 17;
            hash = 53 * hash + this.getItemSize().hashCode();
            this.memoizedHashCode = hash = 29 * hash + this.getUnknownFields().hashCode();
            return hash;
        }

        public static ItemContext parseFrom(ByteBuffer data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static ItemContext parseFrom(ByteBuffer data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static ItemContext parseFrom(ByteString data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static ItemContext parseFrom(ByteString data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static ItemContext parseFrom(byte[] data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static ItemContext parseFrom(byte[] data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static ItemContext parseFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static ItemContext parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static ItemContext parseDelimitedFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static ItemContext parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static ItemContext parseFrom(CodedInputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static ItemContext parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return ItemContext.newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(ItemContext prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent parent) {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static ItemContext getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ItemContext> parser() {
            return PARSER;
        }

        public Parser<ItemContext> getParserForType() {
            return PARSER;
        }

        @Override
        public ItemContext getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static final class Builder
        extends GeneratedMessageV3.Builder<Builder>
        implements ItemContextOrBuilder {
            private int bitField0_;
            private Object id_ = "";
            private Object sellerId_ = "";
            private Object buyerId_ = "";
            private int status_;
            private Object name_ = "";
            private long price_;
            private long created_;
            private long updated_;
            private LazyStringArrayList thumbnails_ = LazyStringArrayList.emptyList();
            private int itemType_;
            private long itemConditionId_;
            private long shippingPayerId_;
            private Object itemSizes_ = "";
            private Object itemBrand_ = "";
            private Object itemPromotions_ = "";
            private Object shopName_ = "";
            private Object itemSize_ = "";

            public static final Descriptors.Descriptor getDescriptor() {
                return internal_static_mercari_ItemContext_ItemContext_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return internal_static_mercari_ItemContext_ItemContext_fieldAccessorTable.ensureFieldAccessorsInitialized(ItemContext.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent parent) {
                super(parent);
            }

            @Override
            public Builder clear() {
                super.clear();
                this.bitField0_ = 0;
                this.id_ = "";
                this.sellerId_ = "";
                this.buyerId_ = "";
                this.status_ = 0;
                this.name_ = "";
                this.price_ = 0L;
                this.created_ = 0L;
                this.updated_ = 0L;
                this.thumbnails_ = LazyStringArrayList.emptyList();
                this.itemType_ = 0;
                this.itemConditionId_ = 0L;
                this.shippingPayerId_ = 0L;
                this.itemSizes_ = "";
                this.itemBrand_ = "";
                this.itemPromotions_ = "";
                this.shopName_ = "";
                this.itemSize_ = "";
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return internal_static_mercari_ItemContext_ItemContext_descriptor;
            }

            @Override
            public ItemContext getDefaultInstanceForType() {
                return ItemContext.getDefaultInstance();
            }

            @Override
            public ItemContext build() {
                ItemContext result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw Builder.newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public ItemContext buildPartial() {
                ItemContext result = new ItemContext(this);
                if (this.bitField0_ != 0) {
                    this.buildPartial0(result);
                }
                this.onBuilt();
                return result;
            }

            private void buildPartial0(ItemContext result) {
                int from_bitField0_ = this.bitField0_;
                if ((from_bitField0_ & 1) != 0) {
                    result.id_ = this.id_;
                }
                if ((from_bitField0_ & 2) != 0) {
                    result.sellerId_ = this.sellerId_;
                }
                if ((from_bitField0_ & 4) != 0) {
                    result.buyerId_ = this.buyerId_;
                }
                if ((from_bitField0_ & 8) != 0) {
                    result.status_ = this.status_;
                }
                if ((from_bitField0_ & 0x10) != 0) {
                    result.name_ = this.name_;
                }
                if ((from_bitField0_ & 0x20) != 0) {
                    result.price_ = this.price_;
                }
                if ((from_bitField0_ & 0x40) != 0) {
                    result.created_ = this.created_;
                }
                if ((from_bitField0_ & 0x80) != 0) {
                    result.updated_ = this.updated_;
                }
                if ((from_bitField0_ & 0x100) != 0) {
                    this.thumbnails_.makeImmutable();
                    result.thumbnails_ = this.thumbnails_;
                }
                if ((from_bitField0_ & 0x200) != 0) {
                    result.itemType_ = this.itemType_;
                }
                if ((from_bitField0_ & 0x400) != 0) {
                    result.itemConditionId_ = this.itemConditionId_;
                }
                if ((from_bitField0_ & 0x800) != 0) {
                    result.shippingPayerId_ = this.shippingPayerId_;
                }
                if ((from_bitField0_ & 0x1000) != 0) {
                    result.itemSizes_ = this.itemSizes_;
                }
                if ((from_bitField0_ & 0x2000) != 0) {
                    result.itemBrand_ = this.itemBrand_;
                }
                if ((from_bitField0_ & 0x4000) != 0) {
                    result.itemPromotions_ = this.itemPromotions_;
                }
                if ((from_bitField0_ & 0x8000) != 0) {
                    result.shopName_ = this.shopName_;
                }
                if ((from_bitField0_ & 0x10000) != 0) {
                    result.itemSize_ = this.itemSize_;
                }
            }

            @Override
            public Builder clone() {
                return (Builder)super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return (Builder)super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return (Builder)super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return (Builder)super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return (Builder)super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof ItemContext) {
                    return this.mergeFrom((ItemContext)other);
                }
                super.mergeFrom(other);
                return this;
            }

            public Builder mergeFrom(ItemContext other) {
                if (other == ItemContext.getDefaultInstance()) {
                    return this;
                }
                if (!other.getId().isEmpty()) {
                    this.id_ = other.id_;
                    this.bitField0_ |= 1;
                    this.onChanged();
                }
                if (!other.getSellerId().isEmpty()) {
                    this.sellerId_ = other.sellerId_;
                    this.bitField0_ |= 2;
                    this.onChanged();
                }
                if (!other.getBuyerId().isEmpty()) {
                    this.buyerId_ = other.buyerId_;
                    this.bitField0_ |= 4;
                    this.onChanged();
                }
                if (other.getStatus() != 0) {
                    this.setStatus(other.getStatus());
                }
                if (!other.getName().isEmpty()) {
                    this.name_ = other.name_;
                    this.bitField0_ |= 0x10;
                    this.onChanged();
                }
                if (other.getPrice() != 0L) {
                    this.setPrice(other.getPrice());
                }
                if (other.getCreated() != 0L) {
                    this.setCreated(other.getCreated());
                }
                if (other.getUpdated() != 0L) {
                    this.setUpdated(other.getUpdated());
                }
                if (!other.thumbnails_.isEmpty()) {
                    if (this.thumbnails_.isEmpty()) {
                        this.thumbnails_ = other.thumbnails_;
                        this.bitField0_ |= 0x100;
                    } else {
                        this.ensureThumbnailsIsMutable();
                        this.thumbnails_.addAll(other.thumbnails_);
                    }
                    this.onChanged();
                }
                if (other.getItemType() != 0) {
                    this.setItemType(other.getItemType());
                }
                if (other.getItemConditionId() != 0L) {
                    this.setItemConditionId(other.getItemConditionId());
                }
                if (other.getShippingPayerId() != 0L) {
                    this.setShippingPayerId(other.getShippingPayerId());
                }
                if (!other.getItemSizes().isEmpty()) {
                    this.itemSizes_ = other.itemSizes_;
                    this.bitField0_ |= 0x1000;
                    this.onChanged();
                }
                if (!other.getItemBrand().isEmpty()) {
                    this.itemBrand_ = other.itemBrand_;
                    this.bitField0_ |= 0x2000;
                    this.onChanged();
                }
                if (!other.getItemPromotions().isEmpty()) {
                    this.itemPromotions_ = other.itemPromotions_;
                    this.bitField0_ |= 0x4000;
                    this.onChanged();
                }
                if (!other.getShopName().isEmpty()) {
                    this.shopName_ = other.shopName_;
                    this.bitField0_ |= 0x8000;
                    this.onChanged();
                }
                if (!other.getItemSize().isEmpty()) {
                    this.itemSize_ = other.itemSize_;
                    this.bitField0_ |= 0x10000;
                    this.onChanged();
                }
                this.mergeUnknownFields(other.getUnknownFields());
                this.onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
                if (extensionRegistry == null) {
                    throw new NullPointerException();
                }
                try {
                    boolean done = false;
                    block25: while (!done) {
                        int tag = input.readTag();
                        switch (tag) {
                            case 0: {
                                done = true;
                                continue block25;
                            }
                            case 10: {
                                this.id_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                                continue block25;
                            }
                            case 18: {
                                this.sellerId_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                                continue block25;
                            }
                            case 26: {
                                this.buyerId_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 4;
                                continue block25;
                            }
                            case 32: {
                                this.status_ = input.readInt32();
                                this.bitField0_ |= 8;
                                continue block25;
                            }
                            case 42: {
                                this.name_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 0x10;
                                continue block25;
                            }
                            case 48: {
                                this.price_ = input.readInt64();
                                this.bitField0_ |= 0x20;
                                continue block25;
                            }
                            case 56: {
                                this.created_ = input.readInt64();
                                this.bitField0_ |= 0x40;
                                continue block25;
                            }
                            case 64: {
                                this.updated_ = input.readInt64();
                                this.bitField0_ |= 0x80;
                                continue block25;
                            }
                            case 74: {
                                String s = input.readStringRequireUtf8();
                                this.ensureThumbnailsIsMutable();
                                this.thumbnails_.add(s);
                                continue block25;
                            }
                            case 80: {
                                this.itemType_ = input.readInt32();
                                this.bitField0_ |= 0x200;
                                continue block25;
                            }
                            case 88: {
                                this.itemConditionId_ = input.readInt64();
                                this.bitField0_ |= 0x400;
                                continue block25;
                            }
                            case 96: {
                                this.shippingPayerId_ = input.readInt64();
                                this.bitField0_ |= 0x800;
                                continue block25;
                            }
                            case 106: {
                                this.itemSizes_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 0x1000;
                                continue block25;
                            }
                            case 114: {
                                this.itemBrand_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 0x2000;
                                continue block25;
                            }
                            case 122: {
                                this.itemPromotions_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 0x4000;
                                continue block25;
                            }
                            case 130: {
                                this.shopName_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 0x8000;
                                continue block25;
                            }
                            case 138: {
                                this.itemSize_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 0x10000;
                                continue block25;
                            }
                        }
                        if (super.parseUnknownField(input, extensionRegistry, tag)) continue;
                        done = true;
                    }
                }
                catch (InvalidProtocolBufferException e) {
                    throw e.unwrapIOException();
                }
                finally {
                    this.onChanged();
                }
                return this;
            }

            @Override
            public String getId() {
                Object ref = this.id_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.id_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getIdBytes() {
                Object ref = this.id_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.id_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setId(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.id_ = value;
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder clearId() {
                this.id_ = ItemContext.getDefaultInstance().getId();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
                return this;
            }

            public Builder setIdBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.id_ = value;
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            @Override
            public String getSellerId() {
                Object ref = this.sellerId_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.sellerId_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getSellerIdBytes() {
                Object ref = this.sellerId_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.sellerId_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setSellerId(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.sellerId_ = value;
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            public Builder clearSellerId() {
                this.sellerId_ = ItemContext.getDefaultInstance().getSellerId();
                this.bitField0_ &= 0xFFFFFFFD;
                this.onChanged();
                return this;
            }

            public Builder setSellerIdBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.sellerId_ = value;
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            @Override
            public String getBuyerId() {
                Object ref = this.buyerId_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.buyerId_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getBuyerIdBytes() {
                Object ref = this.buyerId_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.buyerId_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setBuyerId(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.buyerId_ = value;
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            public Builder clearBuyerId() {
                this.buyerId_ = ItemContext.getDefaultInstance().getBuyerId();
                this.bitField0_ &= 0xFFFFFFFB;
                this.onChanged();
                return this;
            }

            public Builder setBuyerIdBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.buyerId_ = value;
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            @Override
            public int getStatus() {
                return this.status_;
            }

            public Builder setStatus(int value) {
                this.status_ = value;
                this.bitField0_ |= 8;
                this.onChanged();
                return this;
            }

            public Builder clearStatus() {
                this.bitField0_ &= 0xFFFFFFF7;
                this.status_ = 0;
                this.onChanged();
                return this;
            }

            @Override
            public String getName() {
                Object ref = this.name_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.name_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getNameBytes() {
                Object ref = this.name_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.name_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.name_ = value;
                this.bitField0_ |= 0x10;
                this.onChanged();
                return this;
            }

            public Builder clearName() {
                this.name_ = ItemContext.getDefaultInstance().getName();
                this.bitField0_ &= 0xFFFFFFEF;
                this.onChanged();
                return this;
            }

            public Builder setNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.name_ = value;
                this.bitField0_ |= 0x10;
                this.onChanged();
                return this;
            }

            @Override
            public long getPrice() {
                return this.price_;
            }

            public Builder setPrice(long value) {
                this.price_ = value;
                this.bitField0_ |= 0x20;
                this.onChanged();
                return this;
            }

            public Builder clearPrice() {
                this.bitField0_ &= 0xFFFFFFDF;
                this.price_ = 0L;
                this.onChanged();
                return this;
            }

            @Override
            public long getCreated() {
                return this.created_;
            }

            public Builder setCreated(long value) {
                this.created_ = value;
                this.bitField0_ |= 0x40;
                this.onChanged();
                return this;
            }

            public Builder clearCreated() {
                this.bitField0_ &= 0xFFFFFFBF;
                this.created_ = 0L;
                this.onChanged();
                return this;
            }

            @Override
            public long getUpdated() {
                return this.updated_;
            }

            public Builder setUpdated(long value) {
                this.updated_ = value;
                this.bitField0_ |= 0x80;
                this.onChanged();
                return this;
            }

            public Builder clearUpdated() {
                this.bitField0_ &= 0xFFFFFF7F;
                this.updated_ = 0L;
                this.onChanged();
                return this;
            }

            private void ensureThumbnailsIsMutable() {
                if (!this.thumbnails_.isModifiable()) {
                    this.thumbnails_ = new LazyStringArrayList(this.thumbnails_);
                }
                this.bitField0_ |= 0x100;
            }

            public ProtocolStringList getThumbnailsList() {
                this.thumbnails_.makeImmutable();
                return this.thumbnails_;
            }

            @Override
            public int getThumbnailsCount() {
                return this.thumbnails_.size();
            }

            @Override
            public String getThumbnails(int index) {
                return this.thumbnails_.get(index);
            }

            @Override
            public ByteString getThumbnailsBytes(int index) {
                return this.thumbnails_.getByteString(index);
            }

            public Builder setThumbnails(int index, String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.ensureThumbnailsIsMutable();
                this.thumbnails_.set(index, value);
                this.bitField0_ |= 0x100;
                this.onChanged();
                return this;
            }

            public Builder addThumbnails(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.ensureThumbnailsIsMutable();
                this.thumbnails_.add(value);
                this.bitField0_ |= 0x100;
                this.onChanged();
                return this;
            }

            public Builder addAllThumbnails(Iterable<String> values2) {
                this.ensureThumbnailsIsMutable();
                AbstractMessageLite.Builder.addAll(values2, this.thumbnails_);
                this.bitField0_ |= 0x100;
                this.onChanged();
                return this;
            }

            public Builder clearThumbnails() {
                this.thumbnails_ = LazyStringArrayList.emptyList();
                this.bitField0_ &= 0xFFFFFEFF;
                this.onChanged();
                return this;
            }

            public Builder addThumbnailsBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.ensureThumbnailsIsMutable();
                this.thumbnails_.add(value);
                this.bitField0_ |= 0x100;
                this.onChanged();
                return this;
            }

            @Override
            public int getItemType() {
                return this.itemType_;
            }

            public Builder setItemType(int value) {
                this.itemType_ = value;
                this.bitField0_ |= 0x200;
                this.onChanged();
                return this;
            }

            public Builder clearItemType() {
                this.bitField0_ &= 0xFFFFFDFF;
                this.itemType_ = 0;
                this.onChanged();
                return this;
            }

            @Override
            public long getItemConditionId() {
                return this.itemConditionId_;
            }

            public Builder setItemConditionId(long value) {
                this.itemConditionId_ = value;
                this.bitField0_ |= 0x400;
                this.onChanged();
                return this;
            }

            public Builder clearItemConditionId() {
                this.bitField0_ &= 0xFFFFFBFF;
                this.itemConditionId_ = 0L;
                this.onChanged();
                return this;
            }

            @Override
            public long getShippingPayerId() {
                return this.shippingPayerId_;
            }

            public Builder setShippingPayerId(long value) {
                this.shippingPayerId_ = value;
                this.bitField0_ |= 0x800;
                this.onChanged();
                return this;
            }

            public Builder clearShippingPayerId() {
                this.bitField0_ &= 0xFFFFF7FF;
                this.shippingPayerId_ = 0L;
                this.onChanged();
                return this;
            }

            @Override
            public String getItemSizes() {
                Object ref = this.itemSizes_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.itemSizes_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getItemSizesBytes() {
                Object ref = this.itemSizes_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.itemSizes_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setItemSizes(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.itemSizes_ = value;
                this.bitField0_ |= 0x1000;
                this.onChanged();
                return this;
            }

            public Builder clearItemSizes() {
                this.itemSizes_ = ItemContext.getDefaultInstance().getItemSizes();
                this.bitField0_ &= 0xFFFFEFFF;
                this.onChanged();
                return this;
            }

            public Builder setItemSizesBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.itemSizes_ = value;
                this.bitField0_ |= 0x1000;
                this.onChanged();
                return this;
            }

            @Override
            public String getItemBrand() {
                Object ref = this.itemBrand_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.itemBrand_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getItemBrandBytes() {
                Object ref = this.itemBrand_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.itemBrand_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setItemBrand(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.itemBrand_ = value;
                this.bitField0_ |= 0x2000;
                this.onChanged();
                return this;
            }

            public Builder clearItemBrand() {
                this.itemBrand_ = ItemContext.getDefaultInstance().getItemBrand();
                this.bitField0_ &= 0xFFFFDFFF;
                this.onChanged();
                return this;
            }

            public Builder setItemBrandBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.itemBrand_ = value;
                this.bitField0_ |= 0x2000;
                this.onChanged();
                return this;
            }

            @Override
            public String getItemPromotions() {
                Object ref = this.itemPromotions_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.itemPromotions_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getItemPromotionsBytes() {
                Object ref = this.itemPromotions_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.itemPromotions_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setItemPromotions(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.itemPromotions_ = value;
                this.bitField0_ |= 0x4000;
                this.onChanged();
                return this;
            }

            public Builder clearItemPromotions() {
                this.itemPromotions_ = ItemContext.getDefaultInstance().getItemPromotions();
                this.bitField0_ &= 0xFFFFBFFF;
                this.onChanged();
                return this;
            }

            public Builder setItemPromotionsBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.itemPromotions_ = value;
                this.bitField0_ |= 0x4000;
                this.onChanged();
                return this;
            }

            @Override
            public String getShopName() {
                Object ref = this.shopName_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.shopName_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getShopNameBytes() {
                Object ref = this.shopName_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.shopName_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setShopName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.shopName_ = value;
                this.bitField0_ |= 0x8000;
                this.onChanged();
                return this;
            }

            public Builder clearShopName() {
                this.shopName_ = ItemContext.getDefaultInstance().getShopName();
                this.bitField0_ &= 0xFFFF7FFF;
                this.onChanged();
                return this;
            }

            public Builder setShopNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.shopName_ = value;
                this.bitField0_ |= 0x8000;
                this.onChanged();
                return this;
            }

            @Override
            public String getItemSize() {
                Object ref = this.itemSize_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.itemSize_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getItemSizeBytes() {
                Object ref = this.itemSize_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.itemSize_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setItemSize(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.itemSize_ = value;
                this.bitField0_ |= 0x10000;
                this.onChanged();
                return this;
            }

            public Builder clearItemSize() {
                this.itemSize_ = ItemContext.getDefaultInstance().getItemSize();
                this.bitField0_ &= 0xFFFEFFFF;
                this.onChanged();
                return this;
            }

            public Builder setItemSizeBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ItemContext.checkByteStringIsUtf8(value);
                this.itemSize_ = value;
                this.bitField0_ |= 0x10000;
                this.onChanged();
                return this;
            }

            @Override
            public final Builder setUnknownFields(UnknownFieldSet unknownFields) {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            @Override
            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields) {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }
        }
    }

    public static interface ItemContextOrBuilder
    extends MessageOrBuilder {
        public String getId();

        public ByteString getIdBytes();

        public String getSellerId();

        public ByteString getSellerIdBytes();

        public String getBuyerId();

        public ByteString getBuyerIdBytes();

        public int getStatus();

        public String getName();

        public ByteString getNameBytes();

        public long getPrice();

        public long getCreated();

        public long getUpdated();

        public List<String> getThumbnailsList();

        public int getThumbnailsCount();

        public String getThumbnails(int var1);

        public ByteString getThumbnailsBytes(int var1);

        public int getItemType();

        public long getItemConditionId();

        public long getShippingPayerId();

        public String getItemSizes();

        public ByteString getItemSizesBytes();

        public String getItemBrand();

        public ByteString getItemBrandBytes();

        public String getItemPromotions();

        public ByteString getItemPromotionsBytes();

        public String getShopName();

        public ByteString getShopNameBytes();

        public String getItemSize();

        public ByteString getItemSizeBytes();
    }
}

