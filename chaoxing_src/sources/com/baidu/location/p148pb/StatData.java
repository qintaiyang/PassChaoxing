package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class StatData extends AbstractC32311c {
    public static final int ACCS_FIELD_NUMBER = 5;
    public static final int COSTS_FIELD_NUMBER = 6;
    public static final int LOAD_FAIL_CNT_FIELD_NUMBER = 2;
    public static final int LOAD_SUCC_CNT_FIELD_NUMBER = 1;
    public static final int LOC_FAIL_CNT_FIELD_NUMBER = 4;
    public static final int LOC_SUCC_CNT_FIELD_NUMBER = 3;
    private List<Integer> accs_;
    private int cachedSize;
    private List<Integer> costs_;
    private boolean hasLoadFailCnt;
    private boolean hasLoadSuccCnt;
    private boolean hasLocFailCnt;
    private boolean hasLocSuccCnt;
    private int loadSuccCnt_ = 0;
    private int loadFailCnt_ = 0;
    private int locSuccCnt_ = 0;
    private int locFailCnt_ = 0;

    public static StatData parseFrom(C32310b c32310b) throws IOException {
        return new StatData().mergeFrom(c32310b);
    }

    public StatData clearLoadFailCnt() {
        this.hasLoadFailCnt = false;
        this.loadFailCnt_ = 0;
        return this;
    }

    public StatData clearLoadSuccCnt() {
        this.hasLoadSuccCnt = false;
        this.loadSuccCnt_ = 0;
        return this;
    }

    public StatData clearLocFailCnt() {
        this.hasLocFailCnt = false;
        this.locFailCnt_ = 0;
        return this;
    }

    public StatData clearLocSuccCnt() {
        this.hasLocSuccCnt = false;
        this.locSuccCnt_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public StatData mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setLoadSuccCnt(c32310b.m131722s());
            } else if (iM131698H == 16) {
                setLoadFailCnt(c32310b.m131722s());
            } else if (iM131698H == 24) {
                setLocSuccCnt(c32310b.m131722s());
            } else if (iM131698H == 32) {
                setLocFailCnt(c32310b.m131722s());
            } else if (iM131698H == 40) {
                addAccs(c32310b.m131722s());
            } else if (iM131698H == 48) {
                addCosts(c32310b.m131722s());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public StatData setLoadFailCnt(int i11) {
        this.hasLoadFailCnt = true;
        this.loadFailCnt_ = i11;
        return this;
    }

    public StatData setLoadSuccCnt(int i11) {
        this.hasLoadSuccCnt = true;
        this.loadSuccCnt_ = i11;
        return this;
    }

    public StatData setLocFailCnt(int i11) {
        this.hasLocFailCnt = true;
        this.locFailCnt_ = i11;
        return this;
    }

    public StatData setLocSuccCnt(int i11) {
        this.hasLocSuccCnt = true;
        this.locSuccCnt_ = i11;
        return this;
    }

    public static StatData parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (StatData) new StatData().mergeFrom(bArr);
    }

    public StatData addAccs(int i11) {
        if (this.accs_.isEmpty()) {
            this.accs_ = new ArrayList();
        }
        this.accs_.add(Integer.valueOf(i11));
        return this;
    }

    public StatData addCosts(int i11) {
        if (this.costs_.isEmpty()) {
            this.costs_ = new ArrayList();
        }
        this.costs_.add(Integer.valueOf(i11));
        return this;
    }

    public StatData clearAccs() {
        this.accs_ = Collections.EMPTY_LIST;
        return this;
    }

    public StatData clearCosts() {
        this.costs_ = Collections.EMPTY_LIST;
        return this;
    }

    public int getAccs(int i11) {
        return this.accs_.get(i11).intValue();
    }

    public int getAccsCount() {
        return this.accs_.size();
    }

    public List<Integer> getAccsList() {
        return this.accs_;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCosts(int i11) {
        return this.costs_.get(i11).intValue();
    }

    public int getCostsCount() {
        return this.costs_.size();
    }

    public List<Integer> getCostsList() {
        return this.costs_;
    }

    public int getLoadFailCnt() {
        return this.loadFailCnt_;
    }

    public int getLoadSuccCnt() {
        return this.loadSuccCnt_;
    }

    public int getLocFailCnt() {
        return this.locFailCnt_;
    }

    public int getLocSuccCnt() {
        return this.locSuccCnt_;
    }

    public boolean hasLoadFailCnt() {
        return this.hasLoadFailCnt;
    }

    public boolean hasLoadSuccCnt() {
        return this.hasLoadSuccCnt;
    }

    public boolean hasLocFailCnt() {
        return this.hasLocFailCnt;
    }

    public boolean hasLocSuccCnt() {
        return this.hasLocSuccCnt;
    }

    public StatData setAccs(int i11, int i12) {
        this.accs_.set(i11, Integer.valueOf(i12));
        return this;
    }

    public StatData setCosts(int i11, int i12) {
        this.costs_.set(i11, Integer.valueOf(i12));
        return this;
    }

    public StatData() {
        List<Integer> list = Collections.EMPTY_LIST;
        this.accs_ = list;
        this.costs_ = list;
        this.cachedSize = -1;
    }

    public final StatData clear() {
        clearLoadSuccCnt();
        clearLoadFailCnt();
        clearLocSuccCnt();
        clearLocFailCnt();
        clearAccs();
        clearCosts();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        int iM108325u = 0;
        if (hasLoadSuccCnt()) {
            iM108324t = CodedOutputStreamMicro.m108324t(1, getLoadSuccCnt());
        } else {
            iM108324t = 0;
        }
        if (hasLoadFailCnt()) {
            iM108324t += CodedOutputStreamMicro.m108324t(2, getLoadFailCnt());
        }
        if (hasLocSuccCnt()) {
            iM108324t += CodedOutputStreamMicro.m108324t(3, getLocSuccCnt());
        }
        if (hasLocFailCnt()) {
            iM108324t += CodedOutputStreamMicro.m108324t(4, getLocFailCnt());
        }
        Iterator<Integer> it = getAccsList().iterator();
        int iM108325u2 = 0;
        while (it.hasNext()) {
            iM108325u2 += CodedOutputStreamMicro.m108325u(it.next().intValue());
        }
        int size = iM108324t + iM108325u2 + getAccsList().size();
        Iterator<Integer> it2 = getCostsList().iterator();
        while (it2.hasNext()) {
            iM108325u += CodedOutputStreamMicro.m108325u(it2.next().intValue());
        }
        int size2 = size + iM108325u + getCostsList().size();
        this.cachedSize = size2;
        return size2;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasLoadSuccCnt()) {
            codedOutputStreamMicro.m108373r0(1, getLoadSuccCnt());
        }
        if (hasLoadFailCnt()) {
            codedOutputStreamMicro.m108373r0(2, getLoadFailCnt());
        }
        if (hasLocSuccCnt()) {
            codedOutputStreamMicro.m108373r0(3, getLocSuccCnt());
        }
        if (hasLocFailCnt()) {
            codedOutputStreamMicro.m108373r0(4, getLocFailCnt());
        }
        Iterator<Integer> it = getAccsList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108373r0(5, it.next().intValue());
        }
        Iterator<Integer> it2 = getCostsList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.m108373r0(6, it2.next().intValue());
        }
    }
}
