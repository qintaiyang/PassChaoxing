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
public final class GridValue extends c {
    public static final int DV_FIELD_NUMBER = 2;
    public static final int GK_FIELD_NUMBER = 1;
    public static final int IS_COMPRESSED_FIELD_NUMBER = 4;
    public static final int LEN_FIELD_NUMBER = 3;
    public static final int ORIG_FIELD_NUMBER = 5;
    private boolean hasGk;
    private boolean hasIsCompressed;
    private boolean hasLen;
    private boolean hasOrig;
    private GridKey gk_ = null;
    private List<DataValue> dv_ = Collections.EMPTY_LIST;
    private int len_ = 0;
    private boolean isCompressed_ = false;
    private Loc orig_ = null;
    private int cachedSize = -1;

    public static GridValue parseFrom(b bVar) throws IOException {
        return new GridValue().m26992mergeFrom(bVar);
    }

    public GridValue clearGk() {
        this.hasGk = false;
        this.gk_ = null;
        return this;
    }

    public GridValue clearIsCompressed() {
        this.hasIsCompressed = false;
        this.isCompressed_ = false;
        return this;
    }

    public GridValue clearLen() {
        this.hasLen = false;
        this.len_ = 0;
        return this;
    }

    public GridValue clearOrig() {
        this.hasOrig = false;
        this.orig_ = null;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public GridValue m26992mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                GridKey gridKey = new GridKey();
                bVar.u(gridKey);
                setGk(gridKey);
            } else if (iH == 18) {
                DataValue dataValue = new DataValue();
                bVar.u(dataValue);
                addDv(dataValue);
            } else if (iH == 24) {
                setLen(bVar.s());
            } else if (iH == 32) {
                setIsCompressed(bVar.k());
            } else if (iH == 42) {
                Loc loc = new Loc();
                bVar.u(loc);
                setOrig(loc);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public GridValue setIsCompressed(boolean z9) {
        this.hasIsCompressed = true;
        this.isCompressed_ = z9;
        return this;
    }

    public GridValue setLen(int i9) {
        this.hasLen = true;
        this.len_ = i9;
        return this;
    }

    public static GridValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (GridValue) new GridValue().mergeFrom(bArr);
    }

    public GridValue addDv(DataValue dataValue) {
        if (dataValue == null) {
            return this;
        }
        if (this.dv_.isEmpty()) {
            this.dv_ = new ArrayList();
        }
        this.dv_.add(dataValue);
        return this;
    }

    public GridValue clearDv() {
        this.dv_ = Collections.EMPTY_LIST;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public DataValue getDv(int i9) {
        return this.dv_.get(i9);
    }

    public int getDvCount() {
        return this.dv_.size();
    }

    public List<DataValue> getDvList() {
        return this.dv_;
    }

    public GridKey getGk() {
        return this.gk_;
    }

    public boolean getIsCompressed() {
        return this.isCompressed_;
    }

    public int getLen() {
        return this.len_;
    }

    public Loc getOrig() {
        return this.orig_;
    }

    public boolean hasGk() {
        return this.hasGk;
    }

    public boolean hasIsCompressed() {
        return this.hasIsCompressed;
    }

    public boolean hasLen() {
        return this.hasLen;
    }

    public boolean hasOrig() {
        return this.hasOrig;
    }

    public GridValue setDv(int i9, DataValue dataValue) {
        if (dataValue == null) {
            return this;
        }
        this.dv_.set(i9, dataValue);
        return this;
    }

    public GridValue setGk(GridKey gridKey) {
        if (gridKey == null) {
            return clearGk();
        }
        this.hasGk = true;
        this.gk_ = gridKey;
        return this;
    }

    public GridValue setOrig(Loc loc) {
        if (loc == null) {
            return clearOrig();
        }
        this.hasOrig = true;
        this.orig_ = loc;
        return this;
    }

    public final GridValue clear() {
        clearGk();
        clearDv();
        clearLen();
        clearIsCompressed();
        clearOrig();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iX;
        if (hasGk()) {
            iX = CodedOutputStreamMicro.x(1, getGk());
        } else {
            iX = 0;
        }
        Iterator<DataValue> it = getDvList().iterator();
        while (it.hasNext()) {
            iX += CodedOutputStreamMicro.x(2, it.next());
        }
        if (hasLen()) {
            iX += CodedOutputStreamMicro.t(3, getLen());
        }
        if (hasIsCompressed()) {
            iX += CodedOutputStreamMicro.b(4, getIsCompressed());
        }
        if (hasOrig()) {
            iX += CodedOutputStreamMicro.x(5, getOrig());
        }
        this.cachedSize = iX;
        return iX;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasGk()) {
            codedOutputStreamMicro.v0(1, getGk());
        }
        Iterator<DataValue> it = getDvList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(2, it.next());
        }
        if (hasLen()) {
            codedOutputStreamMicro.r0(3, getLen());
        }
        if (hasIsCompressed()) {
            codedOutputStreamMicro.Z(4, getIsCompressed());
        }
        if (hasOrig()) {
            codedOutputStreamMicro.v0(5, getOrig());
        }
    }
}
