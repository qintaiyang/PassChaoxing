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
public final class group_yellow_tips_t extends c {
    public static final int ROUTE_TAG_OFF_FIELD_NUMBER = 4;
    public static final int TAG_FIELD_NUMBER = 1;
    public static final int TAG_INFO_FIELD_NUMBER = 2;
    public static final int YELLOW_TIPS_FIELD_NUMBER = 3;
    private int cachedSize;
    private boolean hasRouteTagOff;
    private boolean hasTag;
    private boolean hasTagInfo;
    private boolean routeTagOff_;
    private a tagInfo_;
    private a tag_;
    private List<yellow_tips_list_t> yellowTips_;

    public static group_yellow_tips_t parseFrom(b bVar) throws IOException {
        return new group_yellow_tips_t().m26980mergeFrom(bVar);
    }

    public group_yellow_tips_t clearRouteTagOff() {
        this.hasRouteTagOff = false;
        this.routeTagOff_ = false;
        return this;
    }

    public group_yellow_tips_t clearTag() {
        this.hasTag = false;
        this.tag_ = a.c;
        return this;
    }

    public group_yellow_tips_t clearTagInfo() {
        this.hasTagInfo = false;
        this.tagInfo_ = a.c;
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public group_yellow_tips_t m26980mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                setTag(bVar.l());
            } else if (iH == 18) {
                setTagInfo(bVar.l());
            } else if (iH == 26) {
                yellow_tips_list_t yellow_tips_list_tVar = new yellow_tips_list_t();
                bVar.u(yellow_tips_list_tVar);
                addYellowTips(yellow_tips_list_tVar);
            } else if (iH == 32) {
                setRouteTagOff(bVar.k());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public group_yellow_tips_t setRouteTagOff(boolean z9) {
        this.hasRouteTagOff = true;
        this.routeTagOff_ = z9;
        return this;
    }

    public group_yellow_tips_t setTag(a aVar) {
        this.hasTag = true;
        this.tag_ = aVar;
        return this;
    }

    public group_yellow_tips_t setTagInfo(a aVar) {
        this.hasTagInfo = true;
        this.tagInfo_ = aVar;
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

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public boolean getRouteTagOff() {
        return this.routeTagOff_;
    }

    public a getTag() {
        return this.tag_;
    }

    public a getTagInfo() {
        return this.tagInfo_;
    }

    public yellow_tips_list_t getYellowTips(int i9) {
        return this.yellowTips_.get(i9);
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

    public group_yellow_tips_t setYellowTips(int i9, yellow_tips_list_t yellow_tips_list_tVar) {
        if (yellow_tips_list_tVar == null) {
            return this;
        }
        this.yellowTips_.set(i9, yellow_tips_list_tVar);
        return this;
    }

    public group_yellow_tips_t() {
        a aVar = a.c;
        this.tag_ = aVar;
        this.tagInfo_ = aVar;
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

    public int getSerializedSize() {
        int iB;
        if (hasTag()) {
            iB = CodedOutputStreamMicro.f(1, getTag());
        } else {
            iB = 0;
        }
        if (hasTagInfo()) {
            iB += CodedOutputStreamMicro.f(2, getTagInfo());
        }
        Iterator<yellow_tips_list_t> it = getYellowTipsList().iterator();
        while (it.hasNext()) {
            iB += CodedOutputStreamMicro.x(3, it.next());
        }
        if (hasRouteTagOff()) {
            iB += CodedOutputStreamMicro.b(4, getRouteTagOff());
        }
        this.cachedSize = iB;
        return iB;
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

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasTag()) {
            codedOutputStreamMicro.d0(1, getTag());
        }
        if (hasTagInfo()) {
            codedOutputStreamMicro.d0(2, getTagInfo());
        }
        Iterator<yellow_tips_list_t> it = getYellowTipsList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(3, it.next());
        }
        if (hasRouteTagOff()) {
            codedOutputStreamMicro.Z(4, getRouteTagOff());
        }
    }
}
