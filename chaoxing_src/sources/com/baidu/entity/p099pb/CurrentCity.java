package com.baidu.entity.p099pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CurrentCity extends c {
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

    public static CurrentCity parseFrom(b bVar) throws IOException {
        return new CurrentCity().m26818mergeFrom(bVar);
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public CurrentCity m26818mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 8) {
                setCode(bVar.s());
            } else if (iH == 18) {
                setGeo(bVar.G());
            } else if (iH == 24) {
                setLevel(bVar.s());
            } else if (iH == 34) {
                setName(bVar.G());
            } else if (iH == 40) {
                setSupSubway(bVar.k());
            } else if (iH == 48) {
                setSupLukuang(bVar.k());
            } else if (iH == 58) {
                setUid(bVar.G());
            } else if (iH == 64) {
                addSgeo(bVar.E());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public CurrentCity setCode(int i9) {
        this.hasCode = true;
        this.code_ = i9;
        return this;
    }

    public CurrentCity setGeo(String str) {
        this.hasGeo = true;
        this.geo_ = str;
        return this;
    }

    public CurrentCity setLevel(int i9) {
        this.hasLevel = true;
        this.level_ = i9;
        return this;
    }

    public CurrentCity setName(String str) {
        this.hasName = true;
        this.name_ = str;
        return this;
    }

    public CurrentCity setSupLukuang(boolean z9) {
        this.hasSupLukuang = true;
        this.supLukuang_ = z9;
        return this;
    }

    public CurrentCity setSupSubway(boolean z9) {
        this.hasSupSubway = true;
        this.supSubway_ = z9;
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

    public CurrentCity addSgeo(int i9) {
        if (this.sgeo_.isEmpty()) {
            this.sgeo_ = new ArrayList();
        }
        this.sgeo_.add(Integer.valueOf(i9));
        return this;
    }

    public CurrentCity clearSgeo() {
        this.sgeo_ = Collections.EMPTY_LIST;
        return this;
    }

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

    public int getSgeo(int i9) {
        return this.sgeo_.get(i9).intValue();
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

    public CurrentCity setSgeo(int i9, int i10) {
        this.sgeo_.set(i9, Integer.valueOf(i10));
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

    public int getSerializedSize() {
        int iJ;
        int iG = 0;
        if (hasCode()) {
            iJ = CodedOutputStreamMicro.t(1, getCode());
        } else {
            iJ = 0;
        }
        if (hasGeo()) {
            iJ += CodedOutputStreamMicro.J(2, getGeo());
        }
        if (hasLevel()) {
            iJ += CodedOutputStreamMicro.t(3, getLevel());
        }
        if (hasName()) {
            iJ += CodedOutputStreamMicro.J(4, getName());
        }
        if (hasSupSubway()) {
            iJ += CodedOutputStreamMicro.b(5, getSupSubway());
        }
        if (hasSupLukuang()) {
            iJ += CodedOutputStreamMicro.b(6, getSupLukuang());
        }
        if (hasUid()) {
            iJ += CodedOutputStreamMicro.J(7, getUid());
        }
        Iterator<Integer> it = getSgeoList().iterator();
        while (it.hasNext()) {
            iG += CodedOutputStreamMicro.G(it.next().intValue());
        }
        int size = iJ + iG + getSgeoList().size();
        this.cachedSize = size;
        return size;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasCode()) {
            codedOutputStreamMicro.r0(1, getCode());
        }
        if (hasGeo()) {
            codedOutputStreamMicro.N0(2, getGeo());
        }
        if (hasLevel()) {
            codedOutputStreamMicro.r0(3, getLevel());
        }
        if (hasName()) {
            codedOutputStreamMicro.N0(4, getName());
        }
        if (hasSupSubway()) {
            codedOutputStreamMicro.Z(5, getSupSubway());
        }
        if (hasSupLukuang()) {
            codedOutputStreamMicro.Z(6, getSupLukuang());
        }
        if (hasUid()) {
            codedOutputStreamMicro.N0(7, getUid());
        }
        Iterator<Integer> it = getSgeoList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.J0(8, it.next().intValue());
        }
    }
}
