package com.baidu.entity.p099pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class NaviRpCloudData extends c {
    public static final int ERROR_NO_FIELD_NUMBER = 1;
    public static final int ON_ROUTE_DATA_FIELD_NUMBER = 2;
    public static final int OUT_ROUTE_DATA_FIELD_NUMBER = 3;
    private boolean hasErrorNo;
    private boolean hasOutRouteData;
    private int errorNo_ = 0;
    private List<OnRouteData> onRouteData_ = Collections.EMPTY_LIST;
    private OutRouteData outRouteData_ = null;
    private int cachedSize = -1;

    public static NaviRpCloudData parseFrom(b bVar) throws IOException {
        return new NaviRpCloudData().m26829mergeFrom(bVar);
    }

    public NaviRpCloudData clearErrorNo() {
        this.hasErrorNo = false;
        this.errorNo_ = 0;
        return this;
    }

    public NaviRpCloudData clearOutRouteData() {
        this.hasOutRouteData = false;
        this.outRouteData_ = null;
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public NaviRpCloudData m26829mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setErrorNo(bVar.s());
            } else if (iH == 18) {
                OnRouteData onRouteData = new OnRouteData();
                bVar.u(onRouteData);
                addOnRouteData(onRouteData);
            } else if (iH == 26) {
                OutRouteData outRouteData = new OutRouteData();
                bVar.u(outRouteData);
                setOutRouteData(outRouteData);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public NaviRpCloudData setErrorNo(int i9) {
        this.hasErrorNo = true;
        this.errorNo_ = i9;
        return this;
    }

    public static NaviRpCloudData parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (NaviRpCloudData) new NaviRpCloudData().mergeFrom(bArr);
    }

    public NaviRpCloudData addOnRouteData(OnRouteData onRouteData) {
        if (onRouteData == null) {
            return this;
        }
        if (this.onRouteData_.isEmpty()) {
            this.onRouteData_ = new ArrayList();
        }
        this.onRouteData_.add(onRouteData);
        return this;
    }

    public NaviRpCloudData clearOnRouteData() {
        this.onRouteData_ = Collections.EMPTY_LIST;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getErrorNo() {
        return this.errorNo_;
    }

    public OnRouteData getOnRouteData(int i9) {
        return this.onRouteData_.get(i9);
    }

    public int getOnRouteDataCount() {
        return this.onRouteData_.size();
    }

    public List<OnRouteData> getOnRouteDataList() {
        return this.onRouteData_;
    }

    public OutRouteData getOutRouteData() {
        return this.outRouteData_;
    }

    public boolean hasErrorNo() {
        return this.hasErrorNo;
    }

    public boolean hasOutRouteData() {
        return this.hasOutRouteData;
    }

    public final boolean isInitialized() {
        return this.hasErrorNo;
    }

    public NaviRpCloudData setOnRouteData(int i9, OnRouteData onRouteData) {
        if (onRouteData == null) {
            return this;
        }
        this.onRouteData_.set(i9, onRouteData);
        return this;
    }

    public NaviRpCloudData setOutRouteData(OutRouteData outRouteData) {
        if (outRouteData == null) {
            return clearOutRouteData();
        }
        this.hasOutRouteData = true;
        this.outRouteData_ = outRouteData;
        return this;
    }

    public final NaviRpCloudData clear() {
        clearErrorNo();
        clearOnRouteData();
        clearOutRouteData();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iX;
        if (hasErrorNo()) {
            iX = CodedOutputStreamMicro.t(1, getErrorNo());
        } else {
            iX = 0;
        }
        Iterator<OnRouteData> it = getOnRouteDataList().iterator();
        while (it.hasNext()) {
            iX += CodedOutputStreamMicro.x(2, it.next());
        }
        if (hasOutRouteData()) {
            iX += CodedOutputStreamMicro.x(3, getOutRouteData());
        }
        this.cachedSize = iX;
        return iX;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasErrorNo()) {
            codedOutputStreamMicro.r0(1, getErrorNo());
        }
        Iterator<OnRouteData> it = getOnRouteDataList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(2, it.next());
        }
        if (hasOutRouteData()) {
            codedOutputStreamMicro.v0(3, getOutRouteData());
        }
    }
}
