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
public final class OnRouteData extends c {
    public static final int DATA_FIELD_NUMBER = 2;
    public static final int MD5_FIELD_NUMBER = 1;
    private boolean hasMd5;
    private String md5_ = "";
    private List<CloudDataCom> data_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static OnRouteData parseFrom(b bVar) throws IOException {
        return new OnRouteData().m26830mergeFrom(bVar);
    }

    public OnRouteData clearMd5() {
        this.hasMd5 = false;
        this.md5_ = "";
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OnRouteData m26830mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                setMd5(bVar.G());
            } else if (iH == 18) {
                CloudDataCom cloudDataCom = new CloudDataCom();
                bVar.u(cloudDataCom);
                addData(cloudDataCom);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public OnRouteData setMd5(String str) {
        this.hasMd5 = true;
        this.md5_ = str;
        return this;
    }

    public static OnRouteData parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OnRouteData) new OnRouteData().mergeFrom(bArr);
    }

    public OnRouteData addData(CloudDataCom cloudDataCom) {
        if (cloudDataCom == null) {
            return this;
        }
        if (this.data_.isEmpty()) {
            this.data_ = new ArrayList();
        }
        this.data_.add(cloudDataCom);
        return this;
    }

    public OnRouteData clearData() {
        this.data_ = Collections.EMPTY_LIST;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public CloudDataCom getData(int i9) {
        return this.data_.get(i9);
    }

    public int getDataCount() {
        return this.data_.size();
    }

    public List<CloudDataCom> getDataList() {
        return this.data_;
    }

    public String getMd5() {
        return this.md5_;
    }

    public boolean hasMd5() {
        return this.hasMd5;
    }

    public OnRouteData setData(int i9, CloudDataCom cloudDataCom) {
        if (cloudDataCom == null) {
            return this;
        }
        this.data_.set(i9, cloudDataCom);
        return this;
    }

    public final OnRouteData clear() {
        clearMd5();
        clearData();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iX;
        if (hasMd5()) {
            iX = CodedOutputStreamMicro.J(1, getMd5());
        } else {
            iX = 0;
        }
        Iterator<CloudDataCom> it = getDataList().iterator();
        while (it.hasNext()) {
            iX += CodedOutputStreamMicro.x(2, it.next());
        }
        this.cachedSize = iX;
        return iX;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasMd5()) {
            codedOutputStreamMicro.N0(1, getMd5());
        }
        Iterator<CloudDataCom> it = getDataList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(2, it.next());
        }
    }
}
