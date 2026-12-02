/*
 * Decompiled with CFR 0.152.
 */
package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;

public final class JvmModuleProtoBuf {

    public static final class PackageParts
    extends GeneratedMessageLite
    implements PackagePartsOrBuilder {
        private static final PackageParts defaultInstance;
        private final ByteString unknownFields;
        public static Parser<PackageParts> PARSER;
        private int bitField0_;
        private Object packageFqName_;
        private LazyStringList shortClassName_;
        private List<Integer> multifileFacadeShortNameId_;
        private int multifileFacadeShortNameIdMemoizedSerializedSize = -1;
        private LazyStringList multifileFacadeShortName_;
        private LazyStringList classWithJvmPackageNameShortName_;
        private List<Integer> classWithJvmPackageNamePackageId_;
        private int classWithJvmPackageNamePackageIdMemoizedSerializedSize = -1;
        private byte memoizedIsInitialized = (byte)-1;
        private int memoizedSerializedSize = -1;

        private PackageParts(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.unknownFields = builder.getUnknownFields();
        }

        private PackageParts(boolean noInit) {
            this.unknownFields = ByteString.EMPTY;
        }

        public static PackageParts getDefaultInstance() {
            return defaultInstance;
        }

        @Override
        public PackageParts getDefaultInstanceForType() {
            return defaultInstance;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        private PackageParts(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this.initFields();
            int mutable_bitField0_ = 0;
            ByteString.Output unknownFieldsOutput = ByteString.newOutput();
            CodedOutputStream unknownFieldsCodedOutput = CodedOutputStream.newInstance(unknownFieldsOutput, 1);
            try {
                boolean done = false;
                block26: while (!done) {
                    int limit;
                    int tag = input.readTag();
                    switch (tag) {
                        case 0: {
                            done = true;
                            continue block26;
                        }
                        default: {
                            if (this.parseUnknownField(input, unknownFieldsCodedOutput, extensionRegistry, tag)) continue block26;
                            done = true;
                            continue block26;
                        }
                        case 10: {
                            ByteString bs = input.readBytes();
                            this.bitField0_ |= 1;
                            this.packageFqName_ = bs;
                            continue block26;
                        }
                        case 18: {
                            ByteString bs = input.readBytes();
                            if ((mutable_bitField0_ & 2) != 2) {
                                this.shortClassName_ = new LazyStringArrayList();
                                mutable_bitField0_ |= 2;
                            }
                            this.shortClassName_.add(bs);
                            continue block26;
                        }
                        case 24: {
                            if ((mutable_bitField0_ & 4) != 4) {
                                this.multifileFacadeShortNameId_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 4;
                            }
                            this.multifileFacadeShortNameId_.add(input.readInt32());
                            continue block26;
                        }
                        case 26: {
                            int length = input.readRawVarint32();
                            limit = input.pushLimit(length);
                            if ((mutable_bitField0_ & 4) != 4 && input.getBytesUntilLimit() > 0) {
                                this.multifileFacadeShortNameId_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 4;
                            }
                            while (input.getBytesUntilLimit() > 0) {
                                this.multifileFacadeShortNameId_.add(input.readInt32());
                            }
                            input.popLimit(limit);
                            continue block26;
                        }
                        case 34: {
                            ByteString bs = input.readBytes();
                            if ((mutable_bitField0_ & 8) != 8) {
                                this.multifileFacadeShortName_ = new LazyStringArrayList();
                                mutable_bitField0_ |= 8;
                            }
                            this.multifileFacadeShortName_.add(bs);
                            continue block26;
                        }
                        case 42: {
                            ByteString bs = input.readBytes();
                            if ((mutable_bitField0_ & 0x10) != 16) {
                                this.classWithJvmPackageNameShortName_ = new LazyStringArrayList();
                                mutable_bitField0_ |= 0x10;
                            }
                            this.classWithJvmPackageNameShortName_.add(bs);
                            continue block26;
                        }
                        case 48: {
                            if ((mutable_bitField0_ & 0x20) != 32) {
                                this.classWithJvmPackageNamePackageId_ = new ArrayList<Integer>();
                                mutable_bitField0_ |= 0x20;
                            }
                            this.classWithJvmPackageNamePackageId_.add(input.readInt32());
                            continue block26;
                        }
                        case 50: 
                    }
                    int length = input.readRawVarint32();
                    limit = input.pushLimit(length);
                    if ((mutable_bitField0_ & 0x20) != 32 && input.getBytesUntilLimit() > 0) {
                        this.classWithJvmPackageNamePackageId_ = new ArrayList<Integer>();
                        mutable_bitField0_ |= 0x20;
                    }
                    while (input.getBytesUntilLimit() > 0) {
                        this.classWithJvmPackageNamePackageId_.add(input.readInt32());
                    }
                    input.popLimit(limit);
                }
            }
            catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            }
            catch (IOException e) {
                throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
            }
            finally {
                if ((mutable_bitField0_ & 2) == 2) {
                    this.shortClassName_ = this.shortClassName_.getUnmodifiableView();
                }
                if ((mutable_bitField0_ & 4) == 4) {
                    this.multifileFacadeShortNameId_ = Collections.unmodifiableList(this.multifileFacadeShortNameId_);
                }
                if ((mutable_bitField0_ & 8) == 8) {
                    this.multifileFacadeShortName_ = this.multifileFacadeShortName_.getUnmodifiableView();
                }
                if ((mutable_bitField0_ & 0x10) == 16) {
                    this.classWithJvmPackageNameShortName_ = this.classWithJvmPackageNameShortName_.getUnmodifiableView();
                }
                if ((mutable_bitField0_ & 0x20) == 32) {
                    this.classWithJvmPackageNamePackageId_ = Collections.unmodifiableList(this.classWithJvmPackageNamePackageId_);
                }
                try {
                    unknownFieldsCodedOutput.flush();
                }
                catch (IOException iOException) {
                }
                finally {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                this.makeExtensionsImmutable();
            }
        }

        public Parser<PackageParts> getParserForType() {
            return PARSER;
        }

        public boolean hasPackageFqName() {
            return (this.bitField0_ & 1) == 1;
        }

        public String getPackageFqName() {
            Object ref = this.packageFqName_;
            if (ref instanceof String) {
                return (String)ref;
            }
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            if (bs.isValidUtf8()) {
                this.packageFqName_ = s;
            }
            return s;
        }

        public ByteString getPackageFqNameBytes() {
            Object ref = this.packageFqName_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                this.packageFqName_ = b;
                return b;
            }
            return (ByteString)ref;
        }

        public ProtocolStringList getShortClassNameList() {
            return this.shortClassName_;
        }

        public List<Integer> getMultifileFacadeShortNameIdList() {
            return this.multifileFacadeShortNameId_;
        }

        public ProtocolStringList getMultifileFacadeShortNameList() {
            return this.multifileFacadeShortName_;
        }

        public ProtocolStringList getClassWithJvmPackageNameShortNameList() {
            return this.classWithJvmPackageNameShortName_;
        }

        public List<Integer> getClassWithJvmPackageNamePackageIdList() {
            return this.classWithJvmPackageNamePackageId_;
        }

        private void initFields() {
            this.packageFqName_ = "";
            this.shortClassName_ = LazyStringArrayList.EMPTY;
            this.multifileFacadeShortNameId_ = Collections.emptyList();
            this.multifileFacadeShortName_ = LazyStringArrayList.EMPTY;
            this.classWithJvmPackageNameShortName_ = LazyStringArrayList.EMPTY;
            this.classWithJvmPackageNamePackageId_ = Collections.emptyList();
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
            if (!this.hasPackageFqName()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws IOException {
            int i;
            this.getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                output.writeBytes(1, this.getPackageFqNameBytes());
            }
            for (i = 0; i < this.shortClassName_.size(); ++i) {
                output.writeBytes(2, this.shortClassName_.getByteString(i));
            }
            if (this.getMultifileFacadeShortNameIdList().size() > 0) {
                output.writeRawVarint32(26);
                output.writeRawVarint32(this.multifileFacadeShortNameIdMemoizedSerializedSize);
            }
            for (i = 0; i < this.multifileFacadeShortNameId_.size(); ++i) {
                output.writeInt32NoTag(this.multifileFacadeShortNameId_.get(i));
            }
            for (i = 0; i < this.multifileFacadeShortName_.size(); ++i) {
                output.writeBytes(4, this.multifileFacadeShortName_.getByteString(i));
            }
            for (i = 0; i < this.classWithJvmPackageNameShortName_.size(); ++i) {
                output.writeBytes(5, this.classWithJvmPackageNameShortName_.getByteString(i));
            }
            if (this.getClassWithJvmPackageNamePackageIdList().size() > 0) {
                output.writeRawVarint32(50);
                output.writeRawVarint32(this.classWithJvmPackageNamePackageIdMemoizedSerializedSize);
            }
            for (i = 0; i < this.classWithJvmPackageNamePackageId_.size(); ++i) {
                output.writeInt32NoTag(this.classWithJvmPackageNamePackageId_.get(i));
            }
            output.writeRawBytes(this.unknownFields);
        }

        @Override
        public int getSerializedSize() {
            int i;
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            if ((this.bitField0_ & 1) == 1) {
                size += CodedOutputStream.computeBytesSize(1, this.getPackageFqNameBytes());
            }
            int dataSize = 0;
            for (i = 0; i < this.shortClassName_.size(); ++i) {
                dataSize += CodedOutputStream.computeBytesSizeNoTag(this.shortClassName_.getByteString(i));
            }
            size += dataSize;
            size += 1 * this.getShortClassNameList().size();
            dataSize = 0;
            for (i = 0; i < this.multifileFacadeShortNameId_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.multifileFacadeShortNameId_.get(i));
            }
            size += dataSize;
            if (!this.getMultifileFacadeShortNameIdList().isEmpty()) {
                ++size;
                size += CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.multifileFacadeShortNameIdMemoizedSerializedSize = dataSize;
            dataSize = 0;
            for (i = 0; i < this.multifileFacadeShortName_.size(); ++i) {
                dataSize += CodedOutputStream.computeBytesSizeNoTag(this.multifileFacadeShortName_.getByteString(i));
            }
            size += dataSize;
            size += 1 * this.getMultifileFacadeShortNameList().size();
            dataSize = 0;
            for (i = 0; i < this.classWithJvmPackageNameShortName_.size(); ++i) {
                dataSize += CodedOutputStream.computeBytesSizeNoTag(this.classWithJvmPackageNameShortName_.getByteString(i));
            }
            size += dataSize;
            size += 1 * this.getClassWithJvmPackageNameShortNameList().size();
            dataSize = 0;
            for (i = 0; i < this.classWithJvmPackageNamePackageId_.size(); ++i) {
                dataSize += CodedOutputStream.computeInt32SizeNoTag(this.classWithJvmPackageNamePackageId_.get(i));
            }
            size += dataSize;
            if (!this.getClassWithJvmPackageNamePackageIdList().isEmpty()) {
                ++size;
                size += CodedOutputStream.computeInt32SizeNoTag(dataSize);
            }
            this.classWithJvmPackageNamePackageIdMemoizedSerializedSize = dataSize;
            this.memoizedSerializedSize = size += this.unknownFields.size();
            return size;
        }

        public static Builder newBuilder() {
            return Builder.create();
        }

        @Override
        public Builder newBuilderForType() {
            return PackageParts.newBuilder();
        }

        public static Builder newBuilder(PackageParts prototype) {
            return PackageParts.newBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return PackageParts.newBuilder(this);
        }

        static {
            PARSER = new AbstractParser<PackageParts>(){

                @Override
                public PackageParts parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new PackageParts(input, extensionRegistry);
                }
            };
            defaultInstance = new PackageParts(true);
            defaultInstance.initFields();
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<PackageParts, Builder>
        implements PackagePartsOrBuilder {
            private int bitField0_;
            private Object packageFqName_ = "";
            private LazyStringList shortClassName_ = LazyStringArrayList.EMPTY;
            private List<Integer> multifileFacadeShortNameId_ = Collections.emptyList();
            private LazyStringList multifileFacadeShortName_ = LazyStringArrayList.EMPTY;
            private LazyStringList classWithJvmPackageNameShortName_ = LazyStringArrayList.EMPTY;
            private List<Integer> classWithJvmPackageNamePackageId_ = Collections.emptyList();

            private Builder() {
                this.maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
            }

            private static Builder create() {
                return new Builder();
            }

            @Override
            public Builder clone() {
                return Builder.create().mergeFrom(this.buildPartial());
            }

            @Override
            public PackageParts getDefaultInstanceForType() {
                return PackageParts.getDefaultInstance();
            }

            @Override
            public PackageParts build() {
                PackageParts result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw Builder.newUninitializedMessageException(result);
                }
                return result;
            }

            public PackageParts buildPartial() {
                PackageParts result = new PackageParts(this);
                int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 1) == 1) {
                    to_bitField0_ |= 1;
                }
                result.packageFqName_ = this.packageFqName_;
                if ((this.bitField0_ & 2) == 2) {
                    this.shortClassName_ = this.shortClassName_.getUnmodifiableView();
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                result.shortClassName_ = this.shortClassName_;
                if ((this.bitField0_ & 4) == 4) {
                    this.multifileFacadeShortNameId_ = Collections.unmodifiableList(this.multifileFacadeShortNameId_);
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                result.multifileFacadeShortNameId_ = this.multifileFacadeShortNameId_;
                if ((this.bitField0_ & 8) == 8) {
                    this.multifileFacadeShortName_ = this.multifileFacadeShortName_.getUnmodifiableView();
                    this.bitField0_ &= 0xFFFFFFF7;
                }
                result.multifileFacadeShortName_ = this.multifileFacadeShortName_;
                if ((this.bitField0_ & 0x10) == 16) {
                    this.classWithJvmPackageNameShortName_ = this.classWithJvmPackageNameShortName_.getUnmodifiableView();
                    this.bitField0_ &= 0xFFFFFFEF;
                }
                result.classWithJvmPackageNameShortName_ = this.classWithJvmPackageNameShortName_;
                if ((this.bitField0_ & 0x20) == 32) {
                    this.classWithJvmPackageNamePackageId_ = Collections.unmodifiableList(this.classWithJvmPackageNamePackageId_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                result.classWithJvmPackageNamePackageId_ = this.classWithJvmPackageNamePackageId_;
                result.bitField0_ = to_bitField0_;
                return result;
            }

            @Override
            public Builder mergeFrom(PackageParts other) {
                if (other == PackageParts.getDefaultInstance()) {
                    return this;
                }
                if (other.hasPackageFqName()) {
                    this.bitField0_ |= 1;
                    this.packageFqName_ = other.packageFqName_;
                }
                if (!other.shortClassName_.isEmpty()) {
                    if (this.shortClassName_.isEmpty()) {
                        this.shortClassName_ = other.shortClassName_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    } else {
                        this.ensureShortClassNameIsMutable();
                        this.shortClassName_.addAll(other.shortClassName_);
                    }
                }
                if (!other.multifileFacadeShortNameId_.isEmpty()) {
                    if (this.multifileFacadeShortNameId_.isEmpty()) {
                        this.multifileFacadeShortNameId_ = other.multifileFacadeShortNameId_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    } else {
                        this.ensureMultifileFacadeShortNameIdIsMutable();
                        this.multifileFacadeShortNameId_.addAll(other.multifileFacadeShortNameId_);
                    }
                }
                if (!other.multifileFacadeShortName_.isEmpty()) {
                    if (this.multifileFacadeShortName_.isEmpty()) {
                        this.multifileFacadeShortName_ = other.multifileFacadeShortName_;
                        this.bitField0_ &= 0xFFFFFFF7;
                    } else {
                        this.ensureMultifileFacadeShortNameIsMutable();
                        this.multifileFacadeShortName_.addAll(other.multifileFacadeShortName_);
                    }
                }
                if (!other.classWithJvmPackageNameShortName_.isEmpty()) {
                    if (this.classWithJvmPackageNameShortName_.isEmpty()) {
                        this.classWithJvmPackageNameShortName_ = other.classWithJvmPackageNameShortName_;
                        this.bitField0_ &= 0xFFFFFFEF;
                    } else {
                        this.ensureClassWithJvmPackageNameShortNameIsMutable();
                        this.classWithJvmPackageNameShortName_.addAll(other.classWithJvmPackageNameShortName_);
                    }
                }
                if (!other.classWithJvmPackageNamePackageId_.isEmpty()) {
                    if (this.classWithJvmPackageNamePackageId_.isEmpty()) {
                        this.classWithJvmPackageNamePackageId_ = other.classWithJvmPackageNamePackageId_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    } else {
                        this.ensureClassWithJvmPackageNamePackageIdIsMutable();
                        this.classWithJvmPackageNamePackageId_.addAll(other.classWithJvmPackageNamePackageId_);
                    }
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return this.hasPackageFqName();
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
                PackageParts parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (InvalidProtocolBufferException e) {
                    parsedMessage = (PackageParts)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            public boolean hasPackageFqName() {
                return (this.bitField0_ & 1) == 1;
            }

            private void ensureShortClassNameIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.shortClassName_ = new LazyStringArrayList(this.shortClassName_);
                    this.bitField0_ |= 2;
                }
            }

            private void ensureMultifileFacadeShortNameIdIsMutable() {
                if ((this.bitField0_ & 4) != 4) {
                    this.multifileFacadeShortNameId_ = new ArrayList<Integer>(this.multifileFacadeShortNameId_);
                    this.bitField0_ |= 4;
                }
            }

            private void ensureMultifileFacadeShortNameIsMutable() {
                if ((this.bitField0_ & 8) != 8) {
                    this.multifileFacadeShortName_ = new LazyStringArrayList(this.multifileFacadeShortName_);
                    this.bitField0_ |= 8;
                }
            }

            private void ensureClassWithJvmPackageNameShortNameIsMutable() {
                if ((this.bitField0_ & 0x10) != 16) {
                    this.classWithJvmPackageNameShortName_ = new LazyStringArrayList(this.classWithJvmPackageNameShortName_);
                    this.bitField0_ |= 0x10;
                }
            }

            private void ensureClassWithJvmPackageNamePackageIdIsMutable() {
                if ((this.bitField0_ & 0x20) != 32) {
                    this.classWithJvmPackageNamePackageId_ = new ArrayList<Integer>(this.classWithJvmPackageNamePackageId_);
                    this.bitField0_ |= 0x20;
                }
            }
        }
    }

    public static interface PackagePartsOrBuilder
    extends MessageLiteOrBuilder {
    }

    public static final class Module
    extends GeneratedMessageLite
    implements ModuleOrBuilder {
        private static final Module defaultInstance;
        private final ByteString unknownFields;
        public static Parser<Module> PARSER;
        private int bitField0_;
        private List<PackageParts> packageParts_;
        private List<PackageParts> metadataParts_;
        private LazyStringList jvmPackageName_;
        private ProtoBuf.StringTable stringTable_;
        private ProtoBuf.QualifiedNameTable qualifiedNameTable_;
        private List<ProtoBuf.Annotation> annotation_;
        private byte memoizedIsInitialized = (byte)-1;
        private int memoizedSerializedSize = -1;

        private Module(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.unknownFields = builder.getUnknownFields();
        }

        private Module(boolean noInit) {
            this.unknownFields = ByteString.EMPTY;
        }

        public static Module getDefaultInstance() {
            return defaultInstance;
        }

        @Override
        public Module getDefaultInstanceForType() {
            return defaultInstance;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        private Module(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this.initFields();
            int mutable_bitField0_ = 0;
            ByteString.Output unknownFieldsOutput = ByteString.newOutput();
            CodedOutputStream unknownFieldsCodedOutput = CodedOutputStream.newInstance(unknownFieldsOutput, 1);
            try {
                boolean done = false;
                block24: while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0: {
                            done = true;
                            continue block24;
                        }
                        default: {
                            if (this.parseUnknownField(input, unknownFieldsCodedOutput, extensionRegistry, tag)) continue block24;
                            done = true;
                            continue block24;
                        }
                        case 10: {
                            if ((mutable_bitField0_ & 1) != 1) {
                                this.packageParts_ = new ArrayList<PackageParts>();
                                mutable_bitField0_ |= 1;
                            }
                            this.packageParts_.add(input.readMessage(PackageParts.PARSER, extensionRegistry));
                            continue block24;
                        }
                        case 18: {
                            if ((mutable_bitField0_ & 2) != 2) {
                                this.metadataParts_ = new ArrayList<PackageParts>();
                                mutable_bitField0_ |= 2;
                            }
                            this.metadataParts_.add(input.readMessage(PackageParts.PARSER, extensionRegistry));
                            continue block24;
                        }
                        case 26: {
                            ByteString bs = input.readBytes();
                            if ((mutable_bitField0_ & 4) != 4) {
                                this.jvmPackageName_ = new LazyStringArrayList();
                                mutable_bitField0_ |= 4;
                            }
                            this.jvmPackageName_.add(bs);
                            continue block24;
                        }
                        case 34: {
                            GeneratedMessageLite.Builder subBuilder = null;
                            if ((this.bitField0_ & 1) == 1) {
                                subBuilder = this.stringTable_.toBuilder();
                            }
                            this.stringTable_ = input.readMessage(ProtoBuf.StringTable.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                ((ProtoBuf.StringTable.Builder)subBuilder).mergeFrom(this.stringTable_);
                                this.stringTable_ = ((ProtoBuf.StringTable.Builder)subBuilder).buildPartial();
                            }
                            this.bitField0_ |= 1;
                            continue block24;
                        }
                        case 42: {
                            GeneratedMessageLite.Builder subBuilder = null;
                            if ((this.bitField0_ & 2) == 2) {
                                subBuilder = this.qualifiedNameTable_.toBuilder();
                            }
                            this.qualifiedNameTable_ = input.readMessage(ProtoBuf.QualifiedNameTable.PARSER, extensionRegistry);
                            if (subBuilder != null) {
                                ((ProtoBuf.QualifiedNameTable.Builder)subBuilder).mergeFrom(this.qualifiedNameTable_);
                                this.qualifiedNameTable_ = ((ProtoBuf.QualifiedNameTable.Builder)subBuilder).buildPartial();
                            }
                            this.bitField0_ |= 2;
                            continue block24;
                        }
                        case 50: 
                    }
                    if ((mutable_bitField0_ & 0x20) != 32) {
                        this.annotation_ = new ArrayList<ProtoBuf.Annotation>();
                        mutable_bitField0_ |= 0x20;
                    }
                    this.annotation_.add(input.readMessage(ProtoBuf.Annotation.PARSER, extensionRegistry));
                }
            }
            catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            }
            catch (IOException e) {
                throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
            }
            finally {
                if (mutable_bitField0_ & true) {
                    this.packageParts_ = Collections.unmodifiableList(this.packageParts_);
                }
                if ((mutable_bitField0_ & 2) == 2) {
                    this.metadataParts_ = Collections.unmodifiableList(this.metadataParts_);
                }
                if ((mutable_bitField0_ & 4) == 4) {
                    this.jvmPackageName_ = this.jvmPackageName_.getUnmodifiableView();
                }
                if ((mutable_bitField0_ & 0x20) == 32) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                }
                try {
                    unknownFieldsCodedOutput.flush();
                }
                catch (IOException iOException) {
                }
                finally {
                    this.unknownFields = unknownFieldsOutput.toByteString();
                }
                this.makeExtensionsImmutable();
            }
        }

        public Parser<Module> getParserForType() {
            return PARSER;
        }

        public List<PackageParts> getPackagePartsList() {
            return this.packageParts_;
        }

        public int getPackagePartsCount() {
            return this.packageParts_.size();
        }

        public PackageParts getPackageParts(int index) {
            return this.packageParts_.get(index);
        }

        public List<PackageParts> getMetadataPartsList() {
            return this.metadataParts_;
        }

        public int getMetadataPartsCount() {
            return this.metadataParts_.size();
        }

        public PackageParts getMetadataParts(int index) {
            return this.metadataParts_.get(index);
        }

        public ProtocolStringList getJvmPackageNameList() {
            return this.jvmPackageName_;
        }

        public boolean hasStringTable() {
            return (this.bitField0_ & 1) == 1;
        }

        public ProtoBuf.StringTable getStringTable() {
            return this.stringTable_;
        }

        public boolean hasQualifiedNameTable() {
            return (this.bitField0_ & 2) == 2;
        }

        public ProtoBuf.QualifiedNameTable getQualifiedNameTable() {
            return this.qualifiedNameTable_;
        }

        public List<ProtoBuf.Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public ProtoBuf.Annotation getAnnotation(int index) {
            return this.annotation_.get(index);
        }

        private void initFields() {
            this.packageParts_ = Collections.emptyList();
            this.metadataParts_ = Collections.emptyList();
            this.jvmPackageName_ = LazyStringArrayList.EMPTY;
            this.stringTable_ = ProtoBuf.StringTable.getDefaultInstance();
            this.qualifiedNameTable_ = ProtoBuf.QualifiedNameTable.getDefaultInstance();
            this.annotation_ = Collections.emptyList();
        }

        @Override
        public final boolean isInitialized() {
            int i;
            byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            for (i = 0; i < this.getPackagePartsCount(); ++i) {
                if (this.getPackageParts(i).isInitialized()) continue;
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (i = 0; i < this.getMetadataPartsCount(); ++i) {
                if (this.getMetadataParts(i).isInitialized()) continue;
                this.memoizedIsInitialized = 0;
                return false;
            }
            if (this.hasQualifiedNameTable() && !this.getQualifiedNameTable().isInitialized()) {
                this.memoizedIsInitialized = 0;
                return false;
            }
            for (i = 0; i < this.getAnnotationCount(); ++i) {
                if (this.getAnnotation(i).isInitialized()) continue;
                this.memoizedIsInitialized = 0;
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws IOException {
            int i;
            this.getSerializedSize();
            for (i = 0; i < this.packageParts_.size(); ++i) {
                output.writeMessage(1, this.packageParts_.get(i));
            }
            for (i = 0; i < this.metadataParts_.size(); ++i) {
                output.writeMessage(2, this.metadataParts_.get(i));
            }
            for (i = 0; i < this.jvmPackageName_.size(); ++i) {
                output.writeBytes(3, this.jvmPackageName_.getByteString(i));
            }
            if ((this.bitField0_ & 1) == 1) {
                output.writeMessage(4, this.stringTable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                output.writeMessage(5, this.qualifiedNameTable_);
            }
            for (i = 0; i < this.annotation_.size(); ++i) {
                output.writeMessage(6, this.annotation_.get(i));
            }
            output.writeRawBytes(this.unknownFields);
        }

        @Override
        public int getSerializedSize() {
            int i;
            int size = this.memoizedSerializedSize;
            if (size != -1) {
                return size;
            }
            size = 0;
            for (i = 0; i < this.packageParts_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(1, this.packageParts_.get(i));
            }
            for (i = 0; i < this.metadataParts_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(2, this.metadataParts_.get(i));
            }
            int dataSize = 0;
            for (int i2 = 0; i2 < this.jvmPackageName_.size(); ++i2) {
                dataSize += CodedOutputStream.computeBytesSizeNoTag(this.jvmPackageName_.getByteString(i2));
            }
            size += dataSize;
            size += 1 * this.getJvmPackageNameList().size();
            if ((this.bitField0_ & 1) == 1) {
                size += CodedOutputStream.computeMessageSize(4, this.stringTable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                size += CodedOutputStream.computeMessageSize(5, this.qualifiedNameTable_);
            }
            for (i = 0; i < this.annotation_.size(); ++i) {
                size += CodedOutputStream.computeMessageSize(6, this.annotation_.get(i));
            }
            this.memoizedSerializedSize = size += this.unknownFields.size();
            return size;
        }

        public static Module parseFrom(InputStream input) throws IOException {
            return PARSER.parseFrom(input);
        }

        public static Builder newBuilder() {
            return Builder.create();
        }

        @Override
        public Builder newBuilderForType() {
            return Module.newBuilder();
        }

        public static Builder newBuilder(Module prototype) {
            return Module.newBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return Module.newBuilder(this);
        }

        static {
            PARSER = new AbstractParser<Module>(){

                @Override
                public Module parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return new Module(input, extensionRegistry);
                }
            };
            defaultInstance = new Module(true);
            defaultInstance.initFields();
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<Module, Builder>
        implements ModuleOrBuilder {
            private int bitField0_;
            private List<PackageParts> packageParts_ = Collections.emptyList();
            private List<PackageParts> metadataParts_ = Collections.emptyList();
            private LazyStringList jvmPackageName_ = LazyStringArrayList.EMPTY;
            private ProtoBuf.StringTable stringTable_ = ProtoBuf.StringTable.getDefaultInstance();
            private ProtoBuf.QualifiedNameTable qualifiedNameTable_ = ProtoBuf.QualifiedNameTable.getDefaultInstance();
            private List<ProtoBuf.Annotation> annotation_ = Collections.emptyList();

            private Builder() {
                this.maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
            }

            private static Builder create() {
                return new Builder();
            }

            @Override
            public Builder clone() {
                return Builder.create().mergeFrom(this.buildPartial());
            }

            @Override
            public Module getDefaultInstanceForType() {
                return Module.getDefaultInstance();
            }

            @Override
            public Module build() {
                Module result = this.buildPartial();
                if (!result.isInitialized()) {
                    throw Builder.newUninitializedMessageException(result);
                }
                return result;
            }

            public Module buildPartial() {
                Module result = new Module(this);
                int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((this.bitField0_ & 1) == 1) {
                    this.packageParts_ = Collections.unmodifiableList(this.packageParts_);
                    this.bitField0_ &= 0xFFFFFFFE;
                }
                result.packageParts_ = this.packageParts_;
                if ((this.bitField0_ & 2) == 2) {
                    this.metadataParts_ = Collections.unmodifiableList(this.metadataParts_);
                    this.bitField0_ &= 0xFFFFFFFD;
                }
                result.metadataParts_ = this.metadataParts_;
                if ((this.bitField0_ & 4) == 4) {
                    this.jvmPackageName_ = this.jvmPackageName_.getUnmodifiableView();
                    this.bitField0_ &= 0xFFFFFFFB;
                }
                result.jvmPackageName_ = this.jvmPackageName_;
                if ((from_bitField0_ & 8) == 8) {
                    to_bitField0_ |= 1;
                }
                result.stringTable_ = this.stringTable_;
                if ((from_bitField0_ & 0x10) == 16) {
                    to_bitField0_ |= 2;
                }
                result.qualifiedNameTable_ = this.qualifiedNameTable_;
                if ((this.bitField0_ & 0x20) == 32) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= 0xFFFFFFDF;
                }
                result.annotation_ = this.annotation_;
                result.bitField0_ = to_bitField0_;
                return result;
            }

            @Override
            public Builder mergeFrom(Module other) {
                if (other == Module.getDefaultInstance()) {
                    return this;
                }
                if (!other.packageParts_.isEmpty()) {
                    if (this.packageParts_.isEmpty()) {
                        this.packageParts_ = other.packageParts_;
                        this.bitField0_ &= 0xFFFFFFFE;
                    } else {
                        this.ensurePackagePartsIsMutable();
                        this.packageParts_.addAll(other.packageParts_);
                    }
                }
                if (!other.metadataParts_.isEmpty()) {
                    if (this.metadataParts_.isEmpty()) {
                        this.metadataParts_ = other.metadataParts_;
                        this.bitField0_ &= 0xFFFFFFFD;
                    } else {
                        this.ensureMetadataPartsIsMutable();
                        this.metadataParts_.addAll(other.metadataParts_);
                    }
                }
                if (!other.jvmPackageName_.isEmpty()) {
                    if (this.jvmPackageName_.isEmpty()) {
                        this.jvmPackageName_ = other.jvmPackageName_;
                        this.bitField0_ &= 0xFFFFFFFB;
                    } else {
                        this.ensureJvmPackageNameIsMutable();
                        this.jvmPackageName_.addAll(other.jvmPackageName_);
                    }
                }
                if (other.hasStringTable()) {
                    this.mergeStringTable(other.getStringTable());
                }
                if (other.hasQualifiedNameTable()) {
                    this.mergeQualifiedNameTable(other.getQualifiedNameTable());
                }
                if (!other.annotation_.isEmpty()) {
                    if (this.annotation_.isEmpty()) {
                        this.annotation_ = other.annotation_;
                        this.bitField0_ &= 0xFFFFFFDF;
                    } else {
                        this.ensureAnnotationIsMutable();
                        this.annotation_.addAll(other.annotation_);
                    }
                }
                this.setUnknownFields(this.getUnknownFields().concat(other.unknownFields));
                return this;
            }

            @Override
            public final boolean isInitialized() {
                int i;
                for (i = 0; i < this.getPackagePartsCount(); ++i) {
                    if (this.getPackageParts(i).isInitialized()) continue;
                    return false;
                }
                for (i = 0; i < this.getMetadataPartsCount(); ++i) {
                    if (this.getMetadataParts(i).isInitialized()) continue;
                    return false;
                }
                if (this.hasQualifiedNameTable() && !this.getQualifiedNameTable().isInitialized()) {
                    return false;
                }
                for (i = 0; i < this.getAnnotationCount(); ++i) {
                    if (this.getAnnotation(i).isInitialized()) continue;
                    return false;
                }
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
                Module parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch (InvalidProtocolBufferException e) {
                    parsedMessage = (Module)e.getUnfinishedMessage();
                    throw e;
                }
                finally {
                    if (parsedMessage != null) {
                        this.mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private void ensurePackagePartsIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.packageParts_ = new ArrayList<PackageParts>(this.packageParts_);
                    this.bitField0_ |= 1;
                }
            }

            public int getPackagePartsCount() {
                return this.packageParts_.size();
            }

            public PackageParts getPackageParts(int index) {
                return this.packageParts_.get(index);
            }

            private void ensureMetadataPartsIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.metadataParts_ = new ArrayList<PackageParts>(this.metadataParts_);
                    this.bitField0_ |= 2;
                }
            }

            public int getMetadataPartsCount() {
                return this.metadataParts_.size();
            }

            public PackageParts getMetadataParts(int index) {
                return this.metadataParts_.get(index);
            }

            private void ensureJvmPackageNameIsMutable() {
                if ((this.bitField0_ & 4) != 4) {
                    this.jvmPackageName_ = new LazyStringArrayList(this.jvmPackageName_);
                    this.bitField0_ |= 4;
                }
            }

            public Builder mergeStringTable(ProtoBuf.StringTable value) {
                this.stringTable_ = (this.bitField0_ & 8) == 8 && this.stringTable_ != ProtoBuf.StringTable.getDefaultInstance() ? ProtoBuf.StringTable.newBuilder(this.stringTable_).mergeFrom(value).buildPartial() : value;
                this.bitField0_ |= 8;
                return this;
            }

            public boolean hasQualifiedNameTable() {
                return (this.bitField0_ & 0x10) == 16;
            }

            public ProtoBuf.QualifiedNameTable getQualifiedNameTable() {
                return this.qualifiedNameTable_;
            }

            public Builder mergeQualifiedNameTable(ProtoBuf.QualifiedNameTable value) {
                this.qualifiedNameTable_ = (this.bitField0_ & 0x10) == 16 && this.qualifiedNameTable_ != ProtoBuf.QualifiedNameTable.getDefaultInstance() ? ProtoBuf.QualifiedNameTable.newBuilder(this.qualifiedNameTable_).mergeFrom(value).buildPartial() : value;
                this.bitField0_ |= 0x10;
                return this;
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 0x20) != 32) {
                    this.annotation_ = new ArrayList<ProtoBuf.Annotation>(this.annotation_);
                    this.bitField0_ |= 0x20;
                }
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            public ProtoBuf.Annotation getAnnotation(int index) {
                return this.annotation_.get(index);
            }
        }
    }

    public static interface ModuleOrBuilder
    extends MessageLiteOrBuilder {
    }
}

