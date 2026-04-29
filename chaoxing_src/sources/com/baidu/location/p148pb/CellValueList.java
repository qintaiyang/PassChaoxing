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
public final class CellValueList extends AbstractC32311c {
    public static final int CELL_VALUE_FIELD_NUMBER = 1;
    private List<CellValue> cellValue_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static CellValueList parseFrom(C32310b c32310b) throws IOException {
        return new CellValueList().mergeFrom(c32310b);
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public CellValueList mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                CellValue cellValue = new CellValue();
                c32310b.m131724u(cellValue);
                addCellValue(cellValue);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public static CellValueList parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CellValueList) new CellValueList().mergeFrom(bArr);
    }

    public CellValueList addCellValue(CellValue cellValue) {
        if (cellValue == null) {
            return this;
        }
        if (this.cellValue_.isEmpty()) {
            this.cellValue_ = new ArrayList();
        }
        this.cellValue_.add(cellValue);
        return this;
    }

    public CellValueList clearCellValue() {
        this.cellValue_ = Collections.EMPTY_LIST;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public CellValue getCellValue(int i11) {
        return this.cellValue_.get(i11);
    }

    public int getCellValueCount() {
        return this.cellValue_.size();
    }

    public List<CellValue> getCellValueList() {
        return this.cellValue_;
    }

    public CellValueList setCellValue(int i11, CellValue cellValue) {
        if (cellValue == null) {
            return this;
        }
        this.cellValue_.set(i11, cellValue);
        return this;
    }

    public final CellValueList clear() {
        clearCellValue();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        Iterator<CellValue> it = getCellValueList().iterator();
        int iM108328x = 0;
        while (it.hasNext()) {
            iM108328x += CodedOutputStreamMicro.m108328x(1, it.next());
        }
        this.cachedSize = iM108328x;
        return iM108328x;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        Iterator<CellValue> it = getCellValueList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(1, it.next());
        }
    }
}
