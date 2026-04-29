package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CellCommonValue extends AbstractC32311c {
    public static final int CELLCONNECTIONSTATUS_FIELD_NUMBER = 6;
    public static final int CELL_TYPE_FIELD_NUMBER = 1;
    public static final int MCC_FIELD_NUMBER = 2;
    public static final int MNC_FIELD_NUMBER = 3;
    public static final int REGISTERED_FIELD_NUMBER = 4;
    public static final int TIMESTAMP_FIELD_NUMBER = 5;
    private int cachedSize;
    private int cellType_ = 0;
    private int cellconnectionstatus_;
    private boolean hasCellType;
    private boolean hasCellconnectionstatus;
    private boolean hasMcc;
    private boolean hasMnc;
    private boolean hasRegistered;
    private boolean hasTimestamp;
    private C32309a mcc_;
    private C32309a mnc_;
    private int registered_;
    private long timestamp_;

    public static CellCommonValue parseFrom(C32310b c32310b) throws IOException {
        return new CellCommonValue().mergeFrom(c32310b);
    }

    public CellCommonValue clearCellType() {
        this.hasCellType = false;
        this.cellType_ = 0;
        return this;
    }

    public CellCommonValue clearCellconnectionstatus() {
        this.hasCellconnectionstatus = false;
        this.cellconnectionstatus_ = 0;
        return this;
    }

    public CellCommonValue clearMcc() {
        this.hasMcc = false;
        this.mcc_ = C32309a.f124847c;
        return this;
    }

    public CellCommonValue clearMnc() {
        this.hasMnc = false;
        this.mnc_ = C32309a.f124847c;
        return this;
    }

    public CellCommonValue clearRegistered() {
        this.hasRegistered = false;
        this.registered_ = 0;
        return this;
    }

    public CellCommonValue clearTimestamp() {
        this.hasTimestamp = false;
        this.timestamp_ = 0L;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public CellCommonValue mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setCellType(c32310b.m131722s());
            } else if (iM131698H == 18) {
                setMcc(c32310b.m131715l());
            } else if (iM131698H == 26) {
                setMnc(c32310b.m131715l());
            } else if (iM131698H == 32) {
                setRegistered(c32310b.m131722s());
            } else if (iM131698H == 40) {
                setTimestamp(c32310b.m131700J());
            } else if (iM131698H == 48) {
                setCellconnectionstatus(c32310b.m131722s());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public CellCommonValue setCellType(int i11) {
        this.hasCellType = true;
        this.cellType_ = i11;
        return this;
    }

    public CellCommonValue setCellconnectionstatus(int i11) {
        this.hasCellconnectionstatus = true;
        this.cellconnectionstatus_ = i11;
        return this;
    }

    public CellCommonValue setMcc(C32309a c32309a) {
        this.hasMcc = true;
        this.mcc_ = c32309a;
        return this;
    }

    public CellCommonValue setMnc(C32309a c32309a) {
        this.hasMnc = true;
        this.mnc_ = c32309a;
        return this;
    }

    public CellCommonValue setRegistered(int i11) {
        this.hasRegistered = true;
        this.registered_ = i11;
        return this;
    }

    public CellCommonValue setTimestamp(long j11) {
        this.hasTimestamp = true;
        this.timestamp_ = j11;
        return this;
    }

    public static CellCommonValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CellCommonValue) new CellCommonValue().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCellType() {
        return this.cellType_;
    }

    public int getCellconnectionstatus() {
        return this.cellconnectionstatus_;
    }

    public C32309a getMcc() {
        return this.mcc_;
    }

    public C32309a getMnc() {
        return this.mnc_;
    }

    public int getRegistered() {
        return this.registered_;
    }

    public long getTimestamp() {
        return this.timestamp_;
    }

    public boolean hasCellType() {
        return this.hasCellType;
    }

    public boolean hasCellconnectionstatus() {
        return this.hasCellconnectionstatus;
    }

    public boolean hasMcc() {
        return this.hasMcc;
    }

    public boolean hasMnc() {
        return this.hasMnc;
    }

    public boolean hasRegistered() {
        return this.hasRegistered;
    }

    public boolean hasTimestamp() {
        return this.hasTimestamp;
    }

    public CellCommonValue() {
        C32309a c32309a = C32309a.f124847c;
        this.mcc_ = c32309a;
        this.mnc_ = c32309a;
        this.registered_ = 0;
        this.timestamp_ = 0L;
        this.cellconnectionstatus_ = 0;
        this.cachedSize = -1;
    }

    public final CellCommonValue clear() {
        clearCellType();
        clearMcc();
        clearMnc();
        clearRegistered();
        clearTimestamp();
        clearCellconnectionstatus();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasCellType()) {
            iM108324t = CodedOutputStreamMicro.m108324t(1, getCellType());
        } else {
            iM108324t = 0;
        }
        if (hasMcc()) {
            iM108324t += CodedOutputStreamMicro.m108310f(2, getMcc());
        }
        if (hasMnc()) {
            iM108324t += CodedOutputStreamMicro.m108310f(3, getMnc());
        }
        if (hasRegistered()) {
            iM108324t += CodedOutputStreamMicro.m108324t(4, getRegistered());
        }
        if (hasTimestamp()) {
            iM108324t += CodedOutputStreamMicro.m108298O(5, getTimestamp());
        }
        if (hasCellconnectionstatus()) {
            iM108324t += CodedOutputStreamMicro.m108324t(6, getCellconnectionstatus());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCellType()) {
            codedOutputStreamMicro.m108373r0(1, getCellType());
        }
        if (hasMcc()) {
            codedOutputStreamMicro.m108359d0(2, getMcc());
        }
        if (hasMnc()) {
            codedOutputStreamMicro.m108359d0(3, getMnc());
        }
        if (hasRegistered()) {
            codedOutputStreamMicro.m108373r0(4, getRegistered());
        }
        if (hasTimestamp()) {
            codedOutputStreamMicro.m108350S0(5, getTimestamp());
        }
        if (hasCellconnectionstatus()) {
            codedOutputStreamMicro.m108373r0(6, getCellconnectionstatus());
        }
    }
}
