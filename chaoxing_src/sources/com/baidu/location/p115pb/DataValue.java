package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class DataValue extends c {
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
    private int f10572r_ = 0;
    private int cl_ = 0;
    private long res_ = 0;
    private int comLoc_ = 0;
    private int cachedSize = -1;

    public static DataValue parseFrom(b bVar) throws IOException {
        return new DataValue().m26989mergeFrom(bVar);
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
        this.f10572r_ = 0;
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public DataValue m26989mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setKey(bVar.t());
            } else if (iH == 18) {
                Loc loc = new Loc();
                bVar.u(loc);
                setLoc(loc);
            } else if (iH == 24) {
                setR(bVar.s());
            } else if (iH == 32) {
                setCl(bVar.s());
            } else if (iH == 40) {
                setRes(bVar.t());
            } else if (iH == 48) {
                setComLoc(bVar.I());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public DataValue setCl(int i9) {
        this.hasCl = true;
        this.cl_ = i9;
        return this;
    }

    public DataValue setComLoc(int i9) {
        this.hasComLoc = true;
        this.comLoc_ = i9;
        return this;
    }

    public DataValue setKey(long j9) {
        this.hasKey = true;
        this.key_ = j9;
        return this;
    }

    public DataValue setR(int i9) {
        this.hasR = true;
        this.f10572r_ = i9;
        return this;
    }

    public DataValue setRes(long j9) {
        this.hasRes = true;
        this.res_ = j9;
        return this;
    }

    public static DataValue parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (DataValue) new DataValue().mergeFrom(bArr);
    }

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
        return this.f10572r_;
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

    public int getSerializedSize() {
        int iM;
        if (hasKey()) {
            iM = CodedOutputStreamMicro.v(1, getKey());
        } else {
            iM = 0;
        }
        if (hasLoc()) {
            iM += CodedOutputStreamMicro.x(2, getLoc());
        }
        if (hasR()) {
            iM += CodedOutputStreamMicro.t(3, getR());
        }
        if (hasCl()) {
            iM += CodedOutputStreamMicro.t(4, getCl());
        }
        if (hasRes()) {
            iM += CodedOutputStreamMicro.v(5, getRes());
        }
        if (hasComLoc()) {
            iM += CodedOutputStreamMicro.M(6, getComLoc());
        }
        this.cachedSize = iM;
        return iM;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasKey()) {
            codedOutputStreamMicro.t0(1, getKey());
        }
        if (hasLoc()) {
            codedOutputStreamMicro.v0(2, getLoc());
        }
        if (hasR()) {
            codedOutputStreamMicro.r0(3, getR());
        }
        if (hasCl()) {
            codedOutputStreamMicro.r0(4, getCl());
        }
        if (hasRes()) {
            codedOutputStreamMicro.t0(5, getRes());
        }
        if (hasComLoc()) {
            codedOutputStreamMicro.Q0(6, getComLoc());
        }
    }
}
