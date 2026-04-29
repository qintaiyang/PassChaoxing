package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class GridKey extends AbstractC32311c {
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

    public static GridKey parseFrom(C32310b c32310b) throws IOException {
        return new GridKey().mergeFrom(c32310b);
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

    @Override // cx.AbstractC32311c
    public GridKey mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setGx(c32310b.m131722s());
            } else if (iM131698H == 16) {
                setGy(c32310b.m131722s());
            } else if (iM131698H == 24) {
                setGt(c32310b.m131722s());
            } else if (iM131698H == 32) {
                setLen(c32310b.m131722s());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public GridKey setGt(int i11) {
        this.hasGt = true;
        this.gt_ = i11;
        return this;
    }

    public GridKey setGx(int i11) {
        this.hasGx = true;
        this.gx_ = i11;
        return this;
    }

    public GridKey setGy(int i11) {
        this.hasGy = true;
        this.gy_ = i11;
        return this;
    }

    public GridKey setLen(int i11) {
        this.hasLen = true;
        this.len_ = i11;
        return this;
    }

    public static GridKey parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (GridKey) new GridKey().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasGx()) {
            iM108324t = CodedOutputStreamMicro.m108324t(1, getGx());
        } else {
            iM108324t = 0;
        }
        if (hasGy()) {
            iM108324t += CodedOutputStreamMicro.m108324t(2, getGy());
        }
        if (hasGt()) {
            iM108324t += CodedOutputStreamMicro.m108324t(3, getGt());
        }
        if (hasLen()) {
            iM108324t += CodedOutputStreamMicro.m108324t(4, getLen());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasGx()) {
            codedOutputStreamMicro.m108373r0(1, getGx());
        }
        if (hasGy()) {
            codedOutputStreamMicro.m108373r0(2, getGy());
        }
        if (hasGt()) {
            codedOutputStreamMicro.m108373r0(3, getGt());
        }
        if (hasLen()) {
            codedOutputStreamMicro.m108373r0(4, getLen());
        }
    }
}
