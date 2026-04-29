package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OffDataReq extends AbstractC32311c {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 6;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int GK_FIELD_NUMBER = 5;
    public static final int SN_FIELD_NUMBER = 3;
    public static final int VKEY_FIELD_NUMBER = 4;
    private C32309a ak_;
    private int cachedSize;
    private C32309a clientInfo_;
    private C32309a cu_;
    private GridKey gk_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasGk;
    private boolean hasSn;
    private boolean hasVkey;
    private C32309a sn_;
    private C32309a vkey_;

    public static OffDataReq parseFrom(C32310b c32310b) throws IOException {
        return new OffDataReq().mergeFrom(c32310b);
    }

    public OffDataReq clearAk() {
        this.hasAk = false;
        this.ak_ = C32309a.f124847c;
        return this;
    }

    public OffDataReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = C32309a.f124847c;
        return this;
    }

    public OffDataReq clearCu() {
        this.hasCu = false;
        this.cu_ = C32309a.f124847c;
        return this;
    }

    public OffDataReq clearGk() {
        this.hasGk = false;
        this.gk_ = null;
        return this;
    }

    public OffDataReq clearSn() {
        this.hasSn = false;
        this.sn_ = C32309a.f124847c;
        return this;
    }

    public OffDataReq clearVkey() {
        this.hasVkey = false;
        this.vkey_ = C32309a.f124847c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public OffDataReq mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                setCu(c32310b.m131715l());
            } else if (iM131698H == 18) {
                setAk(c32310b.m131715l());
            } else if (iM131698H == 26) {
                setSn(c32310b.m131715l());
            } else if (iM131698H == 34) {
                setVkey(c32310b.m131715l());
            } else if (iM131698H == 42) {
                GridKey gridKey = new GridKey();
                c32310b.m131724u(gridKey);
                setGk(gridKey);
            } else if (iM131698H == 50) {
                setClientInfo(c32310b.m131715l());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public OffDataReq setAk(C32309a c32309a) {
        this.hasAk = true;
        this.ak_ = c32309a;
        return this;
    }

    public OffDataReq setClientInfo(C32309a c32309a) {
        this.hasClientInfo = true;
        this.clientInfo_ = c32309a;
        return this;
    }

    public OffDataReq setCu(C32309a c32309a) {
        this.hasCu = true;
        this.cu_ = c32309a;
        return this;
    }

    public OffDataReq setSn(C32309a c32309a) {
        this.hasSn = true;
        this.sn_ = c32309a;
        return this;
    }

    public OffDataReq setVkey(C32309a c32309a) {
        this.hasVkey = true;
        this.vkey_ = c32309a;
        return this;
    }

    public static OffDataReq parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffDataReq) new OffDataReq().mergeFrom(bArr);
    }

    public C32309a getAk() {
        return this.ak_;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public C32309a getClientInfo() {
        return this.clientInfo_;
    }

    public C32309a getCu() {
        return this.cu_;
    }

    public GridKey getGk() {
        return this.gk_;
    }

    public C32309a getSn() {
        return this.sn_;
    }

    public C32309a getVkey() {
        return this.vkey_;
    }

    public boolean hasAk() {
        return this.hasAk;
    }

    public boolean hasClientInfo() {
        return this.hasClientInfo;
    }

    public boolean hasCu() {
        return this.hasCu;
    }

    public boolean hasGk() {
        return this.hasGk;
    }

    public boolean hasSn() {
        return this.hasSn;
    }

    public boolean hasVkey() {
        return this.hasVkey;
    }

    public OffDataReq setGk(GridKey gridKey) {
        if (gridKey == null) {
            return clearGk();
        }
        this.hasGk = true;
        this.gk_ = gridKey;
        return this;
    }

    public OffDataReq() {
        C32309a c32309a = C32309a.f124847c;
        this.cu_ = c32309a;
        this.ak_ = c32309a;
        this.sn_ = c32309a;
        this.vkey_ = c32309a;
        this.gk_ = null;
        this.clientInfo_ = c32309a;
        this.cachedSize = -1;
    }

    public final OffDataReq clear() {
        clearCu();
        clearAk();
        clearSn();
        clearVkey();
        clearGk();
        clearClientInfo();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108310f;
        if (hasCu()) {
            iM108310f = CodedOutputStreamMicro.m108310f(1, getCu());
        } else {
            iM108310f = 0;
        }
        if (hasAk()) {
            iM108310f += CodedOutputStreamMicro.m108310f(2, getAk());
        }
        if (hasSn()) {
            iM108310f += CodedOutputStreamMicro.m108310f(3, getSn());
        }
        if (hasVkey()) {
            iM108310f += CodedOutputStreamMicro.m108310f(4, getVkey());
        }
        if (hasGk()) {
            iM108310f += CodedOutputStreamMicro.m108328x(5, getGk());
        }
        if (hasClientInfo()) {
            iM108310f += CodedOutputStreamMicro.m108310f(6, getClientInfo());
        }
        this.cachedSize = iM108310f;
        return iM108310f;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCu()) {
            codedOutputStreamMicro.m108359d0(1, getCu());
        }
        if (hasAk()) {
            codedOutputStreamMicro.m108359d0(2, getAk());
        }
        if (hasSn()) {
            codedOutputStreamMicro.m108359d0(3, getSn());
        }
        if (hasVkey()) {
            codedOutputStreamMicro.m108359d0(4, getVkey());
        }
        if (hasGk()) {
            codedOutputStreamMicro.m108377v0(5, getGk());
        }
        if (hasClientInfo()) {
            codedOutputStreamMicro.m108359d0(6, getClientInfo());
        }
    }
}
