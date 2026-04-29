package com.baidu.entity.p132pb;

import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class TrafficPois extends AbstractC32311c {
    public static final int CONTENT_FIELD_NUMBER = 3;
    public static final int CURRENT_CITY_FIELD_NUMBER = 2;
    public static final int IMGE_SHOW_FIELD_NUMBER = 6;
    public static final int LIST_TYPE_FIELD_NUMBER = 7;
    public static final int OPTION_FIELD_NUMBER = 1;
    public static final int SUGGEST_QUERY_FIELD_NUMBER = 4;
    public static final int SUGGEST_QUERY_FLAG_FIELD_NUMBER = 5;
    private boolean hasContent;
    private boolean hasCurrentCity;
    private boolean hasImgeShow;
    private boolean hasListType;
    private boolean hasOption;
    private boolean hasSuggestQueryFlag;
    private Option option_ = null;
    private CurrentCity currentCity_ = null;
    private Content content_ = null;
    private List<SuggestQuery> suggestQuery_ = Collections.EMPTY_LIST;
    private int suggestQueryFlag_ = 0;
    private ImageShow imgeShow_ = null;
    private int listType_ = 0;
    private int cachedSize = -1;

    public static final class Content extends AbstractC32311c {
        public static final int END_FIELD_NUMBER = 2;
        public static final int MULTI_WAYPOINTS_FIELD_NUMBER = 4;
        public static final int START_FIELD_NUMBER = 1;
        public static final int WAY_POINTS_FIELD_NUMBER = 3;
        private int cachedSize;
        private List<End> end_;
        private List<MultiWaypoints> multiWaypoints_;
        private List<Start> start_;
        private List<WayPoints> wayPoints_;

        public static final class End extends AbstractC32311c {
            public static final int ADDR_FIELD_NUMBER = 5;
            public static final int CODE_FIELD_NUMBER = 1;
            public static final int DESCRIBE_FIELD_NUMBER = 13;
            public static final int DIRECTION_FIELD_NUMBER = 12;
            public static final int DIST_FIELD_NUMBER = 11;
            public static final int EXT_FIELD_NUMBER = 7;
            public static final int GEO_FIELD_NUMBER = 6;
            public static final int HISTORY_ADDRESS_FIELD_NUMBER = 15;
            public static final int IMAGE_URL_FIELD_NUMBER = 14;
            public static final int INDOOR_FLOOR_FIELD_NUMBER = 9;
            public static final int INDOOR_PARENT_UID_FIELD_NUMBER = 10;
            public static final int NAME_FIELD_NUMBER = 2;
            public static final int NUM_FIELD_NUMBER = 3;
            public static final int POITYPE_FIELD_NUMBER = 8;
            public static final int UID_FIELD_NUMBER = 4;
            private boolean hasAddr;
            private boolean hasCode;
            private boolean hasDescribe;
            private boolean hasDirection;
            private boolean hasDist;
            private boolean hasExt;
            private boolean hasGeo;
            private boolean hasHistoryAddress;
            private boolean hasImageUrl;
            private boolean hasIndoorFloor;
            private boolean hasIndoorParentUid;
            private boolean hasName;
            private boolean hasNum;
            private boolean hasPoiType;
            private boolean hasUid;
            private int code_ = 0;
            private String name_ = "";
            private int num_ = 0;
            private String uid_ = "";
            private String addr_ = "";
            private String geo_ = "";
            private String ext_ = "";
            private int poiType_ = 0;
            private String indoorFloor_ = "";
            private String indoorParentUid_ = "";
            private int dist_ = 0;
            private int direction_ = 0;
            private String describe_ = "";
            private C32309a imageUrl_ = C32309a.f124847c;
            private String historyAddress_ = "";
            private int cachedSize = -1;

            public static End parseFrom(C32310b c32310b) throws IOException {
                return new End().mergeFrom(c32310b);
            }

            public End clearAddr() {
                this.hasAddr = false;
                this.addr_ = "";
                return this;
            }

            public End clearCode() {
                this.hasCode = false;
                this.code_ = 0;
                return this;
            }

            public End clearDescribe() {
                this.hasDescribe = false;
                this.describe_ = "";
                return this;
            }

            public End clearDirection() {
                this.hasDirection = false;
                this.direction_ = 0;
                return this;
            }

            public End clearDist() {
                this.hasDist = false;
                this.dist_ = 0;
                return this;
            }

            public End clearExt() {
                this.hasExt = false;
                this.ext_ = "";
                return this;
            }

            public End clearGeo() {
                this.hasGeo = false;
                this.geo_ = "";
                return this;
            }

            public End clearHistoryAddress() {
                this.hasHistoryAddress = false;
                this.historyAddress_ = "";
                return this;
            }

            public End clearImageUrl() {
                this.hasImageUrl = false;
                this.imageUrl_ = C32309a.f124847c;
                return this;
            }

            public End clearIndoorFloor() {
                this.hasIndoorFloor = false;
                this.indoorFloor_ = "";
                return this;
            }

            public End clearIndoorParentUid() {
                this.hasIndoorParentUid = false;
                this.indoorParentUid_ = "";
                return this;
            }

            public End clearName() {
                this.hasName = false;
                this.name_ = "";
                return this;
            }

            public End clearNum() {
                this.hasNum = false;
                this.num_ = 0;
                return this;
            }

            public End clearPoiType() {
                this.hasPoiType = false;
                this.poiType_ = 0;
                return this;
            }

            public End clearUid() {
                this.hasUid = false;
                this.uid_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public End mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    switch (iM131698H) {
                        case 0:
                            break;
                        case 8:
                            setCode(c32310b.m131722s());
                            break;
                        case 18:
                            setName(c32310b.m131697G());
                            break;
                        case 24:
                            setNum(c32310b.m131722s());
                            break;
                        case 34:
                            setUid(c32310b.m131697G());
                            break;
                        case 42:
                            setAddr(c32310b.m131697G());
                            break;
                        case 50:
                            setGeo(c32310b.m131697G());
                            break;
                        case 58:
                            setExt(c32310b.m131697G());
                            break;
                        case 64:
                            setPoiType(c32310b.m131722s());
                            break;
                        case 74:
                            setIndoorFloor(c32310b.m131697G());
                            break;
                        case 82:
                            setIndoorParentUid(c32310b.m131697G());
                            break;
                        case 88:
                            setDist(c32310b.m131722s());
                            break;
                        case 96:
                            setDirection(c32310b.m131722s());
                            break;
                        case 106:
                            setDescribe(c32310b.m131697G());
                            break;
                        case 114:
                            setImageUrl(c32310b.m131715l());
                            break;
                        case 122:
                            setHistoryAddress(c32310b.m131697G());
                            break;
                        default:
                            if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            } else {
                                break;
                            }
                    }
                }
                return this;
            }

            public End setAddr(String str) {
                this.hasAddr = true;
                this.addr_ = str;
                return this;
            }

            public End setCode(int i11) {
                this.hasCode = true;
                this.code_ = i11;
                return this;
            }

            public End setDescribe(String str) {
                this.hasDescribe = true;
                this.describe_ = str;
                return this;
            }

            public End setDirection(int i11) {
                this.hasDirection = true;
                this.direction_ = i11;
                return this;
            }

            public End setDist(int i11) {
                this.hasDist = true;
                this.dist_ = i11;
                return this;
            }

            public End setExt(String str) {
                this.hasExt = true;
                this.ext_ = str;
                return this;
            }

            public End setGeo(String str) {
                this.hasGeo = true;
                this.geo_ = str;
                return this;
            }

            public End setHistoryAddress(String str) {
                this.hasHistoryAddress = true;
                this.historyAddress_ = str;
                return this;
            }

            public End setImageUrl(C32309a c32309a) {
                this.hasImageUrl = true;
                this.imageUrl_ = c32309a;
                return this;
            }

            public End setIndoorFloor(String str) {
                this.hasIndoorFloor = true;
                this.indoorFloor_ = str;
                return this;
            }

            public End setIndoorParentUid(String str) {
                this.hasIndoorParentUid = true;
                this.indoorParentUid_ = str;
                return this;
            }

            public End setName(String str) {
                this.hasName = true;
                this.name_ = str;
                return this;
            }

            public End setNum(int i11) {
                this.hasNum = true;
                this.num_ = i11;
                return this;
            }

            public End setPoiType(int i11) {
                this.hasPoiType = true;
                this.poiType_ = i11;
                return this;
            }

            public End setUid(String str) {
                this.hasUid = true;
                this.uid_ = str;
                return this;
            }

            public static End parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (End) new End().mergeFrom(bArr);
            }

            public String getAddr() {
                return this.addr_;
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

            public String getDescribe() {
                return this.describe_;
            }

            public int getDirection() {
                return this.direction_;
            }

            public int getDist() {
                return this.dist_;
            }

            public String getExt() {
                return this.ext_;
            }

            public String getGeo() {
                return this.geo_;
            }

            public String getHistoryAddress() {
                return this.historyAddress_;
            }

            public C32309a getImageUrl() {
                return this.imageUrl_;
            }

            public String getIndoorFloor() {
                return this.indoorFloor_;
            }

            public String getIndoorParentUid() {
                return this.indoorParentUid_;
            }

            public String getName() {
                return this.name_;
            }

            public int getNum() {
                return this.num_;
            }

            public int getPoiType() {
                return this.poiType_;
            }

            public String getUid() {
                return this.uid_;
            }

            public boolean hasAddr() {
                return this.hasAddr;
            }

            public boolean hasCode() {
                return this.hasCode;
            }

            public boolean hasDescribe() {
                return this.hasDescribe;
            }

            public boolean hasDirection() {
                return this.hasDirection;
            }

            public boolean hasDist() {
                return this.hasDist;
            }

            public boolean hasExt() {
                return this.hasExt;
            }

            public boolean hasGeo() {
                return this.hasGeo;
            }

            public boolean hasHistoryAddress() {
                return this.hasHistoryAddress;
            }

            public boolean hasImageUrl() {
                return this.hasImageUrl;
            }

            public boolean hasIndoorFloor() {
                return this.hasIndoorFloor;
            }

            public boolean hasIndoorParentUid() {
                return this.hasIndoorParentUid;
            }

            public boolean hasName() {
                return this.hasName;
            }

            public boolean hasNum() {
                return this.hasNum;
            }

            public boolean hasPoiType() {
                return this.hasPoiType;
            }

            public boolean hasUid() {
                return this.hasUid;
            }

            public final End clear() {
                clearCode();
                clearName();
                clearNum();
                clearUid();
                clearAddr();
                clearGeo();
                clearExt();
                clearPoiType();
                clearIndoorFloor();
                clearIndoorParentUid();
                clearDist();
                clearDirection();
                clearDescribe();
                clearImageUrl();
                clearHistoryAddress();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasCode()) {
                    iM108293J = CodedOutputStreamMicro.m108324t(1, getCode());
                } else {
                    iM108293J = 0;
                }
                if (hasName()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getName());
                }
                if (hasNum()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(3, getNum());
                }
                if (hasUid()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(4, getUid());
                }
                if (hasAddr()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(5, getAddr());
                }
                if (hasGeo()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(6, getGeo());
                }
                if (hasExt()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(7, getExt());
                }
                if (hasPoiType()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(8, getPoiType());
                }
                if (hasIndoorFloor()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(9, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(10, getIndoorParentUid());
                }
                if (hasDist()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(11, getDist());
                }
                if (hasDirection()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(12, getDirection());
                }
                if (hasDescribe()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(13, getDescribe());
                }
                if (hasImageUrl()) {
                    iM108293J += CodedOutputStreamMicro.m108310f(14, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(15, getHistoryAddress());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.m108373r0(1, getCode());
                }
                if (hasName()) {
                    codedOutputStreamMicro.m108344N0(2, getName());
                }
                if (hasNum()) {
                    codedOutputStreamMicro.m108373r0(3, getNum());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.m108344N0(4, getUid());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.m108344N0(5, getAddr());
                }
                if (hasGeo()) {
                    codedOutputStreamMicro.m108344N0(6, getGeo());
                }
                if (hasExt()) {
                    codedOutputStreamMicro.m108344N0(7, getExt());
                }
                if (hasPoiType()) {
                    codedOutputStreamMicro.m108373r0(8, getPoiType());
                }
                if (hasIndoorFloor()) {
                    codedOutputStreamMicro.m108344N0(9, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    codedOutputStreamMicro.m108344N0(10, getIndoorParentUid());
                }
                if (hasDist()) {
                    codedOutputStreamMicro.m108373r0(11, getDist());
                }
                if (hasDirection()) {
                    codedOutputStreamMicro.m108373r0(12, getDirection());
                }
                if (hasDescribe()) {
                    codedOutputStreamMicro.m108344N0(13, getDescribe());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.m108359d0(14, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    codedOutputStreamMicro.m108344N0(15, getHistoryAddress());
                }
            }
        }

        public static final class MultiWaypoints extends AbstractC32311c {
            public static final int WAY_POINTS_FIELD_NUMBER = 1;
            private List<WayPoints> wayPoints_ = Collections.EMPTY_LIST;
            private int cachedSize = -1;

            public static final class WayPoints extends AbstractC32311c {
                public static final int ADDR_FIELD_NUMBER = 5;
                public static final int CODE_FIELD_NUMBER = 1;
                public static final int GEO_FIELD_NUMBER = 6;
                public static final int NAME_FIELD_NUMBER = 2;
                public static final int NUM_FIELD_NUMBER = 3;
                public static final int UID_FIELD_NUMBER = 4;
                private boolean hasAddr;
                private boolean hasCode;
                private boolean hasGeo;
                private boolean hasName;
                private boolean hasNum;
                private boolean hasUid;
                private int code_ = 0;
                private String name_ = "";
                private int num_ = 0;
                private String uid_ = "";
                private String addr_ = "";
                private String geo_ = "";
                private int cachedSize = -1;

                public static WayPoints parseFrom(C32310b c32310b) throws IOException {
                    return new WayPoints().mergeFrom(c32310b);
                }

                public WayPoints clearAddr() {
                    this.hasAddr = false;
                    this.addr_ = "";
                    return this;
                }

                public WayPoints clearCode() {
                    this.hasCode = false;
                    this.code_ = 0;
                    return this;
                }

                public WayPoints clearGeo() {
                    this.hasGeo = false;
                    this.geo_ = "";
                    return this;
                }

                public WayPoints clearName() {
                    this.hasName = false;
                    this.name_ = "";
                    return this;
                }

                public WayPoints clearNum() {
                    this.hasNum = false;
                    this.num_ = 0;
                    return this;
                }

                public WayPoints clearUid() {
                    this.hasUid = false;
                    this.uid_ = "";
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                @Override // cx.AbstractC32311c
                public WayPoints mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setCode(c32310b.m131722s());
                        } else if (iM131698H == 18) {
                            setName(c32310b.m131697G());
                        } else if (iM131698H == 24) {
                            setNum(c32310b.m131722s());
                        } else if (iM131698H == 34) {
                            setUid(c32310b.m131697G());
                        } else if (iM131698H == 42) {
                            setAddr(c32310b.m131697G());
                        } else if (iM131698H == 50) {
                            setGeo(c32310b.m131697G());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public WayPoints setAddr(String str) {
                    this.hasAddr = true;
                    this.addr_ = str;
                    return this;
                }

                public WayPoints setCode(int i11) {
                    this.hasCode = true;
                    this.code_ = i11;
                    return this;
                }

                public WayPoints setGeo(String str) {
                    this.hasGeo = true;
                    this.geo_ = str;
                    return this;
                }

                public WayPoints setName(String str) {
                    this.hasName = true;
                    this.name_ = str;
                    return this;
                }

                public WayPoints setNum(int i11) {
                    this.hasNum = true;
                    this.num_ = i11;
                    return this;
                }

                public WayPoints setUid(String str) {
                    this.hasUid = true;
                    this.uid_ = str;
                    return this;
                }

                public static WayPoints parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (WayPoints) new WayPoints().mergeFrom(bArr);
                }

                public String getAddr() {
                    return this.addr_;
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

                public String getName() {
                    return this.name_;
                }

                public int getNum() {
                    return this.num_;
                }

                public String getUid() {
                    return this.uid_;
                }

                public boolean hasAddr() {
                    return this.hasAddr;
                }

                public boolean hasCode() {
                    return this.hasCode;
                }

                public boolean hasGeo() {
                    return this.hasGeo;
                }

                public boolean hasName() {
                    return this.hasName;
                }

                public boolean hasNum() {
                    return this.hasNum;
                }

                public boolean hasUid() {
                    return this.hasUid;
                }

                public final WayPoints clear() {
                    clearCode();
                    clearName();
                    clearNum();
                    clearUid();
                    clearAddr();
                    clearGeo();
                    this.cachedSize = -1;
                    return this;
                }

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108293J;
                    if (hasCode()) {
                        iM108293J = CodedOutputStreamMicro.m108324t(1, getCode());
                    } else {
                        iM108293J = 0;
                    }
                    if (hasName()) {
                        iM108293J += CodedOutputStreamMicro.m108293J(2, getName());
                    }
                    if (hasNum()) {
                        iM108293J += CodedOutputStreamMicro.m108324t(3, getNum());
                    }
                    if (hasUid()) {
                        iM108293J += CodedOutputStreamMicro.m108293J(4, getUid());
                    }
                    if (hasAddr()) {
                        iM108293J += CodedOutputStreamMicro.m108293J(5, getAddr());
                    }
                    if (hasGeo()) {
                        iM108293J += CodedOutputStreamMicro.m108293J(6, getGeo());
                    }
                    this.cachedSize = iM108293J;
                    return iM108293J;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCode()) {
                        codedOutputStreamMicro.m108373r0(1, getCode());
                    }
                    if (hasName()) {
                        codedOutputStreamMicro.m108344N0(2, getName());
                    }
                    if (hasNum()) {
                        codedOutputStreamMicro.m108373r0(3, getNum());
                    }
                    if (hasUid()) {
                        codedOutputStreamMicro.m108344N0(4, getUid());
                    }
                    if (hasAddr()) {
                        codedOutputStreamMicro.m108344N0(5, getAddr());
                    }
                    if (hasGeo()) {
                        codedOutputStreamMicro.m108344N0(6, getGeo());
                    }
                }
            }

            public static MultiWaypoints parseFrom(C32310b c32310b) throws IOException {
                return new MultiWaypoints().mergeFrom(c32310b);
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public MultiWaypoints mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        WayPoints wayPoints = new WayPoints();
                        c32310b.m131724u(wayPoints);
                        addWayPoints(wayPoints);
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public static MultiWaypoints parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (MultiWaypoints) new MultiWaypoints().mergeFrom(bArr);
            }

            public MultiWaypoints addWayPoints(WayPoints wayPoints) {
                if (wayPoints == null) {
                    return this;
                }
                if (this.wayPoints_.isEmpty()) {
                    this.wayPoints_ = new ArrayList();
                }
                this.wayPoints_.add(wayPoints);
                return this;
            }

            public MultiWaypoints clearWayPoints() {
                this.wayPoints_ = Collections.EMPTY_LIST;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public WayPoints getWayPoints(int i11) {
                return this.wayPoints_.get(i11);
            }

            public int getWayPointsCount() {
                return this.wayPoints_.size();
            }

            public List<WayPoints> getWayPointsList() {
                return this.wayPoints_;
            }

            public MultiWaypoints setWayPoints(int i11, WayPoints wayPoints) {
                if (wayPoints == null) {
                    return this;
                }
                this.wayPoints_.set(i11, wayPoints);
                return this;
            }

            public final MultiWaypoints clear() {
                clearWayPoints();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                Iterator<WayPoints> it = getWayPointsList().iterator();
                int iM108328x = 0;
                while (it.hasNext()) {
                    iM108328x += CodedOutputStreamMicro.m108328x(1, it.next());
                }
                this.cachedSize = iM108328x;
                return iM108328x;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<WayPoints> it = getWayPointsList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108377v0(1, it.next());
                }
            }
        }

        public static final class Start extends AbstractC32311c {
            public static final int ADDR_FIELD_NUMBER = 5;
            public static final int CODE_FIELD_NUMBER = 1;
            public static final int DESCRIBE_FIELD_NUMBER = 9;
            public static final int GEO_FIELD_NUMBER = 6;
            public static final int HISTORY_ADDRESS_FIELD_NUMBER = 11;
            public static final int IMAGE_URL_FIELD_NUMBER = 10;
            public static final int INDOOR_FLOOR_FIELD_NUMBER = 7;
            public static final int INDOOR_PARENT_UID_FIELD_NUMBER = 8;
            public static final int NAME_FIELD_NUMBER = 2;
            public static final int NUM_FIELD_NUMBER = 3;
            public static final int UID_FIELD_NUMBER = 4;
            private boolean hasAddr;
            private boolean hasCode;
            private boolean hasDescribe;
            private boolean hasGeo;
            private boolean hasHistoryAddress;
            private boolean hasImageUrl;
            private boolean hasIndoorFloor;
            private boolean hasIndoorParentUid;
            private boolean hasName;
            private boolean hasNum;
            private boolean hasUid;
            private int code_ = 0;
            private String name_ = "";
            private int num_ = 0;
            private String uid_ = "";
            private String addr_ = "";
            private String geo_ = "";
            private String indoorFloor_ = "";
            private String indoorParentUid_ = "";
            private String describe_ = "";
            private C32309a imageUrl_ = C32309a.f124847c;
            private String historyAddress_ = "";
            private int cachedSize = -1;

            public static Start parseFrom(C32310b c32310b) throws IOException {
                return new Start().mergeFrom(c32310b);
            }

            public Start clearAddr() {
                this.hasAddr = false;
                this.addr_ = "";
                return this;
            }

            public Start clearCode() {
                this.hasCode = false;
                this.code_ = 0;
                return this;
            }

            public Start clearDescribe() {
                this.hasDescribe = false;
                this.describe_ = "";
                return this;
            }

            public Start clearGeo() {
                this.hasGeo = false;
                this.geo_ = "";
                return this;
            }

            public Start clearHistoryAddress() {
                this.hasHistoryAddress = false;
                this.historyAddress_ = "";
                return this;
            }

            public Start clearImageUrl() {
                this.hasImageUrl = false;
                this.imageUrl_ = C32309a.f124847c;
                return this;
            }

            public Start clearIndoorFloor() {
                this.hasIndoorFloor = false;
                this.indoorFloor_ = "";
                return this;
            }

            public Start clearIndoorParentUid() {
                this.hasIndoorParentUid = false;
                this.indoorParentUid_ = "";
                return this;
            }

            public Start clearName() {
                this.hasName = false;
                this.name_ = "";
                return this;
            }

            public Start clearNum() {
                this.hasNum = false;
                this.num_ = 0;
                return this;
            }

            public Start clearUid() {
                this.hasUid = false;
                this.uid_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public Start mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    switch (iM131698H) {
                        case 0:
                            break;
                        case 8:
                            setCode(c32310b.m131722s());
                            break;
                        case 18:
                            setName(c32310b.m131697G());
                            break;
                        case 24:
                            setNum(c32310b.m131722s());
                            break;
                        case 34:
                            setUid(c32310b.m131697G());
                            break;
                        case 42:
                            setAddr(c32310b.m131697G());
                            break;
                        case 50:
                            setGeo(c32310b.m131697G());
                            break;
                        case 58:
                            setIndoorFloor(c32310b.m131697G());
                            break;
                        case 66:
                            setIndoorParentUid(c32310b.m131697G());
                            break;
                        case 74:
                            setDescribe(c32310b.m131697G());
                            break;
                        case 82:
                            setImageUrl(c32310b.m131715l());
                            break;
                        case 90:
                            setHistoryAddress(c32310b.m131697G());
                            break;
                        default:
                            if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            } else {
                                break;
                            }
                    }
                }
                return this;
            }

            public Start setAddr(String str) {
                this.hasAddr = true;
                this.addr_ = str;
                return this;
            }

            public Start setCode(int i11) {
                this.hasCode = true;
                this.code_ = i11;
                return this;
            }

            public Start setDescribe(String str) {
                this.hasDescribe = true;
                this.describe_ = str;
                return this;
            }

            public Start setGeo(String str) {
                this.hasGeo = true;
                this.geo_ = str;
                return this;
            }

            public Start setHistoryAddress(String str) {
                this.hasHistoryAddress = true;
                this.historyAddress_ = str;
                return this;
            }

            public Start setImageUrl(C32309a c32309a) {
                this.hasImageUrl = true;
                this.imageUrl_ = c32309a;
                return this;
            }

            public Start setIndoorFloor(String str) {
                this.hasIndoorFloor = true;
                this.indoorFloor_ = str;
                return this;
            }

            public Start setIndoorParentUid(String str) {
                this.hasIndoorParentUid = true;
                this.indoorParentUid_ = str;
                return this;
            }

            public Start setName(String str) {
                this.hasName = true;
                this.name_ = str;
                return this;
            }

            public Start setNum(int i11) {
                this.hasNum = true;
                this.num_ = i11;
                return this;
            }

            public Start setUid(String str) {
                this.hasUid = true;
                this.uid_ = str;
                return this;
            }

            public static Start parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Start) new Start().mergeFrom(bArr);
            }

            public String getAddr() {
                return this.addr_;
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

            public String getDescribe() {
                return this.describe_;
            }

            public String getGeo() {
                return this.geo_;
            }

            public String getHistoryAddress() {
                return this.historyAddress_;
            }

            public C32309a getImageUrl() {
                return this.imageUrl_;
            }

            public String getIndoorFloor() {
                return this.indoorFloor_;
            }

            public String getIndoorParentUid() {
                return this.indoorParentUid_;
            }

            public String getName() {
                return this.name_;
            }

            public int getNum() {
                return this.num_;
            }

            public String getUid() {
                return this.uid_;
            }

            public boolean hasAddr() {
                return this.hasAddr;
            }

            public boolean hasCode() {
                return this.hasCode;
            }

            public boolean hasDescribe() {
                return this.hasDescribe;
            }

            public boolean hasGeo() {
                return this.hasGeo;
            }

            public boolean hasHistoryAddress() {
                return this.hasHistoryAddress;
            }

            public boolean hasImageUrl() {
                return this.hasImageUrl;
            }

            public boolean hasIndoorFloor() {
                return this.hasIndoorFloor;
            }

            public boolean hasIndoorParentUid() {
                return this.hasIndoorParentUid;
            }

            public boolean hasName() {
                return this.hasName;
            }

            public boolean hasNum() {
                return this.hasNum;
            }

            public boolean hasUid() {
                return this.hasUid;
            }

            public final Start clear() {
                clearCode();
                clearName();
                clearNum();
                clearUid();
                clearAddr();
                clearGeo();
                clearIndoorFloor();
                clearIndoorParentUid();
                clearDescribe();
                clearImageUrl();
                clearHistoryAddress();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasCode()) {
                    iM108293J = CodedOutputStreamMicro.m108324t(1, getCode());
                } else {
                    iM108293J = 0;
                }
                if (hasName()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getName());
                }
                if (hasNum()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(3, getNum());
                }
                if (hasUid()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(4, getUid());
                }
                if (hasAddr()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(5, getAddr());
                }
                if (hasGeo()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(6, getGeo());
                }
                if (hasIndoorFloor()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(7, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(8, getIndoorParentUid());
                }
                if (hasDescribe()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(9, getDescribe());
                }
                if (hasImageUrl()) {
                    iM108293J += CodedOutputStreamMicro.m108310f(10, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(11, getHistoryAddress());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.m108373r0(1, getCode());
                }
                if (hasName()) {
                    codedOutputStreamMicro.m108344N0(2, getName());
                }
                if (hasNum()) {
                    codedOutputStreamMicro.m108373r0(3, getNum());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.m108344N0(4, getUid());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.m108344N0(5, getAddr());
                }
                if (hasGeo()) {
                    codedOutputStreamMicro.m108344N0(6, getGeo());
                }
                if (hasIndoorFloor()) {
                    codedOutputStreamMicro.m108344N0(7, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    codedOutputStreamMicro.m108344N0(8, getIndoorParentUid());
                }
                if (hasDescribe()) {
                    codedOutputStreamMicro.m108344N0(9, getDescribe());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.m108359d0(10, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    codedOutputStreamMicro.m108344N0(11, getHistoryAddress());
                }
            }
        }

        public static final class WayPoints extends AbstractC32311c {
            public static final int ADDR_FIELD_NUMBER = 5;
            public static final int CODE_FIELD_NUMBER = 1;
            public static final int DESCRIBE_FIELD_NUMBER = 11;
            public static final int DIRECTION_FIELD_NUMBER = 10;
            public static final int DIST_FIELD_NUMBER = 9;
            public static final int GEO_FIELD_NUMBER = 6;
            public static final int HISTORY_ADDRESS_FIELD_NUMBER = 13;
            public static final int IMAGE_URL_FIELD_NUMBER = 12;
            public static final int INDOOR_FLOOR_FIELD_NUMBER = 7;
            public static final int INDOOR_PARENT_UID_FIELD_NUMBER = 8;
            public static final int NAME_FIELD_NUMBER = 2;
            public static final int NUM_FIELD_NUMBER = 3;
            public static final int UID_FIELD_NUMBER = 4;
            private boolean hasAddr;
            private boolean hasCode;
            private boolean hasDescribe;
            private boolean hasDirection;
            private boolean hasDist;
            private boolean hasGeo;
            private boolean hasHistoryAddress;
            private boolean hasImageUrl;
            private boolean hasIndoorFloor;
            private boolean hasIndoorParentUid;
            private boolean hasName;
            private boolean hasNum;
            private boolean hasUid;
            private int code_ = 0;
            private String name_ = "";
            private int num_ = 0;
            private String uid_ = "";
            private String addr_ = "";
            private String geo_ = "";
            private String indoorFloor_ = "";
            private String indoorParentUid_ = "";
            private int dist_ = 0;
            private int direction_ = 0;
            private String describe_ = "";
            private C32309a imageUrl_ = C32309a.f124847c;
            private String historyAddress_ = "";
            private int cachedSize = -1;

            public static WayPoints parseFrom(C32310b c32310b) throws IOException {
                return new WayPoints().mergeFrom(c32310b);
            }

            public WayPoints clearAddr() {
                this.hasAddr = false;
                this.addr_ = "";
                return this;
            }

            public WayPoints clearCode() {
                this.hasCode = false;
                this.code_ = 0;
                return this;
            }

            public WayPoints clearDescribe() {
                this.hasDescribe = false;
                this.describe_ = "";
                return this;
            }

            public WayPoints clearDirection() {
                this.hasDirection = false;
                this.direction_ = 0;
                return this;
            }

            public WayPoints clearDist() {
                this.hasDist = false;
                this.dist_ = 0;
                return this;
            }

            public WayPoints clearGeo() {
                this.hasGeo = false;
                this.geo_ = "";
                return this;
            }

            public WayPoints clearHistoryAddress() {
                this.hasHistoryAddress = false;
                this.historyAddress_ = "";
                return this;
            }

            public WayPoints clearImageUrl() {
                this.hasImageUrl = false;
                this.imageUrl_ = C32309a.f124847c;
                return this;
            }

            public WayPoints clearIndoorFloor() {
                this.hasIndoorFloor = false;
                this.indoorFloor_ = "";
                return this;
            }

            public WayPoints clearIndoorParentUid() {
                this.hasIndoorParentUid = false;
                this.indoorParentUid_ = "";
                return this;
            }

            public WayPoints clearName() {
                this.hasName = false;
                this.name_ = "";
                return this;
            }

            public WayPoints clearNum() {
                this.hasNum = false;
                this.num_ = 0;
                return this;
            }

            public WayPoints clearUid() {
                this.hasUid = false;
                this.uid_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public WayPoints mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    switch (iM131698H) {
                        case 0:
                            break;
                        case 8:
                            setCode(c32310b.m131722s());
                            break;
                        case 18:
                            setName(c32310b.m131697G());
                            break;
                        case 24:
                            setNum(c32310b.m131722s());
                            break;
                        case 34:
                            setUid(c32310b.m131697G());
                            break;
                        case 42:
                            setAddr(c32310b.m131697G());
                            break;
                        case 50:
                            setGeo(c32310b.m131697G());
                            break;
                        case 58:
                            setIndoorFloor(c32310b.m131697G());
                            break;
                        case 66:
                            setIndoorParentUid(c32310b.m131697G());
                            break;
                        case 72:
                            setDist(c32310b.m131722s());
                            break;
                        case 80:
                            setDirection(c32310b.m131722s());
                            break;
                        case 90:
                            setDescribe(c32310b.m131697G());
                            break;
                        case 98:
                            setImageUrl(c32310b.m131715l());
                            break;
                        case 106:
                            setHistoryAddress(c32310b.m131697G());
                            break;
                        default:
                            if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            } else {
                                break;
                            }
                    }
                }
                return this;
            }

            public WayPoints setAddr(String str) {
                this.hasAddr = true;
                this.addr_ = str;
                return this;
            }

            public WayPoints setCode(int i11) {
                this.hasCode = true;
                this.code_ = i11;
                return this;
            }

            public WayPoints setDescribe(String str) {
                this.hasDescribe = true;
                this.describe_ = str;
                return this;
            }

            public WayPoints setDirection(int i11) {
                this.hasDirection = true;
                this.direction_ = i11;
                return this;
            }

            public WayPoints setDist(int i11) {
                this.hasDist = true;
                this.dist_ = i11;
                return this;
            }

            public WayPoints setGeo(String str) {
                this.hasGeo = true;
                this.geo_ = str;
                return this;
            }

            public WayPoints setHistoryAddress(String str) {
                this.hasHistoryAddress = true;
                this.historyAddress_ = str;
                return this;
            }

            public WayPoints setImageUrl(C32309a c32309a) {
                this.hasImageUrl = true;
                this.imageUrl_ = c32309a;
                return this;
            }

            public WayPoints setIndoorFloor(String str) {
                this.hasIndoorFloor = true;
                this.indoorFloor_ = str;
                return this;
            }

            public WayPoints setIndoorParentUid(String str) {
                this.hasIndoorParentUid = true;
                this.indoorParentUid_ = str;
                return this;
            }

            public WayPoints setName(String str) {
                this.hasName = true;
                this.name_ = str;
                return this;
            }

            public WayPoints setNum(int i11) {
                this.hasNum = true;
                this.num_ = i11;
                return this;
            }

            public WayPoints setUid(String str) {
                this.hasUid = true;
                this.uid_ = str;
                return this;
            }

            public static WayPoints parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (WayPoints) new WayPoints().mergeFrom(bArr);
            }

            public String getAddr() {
                return this.addr_;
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

            public String getDescribe() {
                return this.describe_;
            }

            public int getDirection() {
                return this.direction_;
            }

            public int getDist() {
                return this.dist_;
            }

            public String getGeo() {
                return this.geo_;
            }

            public String getHistoryAddress() {
                return this.historyAddress_;
            }

            public C32309a getImageUrl() {
                return this.imageUrl_;
            }

            public String getIndoorFloor() {
                return this.indoorFloor_;
            }

            public String getIndoorParentUid() {
                return this.indoorParentUid_;
            }

            public String getName() {
                return this.name_;
            }

            public int getNum() {
                return this.num_;
            }

            public String getUid() {
                return this.uid_;
            }

            public boolean hasAddr() {
                return this.hasAddr;
            }

            public boolean hasCode() {
                return this.hasCode;
            }

            public boolean hasDescribe() {
                return this.hasDescribe;
            }

            public boolean hasDirection() {
                return this.hasDirection;
            }

            public boolean hasDist() {
                return this.hasDist;
            }

            public boolean hasGeo() {
                return this.hasGeo;
            }

            public boolean hasHistoryAddress() {
                return this.hasHistoryAddress;
            }

            public boolean hasImageUrl() {
                return this.hasImageUrl;
            }

            public boolean hasIndoorFloor() {
                return this.hasIndoorFloor;
            }

            public boolean hasIndoorParentUid() {
                return this.hasIndoorParentUid;
            }

            public boolean hasName() {
                return this.hasName;
            }

            public boolean hasNum() {
                return this.hasNum;
            }

            public boolean hasUid() {
                return this.hasUid;
            }

            public final WayPoints clear() {
                clearCode();
                clearName();
                clearNum();
                clearUid();
                clearAddr();
                clearGeo();
                clearIndoorFloor();
                clearIndoorParentUid();
                clearDist();
                clearDirection();
                clearDescribe();
                clearImageUrl();
                clearHistoryAddress();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasCode()) {
                    iM108293J = CodedOutputStreamMicro.m108324t(1, getCode());
                } else {
                    iM108293J = 0;
                }
                if (hasName()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getName());
                }
                if (hasNum()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(3, getNum());
                }
                if (hasUid()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(4, getUid());
                }
                if (hasAddr()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(5, getAddr());
                }
                if (hasGeo()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(6, getGeo());
                }
                if (hasIndoorFloor()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(7, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(8, getIndoorParentUid());
                }
                if (hasDist()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(9, getDist());
                }
                if (hasDirection()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(10, getDirection());
                }
                if (hasDescribe()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(11, getDescribe());
                }
                if (hasImageUrl()) {
                    iM108293J += CodedOutputStreamMicro.m108310f(12, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(13, getHistoryAddress());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.m108373r0(1, getCode());
                }
                if (hasName()) {
                    codedOutputStreamMicro.m108344N0(2, getName());
                }
                if (hasNum()) {
                    codedOutputStreamMicro.m108373r0(3, getNum());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.m108344N0(4, getUid());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.m108344N0(5, getAddr());
                }
                if (hasGeo()) {
                    codedOutputStreamMicro.m108344N0(6, getGeo());
                }
                if (hasIndoorFloor()) {
                    codedOutputStreamMicro.m108344N0(7, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    codedOutputStreamMicro.m108344N0(8, getIndoorParentUid());
                }
                if (hasDist()) {
                    codedOutputStreamMicro.m108373r0(9, getDist());
                }
                if (hasDirection()) {
                    codedOutputStreamMicro.m108373r0(10, getDirection());
                }
                if (hasDescribe()) {
                    codedOutputStreamMicro.m108344N0(11, getDescribe());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.m108359d0(12, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    codedOutputStreamMicro.m108344N0(13, getHistoryAddress());
                }
            }
        }

        public static Content parseFrom(C32310b c32310b) throws IOException {
            return new Content().mergeFrom(c32310b);
        }

        public final boolean isInitialized() {
            return true;
        }

        @Override // cx.AbstractC32311c
        public Content mergeFrom(C32310b c32310b) throws IOException {
            while (true) {
                int iM131698H = c32310b.m131698H();
                if (iM131698H == 0) {
                    break;
                }
                if (iM131698H == 10) {
                    Start start = new Start();
                    c32310b.m131724u(start);
                    addStart(start);
                } else if (iM131698H == 18) {
                    End end = new End();
                    c32310b.m131724u(end);
                    addEnd(end);
                } else if (iM131698H == 26) {
                    WayPoints wayPoints = new WayPoints();
                    c32310b.m131724u(wayPoints);
                    addWayPoints(wayPoints);
                } else if (iM131698H == 34) {
                    MultiWaypoints multiWaypoints = new MultiWaypoints();
                    c32310b.m131724u(multiWaypoints);
                    addMultiWaypoints(multiWaypoints);
                } else if (!parseUnknownField(c32310b, iM131698H)) {
                    break;
                }
            }
            return this;
        }

        public static Content parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (Content) new Content().mergeFrom(bArr);
        }

        public Content addEnd(End end) {
            if (end == null) {
                return this;
            }
            if (this.end_.isEmpty()) {
                this.end_ = new ArrayList();
            }
            this.end_.add(end);
            return this;
        }

        public Content addMultiWaypoints(MultiWaypoints multiWaypoints) {
            if (multiWaypoints == null) {
                return this;
            }
            if (this.multiWaypoints_.isEmpty()) {
                this.multiWaypoints_ = new ArrayList();
            }
            this.multiWaypoints_.add(multiWaypoints);
            return this;
        }

        public Content addStart(Start start) {
            if (start == null) {
                return this;
            }
            if (this.start_.isEmpty()) {
                this.start_ = new ArrayList();
            }
            this.start_.add(start);
            return this;
        }

        public Content addWayPoints(WayPoints wayPoints) {
            if (wayPoints == null) {
                return this;
            }
            if (this.wayPoints_.isEmpty()) {
                this.wayPoints_ = new ArrayList();
            }
            this.wayPoints_.add(wayPoints);
            return this;
        }

        public Content clearEnd() {
            this.end_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearMultiWaypoints() {
            this.multiWaypoints_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearStart() {
            this.start_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearWayPoints() {
            this.wayPoints_ = Collections.EMPTY_LIST;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public End getEnd(int i11) {
            return this.end_.get(i11);
        }

        public int getEndCount() {
            return this.end_.size();
        }

        public List<End> getEndList() {
            return this.end_;
        }

        public MultiWaypoints getMultiWaypoints(int i11) {
            return this.multiWaypoints_.get(i11);
        }

        public int getMultiWaypointsCount() {
            return this.multiWaypoints_.size();
        }

        public List<MultiWaypoints> getMultiWaypointsList() {
            return this.multiWaypoints_;
        }

        public Start getStart(int i11) {
            return this.start_.get(i11);
        }

        public int getStartCount() {
            return this.start_.size();
        }

        public List<Start> getStartList() {
            return this.start_;
        }

        public WayPoints getWayPoints(int i11) {
            return this.wayPoints_.get(i11);
        }

        public int getWayPointsCount() {
            return this.wayPoints_.size();
        }

        public List<WayPoints> getWayPointsList() {
            return this.wayPoints_;
        }

        public Content setEnd(int i11, End end) {
            if (end == null) {
                return this;
            }
            this.end_.set(i11, end);
            return this;
        }

        public Content setMultiWaypoints(int i11, MultiWaypoints multiWaypoints) {
            if (multiWaypoints == null) {
                return this;
            }
            this.multiWaypoints_.set(i11, multiWaypoints);
            return this;
        }

        public Content setStart(int i11, Start start) {
            if (start == null) {
                return this;
            }
            this.start_.set(i11, start);
            return this;
        }

        public Content setWayPoints(int i11, WayPoints wayPoints) {
            if (wayPoints == null) {
                return this;
            }
            this.wayPoints_.set(i11, wayPoints);
            return this;
        }

        public Content() {
            List list = Collections.EMPTY_LIST;
            this.start_ = list;
            this.end_ = list;
            this.wayPoints_ = list;
            this.multiWaypoints_ = list;
            this.cachedSize = -1;
        }

        public final Content clear() {
            clearStart();
            clearEnd();
            clearWayPoints();
            clearMultiWaypoints();
            this.cachedSize = -1;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            Iterator<Start> it = getStartList().iterator();
            int iM108328x = 0;
            while (it.hasNext()) {
                iM108328x += CodedOutputStreamMicro.m108328x(1, it.next());
            }
            Iterator<End> it2 = getEndList().iterator();
            while (it2.hasNext()) {
                iM108328x += CodedOutputStreamMicro.m108328x(2, it2.next());
            }
            Iterator<WayPoints> it3 = getWayPointsList().iterator();
            while (it3.hasNext()) {
                iM108328x += CodedOutputStreamMicro.m108328x(3, it3.next());
            }
            Iterator<MultiWaypoints> it4 = getMultiWaypointsList().iterator();
            while (it4.hasNext()) {
                iM108328x += CodedOutputStreamMicro.m108328x(4, it4.next());
            }
            this.cachedSize = iM108328x;
            return iM108328x;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            Iterator<Start> it = getStartList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.m108377v0(1, it.next());
            }
            Iterator<End> it2 = getEndList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.m108377v0(2, it2.next());
            }
            Iterator<WayPoints> it3 = getWayPointsList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.m108377v0(3, it3.next());
            }
            Iterator<MultiWaypoints> it4 = getMultiWaypointsList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.m108377v0(4, it4.next());
            }
        }
    }

    public static final class ImageShow extends AbstractC32311c {
        public static final int IMAGE_EXT_FIELD_NUMBER = 1;
        public static final int RES_BOUND_FIELD_NUMBER = 2;
        private boolean hasImageExt;
        private boolean hasResBound;
        private C32309a imageExt_ = C32309a.f124847c;
        private String resBound_ = "";
        private int cachedSize = -1;

        public static ImageShow parseFrom(C32310b c32310b) throws IOException {
            return new ImageShow().mergeFrom(c32310b);
        }

        public ImageShow clearImageExt() {
            this.hasImageExt = false;
            this.imageExt_ = C32309a.f124847c;
            return this;
        }

        public ImageShow clearResBound() {
            this.hasResBound = false;
            this.resBound_ = "";
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        @Override // cx.AbstractC32311c
        public ImageShow mergeFrom(C32310b c32310b) throws IOException {
            while (true) {
                int iM131698H = c32310b.m131698H();
                if (iM131698H == 0) {
                    break;
                }
                if (iM131698H == 10) {
                    setImageExt(c32310b.m131715l());
                } else if (iM131698H == 18) {
                    setResBound(c32310b.m131697G());
                } else if (!parseUnknownField(c32310b, iM131698H)) {
                    break;
                }
            }
            return this;
        }

        public ImageShow setImageExt(C32309a c32309a) {
            this.hasImageExt = true;
            this.imageExt_ = c32309a;
            return this;
        }

        public ImageShow setResBound(String str) {
            this.hasResBound = true;
            this.resBound_ = str;
            return this;
        }

        public static ImageShow parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (ImageShow) new ImageShow().mergeFrom(bArr);
        }

        @Override // cx.AbstractC32311c
        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public C32309a getImageExt() {
            return this.imageExt_;
        }

        public String getResBound() {
            return this.resBound_;
        }

        public boolean hasImageExt() {
            return this.hasImageExt;
        }

        public boolean hasResBound() {
            return this.hasResBound;
        }

        public final ImageShow clear() {
            clearImageExt();
            clearResBound();
            this.cachedSize = -1;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            int iM108293J;
            if (hasImageExt()) {
                iM108293J = CodedOutputStreamMicro.m108310f(1, getImageExt());
            } else {
                iM108293J = 0;
            }
            if (hasResBound()) {
                iM108293J += CodedOutputStreamMicro.m108293J(2, getResBound());
            }
            this.cachedSize = iM108293J;
            return iM108293J;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasImageExt()) {
                codedOutputStreamMicro.m108359d0(1, getImageExt());
            }
            if (hasResBound()) {
                codedOutputStreamMicro.m108344N0(2, getResBound());
            }
        }
    }

    public static final class Option extends AbstractC32311c {
        public static final int CITY_LIST_FIELD_NUMBER = 1;
        public static final int END_CITY_FIELD_NUMBER = 8;
        public static final int E_WD_FIELD_NUMBER = 5;
        public static final int IF_NAV_FIELD_NUMBER = 6;
        public static final int PRIO_FLAG_FIELD_NUMBER = 2;
        public static final int START_CITY_FIELD_NUMBER = 7;
        public static final int S_WD_FIELD_NUMBER = 4;
        public static final int WP_WD_FIELD_NUMBER = 3;
        private int cachedSize;
        private List<String> cityList_;
        private List<String> eWd_;
        private List<EndCity> endCity_;
        private boolean hasIfNav;
        private boolean hasSWd;
        private boolean hasStartCity;
        private boolean ifNav_;
        private List<String> prioFlag_;
        private String sWd_;
        private StartCity startCity_;
        private List<String> wpWd_;

        public static final class EndCity extends AbstractC32311c {
            public static final int CNAME_FIELD_NUMBER = 2;
            public static final int CODE_FIELD_NUMBER = 1;
            private boolean hasCname;
            private boolean hasCode;
            private int code_ = 0;
            private String cname_ = "";
            private int cachedSize = -1;

            public static EndCity parseFrom(C32310b c32310b) throws IOException {
                return new EndCity().mergeFrom(c32310b);
            }

            public EndCity clearCname() {
                this.hasCname = false;
                this.cname_ = "";
                return this;
            }

            public EndCity clearCode() {
                this.hasCode = false;
                this.code_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public EndCity mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 8) {
                        setCode(c32310b.m131722s());
                    } else if (iM131698H == 18) {
                        setCname(c32310b.m131697G());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public EndCity setCname(String str) {
                this.hasCname = true;
                this.cname_ = str;
                return this;
            }

            public EndCity setCode(int i11) {
                this.hasCode = true;
                this.code_ = i11;
                return this;
            }

            public static EndCity parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (EndCity) new EndCity().mergeFrom(bArr);
            }

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getCname() {
                return this.cname_;
            }

            public int getCode() {
                return this.code_;
            }

            public boolean hasCname() {
                return this.hasCname;
            }

            public boolean hasCode() {
                return this.hasCode;
            }

            public final EndCity clear() {
                clearCode();
                clearCname();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasCode()) {
                    iM108293J = CodedOutputStreamMicro.m108324t(1, getCode());
                } else {
                    iM108293J = 0;
                }
                if (hasCname()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getCname());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.m108373r0(1, getCode());
                }
                if (hasCname()) {
                    codedOutputStreamMicro.m108344N0(2, getCname());
                }
            }
        }

        public static final class StartCity extends AbstractC32311c {
            public static final int CNAME_FIELD_NUMBER = 2;
            public static final int CODE_FIELD_NUMBER = 1;
            private boolean hasCname;
            private boolean hasCode;
            private int code_ = 0;
            private String cname_ = "";
            private int cachedSize = -1;

            public static StartCity parseFrom(C32310b c32310b) throws IOException {
                return new StartCity().mergeFrom(c32310b);
            }

            public StartCity clearCname() {
                this.hasCname = false;
                this.cname_ = "";
                return this;
            }

            public StartCity clearCode() {
                this.hasCode = false;
                this.code_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public StartCity mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 8) {
                        setCode(c32310b.m131722s());
                    } else if (iM131698H == 18) {
                        setCname(c32310b.m131697G());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public StartCity setCname(String str) {
                this.hasCname = true;
                this.cname_ = str;
                return this;
            }

            public StartCity setCode(int i11) {
                this.hasCode = true;
                this.code_ = i11;
                return this;
            }

            public static StartCity parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (StartCity) new StartCity().mergeFrom(bArr);
            }

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getCname() {
                return this.cname_;
            }

            public int getCode() {
                return this.code_;
            }

            public boolean hasCname() {
                return this.hasCname;
            }

            public boolean hasCode() {
                return this.hasCode;
            }

            public final StartCity clear() {
                clearCode();
                clearCname();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasCode()) {
                    iM108293J = CodedOutputStreamMicro.m108324t(1, getCode());
                } else {
                    iM108293J = 0;
                }
                if (hasCname()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getCname());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.m108373r0(1, getCode());
                }
                if (hasCname()) {
                    codedOutputStreamMicro.m108344N0(2, getCname());
                }
            }
        }

        public static Option parseFrom(C32310b c32310b) throws IOException {
            return new Option().mergeFrom(c32310b);
        }

        public Option clearIfNav() {
            this.hasIfNav = false;
            this.ifNav_ = false;
            return this;
        }

        public Option clearSWd() {
            this.hasSWd = false;
            this.sWd_ = "";
            return this;
        }

        public Option clearStartCity() {
            this.hasStartCity = false;
            this.startCity_ = null;
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        @Override // cx.AbstractC32311c
        public Option mergeFrom(C32310b c32310b) throws IOException {
            while (true) {
                int iM131698H = c32310b.m131698H();
                if (iM131698H == 0) {
                    break;
                }
                if (iM131698H == 10) {
                    addCityList(c32310b.m131697G());
                } else if (iM131698H == 18) {
                    addPrioFlag(c32310b.m131697G());
                } else if (iM131698H == 26) {
                    addWpWd(c32310b.m131697G());
                } else if (iM131698H == 34) {
                    setSWd(c32310b.m131697G());
                } else if (iM131698H == 42) {
                    addEWd(c32310b.m131697G());
                } else if (iM131698H == 48) {
                    setIfNav(c32310b.m131714k());
                } else if (iM131698H == 58) {
                    StartCity startCity = new StartCity();
                    c32310b.m131724u(startCity);
                    setStartCity(startCity);
                } else if (iM131698H == 66) {
                    EndCity endCity = new EndCity();
                    c32310b.m131724u(endCity);
                    addEndCity(endCity);
                } else if (!parseUnknownField(c32310b, iM131698H)) {
                    break;
                }
            }
            return this;
        }

        public Option setIfNav(boolean z11) {
            this.hasIfNav = true;
            this.ifNav_ = z11;
            return this;
        }

        public Option setSWd(String str) {
            this.hasSWd = true;
            this.sWd_ = str;
            return this;
        }

        public static Option parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (Option) new Option().mergeFrom(bArr);
        }

        public Option addEndCity(EndCity endCity) {
            if (endCity == null) {
                return this;
            }
            if (this.endCity_.isEmpty()) {
                this.endCity_ = new ArrayList();
            }
            this.endCity_.add(endCity);
            return this;
        }

        public Option clearCityList() {
            this.cityList_ = Collections.EMPTY_LIST;
            return this;
        }

        public Option clearEWd() {
            this.eWd_ = Collections.EMPTY_LIST;
            return this;
        }

        public Option clearEndCity() {
            this.endCity_ = Collections.EMPTY_LIST;
            return this;
        }

        public Option clearPrioFlag() {
            this.prioFlag_ = Collections.EMPTY_LIST;
            return this;
        }

        public Option clearWpWd() {
            this.wpWd_ = Collections.EMPTY_LIST;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public String getCityList(int i11) {
            return this.cityList_.get(i11);
        }

        public int getCityListCount() {
            return this.cityList_.size();
        }

        public List<String> getCityListList() {
            return this.cityList_;
        }

        public String getEWd(int i11) {
            return this.eWd_.get(i11);
        }

        public int getEWdCount() {
            return this.eWd_.size();
        }

        public List<String> getEWdList() {
            return this.eWd_;
        }

        public EndCity getEndCity(int i11) {
            return this.endCity_.get(i11);
        }

        public int getEndCityCount() {
            return this.endCity_.size();
        }

        public List<EndCity> getEndCityList() {
            return this.endCity_;
        }

        public boolean getIfNav() {
            return this.ifNav_;
        }

        public String getPrioFlag(int i11) {
            return this.prioFlag_.get(i11);
        }

        public int getPrioFlagCount() {
            return this.prioFlag_.size();
        }

        public List<String> getPrioFlagList() {
            return this.prioFlag_;
        }

        public String getSWd() {
            return this.sWd_;
        }

        public StartCity getStartCity() {
            return this.startCity_;
        }

        public String getWpWd(int i11) {
            return this.wpWd_.get(i11);
        }

        public int getWpWdCount() {
            return this.wpWd_.size();
        }

        public List<String> getWpWdList() {
            return this.wpWd_;
        }

        public boolean hasIfNav() {
            return this.hasIfNav;
        }

        public boolean hasSWd() {
            return this.hasSWd;
        }

        public boolean hasStartCity() {
            return this.hasStartCity;
        }

        public Option setEndCity(int i11, EndCity endCity) {
            if (endCity == null) {
                return this;
            }
            this.endCity_.set(i11, endCity);
            return this;
        }

        public Option setStartCity(StartCity startCity) {
            if (startCity == null) {
                return clearStartCity();
            }
            this.hasStartCity = true;
            this.startCity_ = startCity;
            return this;
        }

        public Option() {
            List list = Collections.EMPTY_LIST;
            this.cityList_ = list;
            this.prioFlag_ = list;
            this.wpWd_ = list;
            this.sWd_ = "";
            this.eWd_ = list;
            this.ifNav_ = false;
            this.startCity_ = null;
            this.endCity_ = list;
            this.cachedSize = -1;
        }

        public Option addCityList(String str) {
            str.getClass();
            if (this.cityList_.isEmpty()) {
                this.cityList_ = new ArrayList();
            }
            this.cityList_.add(str);
            return this;
        }

        public Option addEWd(String str) {
            str.getClass();
            if (this.eWd_.isEmpty()) {
                this.eWd_ = new ArrayList();
            }
            this.eWd_.add(str);
            return this;
        }

        public Option addPrioFlag(String str) {
            str.getClass();
            if (this.prioFlag_.isEmpty()) {
                this.prioFlag_ = new ArrayList();
            }
            this.prioFlag_.add(str);
            return this;
        }

        public Option addWpWd(String str) {
            str.getClass();
            if (this.wpWd_.isEmpty()) {
                this.wpWd_ = new ArrayList();
            }
            this.wpWd_.add(str);
            return this;
        }

        public final Option clear() {
            clearCityList();
            clearPrioFlag();
            clearWpWd();
            clearSWd();
            clearEWd();
            clearIfNav();
            clearStartCity();
            clearEndCity();
            this.cachedSize = -1;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            Iterator<String> it = getCityListList().iterator();
            int iM108294K = 0;
            int iM108294K2 = 0;
            while (it.hasNext()) {
                iM108294K2 += CodedOutputStreamMicro.m108294K(it.next());
            }
            int size = iM108294K2 + getCityListList().size();
            Iterator<String> it2 = getPrioFlagList().iterator();
            int iM108294K3 = 0;
            while (it2.hasNext()) {
                iM108294K3 += CodedOutputStreamMicro.m108294K(it2.next());
            }
            int size2 = size + iM108294K3 + getPrioFlagList().size();
            Iterator<String> it3 = getWpWdList().iterator();
            int iM108294K4 = 0;
            while (it3.hasNext()) {
                iM108294K4 += CodedOutputStreamMicro.m108294K(it3.next());
            }
            int size3 = size2 + iM108294K4 + getWpWdList().size();
            if (hasSWd()) {
                size3 += CodedOutputStreamMicro.m108293J(4, getSWd());
            }
            Iterator<String> it4 = getEWdList().iterator();
            while (it4.hasNext()) {
                iM108294K += CodedOutputStreamMicro.m108294K(it4.next());
            }
            int size4 = size3 + iM108294K + getEWdList().size();
            if (hasIfNav()) {
                size4 += CodedOutputStreamMicro.m108306b(6, getIfNav());
            }
            if (hasStartCity()) {
                size4 += CodedOutputStreamMicro.m108328x(7, getStartCity());
            }
            Iterator<EndCity> it5 = getEndCityList().iterator();
            while (it5.hasNext()) {
                size4 += CodedOutputStreamMicro.m108328x(8, it5.next());
            }
            this.cachedSize = size4;
            return size4;
        }

        public Option setCityList(int i11, String str) {
            str.getClass();
            this.cityList_.set(i11, str);
            return this;
        }

        public Option setEWd(int i11, String str) {
            str.getClass();
            this.eWd_.set(i11, str);
            return this;
        }

        public Option setPrioFlag(int i11, String str) {
            str.getClass();
            this.prioFlag_.set(i11, str);
            return this;
        }

        public Option setWpWd(int i11, String str) {
            str.getClass();
            this.wpWd_.set(i11, str);
            return this;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            Iterator<String> it = getCityListList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.m108344N0(1, it.next());
            }
            Iterator<String> it2 = getPrioFlagList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.m108344N0(2, it2.next());
            }
            Iterator<String> it3 = getWpWdList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.m108344N0(3, it3.next());
            }
            if (hasSWd()) {
                codedOutputStreamMicro.m108344N0(4, getSWd());
            }
            Iterator<String> it4 = getEWdList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.m108344N0(5, it4.next());
            }
            if (hasIfNav()) {
                codedOutputStreamMicro.m108354Z(6, getIfNav());
            }
            if (hasStartCity()) {
                codedOutputStreamMicro.m108377v0(7, getStartCity());
            }
            Iterator<EndCity> it5 = getEndCityList().iterator();
            while (it5.hasNext()) {
                codedOutputStreamMicro.m108377v0(8, it5.next());
            }
        }
    }

    public static final class SuggestQuery extends AbstractC32311c {
        public static final int QUERY_FIELD_NUMBER = 1;
        private boolean hasQuery;
        private String query_ = "";
        private int cachedSize = -1;

        public static SuggestQuery parseFrom(C32310b c32310b) throws IOException {
            return new SuggestQuery().mergeFrom(c32310b);
        }

        public SuggestQuery clearQuery() {
            this.hasQuery = false;
            this.query_ = "";
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        @Override // cx.AbstractC32311c
        public SuggestQuery mergeFrom(C32310b c32310b) throws IOException {
            while (true) {
                int iM131698H = c32310b.m131698H();
                if (iM131698H == 0) {
                    break;
                }
                if (iM131698H == 10) {
                    setQuery(c32310b.m131697G());
                } else if (!parseUnknownField(c32310b, iM131698H)) {
                    break;
                }
            }
            return this;
        }

        public SuggestQuery setQuery(String str) {
            this.hasQuery = true;
            this.query_ = str;
            return this;
        }

        public static SuggestQuery parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (SuggestQuery) new SuggestQuery().mergeFrom(bArr);
        }

        @Override // cx.AbstractC32311c
        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public String getQuery() {
            return this.query_;
        }

        public boolean hasQuery() {
            return this.hasQuery;
        }

        public final SuggestQuery clear() {
            clearQuery();
            this.cachedSize = -1;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            int iM108293J;
            if (hasQuery()) {
                iM108293J = CodedOutputStreamMicro.m108293J(1, getQuery());
            } else {
                iM108293J = 0;
            }
            this.cachedSize = iM108293J;
            return iM108293J;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasQuery()) {
                codedOutputStreamMicro.m108344N0(1, getQuery());
            }
        }
    }

    public static TrafficPois parseFrom(C32310b c32310b) throws IOException {
        return new TrafficPois().mergeFrom(c32310b);
    }

    public TrafficPois clearContent() {
        this.hasContent = false;
        this.content_ = null;
        return this;
    }

    public TrafficPois clearCurrentCity() {
        this.hasCurrentCity = false;
        this.currentCity_ = null;
        return this;
    }

    public TrafficPois clearImgeShow() {
        this.hasImgeShow = false;
        this.imgeShow_ = null;
        return this;
    }

    public TrafficPois clearListType() {
        this.hasListType = false;
        this.listType_ = 0;
        return this;
    }

    public TrafficPois clearOption() {
        this.hasOption = false;
        this.option_ = null;
        return this;
    }

    public TrafficPois clearSuggestQueryFlag() {
        this.hasSuggestQueryFlag = false;
        this.suggestQueryFlag_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public TrafficPois mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            if (iM131698H == 0) {
                break;
            }
            if (iM131698H == 10) {
                Option option = new Option();
                c32310b.m131724u(option);
                setOption(option);
            } else if (iM131698H == 18) {
                CurrentCity currentCity = new CurrentCity();
                c32310b.m131724u(currentCity);
                setCurrentCity(currentCity);
            } else if (iM131698H == 26) {
                Content content = new Content();
                c32310b.m131724u(content);
                setContent(content);
            } else if (iM131698H == 34) {
                SuggestQuery suggestQuery = new SuggestQuery();
                c32310b.m131724u(suggestQuery);
                addSuggestQuery(suggestQuery);
            } else if (iM131698H == 40) {
                setSuggestQueryFlag(c32310b.m131722s());
            } else if (iM131698H == 50) {
                ImageShow imageShow = new ImageShow();
                c32310b.m131724u(imageShow);
                setImgeShow(imageShow);
            } else if (iM131698H == 56) {
                setListType(c32310b.m131722s());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public TrafficPois setListType(int i11) {
        this.hasListType = true;
        this.listType_ = i11;
        return this;
    }

    public TrafficPois setSuggestQueryFlag(int i11) {
        this.hasSuggestQueryFlag = true;
        this.suggestQueryFlag_ = i11;
        return this;
    }

    public static TrafficPois parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (TrafficPois) new TrafficPois().mergeFrom(bArr);
    }

    public TrafficPois addSuggestQuery(SuggestQuery suggestQuery) {
        if (suggestQuery == null) {
            return this;
        }
        if (this.suggestQuery_.isEmpty()) {
            this.suggestQuery_ = new ArrayList();
        }
        this.suggestQuery_.add(suggestQuery);
        return this;
    }

    public TrafficPois clearSuggestQuery() {
        this.suggestQuery_ = Collections.EMPTY_LIST;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public Content getContent() {
        return this.content_;
    }

    public CurrentCity getCurrentCity() {
        return this.currentCity_;
    }

    public ImageShow getImgeShow() {
        return this.imgeShow_;
    }

    public int getListType() {
        return this.listType_;
    }

    public Option getOption() {
        return this.option_;
    }

    public SuggestQuery getSuggestQuery(int i11) {
        return this.suggestQuery_.get(i11);
    }

    public int getSuggestQueryCount() {
        return this.suggestQuery_.size();
    }

    public int getSuggestQueryFlag() {
        return this.suggestQueryFlag_;
    }

    public List<SuggestQuery> getSuggestQueryList() {
        return this.suggestQuery_;
    }

    public boolean hasContent() {
        return this.hasContent;
    }

    public boolean hasCurrentCity() {
        return this.hasCurrentCity;
    }

    public boolean hasImgeShow() {
        return this.hasImgeShow;
    }

    public boolean hasListType() {
        return this.hasListType;
    }

    public boolean hasOption() {
        return this.hasOption;
    }

    public boolean hasSuggestQueryFlag() {
        return this.hasSuggestQueryFlag;
    }

    public TrafficPois setContent(Content content) {
        if (content == null) {
            return clearContent();
        }
        this.hasContent = true;
        this.content_ = content;
        return this;
    }

    public TrafficPois setCurrentCity(CurrentCity currentCity) {
        if (currentCity == null) {
            return clearCurrentCity();
        }
        this.hasCurrentCity = true;
        this.currentCity_ = currentCity;
        return this;
    }

    public TrafficPois setImgeShow(ImageShow imageShow) {
        if (imageShow == null) {
            return clearImgeShow();
        }
        this.hasImgeShow = true;
        this.imgeShow_ = imageShow;
        return this;
    }

    public TrafficPois setOption(Option option) {
        if (option == null) {
            return clearOption();
        }
        this.hasOption = true;
        this.option_ = option;
        return this;
    }

    public TrafficPois setSuggestQuery(int i11, SuggestQuery suggestQuery) {
        if (suggestQuery == null) {
            return this;
        }
        this.suggestQuery_.set(i11, suggestQuery);
        return this;
    }

    public final TrafficPois clear() {
        clearOption();
        clearCurrentCity();
        clearContent();
        clearSuggestQuery();
        clearSuggestQueryFlag();
        clearImgeShow();
        clearListType();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        if (hasOption()) {
            iM108324t = CodedOutputStreamMicro.m108328x(1, getOption());
        } else {
            iM108324t = 0;
        }
        if (hasCurrentCity()) {
            iM108324t += CodedOutputStreamMicro.m108328x(2, getCurrentCity());
        }
        if (hasContent()) {
            iM108324t += CodedOutputStreamMicro.m108328x(3, getContent());
        }
        Iterator<SuggestQuery> it = getSuggestQueryList().iterator();
        while (it.hasNext()) {
            iM108324t += CodedOutputStreamMicro.m108328x(4, it.next());
        }
        if (hasSuggestQueryFlag()) {
            iM108324t += CodedOutputStreamMicro.m108324t(5, getSuggestQueryFlag());
        }
        if (hasImgeShow()) {
            iM108324t += CodedOutputStreamMicro.m108328x(6, getImgeShow());
        }
        if (hasListType()) {
            iM108324t += CodedOutputStreamMicro.m108324t(7, getListType());
        }
        this.cachedSize = iM108324t;
        return iM108324t;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasOption()) {
            codedOutputStreamMicro.m108377v0(1, getOption());
        }
        if (hasCurrentCity()) {
            codedOutputStreamMicro.m108377v0(2, getCurrentCity());
        }
        if (hasContent()) {
            codedOutputStreamMicro.m108377v0(3, getContent());
        }
        Iterator<SuggestQuery> it = getSuggestQueryList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(4, it.next());
        }
        if (hasSuggestQueryFlag()) {
            codedOutputStreamMicro.m108373r0(5, getSuggestQueryFlag());
        }
        if (hasImgeShow()) {
            codedOutputStreamMicro.m108377v0(6, getImgeShow());
        }
        if (hasListType()) {
            codedOutputStreamMicro.m108373r0(7, getListType());
        }
    }
}
