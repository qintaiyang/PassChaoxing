package com.baidu.location.p148pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class LinkAttrt extends AbstractC32311c {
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
    private C32309a geo_;
    private boolean hasAttr;
    private boolean hasDirec;
    private boolean hasEnodeId;
    private boolean hasGeo;
    private boolean hasLength;
    private boolean hasLevel;
    private boolean hasParkingFloor;
    private boolean hasParkingTheme;
    private boolean hasSnodeId;
    private C32309a parkingFloor_;
    private int parkingTheme_;
    private int snodeId_ = 0;
    private int enodeId_ = 0;
    private int level_ = 0;
    private int length_ = 0;
    private int direc_ = 0;
    private int attr_ = 0;

    public static LinkAttrt parseFrom(C32310b c32310b) throws IOException {
        return new LinkAttrt().mergeFrom(c32310b);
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
        this.geo_ = C32309a.f124847c;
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
        this.parkingFloor_ = C32309a.f124847c;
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

    @Override // cx.AbstractC32311c
    public LinkAttrt mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setSnodeId(c32310b.m131699I());
            } else if (iM131698H == 16) {
                setEnodeId(c32310b.m131699I());
            } else if (iM131698H == 24) {
                setLevel(c32310b.m131699I());
            } else if (iM131698H == 32) {
                setLength(c32310b.m131699I());
            } else if (iM131698H == 40) {
                setDirec(c32310b.m131699I());
            } else if (iM131698H == 48) {
                setAttr(c32310b.m131699I());
            } else if (iM131698H == 58) {
                setGeo(c32310b.m131715l());
            } else if (iM131698H == 66) {
                setParkingFloor(c32310b.m131715l());
            } else if (iM131698H == 72) {
                setParkingTheme(c32310b.m131722s());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public LinkAttrt setAttr(int i11) {
        this.hasAttr = true;
        this.attr_ = i11;
        return this;
    }

    public LinkAttrt setDirec(int i11) {
        this.hasDirec = true;
        this.direc_ = i11;
        return this;
    }

    public LinkAttrt setEnodeId(int i11) {
        this.hasEnodeId = true;
        this.enodeId_ = i11;
        return this;
    }

    public LinkAttrt setGeo(C32309a c32309a) {
        this.hasGeo = true;
        this.geo_ = c32309a;
        return this;
    }

    public LinkAttrt setLength(int i11) {
        this.hasLength = true;
        this.length_ = i11;
        return this;
    }

    public LinkAttrt setLevel(int i11) {
        this.hasLevel = true;
        this.level_ = i11;
        return this;
    }

    public LinkAttrt setParkingFloor(C32309a c32309a) {
        this.hasParkingFloor = true;
        this.parkingFloor_ = c32309a;
        return this;
    }

    public LinkAttrt setParkingTheme(int i11) {
        this.hasParkingTheme = true;
        this.parkingTheme_ = i11;
        return this;
    }

    public LinkAttrt setSnodeId(int i11) {
        this.hasSnodeId = true;
        this.snodeId_ = i11;
        return this;
    }

    public static LinkAttrt parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (LinkAttrt) new LinkAttrt().mergeFrom(bArr);
    }

    public int getAttr() {
        return this.attr_;
    }

    @Override // cx.AbstractC32311c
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

    public C32309a getGeo() {
        return this.geo_;
    }

    public int getLength() {
        return this.length_;
    }

    public int getLevel() {
        return this.level_;
    }

    public C32309a getParkingFloor() {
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
        C32309a c32309a = C32309a.f124847c;
        this.geo_ = c32309a;
        this.parkingFloor_ = c32309a;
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasSnodeId()) {
            iM108324t = CodedOutputStreamMicro.m108296M(1, getSnodeId());
        } else {
            iM108324t = 0;
        }
        if (hasEnodeId()) {
            iM108324t += CodedOutputStreamMicro.m108296M(2, getEnodeId());
        }
        if (hasLevel()) {
            iM108324t += CodedOutputStreamMicro.m108296M(3, getLevel());
        }
        if (hasLength()) {
            iM108324t += CodedOutputStreamMicro.m108296M(4, getLength());
        }
        if (hasDirec()) {
            iM108324t += CodedOutputStreamMicro.m108296M(5, getDirec());
        }
        if (hasAttr()) {
            iM108324t += CodedOutputStreamMicro.m108296M(6, getAttr());
        }
        if (hasGeo()) {
            iM108324t += CodedOutputStreamMicro.m108310f(7, getGeo());
        }
        if (hasParkingFloor()) {
            iM108324t += CodedOutputStreamMicro.m108310f(8, getParkingFloor());
        }
        if (hasParkingTheme()) {
            iM108324t += CodedOutputStreamMicro.m108324t(9, getParkingTheme());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasSnodeId()) {
            codedOutputStreamMicro.m108347Q0(1, getSnodeId());
        }
        if (hasEnodeId()) {
            codedOutputStreamMicro.m108347Q0(2, getEnodeId());
        }
        if (hasLevel()) {
            codedOutputStreamMicro.m108347Q0(3, getLevel());
        }
        if (hasLength()) {
            codedOutputStreamMicro.m108347Q0(4, getLength());
        }
        if (hasDirec()) {
            codedOutputStreamMicro.m108347Q0(5, getDirec());
        }
        if (hasAttr()) {
            codedOutputStreamMicro.m108347Q0(6, getAttr());
        }
        if (hasGeo()) {
            codedOutputStreamMicro.m108359d0(7, getGeo());
        }
        if (hasParkingFloor()) {
            codedOutputStreamMicro.m108359d0(8, getParkingFloor());
        }
        if (hasParkingTheme()) {
            codedOutputStreamMicro.m108373r0(9, getParkingTheme());
        }
    }
}
