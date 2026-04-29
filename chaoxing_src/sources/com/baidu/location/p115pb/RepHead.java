package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RepHead extends c {
    public static final int MD5_FIELD_NUMBER = 1;
    public static final int MESSAGE_HEAD_FIELD_NUMBER = 3;
    public static final int RANGE_FIELD_NUMBER = 2;
    private boolean hasMd5;
    private boolean hasRange;
    private String md5_ = "";
    private String range_ = "";
    private List<MessageHead> messageHead_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static final class MessageHead extends c {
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

        public static MessageHead parseFrom(b bVar) throws IOException {
            return new MessageHead().m27006mergeFrom(bVar);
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

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public MessageHead m27006mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                if (iH == 0) {
                    break;
                }
                if (iH == 8) {
                    setOffset(bVar.s());
                } else if (iH == 16) {
                    setLength(bVar.s());
                } else if (iH == 26) {
                    setName(bVar.G());
                } else if (!parseUnknownField(bVar, iH)) {
                    break;
                }
            }
            return this;
        }

        public MessageHead setLength(int i9) {
            this.hasLength = true;
            this.length_ = i9;
            return this;
        }

        public MessageHead setName(String str) {
            this.hasName = true;
            this.name_ = str;
            return this;
        }

        public MessageHead setOffset(int i9) {
            this.hasOffset = true;
            this.offset_ = i9;
            return this;
        }

        public static MessageHead parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (MessageHead) new MessageHead().mergeFrom(bArr);
        }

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

        public int getSerializedSize() {
            int iJ;
            if (hasOffset()) {
                iJ = CodedOutputStreamMicro.t(1, getOffset());
            } else {
                iJ = 0;
            }
            if (hasLength()) {
                iJ += CodedOutputStreamMicro.t(2, getLength());
            }
            if (hasName()) {
                iJ += CodedOutputStreamMicro.J(3, getName());
            }
            this.cachedSize = iJ;
            return iJ;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasOffset()) {
                codedOutputStreamMicro.r0(1, getOffset());
            }
            if (hasLength()) {
                codedOutputStreamMicro.r0(2, getLength());
            }
            if (hasName()) {
                codedOutputStreamMicro.N0(3, getName());
            }
        }
    }

    public static RepHead parseFrom(b bVar) throws IOException {
        return new RepHead().m27005mergeFrom(bVar);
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public RepHead m27005mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                setMd5(bVar.G());
            } else if (iH == 18) {
                setRange(bVar.G());
            } else if (iH == 26) {
                MessageHead messageHead = new MessageHead();
                bVar.u(messageHead);
                addMessageHead(messageHead);
            } else if (!parseUnknownField(bVar, iH)) {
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

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public String getMd5() {
        return this.md5_;
    }

    public MessageHead getMessageHead(int i9) {
        return this.messageHead_.get(i9);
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

    public RepHead setMessageHead(int i9, MessageHead messageHead) {
        if (messageHead == null) {
            return this;
        }
        this.messageHead_.set(i9, messageHead);
        return this;
    }

    public final RepHead clear() {
        clearMd5();
        clearRange();
        clearMessageHead();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iX;
        if (hasMd5()) {
            iX = CodedOutputStreamMicro.J(1, getMd5());
        } else {
            iX = 0;
        }
        if (hasRange()) {
            iX += CodedOutputStreamMicro.J(2, getRange());
        }
        Iterator<MessageHead> it = getMessageHeadList().iterator();
        while (it.hasNext()) {
            iX += CodedOutputStreamMicro.x(3, it.next());
        }
        this.cachedSize = iX;
        return iX;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasMd5()) {
            codedOutputStreamMicro.N0(1, getMd5());
        }
        if (hasRange()) {
            codedOutputStreamMicro.N0(2, getRange());
        }
        Iterator<MessageHead> it = getMessageHeadList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(3, it.next());
        }
    }
}
