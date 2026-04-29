package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CellCommonValue extends c {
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
    private a mcc_;
    private a mnc_;
    private int registered_;
    private long timestamp_;

    public static CellCommonValue parseFrom(b bVar) throws IOException {
        return new CellCommonValue().m26986mergeFrom(bVar);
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
        this.mcc_ = a.c;
        return this;
    }

    public CellCommonValue clearMnc() {
        this.hasMnc = false;
        this.mnc_ = a.c;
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public CellCommonValue m26986mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setCellType(bVar.s());
            } else if (iH == 18) {
                setMcc(bVar.l());
            } else if (iH == 26) {
                setMnc(bVar.l());
            } else if (iH == 32) {
                setRegistered(bVar.s());
            } else if (iH == 40) {
                setTimestamp(bVar.J());
            } else if (iH == 48) {
                setCellconnectionstatus(bVar.s());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public CellCommonValue setCellType(int i9) {
        this.hasCellType = true;
        this.cellType_ = i9;
        return this;
    }

    public CellCommonValue setCellconnectionstatus(int i9) {
        this.hasCellconnectionstatus = true;
        this.cellconnectionstatus_ = i9;
        return this;
    }

    public CellCommonValue setMcc(a aVar) {
        this.hasMcc = true;
        this.mcc_ = aVar;
        return this;
    }

    public CellCommonValue setMnc(a aVar) {
        this.hasMnc = true;
        this.mnc_ = aVar;
        return this;
    }

    public CellCommonValue setRegistered(int i9) {
        this.hasRegistered = true;
        this.registered_ = i9;
        return this;
    }

    public CellCommonValue setTimestamp(long j9) {
        this.hasTimestamp = true;
        this.timestamp_ = j9;
        return this;
    }

    public static CellCommonValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CellCommonValue) new CellCommonValue().mergeFrom(bArr);
    }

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

    public a getMcc() {
        return this.mcc_;
    }

    public a getMnc() {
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
        a aVar = a.c;
        this.mcc_ = aVar;
        this.mnc_ = aVar;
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

    public int getSerializedSize() {
        int iT;
        if (hasCellType()) {
            iT = CodedOutputStreamMicro.t(1, getCellType());
        } else {
            iT = 0;
        }
        if (hasMcc()) {
            iT += CodedOutputStreamMicro.f(2, getMcc());
        }
        if (hasMnc()) {
            iT += CodedOutputStreamMicro.f(3, getMnc());
        }
        if (hasRegistered()) {
            iT += CodedOutputStreamMicro.t(4, getRegistered());
        }
        if (hasTimestamp()) {
            iT += CodedOutputStreamMicro.O(5, getTimestamp());
        }
        if (hasCellconnectionstatus()) {
            iT += CodedOutputStreamMicro.t(6, getCellconnectionstatus());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCellType()) {
            codedOutputStreamMicro.r0(1, getCellType());
        }
        if (hasMcc()) {
            codedOutputStreamMicro.d0(2, getMcc());
        }
        if (hasMnc()) {
            codedOutputStreamMicro.d0(3, getMnc());
        }
        if (hasRegistered()) {
            codedOutputStreamMicro.r0(4, getRegistered());
        }
        if (hasTimestamp()) {
            codedOutputStreamMicro.S0(5, getTimestamp());
        }
        if (hasCellconnectionstatus()) {
            codedOutputStreamMicro.r0(6, getCellconnectionstatus());
        }
    }
}
