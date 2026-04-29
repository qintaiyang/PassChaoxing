package com.baidu.entity.p132pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CloudDataBase extends AbstractC32311c {
    public static final int DATA_ID_FIELD_NUMBER = 1;
    private boolean hasDataId;
    private long dataId_ = 0;
    private int cachedSize = -1;

    public static CloudDataBase parseFrom(C32310b c32310b) throws IOException {
        return new CloudDataBase().mergeFrom(c32310b);
    }

    public CloudDataBase clearDataId() {
        this.hasDataId = false;
        this.dataId_ = 0L;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public CloudDataBase mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setDataId(c32310b.m131700J());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public CloudDataBase setDataId(long j11) {
        this.hasDataId = true;
        this.dataId_ = j11;
        return this;
    }

    public static CloudDataBase parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CloudDataBase) new CloudDataBase().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public long getDataId() {
        return this.dataId_;
    }

    public boolean hasDataId() {
        return this.hasDataId;
    }

    public final CloudDataBase clear() {
        clearDataId();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108298O;
        if (hasDataId()) {
            iM108298O = CodedOutputStreamMicro.m108298O(1, getDataId());
        } else {
            iM108298O = 0;
        }
        this.cachedSize = iM108298O;
        return iM108298O;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasDataId()) {
            codedOutputStreamMicro.m108350S0(1, getDataId());
        }
    }
}
