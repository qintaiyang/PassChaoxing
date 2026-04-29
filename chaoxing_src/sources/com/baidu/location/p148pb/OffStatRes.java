package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OffStatRes extends AbstractC32311c {
    public static final int ERRMSG_FIELD_NUMBER = 2;
    public static final int ERRNUM_FIELD_NUMBER = 1;
    private boolean hasErrmsg;
    private boolean hasErrnum;
    private int errnum_ = 0;
    private C32309a errmsg_ = C32309a.f124847c;
    private int cachedSize = -1;

    public static OffStatRes parseFrom(C32310b c32310b) throws IOException {
        return new OffStatRes().mergeFrom(c32310b);
    }

    public OffStatRes clearErrmsg() {
        this.hasErrmsg = false;
        this.errmsg_ = C32309a.f124847c;
        return this;
    }

    public OffStatRes clearErrnum() {
        this.hasErrnum = false;
        this.errnum_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public OffStatRes mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setErrnum(c32310b.m131722s());
            } else if (iM131698H == 18) {
                setErrmsg(c32310b.m131715l());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public OffStatRes setErrmsg(C32309a c32309a) {
        this.hasErrmsg = true;
        this.errmsg_ = c32309a;
        return this;
    }

    public OffStatRes setErrnum(int i11) {
        this.hasErrnum = true;
        this.errnum_ = i11;
        return this;
    }

    public static OffStatRes parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffStatRes) new OffStatRes().mergeFrom(bArr);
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

    public boolean hasErrmsg() {
        return this.hasErrmsg;
    }

    public boolean hasErrnum() {
        return this.hasErrnum;
    }

    public final OffStatRes clear() {
        clearErrnum();
        clearErrmsg();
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
    }
}
