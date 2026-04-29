package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OffAuthRes extends c {
    public static final int ERRMSG_FIELD_NUMBER = 2;
    public static final int ERRNUM_FIELD_NUMBER = 1;
    public static final int GKS_FIELD_NUMBER = 5;
    public static final int SN_FIELD_NUMBER = 4;
    public static final int VKEY_FIELD_NUMBER = 3;
    private int cachedSize;
    private a errmsg_;
    private int errnum_ = 0;
    private List<GridKey> gks_;
    private boolean hasErrmsg;
    private boolean hasErrnum;
    private boolean hasSn;
    private boolean hasVkey;
    private a sn_;
    private a vkey_;

    public static OffAuthRes parseFrom(b bVar) throws IOException {
        return new OffAuthRes().m27000mergeFrom(bVar);
    }

    public OffAuthRes clearErrmsg() {
        this.hasErrmsg = false;
        this.errmsg_ = a.c;
        return this;
    }

    public OffAuthRes clearErrnum() {
        this.hasErrnum = false;
        this.errnum_ = 0;
        return this;
    }

    public OffAuthRes clearSn() {
        this.hasSn = false;
        this.sn_ = a.c;
        return this;
    }

    public OffAuthRes clearVkey() {
        this.hasVkey = false;
        this.vkey_ = a.c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OffAuthRes m27000mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setErrnum(bVar.s());
            } else if (iH == 18) {
                setErrmsg(bVar.l());
            } else if (iH == 26) {
                setVkey(bVar.l());
            } else if (iH == 34) {
                setSn(bVar.l());
            } else if (iH == 42) {
                GridKey gridKey = new GridKey();
                bVar.u(gridKey);
                addGks(gridKey);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public OffAuthRes setErrmsg(a aVar) {
        this.hasErrmsg = true;
        this.errmsg_ = aVar;
        return this;
    }

    public OffAuthRes setErrnum(int i9) {
        this.hasErrnum = true;
        this.errnum_ = i9;
        return this;
    }

    public OffAuthRes setSn(a aVar) {
        this.hasSn = true;
        this.sn_ = aVar;
        return this;
    }

    public OffAuthRes setVkey(a aVar) {
        this.hasVkey = true;
        this.vkey_ = aVar;
        return this;
    }

    public static OffAuthRes parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffAuthRes) new OffAuthRes().mergeFrom(bArr);
    }

    public OffAuthRes addGks(GridKey gridKey) {
        if (gridKey == null) {
            return this;
        }
        if (this.gks_.isEmpty()) {
            this.gks_ = new ArrayList();
        }
        this.gks_.add(gridKey);
        return this;
    }

    public OffAuthRes clearGks() {
        this.gks_ = Collections.EMPTY_LIST;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getErrmsg() {
        return this.errmsg_;
    }

    public int getErrnum() {
        return this.errnum_;
    }

    public GridKey getGks(int i9) {
        return this.gks_.get(i9);
    }

    public int getGksCount() {
        return this.gks_.size();
    }

    public List<GridKey> getGksList() {
        return this.gks_;
    }

    public a getSn() {
        return this.sn_;
    }

    public a getVkey() {
        return this.vkey_;
    }

    public boolean hasErrmsg() {
        return this.hasErrmsg;
    }

    public boolean hasErrnum() {
        return this.hasErrnum;
    }

    public boolean hasSn() {
        return this.hasSn;
    }

    public boolean hasVkey() {
        return this.hasVkey;
    }

    public OffAuthRes setGks(int i9, GridKey gridKey) {
        if (gridKey == null) {
            return this;
        }
        this.gks_.set(i9, gridKey);
        return this;
    }

    public OffAuthRes() {
        a aVar = a.c;
        this.errmsg_ = aVar;
        this.vkey_ = aVar;
        this.sn_ = aVar;
        this.gks_ = Collections.EMPTY_LIST;
        this.cachedSize = -1;
    }

    public final OffAuthRes clear() {
        clearErrnum();
        clearErrmsg();
        clearVkey();
        clearSn();
        clearGks();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iX;
        if (hasErrnum()) {
            iX = CodedOutputStreamMicro.t(1, getErrnum());
        } else {
            iX = 0;
        }
        if (hasErrmsg()) {
            iX += CodedOutputStreamMicro.f(2, getErrmsg());
        }
        if (hasVkey()) {
            iX += CodedOutputStreamMicro.f(3, getVkey());
        }
        if (hasSn()) {
            iX += CodedOutputStreamMicro.f(4, getSn());
        }
        Iterator<GridKey> it = getGksList().iterator();
        while (it.hasNext()) {
            iX += CodedOutputStreamMicro.x(5, it.next());
        }
        this.cachedSize = iX;
        return iX;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasErrnum()) {
            codedOutputStreamMicro.r0(1, getErrnum());
        }
        if (hasErrmsg()) {
            codedOutputStreamMicro.d0(2, getErrmsg());
        }
        if (hasVkey()) {
            codedOutputStreamMicro.d0(3, getVkey());
        }
        if (hasSn()) {
            codedOutputStreamMicro.d0(4, getSn());
        }
        Iterator<GridKey> it = getGksList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(5, it.next());
        }
    }
}
