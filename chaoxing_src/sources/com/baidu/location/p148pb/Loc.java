package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Loc extends AbstractC32311c {
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    private boolean hasX;
    private boolean hasY;

    /* renamed from: x_ */
    private int f12300x_ = 0;

    /* renamed from: y_ */
    private int f12301y_ = 0;
    private int cachedSize = -1;

    public static Loc parseFrom(C32310b c32310b) throws IOException {
        return new Loc().mergeFrom(c32310b);
    }

    public Loc clearX() {
        this.hasX = false;
        this.f12300x_ = 0;
        return this;
    }

    public Loc clearY() {
        this.hasY = false;
        this.f12301y_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public Loc mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setX(c32310b.m131722s());
            } else if (iM131698H == 16) {
                setY(c32310b.m131722s());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public Loc setX(int i11) {
        this.hasX = true;
        this.f12300x_ = i11;
        return this;
    }

    public Loc setY(int i11) {
        this.hasY = true;
        this.f12301y_ = i11;
        return this;
    }

    public static Loc parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (Loc) new Loc().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getX() {
        return this.f12300x_;
    }

    public int getY() {
        return this.f12301y_;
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasX()) {
            iM108324t = CodedOutputStreamMicro.m108324t(1, getX());
        } else {
            iM108324t = 0;
        }
        if (hasY()) {
            iM108324t += CodedOutputStreamMicro.m108324t(2, getY());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasX()) {
            codedOutputStreamMicro.m108373r0(1, getX());
        }
        if (hasY()) {
            codedOutputStreamMicro.m108373r0(2, getY());
        }
    }
}
