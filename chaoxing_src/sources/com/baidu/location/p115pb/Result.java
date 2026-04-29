package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Result extends c {
    public static final int ERROR_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private boolean hasError;
    private boolean hasType;
    private int type_ = 0;
    private int error_ = 0;
    private int cachedSize = -1;

    public static Result parseFrom(b bVar) throws IOException {
        return new Result().m27007mergeFrom(bVar);
    }

    public Result clearError() {
        this.hasError = false;
        this.error_ = 0;
        return this;
    }

    public Result clearType() {
        this.hasType = false;
        this.type_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public Result m27007mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setType(bVar.s());
            } else if (iH == 16) {
                setError(bVar.E());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public Result setError(int i9) {
        this.hasError = true;
        this.error_ = i9;
        return this;
    }

    public Result setType(int i9) {
        this.hasType = true;
        this.type_ = i9;
        return this;
    }

    public static Result parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (Result) new Result().mergeFrom(bArr);
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getError() {
        return this.error_;
    }

    public int getType() {
        return this.type_;
    }

    public boolean hasError() {
        return this.hasError;
    }

    public boolean hasType() {
        return this.hasType;
    }

    public final Result clear() {
        clearType();
        clearError();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iF;
        if (hasType()) {
            iF = CodedOutputStreamMicro.t(1, getType());
        } else {
            iF = 0;
        }
        if (hasError()) {
            iF += CodedOutputStreamMicro.F(2, getError());
        }
        this.cachedSize = iF;
        return iF;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasType()) {
            codedOutputStreamMicro.r0(1, getType());
        }
        if (hasError()) {
            codedOutputStreamMicro.J0(2, getError());
        }
    }
}
