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
public final class OutRouteData extends c {
    public static final int DATA_FIELD_NUMBER = 1;
    private List<CloudDataCom> data_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static OutRouteData parseFrom(b bVar) throws IOException {
        return new OutRouteData().m26831mergeFrom(bVar);
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public OutRouteData m26831mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                CloudDataCom cloudDataCom = new CloudDataCom();
                bVar.u(cloudDataCom);
                addData(cloudDataCom);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public static OutRouteData parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (OutRouteData) new OutRouteData().mergeFrom(bArr);
    }

    public OutRouteData addData(CloudDataCom cloudDataCom) {
        if (cloudDataCom == null) {
            return this;
        }
        if (this.data_.isEmpty()) {
            this.data_ = new ArrayList();
        }
        this.data_.add(cloudDataCom);
        return this;
    }

    public OutRouteData clearData() {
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

    public OutRouteData setData(int i9, CloudDataCom cloudDataCom) {
        if (cloudDataCom == null) {
            return this;
        }
        this.data_.set(i9, cloudDataCom);
        return this;
    }

    public final OutRouteData clear() {
        clearData();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        Iterator<CloudDataCom> it = getDataList().iterator();
        int iX = 0;
        while (it.hasNext()) {
            iX += CodedOutputStreamMicro.x(1, it.next());
        }
        this.cachedSize = iX;
        return iX;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        Iterator<CloudDataCom> it = getDataList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(1, it.next());
        }
    }
}
