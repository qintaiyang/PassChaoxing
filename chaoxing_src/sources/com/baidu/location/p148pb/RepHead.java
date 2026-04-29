package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RepHead extends AbstractC32311c {
    public static final int MD5_FIELD_NUMBER = 1;
    public static final int MESSAGE_HEAD_FIELD_NUMBER = 3;
    public static final int RANGE_FIELD_NUMBER = 2;
    private boolean hasMd5;
    private boolean hasRange;
    private String md5_ = "";
    private String range_ = "";
    private List<MessageHead> messageHead_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static final class MessageHead extends AbstractC32311c {
        public static final int LENGTH_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 3;
        public static final int OFFSET_FIELD_NUMBER = 1;
        private boolean hasLength;
        private boolean hasName;
        private boolean hasOffset;
        private int offset_ = 0;
        private int length_ = 0;
        private String name_ = "";
        private int cachedSize = -1;

        public static MessageHead parseFrom(C32310b c32310b) throws IOException {
            return new MessageHead().mergeFrom(c32310b);
        }

        public MessageHead clearLength() {
            this.hasLength = false;
            this.length_ = 0;
            return this;
        }

        public MessageHead clearName() {
            this.hasName = false;
            this.name_ = "";
            return this;
        }

        public MessageHead clearOffset() {
            this.hasOffset = false;
            this.offset_ = 0;
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        @Override // cx.AbstractC32311c
        public MessageHead mergeFrom(C32310b c32310b) throws IOException {
            while (true) {
                int iM131698H = c32310b.m131698H();
                if (iM131698H == 0) {
                    break;
                }
                if (iM131698H == 8) {
                    setOffset(c32310b.m131722s());
                } else if (iM131698H == 16) {
                    setLength(c32310b.m131722s());
                } else if (iM131698H == 26) {
                    setName(c32310b.m131697G());
                } else if (!parseUnknownField(c32310b, iM131698H)) {
                    break;
                }
            }
            return this;
        }

        public MessageHead setLength(int i11) {
            this.hasLength = true;
            this.length_ = i11;
            return this;
        }

        public MessageHead setName(String str) {
            this.hasName = true;
            this.name_ = str;
            return this;
        }

        public MessageHead setOffset(int i11) {
            this.hasOffset = true;
            this.offset_ = i11;
            return this;
        }

        public static MessageHead parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (MessageHead) new MessageHead().mergeFrom(bArr);
        }

        @Override // cx.AbstractC32311c
        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public int getLength() {
            return this.length_;
        }

        public String getName() {
            return this.name_;
        }

        public int getOffset() {
            return this.offset_;
        }

        public boolean hasLength() {
            return this.hasLength;
        }

        public boolean hasName() {
            return this.hasName;
        }

        public boolean hasOffset() {
            return this.hasOffset;
        }

        public final MessageHead clear() {
            clearOffset();
            clearLength();
            clearName();
            this.cachedSize = -1;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            int iM108293J;
            if (hasOffset()) {
                iM108293J = CodedOutputStreamMicro.m108324t(1, getOffset());
            } else {
                iM108293J = 0;
            }
            if (hasLength()) {
                iM108293J += CodedOutputStreamMicro.m108324t(2, getLength());
            }
            if (hasName()) {
                iM108293J += CodedOutputStreamMicro.m108293J(3, getName());
            }
            this.cachedSize = iM108293J;
            return iM108293J;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasOffset()) {
                codedOutputStreamMicro.m108373r0(1, getOffset());
            }
            if (hasLength()) {
                codedOutputStreamMicro.m108373r0(2, getLength());
            }
            if (hasName()) {
                codedOutputStreamMicro.m108344N0(3, getName());
            }
        }
    }

    public static RepHead parseFrom(C32310b c32310b) throws IOException {
        return new RepHead().mergeFrom(c32310b);
    }

    public RepHead clearMd5() {
        this.hasMd5 = false;
        this.md5_ = "";
        return this;
    }

    public RepHead clearRange() {
        this.hasRange = false;
        this.range_ = "";
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public RepHead mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                setMd5(c32310b.m131697G());
            } else if (iM131698H == 18) {
                setRange(c32310b.m131697G());
            } else if (iM131698H == 26) {
                MessageHead messageHead = new MessageHead();
                c32310b.m131724u(messageHead);
                addMessageHead(messageHead);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public RepHead setMd5(String str) {
        this.hasMd5 = true;
        this.md5_ = str;
        return this;
    }

    public RepHead setRange(String str) {
        this.hasRange = true;
        this.range_ = str;
        return this;
    }

    public static RepHead parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (RepHead) new RepHead().mergeFrom(bArr);
    }

    public RepHead addMessageHead(MessageHead messageHead) {
        if (messageHead == null) {
            return this;
        }
        if (this.messageHead_.isEmpty()) {
            this.messageHead_ = new ArrayList();
        }
        this.messageHead_.add(messageHead);
        return this;
    }

    public RepHead clearMessageHead() {
        this.messageHead_ = Collections.EMPTY_LIST;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public String getMd5() {
        return this.md5_;
    }

    public MessageHead getMessageHead(int i11) {
        return this.messageHead_.get(i11);
    }

    public int getMessageHeadCount() {
        return this.messageHead_.size();
    }

    public List<MessageHead> getMessageHeadList() {
        return this.messageHead_;
    }

    public String getRange() {
        return this.range_;
    }

    public boolean hasMd5() {
        return this.hasMd5;
    }

    public boolean hasRange() {
        return this.hasRange;
    }

    public RepHead setMessageHead(int i11, MessageHead messageHead) {
        if (messageHead == null) {
            return this;
        }
        this.messageHead_.set(i11, messageHead);
        return this;
    }

    public final RepHead clear() {
        clearMd5();
        clearRange();
        clearMessageHead();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108328x;
        if (hasMd5()) {
            iM108328x = CodedOutputStreamMicro.m108293J(1, getMd5());
        } else {
            iM108328x = 0;
        }
        if (hasRange()) {
            iM108328x += CodedOutputStreamMicro.m108293J(2, getRange());
        }
        Iterator<MessageHead> it = getMessageHeadList().iterator();
        while (it.hasNext()) {
            iM108328x += CodedOutputStreamMicro.m108328x(3, it.next());
        }
        this.cachedSize = iM108328x;
        return iM108328x;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasMd5()) {
            codedOutputStreamMicro.m108344N0(1, getMd5());
        }
        if (hasRange()) {
            codedOutputStreamMicro.m108344N0(2, getRange());
        }
        Iterator<MessageHead> it = getMessageHeadList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(3, it.next());
        }
    }
}
