package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class NrCellValue extends AbstractC32311c {
    public static final int CI_FIELD_NUMBER = 1;
    public static final int CSIRSRP_FIELD_NUMBER = 8;
    public static final int CSIRSRQ_FIELD_NUMBER = 9;
    public static final int CSISINR_FIELD_NUMBER = 10;
    public static final int NRARFCN_FIELD_NUMBER = 4;
    public static final int PCI_FIELD_NUMBER = 2;
    public static final int SSRSRP_FIELD_NUMBER = 5;
    public static final int SSRSRQ_FIELD_NUMBER = 6;
    public static final int SSSINR_FIELD_NUMBER = 7;
    public static final int TAC_FIELD_NUMBER = 3;
    private boolean hasCi;
    private boolean hasCsirsrp;
    private boolean hasCsirsrq;
    private boolean hasCsisinr;
    private boolean hasNrarfcn;
    private boolean hasPci;
    private boolean hasSsrsrp;
    private boolean hasSsrsrq;
    private boolean hasSssinr;
    private boolean hasTac;
    private long ci_ = 0;
    private int pci_ = 0;
    private int tac_ = 0;
    private int nrarfcn_ = 0;
    private int ssrsrp_ = 0;
    private int ssrsrq_ = 0;
    private int sssinr_ = 0;
    private int csirsrp_ = 0;
    private int csirsrq_ = 0;
    private int csisinr_ = 0;
    private int cachedSize = -1;

    public static NrCellValue parseFrom(C32310b c32310b) throws IOException {
        return new NrCellValue().mergeFrom(c32310b);
    }

    public NrCellValue clearCi() {
        this.hasCi = false;
        this.ci_ = 0L;
        return this;
    }

    public NrCellValue clearCsirsrp() {
        this.hasCsirsrp = false;
        this.csirsrp_ = 0;
        return this;
    }

    public NrCellValue clearCsirsrq() {
        this.hasCsirsrq = false;
        this.csirsrq_ = 0;
        return this;
    }

    public NrCellValue clearCsisinr() {
        this.hasCsisinr = false;
        this.csisinr_ = 0;
        return this;
    }

    public NrCellValue clearNrarfcn() {
        this.hasNrarfcn = false;
        this.nrarfcn_ = 0;
        return this;
    }

    public NrCellValue clearPci() {
        this.hasPci = false;
        this.pci_ = 0;
        return this;
    }

    public NrCellValue clearSsrsrp() {
        this.hasSsrsrp = false;
        this.ssrsrp_ = 0;
        return this;
    }

    public NrCellValue clearSsrsrq() {
        this.hasSsrsrq = false;
        this.ssrsrq_ = 0;
        return this;
    }

    public NrCellValue clearSssinr() {
        this.hasSssinr = false;
        this.sssinr_ = 0;
        return this;
    }

    public NrCellValue clearTac() {
        this.hasTac = false;
        this.tac_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public NrCellValue mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            switch (iM131698H) {
                case 0:
                    break;
                case 8:
                    setCi(c32310b.m131700J());
                    break;
                case 16:
                    setPci(c32310b.m131722s());
                    break;
                case 24:
                    setTac(c32310b.m131722s());
                    break;
                case 32:
                    setNrarfcn(c32310b.m131722s());
                    break;
                case 40:
                    setSsrsrp(c32310b.m131722s());
                    break;
                case 48:
                    setSsrsrq(c32310b.m131722s());
                    break;
                case 56:
                    setSssinr(c32310b.m131722s());
                    break;
                case 64:
                    setCsirsrp(c32310b.m131722s());
                    break;
                case 72:
                    setCsirsrq(c32310b.m131722s());
                    break;
                case 80:
                    setCsisinr(c32310b.m131722s());
                    break;
                default:
                    if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    public NrCellValue setCi(long j11) {
        this.hasCi = true;
        this.ci_ = j11;
        return this;
    }

    public NrCellValue setCsirsrp(int i11) {
        this.hasCsirsrp = true;
        this.csirsrp_ = i11;
        return this;
    }

    public NrCellValue setCsirsrq(int i11) {
        this.hasCsirsrq = true;
        this.csirsrq_ = i11;
        return this;
    }

    public NrCellValue setCsisinr(int i11) {
        this.hasCsisinr = true;
        this.csisinr_ = i11;
        return this;
    }

    public NrCellValue setNrarfcn(int i11) {
        this.hasNrarfcn = true;
        this.nrarfcn_ = i11;
        return this;
    }

    public NrCellValue setPci(int i11) {
        this.hasPci = true;
        this.pci_ = i11;
        return this;
    }

    public NrCellValue setSsrsrp(int i11) {
        this.hasSsrsrp = true;
        this.ssrsrp_ = i11;
        return this;
    }

    public NrCellValue setSsrsrq(int i11) {
        this.hasSsrsrq = true;
        this.ssrsrq_ = i11;
        return this;
    }

    public NrCellValue setSssinr(int i11) {
        this.hasSssinr = true;
        this.sssinr_ = i11;
        return this;
    }

    public NrCellValue setTac(int i11) {
        this.hasTac = true;
        this.tac_ = i11;
        return this;
    }

    public static NrCellValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (NrCellValue) new NrCellValue().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public long getCi() {
        return this.ci_;
    }

    public int getCsirsrp() {
        return this.csirsrp_;
    }

    public int getCsirsrq() {
        return this.csirsrq_;
    }

    public int getCsisinr() {
        return this.csisinr_;
    }

    public int getNrarfcn() {
        return this.nrarfcn_;
    }

    public int getPci() {
        return this.pci_;
    }

    public int getSsrsrp() {
        return this.ssrsrp_;
    }

    public int getSsrsrq() {
        return this.ssrsrq_;
    }

    public int getSssinr() {
        return this.sssinr_;
    }

    public int getTac() {
        return this.tac_;
    }

    public boolean hasCi() {
        return this.hasCi;
    }

    public boolean hasCsirsrp() {
        return this.hasCsirsrp;
    }

    public boolean hasCsirsrq() {
        return this.hasCsirsrq;
    }

    public boolean hasCsisinr() {
        return this.hasCsisinr;
    }

    public boolean hasNrarfcn() {
        return this.hasNrarfcn;
    }

    public boolean hasPci() {
        return this.hasPci;
    }

    public boolean hasSsrsrp() {
        return this.hasSsrsrp;
    }

    public boolean hasSsrsrq() {
        return this.hasSsrsrq;
    }

    public boolean hasSssinr() {
        return this.hasSssinr;
    }

    public boolean hasTac() {
        return this.hasTac;
    }

    public final NrCellValue clear() {
        clearCi();
        clearPci();
        clearTac();
        clearNrarfcn();
        clearSsrsrp();
        clearSsrsrq();
        clearSssinr();
        clearCsirsrp();
        clearCsirsrq();
        clearCsisinr();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasCi()) {
            iM108324t = CodedOutputStreamMicro.m108298O(1, getCi());
        } else {
            iM108324t = 0;
        }
        if (hasPci()) {
            iM108324t += CodedOutputStreamMicro.m108324t(2, getPci());
        }
        if (hasTac()) {
            iM108324t += CodedOutputStreamMicro.m108324t(3, getTac());
        }
        if (hasNrarfcn()) {
            iM108324t += CodedOutputStreamMicro.m108324t(4, getNrarfcn());
        }
        if (hasSsrsrp()) {
            iM108324t += CodedOutputStreamMicro.m108324t(5, getSsrsrp());
        }
        if (hasSsrsrq()) {
            iM108324t += CodedOutputStreamMicro.m108324t(6, getSsrsrq());
        }
        if (hasSssinr()) {
            iM108324t += CodedOutputStreamMicro.m108324t(7, getSssinr());
        }
        if (hasCsirsrp()) {
            iM108324t += CodedOutputStreamMicro.m108324t(8, getCsirsrp());
        }
        if (hasCsirsrq()) {
            iM108324t += CodedOutputStreamMicro.m108324t(9, getCsirsrq());
        }
        if (hasCsisinr()) {
            iM108324t += CodedOutputStreamMicro.m108324t(10, getCsisinr());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCi()) {
            codedOutputStreamMicro.m108350S0(1, getCi());
        }
        if (hasPci()) {
            codedOutputStreamMicro.m108373r0(2, getPci());
        }
        if (hasTac()) {
            codedOutputStreamMicro.m108373r0(3, getTac());
        }
        if (hasNrarfcn()) {
            codedOutputStreamMicro.m108373r0(4, getNrarfcn());
        }
        if (hasSsrsrp()) {
            codedOutputStreamMicro.m108373r0(5, getSsrsrp());
        }
        if (hasSsrsrq()) {
            codedOutputStreamMicro.m108373r0(6, getSsrsrq());
        }
        if (hasSssinr()) {
            codedOutputStreamMicro.m108373r0(7, getSssinr());
        }
        if (hasCsirsrp()) {
            codedOutputStreamMicro.m108373r0(8, getCsirsrp());
        }
        if (hasCsirsrq()) {
            codedOutputStreamMicro.m108373r0(9, getCsirsrq());
        }
        if (hasCsisinr()) {
            codedOutputStreamMicro.m108373r0(10, getCsisinr());
        }
    }
}
