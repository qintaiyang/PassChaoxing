package com.baidu.location.p115pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class LinkAttrt extends c {
    public static final int ATTR_FIELD_NUMBER = 6;
    public static final int DIREC_FIELD_NUMBER = 5;
    public static final int ENODE_ID_FIELD_NUMBER = 2;
    public static final int GEO_FIELD_NUMBER = 7;
    public static final int LENGTH_FIELD_NUMBER = 4;
    public static final int LEVEL_FIELD_NUMBER = 3;
    public static final int PARKING_FLOOR_FIELD_NUMBER = 8;
    public static final int PARKING_THEME_FIELD_NUMBER = 9;
    public static final int SNODE_ID_FIELD_NUMBER = 1;
    private int cachedSize;
    private a geo_;
    private boolean hasAttr;
    private boolean hasDirec;
    private boolean hasEnodeId;
    private boolean hasGeo;
    private boolean hasLength;
    private boolean hasLevel;
    private boolean hasParkingFloor;
    private boolean hasParkingTheme;
    private boolean hasSnodeId;
    private a parkingFloor_;
    private int parkingTheme_;
    private int snodeId_ = 0;
    private int enodeId_ = 0;
    private int level_ = 0;
    private int length_ = 0;
    private int direc_ = 0;
    private int attr_ = 0;

    public static LinkAttrt parseFrom(b bVar) throws IOException {
        return new LinkAttrt().m26994mergeFrom(bVar);
    }

    public LinkAttrt clearAttr() {
        this.hasAttr = false;
        this.attr_ = 0;
        return this;
    }

    public LinkAttrt clearDirec() {
        this.hasDirec = false;
        this.direc_ = 0;
        return this;
    }

    public LinkAttrt clearEnodeId() {
        this.hasEnodeId = false;
        this.enodeId_ = 0;
        return this;
    }

    public LinkAttrt clearGeo() {
        this.hasGeo = false;
        this.geo_ = a.c;
        return this;
    }

    public LinkAttrt clearLength() {
        this.hasLength = false;
        this.length_ = 0;
        return this;
    }

    public LinkAttrt clearLevel() {
        this.hasLevel = false;
        this.level_ = 0;
        return this;
    }

    public LinkAttrt clearParkingFloor() {
        this.hasParkingFloor = false;
        this.parkingFloor_ = a.c;
        return this;
    }

    public LinkAttrt clearParkingTheme() {
        this.hasParkingTheme = false;
        this.parkingTheme_ = 0;
        return this;
    }

    public LinkAttrt clearSnodeId() {
        this.hasSnodeId = false;
        this.snodeId_ = 0;
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public LinkAttrt m26994mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setSnodeId(bVar.I());
            } else if (iH == 16) {
                setEnodeId(bVar.I());
            } else if (iH == 24) {
                setLevel(bVar.I());
            } else if (iH == 32) {
                setLength(bVar.I());
            } else if (iH == 40) {
                setDirec(bVar.I());
            } else if (iH == 48) {
                setAttr(bVar.I());
            } else if (iH == 58) {
                setGeo(bVar.l());
            } else if (iH == 66) {
                setParkingFloor(bVar.l());
            } else if (iH == 72) {
                setParkingTheme(bVar.s());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public LinkAttrt setAttr(int i9) {
        this.hasAttr = true;
        this.attr_ = i9;
        return this;
    }

    public LinkAttrt setDirec(int i9) {
        this.hasDirec = true;
        this.direc_ = i9;
        return this;
    }

    public LinkAttrt setEnodeId(int i9) {
        this.hasEnodeId = true;
        this.enodeId_ = i9;
        return this;
    }

    public LinkAttrt setGeo(a aVar) {
        this.hasGeo = true;
        this.geo_ = aVar;
        return this;
    }

    public LinkAttrt setLength(int i9) {
        this.hasLength = true;
        this.length_ = i9;
        return this;
    }

    public LinkAttrt setLevel(int i9) {
        this.hasLevel = true;
        this.level_ = i9;
        return this;
    }

    public LinkAttrt setParkingFloor(a aVar) {
        this.hasParkingFloor = true;
        this.parkingFloor_ = aVar;
        return this;
    }

    public LinkAttrt setParkingTheme(int i9) {
        this.hasParkingTheme = true;
        this.parkingTheme_ = i9;
        return this;
    }

    public LinkAttrt setSnodeId(int i9) {
        this.hasSnodeId = true;
        this.snodeId_ = i9;
        return this;
    }

    public static LinkAttrt parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (LinkAttrt) new LinkAttrt().mergeFrom(bArr);
    }

    public int getAttr() {
        return this.attr_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getDirec() {
        return this.direc_;
    }

    public int getEnodeId() {
        return this.enodeId_;
    }

    public a getGeo() {
        return this.geo_;
    }

    public int getLength() {
        return this.length_;
    }

    public int getLevel() {
        return this.level_;
    }

    public a getParkingFloor() {
        return this.parkingFloor_;
    }

    public int getParkingTheme() {
        return this.parkingTheme_;
    }

    public int getSnodeId() {
        return this.snodeId_;
    }

    public boolean hasAttr() {
        return this.hasAttr;
    }

    public boolean hasDirec() {
        return this.hasDirec;
    }

    public boolean hasEnodeId() {
        return this.hasEnodeId;
    }

    public boolean hasGeo() {
        return this.hasGeo;
    }

    public boolean hasLength() {
        return this.hasLength;
    }

    public boolean hasLevel() {
        return this.hasLevel;
    }

    public boolean hasParkingFloor() {
        return this.hasParkingFloor;
    }

    public boolean hasParkingTheme() {
        return this.hasParkingTheme;
    }

    public boolean hasSnodeId() {
        return this.hasSnodeId;
    }

    public final boolean isInitialized() {
        return this.hasSnodeId && this.hasEnodeId && this.hasLevel && this.hasLength && this.hasDirec && this.hasGeo;
    }

    public LinkAttrt() {
        a aVar = a.c;
        this.geo_ = aVar;
        this.parkingFloor_ = aVar;
        this.parkingTheme_ = 0;
        this.cachedSize = -1;
    }

    public final LinkAttrt clear() {
        clearSnodeId();
        clearEnodeId();
        clearLevel();
        clearLength();
        clearDirec();
        clearAttr();
        clearGeo();
        clearParkingFloor();
        clearParkingTheme();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iT;
        if (hasSnodeId()) {
            iT = CodedOutputStreamMicro.M(1, getSnodeId());
        } else {
            iT = 0;
        }
        if (hasEnodeId()) {
            iT += CodedOutputStreamMicro.M(2, getEnodeId());
        }
        if (hasLevel()) {
            iT += CodedOutputStreamMicro.M(3, getLevel());
        }
        if (hasLength()) {
            iT += CodedOutputStreamMicro.M(4, getLength());
        }
        if (hasDirec()) {
            iT += CodedOutputStreamMicro.M(5, getDirec());
        }
        if (hasAttr()) {
            iT += CodedOutputStreamMicro.M(6, getAttr());
        }
        if (hasGeo()) {
            iT += CodedOutputStreamMicro.f(7, getGeo());
        }
        if (hasParkingFloor()) {
            iT += CodedOutputStreamMicro.f(8, getParkingFloor());
        }
        if (hasParkingTheme()) {
            iT += CodedOutputStreamMicro.t(9, getParkingTheme());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasSnodeId()) {
            codedOutputStreamMicro.Q0(1, getSnodeId());
        }
        if (hasEnodeId()) {
            codedOutputStreamMicro.Q0(2, getEnodeId());
        }
        if (hasLevel()) {
            codedOutputStreamMicro.Q0(3, getLevel());
        }
        if (hasLength()) {
            codedOutputStreamMicro.Q0(4, getLength());
        }
        if (hasDirec()) {
            codedOutputStreamMicro.Q0(5, getDirec());
        }
        if (hasAttr()) {
            codedOutputStreamMicro.Q0(6, getAttr());
        }
        if (hasGeo()) {
            codedOutputStreamMicro.d0(7, getGeo());
        }
        if (hasParkingFloor()) {
            codedOutputStreamMicro.d0(8, getParkingFloor());
        }
        if (hasParkingTheme()) {
            codedOutputStreamMicro.r0(9, getParkingTheme());
        }
    }
}
