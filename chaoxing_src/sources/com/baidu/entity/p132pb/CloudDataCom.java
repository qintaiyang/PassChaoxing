package com.baidu.entity.p132pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CloudDataCom extends AbstractC32311c {
    public static final int BASE_FIELD_NUMBER = 1;
    public static final int DETAIL_FIELD_NUMBER = 2;
    private boolean hasBase;
    private boolean hasDetail;
    private CloudDataBase base_ = null;
    private C32309a detail_ = C32309a.f124847c;
    private int cachedSize = -1;

    public static CloudDataCom parseFrom(C32310b c32310b) throws IOException {
        return new CloudDataCom().mergeFrom(c32310b);
    }

    public CloudDataCom clearBase() {
        this.hasBase = false;
        this.base_ = null;
        return this;
    }

    public CloudDataCom clearDetail() {
        this.hasDetail = false;
        this.detail_ = C32309a.f124847c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public CloudDataCom mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                CloudDataBase cloudDataBase = new CloudDataBase();
                c32310b.m131724u(cloudDataBase);
                setBase(cloudDataBase);
            } else if (iM131698H == 18) {
                setDetail(c32310b.m131715l());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public CloudDataCom setDetail(C32309a c32309a) {
        this.hasDetail = true;
        this.detail_ = c32309a;
        return this;
    }

    public static CloudDataCom parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CloudDataCom) new CloudDataCom().mergeFrom(bArr);
    }

    public CloudDataBase getBase() {
        return this.base_;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public C32309a getDetail() {
        return this.detail_;
    }

    public boolean hasBase() {
        return this.hasBase;
    }

    public boolean hasDetail() {
        return this.hasDetail;
    }

    public CloudDataCom setBase(CloudDataBase cloudDataBase) {
        if (cloudDataBase == null) {
            return clearBase();
        }
        this.hasBase = true;
        this.base_ = cloudDataBase;
        return this;
    }

    public final CloudDataCom clear() {
        clearBase();
        clearDetail();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108310f;
        if (hasBase()) {
            iM108310f = CodedOutputStreamMicro.m108328x(1, getBase());
        } else {
            iM108310f = 0;
        }
        if (hasDetail()) {
            iM108310f += CodedOutputStreamMicro.m108310f(2, getDetail());
        }
        this.cachedSize = iM108310f;
        return iM108310f;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasBase()) {
            codedOutputStreamMicro.m108377v0(1, getBase());
        }
        if (hasDetail()) {
            codedOutputStreamMicro.m108359d0(2, getDetail());
        }
    }
}
