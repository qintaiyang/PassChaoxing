package com.baidu.location.p115pb;

import com.baidu.entity.p099pb.PoiResult;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class LteCellValue extends c {
    public static final int BANDWIDTH_FIELD_NUMBER = 5;
    public static final int CI_FIELD_NUMBER = 1;
    public static final int CQI_FIELD_NUMBER = 10;
    public static final int EARFCN_FIELD_NUMBER = 4;
    public static final int PCI_FIELD_NUMBER = 2;
    public static final int RSRP_FIELD_NUMBER = 7;
    public static final int RSRQ_FIELD_NUMBER = 8;
    public static final int RSSI_FIELD_NUMBER = 6;
    public static final int RSSNR_FIELD_NUMBER = 9;
    public static final int TAC_FIELD_NUMBER = 3;
    public static final int TIMINGADVANCE_FIELD_NUMBER = 11;
    private boolean hasBandwidth;
    private boolean hasCi;
    private boolean hasCqi;
    private boolean hasEarfcn;
    private boolean hasPci;
    private boolean hasRsrp;
    private boolean hasRsrq;
    private boolean hasRssi;
    private boolean hasRssnr;
    private boolean hasTac;
    private boolean hasTimingadvance;
    private int ci_ = 0;
    private int pci_ = 0;
    private int tac_ = 0;
    private int earfcn_ = 0;
    private int bandwidth_ = 0;
    private int rssi_ = 0;
    private int rsrp_ = 0;
    private int rsrq_ = 0;
    private int rssnr_ = 0;
    private int cqi_ = 0;
    private int timingadvance_ = 0;
    private int cachedSize = -1;

    public static LteCellValue parseFrom(b bVar) throws IOException {
        return new LteCellValue().m26996mergeFrom(bVar);
    }

    public LteCellValue clearBandwidth() {
        this.hasBandwidth = false;
        this.bandwidth_ = 0;
        return this;
    }

    public LteCellValue clearCi() {
        this.hasCi = false;
        this.ci_ = 0;
        return this;
    }

    public LteCellValue clearCqi() {
        this.hasCqi = false;
        this.cqi_ = 0;
        return this;
    }

    public LteCellValue clearEarfcn() {
        this.hasEarfcn = false;
        this.earfcn_ = 0;
        return this;
    }

    public LteCellValue clearPci() {
        this.hasPci = false;
        this.pci_ = 0;
        return this;
    }

    public LteCellValue clearRsrp() {
        this.hasRsrp = false;
        this.rsrp_ = 0;
        return this;
    }

    public LteCellValue clearRsrq() {
        this.hasRsrq = false;
        this.rsrq_ = 0;
        return this;
    }

    public LteCellValue clearRssi() {
        this.hasRssi = false;
        this.rssi_ = 0;
        return this;
    }

    public LteCellValue clearRssnr() {
        this.hasRssnr = false;
        this.rssnr_ = 0;
        return this;
    }

    public LteCellValue clearTac() {
        this.hasTac = false;
        this.tac_ = 0;
        return this;
    }

    public LteCellValue clearTimingadvance() {
        this.hasTimingadvance = false;
        this.timingadvance_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public LteCellValue m26996mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            switch (iH) {
                case 0:
                    break;
                case 8:
                    setCi(bVar.s());
                    break;
                case 16:
                    setPci(bVar.s());
                    break;
                case 24:
                    setTac(bVar.s());
                    break;
                case 32:
                    setEarfcn(bVar.s());
                    break;
                case 40:
                    setBandwidth(bVar.s());
                    break;
                case 48:
                    setRssi(bVar.s());
                    break;
                case 56:
                    setRsrp(bVar.s());
                    break;
                case 64:
                    setRsrq(bVar.s());
                    break;
                case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                    setRssnr(bVar.s());
                    break;
                case 80:
                    setCqi(bVar.s());
                    break;
                case 88:
                    setTimingadvance(bVar.s());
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

    public LteCellValue setBandwidth(int i9) {
        this.hasBandwidth = true;
        this.bandwidth_ = i9;
        return this;
    }

    public LteCellValue setCi(int i9) {
        this.hasCi = true;
        this.ci_ = i9;
        return this;
    }

    public LteCellValue setCqi(int i9) {
        this.hasCqi = true;
        this.cqi_ = i9;
        return this;
    }

    public LteCellValue setEarfcn(int i9) {
        this.hasEarfcn = true;
        this.earfcn_ = i9;
        return this;
    }

    public LteCellValue setPci(int i9) {
        this.hasPci = true;
        this.pci_ = i9;
        return this;
    }

    public LteCellValue setRsrp(int i9) {
        this.hasRsrp = true;
        this.rsrp_ = i9;
        return this;
    }

    public LteCellValue setRsrq(int i9) {
        this.hasRsrq = true;
        this.rsrq_ = i9;
        return this;
    }

    public LteCellValue setRssi(int i9) {
        this.hasRssi = true;
        this.rssi_ = i9;
        return this;
    }

    public LteCellValue setRssnr(int i9) {
        this.hasRssnr = true;
        this.rssnr_ = i9;
        return this;
    }

    public LteCellValue setTac(int i9) {
        this.hasTac = true;
        this.tac_ = i9;
        return this;
    }

    public LteCellValue setTimingadvance(int i9) {
        this.hasTimingadvance = true;
        this.timingadvance_ = i9;
        return this;
    }

    public static LteCellValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (LteCellValue) new LteCellValue().mergeFrom(bArr);
    }

    public int getBandwidth() {
        return this.bandwidth_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCi() {
        return this.ci_;
    }

    public int getCqi() {
        return this.cqi_;
    }

    public int getEarfcn() {
        return this.earfcn_;
    }

    public int getPci() {
        return this.pci_;
    }

    public int getRsrp() {
        return this.rsrp_;
    }

    public int getRsrq() {
        return this.rsrq_;
    }

    public int getRssi() {
        return this.rssi_;
    }

    public int getRssnr() {
        return this.rssnr_;
    }

    public int getTac() {
        return this.tac_;
    }

    public int getTimingadvance() {
        return this.timingadvance_;
    }

    public boolean hasBandwidth() {
        return this.hasBandwidth;
    }

    public boolean hasCi() {
        return this.hasCi;
    }

    public boolean hasCqi() {
        return this.hasCqi;
    }

    public boolean hasEarfcn() {
        return this.hasEarfcn;
    }

    public boolean hasPci() {
        return this.hasPci;
    }

    public boolean hasRsrp() {
        return this.hasRsrp;
    }

    public boolean hasRsrq() {
        return this.hasRsrq;
    }

    public boolean hasRssi() {
        return this.hasRssi;
    }

    public boolean hasRssnr() {
        return this.hasRssnr;
    }

    public boolean hasTac() {
        return this.hasTac;
    }

    public boolean hasTimingadvance() {
        return this.hasTimingadvance;
    }

    public final LteCellValue clear() {
        clearCi();
        clearPci();
        clearTac();
        clearEarfcn();
        clearBandwidth();
        clearRssi();
        clearRsrp();
        clearRsrq();
        clearRssnr();
        clearCqi();
        clearTimingadvance();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iT;
        if (hasCi()) {
            iT = CodedOutputStreamMicro.t(1, getCi());
        } else {
            iT = 0;
        }
        if (hasPci()) {
            iT += CodedOutputStreamMicro.t(2, getPci());
        }
        if (hasTac()) {
            iT += CodedOutputStreamMicro.t(3, getTac());
        }
        if (hasEarfcn()) {
            iT += CodedOutputStreamMicro.t(4, getEarfcn());
        }
        if (hasBandwidth()) {
            iT += CodedOutputStreamMicro.t(5, getBandwidth());
        }
        if (hasRssi()) {
            iT += CodedOutputStreamMicro.t(6, getRssi());
        }
        if (hasRsrp()) {
            iT += CodedOutputStreamMicro.t(7, getRsrp());
        }
        if (hasRsrq()) {
            iT += CodedOutputStreamMicro.t(8, getRsrq());
        }
        if (hasRssnr()) {
            iT += CodedOutputStreamMicro.t(9, getRssnr());
        }
        if (hasCqi()) {
            iT += CodedOutputStreamMicro.t(10, getCqi());
        }
        if (hasTimingadvance()) {
            iT += CodedOutputStreamMicro.t(11, getTimingadvance());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCi()) {
            codedOutputStreamMicro.r0(1, getCi());
        }
        if (hasPci()) {
            codedOutputStreamMicro.r0(2, getPci());
        }
        if (hasTac()) {
            codedOutputStreamMicro.r0(3, getTac());
        }
        if (hasEarfcn()) {
            codedOutputStreamMicro.r0(4, getEarfcn());
        }
        if (hasBandwidth()) {
            codedOutputStreamMicro.r0(5, getBandwidth());
        }
        if (hasRssi()) {
            codedOutputStreamMicro.r0(6, getRssi());
        }
        if (hasRsrp()) {
            codedOutputStreamMicro.r0(7, getRsrp());
        }
        if (hasRsrq()) {
            codedOutputStreamMicro.r0(8, getRsrq());
        }
        if (hasRssnr()) {
            codedOutputStreamMicro.r0(9, getRssnr());
        }
        if (hasCqi()) {
            codedOutputStreamMicro.r0(10, getCqi());
        }
        if (hasTimingadvance()) {
            codedOutputStreamMicro.r0(11, getTimingadvance());
        }
    }
}
