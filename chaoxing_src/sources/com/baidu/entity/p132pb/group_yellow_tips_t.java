package com.baidu.entity.p132pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class group_yellow_tips_t extends AbstractC32311c {
    public static final int ROUTE_TAG_OFF_FIELD_NUMBER = 4;
    public static final int TAG_FIELD_NUMBER = 1;
    public static final int TAG_INFO_FIELD_NUMBER = 2;
    public static final int YELLOW_TIPS_FIELD_NUMBER = 3;
    private int cachedSize;
    private boolean hasRouteTagOff;
    private boolean hasTag;
    private boolean hasTagInfo;
    private boolean routeTagOff_;
    private C32309a tagInfo_;
    private C32309a tag_;
    private List<yellow_tips_list_t> yellowTips_;

    public static group_yellow_tips_t parseFrom(C32310b c32310b) throws IOException {
        return new group_yellow_tips_t().mergeFrom(c32310b);
    }

    public group_yellow_tips_t clearRouteTagOff() {
        this.hasRouteTagOff = false;
        this.routeTagOff_ = false;
        return this;
    }

    public group_yellow_tips_t clearTag() {
        this.hasTag = false;
        this.tag_ = C32309a.f124847c;
        return this;
    }

    public group_yellow_tips_t clearTagInfo() {
        this.hasTagInfo = false;
        this.tagInfo_ = C32309a.f124847c;
        return this;
    }

    @Override // cx.AbstractC32311c
    public group_yellow_tips_t mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                setTag(c32310b.m131715l());
            } else if (iM131698H == 18) {
                setTagInfo(c32310b.m131715l());
            } else if (iM131698H == 26) {
                yellow_tips_list_t yellow_tips_list_tVar = new yellow_tips_list_t();
                c32310b.m131724u(yellow_tips_list_tVar);
                addYellowTips(yellow_tips_list_tVar);
            } else if (iM131698H == 32) {
                setRouteTagOff(c32310b.m131714k());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public group_yellow_tips_t setRouteTagOff(boolean z11) {
        this.hasRouteTagOff = true;
        this.routeTagOff_ = z11;
        return this;
    }

    public group_yellow_tips_t setTag(C32309a c32309a) {
        this.hasTag = true;
        this.tag_ = c32309a;
        return this;
    }

    public group_yellow_tips_t setTagInfo(C32309a c32309a) {
        this.hasTagInfo = true;
        this.tagInfo_ = c32309a;
        return this;
    }

    public static group_yellow_tips_t parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (group_yellow_tips_t) new group_yellow_tips_t().mergeFrom(bArr);
    }

    public group_yellow_tips_t addYellowTips(yellow_tips_list_t yellow_tips_list_tVar) {
        if (yellow_tips_list_tVar == null) {
            return this;
        }
        if (this.yellowTips_.isEmpty()) {
            this.yellowTips_ = new ArrayList();
        }
        this.yellowTips_.add(yellow_tips_list_tVar);
        return this;
    }

    public group_yellow_tips_t clearYellowTips() {
        this.yellowTips_ = Collections.EMPTY_LIST;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public boolean getRouteTagOff() {
        return this.routeTagOff_;
    }

    public C32309a getTag() {
        return this.tag_;
    }

    public C32309a getTagInfo() {
        return this.tagInfo_;
    }

    public yellow_tips_list_t getYellowTips(int i11) {
        return this.yellowTips_.get(i11);
    }

    public int getYellowTipsCount() {
        return this.yellowTips_.size();
    }

    public List<yellow_tips_list_t> getYellowTipsList() {
        return this.yellowTips_;
    }

    public boolean hasRouteTagOff() {
        return this.hasRouteTagOff;
    }

    public boolean hasTag() {
        return this.hasTag;
    }

    public boolean hasTagInfo() {
        return this.hasTagInfo;
    }

    public group_yellow_tips_t setYellowTips(int i11, yellow_tips_list_t yellow_tips_list_tVar) {
        if (yellow_tips_list_tVar == null) {
            return this;
        }
        this.yellowTips_.set(i11, yellow_tips_list_tVar);
        return this;
    }

    public group_yellow_tips_t() {
        C32309a c32309a = C32309a.f124847c;
        this.tag_ = c32309a;
        this.tagInfo_ = c32309a;
        this.yellowTips_ = Collections.EMPTY_LIST;
        this.routeTagOff_ = false;
        this.cachedSize = -1;
    }

    public final group_yellow_tips_t clear() {
        clearTag();
        clearTagInfo();
        clearYellowTips();
        clearRouteTagOff();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108306b;
        if (hasTag()) {
            iM108306b = CodedOutputStreamMicro.m108310f(1, getTag());
        } else {
            iM108306b = 0;
        }
        if (hasTagInfo()) {
            iM108306b += CodedOutputStreamMicro.m108310f(2, getTagInfo());
        }
        Iterator<yellow_tips_list_t> it = getYellowTipsList().iterator();
        while (it.hasNext()) {
            iM108306b += CodedOutputStreamMicro.m108328x(3, it.next());
        }
        if (hasRouteTagOff()) {
            iM108306b += CodedOutputStreamMicro.m108306b(4, getRouteTagOff());
        }
        this.cachedSize = iM108306b;
        return iM108306b;
    }

    public final boolean isInitialized() {
        Iterator<yellow_tips_list_t> it = getYellowTipsList().iterator();
        while (it.hasNext()) {
            if (!it.next().isInitialized()) {
                return false;
            }
        }
        return true;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasTag()) {
            codedOutputStreamMicro.m108359d0(1, getTag());
        }
        if (hasTagInfo()) {
            codedOutputStreamMicro.m108359d0(2, getTagInfo());
        }
        Iterator<yellow_tips_list_t> it = getYellowTipsList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(3, it.next());
        }
        if (hasRouteTagOff()) {
            codedOutputStreamMicro.m108354Z(4, getRouteTagOff());
        }
    }
}
