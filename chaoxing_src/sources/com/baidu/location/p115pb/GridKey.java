package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class GridKey extends c {
    public static final int GT_FIELD_NUMBER = 3;
    public static final int GX_FIELD_NUMBER = 1;
    public static final int GY_FIELD_NUMBER = 2;
    public static final int LEN_FIELD_NUMBER = 4;
    private boolean hasGt;
    private boolean hasGx;
    private boolean hasGy;
    private boolean hasLen;
    private int gx_ = 0;
    private int gy_ = 0;
    private int gt_ = 0;
    private int len_ = 0;
    private int cachedSize = -1;

    public static GridKey parseFrom(b bVar) throws IOException {
        return new GridKey().m26990mergeFrom(bVar);
    }

    public GridKey clearGt() {
        this.hasGt = false;
        this.gt_ = 0;
        return this;
    }

    public GridKey clearGx() {
        this.hasGx = false;
        this.gx_ = 0;
        return this;
    }

    public GridKey clearGy() {
        this.hasGy = false;
        this.gy_ = 0;
        return this;
    }

    public GridKey clearLen() {
        this.hasLen = false;
        this.len_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public GridKey m26990mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setGx(bVar.s());
            } else if (iH == 16) {
                setGy(bVar.s());
            } else if (iH == 24) {
                setGt(bVar.s());
            } else if (iH == 32) {
                setLen(bVar.s());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public GridKey setGt(int i9) {
        this.hasGt = true;
        this.gt_ = i9;
        return this;
    }

    public GridKey setGx(int i9) {
        this.hasGx = true;
        this.gx_ = i9;
        return this;
    }

    public GridKey setGy(int i9) {
        this.hasGy = true;
        this.gy_ = i9;
        return this;
    }

    public GridKey setLen(int i9) {
        this.hasLen = true;
        this.len_ = i9;
        return this;
    }

    public static GridKey parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (GridKey) new GridKey().mergeFrom(bArr);
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getGt() {
        return this.gt_;
    }

    public int getGx() {
        return this.gx_;
    }

    public int getGy() {
        return this.gy_;
    }

    public int getLen() {
        return this.len_;
    }

    public boolean hasGt() {
        return this.hasGt;
    }

    public boolean hasGx() {
        return this.hasGx;
    }

    public boolean hasGy() {
        return this.hasGy;
    }

    public boolean hasLen() {
        return this.hasLen;
    }

    public final GridKey clear() {
        clearGx();
        clearGy();
        clearGt();
        clearLen();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iT;
        if (hasGx()) {
            iT = CodedOutputStreamMicro.t(1, getGx());
        } else {
            iT = 0;
        }
        if (hasGy()) {
            iT += CodedOutputStreamMicro.t(2, getGy());
        }
        if (hasGt()) {
            iT += CodedOutputStreamMicro.t(3, getGt());
        }
        if (hasLen()) {
            iT += CodedOutputStreamMicro.t(4, getLen());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasGx()) {
            codedOutputStreamMicro.r0(1, getGx());
        }
        if (hasGy()) {
            codedOutputStreamMicro.r0(2, getGy());
        }
        if (hasGt()) {
            codedOutputStreamMicro.r0(3, getGt());
        }
        if (hasLen()) {
            codedOutputStreamMicro.r0(4, getLen());
        }
    }
}
