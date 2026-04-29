package com.baidu.entity.p132pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class end_button_info extends AbstractC32311c {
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
    private C32309a btnTitle_;
    private int cachedSize;
    private int cityid_;
    private C32309a cname_;
    private C32309a endInput_;
    private boolean hasBackgroundColor;
    private boolean hasBorderColor;
    private boolean hasBtnTitle;
    private boolean hasCityid;
    private boolean hasCname;
    private boolean hasEndInput;
    private boolean hasShowPoint;
    private boolean hasUid;
    private yellow_tip_point showPoint_;
    private C32309a uid_;

    public static end_button_info parseFrom(C32310b c32310b) throws IOException {
        return new end_button_info().mergeFrom(c32310b);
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
        this.btnTitle_ = C32309a.f124847c;
        return this;
    }

    public end_button_info clearCityid() {
        this.hasCityid = false;
        this.cityid_ = 0;
        return this;
    }

    public end_button_info clearCname() {
        this.hasCname = false;
        this.cname_ = C32309a.f124847c;
        return this;
    }

    public end_button_info clearEndInput() {
        this.hasEndInput = false;
        this.endInput_ = C32309a.f124847c;
        return this;
    }

    public end_button_info clearShowPoint() {
        this.hasShowPoint = false;
        this.showPoint_ = null;
        return this;
    }

    public end_button_info clearUid() {
        this.hasUid = false;
        this.uid_ = C32309a.f124847c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public end_button_info mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                setBtnTitle(c32310b.m131715l());
            } else if (iM131698H == 18) {
                setEndInput(c32310b.m131715l());
            } else if (iM131698H == 26) {
                yellow_tip_point yellow_tip_pointVar = new yellow_tip_point();
                c32310b.m131724u(yellow_tip_pointVar);
                setShowPoint(yellow_tip_pointVar);
            } else if (iM131698H == 34) {
                setUid(c32310b.m131715l());
            } else if (iM131698H == 42) {
                setCname(c32310b.m131715l());
            } else if (iM131698H == 48) {
                setCityid(c32310b.m131722s());
            } else if (iM131698H == 56) {
                setBorderColor(c32310b.m131722s());
            } else if (iM131698H == 64) {
                setBackgroundColor(c32310b.m131722s());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public end_button_info setBackgroundColor(int i11) {
        this.hasBackgroundColor = true;
        this.backgroundColor_ = i11;
        return this;
    }

    public end_button_info setBorderColor(int i11) {
        this.hasBorderColor = true;
        this.borderColor_ = i11;
        return this;
    }

    public end_button_info setBtnTitle(C32309a c32309a) {
        this.hasBtnTitle = true;
        this.btnTitle_ = c32309a;
        return this;
    }

    public end_button_info setCityid(int i11) {
        this.hasCityid = true;
        this.cityid_ = i11;
        return this;
    }

    public end_button_info setCname(C32309a c32309a) {
        this.hasCname = true;
        this.cname_ = c32309a;
        return this;
    }

    public end_button_info setEndInput(C32309a c32309a) {
        this.hasEndInput = true;
        this.endInput_ = c32309a;
        return this;
    }

    public end_button_info setUid(C32309a c32309a) {
        this.hasUid = true;
        this.uid_ = c32309a;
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

    public C32309a getBtnTitle() {
        return this.btnTitle_;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCityid() {
        return this.cityid_;
    }

    public C32309a getCname() {
        return this.cname_;
    }

    public C32309a getEndInput() {
        return this.endInput_;
    }

    public yellow_tip_point getShowPoint() {
        return this.showPoint_;
    }

    public C32309a getUid() {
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
        C32309a c32309a = C32309a.f124847c;
        this.btnTitle_ = c32309a;
        this.endInput_ = c32309a;
        this.showPoint_ = null;
        this.uid_ = c32309a;
        this.cname_ = c32309a;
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasBtnTitle()) {
            iM108324t = CodedOutputStreamMicro.m108310f(1, getBtnTitle());
        } else {
            iM108324t = 0;
        }
        if (hasEndInput()) {
            iM108324t += CodedOutputStreamMicro.m108310f(2, getEndInput());
        }
        if (hasShowPoint()) {
            iM108324t += CodedOutputStreamMicro.m108328x(3, getShowPoint());
        }
        if (hasUid()) {
            iM108324t += CodedOutputStreamMicro.m108310f(4, getUid());
        }
        if (hasCname()) {
            iM108324t += CodedOutputStreamMicro.m108310f(5, getCname());
        }
        if (hasCityid()) {
            iM108324t += CodedOutputStreamMicro.m108324t(6, getCityid());
        }
        if (hasBorderColor()) {
            iM108324t += CodedOutputStreamMicro.m108324t(7, getBorderColor());
        }
        if (hasBackgroundColor()) {
            iM108324t += CodedOutputStreamMicro.m108324t(8, getBackgroundColor());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasBtnTitle()) {
            codedOutputStreamMicro.m108359d0(1, getBtnTitle());
        }
        if (hasEndInput()) {
            codedOutputStreamMicro.m108359d0(2, getEndInput());
        }
        if (hasShowPoint()) {
            codedOutputStreamMicro.m108377v0(3, getShowPoint());
        }
        if (hasUid()) {
            codedOutputStreamMicro.m108359d0(4, getUid());
        }
        if (hasCname()) {
            codedOutputStreamMicro.m108359d0(5, getCname());
        }
        if (hasCityid()) {
            codedOutputStreamMicro.m108373r0(6, getCityid());
        }
        if (hasBorderColor()) {
            codedOutputStreamMicro.m108373r0(7, getBorderColor());
        }
        if (hasBackgroundColor()) {
            codedOutputStreamMicro.m108373r0(8, getBackgroundColor());
        }
    }
}
