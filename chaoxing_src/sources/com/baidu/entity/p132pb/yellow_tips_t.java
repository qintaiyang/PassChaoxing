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
public final class yellow_tips_t extends AbstractC32311c {
    public static final int GROUP_TIPS_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int ROUTE_PREVIEW_OFF_FIELD_NUMBER = 3;
    public static final int TIPS_TYPE_FIELD_NUMBER = 1;
    private boolean hasName;
    private boolean hasRoutePreviewOff;
    private boolean hasTipsType;
    private int tipsType_ = 0;
    private C32309a name_ = C32309a.f124847c;
    private boolean routePreviewOff_ = false;
    private List<group_yellow_tips_t> groupTips_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static yellow_tips_t parseFrom(C32310b c32310b) throws IOException {
        return new yellow_tips_t().mergeFrom(c32310b);
    }

    public yellow_tips_t clearName() {
        this.hasName = false;
        this.name_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_t clearRoutePreviewOff() {
        this.hasRoutePreviewOff = false;
        this.routePreviewOff_ = false;
        return this;
    }

    public yellow_tips_t clearTipsType() {
        this.hasTipsType = false;
        this.tipsType_ = 0;
        return this;
    }

    @Override // cx.AbstractC32311c
    public yellow_tips_t mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setTipsType(c32310b.m131722s());
            } else if (iM131698H == 18) {
                setName(c32310b.m131715l());
            } else if (iM131698H == 24) {
                setRoutePreviewOff(c32310b.m131714k());
            } else if (iM131698H == 34) {
                group_yellow_tips_t group_yellow_tips_tVar = new group_yellow_tips_t();
                c32310b.m131724u(group_yellow_tips_tVar);
                addGroupTips(group_yellow_tips_tVar);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public yellow_tips_t setName(C32309a c32309a) {
        this.hasName = true;
        this.name_ = c32309a;
        return this;
    }

    public yellow_tips_t setRoutePreviewOff(boolean z11) {
        this.hasRoutePreviewOff = true;
        this.routePreviewOff_ = z11;
        return this;
    }

    public yellow_tips_t setTipsType(int i11) {
        this.hasTipsType = true;
        this.tipsType_ = i11;
        return this;
    }

    public static yellow_tips_t parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (yellow_tips_t) new yellow_tips_t().mergeFrom(bArr);
    }

    public yellow_tips_t addGroupTips(group_yellow_tips_t group_yellow_tips_tVar) {
        if (group_yellow_tips_tVar == null) {
            return this;
        }
        if (this.groupTips_.isEmpty()) {
            this.groupTips_ = new ArrayList();
        }
        this.groupTips_.add(group_yellow_tips_tVar);
        return this;
    }

    public yellow_tips_t clearGroupTips() {
        this.groupTips_ = Collections.EMPTY_LIST;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public group_yellow_tips_t getGroupTips(int i11) {
        return this.groupTips_.get(i11);
    }

    public int getGroupTipsCount() {
        return this.groupTips_.size();
    }

    public List<group_yellow_tips_t> getGroupTipsList() {
        return this.groupTips_;
    }

    public C32309a getName() {
        return this.name_;
    }

    public boolean getRoutePreviewOff() {
        return this.routePreviewOff_;
    }

    public int getTipsType() {
        return this.tipsType_;
    }

    public boolean hasName() {
        return this.hasName;
    }

    public boolean hasRoutePreviewOff() {
        return this.hasRoutePreviewOff;
    }

    public boolean hasTipsType() {
        return this.hasTipsType;
    }

    public yellow_tips_t setGroupTips(int i11, group_yellow_tips_t group_yellow_tips_tVar) {
        if (group_yellow_tips_tVar == null) {
            return this;
        }
        this.groupTips_.set(i11, group_yellow_tips_tVar);
        return this;
    }

    public final yellow_tips_t clear() {
        clearTipsType();
        clearName();
        clearRoutePreviewOff();
        clearGroupTips();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108328x;
        if (hasTipsType()) {
            iM108328x = CodedOutputStreamMicro.m108324t(1, getTipsType());
        } else {
            iM108328x = 0;
        }
        if (hasName()) {
            iM108328x += CodedOutputStreamMicro.m108310f(2, getName());
        }
        if (hasRoutePreviewOff()) {
            iM108328x += CodedOutputStreamMicro.m108306b(3, getRoutePreviewOff());
        }
        Iterator<group_yellow_tips_t> it = getGroupTipsList().iterator();
        while (it.hasNext()) {
            iM108328x += CodedOutputStreamMicro.m108328x(4, it.next());
        }
        this.cachedSize = iM108328x;
        return iM108328x;
    }

    public final boolean isInitialized() {
        Iterator<group_yellow_tips_t> it = getGroupTipsList().iterator();
        while (it.hasNext()) {
            if (!it.next().isInitialized()) {
                return false;
            }
        }
        return true;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasTipsType()) {
            codedOutputStreamMicro.m108373r0(1, getTipsType());
        }
        if (hasName()) {
            codedOutputStreamMicro.m108359d0(2, getName());
        }
        if (hasRoutePreviewOff()) {
            codedOutputStreamMicro.m108354Z(3, getRoutePreviewOff());
        }
        Iterator<group_yellow_tips_t> it = getGroupTipsList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(4, it.next());
        }
    }
}
