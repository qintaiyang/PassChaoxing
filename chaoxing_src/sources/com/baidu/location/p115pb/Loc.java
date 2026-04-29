package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Loc extends c {
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    private boolean hasX;
    private boolean hasY;

    /* renamed from: x_ */
    private int f10573x_ = 0;

    /* renamed from: y_ */
    private int f10574y_ = 0;
    private int cachedSize = -1;

    public static Loc parseFrom(b bVar) throws IOException {
        return new Loc().m26995mergeFrom(bVar);
    }

    public Loc clearX() {
        this.hasX = false;
        this.f10573x_ = 0;
        return this;
    }

    public Loc clearY() {
        this.hasY = false;
        this.f10574y_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public Loc m26995mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setX(bVar.s());
            } else if (iH == 16) {
                setY(bVar.s());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public Loc setX(int i9) {
        this.hasX = true;
        this.f10573x_ = i9;
        return this;
    }

    public Loc setY(int i9) {
        this.hasY = true;
        this.f10574y_ = i9;
        return this;
    }

    public static Loc parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (Loc) new Loc().mergeFrom(bArr);
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getX() {
        return this.f10573x_;
    }

    public int getY() {
        return this.f10574y_;
    }

    public boolean hasX() {
        return this.hasX;
    }

    public boolean hasY() {
        return this.hasY;
    }

    public final Loc clear() {
        clearX();
        clearY();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iT;
        if (hasX()) {
            iT = CodedOutputStreamMicro.t(1, getX());
        } else {
            iT = 0;
        }
        if (hasY()) {
            iT += CodedOutputStreamMicro.t(2, getY());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasX()) {
            codedOutputStreamMicro.r0(1, getX());
        }
        if (hasY()) {
            codedOutputStreamMicro.r0(2, getY());
        }
    }
}
