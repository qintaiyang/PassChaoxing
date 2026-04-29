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
public final class OffAuthReq extends c {
    public static final int AK_FIELD_NUMBER = 2;
    public static final int CLIENT_INFO_FIELD_NUMBER = 7;
    public static final int CU_FIELD_NUMBER = 1;
    public static final int GTL_FIELD_NUMBER = 8;
    public static final int GT_FIELD_NUMBER = 6;
    public static final int LOC_FIELD_NUMBER = 3;
    public static final int SRC_FIELD_NUMBER = 5;
    public static final int TS_FIELD_NUMBER = 4;
    private a ak_;
    private int cachedSize;
    private a clientInfo_;
    private a cu_;
    private List<Integer> gt_;
    private List<GridTypeLen> gtl_;
    private boolean hasAk;
    private boolean hasClientInfo;
    private boolean hasCu;
    private boolean hasLoc;
    private boolean hasSrc;
    private boolean hasTs;
    private Loc loc_;
    private a src_;
    private long ts_;

    public static OffAuthReq parseFrom(b bVar) throws IOException {
        return new OffAuthReq().m26999mergeFrom(bVar);
    }

    public OffAuthReq clearAk() {
        this.hasAk = false;
        this.ak_ = a.c;
        return this;
    }

    public OffAuthReq clearClientInfo() {
        this.hasClientInfo = false;
        this.clientInfo_ = a.c;
        return this;
    }

    public OffAuthReq clearCu() {
        this.hasCu = false;
        this.cu_ = a.c;
        return this;
    }

    public OffAuthReq clearLoc() {
        this.hasLoc = false;
        this.loc_ = null;
        return this;
    }

    public OffAuthReq clearSrc() {
        this.hasSrc = false;
        this.src_ = a.c;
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OffAuthReq m26999mergeFrom(b bVar) throws IOException {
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
                Loc loc = new Loc();
                bVar.u(loc);
                setLoc(loc);
            } else if (iH == 32) {
                setTs(bVar.t());
            } else if (iH == 42) {
                setSrc(bVar.l());
            } else if (iH == 48) {
                addGt(bVar.s());
            } else if (iH == 58) {
                setClientInfo(bVar.l());
            } else if (iH == 66) {
                GridTypeLen gridTypeLen = new GridTypeLen();
                bVar.u(gridTypeLen);
                addGtl(gridTypeLen);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public OffAuthReq setAk(a aVar) {
        this.hasAk = true;
        this.ak_ = aVar;
        return this;
    }

    public OffAuthReq setClientInfo(a aVar) {
        this.hasClientInfo = true;
        this.clientInfo_ = aVar;
        return this;
    }

    public OffAuthReq setCu(a aVar) {
        this.hasCu = true;
        this.cu_ = aVar;
        return this;
    }

    public OffAuthReq setSrc(a aVar) {
        this.hasSrc = true;
        this.src_ = aVar;
        return this;
    }

    public OffAuthReq setTs(long j9) {
        this.hasTs = true;
        this.ts_ = j9;
        return this;
    }

    public static OffAuthReq parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OffAuthReq) new OffAuthReq().mergeFrom(bArr);
    }

    public OffAuthReq addGt(int i9) {
        if (this.gt_.isEmpty()) {
            this.gt_ = new ArrayList();
        }
        this.gt_.add(Integer.valueOf(i9));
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

    public int getGt(int i9) {
        return this.gt_.get(i9).intValue();
    }

    public int getGtCount() {
        return this.gt_.size();
    }

    public List<Integer> getGtList() {
        return this.gt_;
    }

    public GridTypeLen getGtl(int i9) {
        return this.gtl_.get(i9);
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

    public a getSrc() {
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

    public OffAuthReq setGt(int i9, int i10) {
        this.gt_.set(i9, Integer.valueOf(i10));
        return this;
    }

    public OffAuthReq setGtl(int i9, GridTypeLen gridTypeLen) {
        if (gridTypeLen == null) {
            return this;
        }
        this.gtl_.set(i9, gridTypeLen);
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
        a aVar = a.c;
        this.cu_ = aVar;
        this.ak_ = aVar;
        this.loc_ = null;
        this.ts_ = 0L;
        this.src_ = aVar;
        List list = Collections.EMPTY_LIST;
        this.gt_ = list;
        this.clientInfo_ = aVar;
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

    public int getSerializedSize() {
        int iF;
        int iU = 0;
        if (hasCu()) {
            iF = CodedOutputStreamMicro.f(1, getCu());
        } else {
            iF = 0;
        }
        if (hasAk()) {
            iF += CodedOutputStreamMicro.f(2, getAk());
        }
        if (hasLoc()) {
            iF += CodedOutputStreamMicro.x(3, getLoc());
        }
        if (hasTs()) {
            iF += CodedOutputStreamMicro.v(4, getTs());
        }
        if (hasSrc()) {
            iF += CodedOutputStreamMicro.f(5, getSrc());
        }
        Iterator<Integer> it = getGtList().iterator();
        while (it.hasNext()) {
            iU += CodedOutputStreamMicro.u(it.next().intValue());
        }
        int size = iF + iU + getGtList().size();
        if (hasClientInfo()) {
            size += CodedOutputStreamMicro.f(7, getClientInfo());
        }
        Iterator<GridTypeLen> it2 = getGtlList().iterator();
        while (it2.hasNext()) {
            size += CodedOutputStreamMicro.x(8, it2.next());
        }
        this.cachedSize = size;
        return size;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCu()) {
            codedOutputStreamMicro.d0(1, getCu());
        }
        if (hasAk()) {
            codedOutputStreamMicro.d0(2, getAk());
        }
        if (hasLoc()) {
            codedOutputStreamMicro.v0(3, getLoc());
        }
        if (hasTs()) {
            codedOutputStreamMicro.t0(4, getTs());
        }
        if (hasSrc()) {
            codedOutputStreamMicro.d0(5, getSrc());
        }
        Iterator<Integer> it = getGtList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.r0(6, it.next().intValue());
        }
        if (hasClientInfo()) {
            codedOutputStreamMicro.d0(7, getClientInfo());
        }
        Iterator<GridTypeLen> it2 = getGtlList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.v0(8, it2.next());
        }
    }
}
