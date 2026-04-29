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
public final class GridValue extends AbstractC32311c {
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

    public static GridValue parseFrom(C32310b c32310b) throws IOException {
        return new GridValue().mergeFrom(c32310b);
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

    @Override // cx.AbstractC32311c
    public GridValue mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                GridKey gridKey = new GridKey();
                c32310b.m131724u(gridKey);
                setGk(gridKey);
            } else if (iM131698H == 18) {
                DataValue dataValue = new DataValue();
                c32310b.m131724u(dataValue);
                addDv(dataValue);
            } else if (iM131698H == 24) {
                setLen(c32310b.m131722s());
            } else if (iM131698H == 32) {
                setIsCompressed(c32310b.m131714k());
            } else if (iM131698H == 42) {
                Loc loc = new Loc();
                c32310b.m131724u(loc);
                setOrig(loc);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public GridValue setIsCompressed(boolean z11) {
        this.hasIsCompressed = true;
        this.isCompressed_ = z11;
        return this;
    }

    public GridValue setLen(int i11) {
        this.hasLen = true;
        this.len_ = i11;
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

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public DataValue getDv(int i11) {
        return this.dv_.get(i11);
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

    public GridValue setDv(int i11, DataValue dataValue) {
        if (dataValue == null) {
            return this;
        }
        this.dv_.set(i11, dataValue);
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108328x;
        if (hasGk()) {
            iM108328x = CodedOutputStreamMicro.m108328x(1, getGk());
        } else {
            iM108328x = 0;
        }
        Iterator<DataValue> it = getDvList().iterator();
        while (it.hasNext()) {
            iM108328x += CodedOutputStreamMicro.m108328x(2, it.next());
        }
        if (hasLen()) {
            iM108328x += CodedOutputStreamMicro.m108324t(3, getLen());
        }
        if (hasIsCompressed()) {
            iM108328x += CodedOutputStreamMicro.m108306b(4, getIsCompressed());
        }
        if (hasOrig()) {
            iM108328x += CodedOutputStreamMicro.m108328x(5, getOrig());
        }
        this.cachedSize = iM108328x;
        return iM108328x;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasGk()) {
            codedOutputStreamMicro.m108377v0(1, getGk());
        }
        Iterator<DataValue> it = getDvList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(2, it.next());
        }
        if (hasLen()) {
            codedOutputStreamMicro.m108373r0(3, getLen());
        }
        if (hasIsCompressed()) {
            codedOutputStreamMicro.m108354Z(4, getIsCompressed());
        }
        if (hasOrig()) {
            codedOutputStreamMicro.m108377v0(5, getOrig());
        }
    }
}
