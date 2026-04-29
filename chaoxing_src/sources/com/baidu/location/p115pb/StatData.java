package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class StatData extends c {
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

    public static StatData parseFrom(b bVar) throws IOException {
        return new StatData().m27008mergeFrom(bVar);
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public StatData m27008mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setLoadSuccCnt(bVar.s());
            } else if (iH == 16) {
                setLoadFailCnt(bVar.s());
            } else if (iH == 24) {
                setLocSuccCnt(bVar.s());
            } else if (iH == 32) {
                setLocFailCnt(bVar.s());
            } else if (iH == 40) {
                addAccs(bVar.s());
            } else if (iH == 48) {
                addCosts(bVar.s());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public StatData setLoadFailCnt(int i9) {
        this.hasLoadFailCnt = true;
        this.loadFailCnt_ = i9;
        return this;
    }

    public StatData setLoadSuccCnt(int i9) {
        this.hasLoadSuccCnt = true;
        this.loadSuccCnt_ = i9;
        return this;
    }

    public StatData setLocFailCnt(int i9) {
        this.hasLocFailCnt = true;
        this.locFailCnt_ = i9;
        return this;
    }

    public StatData setLocSuccCnt(int i9) {
        this.hasLocSuccCnt = true;
        this.locSuccCnt_ = i9;
        return this;
    }

    public static StatData parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (StatData) new StatData().mergeFrom(bArr);
    }

    public StatData addAccs(int i9) {
        if (this.accs_.isEmpty()) {
            this.accs_ = new ArrayList();
        }
        this.accs_.add(Integer.valueOf(i9));
        return this;
    }

    public StatData addCosts(int i9) {
        if (this.costs_.isEmpty()) {
            this.costs_ = new ArrayList();
        }
        this.costs_.add(Integer.valueOf(i9));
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

    public int getAccs(int i9) {
        return this.accs_.get(i9).intValue();
    }

    public int getAccsCount() {
        return this.accs_.size();
    }

    public List<Integer> getAccsList() {
        return this.accs_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCosts(int i9) {
        return this.costs_.get(i9).intValue();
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

    public StatData setAccs(int i9, int i10) {
        this.accs_.set(i9, Integer.valueOf(i10));
        return this;
    }

    public StatData setCosts(int i9, int i10) {
        this.costs_.set(i9, Integer.valueOf(i10));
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

    public int getSerializedSize() {
        int iT;
        int iU = 0;
        if (hasLoadSuccCnt()) {
            iT = CodedOutputStreamMicro.t(1, getLoadSuccCnt());
        } else {
            iT = 0;
        }
        if (hasLoadFailCnt()) {
            iT += CodedOutputStreamMicro.t(2, getLoadFailCnt());
        }
        if (hasLocSuccCnt()) {
            iT += CodedOutputStreamMicro.t(3, getLocSuccCnt());
        }
        if (hasLocFailCnt()) {
            iT += CodedOutputStreamMicro.t(4, getLocFailCnt());
        }
        Iterator<Integer> it = getAccsList().iterator();
        int iU2 = 0;
        while (it.hasNext()) {
            iU2 += CodedOutputStreamMicro.u(it.next().intValue());
        }
        int size = iT + iU2 + getAccsList().size();
        Iterator<Integer> it2 = getCostsList().iterator();
        while (it2.hasNext()) {
            iU += CodedOutputStreamMicro.u(it2.next().intValue());
        }
        int size2 = size + iU + getCostsList().size();
        this.cachedSize = size2;
        return size2;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasLoadSuccCnt()) {
            codedOutputStreamMicro.r0(1, getLoadSuccCnt());
        }
        if (hasLoadFailCnt()) {
            codedOutputStreamMicro.r0(2, getLoadFailCnt());
        }
        if (hasLocSuccCnt()) {
            codedOutputStreamMicro.r0(3, getLocSuccCnt());
        }
        if (hasLocFailCnt()) {
            codedOutputStreamMicro.r0(4, getLocFailCnt());
        }
        Iterator<Integer> it = getAccsList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.r0(5, it.next().intValue());
        }
        Iterator<Integer> it2 = getCostsList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.r0(6, it2.next().intValue());
        }
    }
}
