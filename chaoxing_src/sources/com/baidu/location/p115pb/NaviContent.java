package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class NaviContent extends c {
    public static final int CTL_FIELD_NUMBER = 4;
    public static final int ETA_FIELD_NUMBER = 5;
    public static final int INFO_FIELD_NUMBER = 3;
    public static final int OUTTYPE_FIELD_NUMBER = 2;
    public static final int OUT_FIELD_NUMBER = 1;
    public static final int VUI_FIELD_NUMBER = 6;
    private int cachedSize;
    private a ctl_;
    private a eta_;
    private boolean hasCtl;
    private boolean hasEta;
    private boolean hasInfo;
    private boolean hasOut;
    private boolean hasOuttype;
    private boolean hasVui;
    private a info_;
    private a out_;
    private String outtype_;
    private a vui_;

    public static NaviContent parseFrom(b bVar) throws IOException {
        return new NaviContent().m26997mergeFrom(bVar);
    }

    public NaviContent clearCtl() {
        this.hasCtl = false;
        this.ctl_ = a.c;
        return this;
    }

    public NaviContent clearEta() {
        this.hasEta = false;
        this.eta_ = a.c;
        return this;
    }

    public NaviContent clearInfo() {
        this.hasInfo = false;
        this.info_ = a.c;
        return this;
    }

    public NaviContent clearOut() {
        this.hasOut = false;
        this.out_ = a.c;
        return this;
    }

    public NaviContent clearOuttype() {
        this.hasOuttype = false;
        this.outtype_ = "";
        return this;
    }

    public NaviContent clearVui() {
        this.hasVui = false;
        this.vui_ = a.c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public NaviContent m26997mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                setOut(bVar.l());
            } else if (iH == 18) {
                setOuttype(bVar.G());
            } else if (iH == 26) {
                setInfo(bVar.l());
            } else if (iH == 34) {
                setCtl(bVar.l());
            } else if (iH == 42) {
                setEta(bVar.l());
            } else if (iH == 50) {
                setVui(bVar.l());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public NaviContent setCtl(a aVar) {
        this.hasCtl = true;
        this.ctl_ = aVar;
        return this;
    }

    public NaviContent setEta(a aVar) {
        this.hasEta = true;
        this.eta_ = aVar;
        return this;
    }

    public NaviContent setInfo(a aVar) {
        this.hasInfo = true;
        this.info_ = aVar;
        return this;
    }

    public NaviContent setOut(a aVar) {
        this.hasOut = true;
        this.out_ = aVar;
        return this;
    }

    public NaviContent setOuttype(String str) {
        this.hasOuttype = true;
        this.outtype_ = str;
        return this;
    }

    public NaviContent setVui(a aVar) {
        this.hasVui = true;
        this.vui_ = aVar;
        return this;
    }

    public static NaviContent parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (NaviContent) new NaviContent().mergeFrom(bArr);
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getCtl() {
        return this.ctl_;
    }

    public a getEta() {
        return this.eta_;
    }

    public a getInfo() {
        return this.info_;
    }

    public a getOut() {
        return this.out_;
    }

    public String getOuttype() {
        return this.outtype_;
    }

    public a getVui() {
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
        a aVar = a.c;
        this.out_ = aVar;
        this.outtype_ = "";
        this.info_ = aVar;
        this.ctl_ = aVar;
        this.eta_ = aVar;
        this.vui_ = aVar;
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

    public int getSerializedSize() {
        int iF;
        if (hasOut()) {
            iF = CodedOutputStreamMicro.f(1, getOut());
        } else {
            iF = 0;
        }
        if (hasOuttype()) {
            iF += CodedOutputStreamMicro.J(2, getOuttype());
        }
        if (hasInfo()) {
            iF += CodedOutputStreamMicro.f(3, getInfo());
        }
        if (hasCtl()) {
            iF += CodedOutputStreamMicro.f(4, getCtl());
        }
        if (hasEta()) {
            iF += CodedOutputStreamMicro.f(5, getEta());
        }
        if (hasVui()) {
            iF += CodedOutputStreamMicro.f(6, getVui());
        }
        this.cachedSize = iF;
        return iF;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasOut()) {
            codedOutputStreamMicro.d0(1, getOut());
        }
        if (hasOuttype()) {
            codedOutputStreamMicro.N0(2, getOuttype());
        }
        if (hasInfo()) {
            codedOutputStreamMicro.d0(3, getInfo());
        }
        if (hasCtl()) {
            codedOutputStreamMicro.d0(4, getCtl());
        }
        if (hasEta()) {
            codedOutputStreamMicro.d0(5, getEta());
        }
        if (hasVui()) {
            codedOutputStreamMicro.d0(6, getVui());
        }
    }
}
