package com.baidu.entity.p099pb;

import com.baidu.entity.p099pb.PoiResult;
import com.chaoxing.aivoiceui.image.camera.InterfaceC5441d;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.a;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p179d1.InterfaceC5687r;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class TrafficPois extends c {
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

    public static final class Content extends c {
        public static final int END_FIELD_NUMBER = 2;
        public static final int MULTI_WAYPOINTS_FIELD_NUMBER = 4;
        public static final int START_FIELD_NUMBER = 1;
        public static final int WAY_POINTS_FIELD_NUMBER = 3;
        private int cachedSize;
        private List<End> end_;
        private List<MultiWaypoints> multiWaypoints_;
        private List<Start> start_;
        private List<WayPoints> wayPoints_;

        public static final class End extends c {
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
            private a imageUrl_ = a.c;
            private String historyAddress_ = "";
            private int cachedSize = -1;

            public static End parseFrom(b bVar) throws IOException {
                return new End().m26931mergeFrom(bVar);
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
                this.imageUrl_ = a.c;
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

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public End m26931mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 8:
                            setCode(bVar.s());
                            break;
                        case 18:
                            setName(bVar.G());
                            break;
                        case 24:
                            setNum(bVar.s());
                            break;
                        case 34:
                            setUid(bVar.G());
                            break;
                        case 42:
                            setAddr(bVar.G());
                            break;
                        case 50:
                            setGeo(bVar.G());
                            break;
                        case 58:
                            setExt(bVar.G());
                            break;
                        case 64:
                            setPoiType(bVar.s());
                            break;
                        case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                            setIndoorFloor(bVar.G());
                            break;
                        case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                            setIndoorParentUid(bVar.G());
                            break;
                        case 88:
                            setDist(bVar.s());
                            break;
                        case InterfaceC5687r.f17513T /* 96 */:
                            setDirection(bVar.s());
                            break;
                        case 106:
                            setDescribe(bVar.G());
                            break;
                        case 114:
                            setImageUrl(bVar.l());
                            break;
                        case 122:
                            setHistoryAddress(bVar.G());
                            break;
                        default:
                            if (!parseUnknownField(bVar, iH)) {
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

            public End setCode(int i9) {
                this.hasCode = true;
                this.code_ = i9;
                return this;
            }

            public End setDescribe(String str) {
                this.hasDescribe = true;
                this.describe_ = str;
                return this;
            }

            public End setDirection(int i9) {
                this.hasDirection = true;
                this.direction_ = i9;
                return this;
            }

            public End setDist(int i9) {
                this.hasDist = true;
                this.dist_ = i9;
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

            public End setImageUrl(a aVar) {
                this.hasImageUrl = true;
                this.imageUrl_ = aVar;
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

            public End setNum(int i9) {
                this.hasNum = true;
                this.num_ = i9;
                return this;
            }

            public End setPoiType(int i9) {
                this.hasPoiType = true;
                this.poiType_ = i9;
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

            public a getImageUrl() {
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

            public int getSerializedSize() {
                int iJ;
                if (hasCode()) {
                    iJ = CodedOutputStreamMicro.t(1, getCode());
                } else {
                    iJ = 0;
                }
                if (hasName()) {
                    iJ += CodedOutputStreamMicro.J(2, getName());
                }
                if (hasNum()) {
                    iJ += CodedOutputStreamMicro.t(3, getNum());
                }
                if (hasUid()) {
                    iJ += CodedOutputStreamMicro.J(4, getUid());
                }
                if (hasAddr()) {
                    iJ += CodedOutputStreamMicro.J(5, getAddr());
                }
                if (hasGeo()) {
                    iJ += CodedOutputStreamMicro.J(6, getGeo());
                }
                if (hasExt()) {
                    iJ += CodedOutputStreamMicro.J(7, getExt());
                }
                if (hasPoiType()) {
                    iJ += CodedOutputStreamMicro.t(8, getPoiType());
                }
                if (hasIndoorFloor()) {
                    iJ += CodedOutputStreamMicro.J(9, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    iJ += CodedOutputStreamMicro.J(10, getIndoorParentUid());
                }
                if (hasDist()) {
                    iJ += CodedOutputStreamMicro.t(11, getDist());
                }
                if (hasDirection()) {
                    iJ += CodedOutputStreamMicro.t(12, getDirection());
                }
                if (hasDescribe()) {
                    iJ += CodedOutputStreamMicro.J(13, getDescribe());
                }
                if (hasImageUrl()) {
                    iJ += CodedOutputStreamMicro.f(14, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    iJ += CodedOutputStreamMicro.J(15, getHistoryAddress());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.r0(1, getCode());
                }
                if (hasName()) {
                    codedOutputStreamMicro.N0(2, getName());
                }
                if (hasNum()) {
                    codedOutputStreamMicro.r0(3, getNum());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.N0(4, getUid());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.N0(5, getAddr());
                }
                if (hasGeo()) {
                    codedOutputStreamMicro.N0(6, getGeo());
                }
                if (hasExt()) {
                    codedOutputStreamMicro.N0(7, getExt());
                }
                if (hasPoiType()) {
                    codedOutputStreamMicro.r0(8, getPoiType());
                }
                if (hasIndoorFloor()) {
                    codedOutputStreamMicro.N0(9, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    codedOutputStreamMicro.N0(10, getIndoorParentUid());
                }
                if (hasDist()) {
                    codedOutputStreamMicro.r0(11, getDist());
                }
                if (hasDirection()) {
                    codedOutputStreamMicro.r0(12, getDirection());
                }
                if (hasDescribe()) {
                    codedOutputStreamMicro.N0(13, getDescribe());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.d0(14, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    codedOutputStreamMicro.N0(15, getHistoryAddress());
                }
            }
        }

        public static final class MultiWaypoints extends c {
            public static final int WAY_POINTS_FIELD_NUMBER = 1;
            private List<WayPoints> wayPoints_ = Collections.EMPTY_LIST;
            private int cachedSize = -1;

            public static final class WayPoints extends c {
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

                public static WayPoints parseFrom(b bVar) throws IOException {
                    return new WayPoints().m26933mergeFrom(bVar);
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

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public WayPoints m26933mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setCode(bVar.s());
                        } else if (iH == 18) {
                            setName(bVar.G());
                        } else if (iH == 24) {
                            setNum(bVar.s());
                        } else if (iH == 34) {
                            setUid(bVar.G());
                        } else if (iH == 42) {
                            setAddr(bVar.G());
                        } else if (iH == 50) {
                            setGeo(bVar.G());
                        } else if (!parseUnknownField(bVar, iH)) {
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

                public WayPoints setCode(int i9) {
                    this.hasCode = true;
                    this.code_ = i9;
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

                public WayPoints setNum(int i9) {
                    this.hasNum = true;
                    this.num_ = i9;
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

                public int getSerializedSize() {
                    int iJ;
                    if (hasCode()) {
                        iJ = CodedOutputStreamMicro.t(1, getCode());
                    } else {
                        iJ = 0;
                    }
                    if (hasName()) {
                        iJ += CodedOutputStreamMicro.J(2, getName());
                    }
                    if (hasNum()) {
                        iJ += CodedOutputStreamMicro.t(3, getNum());
                    }
                    if (hasUid()) {
                        iJ += CodedOutputStreamMicro.J(4, getUid());
                    }
                    if (hasAddr()) {
                        iJ += CodedOutputStreamMicro.J(5, getAddr());
                    }
                    if (hasGeo()) {
                        iJ += CodedOutputStreamMicro.J(6, getGeo());
                    }
                    this.cachedSize = iJ;
                    return iJ;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCode()) {
                        codedOutputStreamMicro.r0(1, getCode());
                    }
                    if (hasName()) {
                        codedOutputStreamMicro.N0(2, getName());
                    }
                    if (hasNum()) {
                        codedOutputStreamMicro.r0(3, getNum());
                    }
                    if (hasUid()) {
                        codedOutputStreamMicro.N0(4, getUid());
                    }
                    if (hasAddr()) {
                        codedOutputStreamMicro.N0(5, getAddr());
                    }
                    if (hasGeo()) {
                        codedOutputStreamMicro.N0(6, getGeo());
                    }
                }
            }

            public static MultiWaypoints parseFrom(b bVar) throws IOException {
                return new MultiWaypoints().m26932mergeFrom(bVar);
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public MultiWaypoints m26932mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        WayPoints wayPoints = new WayPoints();
                        bVar.u(wayPoints);
                        addWayPoints(wayPoints);
                    } else if (!parseUnknownField(bVar, iH)) {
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

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public WayPoints getWayPoints(int i9) {
                return this.wayPoints_.get(i9);
            }

            public int getWayPointsCount() {
                return this.wayPoints_.size();
            }

            public List<WayPoints> getWayPointsList() {
                return this.wayPoints_;
            }

            public MultiWaypoints setWayPoints(int i9, WayPoints wayPoints) {
                if (wayPoints == null) {
                    return this;
                }
                this.wayPoints_.set(i9, wayPoints);
                return this;
            }

            public final MultiWaypoints clear() {
                clearWayPoints();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                Iterator<WayPoints> it = getWayPointsList().iterator();
                int iX = 0;
                while (it.hasNext()) {
                    iX += CodedOutputStreamMicro.x(1, it.next());
                }
                this.cachedSize = iX;
                return iX;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<WayPoints> it = getWayPointsList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.v0(1, it.next());
                }
            }
        }

        public static final class Start extends c {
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
            private a imageUrl_ = a.c;
            private String historyAddress_ = "";
            private int cachedSize = -1;

            public static Start parseFrom(b bVar) throws IOException {
                return new Start().m26934mergeFrom(bVar);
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
                this.imageUrl_ = a.c;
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

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Start m26934mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 8:
                            setCode(bVar.s());
                            break;
                        case 18:
                            setName(bVar.G());
                            break;
                        case 24:
                            setNum(bVar.s());
                            break;
                        case 34:
                            setUid(bVar.G());
                            break;
                        case 42:
                            setAddr(bVar.G());
                            break;
                        case 50:
                            setGeo(bVar.G());
                            break;
                        case 58:
                            setIndoorFloor(bVar.G());
                            break;
                        case 66:
                            setIndoorParentUid(bVar.G());
                            break;
                        case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                            setDescribe(bVar.G());
                            break;
                        case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                            setImageUrl(bVar.l());
                            break;
                        case InterfaceC5441d.f15849i /* 90 */:
                            setHistoryAddress(bVar.G());
                            break;
                        default:
                            if (!parseUnknownField(bVar, iH)) {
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

            public Start setCode(int i9) {
                this.hasCode = true;
                this.code_ = i9;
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

            public Start setImageUrl(a aVar) {
                this.hasImageUrl = true;
                this.imageUrl_ = aVar;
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

            public Start setNum(int i9) {
                this.hasNum = true;
                this.num_ = i9;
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

            public a getImageUrl() {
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

            public int getSerializedSize() {
                int iJ;
                if (hasCode()) {
                    iJ = CodedOutputStreamMicro.t(1, getCode());
                } else {
                    iJ = 0;
                }
                if (hasName()) {
                    iJ += CodedOutputStreamMicro.J(2, getName());
                }
                if (hasNum()) {
                    iJ += CodedOutputStreamMicro.t(3, getNum());
                }
                if (hasUid()) {
                    iJ += CodedOutputStreamMicro.J(4, getUid());
                }
                if (hasAddr()) {
                    iJ += CodedOutputStreamMicro.J(5, getAddr());
                }
                if (hasGeo()) {
                    iJ += CodedOutputStreamMicro.J(6, getGeo());
                }
                if (hasIndoorFloor()) {
                    iJ += CodedOutputStreamMicro.J(7, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    iJ += CodedOutputStreamMicro.J(8, getIndoorParentUid());
                }
                if (hasDescribe()) {
                    iJ += CodedOutputStreamMicro.J(9, getDescribe());
                }
                if (hasImageUrl()) {
                    iJ += CodedOutputStreamMicro.f(10, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    iJ += CodedOutputStreamMicro.J(11, getHistoryAddress());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.r0(1, getCode());
                }
                if (hasName()) {
                    codedOutputStreamMicro.N0(2, getName());
                }
                if (hasNum()) {
                    codedOutputStreamMicro.r0(3, getNum());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.N0(4, getUid());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.N0(5, getAddr());
                }
                if (hasGeo()) {
                    codedOutputStreamMicro.N0(6, getGeo());
                }
                if (hasIndoorFloor()) {
                    codedOutputStreamMicro.N0(7, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    codedOutputStreamMicro.N0(8, getIndoorParentUid());
                }
                if (hasDescribe()) {
                    codedOutputStreamMicro.N0(9, getDescribe());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.d0(10, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    codedOutputStreamMicro.N0(11, getHistoryAddress());
                }
            }
        }

        public static final class WayPoints extends c {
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
            private a imageUrl_ = a.c;
            private String historyAddress_ = "";
            private int cachedSize = -1;

            public static WayPoints parseFrom(b bVar) throws IOException {
                return new WayPoints().m26935mergeFrom(bVar);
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
                this.imageUrl_ = a.c;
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

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public WayPoints m26935mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 8:
                            setCode(bVar.s());
                            break;
                        case 18:
                            setName(bVar.G());
                            break;
                        case 24:
                            setNum(bVar.s());
                            break;
                        case 34:
                            setUid(bVar.G());
                            break;
                        case 42:
                            setAddr(bVar.G());
                            break;
                        case 50:
                            setGeo(bVar.G());
                            break;
                        case 58:
                            setIndoorFloor(bVar.G());
                            break;
                        case 66:
                            setIndoorParentUid(bVar.G());
                            break;
                        case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                            setDist(bVar.s());
                            break;
                        case 80:
                            setDirection(bVar.s());
                            break;
                        case InterfaceC5441d.f15849i /* 90 */:
                            setDescribe(bVar.G());
                            break;
                        case 98:
                            setImageUrl(bVar.l());
                            break;
                        case 106:
                            setHistoryAddress(bVar.G());
                            break;
                        default:
                            if (!parseUnknownField(bVar, iH)) {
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

            public WayPoints setCode(int i9) {
                this.hasCode = true;
                this.code_ = i9;
                return this;
            }

            public WayPoints setDescribe(String str) {
                this.hasDescribe = true;
                this.describe_ = str;
                return this;
            }

            public WayPoints setDirection(int i9) {
                this.hasDirection = true;
                this.direction_ = i9;
                return this;
            }

            public WayPoints setDist(int i9) {
                this.hasDist = true;
                this.dist_ = i9;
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

            public WayPoints setImageUrl(a aVar) {
                this.hasImageUrl = true;
                this.imageUrl_ = aVar;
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

            public WayPoints setNum(int i9) {
                this.hasNum = true;
                this.num_ = i9;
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

            public a getImageUrl() {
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

            public int getSerializedSize() {
                int iJ;
                if (hasCode()) {
                    iJ = CodedOutputStreamMicro.t(1, getCode());
                } else {
                    iJ = 0;
                }
                if (hasName()) {
                    iJ += CodedOutputStreamMicro.J(2, getName());
                }
                if (hasNum()) {
                    iJ += CodedOutputStreamMicro.t(3, getNum());
                }
                if (hasUid()) {
                    iJ += CodedOutputStreamMicro.J(4, getUid());
                }
                if (hasAddr()) {
                    iJ += CodedOutputStreamMicro.J(5, getAddr());
                }
                if (hasGeo()) {
                    iJ += CodedOutputStreamMicro.J(6, getGeo());
                }
                if (hasIndoorFloor()) {
                    iJ += CodedOutputStreamMicro.J(7, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    iJ += CodedOutputStreamMicro.J(8, getIndoorParentUid());
                }
                if (hasDist()) {
                    iJ += CodedOutputStreamMicro.t(9, getDist());
                }
                if (hasDirection()) {
                    iJ += CodedOutputStreamMicro.t(10, getDirection());
                }
                if (hasDescribe()) {
                    iJ += CodedOutputStreamMicro.J(11, getDescribe());
                }
                if (hasImageUrl()) {
                    iJ += CodedOutputStreamMicro.f(12, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    iJ += CodedOutputStreamMicro.J(13, getHistoryAddress());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.r0(1, getCode());
                }
                if (hasName()) {
                    codedOutputStreamMicro.N0(2, getName());
                }
                if (hasNum()) {
                    codedOutputStreamMicro.r0(3, getNum());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.N0(4, getUid());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.N0(5, getAddr());
                }
                if (hasGeo()) {
                    codedOutputStreamMicro.N0(6, getGeo());
                }
                if (hasIndoorFloor()) {
                    codedOutputStreamMicro.N0(7, getIndoorFloor());
                }
                if (hasIndoorParentUid()) {
                    codedOutputStreamMicro.N0(8, getIndoorParentUid());
                }
                if (hasDist()) {
                    codedOutputStreamMicro.r0(9, getDist());
                }
                if (hasDirection()) {
                    codedOutputStreamMicro.r0(10, getDirection());
                }
                if (hasDescribe()) {
                    codedOutputStreamMicro.N0(11, getDescribe());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.d0(12, getImageUrl());
                }
                if (hasHistoryAddress()) {
                    codedOutputStreamMicro.N0(13, getHistoryAddress());
                }
            }
        }

        public static Content parseFrom(b bVar) throws IOException {
            return new Content().m26930mergeFrom(bVar);
        }

        public final boolean isInitialized() {
            return true;
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public Content m26930mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                if (iH == 0) {
                    break;
                }
                if (iH == 10) {
                    Start start = new Start();
                    bVar.u(start);
                    addStart(start);
                } else if (iH == 18) {
                    End end = new End();
                    bVar.u(end);
                    addEnd(end);
                } else if (iH == 26) {
                    WayPoints wayPoints = new WayPoints();
                    bVar.u(wayPoints);
                    addWayPoints(wayPoints);
                } else if (iH == 34) {
                    MultiWaypoints multiWaypoints = new MultiWaypoints();
                    bVar.u(multiWaypoints);
                    addMultiWaypoints(multiWaypoints);
                } else if (!parseUnknownField(bVar, iH)) {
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

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public End getEnd(int i9) {
            return this.end_.get(i9);
        }

        public int getEndCount() {
            return this.end_.size();
        }

        public List<End> getEndList() {
            return this.end_;
        }

        public MultiWaypoints getMultiWaypoints(int i9) {
            return this.multiWaypoints_.get(i9);
        }

        public int getMultiWaypointsCount() {
            return this.multiWaypoints_.size();
        }

        public List<MultiWaypoints> getMultiWaypointsList() {
            return this.multiWaypoints_;
        }

        public Start getStart(int i9) {
            return this.start_.get(i9);
        }

        public int getStartCount() {
            return this.start_.size();
        }

        public List<Start> getStartList() {
            return this.start_;
        }

        public WayPoints getWayPoints(int i9) {
            return this.wayPoints_.get(i9);
        }

        public int getWayPointsCount() {
            return this.wayPoints_.size();
        }

        public List<WayPoints> getWayPointsList() {
            return this.wayPoints_;
        }

        public Content setEnd(int i9, End end) {
            if (end == null) {
                return this;
            }
            this.end_.set(i9, end);
            return this;
        }

        public Content setMultiWaypoints(int i9, MultiWaypoints multiWaypoints) {
            if (multiWaypoints == null) {
                return this;
            }
            this.multiWaypoints_.set(i9, multiWaypoints);
            return this;
        }

        public Content setStart(int i9, Start start) {
            if (start == null) {
                return this;
            }
            this.start_.set(i9, start);
            return this;
        }

        public Content setWayPoints(int i9, WayPoints wayPoints) {
            if (wayPoints == null) {
                return this;
            }
            this.wayPoints_.set(i9, wayPoints);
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

        public int getSerializedSize() {
            Iterator<Start> it = getStartList().iterator();
            int iX = 0;
            while (it.hasNext()) {
                iX += CodedOutputStreamMicro.x(1, it.next());
            }
            Iterator<End> it2 = getEndList().iterator();
            while (it2.hasNext()) {
                iX += CodedOutputStreamMicro.x(2, it2.next());
            }
            Iterator<WayPoints> it3 = getWayPointsList().iterator();
            while (it3.hasNext()) {
                iX += CodedOutputStreamMicro.x(3, it3.next());
            }
            Iterator<MultiWaypoints> it4 = getMultiWaypointsList().iterator();
            while (it4.hasNext()) {
                iX += CodedOutputStreamMicro.x(4, it4.next());
            }
            this.cachedSize = iX;
            return iX;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            Iterator<Start> it = getStartList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.v0(1, it.next());
            }
            Iterator<End> it2 = getEndList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.v0(2, it2.next());
            }
            Iterator<WayPoints> it3 = getWayPointsList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.v0(3, it3.next());
            }
            Iterator<MultiWaypoints> it4 = getMultiWaypointsList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.v0(4, it4.next());
            }
        }
    }

    public static final class ImageShow extends c {
        public static final int IMAGE_EXT_FIELD_NUMBER = 1;
        public static final int RES_BOUND_FIELD_NUMBER = 2;
        private boolean hasImageExt;
        private boolean hasResBound;
        private a imageExt_ = a.c;
        private String resBound_ = "";
        private int cachedSize = -1;

        public static ImageShow parseFrom(b bVar) throws IOException {
            return new ImageShow().m26936mergeFrom(bVar);
        }

        public ImageShow clearImageExt() {
            this.hasImageExt = false;
            this.imageExt_ = a.c;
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

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public ImageShow m26936mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                if (iH == 0) {
                    break;
                }
                if (iH == 10) {
                    setImageExt(bVar.l());
                } else if (iH == 18) {
                    setResBound(bVar.G());
                } else if (!parseUnknownField(bVar, iH)) {
                    break;
                }
            }
            return this;
        }

        public ImageShow setImageExt(a aVar) {
            this.hasImageExt = true;
            this.imageExt_ = aVar;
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

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public a getImageExt() {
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

        public int getSerializedSize() {
            int iJ;
            if (hasImageExt()) {
                iJ = CodedOutputStreamMicro.f(1, getImageExt());
            } else {
                iJ = 0;
            }
            if (hasResBound()) {
                iJ += CodedOutputStreamMicro.J(2, getResBound());
            }
            this.cachedSize = iJ;
            return iJ;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasImageExt()) {
                codedOutputStreamMicro.d0(1, getImageExt());
            }
            if (hasResBound()) {
                codedOutputStreamMicro.N0(2, getResBound());
            }
        }
    }

    public static final class Option extends c {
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

        public static final class EndCity extends c {
            public static final int CNAME_FIELD_NUMBER = 2;
            public static final int CODE_FIELD_NUMBER = 1;
            private boolean hasCname;
            private boolean hasCode;
            private int code_ = 0;
            private String cname_ = "";
            private int cachedSize = -1;

            public static EndCity parseFrom(b bVar) throws IOException {
                return new EndCity().m26938mergeFrom(bVar);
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

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public EndCity m26938mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setCode(bVar.s());
                    } else if (iH == 18) {
                        setCname(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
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

            public EndCity setCode(int i9) {
                this.hasCode = true;
                this.code_ = i9;
                return this;
            }

            public static EndCity parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (EndCity) new EndCity().mergeFrom(bArr);
            }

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

            public int getSerializedSize() {
                int iJ;
                if (hasCode()) {
                    iJ = CodedOutputStreamMicro.t(1, getCode());
                } else {
                    iJ = 0;
                }
                if (hasCname()) {
                    iJ += CodedOutputStreamMicro.J(2, getCname());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.r0(1, getCode());
                }
                if (hasCname()) {
                    codedOutputStreamMicro.N0(2, getCname());
                }
            }
        }

        public static final class StartCity extends c {
            public static final int CNAME_FIELD_NUMBER = 2;
            public static final int CODE_FIELD_NUMBER = 1;
            private boolean hasCname;
            private boolean hasCode;
            private int code_ = 0;
            private String cname_ = "";
            private int cachedSize = -1;

            public static StartCity parseFrom(b bVar) throws IOException {
                return new StartCity().m26939mergeFrom(bVar);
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

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public StartCity m26939mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setCode(bVar.s());
                    } else if (iH == 18) {
                        setCname(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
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

            public StartCity setCode(int i9) {
                this.hasCode = true;
                this.code_ = i9;
                return this;
            }

            public static StartCity parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (StartCity) new StartCity().mergeFrom(bArr);
            }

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

            public int getSerializedSize() {
                int iJ;
                if (hasCode()) {
                    iJ = CodedOutputStreamMicro.t(1, getCode());
                } else {
                    iJ = 0;
                }
                if (hasCname()) {
                    iJ += CodedOutputStreamMicro.J(2, getCname());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasCode()) {
                    codedOutputStreamMicro.r0(1, getCode());
                }
                if (hasCname()) {
                    codedOutputStreamMicro.N0(2, getCname());
                }
            }
        }

        public static Option parseFrom(b bVar) throws IOException {
            return new Option().m26937mergeFrom(bVar);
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

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public Option m26937mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                if (iH == 0) {
                    break;
                }
                if (iH == 10) {
                    addCityList(bVar.G());
                } else if (iH == 18) {
                    addPrioFlag(bVar.G());
                } else if (iH == 26) {
                    addWpWd(bVar.G());
                } else if (iH == 34) {
                    setSWd(bVar.G());
                } else if (iH == 42) {
                    addEWd(bVar.G());
                } else if (iH == 48) {
                    setIfNav(bVar.k());
                } else if (iH == 58) {
                    StartCity startCity = new StartCity();
                    bVar.u(startCity);
                    setStartCity(startCity);
                } else if (iH == 66) {
                    EndCity endCity = new EndCity();
                    bVar.u(endCity);
                    addEndCity(endCity);
                } else if (!parseUnknownField(bVar, iH)) {
                    break;
                }
            }
            return this;
        }

        public Option setIfNav(boolean z9) {
            this.hasIfNav = true;
            this.ifNav_ = z9;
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

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public String getCityList(int i9) {
            return this.cityList_.get(i9);
        }

        public int getCityListCount() {
            return this.cityList_.size();
        }

        public List<String> getCityListList() {
            return this.cityList_;
        }

        public String getEWd(int i9) {
            return this.eWd_.get(i9);
        }

        public int getEWdCount() {
            return this.eWd_.size();
        }

        public List<String> getEWdList() {
            return this.eWd_;
        }

        public EndCity getEndCity(int i9) {
            return this.endCity_.get(i9);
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

        public String getPrioFlag(int i9) {
            return this.prioFlag_.get(i9);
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

        public String getWpWd(int i9) {
            return this.wpWd_.get(i9);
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

        public Option setEndCity(int i9, EndCity endCity) {
            if (endCity == null) {
                return this;
            }
            this.endCity_.set(i9, endCity);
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

        public int getSerializedSize() {
            Iterator<String> it = getCityListList().iterator();
            int iK = 0;
            int iK2 = 0;
            while (it.hasNext()) {
                iK2 += CodedOutputStreamMicro.K(it.next());
            }
            int size = iK2 + getCityListList().size();
            Iterator<String> it2 = getPrioFlagList().iterator();
            int iK3 = 0;
            while (it2.hasNext()) {
                iK3 += CodedOutputStreamMicro.K(it2.next());
            }
            int size2 = size + iK3 + getPrioFlagList().size();
            Iterator<String> it3 = getWpWdList().iterator();
            int iK4 = 0;
            while (it3.hasNext()) {
                iK4 += CodedOutputStreamMicro.K(it3.next());
            }
            int size3 = size2 + iK4 + getWpWdList().size();
            if (hasSWd()) {
                size3 += CodedOutputStreamMicro.J(4, getSWd());
            }
            Iterator<String> it4 = getEWdList().iterator();
            while (it4.hasNext()) {
                iK += CodedOutputStreamMicro.K(it4.next());
            }
            int size4 = size3 + iK + getEWdList().size();
            if (hasIfNav()) {
                size4 += CodedOutputStreamMicro.b(6, getIfNav());
            }
            if (hasStartCity()) {
                size4 += CodedOutputStreamMicro.x(7, getStartCity());
            }
            Iterator<EndCity> it5 = getEndCityList().iterator();
            while (it5.hasNext()) {
                size4 += CodedOutputStreamMicro.x(8, it5.next());
            }
            this.cachedSize = size4;
            return size4;
        }

        public Option setCityList(int i9, String str) {
            str.getClass();
            this.cityList_.set(i9, str);
            return this;
        }

        public Option setEWd(int i9, String str) {
            str.getClass();
            this.eWd_.set(i9, str);
            return this;
        }

        public Option setPrioFlag(int i9, String str) {
            str.getClass();
            this.prioFlag_.set(i9, str);
            return this;
        }

        public Option setWpWd(int i9, String str) {
            str.getClass();
            this.wpWd_.set(i9, str);
            return this;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            Iterator<String> it = getCityListList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.N0(1, it.next());
            }
            Iterator<String> it2 = getPrioFlagList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.N0(2, it2.next());
            }
            Iterator<String> it3 = getWpWdList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.N0(3, it3.next());
            }
            if (hasSWd()) {
                codedOutputStreamMicro.N0(4, getSWd());
            }
            Iterator<String> it4 = getEWdList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.N0(5, it4.next());
            }
            if (hasIfNav()) {
                codedOutputStreamMicro.Z(6, getIfNav());
            }
            if (hasStartCity()) {
                codedOutputStreamMicro.v0(7, getStartCity());
            }
            Iterator<EndCity> it5 = getEndCityList().iterator();
            while (it5.hasNext()) {
                codedOutputStreamMicro.v0(8, it5.next());
            }
        }
    }

    public static final class SuggestQuery extends c {
        public static final int QUERY_FIELD_NUMBER = 1;
        private boolean hasQuery;
        private String query_ = "";
        private int cachedSize = -1;

        public static SuggestQuery parseFrom(b bVar) throws IOException {
            return new SuggestQuery().m26940mergeFrom(bVar);
        }

        public SuggestQuery clearQuery() {
            this.hasQuery = false;
            this.query_ = "";
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public SuggestQuery m26940mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                if (iH == 0) {
                    break;
                }
                if (iH == 10) {
                    setQuery(bVar.G());
                } else if (!parseUnknownField(bVar, iH)) {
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

        public int getSerializedSize() {
            int iJ;
            if (hasQuery()) {
                iJ = CodedOutputStreamMicro.J(1, getQuery());
            } else {
                iJ = 0;
            }
            this.cachedSize = iJ;
            return iJ;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasQuery()) {
                codedOutputStreamMicro.N0(1, getQuery());
            }
        }
    }

    public static TrafficPois parseFrom(b bVar) throws IOException {
        return new TrafficPois().m26929mergeFrom(bVar);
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public TrafficPois m26929mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                Option option = new Option();
                bVar.u(option);
                setOption(option);
            } else if (iH == 18) {
                CurrentCity currentCity = new CurrentCity();
                bVar.u(currentCity);
                setCurrentCity(currentCity);
            } else if (iH == 26) {
                Content content = new Content();
                bVar.u(content);
                setContent(content);
            } else if (iH == 34) {
                SuggestQuery suggestQuery = new SuggestQuery();
                bVar.u(suggestQuery);
                addSuggestQuery(suggestQuery);
            } else if (iH == 40) {
                setSuggestQueryFlag(bVar.s());
            } else if (iH == 50) {
                ImageShow imageShow = new ImageShow();
                bVar.u(imageShow);
                setImgeShow(imageShow);
            } else if (iH == 56) {
                setListType(bVar.s());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public TrafficPois setListType(int i9) {
        this.hasListType = true;
        this.listType_ = i9;
        return this;
    }

    public TrafficPois setSuggestQueryFlag(int i9) {
        this.hasSuggestQueryFlag = true;
        this.suggestQueryFlag_ = i9;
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

    public SuggestQuery getSuggestQuery(int i9) {
        return this.suggestQuery_.get(i9);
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

    public TrafficPois setSuggestQuery(int i9, SuggestQuery suggestQuery) {
        if (suggestQuery == null) {
            return this;
        }
        this.suggestQuery_.set(i9, suggestQuery);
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

    public int getSerializedSize() {
        int iT;
        if (hasOption()) {
            iT = CodedOutputStreamMicro.x(1, getOption());
        } else {
            iT = 0;
        }
        if (hasCurrentCity()) {
            iT += CodedOutputStreamMicro.x(2, getCurrentCity());
        }
        if (hasContent()) {
            iT += CodedOutputStreamMicro.x(3, getContent());
        }
        Iterator<SuggestQuery> it = getSuggestQueryList().iterator();
        while (it.hasNext()) {
            iT += CodedOutputStreamMicro.x(4, it.next());
        }
        if (hasSuggestQueryFlag()) {
            iT += CodedOutputStreamMicro.t(5, getSuggestQueryFlag());
        }
        if (hasImgeShow()) {
            iT += CodedOutputStreamMicro.x(6, getImgeShow());
        }
        if (hasListType()) {
            iT += CodedOutputStreamMicro.t(7, getListType());
        }
        this.cachedSize = iT;
        return iT;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasOption()) {
            codedOutputStreamMicro.v0(1, getOption());
        }
        if (hasCurrentCity()) {
            codedOutputStreamMicro.v0(2, getCurrentCity());
        }
        if (hasContent()) {
            codedOutputStreamMicro.v0(3, getContent());
        }
        Iterator<SuggestQuery> it = getSuggestQueryList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(4, it.next());
        }
        if (hasSuggestQueryFlag()) {
            codedOutputStreamMicro.r0(5, getSuggestQueryFlag());
        }
        if (hasImgeShow()) {
            codedOutputStreamMicro.v0(6, getImgeShow());
        }
        if (hasListType()) {
            codedOutputStreamMicro.r0(7, getListType());
        }
    }
}
