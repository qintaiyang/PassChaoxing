package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class GridTypeLen extends c {
    public static final int GL_FIELD_NUMBER = 2;
    public static final int GT_FIELD_NUMBER = 1;
    private boolean hasGl;
    private boolean hasGt;
    private int gt_ = 0;
    private int gl_ = 0;
    private int cachedSize = -1;

    public static GridTypeLen parseFrom(b bVar) throws IOException {
        return new GridTypeLen().m26991mergeFrom(bVar);
    }

    public GridTypeLen clearGl() {
        this.hasGl = false;
        this.gl_ = 0;
        return this;
    }

    public GridTypeLen clearGt() {
        this.hasGt = false;
        this.gt_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public GridTypeLen m26991mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setGt(bVar.s());
            } else if (iH == 16) {
                setGl(bVar.s());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public GridTypeLen setGl(int i9) {
        this.hasGl = true;
        this.gl_ = i9;
        return this;
    }

    public GridTypeLen setGt(int i9) {
        this.hasGt = true;
        this.gt_ = i9;
        return this;
    }

    public static GridTypeLen parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (GridTypeLen) new GridTypeLen().mergeFrom(bArr);
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getGl() {
        return this.gl_;
    }

    public int getGt() {
        return this.gt_;
    }

    public boolean hasGl() {
        return this.hasGl;
    }

    public boolean hasGt() {
        return this.hasGt;
    }

    public final GridTypeLen clear() {
        clearGt();
        clearGl();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iT;
        if (hasGt()) {
            iT = CodedOutputStreamMicro.t(1, getGt());
        } else {
            iT = 0;
        }
        if (hasGl()) {
            iT += CodedOutputStreamMicro.t(2, getGl());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasGt()) {
            codedOutputStreamMicro.r0(1, getGt());
        }
        if (hasGl()) {
            codedOutputStreamMicro.r0(2, getGl());
        }
    }
}
