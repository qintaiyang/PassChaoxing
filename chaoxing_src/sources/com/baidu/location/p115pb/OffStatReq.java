package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OffStatReq extends c {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 5;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int SD_FIELD_NUMBER = 4;
    public static final int TS_FIELD_NUMBER = 3;
    private a ak_;
    private int cachedSize;
    private a clientInfo_;
    private a cu_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasSd;
    private boolean hasTs;
    private StatData sd_;
    private long ts_;

    public static OffStatReq parseFrom(b bVar) throws IOException {
        return new OffStatReq().m27003mergeFrom(bVar);
    }

    public OffStatReq clearAk() {
        this.hasAk = false;
        this.ak_ = a.c;
        return this;
    }

    public OffStatReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = a.c;
        return this;
    }

    public OffStatReq clearCu() {
        this.hasCu = false;
        this.cu_ = a.c;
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OffStatReq m27003mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                setCu(bVar.l());
            } else if (iH == 18) {
                setAk(bVar.l());
            } else if (iH == 24) {
                setTs(bVar.t());
            } else if (iH == 34) {
                StatData statData = new StatData();
                bVar.u(statData);
                setSd(statData);
            } else if (iH == 42) {
                setClientInfo(bVar.l());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public OffStatReq setAk(a aVar) {
        this.hasAk = true;
        this.ak_ = aVar;
        return this;
    }

    public OffStatReq setClientInfo(a aVar) {
        this.hasClientInfo = true;
        this.clientInfo_ = aVar;
        return this;
    }

    public OffStatReq setCu(a aVar) {
        this.hasCu = true;
        this.cu_ = aVar;
        return this;
    }

    public OffStatReq setTs(long j9) {
        this.hasTs = true;
        this.ts_ = j9;
        return this;
    }

    public static OffStatReq parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffStatReq) new OffStatReq().mergeFrom(bArr);
    }

    public a getAk() {
        return this.ak_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getClientInfo() {
        return this.clientInfo_;
    }

    public a getCu() {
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
        a aVar = a.c;
        this.cu_ = aVar;
        this.ak_ = aVar;
        this.ts_ = 0L;
        this.sd_ = null;
        this.clientInfo_ = aVar;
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

    public int getSerializedSize() {
        int iF;
        if (hasCu()) {
            iF = CodedOutputStreamMicro.f(1, getCu());
        } else {
            iF = 0;
        }
        if (hasAk()) {
            iF += CodedOutputStreamMicro.f(2, getAk());
        }
        if (hasTs()) {
            iF += CodedOutputStreamMicro.v(3, getTs());
        }
        if (hasSd()) {
            iF += CodedOutputStreamMicro.x(4, getSd());
        }
        if (hasClientInfo()) {
            iF += CodedOutputStreamMicro.f(5, getClientInfo());
        }
        this.cachedSize = iF;
        return iF;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCu()) {
            codedOutputStreamMicro.d0(1, getCu());
        }
        if (hasAk()) {
            codedOutputStreamMicro.d0(2, getAk());
        }
        if (hasTs()) {
            codedOutputStreamMicro.t0(3, getTs());
        }
        if (hasSd()) {
            codedOutputStreamMicro.v0(4, getSd());
        }
        if (hasClientInfo()) {
            codedOutputStreamMicro.d0(5, getClientInfo());
        }
    }
}
