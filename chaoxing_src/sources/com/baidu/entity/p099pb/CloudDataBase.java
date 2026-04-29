package com.baidu.entity.p099pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CloudDataBase extends c {
    public static final int DATA_ID_FIELD_NUMBER = 1;
    private boolean hasDataId;
    private long dataId_ = 0;
    private int cachedSize = -1;

    public static CloudDataBase parseFrom(b bVar) throws IOException {
        return new CloudDataBase().m26816mergeFrom(bVar);
    }

    public CloudDataBase clearDataId() {
        this.hasDataId = false;
        this.dataId_ = 0L;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public CloudDataBase m26816mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setDataId(bVar.J());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public CloudDataBase setDataId(long j9) {
        this.hasDataId = true;
        this.dataId_ = j9;
        return this;
    }

    public static CloudDataBase parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CloudDataBase) new CloudDataBase().mergeFrom(bArr);
    }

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

    public int getSerializedSize() {
        int iO;
        if (hasDataId()) {
            iO = CodedOutputStreamMicro.O(1, getDataId());
        } else {
            iO = 0;
        }
        this.cachedSize = iO;
        return iO;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasDataId()) {
            codedOutputStreamMicro.S0(1, getDataId());
        }
    }
}
