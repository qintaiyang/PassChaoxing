package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class NaviContent extends AbstractC32311c {
    public static final int CTL_FIELD_NUMBER = 4;
    public static final int ETA_FIELD_NUMBER = 5;
    public static final int INFO_FIELD_NUMBER = 3;
    public static final int OUTTYPE_FIELD_NUMBER = 2;
    public static final int OUT_FIELD_NUMBER = 1;
    public static final int VUI_FIELD_NUMBER = 6;
    private int cachedSize;
    private C32309a ctl_;
    private C32309a eta_;
    private boolean hasCtl;
    private boolean hasEta;
    private boolean hasInfo;
    private boolean hasOut;
    private boolean hasOuttype;
    private boolean hasVui;
    private C32309a info_;
    private C32309a out_;
    private String outtype_;
    private C32309a vui_;

    public static NaviContent parseFrom(C32310b c32310b) throws IOException {
        return new NaviContent().mergeFrom(c32310b);
    }

    public NaviContent clearCtl() {
        this.hasCtl = false;
        this.ctl_ = C32309a.f124847c;
        return this;
    }

    public NaviContent clearEta() {
        this.hasEta = false;
        this.eta_ = C32309a.f124847c;
        return this;
    }

    public NaviContent clearInfo() {
        this.hasInfo = false;
        this.info_ = C32309a.f124847c;
        return this;
    }

    public NaviContent clearOut() {
        this.hasOut = false;
        this.out_ = C32309a.f124847c;
        return this;
    }

    public NaviContent clearOuttype() {
        this.hasOuttype = false;
        this.outtype_ = "";
        return this;
    }

    public NaviContent clearVui() {
        this.hasVui = false;
        this.vui_ = C32309a.f124847c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public NaviContent mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                setOut(c32310b.m131715l());
            } else if (iM131698H == 18) {
                setOuttype(c32310b.m131697G());
            } else if (iM131698H == 26) {
                setInfo(c32310b.m131715l());
            } else if (iM131698H == 34) {
                setCtl(c32310b.m131715l());
            } else if (iM131698H == 42) {
                setEta(c32310b.m131715l());
            } else if (iM131698H == 50) {
                setVui(c32310b.m131715l());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public NaviContent setCtl(C32309a c32309a) {
        this.hasCtl = true;
        this.ctl_ = c32309a;
        return this;
    }

    public NaviContent setEta(C32309a c32309a) {
        this.hasEta = true;
        this.eta_ = c32309a;
        return this;
    }

    public NaviContent setInfo(C32309a c32309a) {
        this.hasInfo = true;
        this.info_ = c32309a;
        return this;
    }

    public NaviContent setOut(C32309a c32309a) {
        this.hasOut = true;
        this.out_ = c32309a;
        return this;
    }

    public NaviContent setOuttype(String str) {
        this.hasOuttype = true;
        this.outtype_ = str;
        return this;
    }

    public NaviContent setVui(C32309a c32309a) {
        this.hasVui = true;
        this.vui_ = c32309a;
        return this;
    }

    public static NaviContent parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (NaviContent) new NaviContent().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public C32309a getCtl() {
        return this.ctl_;
    }

    public C32309a getEta() {
        return this.eta_;
    }

    public C32309a getInfo() {
        return this.info_;
    }

    public C32309a getOut() {
        return this.out_;
    }

    public String getOuttype() {
        return this.outtype_;
    }

    public C32309a getVui() {
        return this.vui_;
    }

    public boolean hasCtl() {
        return this.hasCtl;
    }

    public boolean hasEta() {
        return this.hasEta;
    }

    public boolean hasInfo() {
        return this.hasInfo;
    }

    public boolean hasOut() {
        return this.hasOut;
    }

    public boolean hasOuttype() {
        return this.hasOuttype;
    }

    public boolean hasVui() {
        return this.hasVui;
    }

    public NaviContent() {
        C32309a c32309a = C32309a.f124847c;
        this.out_ = c32309a;
        this.outtype_ = "";
        this.info_ = c32309a;
        this.ctl_ = c32309a;
        this.eta_ = c32309a;
        this.vui_ = c32309a;
        this.cachedSize = -1;
    }

    public final NaviContent clear() {
        clearOut();
        clearOuttype();
        clearInfo();
        clearCtl();
        clearEta();
        clearVui();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108310f;
        if (hasOut()) {
            iM108310f = CodedOutputStreamMicro.m108310f(1, getOut());
        } else {
            iM108310f = 0;
        }
        if (hasOuttype()) {
            iM108310f += CodedOutputStreamMicro.m108293J(2, getOuttype());
        }
        if (hasInfo()) {
            iM108310f += CodedOutputStreamMicro.m108310f(3, getInfo());
        }
        if (hasCtl()) {
            iM108310f += CodedOutputStreamMicro.m108310f(4, getCtl());
        }
        if (hasEta()) {
            iM108310f += CodedOutputStreamMicro.m108310f(5, getEta());
        }
        if (hasVui()) {
            iM108310f += CodedOutputStreamMicro.m108310f(6, getVui());
        }
        this.cachedSize = iM108310f;
        return iM108310f;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasOut()) {
            codedOutputStreamMicro.m108359d0(1, getOut());
        }
        if (hasOuttype()) {
            codedOutputStreamMicro.m108344N0(2, getOuttype());
        }
        if (hasInfo()) {
            codedOutputStreamMicro.m108359d0(3, getInfo());
        }
        if (hasCtl()) {
            codedOutputStreamMicro.m108359d0(4, getCtl());
        }
        if (hasEta()) {
            codedOutputStreamMicro.m108359d0(5, getEta());
        }
        if (hasVui()) {
            codedOutputStreamMicro.m108359d0(6, getVui());
        }
    }
}
