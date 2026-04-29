package com.baidu.entity.p099pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CloudDataCom extends c {
    public static final int BASE_FIELD_NUMBER = 1;
    public static final int DETAIL_FIELD_NUMBER = 2;
    private boolean hasBase;
    private boolean hasDetail;
    private CloudDataBase base_ = null;
    private a detail_ = a.c;
    private int cachedSize = -1;

    public static CloudDataCom parseFrom(b bVar) throws IOException {
        return new CloudDataCom().m26817mergeFrom(bVar);
    }

    public CloudDataCom clearBase() {
        this.hasBase = false;
        this.base_ = null;
        return this;
    }

    public CloudDataCom clearDetail() {
        this.hasDetail = false;
        this.detail_ = a.c;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public CloudDataCom m26817mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                CloudDataBase cloudDataBase = new CloudDataBase();
                bVar.u(cloudDataBase);
                setBase(cloudDataBase);
            } else if (iH == 18) {
                setDetail(bVar.l());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public CloudDataCom setDetail(a aVar) {
        this.hasDetail = true;
        this.detail_ = aVar;
        return this;
    }

    public static CloudDataCom parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CloudDataCom) new CloudDataCom().mergeFrom(bArr);
    }

    public CloudDataBase getBase() {
        return this.base_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getDetail() {
        return this.detail_;
    }

    public boolean hasBase() {
        return this.hasBase;
    }

    public boolean hasDetail() {
        return this.hasDetail;
    }

    public CloudDataCom setBase(CloudDataBase cloudDataBase) {
        if (cloudDataBase == null) {
            return clearBase();
        }
        this.hasBase = true;
        this.base_ = cloudDataBase;
        return this;
    }

    public final CloudDataCom clear() {
        clearBase();
        clearDetail();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iF;
        if (hasBase()) {
            iF = CodedOutputStreamMicro.x(1, getBase());
        } else {
            iF = 0;
        }
        if (hasDetail()) {
            iF += CodedOutputStreamMicro.f(2, getDetail());
        }
        this.cachedSize = iF;
        return iF;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasBase()) {
            codedOutputStreamMicro.v0(1, getBase());
        }
        if (hasDetail()) {
            codedOutputStreamMicro.d0(2, getDetail());
        }
    }
}
