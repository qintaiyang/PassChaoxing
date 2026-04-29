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
public final class OffAuthReq extends AbstractC32311c {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 7;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int GTL_FIELD_NUMBER = 8;
    public static final int GT_FIELD_NUMBER = 6;
    public static final int LOC_FIELD_NUMBER = 3;
    public static final int SRC_FIELD_NUMBER = 5;
    public static final int TS_FIELD_NUMBER = 4;
    private C32309a ak_;
    private int cachedSize;
    private C32309a clientInfo_;
    private C32309a cu_;
    private List<Integer> gt_;
    private List<GridTypeLen> gtl_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasLoc;
    private boolean hasSrc;
    private boolean hasTs;
    private Loc loc_;
    private C32309a src_;
    private long ts_;

    public static OffAuthReq parseFrom(C32310b c32310b) throws IOException {
        return new OffAuthReq().mergeFrom(c32310b);
    }

    public OffAuthReq clearAk() {
        this.hasAk = false;
        this.ak_ = C32309a.f124847c;
        return this;
    }

    public OffAuthReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = C32309a.f124847c;
        return this;
    }

    public OffAuthReq clearCu() {
        this.hasCu = false;
        this.cu_ = C32309a.f124847c;
        return this;
    }

    public OffAuthReq clearLoc() {
        this.hasLoc = false;
        this.loc_ = null;
        return this;
    }

    public OffAuthReq clearSrc() {
        this.hasSrc = false;
        this.src_ = C32309a.f124847c;
        return this;
    }

    public OffAuthReq clearTs() {
        this.hasTs = false;
        this.ts_ = 0L;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public OffAuthReq mergeFrom(C32310b c32310b) throws IOException {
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
                Loc loc = new Loc();
                c32310b.m131724u(loc);
                setLoc(loc);
            } else if (iM131698H == 32) {
                setTs(c32310b.m131723t());
            } else if (iM131698H == 42) {
                setSrc(c32310b.m131715l());
            } else if (iM131698H == 48) {
                addGt(c32310b.m131722s());
            } else if (iM131698H == 58) {
                setClientInfo(c32310b.m131715l());
            } else if (iM131698H == 66) {
                GridTypeLen gridTypeLen = new GridTypeLen();
                c32310b.m131724u(gridTypeLen);
                addGtl(gridTypeLen);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public OffAuthReq setAk(C32309a c32309a) {
        this.hasAk = true;
        this.ak_ = c32309a;
        return this;
    }

    public OffAuthReq setClientInfo(C32309a c32309a) {
        this.hasClientInfo = true;
        this.clientInfo_ = c32309a;
        return this;
    }

    public OffAuthReq setCu(C32309a c32309a) {
        this.hasCu = true;
        this.cu_ = c32309a;
        return this;
    }

    public OffAuthReq setSrc(C32309a c32309a) {
        this.hasSrc = true;
        this.src_ = c32309a;
        return this;
    }

    public OffAuthReq setTs(long j11) {
        this.hasTs = true;
        this.ts_ = j11;
        return this;
    }

    public static OffAuthReq parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffAuthReq) new OffAuthReq().mergeFrom(bArr);
    }

    public OffAuthReq addGt(int i11) {
        if (this.gt_.isEmpty()) {
            this.gt_ = new ArrayList();
        }
        this.gt_.add(Integer.valueOf(i11));
        return this;
    }

    public OffAuthReq addGtl(GridTypeLen gridTypeLen) {
        if (gridTypeLen == null) {
            return this;
        }
        if (this.gtl_.isEmpty()) {
            this.gtl_ = new ArrayList();
        }
        this.gtl_.add(gridTypeLen);
        return this;
    }

    public OffAuthReq clearGt() {
        this.gt_ = Collections.EMPTY_LIST;
        return this;
    }

    public OffAuthReq clearGtl() {
        this.gtl_ = Collections.EMPTY_LIST;
        return this;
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

    public int getGt(int i11) {
        return this.gt_.get(i11).intValue();
    }

    public int getGtCount() {
        return this.gt_.size();
    }

    public List<Integer> getGtList() {
        return this.gt_;
    }

    public GridTypeLen getGtl(int i11) {
        return this.gtl_.get(i11);
    }

    public int getGtlCount() {
        return this.gtl_.size();
    }

    public List<GridTypeLen> getGtlList() {
        return this.gtl_;
    }

    public Loc getLoc() {
        return this.loc_;
    }

    public C32309a getSrc() {
        return this.src_;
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

    public boolean hasLoc() {
        return this.hasLoc;
    }

    public boolean hasSrc() {
        return this.hasSrc;
    }

    public boolean hasTs() {
        return this.hasTs;
    }

    public OffAuthReq setGt(int i11, int i12) {
        this.gt_.set(i11, Integer.valueOf(i12));
        return this;
    }

    public OffAuthReq setGtl(int i11, GridTypeLen gridTypeLen) {
        if (gridTypeLen == null) {
            return this;
        }
        this.gtl_.set(i11, gridTypeLen);
        return this;
    }

    public OffAuthReq setLoc(Loc loc) {
        if (loc == null) {
            return clearLoc();
        }
        this.hasLoc = true;
        this.loc_ = loc;
        return this;
    }

    public OffAuthReq() {
        C32309a c32309a = C32309a.f124847c;
        this.cu_ = c32309a;
        this.ak_ = c32309a;
        this.loc_ = null;
        this.ts_ = 0L;
        this.src_ = c32309a;
        List list = Collections.EMPTY_LIST;
        this.gt_ = list;
        this.clientInfo_ = c32309a;
        this.gtl_ = list;
        this.cachedSize = -1;
    }

    public final OffAuthReq clear() {
        clearCu();
        clearAk();
        clearLoc();
        clearTs();
        clearSrc();
        clearGt();
        clearClientInfo();
        clearGtl();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108310f;
        int iM108325u = 0;
        if (hasCu()) {
            iM108310f = CodedOutputStreamMicro.m108310f(1, getCu());
        } else {
            iM108310f = 0;
        }
        if (hasAk()) {
            iM108310f += CodedOutputStreamMicro.m108310f(2, getAk());
        }
        if (hasLoc()) {
            iM108310f += CodedOutputStreamMicro.m108328x(3, getLoc());
        }
        if (hasTs()) {
            iM108310f += CodedOutputStreamMicro.m108326v(4, getTs());
        }
        if (hasSrc()) {
            iM108310f += CodedOutputStreamMicro.m108310f(5, getSrc());
        }
        Iterator<Integer> it = getGtList().iterator();
        while (it.hasNext()) {
            iM108325u += CodedOutputStreamMicro.m108325u(it.next().intValue());
        }
        int size = iM108310f + iM108325u + getGtList().size();
        if (hasClientInfo()) {
            size += CodedOutputStreamMicro.m108310f(7, getClientInfo());
        }
        Iterator<GridTypeLen> it2 = getGtlList().iterator();
        while (it2.hasNext()) {
            size += CodedOutputStreamMicro.m108328x(8, it2.next());
        }
        this.cachedSize = size;
        return size;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCu()) {
            codedOutputStreamMicro.m108359d0(1, getCu());
        }
        if (hasAk()) {
            codedOutputStreamMicro.m108359d0(2, getAk());
        }
        if (hasLoc()) {
            codedOutputStreamMicro.m108377v0(3, getLoc());
        }
        if (hasTs()) {
            codedOutputStreamMicro.m108375t0(4, getTs());
        }
        if (hasSrc()) {
            codedOutputStreamMicro.m108359d0(5, getSrc());
        }
        Iterator<Integer> it = getGtList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108373r0(6, it.next().intValue());
        }
        if (hasClientInfo()) {
            codedOutputStreamMicro.m108359d0(7, getClientInfo());
        }
        Iterator<GridTypeLen> it2 = getGtlList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.m108377v0(8, it2.next());
        }
    }
}
