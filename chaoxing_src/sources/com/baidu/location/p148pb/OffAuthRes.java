package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OffAuthRes extends AbstractC32311c {
    public static final int ERRMSG_FIELD_NUMBER = 2;
    public static final int ERRNUM_FIELD_NUMBER = 1;
    public static final int GKS_FIELD_NUMBER = 5;
    public static final int SN_FIELD_NUMBER = 4;
    public static final int VKEY_FIELD_NUMBER = 3;
    private int cachedSize;
    private C32309a errmsg_;
    private int errnum_ = 0;
    private List<GridKey> gks_;
    private boolean hasErrmsg;
    private boolean hasErrnum;
    private boolean hasSn;
    private boolean hasVkey;
    private C32309a sn_;
    private C32309a vkey_;

    public static OffAuthRes parseFrom(C32310b c32310b) throws IOException {
        return new OffAuthRes().mergeFrom(c32310b);
    }

    public OffAuthRes clearErrmsg() {
        this.hasErrmsg = false;
        this.errmsg_ = C32309a.f124847c;
        return this;
    }

    public OffAuthRes clearErrnum() {
        this.hasErrnum = false;
        this.errnum_ = 0;
        return this;
    }

    public OffAuthRes clearSn() {
        this.hasSn = false;
        this.sn_ = C32309a.f124847c;
        return this;
    }

    public OffAuthRes clearVkey() {
        this.hasVkey = false;
        this.vkey_ = C32309a.f124847c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public OffAuthRes mergeFrom(C32310b c32310b) throws IOException {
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
                setVkey(c32310b.m131715l());
            } else if (iM131698H == 34) {
                setSn(c32310b.m131715l());
            } else if (iM131698H == 42) {
                GridKey gridKey = new GridKey();
                c32310b.m131724u(gridKey);
                addGks(gridKey);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public OffAuthRes setErrmsg(C32309a c32309a) {
        this.hasErrmsg = true;
        this.errmsg_ = c32309a;
        return this;
    }

    public OffAuthRes setErrnum(int i11) {
        this.hasErrnum = true;
        this.errnum_ = i11;
        return this;
    }

    public OffAuthRes setSn(C32309a c32309a) {
        this.hasSn = true;
        this.sn_ = c32309a;
        return this;
    }

    public OffAuthRes setVkey(C32309a c32309a) {
        this.hasVkey = true;
        this.vkey_ = c32309a;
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

    public GridKey getGks(int i11) {
        return this.gks_.get(i11);
    }

    public int getGksCount() {
        return this.gks_.size();
    }

    public List<GridKey> getGksList() {
        return this.gks_;
    }

    public C32309a getSn() {
        return this.sn_;
    }

    public C32309a getVkey() {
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

    public OffAuthRes setGks(int i11, GridKey gridKey) {
        if (gridKey == null) {
            return this;
        }
        this.gks_.set(i11, gridKey);
        return this;
    }

    public OffAuthRes() {
        C32309a c32309a = C32309a.f124847c;
        this.errmsg_ = c32309a;
        this.vkey_ = c32309a;
        this.sn_ = c32309a;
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108328x;
        if (hasErrnum()) {
            iM108328x = CodedOutputStreamMicro.m108324t(1, getErrnum());
        } else {
            iM108328x = 0;
        }
        if (hasErrmsg()) {
            iM108328x += CodedOutputStreamMicro.m108310f(2, getErrmsg());
        }
        if (hasVkey()) {
            iM108328x += CodedOutputStreamMicro.m108310f(3, getVkey());
        }
        if (hasSn()) {
            iM108328x += CodedOutputStreamMicro.m108310f(4, getSn());
        }
        Iterator<GridKey> it = getGksList().iterator();
        while (it.hasNext()) {
            iM108328x += CodedOutputStreamMicro.m108328x(5, it.next());
        }
        this.cachedSize = iM108328x;
        return iM108328x;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasErrnum()) {
            codedOutputStreamMicro.m108373r0(1, getErrnum());
        }
        if (hasErrmsg()) {
            codedOutputStreamMicro.m108359d0(2, getErrmsg());
        }
        if (hasVkey()) {
            codedOutputStreamMicro.m108359d0(3, getVkey());
        }
        if (hasSn()) {
            codedOutputStreamMicro.m108359d0(4, getSn());
        }
        Iterator<GridKey> it = getGksList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(5, it.next());
        }
    }
}
