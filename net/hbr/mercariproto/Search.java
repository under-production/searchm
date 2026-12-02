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
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.TimestampProto;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class Search {
    private static final Descriptors.Descriptor internal_static_mercari_SearchCondition_SearchCondition_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_mercari_SearchCondition_SearchCondition_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_mercari_SearchCondition_SearchRequest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_mercari_SearchCondition_SearchRequest_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    private Search() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite registry) {
    }

    public static void registerAllExtensions(ExtensionRegistry registry) {
        Search.registerAllExtensions((ExtensionRegistryLite)registry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        String[] descriptorData = new String[]{"\n\fsearch.proto\u0012\u0017mercari.SearchCondition\u001a\u001fgoogle/protobuf/timestamp.proto\"\u00e7\u0002\n\u000fSearchCondition\u0012\u000f\n\u0007keyword\u0018\u0001 \u0001(\t\u0012\u0017\n\u000fexclude_keyword\u0018\u0002 \u0001(\t\u0012\u0012\n\nsort_field\u0018\u0003 \u0001(\u0005\u0012\r\n\u0005order\u0018\u0004 \u0001(\u0005\u0012\u000e\n\u0006status\u0018\u0005 \u0003(\u0005\u0012\u0011\n\tprice_min\u0018\t \u0001(\u0005\u0012\u0011\n\tprice_max\u0018\n \u0001(\u0005\u0012\u0016\n\u000eshipping_payer\u0018\f \u0003(\u0005\u0012\u0016\n\u000eitem_condition\u0018\u000b \u0003(\u0005\u0012\u0013\n\u000bcategory_id\u0018\u0011 \u0003(\u0005\u001a_\n\u000bPhoneNumber\u0012\u000e\n\u0006number\u0018\u0001 \u0001(\t\u0012@\n\u0004type\u0018\u0002 \u0001(\u000e22.mercari.SearchCondition.SearchCondition.PhoneType\"+\n\tPhoneType\u0012\n\n\u0006MOBILE\u0010\u0000\u0012\b\n\u0004HOME\u0010\u0001\u0012\b\n\u0004WORK\u0010\u0002\"\u00cf\u0001\n\rSearchRequest\u0012\u000f\n\u0007user_id\u0018\u0001 \u0001(\t\u0012\u0010\n\bpageSize\u0018\u0002 \u0001(\u0005\u0012\u0011\n\tpageToken\u0018\u0003 \u0001(\t\u0012\u0017\n\u000fsearchSessionId\u0018\u0004 \u0001(\t\u0012\u0014\n\findexRouting\u0018\u0005 \u0001(\u0005\u0012\u0016\n\u000ethumbnailTypes\u0018\u0006 \u0003(\u0005\u0012A\n\u000fsearchCondition\u0018\u0007 \u0001(\u000b2(.mercari.SearchCondition.SearchConditionB0\n\u0014net.hbr.mercariprotoZ\u0018.mercari;SearchConditionb\u0006proto3"};
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new Descriptors.FileDescriptor[]{TimestampProto.getDescriptor()});
        internal_static_mercari_SearchCondition_SearchCondition_descriptor = Search.getDescriptor().getMessageTypes().get(0);
        internal_static_mercari_SearchCondition_SearchCondition_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_mercari_SearchCondition_SearchCondition_descriptor, new String[]{"Keyword", "ExcludeKeyword", "SortField", "Order", "Status", "PriceMin", "PriceMax", "ShippingPayer", "ItemCondition", "CategoryId"});
        internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_descriptor = internal_static_mercari_SearchCondition_SearchCondition_descriptor.getNestedTypes().get(0);
        internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_descriptor, new String[]{"Number", "Type"});
        internal_static_mercari_SearchCondition_SearchRequest_descriptor = Search.getDescriptor().getMessageTypes().get(1);
        internal_static_mercari_SearchCondition_SearchRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_mercari_SearchCondition_SearchRequest_descriptor, new String[]{"UserId", "PageSize", "PageToken", "SearchSessionId", "IndexRouting", "ThumbnailTypes", "SearchCondition"});
        TimestampProto.getDescriptor();
    }

    public static final class SearchRequest
    extends GeneratedMessageV3
    implements SearchRequestOrBuilder {
        private static final long serialVersionUID = 0L;
        public static final int USER_ID_FIELD_NUMBER = 1;
        private volatile Object userId_ = "";
        public static final int PAGESIZE_FIELD_NUMBER = 2;
        private int pageSize_ = 0;
        public static final int PAGETOKEN_FIELD_NUMBER = 3;
        private volatile Object pageToken_ = "";
        public static final int SEARCHSESSIONID_FIELD_NUMBER = 4;
        private volatile Object searchSessionId_ = "";
        public static final int INDEXROUTING_FIELD_NUMBER = 5;
        private int indexRouting_ = 0;
        public static final int THUMBNAILTYPES_FIELD_NUMBER = 6;
        private Internal.IntList thumbnailTypes_;
        private int thumbnailTypesMemoizedSerializedSize = -1;
        public static final int SEARCHCONDITION_FIELD_NUMBER = 7;
        private SearchCondition searchCondition_;
        private byte memoizedIsInitialized = (byte)-1;
        private static final SearchRequest DEFAULT_INSTANCE = new SearchRequest();
        private static final Parser<SearchRequest> PARSER = new AbstractParser<SearchRequest>(){

            @Override
            public SearchRequest parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                Builder builder = SearchRequest.newBuilder();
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

        private SearchRequest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private SearchRequest() {
            this.userId_ = "";
            this.pageToken_ = "";
            this.searchSessionId_ = "";
            this.thumbnailTypes_ = SearchRequest.emptyIntList();
        }

        @Override
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused) {
            return new SearchRequest();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return internal_static_mercari_SearchCondition_SearchRequest_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return internal_static_mercari_SearchCondition_SearchRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(SearchRequest.class, Builder.class);
        }

        @Override
        public String getUserId() {
            Object ref = this.userId_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.userId_ = s;
            return s;
        }

        @Override
        public ByteString getUserIdBytes() {
            Object ref = this.userId_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.userId_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public int getPageSize() {
            return this.pageSize_;
        }

        @Override
        public String getPageToken() {
            Object ref = this.pageToken_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.pageToken_ = s;
            return s;
        }

        @Override
        public ByteString getPageTokenBytes() {
            Object ref = this.pageToken_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.pageToken_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public String getSearchSessionId() {
            Object ref = this.searchSessionId_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.searchSessionId_ = s;
            return s;
        }

        @Override
        public ByteString getSearchSessionIdBytes() {
            Object ref = this.searchSessionId_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.searchSessionId_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public int getIndexRouting() {
            return this.indexRouting_;
        }

        @Override
        public List<Integer> getThumbnailTypesList() {
            return this.thumbnailTypes_;
        }

        @Override
        public int getThumbnailTypesCount() {
            return this.thumbnailTypes_.size();
        }

        @Override
        public int getThumbnailTypes(int index) {
            return this.thumbnailTypes_.getInt(index);
        }

        @Override
        public boolean hasSearchCondition() {
            return this.searchCondition_ != null;
        }

        @Override
        public SearchCondition getSearchCondition() {
            return this.searchCondition_ == null ? SearchCondition.getDefaultInstance() : this.searchCondition_;
        }

        @Override
        public SearchConditionOrBuilder getSearchConditionOrBuilder() {
            return this.searchCondition_ == null ? SearchCondition.getDefaultInstance() : this.searchCondition_;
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
            this.getSerializedSize();
            if (!GeneratedMessageV3.isStringEmpty(this.userId_)) {
                GeneratedMessageV3.writeString(output, 1, this.userId_);
            }
            if (this.pageSize_ != 0) {
                output.writeInt32(2, this.pageSize_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.pageToken_)) {
                GeneratedMessageV3.writeString(output, 3, this.pageToken_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.searchSessionId_)) {
                GeneratedMessageV3.writeString(output, 4, this.searchSessionId_);
            }
            if (this.indexRouting_ != 0) {
                output.writeInt32(5, this.indexRouting_);
            }
            if (this.getThumbnailTypesList().size() > 0) {
                output.writeUInt32NoTag(50);
                output.writeUInt32NoTag(this.thumbnailTypesMemoizedSerializedSize);
            }
            for (int i = 0; i < this.thumbnailTypes_.size(); ++i) {
                output.writeInt32NoTag(this.thumbnailTypes_.getInt(i));
            }
            if (this.searchCondition_ != null) {
                output.writeMessage(7, this.getSearchCondition());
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
            if (!GeneratedMessageV3.isStringEmpty(this.userId_)) {
                size += GeneratedMessageV3.computeStringSize(1, this.userId_);
            }
            if (this.pageSize_ != 0) {
                size += CodedOutputStream.computeInt32Size(2, this.pageSize_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.pageToken_)) {
                size += GeneratedMessageV3.computeStringSize(3, this.pageToken_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.searchSessionId_)) {
                size += GeneratedMessageV3.computeStringSize(4, this.searchSessionId_);
            }
            if (this.indexRouting_ != 0) {
                size += CodedOutputStream.computeInt32Size(5, this.indexRouting_);
            }
            int dataSize = 0;
            for (int i = 0; i < this.thumbnailTypes_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.thumbnailTypes_.getInt(i));
            }
            size += dataSize;
            if (!this.getThumbnailTypesList().isEmpty()) {
                ++size;
                size += CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.thumbnailTypesMemoizedSerializedSize = dataSize;
            if (this.searchCondition_ != null) {
                size += CodedOutputStream.computeMessageSize(7, this.getSearchCondition());
            }
            this.memoizedSize = size += this.getUnknownFields().getSerializedSize();
            return size;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SearchRequest)) {
                return super.equals(obj);
            }
            SearchRequest other = (SearchRequest)obj;
            if (!this.getUserId().equals(other.getUserId())) {
                return false;
            }
            if (this.getPageSize() != other.getPageSize()) {
                return false;
            }
            if (!this.getPageToken().equals(other.getPageToken())) {
                return false;
            }
            if (!this.getSearchSessionId().equals(other.getSearchSessionId())) {
                return false;
            }
            if (this.getIndexRouting() != other.getIndexRouting()) {
                return false;
            }
            if (!this.getThumbnailTypesList().equals(other.getThumbnailTypesList())) {
                return false;
            }
            if (this.hasSearchCondition() != other.hasSearchCondition()) {
                return false;
            }
            if (this.hasSearchCondition() && !this.getSearchCondition().equals(other.getSearchCondition())) {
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
            hash = 19 * hash + SearchRequest.getDescriptor().hashCode();
            hash = 37 * hash + 1;
            hash = 53 * hash + this.getUserId().hashCode();
            hash = 37 * hash + 2;
            hash = 53 * hash + this.getPageSize();
            hash = 37 * hash + 3;
            hash = 53 * hash + this.getPageToken().hashCode();
            hash = 37 * hash + 4;
            hash = 53 * hash + this.getSearchSessionId().hashCode();
            hash = 37 * hash + 5;
            hash = 53 * hash + this.getIndexRouting();
            if (this.getThumbnailTypesCount() > 0) {
                hash = 37 * hash + 6;
                hash = 53 * hash + this.getThumbnailTypesList().hashCode();
            }
            if (this.hasSearchCondition()) {
                hash = 37 * hash + 7;
                hash = 53 * hash + this.getSearchCondition().hashCode();
            }
            this.memoizedHashCode = hash = 29 * hash + this.getUnknownFields().hashCode();
            return hash;
        }

        public static SearchRequest parseFrom(ByteBuffer data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchRequest parseFrom(ByteBuffer data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchRequest parseFrom(ByteString data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchRequest parseFrom(ByteString data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchRequest parseFrom(byte[] data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchRequest parseFrom(byte[] data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchRequest parseFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SearchRequest parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SearchRequest parseDelimitedFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static SearchRequest parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SearchRequest parseFrom(CodedInputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SearchRequest parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return SearchRequest.newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SearchRequest prototype) {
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

        public static SearchRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SearchRequest> parser() {
            return PARSER;
        }

        public Parser<SearchRequest> getParserForType() {
            return PARSER;
        }

        @Override
        public SearchRequest getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ Internal.IntList access$5700() {
            return SearchRequest.emptyIntList();
        }

        public static final class Builder
        extends GeneratedMessageV3.Builder<Builder>
        implements SearchRequestOrBuilder {
            private int bitField0_;
            private Object userId_ = "";
            private int pageSize_;
            private Object pageToken_ = "";
            private Object searchSessionId_ = "";
            private int indexRouting_;
            private Internal.IntList thumbnailTypes_ = SearchRequest.access$5700();
            private SearchCondition searchCondition_;
            private SingleFieldBuilderV3<SearchCondition, SearchCondition.Builder, SearchConditionOrBuilder> searchConditionBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return internal_static_mercari_SearchCondition_SearchRequest_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return internal_static_mercari_SearchCondition_SearchRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(SearchRequest.class, Builder.class);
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
                this.userId_ = "";
                this.pageSize_ = 0;
                this.pageToken_ = "";
                this.searchSessionId_ = "";
                this.indexRouting_ = 0;
                this.thumbnailTypes_ = SearchRequest.emptyIntList();
                this.searchCondition_ = null;
                if (this.searchConditionBuilder_ != null) {
                    this.searchConditionBuilder_.dispose();
                    this.searchConditionBuilder_ = null;
                }
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return internal_static_mercari_SearchCondition_SearchRequest_descriptor;
            }

            @Override
            public SearchRequest getDefaultInstanceForType() {
                return SearchRequest.getDefaultInstance();
            }

            @Override
            public SearchRequest build() {
                SearchRequest result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw Builder.newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SearchRequest buildPartial() {
                SearchRequest result = new SearchRequest(this);
                this.buildPartialRepeatedFields(result);
                if (this.bitField0_ != 0) {
                    this.buildPartial0(result);
                }
                this.onBuilt();
                return result;
            }

            private void buildPartialRepeatedFields(SearchRequest result) {
                if ((this.bitField0_ & 0x20) != 0) {
                    this.thumbnailTypes_.makeImmutable();
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                result.thumbnailTypes_ = this.thumbnailTypes_;
            }

            private void buildPartial0(SearchRequest result) {
                int from_bitField0_ = this.bitField0_;
                if ((from_bitField0_ & 1) != 0) {
                    result.userId_ = this.userId_;
                }
                if ((from_bitField0_ & 2) != 0) {
                    result.pageSize_ = this.pageSize_;
                }
                if ((from_bitField0_ & 4) != 0) {
                    result.pageToken_ = this.pageToken_;
                }
                if ((from_bitField0_ & 8) != 0) {
                    result.searchSessionId_ = this.searchSessionId_;
                }
                if ((from_bitField0_ & 0x10) != 0) {
                    result.indexRouting_ = this.indexRouting_;
                }
                if ((from_bitField0_ & 0x40) != 0) {
                    result.searchCondition_ = this.searchConditionBuilder_ == null ? this.searchCondition_ : this.searchConditionBuilder_.build();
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
                if (other instanceof SearchRequest) {
                    return this.mergeFrom((SearchRequest)other);
                }
                super.mergeFrom(other);
                return this;
            }

            public Builder mergeFrom(SearchRequest other) {
                if (other == SearchRequest.getDefaultInstance()) {
                    return this;
                }
                if (!other.getUserId().isEmpty()) {
                    this.userId_ = other.userId_;
                    this.bitField0_ |= 1;
                    this.onChanged();
                }
                if (other.getPageSize() != 0) {
                    this.setPageSize(other.getPageSize());
                }
                if (!other.getPageToken().isEmpty()) {
                    this.pageToken_ = other.pageToken_;
                    this.bitField0_ |= 4;
                    this.onChanged();
                }
                if (!other.getSearchSessionId().isEmpty()) {
                    this.searchSessionId_ = other.searchSessionId_;
                    this.bitField0_ |= 8;
                    this.onChanged();
                }
                if (other.getIndexRouting() != 0) {
                    this.setIndexRouting(other.getIndexRouting());
                }
                if (!other.thumbnailTypes_.isEmpty()) {
                    if (this.thumbnailTypes_.isEmpty()) {
                        this.thumbnailTypes_ = other.thumbnailTypes_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    } else {
                        this.ensureThumbnailTypesIsMutable();
                        this.thumbnailTypes_.addAll(other.thumbnailTypes_);
                    }
                    this.onChanged();
                }
                if (other.hasSearchCondition()) {
                    this.mergeSearchCondition(other.getSearchCondition());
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
                    block16: while (!done) {
                        int tag = input.readTag();
                        switch (tag) {
                            case 0: {
                                done = true;
                                continue block16;
                            }
                            case 10: {
                                this.userId_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                                continue block16;
                            }
                            case 16: {
                                this.pageSize_ = input.readInt32();
                                this.bitField0_ |= 2;
                                continue block16;
                            }
                            case 26: {
                                this.pageToken_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 4;
                                continue block16;
                            }
                            case 34: {
                                this.searchSessionId_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 8;
                                continue block16;
                            }
                            case 40: {
                                this.indexRouting_ = input.readInt32();
                                this.bitField0_ |= 0x10;
                                continue block16;
                            }
                            case 48: {
                                int v = input.readInt32();
                                this.ensureThumbnailTypesIsMutable();
                                this.thumbnailTypes_.addInt(v);
                                continue block16;
                            }
                            case 50: {
                                int length = input.readRawVarint32();
                                int limit = input.pushLimit(length);
                                this.ensureThumbnailTypesIsMutable();
                                while (input.getBytesUntilLimit() > 0) {
                                    this.thumbnailTypes_.addInt(input.readInt32());
                                }
                                input.popLimit(limit);
                                continue block16;
                            }
                            case 58: {
                                input.readMessage(this.getSearchConditionFieldBuilder().getBuilder(), extensionRegistry);
                                this.bitField0_ |= 0x40;
                                continue block16;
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
            public String getUserId() {
                Object ref = this.userId_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.userId_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getUserIdBytes() {
                Object ref = this.userId_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.userId_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setUserId(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.userId_ = value;
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder clearUserId() {
                this.userId_ = SearchRequest.getDefaultInstance().getUserId();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
                return this;
            }

            public Builder setUserIdBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                SearchRequest.checkByteStringIsUtf8(value);
                this.userId_ = value;
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            @Override
            public int getPageSize() {
                return this.pageSize_;
            }

            public Builder setPageSize(int value) {
                this.pageSize_ = value;
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            public Builder clearPageSize() {
                this.bitField0_ &= 0xFFFFFFFD;
                this.pageSize_ = 0;
                this.onChanged();
                return this;
            }

            @Override
            public String getPageToken() {
                Object ref = this.pageToken_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.pageToken_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getPageTokenBytes() {
                Object ref = this.pageToken_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.pageToken_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setPageToken(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.pageToken_ = value;
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            public Builder clearPageToken() {
                this.pageToken_ = SearchRequest.getDefaultInstance().getPageToken();
                this.bitField0_ &= 0xFFFFFFFB;
                this.onChanged();
                return this;
            }

            public Builder setPageTokenBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                SearchRequest.checkByteStringIsUtf8(value);
                this.pageToken_ = value;
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            @Override
            public String getSearchSessionId() {
                Object ref = this.searchSessionId_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.searchSessionId_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getSearchSessionIdBytes() {
                Object ref = this.searchSessionId_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.searchSessionId_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setSearchSessionId(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.searchSessionId_ = value;
                this.bitField0_ |= 8;
                this.onChanged();
                return this;
            }

            public Builder clearSearchSessionId() {
                this.searchSessionId_ = SearchRequest.getDefaultInstance().getSearchSessionId();
                this.bitField0_ &= 0xFFFFFFF7;
                this.onChanged();
                return this;
            }

            public Builder setSearchSessionIdBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                SearchRequest.checkByteStringIsUtf8(value);
                this.searchSessionId_ = value;
                this.bitField0_ |= 8;
                this.onChanged();
                return this;
            }

            @Override
            public int getIndexRouting() {
                return this.indexRouting_;
            }

            public Builder setIndexRouting(int value) {
                this.indexRouting_ = value;
                this.bitField0_ |= 0x10;
                this.onChanged();
                return this;
            }

            public Builder clearIndexRouting() {
                this.bitField0_ &= 0xFFFFFFEF;
                this.indexRouting_ = 0;
                this.onChanged();
                return this;
            }

            private void ensureThumbnailTypesIsMutable() {
                if ((this.bitField0_ & 0x20) == 0) {
                    this.thumbnailTypes_ = SearchRequest.mutableCopy(this.thumbnailTypes_);
                    this.bitField0_ |= 0x20;
                }
            }

            @Override
            public List<Integer> getThumbnailTypesList() {
                return (this.bitField0_ & 0x20) != 0 ? Collections.unmodifiableList(this.thumbnailTypes_) : this.thumbnailTypes_;
            }

            @Override
            public int getThumbnailTypesCount() {
                return this.thumbnailTypes_.size();
            }

            @Override
            public int getThumbnailTypes(int index) {
                return this.thumbnailTypes_.getInt(index);
            }

            public Builder setThumbnailTypes(int index, int value) {
                this.ensureThumbnailTypesIsMutable();
                this.thumbnailTypes_.setInt(index, value);
                this.onChanged();
                return this;
            }

            public Builder addThumbnailTypes(int value) {
                this.ensureThumbnailTypesIsMutable();
                this.thumbnailTypes_.addInt(value);
                this.onChanged();
                return this;
            }

            public Builder addAllThumbnailTypes(Iterable<? extends Integer> values2) {
                this.ensureThumbnailTypesIsMutable();
                AbstractMessageLite.Builder.addAll(values2, this.thumbnailTypes_);
                this.onChanged();
                return this;
            }

            public Builder clearThumbnailTypes() {
                this.thumbnailTypes_ = SearchRequest.emptyIntList();
                this.bitField0_ &= 0xFFFFFFDF;
                this.onChanged();
                return this;
            }

            @Override
            public boolean hasSearchCondition() {
                return (this.bitField0_ & 0x40) != 0;
            }

            @Override
            public SearchCondition getSearchCondition() {
                if (this.searchConditionBuilder_ == null) {
                    return this.searchCondition_ == null ? SearchCondition.getDefaultInstance() : this.searchCondition_;
                }
                return this.searchConditionBuilder_.getMessage();
            }

            public Builder setSearchCondition(SearchCondition value) {
                if (this.searchConditionBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.searchCondition_ = value;
                } else {
                    this.searchConditionBuilder_.setMessage(value);
                }
                this.bitField0_ |= 0x40;
                this.onChanged();
                return this;
            }

            public Builder setSearchCondition(SearchCondition.Builder builderForValue) {
                if (this.searchConditionBuilder_ == null) {
                    this.searchCondition_ = builderForValue.build();
                } else {
                    this.searchConditionBuilder_.setMessage(builderForValue.build());
                }
                this.bitField0_ |= 0x40;
                this.onChanged();
                return this;
            }

            public Builder mergeSearchCondition(SearchCondition value) {
                if (this.searchConditionBuilder_ == null) {
                    if ((this.bitField0_ & 0x40) != 0 && this.searchCondition_ != null && this.searchCondition_ != SearchCondition.getDefaultInstance()) {
                        this.getSearchConditionBuilder().mergeFrom(value);
                    } else {
                        this.searchCondition_ = value;
                    }
                } else {
                    this.searchConditionBuilder_.mergeFrom(value);
                }
                this.bitField0_ |= 0x40;
                this.onChanged();
                return this;
            }

            public Builder clearSearchCondition() {
                this.bitField0_ &= 0xFFFFFFBF;
                this.searchCondition_ = null;
                if (this.searchConditionBuilder_ != null) {
                    this.searchConditionBuilder_.dispose();
                    this.searchConditionBuilder_ = null;
                }
                this.onChanged();
                return this;
            }

            public SearchCondition.Builder getSearchConditionBuilder() {
                this.bitField0_ |= 0x40;
                this.onChanged();
                return this.getSearchConditionFieldBuilder().getBuilder();
            }

            @Override
            public SearchConditionOrBuilder getSearchConditionOrBuilder() {
                if (this.searchConditionBuilder_ != null) {
                    return this.searchConditionBuilder_.getMessageOrBuilder();
                }
                return this.searchCondition_ == null ? SearchCondition.getDefaultInstance() : this.searchCondition_;
            }

            private SingleFieldBuilderV3<SearchCondition, SearchCondition.Builder, SearchConditionOrBuilder> getSearchConditionFieldBuilder() {
                if (this.searchConditionBuilder_ == null) {
                    this.searchConditionBuilder_ = new SingleFieldBuilderV3(this.getSearchCondition(), this.getParentForChildren(), this.isClean());
                    this.searchCondition_ = null;
                }
                return this.searchConditionBuilder_;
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

    public static interface SearchRequestOrBuilder
    extends MessageOrBuilder {
        public String getUserId();

        public ByteString getUserIdBytes();

        public int getPageSize();

        public String getPageToken();

        public ByteString getPageTokenBytes();

        public String getSearchSessionId();

        public ByteString getSearchSessionIdBytes();

        public int getIndexRouting();

        public List<Integer> getThumbnailTypesList();

        public int getThumbnailTypesCount();

        public int getThumbnailTypes(int var1);

        public boolean hasSearchCondition();

        public SearchCondition getSearchCondition();

        public SearchConditionOrBuilder getSearchConditionOrBuilder();
    }

    public static final class SearchCondition
    extends GeneratedMessageV3
    implements SearchConditionOrBuilder {
        private static final long serialVersionUID = 0L;
        public static final int KEYWORD_FIELD_NUMBER = 1;
        private volatile Object keyword_ = "";
        public static final int EXCLUDE_KEYWORD_FIELD_NUMBER = 2;
        private volatile Object excludeKeyword_ = "";
        public static final int SORT_FIELD_FIELD_NUMBER = 3;
        private int sortField_ = 0;
        public static final int ORDER_FIELD_NUMBER = 4;
        private int order_ = 0;
        public static final int STATUS_FIELD_NUMBER = 5;
        private Internal.IntList status_;
        private int statusMemoizedSerializedSize = -1;
        public static final int PRICE_MIN_FIELD_NUMBER = 9;
        private int priceMin_ = 0;
        public static final int PRICE_MAX_FIELD_NUMBER = 10;
        private int priceMax_ = 0;
        public static final int SHIPPING_PAYER_FIELD_NUMBER = 12;
        private Internal.IntList shippingPayer_;
        private int shippingPayerMemoizedSerializedSize = -1;
        public static final int ITEM_CONDITION_FIELD_NUMBER = 11;
        private Internal.IntList itemCondition_;
        private int itemConditionMemoizedSerializedSize = -1;
        public static final int CATEGORY_ID_FIELD_NUMBER = 17;
        private Internal.IntList categoryId_;
        private int categoryIdMemoizedSerializedSize = -1;
        private byte memoizedIsInitialized = (byte)-1;
        private static final SearchCondition DEFAULT_INSTANCE = new SearchCondition();
        private static final Parser<SearchCondition> PARSER = new AbstractParser<SearchCondition>(){

            @Override
            public SearchCondition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                Builder builder = SearchCondition.newBuilder();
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

        private SearchCondition(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private SearchCondition() {
            this.keyword_ = "";
            this.excludeKeyword_ = "";
            this.status_ = SearchCondition.emptyIntList();
            this.shippingPayer_ = SearchCondition.emptyIntList();
            this.itemCondition_ = SearchCondition.emptyIntList();
            this.categoryId_ = SearchCondition.emptyIntList();
        }

        @Override
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused) {
            return new SearchCondition();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return internal_static_mercari_SearchCondition_SearchCondition_descriptor;
        }

        @Override
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return internal_static_mercari_SearchCondition_SearchCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(SearchCondition.class, Builder.class);
        }

        @Override
        public String getKeyword() {
            Object ref = this.keyword_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.keyword_ = s;
            return s;
        }

        @Override
        public ByteString getKeywordBytes() {
            Object ref = this.keyword_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.keyword_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public String getExcludeKeyword() {
            Object ref = this.excludeKeyword_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            this.excludeKeyword_ = s;
            return s;
        }

        @Override
        public ByteString getExcludeKeywordBytes() {
            Object ref = this.excludeKeyword_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.excludeKeyword_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        @Override
        public int getSortField() {
            return this.sortField_;
        }

        @Override
        public int getOrder() {
            return this.order_;
        }

        @Override
        public List<Integer> getStatusList() {
            return this.status_;
        }

        @Override
        public int getStatusCount() {
            return this.status_.size();
        }

        @Override
        public int getStatus(int index) {
            return this.status_.getInt(index);
        }

        @Override
        public int getPriceMin() {
            return this.priceMin_;
        }

        @Override
        public int getPriceMax() {
            return this.priceMax_;
        }

        @Override
        public List<Integer> getShippingPayerList() {
            return this.shippingPayer_;
        }

        @Override
        public int getShippingPayerCount() {
            return this.shippingPayer_.size();
        }

        @Override
        public int getShippingPayer(int index) {
            return this.shippingPayer_.getInt(index);
        }

        @Override
        public List<Integer> getItemConditionList() {
            return this.itemCondition_;
        }

        @Override
        public int getItemConditionCount() {
            return this.itemCondition_.size();
        }

        @Override
        public int getItemCondition(int index) {
            return this.itemCondition_.getInt(index);
        }

        @Override
        public List<Integer> getCategoryIdList() {
            return this.categoryId_;
        }

        @Override
        public int getCategoryIdCount() {
            return this.categoryId_.size();
        }

        @Override
        public int getCategoryId(int index) {
            return this.categoryId_.getInt(index);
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
            int i;
            this.getSerializedSize();
            if (!GeneratedMessageV3.isStringEmpty(this.keyword_)) {
                GeneratedMessageV3.writeString(output, 1, this.keyword_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.excludeKeyword_)) {
                GeneratedMessageV3.writeString(output, 2, this.excludeKeyword_);
            }
            if (this.sortField_ != 0) {
                output.writeInt32(3, this.sortField_);
            }
            if (this.order_ != 0) {
                output.writeInt32(4, this.order_);
            }
            if (this.getStatusList().size() > 0) {
                output.writeUInt32NoTag(42);
                output.writeUInt32NoTag(this.statusMemoizedSerializedSize);
            }
            for (i = 0; i < this.status_.size(); ++i) {
                output.writeInt32NoTag(this.status_.getInt(i));
            }
            if (this.priceMin_ != 0) {
                output.writeInt32(9, this.priceMin_);
            }
            if (this.priceMax_ != 0) {
                output.writeInt32(10, this.priceMax_);
            }
            if (this.getItemConditionList().size() > 0) {
                output.writeUInt32NoTag(90);
                output.writeUInt32NoTag(this.itemConditionMemoizedSerializedSize);
            }
            for (i = 0; i < this.itemCondition_.size(); ++i) {
                output.writeInt32NoTag(this.itemCondition_.getInt(i));
            }
            if (this.getShippingPayerList().size() > 0) {
                output.writeUInt32NoTag(98);
                output.writeUInt32NoTag(this.shippingPayerMemoizedSerializedSize);
            }
            for (i = 0; i < this.shippingPayer_.size(); ++i) {
                output.writeInt32NoTag(this.shippingPayer_.getInt(i));
            }
            if (this.getCategoryIdList().size() > 0) {
                output.writeUInt32NoTag(138);
                output.writeUInt32NoTag(this.categoryIdMemoizedSerializedSize);
            }
            for (i = 0; i < this.categoryId_.size(); ++i) {
                output.writeInt32NoTag(this.categoryId_.getInt(i));
            }
            this.getUnknownFields().writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int i;
            int size = this.memoizedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.keyword_)) {
                size += GeneratedMessageV3.computeStringSize(1, this.keyword_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.excludeKeyword_)) {
                size += GeneratedMessageV3.computeStringSize(2, this.excludeKeyword_);
            }
            if (this.sortField_ != 0) {
                size += CodedOutputStream.computeInt32Size(3, this.sortField_);
            }
            if (this.order_ != 0) {
                size += CodedOutputStream.computeInt32Size(4, this.order_);
            }
            int dataSize = 0;
            for (i = 0; i < this.status_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.status_.getInt(i));
            }
            size += dataSize;
            if (!this.getStatusList().isEmpty()) {
                ++size;
                size += CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.statusMemoizedSerializedSize = dataSize;
            if (this.priceMin_ != 0) {
                size += CodedOutputStream.computeInt32Size(9, this.priceMin_);
            }
            if (this.priceMax_ != 0) {
                size += CodedOutputStream.computeInt32Size(10, this.priceMax_);
            }
            dataSize = 0;
            for (i = 0; i < this.itemCondition_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.itemCondition_.getInt(i));
            }
            size += dataSize;
            if (!this.getItemConditionList().isEmpty()) {
                ++size;
                size += CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.itemConditionMemoizedSerializedSize = dataSize;
            dataSize = 0;
            for (i = 0; i < this.shippingPayer_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.shippingPayer_.getInt(i));
            }
            size += dataSize;
            if (!this.getShippingPayerList().isEmpty()) {
                ++size;
                size += CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.shippingPayerMemoizedSerializedSize = dataSize;
            dataSize = 0;
            for (i = 0; i < this.categoryId_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.categoryId_.getInt(i));
            }
            size += dataSize;
            if (!this.getCategoryIdList().isEmpty()) {
                size += 2;
                size += CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.categoryIdMemoizedSerializedSize = dataSize;
            this.memoizedSize = size += this.getUnknownFields().getSerializedSize();
            return size;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SearchCondition)) {
                return super.equals(obj);
            }
            SearchCondition other = (SearchCondition)obj;
            if (!this.getKeyword().equals(other.getKeyword())) {
                return false;
            }
            if (!this.getExcludeKeyword().equals(other.getExcludeKeyword())) {
                return false;
            }
            if (this.getSortField() != other.getSortField()) {
                return false;
            }
            if (this.getOrder() != other.getOrder()) {
                return false;
            }
            if (!this.getStatusList().equals(other.getStatusList())) {
                return false;
            }
            if (this.getPriceMin() != other.getPriceMin()) {
                return false;
            }
            if (this.getPriceMax() != other.getPriceMax()) {
                return false;
            }
            if (!this.getShippingPayerList().equals(other.getShippingPayerList())) {
                return false;
            }
            if (!this.getItemConditionList().equals(other.getItemConditionList())) {
                return false;
            }
            if (!this.getCategoryIdList().equals(other.getCategoryIdList())) {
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
            hash = 19 * hash + SearchCondition.getDescriptor().hashCode();
            hash = 37 * hash + 1;
            hash = 53 * hash + this.getKeyword().hashCode();
            hash = 37 * hash + 2;
            hash = 53 * hash + this.getExcludeKeyword().hashCode();
            hash = 37 * hash + 3;
            hash = 53 * hash + this.getSortField();
            hash = 37 * hash + 4;
            hash = 53 * hash + this.getOrder();
            if (this.getStatusCount() > 0) {
                hash = 37 * hash + 5;
                hash = 53 * hash + this.getStatusList().hashCode();
            }
            hash = 37 * hash + 9;
            hash = 53 * hash + this.getPriceMin();
            hash = 37 * hash + 10;
            hash = 53 * hash + this.getPriceMax();
            if (this.getShippingPayerCount() > 0) {
                hash = 37 * hash + 12;
                hash = 53 * hash + this.getShippingPayerList().hashCode();
            }
            if (this.getItemConditionCount() > 0) {
                hash = 37 * hash + 11;
                hash = 53 * hash + this.getItemConditionList().hashCode();
            }
            if (this.getCategoryIdCount() > 0) {
                hash = 37 * hash + 17;
                hash = 53 * hash + this.getCategoryIdList().hashCode();
            }
            this.memoizedHashCode = hash = 29 * hash + this.getUnknownFields().hashCode();
            return hash;
        }

        public static SearchCondition parseFrom(ByteBuffer data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchCondition parseFrom(ByteBuffer data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchCondition parseFrom(ByteString data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchCondition parseFrom(ByteString data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchCondition parseFrom(byte[] data2) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2);
        }

        public static SearchCondition parseFrom(byte[] data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data2, extensionRegistry);
        }

        public static SearchCondition parseFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SearchCondition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SearchCondition parseDelimitedFrom(InputStream input) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static SearchCondition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SearchCondition parseFrom(CodedInputStream input) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SearchCondition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return SearchCondition.newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SearchCondition prototype) {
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

        public static SearchCondition getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SearchCondition> parser() {
            return PARSER;
        }

        public Parser<SearchCondition> getParserForType() {
            return PARSER;
        }

        @Override
        public SearchCondition getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ Internal.IntList access$2900() {
            return SearchCondition.emptyIntList();
        }

        static /* synthetic */ Internal.IntList access$3200() {
            return SearchCondition.emptyIntList();
        }

        static /* synthetic */ Internal.IntList access$3500() {
            return SearchCondition.emptyIntList();
        }

        static /* synthetic */ Internal.IntList access$3800() {
            return SearchCondition.emptyIntList();
        }

        public static final class Builder
        extends GeneratedMessageV3.Builder<Builder>
        implements SearchConditionOrBuilder {
            private int bitField0_;
            private Object keyword_ = "";
            private Object excludeKeyword_ = "";
            private int sortField_;
            private int order_;
            private Internal.IntList status_ = SearchCondition.access$2900();
            private int priceMin_;
            private int priceMax_;
            private Internal.IntList shippingPayer_ = SearchCondition.access$3200();
            private Internal.IntList itemCondition_ = SearchCondition.access$3500();
            private Internal.IntList categoryId_ = SearchCondition.access$3800();

            public static final Descriptors.Descriptor getDescriptor() {
                return internal_static_mercari_SearchCondition_SearchCondition_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return internal_static_mercari_SearchCondition_SearchCondition_fieldAccessorTable.ensureFieldAccessorsInitialized(SearchCondition.class, Builder.class);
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
                this.keyword_ = "";
                this.excludeKeyword_ = "";
                this.sortField_ = 0;
                this.order_ = 0;
                this.status_ = SearchCondition.emptyIntList();
                this.priceMin_ = 0;
                this.priceMax_ = 0;
                this.shippingPayer_ = SearchCondition.emptyIntList();
                this.itemCondition_ = SearchCondition.emptyIntList();
                this.categoryId_ = SearchCondition.emptyIntList();
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return internal_static_mercari_SearchCondition_SearchCondition_descriptor;
            }

            @Override
            public SearchCondition getDefaultInstanceForType() {
                return SearchCondition.getDefaultInstance();
            }

            @Override
            public SearchCondition build() {
                SearchCondition result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw Builder.newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SearchCondition buildPartial() {
                SearchCondition result = new SearchCondition(this);
                this.buildPartialRepeatedFields(result);
                if (this.bitField0_ != 0) {
                    this.buildPartial0(result);
                }
                this.onBuilt();
                return result;
            }

            private void buildPartialRepeatedFields(SearchCondition result) {
                if ((this.bitField0_ & 0x10) != 0) {
                    this.status_.makeImmutable();
                    this.bitField0_ &= 0xFFFFFFEF;
                }
                result.status_ = this.status_;
                if ((this.bitField0_ & 0x80) != 0) {
                    this.shippingPayer_.makeImmutable();
                    this.bitField0_ &= 0xFFFFFF7F;
                }
                result.shippingPayer_ = this.shippingPayer_;
                if ((this.bitField0_ & 0x100) != 0) {
                    this.itemCondition_.makeImmutable();
                    this.bitField0_ &= 0xFFFFFEFF;
                }
                result.itemCondition_ = this.itemCondition_;
                if ((this.bitField0_ & 0x200) != 0) {
                    this.categoryId_.makeImmutable();
                    this.bitField0_ &= 0xFFFFFDFF;
                }
                result.categoryId_ = this.categoryId_;
            }

            private void buildPartial0(SearchCondition result) {
                int from_bitField0_ = this.bitField0_;
                if ((from_bitField0_ & 1) != 0) {
                    result.keyword_ = this.keyword_;
                }
                if ((from_bitField0_ & 2) != 0) {
                    result.excludeKeyword_ = this.excludeKeyword_;
                }
                if ((from_bitField0_ & 4) != 0) {
                    result.sortField_ = this.sortField_;
                }
                if ((from_bitField0_ & 8) != 0) {
                    result.order_ = this.order_;
                }
                if ((from_bitField0_ & 0x20) != 0) {
                    result.priceMin_ = this.priceMin_;
                }
                if ((from_bitField0_ & 0x40) != 0) {
                    result.priceMax_ = this.priceMax_;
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
                if (other instanceof SearchCondition) {
                    return this.mergeFrom((SearchCondition)other);
                }
                super.mergeFrom(other);
                return this;
            }

            public Builder mergeFrom(SearchCondition other) {
                if (other == SearchCondition.getDefaultInstance()) {
                    return this;
                }
                if (!other.getKeyword().isEmpty()) {
                    this.keyword_ = other.keyword_;
                    this.bitField0_ |= 1;
                    this.onChanged();
                }
                if (!other.getExcludeKeyword().isEmpty()) {
                    this.excludeKeyword_ = other.excludeKeyword_;
                    this.bitField0_ |= 2;
                    this.onChanged();
                }
                if (other.getSortField() != 0) {
                    this.setSortField(other.getSortField());
                }
                if (other.getOrder() != 0) {
                    this.setOrder(other.getOrder());
                }
                if (!other.status_.isEmpty()) {
                    if (this.status_.isEmpty()) {
                        this.status_ = other.status_;
                        this.bitField0_ &= 0xFFFFFFEF;
                    } else {
                        this.ensureStatusIsMutable();
                        this.status_.addAll(other.status_);
                    }
                    this.onChanged();
                }
                if (other.getPriceMin() != 0) {
                    this.setPriceMin(other.getPriceMin());
                }
                if (other.getPriceMax() != 0) {
                    this.setPriceMax(other.getPriceMax());
                }
                if (!other.shippingPayer_.isEmpty()) {
                    if (this.shippingPayer_.isEmpty()) {
                        this.shippingPayer_ = other.shippingPayer_;
                        this.bitField0_ &= 0xFFFFFF7F;
                    } else {
                        this.ensureShippingPayerIsMutable();
                        this.shippingPayer_.addAll(other.shippingPayer_);
                    }
                    this.onChanged();
                }
                if (!other.itemCondition_.isEmpty()) {
                    if (this.itemCondition_.isEmpty()) {
                        this.itemCondition_ = other.itemCondition_;
                        this.bitField0_ &= 0xFFFFFEFF;
                    } else {
                        this.ensureItemConditionIsMutable();
                        this.itemCondition_.addAll(other.itemCondition_);
                    }
                    this.onChanged();
                }
                if (!other.categoryId_.isEmpty()) {
                    if (this.categoryId_.isEmpty()) {
                        this.categoryId_ = other.categoryId_;
                        this.bitField0_ &= 0xFFFFFDFF;
                    } else {
                        this.ensureCategoryIdIsMutable();
                        this.categoryId_.addAll(other.categoryId_);
                    }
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
                    block22: while (!done) {
                        int tag = input.readTag();
                        switch (tag) {
                            case 0: {
                                done = true;
                                continue block22;
                            }
                            case 10: {
                                this.keyword_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                                continue block22;
                            }
                            case 18: {
                                this.excludeKeyword_ = input.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                                continue block22;
                            }
                            case 24: {
                                this.sortField_ = input.readInt32();
                                this.bitField0_ |= 4;
                                continue block22;
                            }
                            case 32: {
                                this.order_ = input.readInt32();
                                this.bitField0_ |= 8;
                                continue block22;
                            }
                            case 40: {
                                int v = input.readInt32();
                                this.ensureStatusIsMutable();
                                this.status_.addInt(v);
                                continue block22;
                            }
                            case 42: {
                                int length = input.readRawVarint32();
                                int limit = input.pushLimit(length);
                                this.ensureStatusIsMutable();
                                while (input.getBytesUntilLimit() > 0) {
                                    this.status_.addInt(input.readInt32());
                                }
                                input.popLimit(limit);
                                continue block22;
                            }
                            case 72: {
                                this.priceMin_ = input.readInt32();
                                this.bitField0_ |= 0x20;
                                continue block22;
                            }
                            case 80: {
                                this.priceMax_ = input.readInt32();
                                this.bitField0_ |= 0x40;
                                continue block22;
                            }
                            case 88: {
                                int v = input.readInt32();
                                this.ensureItemConditionIsMutable();
                                this.itemCondition_.addInt(v);
                                continue block22;
                            }
                            case 90: {
                                int length = input.readRawVarint32();
                                int limit = input.pushLimit(length);
                                this.ensureItemConditionIsMutable();
                                while (input.getBytesUntilLimit() > 0) {
                                    this.itemCondition_.addInt(input.readInt32());
                                }
                                input.popLimit(limit);
                                continue block22;
                            }
                            case 96: {
                                int v = input.readInt32();
                                this.ensureShippingPayerIsMutable();
                                this.shippingPayer_.addInt(v);
                                continue block22;
                            }
                            case 98: {
                                int length = input.readRawVarint32();
                                int limit = input.pushLimit(length);
                                this.ensureShippingPayerIsMutable();
                                while (input.getBytesUntilLimit() > 0) {
                                    this.shippingPayer_.addInt(input.readInt32());
                                }
                                input.popLimit(limit);
                                continue block22;
                            }
                            case 136: {
                                int v = input.readInt32();
                                this.ensureCategoryIdIsMutable();
                                this.categoryId_.addInt(v);
                                continue block22;
                            }
                            case 138: {
                                int length = input.readRawVarint32();
                                int limit = input.pushLimit(length);
                                this.ensureCategoryIdIsMutable();
                                while (input.getBytesUntilLimit() > 0) {
                                    this.categoryId_.addInt(input.readInt32());
                                }
                                input.popLimit(limit);
                                continue block22;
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
            public String getKeyword() {
                Object ref = this.keyword_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.keyword_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getKeywordBytes() {
                Object ref = this.keyword_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.keyword_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setKeyword(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.keyword_ = value;
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            public Builder clearKeyword() {
                this.keyword_ = SearchCondition.getDefaultInstance().getKeyword();
                this.bitField0_ &= 0xFFFFFFFE;
                this.onChanged();
                return this;
            }

            public Builder setKeywordBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                SearchCondition.checkByteStringIsUtf8(value);
                this.keyword_ = value;
                this.bitField0_ |= 1;
                this.onChanged();
                return this;
            }

            @Override
            public String getExcludeKeyword() {
                Object ref = this.excludeKeyword_;
                if (!(ref instanceof String)) {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    this.excludeKeyword_ = s;
                    return s;
                }
                return (String)ref;
            }

            @Override
            public ByteString getExcludeKeywordBytes() {
                Object ref = this.excludeKeyword_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.excludeKeyword_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            public Builder setExcludeKeyword(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                this.excludeKeyword_ = value;
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            public Builder clearExcludeKeyword() {
                this.excludeKeyword_ = SearchCondition.getDefaultInstance().getExcludeKeyword();
                this.bitField0_ &= 0xFFFFFFFD;
                this.onChanged();
                return this;
            }

            public Builder setExcludeKeywordBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                SearchCondition.checkByteStringIsUtf8(value);
                this.excludeKeyword_ = value;
                this.bitField0_ |= 2;
                this.onChanged();
                return this;
            }

            @Override
            public int getSortField() {
                return this.sortField_;
            }

            public Builder setSortField(int value) {
                this.sortField_ = value;
                this.bitField0_ |= 4;
                this.onChanged();
                return this;
            }

            public Builder clearSortField() {
                this.bitField0_ &= 0xFFFFFFFB;
                this.sortField_ = 0;
                this.onChanged();
                return this;
            }

            @Override
            public int getOrder() {
                return this.order_;
            }

            public Builder setOrder(int value) {
                this.order_ = value;
                this.bitField0_ |= 8;
                this.onChanged();
                return this;
            }

            public Builder clearOrder() {
                this.bitField0_ &= 0xFFFFFFF7;
                this.order_ = 0;
                this.onChanged();
                return this;
            }

            private void ensureStatusIsMutable() {
                if ((this.bitField0_ & 0x10) == 0) {
                    this.status_ = SearchCondition.mutableCopy(this.status_);
                    this.bitField0_ |= 0x10;
                }
            }

            @Override
            public List<Integer> getStatusList() {
                return (this.bitField0_ & 0x10) != 0 ? Collections.unmodifiableList(this.status_) : this.status_;
            }

            @Override
            public int getStatusCount() {
                return this.status_.size();
            }

            @Override
            public int getStatus(int index) {
                return this.status_.getInt(index);
            }

            public Builder setStatus(int index, int value) {
                this.ensureStatusIsMutable();
                this.status_.setInt(index, value);
                this.onChanged();
                return this;
            }

            public Builder addStatus(int value) {
                this.ensureStatusIsMutable();
                this.status_.addInt(value);
                this.onChanged();
                return this;
            }

            public Builder addAllStatus(Iterable<? extends Integer> values2) {
                this.ensureStatusIsMutable();
                AbstractMessageLite.Builder.addAll(values2, this.status_);
                this.onChanged();
                return this;
            }

            public Builder clearStatus() {
                this.status_ = SearchCondition.emptyIntList();
                this.bitField0_ &= 0xFFFFFFEF;
                this.onChanged();
                return this;
            }

            @Override
            public int getPriceMin() {
                return this.priceMin_;
            }

            public Builder setPriceMin(int value) {
                this.priceMin_ = value;
                this.bitField0_ |= 0x20;
                this.onChanged();
                return this;
            }

            public Builder clearPriceMin() {
                this.bitField0_ &= 0xFFFFFFDF;
                this.priceMin_ = 0;
                this.onChanged();
                return this;
            }

            @Override
            public int getPriceMax() {
                return this.priceMax_;
            }

            public Builder setPriceMax(int value) {
                this.priceMax_ = value;
                this.bitField0_ |= 0x40;
                this.onChanged();
                return this;
            }

            public Builder clearPriceMax() {
                this.bitField0_ &= 0xFFFFFFBF;
                this.priceMax_ = 0;
                this.onChanged();
                return this;
            }

            private void ensureShippingPayerIsMutable() {
                if ((this.bitField0_ & 0x80) == 0) {
                    this.shippingPayer_ = SearchCondition.mutableCopy(this.shippingPayer_);
                    this.bitField0_ |= 0x80;
                }
            }

            @Override
            public List<Integer> getShippingPayerList() {
                return (this.bitField0_ & 0x80) != 0 ? Collections.unmodifiableList(this.shippingPayer_) : this.shippingPayer_;
            }

            @Override
            public int getShippingPayerCount() {
                return this.shippingPayer_.size();
            }

            @Override
            public int getShippingPayer(int index) {
                return this.shippingPayer_.getInt(index);
            }

            public Builder setShippingPayer(int index, int value) {
                this.ensureShippingPayerIsMutable();
                this.shippingPayer_.setInt(index, value);
                this.onChanged();
                return this;
            }

            public Builder addShippingPayer(int value) {
                this.ensureShippingPayerIsMutable();
                this.shippingPayer_.addInt(value);
                this.onChanged();
                return this;
            }

            public Builder addAllShippingPayer(Iterable<? extends Integer> values2) {
                this.ensureShippingPayerIsMutable();
                AbstractMessageLite.Builder.addAll(values2, this.shippingPayer_);
                this.onChanged();
                return this;
            }

            public Builder clearShippingPayer() {
                this.shippingPayer_ = SearchCondition.emptyIntList();
                this.bitField0_ &= 0xFFFFFF7F;
                this.onChanged();
                return this;
            }

            private void ensureItemConditionIsMutable() {
                if ((this.bitField0_ & 0x100) == 0) {
                    this.itemCondition_ = SearchCondition.mutableCopy(this.itemCondition_);
                    this.bitField0_ |= 0x100;
                }
            }

            @Override
            public List<Integer> getItemConditionList() {
                return (this.bitField0_ & 0x100) != 0 ? Collections.unmodifiableList(this.itemCondition_) : this.itemCondition_;
            }

            @Override
            public int getItemConditionCount() {
                return this.itemCondition_.size();
            }

            @Override
            public int getItemCondition(int index) {
                return this.itemCondition_.getInt(index);
            }

            public Builder setItemCondition(int index, int value) {
                this.ensureItemConditionIsMutable();
                this.itemCondition_.setInt(index, value);
                this.onChanged();
                return this;
            }

            public Builder addItemCondition(int value) {
                this.ensureItemConditionIsMutable();
                this.itemCondition_.addInt(value);
                this.onChanged();
                return this;
            }

            public Builder addAllItemCondition(Iterable<? extends Integer> values2) {
                this.ensureItemConditionIsMutable();
                AbstractMessageLite.Builder.addAll(values2, this.itemCondition_);
                this.onChanged();
                return this;
            }

            public Builder clearItemCondition() {
                this.itemCondition_ = SearchCondition.emptyIntList();
                this.bitField0_ &= 0xFFFFFEFF;
                this.onChanged();
                return this;
            }

            private void ensureCategoryIdIsMutable() {
                if ((this.bitField0_ & 0x200) == 0) {
                    this.categoryId_ = SearchCondition.mutableCopy(this.categoryId_);
                    this.bitField0_ |= 0x200;
                }
            }

            @Override
            public List<Integer> getCategoryIdList() {
                return (this.bitField0_ & 0x200) != 0 ? Collections.unmodifiableList(this.categoryId_) : this.categoryId_;
            }

            @Override
            public int getCategoryIdCount() {
                return this.categoryId_.size();
            }

            @Override
            public int getCategoryId(int index) {
                return this.categoryId_.getInt(index);
            }

            public Builder setCategoryId(int index, int value) {
                this.ensureCategoryIdIsMutable();
                this.categoryId_.setInt(index, value);
                this.onChanged();
                return this;
            }

            public Builder addCategoryId(int value) {
                this.ensureCategoryIdIsMutable();
                this.categoryId_.addInt(value);
                this.onChanged();
                return this;
            }

            public Builder addAllCategoryId(Iterable<? extends Integer> values2) {
                this.ensureCategoryIdIsMutable();
                AbstractMessageLite.Builder.addAll(values2, this.categoryId_);
                this.onChanged();
                return this;
            }

            public Builder clearCategoryId() {
                this.categoryId_ = SearchCondition.emptyIntList();
                this.bitField0_ &= 0xFFFFFDFF;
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

        public static final class PhoneNumber
        extends GeneratedMessageV3
        implements PhoneNumberOrBuilder {
            private static final long serialVersionUID = 0L;
            public static final int NUMBER_FIELD_NUMBER = 1;
            private volatile Object number_ = "";
            public static final int TYPE_FIELD_NUMBER = 2;
            private int type_ = 0;
            private byte memoizedIsInitialized = (byte)-1;
            private static final PhoneNumber DEFAULT_INSTANCE = new PhoneNumber();
            private static final Parser<PhoneNumber> PARSER = new AbstractParser<PhoneNumber>(){

                @Override
                public PhoneNumber parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    Builder builder = PhoneNumber.newBuilder();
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

            private PhoneNumber(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
            }

            private PhoneNumber() {
                this.number_ = "";
                this.type_ = 0;
            }

            @Override
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused) {
                return new PhoneNumber();
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_descriptor;
            }

            @Override
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_fieldAccessorTable.ensureFieldAccessorsInitialized(PhoneNumber.class, Builder.class);
            }

            @Override
            public String getNumber() {
                Object ref = this.number_;
                if (ref instanceof String) {
                    return (String)ref;
                }
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                this.number_ = s;
                return s;
            }

            @Override
            public ByteString getNumberBytes() {
                Object ref = this.number_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    this.number_ = b;
                    return b;
                }
                return (ByteString)ref;
            }

            @Override
            public int getTypeValue() {
                return this.type_;
            }

            @Override
            public PhoneType getType() {
                PhoneType result = PhoneType.forNumber(this.type_);
                return result == null ? PhoneType.UNRECOGNIZED : result;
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
                if (!GeneratedMessageV3.isStringEmpty(this.number_)) {
                    GeneratedMessageV3.writeString(output, 1, this.number_);
                }
                if (this.type_ != PhoneType.MOBILE.getNumber()) {
                    output.writeEnum(2, this.type_);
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
                if (!GeneratedMessageV3.isStringEmpty(this.number_)) {
                    size += GeneratedMessageV3.computeStringSize(1, this.number_);
                }
                if (this.type_ != PhoneType.MOBILE.getNumber()) {
                    size += CodedOutputStream.computeEnumSize(2, this.type_);
                }
                this.memoizedSize = size += this.getUnknownFields().getSerializedSize();
                return size;
            }

            @Override
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof PhoneNumber)) {
                    return super.equals(obj);
                }
                PhoneNumber other = (PhoneNumber)obj;
                if (!this.getNumber().equals(other.getNumber())) {
                    return false;
                }
                if (this.type_ != other.type_) {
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
                hash = 19 * hash + PhoneNumber.getDescriptor().hashCode();
                hash = 37 * hash + 1;
                hash = 53 * hash + this.getNumber().hashCode();
                hash = 37 * hash + 2;
                hash = 53 * hash + this.type_;
                this.memoizedHashCode = hash = 29 * hash + this.getUnknownFields().hashCode();
                return hash;
            }

            public static PhoneNumber parseFrom(ByteBuffer data2) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(data2);
            }

            public static PhoneNumber parseFrom(ByteBuffer data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(data2, extensionRegistry);
            }

            public static PhoneNumber parseFrom(ByteString data2) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(data2);
            }

            public static PhoneNumber parseFrom(ByteString data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(data2, extensionRegistry);
            }

            public static PhoneNumber parseFrom(byte[] data2) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(data2);
            }

            public static PhoneNumber parseFrom(byte[] data2, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(data2, extensionRegistry);
            }

            public static PhoneNumber parseFrom(InputStream input) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, input);
            }

            public static PhoneNumber parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
            }

            public static PhoneNumber parseDelimitedFrom(InputStream input) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
            }

            public static PhoneNumber parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
            }

            public static PhoneNumber parseFrom(CodedInputStream input) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, input);
            }

            public static PhoneNumber parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
            }

            @Override
            public Builder newBuilderForType() {
                return PhoneNumber.newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(PhoneNumber prototype) {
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

            public static PhoneNumber getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<PhoneNumber> parser() {
                return PARSER;
            }

            public Parser<PhoneNumber> getParserForType() {
                return PARSER;
            }

            @Override
            public PhoneNumber getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            public static final class Builder
            extends GeneratedMessageV3.Builder<Builder>
            implements PhoneNumberOrBuilder {
                private int bitField0_;
                private Object number_ = "";
                private int type_ = 0;

                public static final Descriptors.Descriptor getDescriptor() {
                    return internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_descriptor;
                }

                @Override
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_fieldAccessorTable.ensureFieldAccessorsInitialized(PhoneNumber.class, Builder.class);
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
                    this.number_ = "";
                    this.type_ = 0;
                    return this;
                }

                @Override
                public Descriptors.Descriptor getDescriptorForType() {
                    return internal_static_mercari_SearchCondition_SearchCondition_PhoneNumber_descriptor;
                }

                @Override
                public PhoneNumber getDefaultInstanceForType() {
                    return PhoneNumber.getDefaultInstance();
                }

                @Override
                public PhoneNumber build() {
                    PhoneNumber result = this.buildPartial();
                    if (!result.isInitialized()) {
                        throw Builder.newUninitializedMessageException(result);
                    }
                    return result;
                }

                @Override
                public PhoneNumber buildPartial() {
                    PhoneNumber result = new PhoneNumber(this);
                    if (this.bitField0_ != 0) {
                        this.buildPartial0(result);
                    }
                    this.onBuilt();
                    return result;
                }

                private void buildPartial0(PhoneNumber result) {
                    int from_bitField0_ = this.bitField0_;
                    if ((from_bitField0_ & 1) != 0) {
                        result.number_ = this.number_;
                    }
                    if ((from_bitField0_ & 2) != 0) {
                        result.type_ = this.type_;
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
                    if (other instanceof PhoneNumber) {
                        return this.mergeFrom((PhoneNumber)other);
                    }
                    super.mergeFrom(other);
                    return this;
                }

                public Builder mergeFrom(PhoneNumber other) {
                    if (other == PhoneNumber.getDefaultInstance()) {
                        return this;
                    }
                    if (!other.getNumber().isEmpty()) {
                        this.number_ = other.number_;
                        this.bitField0_ |= 1;
                        this.onChanged();
                    }
                    if (other.type_ != 0) {
                        this.setTypeValue(other.getTypeValue());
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
                                    this.number_ = input.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                    continue block10;
                                }
                                case 16: {
                                    this.type_ = input.readEnum();
                                    this.bitField0_ |= 2;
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
                public String getNumber() {
                    Object ref = this.number_;
                    if (!(ref instanceof String)) {
                        ByteString bs = (ByteString)ref;
                        String s = bs.toStringUtf8();
                        this.number_ = s;
                        return s;
                    }
                    return (String)ref;
                }

                @Override
                public ByteString getNumberBytes() {
                    Object ref = this.number_;
                    if (ref instanceof String) {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        this.number_ = b;
                        return b;
                    }
                    return (ByteString)ref;
                }

                public Builder setNumber(String value) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.number_ = value;
                    this.bitField0_ |= 1;
                    this.onChanged();
                    return this;
                }

                public Builder clearNumber() {
                    this.number_ = PhoneNumber.getDefaultInstance().getNumber();
                    this.bitField0_ &= 0xFFFFFFFE;
                    this.onChanged();
                    return this;
                }

                public Builder setNumberBytes(ByteString value) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    PhoneNumber.checkByteStringIsUtf8(value);
                    this.number_ = value;
                    this.bitField0_ |= 1;
                    this.onChanged();
                    return this;
                }

                @Override
                public int getTypeValue() {
                    return this.type_;
                }

                public Builder setTypeValue(int value) {
                    this.type_ = value;
                    this.bitField0_ |= 2;
                    this.onChanged();
                    return this;
                }

                @Override
                public PhoneType getType() {
                    PhoneType result = PhoneType.forNumber(this.type_);
                    return result == null ? PhoneType.UNRECOGNIZED : result;
                }

                public Builder setType(PhoneType value) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    this.bitField0_ |= 2;
                    this.type_ = value.getNumber();
                    this.onChanged();
                    return this;
                }

                public Builder clearType() {
                    this.bitField0_ &= 0xFFFFFFFD;
                    this.type_ = 0;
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

        public static interface PhoneNumberOrBuilder
        extends MessageOrBuilder {
            public String getNumber();

            public ByteString getNumberBytes();

            public int getTypeValue();

            public PhoneType getType();
        }

        public static enum PhoneType implements ProtocolMessageEnum
        {
            MOBILE(0),
            HOME(1),
            WORK(2),
            UNRECOGNIZED(-1);

            public static final int MOBILE_VALUE = 0;
            public static final int HOME_VALUE = 1;
            public static final int WORK_VALUE = 2;
            private static final Internal.EnumLiteMap<PhoneType> internalValueMap;
            private static final PhoneType[] VALUES;
            private final int value;

            @Override
            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static PhoneType valueOf(int value) {
                return PhoneType.forNumber(value);
            }

            public static PhoneType forNumber(int value) {
                switch (value) {
                    case 0: {
                        return MOBILE;
                    }
                    case 1: {
                        return HOME;
                    }
                    case 2: {
                        return WORK;
                    }
                }
                return null;
            }

            public static Internal.EnumLiteMap<PhoneType> internalGetValueMap() {
                return internalValueMap;
            }

            @Override
            public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                }
                return PhoneType.getDescriptor().getValues().get(this.ordinal());
            }

            @Override
            public final Descriptors.EnumDescriptor getDescriptorForType() {
                return PhoneType.getDescriptor();
            }

            public static final Descriptors.EnumDescriptor getDescriptor() {
                return SearchCondition.getDescriptor().getEnumTypes().get(0);
            }

            public static PhoneType valueOf(Descriptors.EnumValueDescriptor desc) {
                if (desc.getType() != PhoneType.getDescriptor()) {
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                if (desc.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[desc.getIndex()];
            }

            private PhoneType(int value) {
                this.value = value;
            }

            static {
                internalValueMap = new Internal.EnumLiteMap<PhoneType>(){

                    @Override
                    public PhoneType findValueByNumber(int number) {
                        return PhoneType.forNumber(number);
                    }
                };
                VALUES = PhoneType.values();
            }
        }
    }

    public static interface SearchConditionOrBuilder
    extends MessageOrBuilder {
        public String getKeyword();

        public ByteString getKeywordBytes();

        public String getExcludeKeyword();

        public ByteString getExcludeKeywordBytes();

        public int getSortField();

        public int getOrder();

        public List<Integer> getStatusList();

        public int getStatusCount();

        public int getStatus(int var1);

        public int getPriceMin();

        public int getPriceMax();

        public List<Integer> getShippingPayerList();

        public int getShippingPayerCount();

        public int getShippingPayer(int var1);

        public List<Integer> getItemConditionList();

        public int getItemConditionCount();

        public int getItemCondition(int var1);

        public List<Integer> getCategoryIdList();

        public int getCategoryIdCount();

        public int getCategoryId(int var1);
    }
}

