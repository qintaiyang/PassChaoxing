package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OffDataRes extends AbstractC32311c {
    public static final int ERRMSG_FIELD_NUMBER = 2;
    public static final int ERRNUM_FIELD_NUMBER = 1;
    public static final int GV_FIELD_NUMBER = 3;
    private int cachedSize;
    private C32309a errmsg_;
    private int errnum_ = 0;
    private C32309a gv_;
    private boolean hasErrmsg;
    private boolean hasErrnum;
    private boolean hasGv;

    public static OffDataRes parseFrom(C32310b c32310b) throws IOException {
        return new OffDataRes().mergeFrom(c32310b);
    }

    public OffDataRes clearErrmsg() {
        this.hasErrmsg = false;
        this.errmsg_ = C32309a.f124847c;
        return this;
    }

    public OffDataRes clearErrnum() {
        this.hasErrnum = false;
        this.errnum_ = 0;
        return this;
    }

    public OffDataRes clearGv() {
        this.hasGv = false;
        this.gv_ = C32309a.f124847c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public OffDataRes mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setErrnum(c32310b.m131722s());
            } else if (iM131698H == 18) {
                setErrmsg(c32310b.m131715l());
            } else if (iM131698H == 26) {
                setGv(c32310b.m131715l());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public OffDataRes setErrmsg(C32309a c32309a) {
        this.hasErrmsg = true;
        this.errmsg_ = c32309a;
        return this;
    }

    public OffDataRes setErrnum(int i11) {
        this.hasErrnum = true;
        this.errnum_ = i11;
        return this;
    }

    public OffDataRes setGv(C32309a c32309a) {
        this.hasGv = true;
        this.gv_ = c32309a;
        return this;
    }

    public static OffDataRes parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffDataRes) new OffDataRes().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public C32309a getErrmsg() {
        return this.errmsg_;
    }

    public int getErrnum() {
        return this.errnum_;
    }

    public C32309a getGv() {
        return this.gv_;
    }

    public boolean hasErrmsg() {
        return this.hasErrmsg;
    }

    public boolean hasErrnum() {
        return this.hasErrnum;
    }

    public boolean hasGv() {
        return this.hasGv;
    }

    public OffDataRes() {
        C32309a c32309a = C32309a.f124847c;
        this.errmsg_ = c32309a;
        this.gv_ = c32309a;
        this.cachedSize = -1;
    }

    public final OffDataRes clear() {
        clearErrnum();
        clearErrmsg();
        clearGv();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108310f;
        if (hasErrnum()) {
            iM108310f = CodedOutputStreamMicro.m108324t(1, getErrnum());
        } else {
            iM108310f = 0;
        }
        if (hasErrmsg()) {
            iM108310f += CodedOutputStreamMicro.m108310f(2, getErrmsg());
        }
        if (hasGv()) {
            iM108310f += CodedOutputStreamMicro.m108310f(3, getGv());
        }
        this.cachedSize = iM108310f;
        return iM108310f;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasErrnum()) {
            codedOutputStreamMicro.m108373r0(1, getErrnum());
        }
        if (hasErrmsg()) {
            codedOutputStreamMicro.m108359d0(2, getErrmsg());
        }
        if (hasGv()) {
            codedOutputStreamMicro.m108359d0(3, getGv());
        }
    }
}
