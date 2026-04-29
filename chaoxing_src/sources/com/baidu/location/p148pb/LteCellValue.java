package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class LteCellValue extends AbstractC32311c {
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

    public static LteCellValue parseFrom(C32310b c32310b) throws IOException {
        return new LteCellValue().mergeFrom(c32310b);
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

    @Override // cx.AbstractC32311c
    public LteCellValue mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            switch (iM131698H) {
                case 0:
                    break;
                case 8:
                    setCi(c32310b.m131722s());
                    break;
                case 16:
                    setPci(c32310b.m131722s());
                    break;
                case 24:
                    setTac(c32310b.m131722s());
                    break;
                case 32:
                    setEarfcn(c32310b.m131722s());
                    break;
                case 40:
                    setBandwidth(c32310b.m131722s());
                    break;
                case 48:
                    setRssi(c32310b.m131722s());
                    break;
                case 56:
                    setRsrp(c32310b.m131722s());
                    break;
                case 64:
                    setRsrq(c32310b.m131722s());
                    break;
                case 72:
                    setRssnr(c32310b.m131722s());
                    break;
                case 80:
                    setCqi(c32310b.m131722s());
                    break;
                case 88:
                    setTimingadvance(c32310b.m131722s());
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

    public LteCellValue setBandwidth(int i11) {
        this.hasBandwidth = true;
        this.bandwidth_ = i11;
        return this;
    }

    public LteCellValue setCi(int i11) {
        this.hasCi = true;
        this.ci_ = i11;
        return this;
    }

    public LteCellValue setCqi(int i11) {
        this.hasCqi = true;
        this.cqi_ = i11;
        return this;
    }

    public LteCellValue setEarfcn(int i11) {
        this.hasEarfcn = true;
        this.earfcn_ = i11;
        return this;
    }

    public LteCellValue setPci(int i11) {
        this.hasPci = true;
        this.pci_ = i11;
        return this;
    }

    public LteCellValue setRsrp(int i11) {
        this.hasRsrp = true;
        this.rsrp_ = i11;
        return this;
    }

    public LteCellValue setRsrq(int i11) {
        this.hasRsrq = true;
        this.rsrq_ = i11;
        return this;
    }

    public LteCellValue setRssi(int i11) {
        this.hasRssi = true;
        this.rssi_ = i11;
        return this;
    }

    public LteCellValue setRssnr(int i11) {
        this.hasRssnr = true;
        this.rssnr_ = i11;
        return this;
    }

    public LteCellValue setTac(int i11) {
        this.hasTac = true;
        this.tac_ = i11;
        return this;
    }

    public LteCellValue setTimingadvance(int i11) {
        this.hasTimingadvance = true;
        this.timingadvance_ = i11;
        return this;
    }

    public static LteCellValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (LteCellValue) new LteCellValue().mergeFrom(bArr);
    }

    public int getBandwidth() {
        return this.bandwidth_;
    }

    @Override // cx.AbstractC32311c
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasCi()) {
            iM108324t = CodedOutputStreamMicro.m108324t(1, getCi());
        } else {
            iM108324t = 0;
        }
        if (hasPci()) {
            iM108324t += CodedOutputStreamMicro.m108324t(2, getPci());
        }
        if (hasTac()) {
            iM108324t += CodedOutputStreamMicro.m108324t(3, getTac());
        }
        if (hasEarfcn()) {
            iM108324t += CodedOutputStreamMicro.m108324t(4, getEarfcn());
        }
        if (hasBandwidth()) {
            iM108324t += CodedOutputStreamMicro.m108324t(5, getBandwidth());
        }
        if (hasRssi()) {
            iM108324t += CodedOutputStreamMicro.m108324t(6, getRssi());
        }
        if (hasRsrp()) {
            iM108324t += CodedOutputStreamMicro.m108324t(7, getRsrp());
        }
        if (hasRsrq()) {
            iM108324t += CodedOutputStreamMicro.m108324t(8, getRsrq());
        }
        if (hasRssnr()) {
            iM108324t += CodedOutputStreamMicro.m108324t(9, getRssnr());
        }
        if (hasCqi()) {
            iM108324t += CodedOutputStreamMicro.m108324t(10, getCqi());
        }
        if (hasTimingadvance()) {
            iM108324t += CodedOutputStreamMicro.m108324t(11, getTimingadvance());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCi()) {
            codedOutputStreamMicro.m108373r0(1, getCi());
        }
        if (hasPci()) {
            codedOutputStreamMicro.m108373r0(2, getPci());
        }
        if (hasTac()) {
            codedOutputStreamMicro.m108373r0(3, getTac());
        }
        if (hasEarfcn()) {
            codedOutputStreamMicro.m108373r0(4, getEarfcn());
        }
        if (hasBandwidth()) {
            codedOutputStreamMicro.m108373r0(5, getBandwidth());
        }
        if (hasRssi()) {
            codedOutputStreamMicro.m108373r0(6, getRssi());
        }
        if (hasRsrp()) {
            codedOutputStreamMicro.m108373r0(7, getRsrp());
        }
        if (hasRsrq()) {
            codedOutputStreamMicro.m108373r0(8, getRsrq());
        }
        if (hasRssnr()) {
            codedOutputStreamMicro.m108373r0(9, getRssnr());
        }
        if (hasCqi()) {
            codedOutputStreamMicro.m108373r0(10, getCqi());
        }
        if (hasTimingadvance()) {
            codedOutputStreamMicro.m108373r0(11, getTimingadvance());
        }
    }
}
