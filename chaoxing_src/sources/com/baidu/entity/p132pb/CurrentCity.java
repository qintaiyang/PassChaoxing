package com.baidu.entity.p132pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CurrentCity extends AbstractC32311c {
    public static final int CODE_FIELD_NUMBER = 1;
    public static final int GEO_FIELD_NUMBER = 2;
    public static final int LEVEL_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 4;
    public static final int SGEO_FIELD_NUMBER = 8;
    public static final int SUP_LUKUANG_FIELD_NUMBER = 6;
    public static final int SUP_SUBWAY_FIELD_NUMBER = 5;
    public static final int UID_FIELD_NUMBER = 7;
    private boolean hasCode;
    private boolean hasGeo;
    private boolean hasLevel;
    private boolean hasName;
    private boolean hasSupLukuang;
    private boolean hasSupSubway;
    private boolean hasUid;
    private int code_ = 0;
    private String geo_ = "";
    private int level_ = 0;
    private String name_ = "";
    private boolean supSubway_ = false;
    private boolean supLukuang_ = false;
    private String uid_ = "";
    private List<Integer> sgeo_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static CurrentCity parseFrom(C32310b c32310b) throws IOException {
        return new CurrentCity().mergeFrom(c32310b);
    }

    public CurrentCity clearCode() {
        this.hasCode = false;
        this.code_ = 0;
        return this;
    }

    public CurrentCity clearGeo() {
        this.hasGeo = false;
        this.geo_ = "";
        return this;
    }

    public CurrentCity clearLevel() {
        this.hasLevel = false;
        this.level_ = 0;
        return this;
    }

    public CurrentCity clearName() {
        this.hasName = false;
        this.name_ = "";
        return this;
    }

    public CurrentCity clearSupLukuang() {
        this.hasSupLukuang = false;
        this.supLukuang_ = false;
        return this;
    }

    public CurrentCity clearSupSubway() {
        this.hasSupSubway = false;
        this.supSubway_ = false;
        return this;
    }

    public CurrentCity clearUid() {
        this.hasUid = false;
        this.uid_ = "";
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public CurrentCity mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 8) {
                setCode(c32310b.m131722s());
            } else if (iM131698H == 18) {
                setGeo(c32310b.m131697G());
            } else if (iM131698H == 24) {
                setLevel(c32310b.m131722s());
            } else if (iM131698H == 34) {
                setName(c32310b.m131697G());
            } else if (iM131698H == 40) {
                setSupSubway(c32310b.m131714k());
            } else if (iM131698H == 48) {
                setSupLukuang(c32310b.m131714k());
            } else if (iM131698H == 58) {
                setUid(c32310b.m131697G());
            } else if (iM131698H == 64) {
                addSgeo(c32310b.m131695E());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public CurrentCity setCode(int i11) {
        this.hasCode = true;
        this.code_ = i11;
        return this;
    }

    public CurrentCity setGeo(String str) {
        this.hasGeo = true;
        this.geo_ = str;
        return this;
    }

    public CurrentCity setLevel(int i11) {
        this.hasLevel = true;
        this.level_ = i11;
        return this;
    }

    public CurrentCity setName(String str) {
        this.hasName = true;
        this.name_ = str;
        return this;
    }

    public CurrentCity setSupLukuang(boolean z11) {
        this.hasSupLukuang = true;
        this.supLukuang_ = z11;
        return this;
    }

    public CurrentCity setSupSubway(boolean z11) {
        this.hasSupSubway = true;
        this.supSubway_ = z11;
        return this;
    }

    public CurrentCity setUid(String str) {
        this.hasUid = true;
        this.uid_ = str;
        return this;
    }

    public static CurrentCity parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (CurrentCity) new CurrentCity().mergeFrom(bArr);
    }

    public CurrentCity addSgeo(int i11) {
        if (this.sgeo_.isEmpty()) {
            this.sgeo_ = new ArrayList();
        }
        this.sgeo_.add(Integer.valueOf(i11));
        return this;
    }

    public CurrentCity clearSgeo() {
        this.sgeo_ = Collections.EMPTY_LIST;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getCode() {
        return this.code_;
    }

    public String getGeo() {
        return this.geo_;
    }

    public int getLevel() {
        return this.level_;
    }

    public String getName() {
        return this.name_;
    }

    public int getSgeo(int i11) {
        return this.sgeo_.get(i11).intValue();
    }

    public int getSgeoCount() {
        return this.sgeo_.size();
    }

    public List<Integer> getSgeoList() {
        return this.sgeo_;
    }

    public boolean getSupLukuang() {
        return this.supLukuang_;
    }

    public boolean getSupSubway() {
        return this.supSubway_;
    }

    public String getUid() {
        return this.uid_;
    }

    public boolean hasCode() {
        return this.hasCode;
    }

    public boolean hasGeo() {
        return this.hasGeo;
    }

    public boolean hasLevel() {
        return this.hasLevel;
    }

    public boolean hasName() {
        return this.hasName;
    }

    public boolean hasSupLukuang() {
        return this.hasSupLukuang;
    }

    public boolean hasSupSubway() {
        return this.hasSupSubway;
    }

    public boolean hasUid() {
        return this.hasUid;
    }

    public CurrentCity setSgeo(int i11, int i12) {
        this.sgeo_.set(i11, Integer.valueOf(i12));
        return this;
    }

    public final CurrentCity clear() {
        clearCode();
        clearGeo();
        clearLevel();
        clearName();
        clearSupSubway();
        clearSupLukuang();
        clearUid();
        clearSgeo();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108293J;
        int iM108290G = 0;
        if (hasCode()) {
            iM108293J = CodedOutputStreamMicro.m108324t(1, getCode());
        } else {
            iM108293J = 0;
        }
        if (hasGeo()) {
            iM108293J += CodedOutputStreamMicro.m108293J(2, getGeo());
        }
        if (hasLevel()) {
            iM108293J += CodedOutputStreamMicro.m108324t(3, getLevel());
        }
        if (hasName()) {
            iM108293J += CodedOutputStreamMicro.m108293J(4, getName());
        }
        if (hasSupSubway()) {
            iM108293J += CodedOutputStreamMicro.m108306b(5, getSupSubway());
        }
        if (hasSupLukuang()) {
            iM108293J += CodedOutputStreamMicro.m108306b(6, getSupLukuang());
        }
        if (hasUid()) {
            iM108293J += CodedOutputStreamMicro.m108293J(7, getUid());
        }
        Iterator<Integer> it = getSgeoList().iterator();
        while (it.hasNext()) {
            iM108290G += CodedOutputStreamMicro.m108290G(it.next().intValue());
        }
        int size = iM108293J + iM108290G + getSgeoList().size();
        this.cachedSize = size;
        return size;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCode()) {
            codedOutputStreamMicro.m108373r0(1, getCode());
        }
        if (hasGeo()) {
            codedOutputStreamMicro.m108344N0(2, getGeo());
        }
        if (hasLevel()) {
            codedOutputStreamMicro.m108373r0(3, getLevel());
        }
        if (hasName()) {
            codedOutputStreamMicro.m108344N0(4, getName());
        }
        if (hasSupSubway()) {
            codedOutputStreamMicro.m108354Z(5, getSupSubway());
        }
        if (hasSupLukuang()) {
            codedOutputStreamMicro.m108354Z(6, getSupLukuang());
        }
        if (hasUid()) {
            codedOutputStreamMicro.m108344N0(7, getUid());
        }
        Iterator<Integer> it = getSgeoList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108340J0(8, it.next().intValue());
        }
    }
}
