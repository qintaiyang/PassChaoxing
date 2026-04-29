package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CellValue extends c {
    public static final int CELL_COMMON_VALUE_FIELD_NUMBER = 1;
    public static final int LTE_CELL_VALUE_FIELD_NUMBER = 2;
    public static final int NR_CELL_VALUE_FIELD_NUMBER = 3;
    private boolean hasCellCommonValue;
    private boolean hasLteCellValue;
    private boolean hasNrCellValue;
    private CellCommonValue cellCommonValue_ = null;
    private LteCellValue lteCellValue_ = null;
    private NrCellValue nrCellValue_ = null;
    private int cachedSize = -1;

    public static CellValue parseFrom(b bVar) throws IOException {
        return new CellValue().m26987mergeFrom(bVar);
    }

    public CellValue clearCellCommonValue() {
        this.hasCellCommonValue = false;
        this.cellCommonValue_ = null;
        return this;
    }

    public CellValue clearLteCellValue() {
        this.hasLteCellValue = false;
        this.lteCellValue_ = null;
        return this;
    }

    public CellValue clearNrCellValue() {
        this.hasNrCellValue = false;
        this.nrCellValue_ = null;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public CellValue m26987mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                CellCommonValue cellCommonValue = new CellCommonValue();
                bVar.u(cellCommonValue);
                setCellCommonValue(cellCommonValue);
            } else if (iH == 18) {
                LteCellValue lteCellValue = new LteCellValue();
                bVar.u(lteCellValue);
                setLteCellValue(lteCellValue);
            } else if (iH == 26) {
                NrCellValue nrCellValue = new NrCellValue();
                bVar.u(nrCellValue);
                setNrCellValue(nrCellValue);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public static CellValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CellValue) new CellValue().mergeFrom(bArr);
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public CellCommonValue getCellCommonValue() {
        return this.cellCommonValue_;
    }

    public LteCellValue getLteCellValue() {
        return this.lteCellValue_;
    }

    public NrCellValue getNrCellValue() {
        return this.nrCellValue_;
    }

    public boolean hasCellCommonValue() {
        return this.hasCellCommonValue;
    }

    public boolean hasLteCellValue() {
        return this.hasLteCellValue;
    }

    public boolean hasNrCellValue() {
        return this.hasNrCellValue;
    }

    public CellValue setCellCommonValue(CellCommonValue cellCommonValue) {
        if (cellCommonValue == null) {
            return clearCellCommonValue();
        }
        this.hasCellCommonValue = true;
        this.cellCommonValue_ = cellCommonValue;
        return this;
    }

    public CellValue setLteCellValue(LteCellValue lteCellValue) {
        if (lteCellValue == null) {
            return clearLteCellValue();
        }
        this.hasLteCellValue = true;
        this.lteCellValue_ = lteCellValue;
        return this;
    }

    public CellValue setNrCellValue(NrCellValue nrCellValue) {
        if (nrCellValue == null) {
            return clearNrCellValue();
        }
        this.hasNrCellValue = true;
        this.nrCellValue_ = nrCellValue;
        return this;
    }

    public final CellValue clear() {
        clearCellCommonValue();
        clearLteCellValue();
        clearNrCellValue();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iX;
        if (hasCellCommonValue()) {
            iX = CodedOutputStreamMicro.x(1, getCellCommonValue());
        } else {
            iX = 0;
        }
        if (hasLteCellValue()) {
            iX += CodedOutputStreamMicro.x(2, getLteCellValue());
        }
        if (hasNrCellValue()) {
            iX += CodedOutputStreamMicro.x(3, getNrCellValue());
        }
        this.cachedSize = iX;
        return iX;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCellCommonValue()) {
            codedOutputStreamMicro.v0(1, getCellCommonValue());
        }
        if (hasLteCellValue()) {
            codedOutputStreamMicro.v0(2, getLteCellValue());
        }
        if (hasNrCellValue()) {
            codedOutputStreamMicro.v0(3, getNrCellValue());
        }
    }
}
