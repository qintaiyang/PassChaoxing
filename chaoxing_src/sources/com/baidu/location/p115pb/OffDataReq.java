package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OffDataReq extends c {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 6;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int GK_FIELD_NUMBER = 5;
    public static final int SN_FIELD_NUMBER = 3;
    public static final int VKEY_FIELD_NUMBER = 4;
    private a ak_;
    private int cachedSize;
    private a clientInfo_;
    private a cu_;
    private GridKey gk_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasGk;
    private boolean hasSn;
    private boolean hasVkey;
    private a sn_;
    private a vkey_;

    public static OffDataReq parseFrom(b bVar) throws IOException {
        return new OffDataReq().m27001mergeFrom(bVar);
    }

    public OffDataReq clearAk() {
        this.hasAk = false;
        this.ak_ = a.c;
        return this;
    }

    public OffDataReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = a.c;
        return this;
    }

    public OffDataReq clearCu() {
        this.hasCu = false;
        this.cu_ = a.c;
        return this;
    }

    public OffDataReq clearGk() {
        this.hasGk = false;
        this.gk_ = null;
        return this;
    }

    public OffDataReq clearSn() {
        this.hasSn = false;
        this.sn_ = a.c;
        return this;
    }

    public OffDataReq clearVkey() {
        this.hasVkey = false;
        this.vkey_ = a.c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OffDataReq m27001mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                setCu(bVar.l());
            } else if (iH == 18) {
                setAk(bVar.l());
            } else if (iH == 26) {
                setSn(bVar.l());
            } else if (iH == 34) {
                setVkey(bVar.l());
            } else if (iH == 42) {
                GridKey gridKey = new GridKey();
                bVar.u(gridKey);
                setGk(gridKey);
            } else if (iH == 50) {
                setClientInfo(bVar.l());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public OffDataReq setAk(a aVar) {
        this.hasAk = true;
        this.ak_ = aVar;
        return this;
    }

    public OffDataReq setClientInfo(a aVar) {
        this.hasClientInfo = true;
        this.clientInfo_ = aVar;
        return this;
    }

    public OffDataReq setCu(a aVar) {
        this.hasCu = true;
        this.cu_ = aVar;
        return this;
    }

    public OffDataReq setSn(a aVar) {
        this.hasSn = true;
        this.sn_ = aVar;
        return this;
    }

    public OffDataReq setVkey(a aVar) {
        this.hasVkey = true;
        this.vkey_ = aVar;
        return this;
    }

    public static OffDataReq parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffDataReq) new OffDataReq().mergeFrom(bArr);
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

    public GridKey getGk() {
        return this.gk_;
    }

    public a getSn() {
        return this.sn_;
    }

    public a getVkey() {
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
        a aVar = a.c;
        this.cu_ = aVar;
        this.ak_ = aVar;
        this.sn_ = aVar;
        this.vkey_ = aVar;
        this.gk_ = null;
        this.clientInfo_ = aVar;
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
        if (hasSn()) {
            iF += CodedOutputStreamMicro.f(3, getSn());
        }
        if (hasVkey()) {
            iF += CodedOutputStreamMicro.f(4, getVkey());
        }
        if (hasGk()) {
            iF += CodedOutputStreamMicro.x(5, getGk());
        }
        if (hasClientInfo()) {
            iF += CodedOutputStreamMicro.f(6, getClientInfo());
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
        if (hasSn()) {
            codedOutputStreamMicro.d0(3, getSn());
        }
        if (hasVkey()) {
            codedOutputStreamMicro.d0(4, getVkey());
        }
        if (hasGk()) {
            codedOutputStreamMicro.v0(5, getGk());
        }
        if (hasClientInfo()) {
            codedOutputStreamMicro.d0(6, getClientInfo());
        }
    }
}
