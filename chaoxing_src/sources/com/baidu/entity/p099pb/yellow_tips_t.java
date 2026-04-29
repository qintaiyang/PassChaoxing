package com.baidu.entity.p099pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class yellow_tips_t extends c {
    public static final int GROUP_TIPS_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int ROUTE_PREVIEW_OFF_FIELD_NUMBER = 3;
    public static final int TIPS_TYPE_FIELD_NUMBER = 1;
    private boolean hasName;
    private boolean hasRoutePreviewOff;
    private boolean hasTipsType;
    private int tipsType_ = 0;
    private a name_ = a.c;
    private boolean routePreviewOff_ = false;
    private List<group_yellow_tips_t> groupTips_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static yellow_tips_t parseFrom(b bVar) throws IOException {
        return new yellow_tips_t().m26982mergeFrom(bVar);
    }

    public yellow_tips_t clearName() {
        this.hasName = false;
        this.name_ = a.c;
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public yellow_tips_t m26982mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setTipsType(bVar.s());
            } else if (iH == 18) {
                setName(bVar.l());
            } else if (iH == 24) {
                setRoutePreviewOff(bVar.k());
            } else if (iH == 34) {
                group_yellow_tips_t group_yellow_tips_tVar = new group_yellow_tips_t();
                bVar.u(group_yellow_tips_tVar);
                addGroupTips(group_yellow_tips_tVar);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public yellow_tips_t setName(a aVar) {
        this.hasName = true;
        this.name_ = aVar;
        return this;
    }

    public yellow_tips_t setRoutePreviewOff(boolean z9) {
        this.hasRoutePreviewOff = true;
        this.routePreviewOff_ = z9;
        return this;
    }

    public yellow_tips_t setTipsType(int i9) {
        this.hasTipsType = true;
        this.tipsType_ = i9;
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

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public group_yellow_tips_t getGroupTips(int i9) {
        return this.groupTips_.get(i9);
    }

    public int getGroupTipsCount() {
        return this.groupTips_.size();
    }

    public List<group_yellow_tips_t> getGroupTipsList() {
        return this.groupTips_;
    }

    public a getName() {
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

    public yellow_tips_t setGroupTips(int i9, group_yellow_tips_t group_yellow_tips_tVar) {
        if (group_yellow_tips_tVar == null) {
            return this;
        }
        this.groupTips_.set(i9, group_yellow_tips_tVar);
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

    public int getSerializedSize() {
        int iX;
        if (hasTipsType()) {
            iX = CodedOutputStreamMicro.t(1, getTipsType());
        } else {
            iX = 0;
        }
        if (hasName()) {
            iX += CodedOutputStreamMicro.f(2, getName());
        }
        if (hasRoutePreviewOff()) {
            iX += CodedOutputStreamMicro.b(3, getRoutePreviewOff());
        }
        Iterator<group_yellow_tips_t> it = getGroupTipsList().iterator();
        while (it.hasNext()) {
            iX += CodedOutputStreamMicro.x(4, it.next());
        }
        this.cachedSize = iX;
        return iX;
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

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasTipsType()) {
            codedOutputStreamMicro.r0(1, getTipsType());
        }
        if (hasName()) {
            codedOutputStreamMicro.d0(2, getName());
        }
        if (hasRoutePreviewOff()) {
            codedOutputStreamMicro.Z(3, getRoutePreviewOff());
        }
        Iterator<group_yellow_tips_t> it = getGroupTipsList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(4, it.next());
        }
    }
}
