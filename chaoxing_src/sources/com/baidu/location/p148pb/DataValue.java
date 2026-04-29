package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class DataValue extends AbstractC32311c {
    public static final int CL_FIELD_NUMBER = 4;
    public static final int COM_LOC_FIELD_NUMBER = 6;
    public static final int KEY_FIELD_NUMBER = 1;
    public static final int LOC_FIELD_NUMBER = 2;
    public static final int RES_FIELD_NUMBER = 5;
    public static final int R_FIELD_NUMBER = 3;
    private boolean hasCl;
    private boolean hasComLoc;
    private boolean hasKey;
    private boolean hasLoc;
    private boolean hasR;
    private boolean hasRes;
    private long key_ = 0;
    private Loc loc_ = null;

    /* renamed from: r_ */
    private int f12299r_ = 0;
    private int cl_ = 0;
    private long res_ = 0;
    private int comLoc_ = 0;
    private int cachedSize = -1;

    public static DataValue parseFrom(C32310b c32310b) throws IOException {
        return new DataValue().mergeFrom(c32310b);
    }

    public DataValue clearCl() {
        this.hasCl = false;
        this.cl_ = 0;
        return this;
    }

    public DataValue clearComLoc() {
        this.hasComLoc = false;
        this.comLoc_ = 0;
        return this;
    }

    public DataValue clearKey() {
        this.hasKey = false;
        this.key_ = 0L;
        return this;
    }

    public DataValue clearLoc() {
        this.hasLoc = false;
        this.loc_ = null;
        return this;
    }

    public DataValue clearR() {
        this.hasR = false;
        this.f12299r_ = 0;
        return this;
    }

    public DataValue clearRes() {
        this.hasRes = false;
        this.res_ = 0L;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public DataValue mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setKey(c32310b.m131723t());
            } else if (iM131698H == 18) {
                Loc loc = new Loc();
                c32310b.m131724u(loc);
                setLoc(loc);
            } else if (iM131698H == 24) {
                setR(c32310b.m131722s());
            } else if (iM131698H == 32) {
                setCl(c32310b.m131722s());
            } else if (iM131698H == 40) {
                setRes(c32310b.m131723t());
            } else if (iM131698H == 48) {
                setComLoc(c32310b.m131699I());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public DataValue setCl(int i11) {
        this.hasCl = true;
        this.cl_ = i11;
        return this;
    }

    public DataValue setComLoc(int i11) {
        this.hasComLoc = true;
        this.comLoc_ = i11;
        return this;
    }

    public DataValue setKey(long j11) {
        this.hasKey = true;
        this.key_ = j11;
        return this;
    }

    public DataValue setR(int i11) {
        this.hasR = true;
        this.f12299r_ = i11;
        return this;
    }

    public DataValue setRes(long j11) {
        this.hasRes = true;
        this.res_ = j11;
        return this;
    }

    public static DataValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (DataValue) new DataValue().mergeFrom(bArr);
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCl() {
        return this.cl_;
    }

    public int getComLoc() {
        return this.comLoc_;
    }

    public long getKey() {
        return this.key_;
    }

    public Loc getLoc() {
        return this.loc_;
    }

    public int getR() {
        return this.f12299r_;
    }

    public long getRes() {
        return this.res_;
    }

    public boolean hasCl() {
        return this.hasCl;
    }

    public boolean hasComLoc() {
        return this.hasComLoc;
    }

    public boolean hasKey() {
        return this.hasKey;
    }

    public boolean hasLoc() {
        return this.hasLoc;
    }

    public boolean hasR() {
        return this.hasR;
    }

    public boolean hasRes() {
        return this.hasRes;
    }

    public DataValue setLoc(Loc loc) {
        if (loc == null) {
            return clearLoc();
        }
        this.hasLoc = true;
        this.loc_ = loc;
        return this;
    }

    public final DataValue clear() {
        clearKey();
        clearLoc();
        clearR();
        clearCl();
        clearRes();
        clearComLoc();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108296M;
        if (hasKey()) {
            iM108296M = CodedOutputStreamMicro.m108326v(1, getKey());
        } else {
            iM108296M = 0;
        }
        if (hasLoc()) {
            iM108296M += CodedOutputStreamMicro.m108328x(2, getLoc());
        }
        if (hasR()) {
            iM108296M += CodedOutputStreamMicro.m108324t(3, getR());
        }
        if (hasCl()) {
            iM108296M += CodedOutputStreamMicro.m108324t(4, getCl());
        }
        if (hasRes()) {
            iM108296M += CodedOutputStreamMicro.m108326v(5, getRes());
        }
        if (hasComLoc()) {
            iM108296M += CodedOutputStreamMicro.m108296M(6, getComLoc());
        }
        this.cachedSize = iM108296M;
        return iM108296M;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasKey()) {
            codedOutputStreamMicro.m108375t0(1, getKey());
        }
        if (hasLoc()) {
            codedOutputStreamMicro.m108377v0(2, getLoc());
        }
        if (hasR()) {
            codedOutputStreamMicro.m108373r0(3, getR());
        }
        if (hasCl()) {
            codedOutputStreamMicro.m108373r0(4, getCl());
        }
        if (hasRes()) {
            codedOutputStreamMicro.m108375t0(5, getRes());
        }
        if (hasComLoc()) {
            codedOutputStreamMicro.m108347Q0(6, getComLoc());
        }
    }
}
