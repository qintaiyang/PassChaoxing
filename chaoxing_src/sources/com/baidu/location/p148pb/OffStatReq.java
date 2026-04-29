package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OffStatReq extends AbstractC32311c {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 5;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int SD_FIELD_NUMBER = 4;
    public static final int TS_FIELD_NUMBER = 3;
    private C32309a ak_;
    private int cachedSize;
    private C32309a clientInfo_;
    private C32309a cu_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasSd;
    private boolean hasTs;
    private StatData sd_;
    private long ts_;

    public static OffStatReq parseFrom(C32310b c32310b) throws IOException {
        return new OffStatReq().mergeFrom(c32310b);
    }

    public OffStatReq clearAk() {
        this.hasAk = false;
        this.ak_ = C32309a.f124847c;
        return this;
    }

    public OffStatReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = C32309a.f124847c;
        return this;
    }

    public OffStatReq clearCu() {
        this.hasCu = false;
        this.cu_ = C32309a.f124847c;
        return this;
    }

    public OffStatReq clearSd() {
        this.hasSd = false;
        this.sd_ = null;
        return this;
    }

    public OffStatReq clearTs() {
        this.hasTs = false;
        this.ts_ = 0L;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public OffStatReq mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                setCu(c32310b.m131715l());
            } else if (iM131698H == 18) {
                setAk(c32310b.m131715l());
            } else if (iM131698H == 24) {
                setTs(c32310b.m131723t());
            } else if (iM131698H == 34) {
                StatData statData = new StatData();
                c32310b.m131724u(statData);
                setSd(statData);
            } else if (iM131698H == 42) {
                setClientInfo(c32310b.m131715l());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public OffStatReq setAk(C32309a c32309a) {
        this.hasAk = true;
        this.ak_ = c32309a;
        return this;
    }

    public OffStatReq setClientInfo(C32309a c32309a) {
        this.hasClientInfo = true;
        this.clientInfo_ = c32309a;
        return this;
    }

    public OffStatReq setCu(C32309a c32309a) {
        this.hasCu = true;
        this.cu_ = c32309a;
        return this;
    }

    public OffStatReq setTs(long j11) {
        this.hasTs = true;
        this.ts_ = j11;
        return this;
    }

    public static OffStatReq parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffStatReq) new OffStatReq().mergeFrom(bArr);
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

    public StatData getSd() {
        return this.sd_;
    }

    public long getTs() {
        return this.ts_;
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

    public boolean hasSd() {
        return this.hasSd;
    }

    public boolean hasTs() {
        return this.hasTs;
    }

    public OffStatReq setSd(StatData statData) {
        if (statData == null) {
            return clearSd();
        }
        this.hasSd = true;
        this.sd_ = statData;
        return this;
    }

    public OffStatReq() {
        C32309a c32309a = C32309a.f124847c;
        this.cu_ = c32309a;
        this.ak_ = c32309a;
        this.ts_ = 0L;
        this.sd_ = null;
        this.clientInfo_ = c32309a;
        this.cachedSize = -1;
    }

    public final OffStatReq clear() {
        clearCu();
        clearAk();
        clearTs();
        clearSd();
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
        if (hasTs()) {
            iM108310f += CodedOutputStreamMicro.m108326v(3, getTs());
        }
        if (hasSd()) {
            iM108310f += CodedOutputStreamMicro.m108328x(4, getSd());
        }
        if (hasClientInfo()) {
            iM108310f += CodedOutputStreamMicro.m108310f(5, getClientInfo());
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
        if (hasTs()) {
            codedOutputStreamMicro.m108375t0(3, getTs());
        }
        if (hasSd()) {
            codedOutputStreamMicro.m108377v0(4, getSd());
        }
        if (hasClientInfo()) {
            codedOutputStreamMicro.m108359d0(5, getClientInfo());
        }
    }
}
