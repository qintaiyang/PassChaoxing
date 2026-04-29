package com.baidu.entity.p099pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class end_button_info extends c {
    public static final int BACKGROUND_COLOR_FIELD_NUMBER = 8;
    public static final int BORDER_COLOR_FIELD_NUMBER = 7;
    public static final int BTN_TITLE_FIELD_NUMBER = 1;
    public static final int CITYID_FIELD_NUMBER = 6;
    public static final int CNAME_FIELD_NUMBER = 5;
    public static final int END_INPUT_FIELD_NUMBER = 2;
    public static final int SHOW_POINT_FIELD_NUMBER = 3;
    public static final int UID_FIELD_NUMBER = 4;
    private int backgroundColor_;
    private int borderColor_;
    private a btnTitle_;
    private int cachedSize;
    private int cityid_;
    private a cname_;
    private a endInput_;
    private boolean hasBackgroundColor;
    private boolean hasBorderColor;
    private boolean hasBtnTitle;
    private boolean hasCityid;
    private boolean hasCname;
    private boolean hasEndInput;
    private boolean hasShowPoint;
    private boolean hasUid;
    private yellow_tip_point showPoint_;
    private a uid_;

    public static end_button_info parseFrom(b bVar) throws IOException {
        return new end_button_info().m26979mergeFrom(bVar);
    }

    public end_button_info clearBackgroundColor() {
        this.hasBackgroundColor = false;
        this.backgroundColor_ = 0;
        return this;
    }

    public end_button_info clearBorderColor() {
        this.hasBorderColor = false;
        this.borderColor_ = 0;
        return this;
    }

    public end_button_info clearBtnTitle() {
        this.hasBtnTitle = false;
        this.btnTitle_ = a.c;
        return this;
    }

    public end_button_info clearCityid() {
        this.hasCityid = false;
        this.cityid_ = 0;
        return this;
    }

    public end_button_info clearCname() {
        this.hasCname = false;
        this.cname_ = a.c;
        return this;
    }

    public end_button_info clearEndInput() {
        this.hasEndInput = false;
        this.endInput_ = a.c;
        return this;
    }

    public end_button_info clearShowPoint() {
        this.hasShowPoint = false;
        this.showPoint_ = null;
        return this;
    }

    public end_button_info clearUid() {
        this.hasUid = false;
        this.uid_ = a.c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public end_button_info m26979mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                setBtnTitle(bVar.l());
            } else if (iH == 18) {
                setEndInput(bVar.l());
            } else if (iH == 26) {
                yellow_tip_point yellow_tip_pointVar = new yellow_tip_point();
                bVar.u(yellow_tip_pointVar);
                setShowPoint(yellow_tip_pointVar);
            } else if (iH == 34) {
                setUid(bVar.l());
            } else if (iH == 42) {
                setCname(bVar.l());
            } else if (iH == 48) {
                setCityid(bVar.s());
            } else if (iH == 56) {
                setBorderColor(bVar.s());
            } else if (iH == 64) {
                setBackgroundColor(bVar.s());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public end_button_info setBackgroundColor(int i9) {
        this.hasBackgroundColor = true;
        this.backgroundColor_ = i9;
        return this;
    }

    public end_button_info setBorderColor(int i9) {
        this.hasBorderColor = true;
        this.borderColor_ = i9;
        return this;
    }

    public end_button_info setBtnTitle(a aVar) {
        this.hasBtnTitle = true;
        this.btnTitle_ = aVar;
        return this;
    }

    public end_button_info setCityid(int i9) {
        this.hasCityid = true;
        this.cityid_ = i9;
        return this;
    }

    public end_button_info setCname(a aVar) {
        this.hasCname = true;
        this.cname_ = aVar;
        return this;
    }

    public end_button_info setEndInput(a aVar) {
        this.hasEndInput = true;
        this.endInput_ = aVar;
        return this;
    }

    public end_button_info setUid(a aVar) {
        this.hasUid = true;
        this.uid_ = aVar;
        return this;
    }

    public static end_button_info parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (end_button_info) new end_button_info().mergeFrom(bArr);
    }

    public int getBackgroundColor() {
        return this.backgroundColor_;
    }

    public int getBorderColor() {
        return this.borderColor_;
    }

    public a getBtnTitle() {
        return this.btnTitle_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCityid() {
        return this.cityid_;
    }

    public a getCname() {
        return this.cname_;
    }

    public a getEndInput() {
        return this.endInput_;
    }

    public yellow_tip_point getShowPoint() {
        return this.showPoint_;
    }

    public a getUid() {
        return this.uid_;
    }

    public boolean hasBackgroundColor() {
        return this.hasBackgroundColor;
    }

    public boolean hasBorderColor() {
        return this.hasBorderColor;
    }

    public boolean hasBtnTitle() {
        return this.hasBtnTitle;
    }

    public boolean hasCityid() {
        return this.hasCityid;
    }

    public boolean hasCname() {
        return this.hasCname;
    }

    public boolean hasEndInput() {
        return this.hasEndInput;
    }

    public boolean hasShowPoint() {
        return this.hasShowPoint;
    }

    public boolean hasUid() {
        return this.hasUid;
    }

    public end_button_info setShowPoint(yellow_tip_point yellow_tip_pointVar) {
        if (yellow_tip_pointVar == null) {
            return clearShowPoint();
        }
        this.hasShowPoint = true;
        this.showPoint_ = yellow_tip_pointVar;
        return this;
    }

    public end_button_info() {
        a aVar = a.c;
        this.btnTitle_ = aVar;
        this.endInput_ = aVar;
        this.showPoint_ = null;
        this.uid_ = aVar;
        this.cname_ = aVar;
        this.cityid_ = 0;
        this.borderColor_ = 0;
        this.backgroundColor_ = 0;
        this.cachedSize = -1;
    }

    public final end_button_info clear() {
        clearBtnTitle();
        clearEndInput();
        clearShowPoint();
        clearUid();
        clearCname();
        clearCityid();
        clearBorderColor();
        clearBackgroundColor();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iT;
        if (hasBtnTitle()) {
            iT = CodedOutputStreamMicro.f(1, getBtnTitle());
        } else {
            iT = 0;
        }
        if (hasEndInput()) {
            iT += CodedOutputStreamMicro.f(2, getEndInput());
        }
        if (hasShowPoint()) {
            iT += CodedOutputStreamMicro.x(3, getShowPoint());
        }
        if (hasUid()) {
            iT += CodedOutputStreamMicro.f(4, getUid());
        }
        if (hasCname()) {
            iT += CodedOutputStreamMicro.f(5, getCname());
        }
        if (hasCityid()) {
            iT += CodedOutputStreamMicro.t(6, getCityid());
        }
        if (hasBorderColor()) {
            iT += CodedOutputStreamMicro.t(7, getBorderColor());
        }
        if (hasBackgroundColor()) {
            iT += CodedOutputStreamMicro.t(8, getBackgroundColor());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasBtnTitle()) {
            codedOutputStreamMicro.d0(1, getBtnTitle());
        }
        if (hasEndInput()) {
            codedOutputStreamMicro.d0(2, getEndInput());
        }
        if (hasShowPoint()) {
            codedOutputStreamMicro.v0(3, getShowPoint());
        }
        if (hasUid()) {
            codedOutputStreamMicro.d0(4, getUid());
        }
        if (hasCname()) {
            codedOutputStreamMicro.d0(5, getCname());
        }
        if (hasCityid()) {
            codedOutputStreamMicro.r0(6, getCityid());
        }
        if (hasBorderColor()) {
            codedOutputStreamMicro.r0(7, getBorderColor());
        }
        if (hasBackgroundColor()) {
            codedOutputStreamMicro.r0(8, getBackgroundColor());
        }
    }
}
