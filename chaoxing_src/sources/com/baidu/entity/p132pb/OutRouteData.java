package com.baidu.entity.p132pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class OutRouteData extends AbstractC32311c {
    public static final int DATA_FIELD_NUMBER = 1;
    private List<CloudDataCom> data_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static OutRouteData parseFrom(C32310b c32310b) throws IOException {
        return new OutRouteData().mergeFrom(c32310b);
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public OutRouteData mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                CloudDataCom cloudDataCom = new CloudDataCom();
                c32310b.m131724u(cloudDataCom);
                addData(cloudDataCom);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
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

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public CloudDataCom getData(int i11) {
        return this.data_.get(i11);
    }

    public int getDataCount() {
        return this.data_.size();
    }

    public List<CloudDataCom> getDataList() {
        return this.data_;
    }

    public OutRouteData setData(int i11, CloudDataCom cloudDataCom) {
        if (cloudDataCom == null) {
            return this;
        }
        this.data_.set(i11, cloudDataCom);
        return this;
    }

    public final OutRouteData clear() {
        clearData();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        Iterator<CloudDataCom> it = getDataList().iterator();
        int iM108328x = 0;
        while (it.hasNext()) {
            iM108328x += CodedOutputStreamMicro.m108328x(1, it.next());
        }
        this.cachedSize = iM108328x;
        return iM108328x;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        Iterator<CloudDataCom> it = getDataList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(1, it.next());
        }
    }
}
