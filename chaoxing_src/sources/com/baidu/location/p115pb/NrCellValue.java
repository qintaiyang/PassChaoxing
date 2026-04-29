package com.baidu.location.p115pb;

import com.baidu.entity.p099pb.PoiResult;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class NrCellValue extends c {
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

    public static NrCellValue parseFrom(b bVar) throws IOException {
        return new NrCellValue().m26998mergeFrom(bVar);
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public NrCellValue m26998mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            switch (iH) {
                case 0:
                    break;
                case 8:
                    setCi(bVar.J());
                    break;
                case 16:
                    setPci(bVar.s());
                    break;
                case 24:
                    setTac(bVar.s());
                    break;
                case 32:
                    setNrarfcn(bVar.s());
                    break;
                case 40:
                    setSsrsrp(bVar.s());
                    break;
                case 48:
                    setSsrsrq(bVar.s());
                    break;
                case 56:
                    setSssinr(bVar.s());
                    break;
                case 64:
                    setCsirsrp(bVar.s());
                    break;
                case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                    setCsirsrq(bVar.s());
                    break;
                case 80:
                    setCsisinr(bVar.s());
                    break;
                default:
                    if (!parseUnknownField(bVar, iH)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    public NrCellValue setCi(long j9) {
        this.hasCi = true;
        this.ci_ = j9;
        return this;
    }

    public NrCellValue setCsirsrp(int i9) {
        this.hasCsirsrp = true;
        this.csirsrp_ = i9;
        return this;
    }

    public NrCellValue setCsirsrq(int i9) {
        this.hasCsirsrq = true;
        this.csirsrq_ = i9;
        return this;
    }

    public NrCellValue setCsisinr(int i9) {
        this.hasCsisinr = true;
        this.csisinr_ = i9;
        return this;
    }

    public NrCellValue setNrarfcn(int i9) {
        this.hasNrarfcn = true;
        this.nrarfcn_ = i9;
        return this;
    }

    public NrCellValue setPci(int i9) {
        this.hasPci = true;
        this.pci_ = i9;
        return this;
    }

    public NrCellValue setSsrsrp(int i9) {
        this.hasSsrsrp = true;
        this.ssrsrp_ = i9;
        return this;
    }

    public NrCellValue setSsrsrq(int i9) {
        this.hasSsrsrq = true;
        this.ssrsrq_ = i9;
        return this;
    }

    public NrCellValue setSssinr(int i9) {
        this.hasSssinr = true;
        this.sssinr_ = i9;
        return this;
    }

    public NrCellValue setTac(int i9) {
        this.hasTac = true;
        this.tac_ = i9;
        return this;
    }

    public static NrCellValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (NrCellValue) new NrCellValue().mergeFrom(bArr);
    }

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

    public int getSerializedSize() {
        int iT;
        if (hasCi()) {
            iT = CodedOutputStreamMicro.O(1, getCi());
        } else {
            iT = 0;
        }
        if (hasPci()) {
            iT += CodedOutputStreamMicro.t(2, getPci());
        }
        if (hasTac()) {
            iT += CodedOutputStreamMicro.t(3, getTac());
        }
        if (hasNrarfcn()) {
            iT += CodedOutputStreamMicro.t(4, getNrarfcn());
        }
        if (hasSsrsrp()) {
            iT += CodedOutputStreamMicro.t(5, getSsrsrp());
        }
        if (hasSsrsrq()) {
            iT += CodedOutputStreamMicro.t(6, getSsrsrq());
        }
        if (hasSssinr()) {
            iT += CodedOutputStreamMicro.t(7, getSssinr());
        }
        if (hasCsirsrp()) {
            iT += CodedOutputStreamMicro.t(8, getCsirsrp());
        }
        if (hasCsirsrq()) {
            iT += CodedOutputStreamMicro.t(9, getCsirsrq());
        }
        if (hasCsisinr()) {
            iT += CodedOutputStreamMicro.t(10, getCsisinr());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCi()) {
            codedOutputStreamMicro.S0(1, getCi());
        }
        if (hasPci()) {
            codedOutputStreamMicro.r0(2, getPci());
        }
        if (hasTac()) {
            codedOutputStreamMicro.r0(3, getTac());
        }
        if (hasNrarfcn()) {
            codedOutputStreamMicro.r0(4, getNrarfcn());
        }
        if (hasSsrsrp()) {
            codedOutputStreamMicro.r0(5, getSsrsrp());
        }
        if (hasSsrsrq()) {
            codedOutputStreamMicro.r0(6, getSsrsrq());
        }
        if (hasSssinr()) {
            codedOutputStreamMicro.r0(7, getSssinr());
        }
        if (hasCsirsrp()) {
            codedOutputStreamMicro.r0(8, getCsirsrp());
        }
        if (hasCsirsrq()) {
            codedOutputStreamMicro.r0(9, getCsirsrq());
        }
        if (hasCsisinr()) {
            codedOutputStreamMicro.r0(10, getCsisinr());
        }
    }
}
