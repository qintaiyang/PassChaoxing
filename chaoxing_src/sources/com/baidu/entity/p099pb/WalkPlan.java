package com.baidu.entity.p099pb;

import com.baidu.entity.p099pb.PoiResult;
import com.chaoxing.aivoiceui.image.camera.InterfaceC5441d;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import cx.b;
import cx.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p179d1.InterfaceC5687r;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class WalkPlan extends c {
    public static final int AR_GUIDE_FIELD_NUMBER = 7;
    public static final int CURRENT_CITY_FIELD_NUMBER = 4;
    public static final int INDOOR_NAVIS_FIELD_NUMBER = 5;
    public static final int OPTION_FIELD_NUMBER = 3;
    public static final int ROUTES_FIELD_NUMBER = 1;
    public static final int TAXI_FIELD_NUMBER = 2;
    public static final int YAW_STATUS_FIELD_NUMBER = 6;
    private List<ARGuide> arGuide_;
    private int cachedSize;
    private CurrentCity currentCity_;
    private boolean hasCurrentCity;
    private boolean hasOption;
    private boolean hasTaxi;
    private boolean hasYawStatus;
    private List<IndoorNavi> indoorNavis_;
    private Option option_;
    private List<Routes> routes_;
    private Taxi taxi_ = null;
    private int yawStatus_;

    public static final class ARGuide extends c {
        public static final int GUIDE_V1_FIELD_NUMBER = 4;
        public static final int LEG_IDX_FIELD_NUMBER = 3;
        public static final int ROUTE_IDX_FIELD_NUMBER = 2;
        public static final int VERSION_FIELD_NUMBER = 1;
        private boolean hasGuideV1;
        private boolean hasLegIdx;
        private boolean hasRouteIdx;
        private boolean hasVersion;
        private int version_ = 0;
        private int routeIdx_ = 0;
        private int legIdx_ = 0;
        private GuideV1 guideV1_ = null;
        private int cachedSize = -1;

        public static final class GuideV1 extends c {
            public static final int BASE_INFO_FIELD_NUMBER = 1;
            private List<BaseInfo> baseInfo_ = Collections.EMPTY_LIST;
            private int cachedSize = -1;

            public static final class BaseInfo extends c {
                public static final int MODEL_TYPE_FIELD_NUMBER = 1;
                public static final int SP_IDX_FIELD_NUMBER = 3;
                public static final int STEP_IDX_FIELD_NUMBER = 2;
                private boolean hasModelType;
                private boolean hasSpIdx;
                private boolean hasStepIdx;
                private int modelType_ = 0;
                private int stepIdx_ = 0;
                private int spIdx_ = 0;
                private int cachedSize = -1;

                public static BaseInfo parseFrom(b bVar) throws IOException {
                    return new BaseInfo().m26944mergeFrom(bVar);
                }

                public BaseInfo clearModelType() {
                    this.hasModelType = false;
                    this.modelType_ = 0;
                    return this;
                }

                public BaseInfo clearSpIdx() {
                    this.hasSpIdx = false;
                    this.spIdx_ = 0;
                    return this;
                }

                public BaseInfo clearStepIdx() {
                    this.hasStepIdx = false;
                    this.stepIdx_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public BaseInfo m26944mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setModelType(bVar.s());
                        } else if (iH == 16) {
                            setStepIdx(bVar.s());
                        } else if (iH == 24) {
                            setSpIdx(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public BaseInfo setModelType(int i9) {
                    this.hasModelType = true;
                    this.modelType_ = i9;
                    return this;
                }

                public BaseInfo setSpIdx(int i9) {
                    this.hasSpIdx = true;
                    this.spIdx_ = i9;
                    return this;
                }

                public BaseInfo setStepIdx(int i9) {
                    this.hasStepIdx = true;
                    this.stepIdx_ = i9;
                    return this;
                }

                public static BaseInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (BaseInfo) new BaseInfo().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getModelType() {
                    return this.modelType_;
                }

                public int getSpIdx() {
                    return this.spIdx_;
                }

                public int getStepIdx() {
                    return this.stepIdx_;
                }

                public boolean hasModelType() {
                    return this.hasModelType;
                }

                public boolean hasSpIdx() {
                    return this.hasSpIdx;
                }

                public boolean hasStepIdx() {
                    return this.hasStepIdx;
                }

                public final BaseInfo clear() {
                    clearModelType();
                    clearStepIdx();
                    clearSpIdx();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasModelType()) {
                        iT = CodedOutputStreamMicro.t(1, getModelType());
                    } else {
                        iT = 0;
                    }
                    if (hasStepIdx()) {
                        iT += CodedOutputStreamMicro.t(2, getStepIdx());
                    }
                    if (hasSpIdx()) {
                        iT += CodedOutputStreamMicro.t(3, getSpIdx());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasModelType()) {
                        codedOutputStreamMicro.r0(1, getModelType());
                    }
                    if (hasStepIdx()) {
                        codedOutputStreamMicro.r0(2, getStepIdx());
                    }
                    if (hasSpIdx()) {
                        codedOutputStreamMicro.r0(3, getSpIdx());
                    }
                }
            }

            public static GuideV1 parseFrom(b bVar) throws IOException {
                return new GuideV1().m26943mergeFrom(bVar);
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public GuideV1 m26943mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        BaseInfo baseInfo = new BaseInfo();
                        bVar.u(baseInfo);
                        addBaseInfo(baseInfo);
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public static GuideV1 parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (GuideV1) new GuideV1().mergeFrom(bArr);
            }

            public GuideV1 addBaseInfo(BaseInfo baseInfo) {
                if (baseInfo == null) {
                    return this;
                }
                if (this.baseInfo_.isEmpty()) {
                    this.baseInfo_ = new ArrayList();
                }
                this.baseInfo_.add(baseInfo);
                return this;
            }

            public GuideV1 clearBaseInfo() {
                this.baseInfo_ = Collections.EMPTY_LIST;
                return this;
            }

            public BaseInfo getBaseInfo(int i9) {
                return this.baseInfo_.get(i9);
            }

            public int getBaseInfoCount() {
                return this.baseInfo_.size();
            }

            public List<BaseInfo> getBaseInfoList() {
                return this.baseInfo_;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public GuideV1 setBaseInfo(int i9, BaseInfo baseInfo) {
                if (baseInfo == null) {
                    return this;
                }
                this.baseInfo_.set(i9, baseInfo);
                return this;
            }

            public final GuideV1 clear() {
                clearBaseInfo();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                Iterator<BaseInfo> it = getBaseInfoList().iterator();
                int iX = 0;
                while (it.hasNext()) {
                    iX += CodedOutputStreamMicro.x(1, it.next());
                }
                this.cachedSize = iX;
                return iX;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<BaseInfo> it = getBaseInfoList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.v0(1, it.next());
                }
            }
        }

        public static ARGuide parseFrom(b bVar) throws IOException {
            return new ARGuide().m26942mergeFrom(bVar);
        }

        public ARGuide clearGuideV1() {
            this.hasGuideV1 = false;
            this.guideV1_ = null;
            return this;
        }

        public ARGuide clearLegIdx() {
            this.hasLegIdx = false;
            this.legIdx_ = 0;
            return this;
        }

        public ARGuide clearRouteIdx() {
            this.hasRouteIdx = false;
            this.routeIdx_ = 0;
            return this;
        }

        public ARGuide clearVersion() {
            this.hasVersion = false;
            this.version_ = 0;
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public ARGuide m26942mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                if (iH == 0) {
                    break;
                }
                if (iH == 8) {
                    setVersion(bVar.s());
                } else if (iH == 16) {
                    setRouteIdx(bVar.s());
                } else if (iH == 24) {
                    setLegIdx(bVar.s());
                } else if (iH == 34) {
                    GuideV1 guideV1 = new GuideV1();
                    bVar.u(guideV1);
                    setGuideV1(guideV1);
                } else if (!parseUnknownField(bVar, iH)) {
                    break;
                }
            }
            return this;
        }

        public ARGuide setLegIdx(int i9) {
            this.hasLegIdx = true;
            this.legIdx_ = i9;
            return this;
        }

        public ARGuide setRouteIdx(int i9) {
            this.hasRouteIdx = true;
            this.routeIdx_ = i9;
            return this;
        }

        public ARGuide setVersion(int i9) {
            this.hasVersion = true;
            this.version_ = i9;
            return this;
        }

        public static ARGuide parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (ARGuide) new ARGuide().mergeFrom(bArr);
        }

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public GuideV1 getGuideV1() {
            return this.guideV1_;
        }

        public int getLegIdx() {
            return this.legIdx_;
        }

        public int getRouteIdx() {
            return this.routeIdx_;
        }

        public int getVersion() {
            return this.version_;
        }

        public boolean hasGuideV1() {
            return this.hasGuideV1;
        }

        public boolean hasLegIdx() {
            return this.hasLegIdx;
        }

        public boolean hasRouteIdx() {
            return this.hasRouteIdx;
        }

        public boolean hasVersion() {
            return this.hasVersion;
        }

        public ARGuide setGuideV1(GuideV1 guideV1) {
            if (guideV1 == null) {
                return clearGuideV1();
            }
            this.hasGuideV1 = true;
            this.guideV1_ = guideV1;
            return this;
        }

        public final ARGuide clear() {
            clearVersion();
            clearRouteIdx();
            clearLegIdx();
            clearGuideV1();
            this.cachedSize = -1;
            return this;
        }

        public int getSerializedSize() {
            int iX;
            if (hasVersion()) {
                iX = CodedOutputStreamMicro.t(1, getVersion());
            } else {
                iX = 0;
            }
            if (hasRouteIdx()) {
                iX += CodedOutputStreamMicro.t(2, getRouteIdx());
            }
            if (hasLegIdx()) {
                iX += CodedOutputStreamMicro.t(3, getLegIdx());
            }
            if (hasGuideV1()) {
                iX += CodedOutputStreamMicro.x(4, getGuideV1());
            }
            this.cachedSize = iX;
            return iX;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasVersion()) {
                codedOutputStreamMicro.r0(1, getVersion());
            }
            if (hasRouteIdx()) {
                codedOutputStreamMicro.r0(2, getRouteIdx());
            }
            if (hasLegIdx()) {
                codedOutputStreamMicro.r0(3, getLegIdx());
            }
            if (hasGuideV1()) {
                codedOutputStreamMicro.v0(4, getGuideV1());
            }
        }
    }

    public static final class Option extends c {
        public static final int AVOID_JAM_FIELD_NUMBER = 6;
        public static final int DIS_SY_FIELD_NUMBER = 9;
        public static final int END_CITY_FIELD_NUMBER = 8;
        public static final int END_FIELD_NUMBER = 5;
        public static final int EXPTIME_FIELD_NUMBER = 2;
        public static final int REQ_TM_FIELD_NUMBER = 10;
        public static final int SESSIONID_FIELD_NUMBER = 12;
        public static final int SPATH_TYPE_FIELD_NUMBER = 11;
        public static final int START_CITY_FIELD_NUMBER = 7;
        public static final int START_FIELD_NUMBER = 4;
        public static final int SY_FIELD_NUMBER = 3;
        public static final int TOTAL_FIELD_NUMBER = 1;
        private int avoidJam_;
        private int cachedSize;
        private int disSy_;
        private List<EndCity> endCity_;
        private List<End> end_;
        private boolean hasAvoidJam;
        private boolean hasDisSy;
        private boolean hasExptime;
        private boolean hasReqTm;
        private boolean hasSessionid;
        private boolean hasSpathType;
        private boolean hasStart;
        private boolean hasStartCity;
        private boolean hasSy;
        private boolean hasTotal;
        private String reqTm_;
        private String sessionid_;
        private int spathType_;
        private StartCity startCity_;
        private int total_ = 0;
        private String exptime_ = "";
        private int sy_ = 0;
        private Start start_ = null;

        public static final class End extends c {
            public static final int BUILDINGNAME_FIELD_NUMBER = 8;
            public static final int BUILDING_FIELD_NUMBER = 7;
            public static final int BUS_STOP_FIELD_NUMBER = 4;
            public static final int FLOOR_FIELD_NUMBER = 6;
            public static final int FLOOR_INFO_FIELD_NUMBER = 9;
            public static final int INDOOR_LOC_TECH_FIELD_NUMBER = 10;
            public static final int PT_FIELD_NUMBER = 1;
            public static final int RT_BUS_FIELD_NUMBER = 11;
            public static final int SPT_FIELD_NUMBER = 5;
            public static final int UID_FIELD_NUMBER = 3;
            public static final int WD_FIELD_NUMBER = 2;
            private boolean hasBuilding;
            private boolean hasBuildingname;
            private boolean hasBusStop;
            private boolean hasFloor;
            private boolean hasFloorInfo;
            private boolean hasIndoorLocTech;
            private boolean hasPt;
            private boolean hasRtBus;
            private boolean hasUid;
            private boolean hasWd;
            private String pt_ = "";
            private String wd_ = "";
            private String uid_ = "";
            private boolean busStop_ = false;
            private List<Integer> spt_ = Collections.EMPTY_LIST;
            private String floor_ = "";
            private String building_ = "";
            private String buildingname_ = "";
            private String floorInfo_ = "";
            private int indoorLocTech_ = 0;
            private int rtBus_ = 0;
            private int cachedSize = -1;

            public static End parseFrom(b bVar) throws IOException {
                return new End().m26946mergeFrom(bVar);
            }

            public End clearBuilding() {
                this.hasBuilding = false;
                this.building_ = "";
                return this;
            }

            public End clearBuildingname() {
                this.hasBuildingname = false;
                this.buildingname_ = "";
                return this;
            }

            public End clearBusStop() {
                this.hasBusStop = false;
                this.busStop_ = false;
                return this;
            }

            public End clearFloor() {
                this.hasFloor = false;
                this.floor_ = "";
                return this;
            }

            public End clearFloorInfo() {
                this.hasFloorInfo = false;
                this.floorInfo_ = "";
                return this;
            }

            public End clearIndoorLocTech() {
                this.hasIndoorLocTech = false;
                this.indoorLocTech_ = 0;
                return this;
            }

            public End clearPt() {
                this.hasPt = false;
                this.pt_ = "";
                return this;
            }

            public End clearRtBus() {
                this.hasRtBus = false;
                this.rtBus_ = 0;
                return this;
            }

            public End clearUid() {
                this.hasUid = false;
                this.uid_ = "";
                return this;
            }

            public End clearWd() {
                this.hasWd = false;
                this.wd_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public End m26946mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 10:
                            setPt(bVar.G());
                            break;
                        case 18:
                            setWd(bVar.G());
                            break;
                        case 26:
                            setUid(bVar.G());
                            break;
                        case 32:
                            setBusStop(bVar.k());
                            break;
                        case 40:
                            addSpt(bVar.E());
                            break;
                        case 50:
                            setFloor(bVar.G());
                            break;
                        case 58:
                            setBuilding(bVar.G());
                            break;
                        case 66:
                            setBuildingname(bVar.G());
                            break;
                        case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                            setFloorInfo(bVar.G());
                            break;
                        case 80:
                            setIndoorLocTech(bVar.s());
                            break;
                        case 88:
                            setRtBus(bVar.s());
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

            public End setBuilding(String str) {
                this.hasBuilding = true;
                this.building_ = str;
                return this;
            }

            public End setBuildingname(String str) {
                this.hasBuildingname = true;
                this.buildingname_ = str;
                return this;
            }

            public End setBusStop(boolean z9) {
                this.hasBusStop = true;
                this.busStop_ = z9;
                return this;
            }

            public End setFloor(String str) {
                this.hasFloor = true;
                this.floor_ = str;
                return this;
            }

            public End setFloorInfo(String str) {
                this.hasFloorInfo = true;
                this.floorInfo_ = str;
                return this;
            }

            public End setIndoorLocTech(int i9) {
                this.hasIndoorLocTech = true;
                this.indoorLocTech_ = i9;
                return this;
            }

            public End setPt(String str) {
                this.hasPt = true;
                this.pt_ = str;
                return this;
            }

            public End setRtBus(int i9) {
                this.hasRtBus = true;
                this.rtBus_ = i9;
                return this;
            }

            public End setUid(String str) {
                this.hasUid = true;
                this.uid_ = str;
                return this;
            }

            public End setWd(String str) {
                this.hasWd = true;
                this.wd_ = str;
                return this;
            }

            public static End parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (End) new End().mergeFrom(bArr);
            }

            public End addSpt(int i9) {
                if (this.spt_.isEmpty()) {
                    this.spt_ = new ArrayList();
                }
                this.spt_.add(Integer.valueOf(i9));
                return this;
            }

            public End clearSpt() {
                this.spt_ = Collections.EMPTY_LIST;
                return this;
            }

            public String getBuilding() {
                return this.building_;
            }

            public String getBuildingname() {
                return this.buildingname_;
            }

            public boolean getBusStop() {
                return this.busStop_;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getFloor() {
                return this.floor_;
            }

            public String getFloorInfo() {
                return this.floorInfo_;
            }

            public int getIndoorLocTech() {
                return this.indoorLocTech_;
            }

            public String getPt() {
                return this.pt_;
            }

            public int getRtBus() {
                return this.rtBus_;
            }

            public int getSpt(int i9) {
                return this.spt_.get(i9).intValue();
            }

            public int getSptCount() {
                return this.spt_.size();
            }

            public List<Integer> getSptList() {
                return this.spt_;
            }

            public String getUid() {
                return this.uid_;
            }

            public String getWd() {
                return this.wd_;
            }

            public boolean hasBuilding() {
                return this.hasBuilding;
            }

            public boolean hasBuildingname() {
                return this.hasBuildingname;
            }

            public boolean hasBusStop() {
                return this.hasBusStop;
            }

            public boolean hasFloor() {
                return this.hasFloor;
            }

            public boolean hasFloorInfo() {
                return this.hasFloorInfo;
            }

            public boolean hasIndoorLocTech() {
                return this.hasIndoorLocTech;
            }

            public boolean hasPt() {
                return this.hasPt;
            }

            public boolean hasRtBus() {
                return this.hasRtBus;
            }

            public boolean hasUid() {
                return this.hasUid;
            }

            public boolean hasWd() {
                return this.hasWd;
            }

            public End setSpt(int i9, int i10) {
                this.spt_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public final End clear() {
                clearPt();
                clearWd();
                clearUid();
                clearBusStop();
                clearSpt();
                clearFloor();
                clearBuilding();
                clearBuildingname();
                clearFloorInfo();
                clearIndoorLocTech();
                clearRtBus();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iB;
                int iG = 0;
                if (hasPt()) {
                    iB = CodedOutputStreamMicro.J(1, getPt());
                } else {
                    iB = 0;
                }
                if (hasWd()) {
                    iB += CodedOutputStreamMicro.J(2, getWd());
                }
                if (hasUid()) {
                    iB += CodedOutputStreamMicro.J(3, getUid());
                }
                if (hasBusStop()) {
                    iB += CodedOutputStreamMicro.b(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    iG += CodedOutputStreamMicro.G(it.next().intValue());
                }
                int size = iB + iG + getSptList().size();
                if (hasFloor()) {
                    size += CodedOutputStreamMicro.J(6, getFloor());
                }
                if (hasBuilding()) {
                    size += CodedOutputStreamMicro.J(7, getBuilding());
                }
                if (hasBuildingname()) {
                    size += CodedOutputStreamMicro.J(8, getBuildingname());
                }
                if (hasFloorInfo()) {
                    size += CodedOutputStreamMicro.J(9, getFloorInfo());
                }
                if (hasIndoorLocTech()) {
                    size += CodedOutputStreamMicro.t(10, getIndoorLocTech());
                }
                if (hasRtBus()) {
                    size += CodedOutputStreamMicro.t(11, getRtBus());
                }
                this.cachedSize = size;
                return size;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasPt()) {
                    codedOutputStreamMicro.N0(1, getPt());
                }
                if (hasWd()) {
                    codedOutputStreamMicro.N0(2, getWd());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.N0(3, getUid());
                }
                if (hasBusStop()) {
                    codedOutputStreamMicro.Z(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.J0(5, it.next().intValue());
                }
                if (hasFloor()) {
                    codedOutputStreamMicro.N0(6, getFloor());
                }
                if (hasBuilding()) {
                    codedOutputStreamMicro.N0(7, getBuilding());
                }
                if (hasBuildingname()) {
                    codedOutputStreamMicro.N0(8, getBuildingname());
                }
                if (hasFloorInfo()) {
                    codedOutputStreamMicro.N0(9, getFloorInfo());
                }
                if (hasIndoorLocTech()) {
                    codedOutputStreamMicro.r0(10, getIndoorLocTech());
                }
                if (hasRtBus()) {
                    codedOutputStreamMicro.r0(11, getRtBus());
                }
            }
        }

        public static final class EndCity extends c {
            public static final int CNAME_FIELD_NUMBER = 2;
            public static final int CODE_FIELD_NUMBER = 1;
            private boolean hasCname;
            private boolean hasCode;
            private int code_ = 0;
            private String cname_ = "";
            private int cachedSize = -1;

            public static EndCity parseFrom(b bVar) throws IOException {
                return new EndCity().m26947mergeFrom(bVar);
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
            public EndCity m26947mergeFrom(b bVar) throws IOException {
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

        public static final class Start extends c {
            public static final int BUILDINGNAME_FIELD_NUMBER = 8;
            public static final int BUILDING_FIELD_NUMBER = 7;
            public static final int BUS_STOP_FIELD_NUMBER = 4;
            public static final int FLOOR_FIELD_NUMBER = 6;
            public static final int FLOOR_INFO_FIELD_NUMBER = 9;
            public static final int INDOOR_LOC_TECH_FIELD_NUMBER = 10;
            public static final int PT_FIELD_NUMBER = 1;
            public static final int RT_BUS_FIELD_NUMBER = 11;
            public static final int SPT_FIELD_NUMBER = 5;
            public static final int UID_FIELD_NUMBER = 3;
            public static final int WD_FIELD_NUMBER = 2;
            private boolean hasBuilding;
            private boolean hasBuildingname;
            private boolean hasBusStop;
            private boolean hasFloor;
            private boolean hasFloorInfo;
            private boolean hasIndoorLocTech;
            private boolean hasPt;
            private boolean hasRtBus;
            private boolean hasUid;
            private boolean hasWd;
            private String pt_ = "";
            private String wd_ = "";
            private String uid_ = "";
            private boolean busStop_ = false;
            private List<Integer> spt_ = Collections.EMPTY_LIST;
            private String floor_ = "";
            private String building_ = "";
            private String buildingname_ = "";
            private String floorInfo_ = "";
            private int indoorLocTech_ = 0;
            private int rtBus_ = 0;
            private int cachedSize = -1;

            public static Start parseFrom(b bVar) throws IOException {
                return new Start().m26948mergeFrom(bVar);
            }

            public Start clearBuilding() {
                this.hasBuilding = false;
                this.building_ = "";
                return this;
            }

            public Start clearBuildingname() {
                this.hasBuildingname = false;
                this.buildingname_ = "";
                return this;
            }

            public Start clearBusStop() {
                this.hasBusStop = false;
                this.busStop_ = false;
                return this;
            }

            public Start clearFloor() {
                this.hasFloor = false;
                this.floor_ = "";
                return this;
            }

            public Start clearFloorInfo() {
                this.hasFloorInfo = false;
                this.floorInfo_ = "";
                return this;
            }

            public Start clearIndoorLocTech() {
                this.hasIndoorLocTech = false;
                this.indoorLocTech_ = 0;
                return this;
            }

            public Start clearPt() {
                this.hasPt = false;
                this.pt_ = "";
                return this;
            }

            public Start clearRtBus() {
                this.hasRtBus = false;
                this.rtBus_ = 0;
                return this;
            }

            public Start clearUid() {
                this.hasUid = false;
                this.uid_ = "";
                return this;
            }

            public Start clearWd() {
                this.hasWd = false;
                this.wd_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Start m26948mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 10:
                            setPt(bVar.G());
                            break;
                        case 18:
                            setWd(bVar.G());
                            break;
                        case 26:
                            setUid(bVar.G());
                            break;
                        case 32:
                            setBusStop(bVar.k());
                            break;
                        case 40:
                            addSpt(bVar.E());
                            break;
                        case 50:
                            setFloor(bVar.G());
                            break;
                        case 58:
                            setBuilding(bVar.G());
                            break;
                        case 66:
                            setBuildingname(bVar.G());
                            break;
                        case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                            setFloorInfo(bVar.G());
                            break;
                        case 80:
                            setIndoorLocTech(bVar.s());
                            break;
                        case 88:
                            setRtBus(bVar.s());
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

            public Start setBuilding(String str) {
                this.hasBuilding = true;
                this.building_ = str;
                return this;
            }

            public Start setBuildingname(String str) {
                this.hasBuildingname = true;
                this.buildingname_ = str;
                return this;
            }

            public Start setBusStop(boolean z9) {
                this.hasBusStop = true;
                this.busStop_ = z9;
                return this;
            }

            public Start setFloor(String str) {
                this.hasFloor = true;
                this.floor_ = str;
                return this;
            }

            public Start setFloorInfo(String str) {
                this.hasFloorInfo = true;
                this.floorInfo_ = str;
                return this;
            }

            public Start setIndoorLocTech(int i9) {
                this.hasIndoorLocTech = true;
                this.indoorLocTech_ = i9;
                return this;
            }

            public Start setPt(String str) {
                this.hasPt = true;
                this.pt_ = str;
                return this;
            }

            public Start setRtBus(int i9) {
                this.hasRtBus = true;
                this.rtBus_ = i9;
                return this;
            }

            public Start setUid(String str) {
                this.hasUid = true;
                this.uid_ = str;
                return this;
            }

            public Start setWd(String str) {
                this.hasWd = true;
                this.wd_ = str;
                return this;
            }

            public static Start parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Start) new Start().mergeFrom(bArr);
            }

            public Start addSpt(int i9) {
                if (this.spt_.isEmpty()) {
                    this.spt_ = new ArrayList();
                }
                this.spt_.add(Integer.valueOf(i9));
                return this;
            }

            public Start clearSpt() {
                this.spt_ = Collections.EMPTY_LIST;
                return this;
            }

            public String getBuilding() {
                return this.building_;
            }

            public String getBuildingname() {
                return this.buildingname_;
            }

            public boolean getBusStop() {
                return this.busStop_;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getFloor() {
                return this.floor_;
            }

            public String getFloorInfo() {
                return this.floorInfo_;
            }

            public int getIndoorLocTech() {
                return this.indoorLocTech_;
            }

            public String getPt() {
                return this.pt_;
            }

            public int getRtBus() {
                return this.rtBus_;
            }

            public int getSpt(int i9) {
                return this.spt_.get(i9).intValue();
            }

            public int getSptCount() {
                return this.spt_.size();
            }

            public List<Integer> getSptList() {
                return this.spt_;
            }

            public String getUid() {
                return this.uid_;
            }

            public String getWd() {
                return this.wd_;
            }

            public boolean hasBuilding() {
                return this.hasBuilding;
            }

            public boolean hasBuildingname() {
                return this.hasBuildingname;
            }

            public boolean hasBusStop() {
                return this.hasBusStop;
            }

            public boolean hasFloor() {
                return this.hasFloor;
            }

            public boolean hasFloorInfo() {
                return this.hasFloorInfo;
            }

            public boolean hasIndoorLocTech() {
                return this.hasIndoorLocTech;
            }

            public boolean hasPt() {
                return this.hasPt;
            }

            public boolean hasRtBus() {
                return this.hasRtBus;
            }

            public boolean hasUid() {
                return this.hasUid;
            }

            public boolean hasWd() {
                return this.hasWd;
            }

            public Start setSpt(int i9, int i10) {
                this.spt_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public final Start clear() {
                clearPt();
                clearWd();
                clearUid();
                clearBusStop();
                clearSpt();
                clearFloor();
                clearBuilding();
                clearBuildingname();
                clearFloorInfo();
                clearIndoorLocTech();
                clearRtBus();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iB;
                int iG = 0;
                if (hasPt()) {
                    iB = CodedOutputStreamMicro.J(1, getPt());
                } else {
                    iB = 0;
                }
                if (hasWd()) {
                    iB += CodedOutputStreamMicro.J(2, getWd());
                }
                if (hasUid()) {
                    iB += CodedOutputStreamMicro.J(3, getUid());
                }
                if (hasBusStop()) {
                    iB += CodedOutputStreamMicro.b(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    iG += CodedOutputStreamMicro.G(it.next().intValue());
                }
                int size = iB + iG + getSptList().size();
                if (hasFloor()) {
                    size += CodedOutputStreamMicro.J(6, getFloor());
                }
                if (hasBuilding()) {
                    size += CodedOutputStreamMicro.J(7, getBuilding());
                }
                if (hasBuildingname()) {
                    size += CodedOutputStreamMicro.J(8, getBuildingname());
                }
                if (hasFloorInfo()) {
                    size += CodedOutputStreamMicro.J(9, getFloorInfo());
                }
                if (hasIndoorLocTech()) {
                    size += CodedOutputStreamMicro.t(10, getIndoorLocTech());
                }
                if (hasRtBus()) {
                    size += CodedOutputStreamMicro.t(11, getRtBus());
                }
                this.cachedSize = size;
                return size;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasPt()) {
                    codedOutputStreamMicro.N0(1, getPt());
                }
                if (hasWd()) {
                    codedOutputStreamMicro.N0(2, getWd());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.N0(3, getUid());
                }
                if (hasBusStop()) {
                    codedOutputStreamMicro.Z(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.J0(5, it.next().intValue());
                }
                if (hasFloor()) {
                    codedOutputStreamMicro.N0(6, getFloor());
                }
                if (hasBuilding()) {
                    codedOutputStreamMicro.N0(7, getBuilding());
                }
                if (hasBuildingname()) {
                    codedOutputStreamMicro.N0(8, getBuildingname());
                }
                if (hasFloorInfo()) {
                    codedOutputStreamMicro.N0(9, getFloorInfo());
                }
                if (hasIndoorLocTech()) {
                    codedOutputStreamMicro.r0(10, getIndoorLocTech());
                }
                if (hasRtBus()) {
                    codedOutputStreamMicro.r0(11, getRtBus());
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
                return new StartCity().m26949mergeFrom(bVar);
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
            public StartCity m26949mergeFrom(b bVar) throws IOException {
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
            return new Option().m26945mergeFrom(bVar);
        }

        public Option clearAvoidJam() {
            this.hasAvoidJam = false;
            this.avoidJam_ = 0;
            return this;
        }

        public Option clearDisSy() {
            this.hasDisSy = false;
            this.disSy_ = 0;
            return this;
        }

        public Option clearExptime() {
            this.hasExptime = false;
            this.exptime_ = "";
            return this;
        }

        public Option clearReqTm() {
            this.hasReqTm = false;
            this.reqTm_ = "";
            return this;
        }

        public Option clearSessionid() {
            this.hasSessionid = false;
            this.sessionid_ = "";
            return this;
        }

        public Option clearSpathType() {
            this.hasSpathType = false;
            this.spathType_ = 0;
            return this;
        }

        public Option clearStart() {
            this.hasStart = false;
            this.start_ = null;
            return this;
        }

        public Option clearStartCity() {
            this.hasStartCity = false;
            this.startCity_ = null;
            return this;
        }

        public Option clearSy() {
            this.hasSy = false;
            this.sy_ = 0;
            return this;
        }

        public Option clearTotal() {
            this.hasTotal = false;
            this.total_ = 0;
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public Option m26945mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                switch (iH) {
                    case 0:
                        break;
                    case 8:
                        setTotal(bVar.s());
                        break;
                    case 18:
                        setExptime(bVar.G());
                        break;
                    case 24:
                        setSy(bVar.s());
                        break;
                    case 34:
                        Start start = new Start();
                        bVar.u(start);
                        setStart(start);
                        break;
                    case 42:
                        End end = new End();
                        bVar.u(end);
                        addEnd(end);
                        break;
                    case 48:
                        setAvoidJam(bVar.s());
                        break;
                    case 58:
                        StartCity startCity = new StartCity();
                        bVar.u(startCity);
                        setStartCity(startCity);
                        break;
                    case 66:
                        EndCity endCity = new EndCity();
                        bVar.u(endCity);
                        addEndCity(endCity);
                        break;
                    case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                        setDisSy(bVar.s());
                        break;
                    case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                        setReqTm(bVar.G());
                        break;
                    case 88:
                        setSpathType(bVar.s());
                        break;
                    case 98:
                        setSessionid(bVar.G());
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

        public Option setAvoidJam(int i9) {
            this.hasAvoidJam = true;
            this.avoidJam_ = i9;
            return this;
        }

        public Option setDisSy(int i9) {
            this.hasDisSy = true;
            this.disSy_ = i9;
            return this;
        }

        public Option setExptime(String str) {
            this.hasExptime = true;
            this.exptime_ = str;
            return this;
        }

        public Option setReqTm(String str) {
            this.hasReqTm = true;
            this.reqTm_ = str;
            return this;
        }

        public Option setSessionid(String str) {
            this.hasSessionid = true;
            this.sessionid_ = str;
            return this;
        }

        public Option setSpathType(int i9) {
            this.hasSpathType = true;
            this.spathType_ = i9;
            return this;
        }

        public Option setSy(int i9) {
            this.hasSy = true;
            this.sy_ = i9;
            return this;
        }

        public Option setTotal(int i9) {
            this.hasTotal = true;
            this.total_ = i9;
            return this;
        }

        public static Option parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (Option) new Option().mergeFrom(bArr);
        }

        public Option addEnd(End end) {
            if (end == null) {
                return this;
            }
            if (this.end_.isEmpty()) {
                this.end_ = new ArrayList();
            }
            this.end_.add(end);
            return this;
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

        public Option clearEnd() {
            this.end_ = Collections.EMPTY_LIST;
            return this;
        }

        public Option clearEndCity() {
            this.endCity_ = Collections.EMPTY_LIST;
            return this;
        }

        public int getAvoidJam() {
            return this.avoidJam_;
        }

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public int getDisSy() {
            return this.disSy_;
        }

        public End getEnd(int i9) {
            return this.end_.get(i9);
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

        public int getEndCount() {
            return this.end_.size();
        }

        public List<End> getEndList() {
            return this.end_;
        }

        public String getExptime() {
            return this.exptime_;
        }

        public String getReqTm() {
            return this.reqTm_;
        }

        public String getSessionid() {
            return this.sessionid_;
        }

        public int getSpathType() {
            return this.spathType_;
        }

        public Start getStart() {
            return this.start_;
        }

        public StartCity getStartCity() {
            return this.startCity_;
        }

        public int getSy() {
            return this.sy_;
        }

        public int getTotal() {
            return this.total_;
        }

        public boolean hasAvoidJam() {
            return this.hasAvoidJam;
        }

        public boolean hasDisSy() {
            return this.hasDisSy;
        }

        public boolean hasExptime() {
            return this.hasExptime;
        }

        public boolean hasReqTm() {
            return this.hasReqTm;
        }

        public boolean hasSessionid() {
            return this.hasSessionid;
        }

        public boolean hasSpathType() {
            return this.hasSpathType;
        }

        public boolean hasStart() {
            return this.hasStart;
        }

        public boolean hasStartCity() {
            return this.hasStartCity;
        }

        public boolean hasSy() {
            return this.hasSy;
        }

        public boolean hasTotal() {
            return this.hasTotal;
        }

        public Option setEnd(int i9, End end) {
            if (end == null) {
                return this;
            }
            this.end_.set(i9, end);
            return this;
        }

        public Option setEndCity(int i9, EndCity endCity) {
            if (endCity == null) {
                return this;
            }
            this.endCity_.set(i9, endCity);
            return this;
        }

        public Option setStart(Start start) {
            if (start == null) {
                return clearStart();
            }
            this.hasStart = true;
            this.start_ = start;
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
            this.end_ = list;
            this.avoidJam_ = 0;
            this.startCity_ = null;
            this.endCity_ = list;
            this.disSy_ = 0;
            this.reqTm_ = "";
            this.spathType_ = 0;
            this.sessionid_ = "";
            this.cachedSize = -1;
        }

        public final Option clear() {
            clearTotal();
            clearExptime();
            clearSy();
            clearStart();
            clearEnd();
            clearAvoidJam();
            clearStartCity();
            clearEndCity();
            clearDisSy();
            clearReqTm();
            clearSpathType();
            clearSessionid();
            this.cachedSize = -1;
            return this;
        }

        public int getSerializedSize() {
            int iJ;
            if (hasTotal()) {
                iJ = CodedOutputStreamMicro.t(1, getTotal());
            } else {
                iJ = 0;
            }
            if (hasExptime()) {
                iJ += CodedOutputStreamMicro.J(2, getExptime());
            }
            if (hasSy()) {
                iJ += CodedOutputStreamMicro.t(3, getSy());
            }
            if (hasStart()) {
                iJ += CodedOutputStreamMicro.x(4, getStart());
            }
            Iterator<End> it = getEndList().iterator();
            while (it.hasNext()) {
                iJ += CodedOutputStreamMicro.x(5, it.next());
            }
            if (hasAvoidJam()) {
                iJ += CodedOutputStreamMicro.t(6, getAvoidJam());
            }
            if (hasStartCity()) {
                iJ += CodedOutputStreamMicro.x(7, getStartCity());
            }
            Iterator<EndCity> it2 = getEndCityList().iterator();
            while (it2.hasNext()) {
                iJ += CodedOutputStreamMicro.x(8, it2.next());
            }
            if (hasDisSy()) {
                iJ += CodedOutputStreamMicro.t(9, getDisSy());
            }
            if (hasReqTm()) {
                iJ += CodedOutputStreamMicro.J(10, getReqTm());
            }
            if (hasSpathType()) {
                iJ += CodedOutputStreamMicro.t(11, getSpathType());
            }
            if (hasSessionid()) {
                iJ += CodedOutputStreamMicro.J(12, getSessionid());
            }
            this.cachedSize = iJ;
            return iJ;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasTotal()) {
                codedOutputStreamMicro.r0(1, getTotal());
            }
            if (hasExptime()) {
                codedOutputStreamMicro.N0(2, getExptime());
            }
            if (hasSy()) {
                codedOutputStreamMicro.r0(3, getSy());
            }
            if (hasStart()) {
                codedOutputStreamMicro.v0(4, getStart());
            }
            Iterator<End> it = getEndList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.v0(5, it.next());
            }
            if (hasAvoidJam()) {
                codedOutputStreamMicro.r0(6, getAvoidJam());
            }
            if (hasStartCity()) {
                codedOutputStreamMicro.v0(7, getStartCity());
            }
            Iterator<EndCity> it2 = getEndCityList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.v0(8, it2.next());
            }
            if (hasDisSy()) {
                codedOutputStreamMicro.r0(9, getDisSy());
            }
            if (hasReqTm()) {
                codedOutputStreamMicro.N0(10, getReqTm());
            }
            if (hasSpathType()) {
                codedOutputStreamMicro.r0(11, getSpathType());
            }
            if (hasSessionid()) {
                codedOutputStreamMicro.N0(12, getSessionid());
            }
        }
    }

    public static final class Routes extends c {
        public static final int CLIMB_FIELD_NUMBER = 2;
        public static final int GUIDE_INFO_FIELD_NUMBER = 8;
        public static final int LEGS_FIELD_NUMBER = 1;
        public static final int MS_INFO_FIELD_NUMBER = 6;
        public static final int OTHERINFO_FIELD_NUMBER = 4;
        public static final int PLCY_INFO_FIELD_NUMBER = 5;
        public static final int ROUTE_IDF_FIELD_NUMBER = 7;
        public static final int TIP_FIELD_NUMBER = 3;
        public static final int UGC_INFO_FIELD_NUMBER = 9;
        private int cachedSize;
        private Climb climb_;
        private List<Guideinfo> guideInfo_;
        private boolean hasClimb;
        private boolean hasOtherinfo;
        private boolean hasPlcyInfo;
        private boolean hasRouteIdf;
        private boolean hasTip;
        private List<Legs> legs_;
        private List<Milestone> msInfo_;
        private OtherInfo otherinfo_;
        private PolicyInfo plcyInfo_;
        private String routeIdf_;
        private Tip tip_;
        private List<UgcInfo> ugcInfo_;

        public static final class Climb extends c {
            public static final int CLIMB_HEIGHT_FIELD_NUMBER = 3;
            public static final int DOWN_DIS_FIELD_NUMBER = 2;
            public static final int UP_DIS_FIELD_NUMBER = 1;
            private boolean hasClimbHeight;
            private boolean hasDownDis;
            private boolean hasUpDis;
            private int upDis_ = 0;
            private int downDis_ = 0;
            private int climbHeight_ = 0;
            private int cachedSize = -1;

            public static Climb parseFrom(b bVar) throws IOException {
                return new Climb().m26951mergeFrom(bVar);
            }

            public Climb clearClimbHeight() {
                this.hasClimbHeight = false;
                this.climbHeight_ = 0;
                return this;
            }

            public Climb clearDownDis() {
                this.hasDownDis = false;
                this.downDis_ = 0;
                return this;
            }

            public Climb clearUpDis() {
                this.hasUpDis = false;
                this.upDis_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Climb m26951mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setUpDis(bVar.s());
                    } else if (iH == 16) {
                        setDownDis(bVar.s());
                    } else if (iH == 24) {
                        setClimbHeight(bVar.s());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public Climb setClimbHeight(int i9) {
                this.hasClimbHeight = true;
                this.climbHeight_ = i9;
                return this;
            }

            public Climb setDownDis(int i9) {
                this.hasDownDis = true;
                this.downDis_ = i9;
                return this;
            }

            public Climb setUpDis(int i9) {
                this.hasUpDis = true;
                this.upDis_ = i9;
                return this;
            }

            public static Climb parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Climb) new Climb().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getClimbHeight() {
                return this.climbHeight_;
            }

            public int getDownDis() {
                return this.downDis_;
            }

            public int getUpDis() {
                return this.upDis_;
            }

            public boolean hasClimbHeight() {
                return this.hasClimbHeight;
            }

            public boolean hasDownDis() {
                return this.hasDownDis;
            }

            public boolean hasUpDis() {
                return this.hasUpDis;
            }

            public final Climb clear() {
                clearUpDis();
                clearDownDis();
                clearClimbHeight();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iT;
                if (hasUpDis()) {
                    iT = CodedOutputStreamMicro.t(1, getUpDis());
                } else {
                    iT = 0;
                }
                if (hasDownDis()) {
                    iT += CodedOutputStreamMicro.t(2, getDownDis());
                }
                if (hasClimbHeight()) {
                    iT += CodedOutputStreamMicro.t(3, getClimbHeight());
                }
                this.cachedSize = iT;
                return iT;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasUpDis()) {
                    codedOutputStreamMicro.r0(1, getUpDis());
                }
                if (hasDownDis()) {
                    codedOutputStreamMicro.r0(2, getDownDis());
                }
                if (hasClimbHeight()) {
                    codedOutputStreamMicro.r0(3, getClimbHeight());
                }
            }
        }

        public static final class Guideinfo extends c {
            public static final int GUIDE_STR_FIELD_NUMBER = 2;
            public static final int TYPE_FIELD_NUMBER = 1;
            private boolean hasGuideStr;
            private boolean hasType;
            private int type_ = 0;
            private String guideStr_ = "";
            private int cachedSize = -1;

            public static Guideinfo parseFrom(b bVar) throws IOException {
                return new Guideinfo().m26952mergeFrom(bVar);
            }

            public Guideinfo clearGuideStr() {
                this.hasGuideStr = false;
                this.guideStr_ = "";
                return this;
            }

            public Guideinfo clearType() {
                this.hasType = false;
                this.type_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Guideinfo m26952mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setType(bVar.s());
                    } else if (iH == 18) {
                        setGuideStr(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public Guideinfo setGuideStr(String str) {
                this.hasGuideStr = true;
                this.guideStr_ = str;
                return this;
            }

            public Guideinfo setType(int i9) {
                this.hasType = true;
                this.type_ = i9;
                return this;
            }

            public static Guideinfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Guideinfo) new Guideinfo().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getGuideStr() {
                return this.guideStr_;
            }

            public int getType() {
                return this.type_;
            }

            public boolean hasGuideStr() {
                return this.hasGuideStr;
            }

            public boolean hasType() {
                return this.hasType;
            }

            public final Guideinfo clear() {
                clearType();
                clearGuideStr();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                if (hasType()) {
                    iJ = CodedOutputStreamMicro.t(1, getType());
                } else {
                    iJ = 0;
                }
                if (hasGuideStr()) {
                    iJ += CodedOutputStreamMicro.J(2, getGuideStr());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasType()) {
                    codedOutputStreamMicro.r0(1, getType());
                }
                if (hasGuideStr()) {
                    codedOutputStreamMicro.N0(2, getGuideStr());
                }
            }
        }

        public static final class Legs extends c {
            public static final int CONNECTED_POIS_FIELD_NUMBER = 11;
            public static final int DISTANCE_FIELD_NUMBER = 5;
            public static final int DURATION_FIELD_NUMBER = 6;
            public static final int END_ADDRESS_FIELD_NUMBER = 4;
            public static final int END_DIST_FIELD_NUMBER = 9;
            public static final int LEG_LINKED_FIELD_NUMBER = 12;
            public static final int SEND_LOCATION_FIELD_NUMBER = 2;
            public static final int SIDE_FIELD_NUMBER = 7;
            public static final int SSTART_LOCATION_FIELD_NUMBER = 1;
            public static final int START_ADDRESS_FIELD_NUMBER = 3;
            public static final int START_DIST_FIELD_NUMBER = 8;
            public static final int STEPS_FIELD_NUMBER = 10;
            private int cachedSize;
            private List<ConnectedPois> connectedPois_;
            private int distance_;
            private int duration_;
            private String endAddress_;
            private int endDist_;
            private boolean hasDistance;
            private boolean hasDuration;
            private boolean hasEndAddress;
            private boolean hasEndDist;
            private boolean hasLegLinked;
            private boolean hasSide;
            private boolean hasStartAddress;
            private boolean hasStartDist;
            private LegLinked legLinked_;
            private List<Integer> sendLocation_;
            private int side_;
            private List<Integer> sstartLocation_;
            private String startAddress_;
            private int startDist_;
            private List<Steps> steps_;

            public static final class ConnectedPois extends c {
                public static final int BUILDING_FIELD_NUMBER = 6;
                public static final int FLOOR_FIELD_NUMBER = 5;
                public static final int INFO_FIELD_NUMBER = 3;
                public static final int LOCATION_FIELD_NUMBER = 4;
                public static final int TYPE_DIR_FIELD_NUMBER = 2;
                public static final int TYPE_FIELD_NUMBER = 1;
                private boolean hasBuilding;
                private boolean hasFloor;
                private boolean hasInfo;
                private boolean hasType;
                private boolean hasTypeDir;
                private int type_ = 0;
                private int typeDir_ = 0;
                private String info_ = "";
                private List<Integer> location_ = Collections.EMPTY_LIST;
                private String floor_ = "";
                private String building_ = "";
                private int cachedSize = -1;

                public static ConnectedPois parseFrom(b bVar) throws IOException {
                    return new ConnectedPois().m26954mergeFrom(bVar);
                }

                public ConnectedPois clearBuilding() {
                    this.hasBuilding = false;
                    this.building_ = "";
                    return this;
                }

                public ConnectedPois clearFloor() {
                    this.hasFloor = false;
                    this.floor_ = "";
                    return this;
                }

                public ConnectedPois clearInfo() {
                    this.hasInfo = false;
                    this.info_ = "";
                    return this;
                }

                public ConnectedPois clearType() {
                    this.hasType = false;
                    this.type_ = 0;
                    return this;
                }

                public ConnectedPois clearTypeDir() {
                    this.hasTypeDir = false;
                    this.typeDir_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public ConnectedPois m26954mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setType(bVar.s());
                        } else if (iH == 16) {
                            setTypeDir(bVar.s());
                        } else if (iH == 26) {
                            setInfo(bVar.G());
                        } else if (iH == 32) {
                            addLocation(bVar.s());
                        } else if (iH == 42) {
                            setFloor(bVar.G());
                        } else if (iH == 50) {
                            setBuilding(bVar.G());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public ConnectedPois setBuilding(String str) {
                    this.hasBuilding = true;
                    this.building_ = str;
                    return this;
                }

                public ConnectedPois setFloor(String str) {
                    this.hasFloor = true;
                    this.floor_ = str;
                    return this;
                }

                public ConnectedPois setInfo(String str) {
                    this.hasInfo = true;
                    this.info_ = str;
                    return this;
                }

                public ConnectedPois setType(int i9) {
                    this.hasType = true;
                    this.type_ = i9;
                    return this;
                }

                public ConnectedPois setTypeDir(int i9) {
                    this.hasTypeDir = true;
                    this.typeDir_ = i9;
                    return this;
                }

                public static ConnectedPois parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ConnectedPois) new ConnectedPois().mergeFrom(bArr);
                }

                public ConnectedPois addLocation(int i9) {
                    if (this.location_.isEmpty()) {
                        this.location_ = new ArrayList();
                    }
                    this.location_.add(Integer.valueOf(i9));
                    return this;
                }

                public ConnectedPois clearLocation() {
                    this.location_ = Collections.EMPTY_LIST;
                    return this;
                }

                public String getBuilding() {
                    return this.building_;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public String getFloor() {
                    return this.floor_;
                }

                public String getInfo() {
                    return this.info_;
                }

                public int getLocation(int i9) {
                    return this.location_.get(i9).intValue();
                }

                public int getLocationCount() {
                    return this.location_.size();
                }

                public List<Integer> getLocationList() {
                    return this.location_;
                }

                public int getType() {
                    return this.type_;
                }

                public int getTypeDir() {
                    return this.typeDir_;
                }

                public boolean hasBuilding() {
                    return this.hasBuilding;
                }

                public boolean hasFloor() {
                    return this.hasFloor;
                }

                public boolean hasInfo() {
                    return this.hasInfo;
                }

                public boolean hasType() {
                    return this.hasType;
                }

                public boolean hasTypeDir() {
                    return this.hasTypeDir;
                }

                public ConnectedPois setLocation(int i9, int i10) {
                    this.location_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public final ConnectedPois clear() {
                    clearType();
                    clearTypeDir();
                    clearInfo();
                    clearLocation();
                    clearFloor();
                    clearBuilding();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iJ;
                    int iU = 0;
                    if (hasType()) {
                        iJ = CodedOutputStreamMicro.t(1, getType());
                    } else {
                        iJ = 0;
                    }
                    if (hasTypeDir()) {
                        iJ += CodedOutputStreamMicro.t(2, getTypeDir());
                    }
                    if (hasInfo()) {
                        iJ += CodedOutputStreamMicro.J(3, getInfo());
                    }
                    Iterator<Integer> it = getLocationList().iterator();
                    while (it.hasNext()) {
                        iU += CodedOutputStreamMicro.u(it.next().intValue());
                    }
                    int size = iJ + iU + getLocationList().size();
                    if (hasFloor()) {
                        size += CodedOutputStreamMicro.J(5, getFloor());
                    }
                    if (hasBuilding()) {
                        size += CodedOutputStreamMicro.J(6, getBuilding());
                    }
                    this.cachedSize = size;
                    return size;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasType()) {
                        codedOutputStreamMicro.r0(1, getType());
                    }
                    if (hasTypeDir()) {
                        codedOutputStreamMicro.r0(2, getTypeDir());
                    }
                    if (hasInfo()) {
                        codedOutputStreamMicro.N0(3, getInfo());
                    }
                    Iterator<Integer> it = getLocationList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.r0(4, it.next().intValue());
                    }
                    if (hasFloor()) {
                        codedOutputStreamMicro.N0(5, getFloor());
                    }
                    if (hasBuilding()) {
                        codedOutputStreamMicro.N0(6, getBuilding());
                    }
                }
            }

            public static final class LegLinked extends c {
                public static final int NEXT_FIELD_NUMBER = 2;
                public static final int PREV_FIELD_NUMBER = 1;
                private boolean hasNext;
                private boolean hasPrev;
                private int prev_ = 0;
                private int next_ = 0;
                private int cachedSize = -1;

                public static LegLinked parseFrom(b bVar) throws IOException {
                    return new LegLinked().m26955mergeFrom(bVar);
                }

                public LegLinked clearNext() {
                    this.hasNext = false;
                    this.next_ = 0;
                    return this;
                }

                public LegLinked clearPrev() {
                    this.hasPrev = false;
                    this.prev_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public LegLinked m26955mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setPrev(bVar.s());
                        } else if (iH == 16) {
                            setNext(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public LegLinked setNext(int i9) {
                    this.hasNext = true;
                    this.next_ = i9;
                    return this;
                }

                public LegLinked setPrev(int i9) {
                    this.hasPrev = true;
                    this.prev_ = i9;
                    return this;
                }

                public static LegLinked parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (LegLinked) new LegLinked().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getNext() {
                    return this.next_;
                }

                public int getPrev() {
                    return this.prev_;
                }

                public boolean hasNext() {
                    return this.hasNext;
                }

                public boolean hasPrev() {
                    return this.hasPrev;
                }

                public final LegLinked clear() {
                    clearPrev();
                    clearNext();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasPrev()) {
                        iT = CodedOutputStreamMicro.t(1, getPrev());
                    } else {
                        iT = 0;
                    }
                    if (hasNext()) {
                        iT += CodedOutputStreamMicro.t(2, getNext());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasPrev()) {
                        codedOutputStreamMicro.r0(1, getPrev());
                    }
                    if (hasNext()) {
                        codedOutputStreamMicro.r0(2, getNext());
                    }
                }
            }

            public static final class Steps extends c {
                public static final int CIRCLE_ROAD_FIELD_NUMBER = 9;
                public static final int CLOUD_GUIDE_V1_FIELD_NUMBER = 24;
                public static final int CLOUD_GUIDE_V2_FIELD_NUMBER = 25;
                public static final int DIRECTION_FIELD_NUMBER = 15;
                public static final int DISTANCE_FIELD_NUMBER = 11;
                public static final int DURATION_FIELD_NUMBER = 12;
                public static final int FIRST_LINK_END_INDEX_FIELD_NUMBER = 5;
                public static final int GUIDE_TYPE_FIELD_NUMBER = 26;
                public static final int HAS_PANID_FIELD_NUMBER = 16;
                public static final int INSTRUCTIONS_FIELD_NUMBER = 2;
                public static final int LIGHT_FIELD_NUMBER = 8;
                public static final int LINKS_FIELD_NUMBER = 13;
                public static final int NAME_FIELD_NUMBER = 4;
                public static final int POIREF_POIS_FIELD_NUMBER = 23;
                public static final int POIS_FIELD_NUMBER = 14;
                public static final int ROAD_WIDTH_FIELD_NUMBER = 10;
                public static final int SEND_LOCATION_FIELD_NUMBER = 18;
                public static final int SPATH_4_NAVI_FIELD_NUMBER = 21;
                public static final int SPATH_FIELD_NUMBER = 1;
                public static final int SSTART_LOCATION_FIELD_NUMBER = 17;
                public static final int STEP_STATUS_FIELD_NUMBER = 22;
                public static final int STRAFFICMARK_LOC_FIELD_NUMBER = 19;
                public static final int TRAFFIC_TYPE_FIELD_NUMBER = 20;
                public static final int TURN_TYPE_FIELD_NUMBER = 6;
                public static final int TYPE_FIELD_NUMBER = 3;
                public static final int WALK_TYPE_FIELD_NUMBER = 7;
                private int cachedSize;
                private int circleRoad_;
                private List<DetailGuideInfoV1> cloudGuideV1_;
                private List<DetailGuideInfoV2> cloudGuideV2_;
                private int direction_;
                private int distance_;
                private int duration_;
                private int firstLinkEndIndex_;
                private int guideType_;
                private boolean hasCircleRoad;
                private boolean hasDirection;
                private boolean hasDistance;
                private boolean hasDuration;
                private boolean hasFirstLinkEndIndex;
                private boolean hasGuideType;
                private boolean hasHasPanid;
                private boolean hasInstructions;
                private boolean hasLight;
                private boolean hasName;
                private int hasPanid_;
                private boolean hasRoadWidth;
                private boolean hasStepStatus;
                private boolean hasTrafficType;
                private boolean hasTurnType;
                private boolean hasType;
                private boolean hasWalkType;
                private String instructions_;
                private int light_;
                private List<Links> links_;
                private String name_;
                private List<Pois> poirefPois_;
                private List<Pois> pois_;
                private int roadWidth_;
                private List<Integer> sendLocation_;
                private List<Integer> spath4Navi_;
                private List<Integer> spath_;
                private List<Integer> sstartLocation_;
                private int stepStatus_;
                private List<Integer> strafficmarkLoc_;
                private int trafficType_;
                private int turnType_;
                private int type_;
                private int walkType_;

                public static final class DetailGuideInfoV1 extends c {
                    public static final int ADD_DIST_FIELD_NUMBER = 1;
                    public static final int AFTER_DIST_FIELD_NUMBER = 6;
                    public static final int BROADCAST_CONTENT_FIELD_NUMBER = 3;
                    public static final int BROADCAST_CONTENT_TYPE_FIELD_NUMBER = 2;
                    public static final int CIRCLE_ROAD_FIELD_NUMBER = 10;
                    public static final int NOTIFY_NPC_FIELD_NUMBER = 7;
                    public static final int PRE_DIST_FIELD_NUMBER = 5;
                    public static final int PRIOROTY_FIELD_NUMBER = 4;
                    public static final int TURN_TYPE_FIELD_NUMBER = 8;
                    public static final int WALK_TYPE_FIELD_NUMBER = 9;
                    private boolean hasAddDist;
                    private boolean hasAfterDist;
                    private boolean hasBroadcastContent;
                    private boolean hasBroadcastContentType;
                    private boolean hasCircleRoad;
                    private boolean hasNotifyNpc;
                    private boolean hasPreDist;
                    private boolean hasPrioroty;
                    private boolean hasTurnType;
                    private boolean hasWalkType;
                    private int addDist_ = 0;
                    private int broadcastContentType_ = 0;
                    private String broadcastContent_ = "";
                    private int prioroty_ = 0;
                    private int preDist_ = 0;
                    private int afterDist_ = 0;
                    private int notifyNpc_ = 0;
                    private int turnType_ = 0;
                    private int walkType_ = 0;
                    private int circleRoad_ = 0;
                    private int cachedSize = -1;

                    public static DetailGuideInfoV1 parseFrom(b bVar) throws IOException {
                        return new DetailGuideInfoV1().m26957mergeFrom(bVar);
                    }

                    public DetailGuideInfoV1 clearAddDist() {
                        this.hasAddDist = false;
                        this.addDist_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV1 clearAfterDist() {
                        this.hasAfterDist = false;
                        this.afterDist_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV1 clearBroadcastContent() {
                        this.hasBroadcastContent = false;
                        this.broadcastContent_ = "";
                        return this;
                    }

                    public DetailGuideInfoV1 clearBroadcastContentType() {
                        this.hasBroadcastContentType = false;
                        this.broadcastContentType_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV1 clearCircleRoad() {
                        this.hasCircleRoad = false;
                        this.circleRoad_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV1 clearNotifyNpc() {
                        this.hasNotifyNpc = false;
                        this.notifyNpc_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV1 clearPreDist() {
                        this.hasPreDist = false;
                        this.preDist_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV1 clearPrioroty() {
                        this.hasPrioroty = false;
                        this.prioroty_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV1 clearTurnType() {
                        this.hasTurnType = false;
                        this.turnType_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV1 clearWalkType() {
                        this.hasWalkType = false;
                        this.walkType_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public DetailGuideInfoV1 m26957mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            switch (iH) {
                                case 0:
                                    break;
                                case 8:
                                    setAddDist(bVar.s());
                                    break;
                                case 16:
                                    setBroadcastContentType(bVar.s());
                                    break;
                                case 26:
                                    setBroadcastContent(bVar.G());
                                    break;
                                case 32:
                                    setPrioroty(bVar.s());
                                    break;
                                case 40:
                                    setPreDist(bVar.s());
                                    break;
                                case 48:
                                    setAfterDist(bVar.s());
                                    break;
                                case 56:
                                    setNotifyNpc(bVar.s());
                                    break;
                                case 64:
                                    setTurnType(bVar.s());
                                    break;
                                case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                                    setWalkType(bVar.s());
                                    break;
                                case 80:
                                    setCircleRoad(bVar.s());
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

                    public DetailGuideInfoV1 setAddDist(int i9) {
                        this.hasAddDist = true;
                        this.addDist_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV1 setAfterDist(int i9) {
                        this.hasAfterDist = true;
                        this.afterDist_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV1 setBroadcastContent(String str) {
                        this.hasBroadcastContent = true;
                        this.broadcastContent_ = str;
                        return this;
                    }

                    public DetailGuideInfoV1 setBroadcastContentType(int i9) {
                        this.hasBroadcastContentType = true;
                        this.broadcastContentType_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV1 setCircleRoad(int i9) {
                        this.hasCircleRoad = true;
                        this.circleRoad_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV1 setNotifyNpc(int i9) {
                        this.hasNotifyNpc = true;
                        this.notifyNpc_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV1 setPreDist(int i9) {
                        this.hasPreDist = true;
                        this.preDist_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV1 setPrioroty(int i9) {
                        this.hasPrioroty = true;
                        this.prioroty_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV1 setTurnType(int i9) {
                        this.hasTurnType = true;
                        this.turnType_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV1 setWalkType(int i9) {
                        this.hasWalkType = true;
                        this.walkType_ = i9;
                        return this;
                    }

                    public static DetailGuideInfoV1 parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (DetailGuideInfoV1) new DetailGuideInfoV1().mergeFrom(bArr);
                    }

                    public int getAddDist() {
                        return this.addDist_;
                    }

                    public int getAfterDist() {
                        return this.afterDist_;
                    }

                    public String getBroadcastContent() {
                        return this.broadcastContent_;
                    }

                    public int getBroadcastContentType() {
                        return this.broadcastContentType_;
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getCircleRoad() {
                        return this.circleRoad_;
                    }

                    public int getNotifyNpc() {
                        return this.notifyNpc_;
                    }

                    public int getPreDist() {
                        return this.preDist_;
                    }

                    public int getPrioroty() {
                        return this.prioroty_;
                    }

                    public int getTurnType() {
                        return this.turnType_;
                    }

                    public int getWalkType() {
                        return this.walkType_;
                    }

                    public boolean hasAddDist() {
                        return this.hasAddDist;
                    }

                    public boolean hasAfterDist() {
                        return this.hasAfterDist;
                    }

                    public boolean hasBroadcastContent() {
                        return this.hasBroadcastContent;
                    }

                    public boolean hasBroadcastContentType() {
                        return this.hasBroadcastContentType;
                    }

                    public boolean hasCircleRoad() {
                        return this.hasCircleRoad;
                    }

                    public boolean hasNotifyNpc() {
                        return this.hasNotifyNpc;
                    }

                    public boolean hasPreDist() {
                        return this.hasPreDist;
                    }

                    public boolean hasPrioroty() {
                        return this.hasPrioroty;
                    }

                    public boolean hasTurnType() {
                        return this.hasTurnType;
                    }

                    public boolean hasWalkType() {
                        return this.hasWalkType;
                    }

                    public final DetailGuideInfoV1 clear() {
                        clearAddDist();
                        clearBroadcastContentType();
                        clearBroadcastContent();
                        clearPrioroty();
                        clearPreDist();
                        clearAfterDist();
                        clearNotifyNpc();
                        clearTurnType();
                        clearWalkType();
                        clearCircleRoad();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iT;
                        if (hasAddDist()) {
                            iT = CodedOutputStreamMicro.t(1, getAddDist());
                        } else {
                            iT = 0;
                        }
                        if (hasBroadcastContentType()) {
                            iT += CodedOutputStreamMicro.t(2, getBroadcastContentType());
                        }
                        if (hasBroadcastContent()) {
                            iT += CodedOutputStreamMicro.J(3, getBroadcastContent());
                        }
                        if (hasPrioroty()) {
                            iT += CodedOutputStreamMicro.t(4, getPrioroty());
                        }
                        if (hasPreDist()) {
                            iT += CodedOutputStreamMicro.t(5, getPreDist());
                        }
                        if (hasAfterDist()) {
                            iT += CodedOutputStreamMicro.t(6, getAfterDist());
                        }
                        if (hasNotifyNpc()) {
                            iT += CodedOutputStreamMicro.t(7, getNotifyNpc());
                        }
                        if (hasTurnType()) {
                            iT += CodedOutputStreamMicro.t(8, getTurnType());
                        }
                        if (hasWalkType()) {
                            iT += CodedOutputStreamMicro.t(9, getWalkType());
                        }
                        if (hasCircleRoad()) {
                            iT += CodedOutputStreamMicro.t(10, getCircleRoad());
                        }
                        this.cachedSize = iT;
                        return iT;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasAddDist()) {
                            codedOutputStreamMicro.r0(1, getAddDist());
                        }
                        if (hasBroadcastContentType()) {
                            codedOutputStreamMicro.r0(2, getBroadcastContentType());
                        }
                        if (hasBroadcastContent()) {
                            codedOutputStreamMicro.N0(3, getBroadcastContent());
                        }
                        if (hasPrioroty()) {
                            codedOutputStreamMicro.r0(4, getPrioroty());
                        }
                        if (hasPreDist()) {
                            codedOutputStreamMicro.r0(5, getPreDist());
                        }
                        if (hasAfterDist()) {
                            codedOutputStreamMicro.r0(6, getAfterDist());
                        }
                        if (hasNotifyNpc()) {
                            codedOutputStreamMicro.r0(7, getNotifyNpc());
                        }
                        if (hasTurnType()) {
                            codedOutputStreamMicro.r0(8, getTurnType());
                        }
                        if (hasWalkType()) {
                            codedOutputStreamMicro.r0(9, getWalkType());
                        }
                        if (hasCircleRoad()) {
                            codedOutputStreamMicro.r0(10, getCircleRoad());
                        }
                    }
                }

                public static final class DetailGuideInfoV2 extends c {
                    public static final int AFTER_DIST_FIELD_NUMBER = 6;
                    public static final int BROADCAST_CONTENT_TYPE_FIELD_NUMBER = 2;
                    public static final int BROADCAST_TEMPLATE_FIELD_NUMBER = 3;
                    public static final int CIRCLE_ROAD_FIELD_NUMBER = 10;
                    public static final int NOTIFY_NPC_FIELD_NUMBER = 7;
                    public static final int PRE_DIST_FIELD_NUMBER = 5;
                    public static final int PRIOROTY_FIELD_NUMBER = 4;
                    public static final int SUB_INFO_FIELD_NUMBER = 1;
                    public static final int TURN_TYPE_FIELD_NUMBER = 8;
                    public static final int WALK_TYPE_FIELD_NUMBER = 9;
                    private int afterDist_;
                    private int broadcastContentType_;
                    private List<String> broadcastTemplate_;
                    private int cachedSize;
                    private int circleRoad_;
                    private boolean hasAfterDist;
                    private boolean hasBroadcastContentType;
                    private boolean hasCircleRoad;
                    private boolean hasNotifyNpc;
                    private boolean hasPreDist;
                    private boolean hasPrioroty;
                    private boolean hasTurnType;
                    private boolean hasWalkType;
                    private int notifyNpc_;
                    private int preDist_;
                    private int prioroty_;
                    private List<SubGuideInfo> subInfo_;
                    private int turnType_;
                    private int walkType_;

                    public static final class SubGuideInfo extends c {
                        public static final int ADD_DIST_FIELD_NUMBER = 1;
                        public static final int AFTER_DIST_FIELD_NUMBER = 6;
                        public static final int BROADCAST_CONTENT_FIELD_NUMBER = 3;
                        public static final int BROADCAST_CONTENT_TYPE_FIELD_NUMBER = 2;
                        public static final int CIRCLE_ROAD_FIELD_NUMBER = 10;
                        public static final int NOTIFY_NPC_FIELD_NUMBER = 7;
                        public static final int PRE_DIST_FIELD_NUMBER = 5;
                        public static final int PRIOROTY_FIELD_NUMBER = 4;
                        public static final int TURN_TYPE_FIELD_NUMBER = 8;
                        public static final int WALK_TYPE_FIELD_NUMBER = 9;
                        private boolean hasAddDist;
                        private boolean hasAfterDist;
                        private boolean hasBroadcastContentType;
                        private boolean hasCircleRoad;
                        private boolean hasNotifyNpc;
                        private boolean hasPreDist;
                        private boolean hasPrioroty;
                        private boolean hasTurnType;
                        private boolean hasWalkType;
                        private int addDist_ = 0;
                        private int broadcastContentType_ = 0;
                        private List<String> broadcastContent_ = Collections.EMPTY_LIST;
                        private int prioroty_ = 0;
                        private int preDist_ = 0;
                        private int afterDist_ = 0;
                        private int notifyNpc_ = 0;
                        private int turnType_ = 0;
                        private int walkType_ = 0;
                        private int circleRoad_ = 0;
                        private int cachedSize = -1;

                        public static SubGuideInfo parseFrom(b bVar) throws IOException {
                            return new SubGuideInfo().m26959mergeFrom(bVar);
                        }

                        public SubGuideInfo clearAddDist() {
                            this.hasAddDist = false;
                            this.addDist_ = 0;
                            return this;
                        }

                        public SubGuideInfo clearAfterDist() {
                            this.hasAfterDist = false;
                            this.afterDist_ = 0;
                            return this;
                        }

                        public SubGuideInfo clearBroadcastContentType() {
                            this.hasBroadcastContentType = false;
                            this.broadcastContentType_ = 0;
                            return this;
                        }

                        public SubGuideInfo clearCircleRoad() {
                            this.hasCircleRoad = false;
                            this.circleRoad_ = 0;
                            return this;
                        }

                        public SubGuideInfo clearNotifyNpc() {
                            this.hasNotifyNpc = false;
                            this.notifyNpc_ = 0;
                            return this;
                        }

                        public SubGuideInfo clearPreDist() {
                            this.hasPreDist = false;
                            this.preDist_ = 0;
                            return this;
                        }

                        public SubGuideInfo clearPrioroty() {
                            this.hasPrioroty = false;
                            this.prioroty_ = 0;
                            return this;
                        }

                        public SubGuideInfo clearTurnType() {
                            this.hasTurnType = false;
                            this.turnType_ = 0;
                            return this;
                        }

                        public SubGuideInfo clearWalkType() {
                            this.hasWalkType = false;
                            this.walkType_ = 0;
                            return this;
                        }

                        public final boolean isInitialized() {
                            return true;
                        }

                        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                        public SubGuideInfo m26959mergeFrom(b bVar) throws IOException {
                            while (true) {
                                int iH = bVar.H();
                                switch (iH) {
                                    case 0:
                                        break;
                                    case 8:
                                        setAddDist(bVar.s());
                                        break;
                                    case 16:
                                        setBroadcastContentType(bVar.s());
                                        break;
                                    case 26:
                                        addBroadcastContent(bVar.G());
                                        break;
                                    case 32:
                                        setPrioroty(bVar.s());
                                        break;
                                    case 40:
                                        setPreDist(bVar.s());
                                        break;
                                    case 48:
                                        setAfterDist(bVar.s());
                                        break;
                                    case 56:
                                        setNotifyNpc(bVar.s());
                                        break;
                                    case 64:
                                        setTurnType(bVar.s());
                                        break;
                                    case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                                        setWalkType(bVar.s());
                                        break;
                                    case 80:
                                        setCircleRoad(bVar.s());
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

                        public SubGuideInfo setAddDist(int i9) {
                            this.hasAddDist = true;
                            this.addDist_ = i9;
                            return this;
                        }

                        public SubGuideInfo setAfterDist(int i9) {
                            this.hasAfterDist = true;
                            this.afterDist_ = i9;
                            return this;
                        }

                        public SubGuideInfo setBroadcastContentType(int i9) {
                            this.hasBroadcastContentType = true;
                            this.broadcastContentType_ = i9;
                            return this;
                        }

                        public SubGuideInfo setCircleRoad(int i9) {
                            this.hasCircleRoad = true;
                            this.circleRoad_ = i9;
                            return this;
                        }

                        public SubGuideInfo setNotifyNpc(int i9) {
                            this.hasNotifyNpc = true;
                            this.notifyNpc_ = i9;
                            return this;
                        }

                        public SubGuideInfo setPreDist(int i9) {
                            this.hasPreDist = true;
                            this.preDist_ = i9;
                            return this;
                        }

                        public SubGuideInfo setPrioroty(int i9) {
                            this.hasPrioroty = true;
                            this.prioroty_ = i9;
                            return this;
                        }

                        public SubGuideInfo setTurnType(int i9) {
                            this.hasTurnType = true;
                            this.turnType_ = i9;
                            return this;
                        }

                        public SubGuideInfo setWalkType(int i9) {
                            this.hasWalkType = true;
                            this.walkType_ = i9;
                            return this;
                        }

                        public static SubGuideInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                            return (SubGuideInfo) new SubGuideInfo().mergeFrom(bArr);
                        }

                        public SubGuideInfo clearBroadcastContent() {
                            this.broadcastContent_ = Collections.EMPTY_LIST;
                            return this;
                        }

                        public int getAddDist() {
                            return this.addDist_;
                        }

                        public int getAfterDist() {
                            return this.afterDist_;
                        }

                        public String getBroadcastContent(int i9) {
                            return this.broadcastContent_.get(i9);
                        }

                        public int getBroadcastContentCount() {
                            return this.broadcastContent_.size();
                        }

                        public List<String> getBroadcastContentList() {
                            return this.broadcastContent_;
                        }

                        public int getBroadcastContentType() {
                            return this.broadcastContentType_;
                        }

                        public int getCachedSize() {
                            if (this.cachedSize < 0) {
                                getSerializedSize();
                            }
                            return this.cachedSize;
                        }

                        public int getCircleRoad() {
                            return this.circleRoad_;
                        }

                        public int getNotifyNpc() {
                            return this.notifyNpc_;
                        }

                        public int getPreDist() {
                            return this.preDist_;
                        }

                        public int getPrioroty() {
                            return this.prioroty_;
                        }

                        public int getTurnType() {
                            return this.turnType_;
                        }

                        public int getWalkType() {
                            return this.walkType_;
                        }

                        public boolean hasAddDist() {
                            return this.hasAddDist;
                        }

                        public boolean hasAfterDist() {
                            return this.hasAfterDist;
                        }

                        public boolean hasBroadcastContentType() {
                            return this.hasBroadcastContentType;
                        }

                        public boolean hasCircleRoad() {
                            return this.hasCircleRoad;
                        }

                        public boolean hasNotifyNpc() {
                            return this.hasNotifyNpc;
                        }

                        public boolean hasPreDist() {
                            return this.hasPreDist;
                        }

                        public boolean hasPrioroty() {
                            return this.hasPrioroty;
                        }

                        public boolean hasTurnType() {
                            return this.hasTurnType;
                        }

                        public boolean hasWalkType() {
                            return this.hasWalkType;
                        }

                        public SubGuideInfo addBroadcastContent(String str) {
                            str.getClass();
                            if (this.broadcastContent_.isEmpty()) {
                                this.broadcastContent_ = new ArrayList();
                            }
                            this.broadcastContent_.add(str);
                            return this;
                        }

                        public final SubGuideInfo clear() {
                            clearAddDist();
                            clearBroadcastContentType();
                            clearBroadcastContent();
                            clearPrioroty();
                            clearPreDist();
                            clearAfterDist();
                            clearNotifyNpc();
                            clearTurnType();
                            clearWalkType();
                            clearCircleRoad();
                            this.cachedSize = -1;
                            return this;
                        }

                        public int getSerializedSize() {
                            int iT;
                            int iK = 0;
                            if (hasAddDist()) {
                                iT = CodedOutputStreamMicro.t(1, getAddDist());
                            } else {
                                iT = 0;
                            }
                            if (hasBroadcastContentType()) {
                                iT += CodedOutputStreamMicro.t(2, getBroadcastContentType());
                            }
                            Iterator<String> it = getBroadcastContentList().iterator();
                            while (it.hasNext()) {
                                iK += CodedOutputStreamMicro.K(it.next());
                            }
                            int size = iT + iK + getBroadcastContentList().size();
                            if (hasPrioroty()) {
                                size += CodedOutputStreamMicro.t(4, getPrioroty());
                            }
                            if (hasPreDist()) {
                                size += CodedOutputStreamMicro.t(5, getPreDist());
                            }
                            if (hasAfterDist()) {
                                size += CodedOutputStreamMicro.t(6, getAfterDist());
                            }
                            if (hasNotifyNpc()) {
                                size += CodedOutputStreamMicro.t(7, getNotifyNpc());
                            }
                            if (hasTurnType()) {
                                size += CodedOutputStreamMicro.t(8, getTurnType());
                            }
                            if (hasWalkType()) {
                                size += CodedOutputStreamMicro.t(9, getWalkType());
                            }
                            if (hasCircleRoad()) {
                                size += CodedOutputStreamMicro.t(10, getCircleRoad());
                            }
                            this.cachedSize = size;
                            return size;
                        }

                        public SubGuideInfo setBroadcastContent(int i9, String str) {
                            str.getClass();
                            this.broadcastContent_.set(i9, str);
                            return this;
                        }

                        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                            if (hasAddDist()) {
                                codedOutputStreamMicro.r0(1, getAddDist());
                            }
                            if (hasBroadcastContentType()) {
                                codedOutputStreamMicro.r0(2, getBroadcastContentType());
                            }
                            Iterator<String> it = getBroadcastContentList().iterator();
                            while (it.hasNext()) {
                                codedOutputStreamMicro.N0(3, it.next());
                            }
                            if (hasPrioroty()) {
                                codedOutputStreamMicro.r0(4, getPrioroty());
                            }
                            if (hasPreDist()) {
                                codedOutputStreamMicro.r0(5, getPreDist());
                            }
                            if (hasAfterDist()) {
                                codedOutputStreamMicro.r0(6, getAfterDist());
                            }
                            if (hasNotifyNpc()) {
                                codedOutputStreamMicro.r0(7, getNotifyNpc());
                            }
                            if (hasTurnType()) {
                                codedOutputStreamMicro.r0(8, getTurnType());
                            }
                            if (hasWalkType()) {
                                codedOutputStreamMicro.r0(9, getWalkType());
                            }
                            if (hasCircleRoad()) {
                                codedOutputStreamMicro.r0(10, getCircleRoad());
                            }
                        }
                    }

                    public static DetailGuideInfoV2 parseFrom(b bVar) throws IOException {
                        return new DetailGuideInfoV2().m26958mergeFrom(bVar);
                    }

                    public DetailGuideInfoV2 clearAfterDist() {
                        this.hasAfterDist = false;
                        this.afterDist_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV2 clearBroadcastContentType() {
                        this.hasBroadcastContentType = false;
                        this.broadcastContentType_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV2 clearCircleRoad() {
                        this.hasCircleRoad = false;
                        this.circleRoad_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV2 clearNotifyNpc() {
                        this.hasNotifyNpc = false;
                        this.notifyNpc_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV2 clearPreDist() {
                        this.hasPreDist = false;
                        this.preDist_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV2 clearPrioroty() {
                        this.hasPrioroty = false;
                        this.prioroty_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV2 clearTurnType() {
                        this.hasTurnType = false;
                        this.turnType_ = 0;
                        return this;
                    }

                    public DetailGuideInfoV2 clearWalkType() {
                        this.hasWalkType = false;
                        this.walkType_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public DetailGuideInfoV2 m26958mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            switch (iH) {
                                case 0:
                                    break;
                                case 10:
                                    SubGuideInfo subGuideInfo = new SubGuideInfo();
                                    bVar.u(subGuideInfo);
                                    addSubInfo(subGuideInfo);
                                    break;
                                case 16:
                                    setBroadcastContentType(bVar.s());
                                    break;
                                case 26:
                                    addBroadcastTemplate(bVar.G());
                                    break;
                                case 32:
                                    setPrioroty(bVar.s());
                                    break;
                                case 40:
                                    setPreDist(bVar.s());
                                    break;
                                case 48:
                                    setAfterDist(bVar.s());
                                    break;
                                case 56:
                                    setNotifyNpc(bVar.s());
                                    break;
                                case 64:
                                    setTurnType(bVar.s());
                                    break;
                                case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                                    setWalkType(bVar.s());
                                    break;
                                case 80:
                                    setCircleRoad(bVar.s());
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

                    public DetailGuideInfoV2 setAfterDist(int i9) {
                        this.hasAfterDist = true;
                        this.afterDist_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV2 setBroadcastContentType(int i9) {
                        this.hasBroadcastContentType = true;
                        this.broadcastContentType_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV2 setCircleRoad(int i9) {
                        this.hasCircleRoad = true;
                        this.circleRoad_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV2 setNotifyNpc(int i9) {
                        this.hasNotifyNpc = true;
                        this.notifyNpc_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV2 setPreDist(int i9) {
                        this.hasPreDist = true;
                        this.preDist_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV2 setPrioroty(int i9) {
                        this.hasPrioroty = true;
                        this.prioroty_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV2 setTurnType(int i9) {
                        this.hasTurnType = true;
                        this.turnType_ = i9;
                        return this;
                    }

                    public DetailGuideInfoV2 setWalkType(int i9) {
                        this.hasWalkType = true;
                        this.walkType_ = i9;
                        return this;
                    }

                    public static DetailGuideInfoV2 parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (DetailGuideInfoV2) new DetailGuideInfoV2().mergeFrom(bArr);
                    }

                    public DetailGuideInfoV2 addSubInfo(SubGuideInfo subGuideInfo) {
                        if (subGuideInfo == null) {
                            return this;
                        }
                        if (this.subInfo_.isEmpty()) {
                            this.subInfo_ = new ArrayList();
                        }
                        this.subInfo_.add(subGuideInfo);
                        return this;
                    }

                    public DetailGuideInfoV2 clearBroadcastTemplate() {
                        this.broadcastTemplate_ = Collections.EMPTY_LIST;
                        return this;
                    }

                    public DetailGuideInfoV2 clearSubInfo() {
                        this.subInfo_ = Collections.EMPTY_LIST;
                        return this;
                    }

                    public int getAfterDist() {
                        return this.afterDist_;
                    }

                    public int getBroadcastContentType() {
                        return this.broadcastContentType_;
                    }

                    public String getBroadcastTemplate(int i9) {
                        return this.broadcastTemplate_.get(i9);
                    }

                    public int getBroadcastTemplateCount() {
                        return this.broadcastTemplate_.size();
                    }

                    public List<String> getBroadcastTemplateList() {
                        return this.broadcastTemplate_;
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getCircleRoad() {
                        return this.circleRoad_;
                    }

                    public int getNotifyNpc() {
                        return this.notifyNpc_;
                    }

                    public int getPreDist() {
                        return this.preDist_;
                    }

                    public int getPrioroty() {
                        return this.prioroty_;
                    }

                    public SubGuideInfo getSubInfo(int i9) {
                        return this.subInfo_.get(i9);
                    }

                    public int getSubInfoCount() {
                        return this.subInfo_.size();
                    }

                    public List<SubGuideInfo> getSubInfoList() {
                        return this.subInfo_;
                    }

                    public int getTurnType() {
                        return this.turnType_;
                    }

                    public int getWalkType() {
                        return this.walkType_;
                    }

                    public boolean hasAfterDist() {
                        return this.hasAfterDist;
                    }

                    public boolean hasBroadcastContentType() {
                        return this.hasBroadcastContentType;
                    }

                    public boolean hasCircleRoad() {
                        return this.hasCircleRoad;
                    }

                    public boolean hasNotifyNpc() {
                        return this.hasNotifyNpc;
                    }

                    public boolean hasPreDist() {
                        return this.hasPreDist;
                    }

                    public boolean hasPrioroty() {
                        return this.hasPrioroty;
                    }

                    public boolean hasTurnType() {
                        return this.hasTurnType;
                    }

                    public boolean hasWalkType() {
                        return this.hasWalkType;
                    }

                    public DetailGuideInfoV2 setSubInfo(int i9, SubGuideInfo subGuideInfo) {
                        if (subGuideInfo == null) {
                            return this;
                        }
                        this.subInfo_.set(i9, subGuideInfo);
                        return this;
                    }

                    public DetailGuideInfoV2() {
                        List list = Collections.EMPTY_LIST;
                        this.subInfo_ = list;
                        this.broadcastContentType_ = 0;
                        this.broadcastTemplate_ = list;
                        this.prioroty_ = 0;
                        this.preDist_ = 0;
                        this.afterDist_ = 0;
                        this.notifyNpc_ = 0;
                        this.turnType_ = 0;
                        this.walkType_ = 0;
                        this.circleRoad_ = 0;
                        this.cachedSize = -1;
                    }

                    public DetailGuideInfoV2 addBroadcastTemplate(String str) {
                        str.getClass();
                        if (this.broadcastTemplate_.isEmpty()) {
                            this.broadcastTemplate_ = new ArrayList();
                        }
                        this.broadcastTemplate_.add(str);
                        return this;
                    }

                    public final DetailGuideInfoV2 clear() {
                        clearSubInfo();
                        clearBroadcastContentType();
                        clearBroadcastTemplate();
                        clearPrioroty();
                        clearPreDist();
                        clearAfterDist();
                        clearNotifyNpc();
                        clearTurnType();
                        clearWalkType();
                        clearCircleRoad();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        Iterator<SubGuideInfo> it = getSubInfoList().iterator();
                        int iK = 0;
                        int iT = 0;
                        while (it.hasNext()) {
                            iT += CodedOutputStreamMicro.x(1, it.next());
                        }
                        if (hasBroadcastContentType()) {
                            iT += CodedOutputStreamMicro.t(2, getBroadcastContentType());
                        }
                        Iterator<String> it2 = getBroadcastTemplateList().iterator();
                        while (it2.hasNext()) {
                            iK += CodedOutputStreamMicro.K(it2.next());
                        }
                        int size = iT + iK + getBroadcastTemplateList().size();
                        if (hasPrioroty()) {
                            size += CodedOutputStreamMicro.t(4, getPrioroty());
                        }
                        if (hasPreDist()) {
                            size += CodedOutputStreamMicro.t(5, getPreDist());
                        }
                        if (hasAfterDist()) {
                            size += CodedOutputStreamMicro.t(6, getAfterDist());
                        }
                        if (hasNotifyNpc()) {
                            size += CodedOutputStreamMicro.t(7, getNotifyNpc());
                        }
                        if (hasTurnType()) {
                            size += CodedOutputStreamMicro.t(8, getTurnType());
                        }
                        if (hasWalkType()) {
                            size += CodedOutputStreamMicro.t(9, getWalkType());
                        }
                        if (hasCircleRoad()) {
                            size += CodedOutputStreamMicro.t(10, getCircleRoad());
                        }
                        this.cachedSize = size;
                        return size;
                    }

                    public DetailGuideInfoV2 setBroadcastTemplate(int i9, String str) {
                        str.getClass();
                        this.broadcastTemplate_.set(i9, str);
                        return this;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        Iterator<SubGuideInfo> it = getSubInfoList().iterator();
                        while (it.hasNext()) {
                            codedOutputStreamMicro.v0(1, it.next());
                        }
                        if (hasBroadcastContentType()) {
                            codedOutputStreamMicro.r0(2, getBroadcastContentType());
                        }
                        Iterator<String> it2 = getBroadcastTemplateList().iterator();
                        while (it2.hasNext()) {
                            codedOutputStreamMicro.N0(3, it2.next());
                        }
                        if (hasPrioroty()) {
                            codedOutputStreamMicro.r0(4, getPrioroty());
                        }
                        if (hasPreDist()) {
                            codedOutputStreamMicro.r0(5, getPreDist());
                        }
                        if (hasAfterDist()) {
                            codedOutputStreamMicro.r0(6, getAfterDist());
                        }
                        if (hasNotifyNpc()) {
                            codedOutputStreamMicro.r0(7, getNotifyNpc());
                        }
                        if (hasTurnType()) {
                            codedOutputStreamMicro.r0(8, getTurnType());
                        }
                        if (hasWalkType()) {
                            codedOutputStreamMicro.r0(9, getWalkType());
                        }
                        if (hasCircleRoad()) {
                            codedOutputStreamMicro.r0(10, getCircleRoad());
                        }
                    }
                }

                public static final class Links extends c {
                    public static final int FCROSS_DIS_TO_TURN_FIELD_NUMBER = 8;
                    public static final int FCROSS_NUM_TO_TURN_FIELD_NUMBER = 7;
                    public static final int HAS_PANID_FIELD_NUMBER = 4;
                    public static final int IDX_FIELD_NUMBER = 2;
                    public static final int ID_FIELD_NUMBER = 1;
                    public static final int LENGTH_FIELD_NUMBER = 3;
                    public static final int LINK_ATTR_FIELD_NUMBER = 6;
                    public static final int LINK_TYPE_FIELD_NUMBER = 5;
                    public static final int ROAD_LEVEL_FIELD_NUMBER = 9;
                    public static final int ROAD_WIDTH_FIELD_NUMBER = 10;
                    private boolean hasFcrossDisToTurn;
                    private boolean hasFcrossNumToTurn;
                    private boolean hasHasPanid;
                    private boolean hasId;
                    private boolean hasIdx;
                    private boolean hasLength;
                    private boolean hasLinkAttr;
                    private boolean hasLinkType;
                    private boolean hasRoadLevel;
                    private boolean hasRoadWidth;
                    private String id_ = "";
                    private int idx_ = 0;
                    private int length_ = 0;
                    private int hasPanid_ = 0;
                    private int linkType_ = 0;
                    private int linkAttr_ = 0;
                    private int fcrossNumToTurn_ = 0;
                    private int fcrossDisToTurn_ = 0;
                    private int roadLevel_ = 0;
                    private int roadWidth_ = 0;
                    private int cachedSize = -1;

                    public static Links parseFrom(b bVar) throws IOException {
                        return new Links().m26960mergeFrom(bVar);
                    }

                    public Links clearFcrossDisToTurn() {
                        this.hasFcrossDisToTurn = false;
                        this.fcrossDisToTurn_ = 0;
                        return this;
                    }

                    public Links clearFcrossNumToTurn() {
                        this.hasFcrossNumToTurn = false;
                        this.fcrossNumToTurn_ = 0;
                        return this;
                    }

                    public Links clearHasPanid() {
                        this.hasHasPanid = false;
                        this.hasPanid_ = 0;
                        return this;
                    }

                    public Links clearId() {
                        this.hasId = false;
                        this.id_ = "";
                        return this;
                    }

                    public Links clearIdx() {
                        this.hasIdx = false;
                        this.idx_ = 0;
                        return this;
                    }

                    public Links clearLength() {
                        this.hasLength = false;
                        this.length_ = 0;
                        return this;
                    }

                    public Links clearLinkAttr() {
                        this.hasLinkAttr = false;
                        this.linkAttr_ = 0;
                        return this;
                    }

                    public Links clearLinkType() {
                        this.hasLinkType = false;
                        this.linkType_ = 0;
                        return this;
                    }

                    public Links clearRoadLevel() {
                        this.hasRoadLevel = false;
                        this.roadLevel_ = 0;
                        return this;
                    }

                    public Links clearRoadWidth() {
                        this.hasRoadWidth = false;
                        this.roadWidth_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public Links m26960mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            switch (iH) {
                                case 0:
                                    break;
                                case 10:
                                    setId(bVar.G());
                                    break;
                                case 16:
                                    setIdx(bVar.s());
                                    break;
                                case 24:
                                    setLength(bVar.s());
                                    break;
                                case 32:
                                    setHasPanid(bVar.s());
                                    break;
                                case 40:
                                    setLinkType(bVar.s());
                                    break;
                                case 48:
                                    setLinkAttr(bVar.s());
                                    break;
                                case 56:
                                    setFcrossNumToTurn(bVar.s());
                                    break;
                                case 64:
                                    setFcrossDisToTurn(bVar.s());
                                    break;
                                case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                                    setRoadLevel(bVar.s());
                                    break;
                                case 80:
                                    setRoadWidth(bVar.s());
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

                    public Links setFcrossDisToTurn(int i9) {
                        this.hasFcrossDisToTurn = true;
                        this.fcrossDisToTurn_ = i9;
                        return this;
                    }

                    public Links setFcrossNumToTurn(int i9) {
                        this.hasFcrossNumToTurn = true;
                        this.fcrossNumToTurn_ = i9;
                        return this;
                    }

                    public Links setHasPanid(int i9) {
                        this.hasHasPanid = true;
                        this.hasPanid_ = i9;
                        return this;
                    }

                    public Links setId(String str) {
                        this.hasId = true;
                        this.id_ = str;
                        return this;
                    }

                    public Links setIdx(int i9) {
                        this.hasIdx = true;
                        this.idx_ = i9;
                        return this;
                    }

                    public Links setLength(int i9) {
                        this.hasLength = true;
                        this.length_ = i9;
                        return this;
                    }

                    public Links setLinkAttr(int i9) {
                        this.hasLinkAttr = true;
                        this.linkAttr_ = i9;
                        return this;
                    }

                    public Links setLinkType(int i9) {
                        this.hasLinkType = true;
                        this.linkType_ = i9;
                        return this;
                    }

                    public Links setRoadLevel(int i9) {
                        this.hasRoadLevel = true;
                        this.roadLevel_ = i9;
                        return this;
                    }

                    public Links setRoadWidth(int i9) {
                        this.hasRoadWidth = true;
                        this.roadWidth_ = i9;
                        return this;
                    }

                    public static Links parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (Links) new Links().mergeFrom(bArr);
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getFcrossDisToTurn() {
                        return this.fcrossDisToTurn_;
                    }

                    public int getFcrossNumToTurn() {
                        return this.fcrossNumToTurn_;
                    }

                    public int getHasPanid() {
                        return this.hasPanid_;
                    }

                    public String getId() {
                        return this.id_;
                    }

                    public int getIdx() {
                        return this.idx_;
                    }

                    public int getLength() {
                        return this.length_;
                    }

                    public int getLinkAttr() {
                        return this.linkAttr_;
                    }

                    public int getLinkType() {
                        return this.linkType_;
                    }

                    public int getRoadLevel() {
                        return this.roadLevel_;
                    }

                    public int getRoadWidth() {
                        return this.roadWidth_;
                    }

                    public boolean hasFcrossDisToTurn() {
                        return this.hasFcrossDisToTurn;
                    }

                    public boolean hasFcrossNumToTurn() {
                        return this.hasFcrossNumToTurn;
                    }

                    public boolean hasHasPanid() {
                        return this.hasHasPanid;
                    }

                    public boolean hasId() {
                        return this.hasId;
                    }

                    public boolean hasIdx() {
                        return this.hasIdx;
                    }

                    public boolean hasLength() {
                        return this.hasLength;
                    }

                    public boolean hasLinkAttr() {
                        return this.hasLinkAttr;
                    }

                    public boolean hasLinkType() {
                        return this.hasLinkType;
                    }

                    public boolean hasRoadLevel() {
                        return this.hasRoadLevel;
                    }

                    public boolean hasRoadWidth() {
                        return this.hasRoadWidth;
                    }

                    public final Links clear() {
                        clearId();
                        clearIdx();
                        clearLength();
                        clearHasPanid();
                        clearLinkType();
                        clearLinkAttr();
                        clearFcrossNumToTurn();
                        clearFcrossDisToTurn();
                        clearRoadLevel();
                        clearRoadWidth();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iT;
                        if (hasId()) {
                            iT = CodedOutputStreamMicro.J(1, getId());
                        } else {
                            iT = 0;
                        }
                        if (hasIdx()) {
                            iT += CodedOutputStreamMicro.t(2, getIdx());
                        }
                        if (hasLength()) {
                            iT += CodedOutputStreamMicro.t(3, getLength());
                        }
                        if (hasHasPanid()) {
                            iT += CodedOutputStreamMicro.t(4, getHasPanid());
                        }
                        if (hasLinkType()) {
                            iT += CodedOutputStreamMicro.t(5, getLinkType());
                        }
                        if (hasLinkAttr()) {
                            iT += CodedOutputStreamMicro.t(6, getLinkAttr());
                        }
                        if (hasFcrossNumToTurn()) {
                            iT += CodedOutputStreamMicro.t(7, getFcrossNumToTurn());
                        }
                        if (hasFcrossDisToTurn()) {
                            iT += CodedOutputStreamMicro.t(8, getFcrossDisToTurn());
                        }
                        if (hasRoadLevel()) {
                            iT += CodedOutputStreamMicro.t(9, getRoadLevel());
                        }
                        if (hasRoadWidth()) {
                            iT += CodedOutputStreamMicro.t(10, getRoadWidth());
                        }
                        this.cachedSize = iT;
                        return iT;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasId()) {
                            codedOutputStreamMicro.N0(1, getId());
                        }
                        if (hasIdx()) {
                            codedOutputStreamMicro.r0(2, getIdx());
                        }
                        if (hasLength()) {
                            codedOutputStreamMicro.r0(3, getLength());
                        }
                        if (hasHasPanid()) {
                            codedOutputStreamMicro.r0(4, getHasPanid());
                        }
                        if (hasLinkType()) {
                            codedOutputStreamMicro.r0(5, getLinkType());
                        }
                        if (hasLinkAttr()) {
                            codedOutputStreamMicro.r0(6, getLinkAttr());
                        }
                        if (hasFcrossNumToTurn()) {
                            codedOutputStreamMicro.r0(7, getFcrossNumToTurn());
                        }
                        if (hasFcrossDisToTurn()) {
                            codedOutputStreamMicro.r0(8, getFcrossDisToTurn());
                        }
                        if (hasRoadLevel()) {
                            codedOutputStreamMicro.r0(9, getRoadLevel());
                        }
                        if (hasRoadWidth()) {
                            codedOutputStreamMicro.r0(10, getRoadWidth());
                        }
                    }
                }

                public static final class Pois extends c {
                    public static final int DISPLAY_PT_FIELD_NUMBER = 8;
                    public static final int DIST_TO_STEP_ST_FIELD_NUMBER = 17;
                    public static final int END_ADDDIST_FIELD_NUMBER = 15;
                    public static final int FACE_PICTURE_URL_FIELD_NUMBER = 10;
                    public static final int FACE_PIC_LONG_FIELD_NUMBER = 12;
                    public static final int FACE_PIC_WIDE_FIELD_NUMBER = 13;
                    public static final int HEADING_FIELD_NUMBER = 4;
                    public static final int ICON_URL_FIELD_NUMBER = 9;
                    public static final int NAME_FIELD_NUMBER = 1;
                    public static final int PANOID_FIELD_NUMBER = 6;
                    public static final int PITCH_FIELD_NUMBER = 5;
                    public static final int SIDE_FIELD_NUMBER = 3;
                    public static final int SLOCATION_FIELD_NUMBER = 2;
                    public static final int START_ADDDIST_FIELD_NUMBER = 14;
                    public static final int STD_TAG_FIELD_NUMBER = 11;
                    public static final int TYPE_FIELD_NUMBER = 16;
                    public static final int UID_FIELD_NUMBER = 7;
                    private int cachedSize;
                    private List<Integer> displayPt_;
                    private int distToStepSt_;
                    private int endAdddist_;
                    private int facePicLong_;
                    private int facePicWide_;
                    private String facePictureUrl_;
                    private boolean hasDistToStepSt;
                    private boolean hasEndAdddist;
                    private boolean hasFacePicLong;
                    private boolean hasFacePicWide;
                    private boolean hasFacePictureUrl;
                    private boolean hasHeading;
                    private boolean hasIconUrl;
                    private boolean hasName;
                    private boolean hasPanoid;
                    private boolean hasPitch;
                    private boolean hasSide;
                    private boolean hasStartAdddist;
                    private boolean hasStdTag;
                    private boolean hasType;
                    private boolean hasUid;
                    private String heading_;
                    private String iconUrl_;
                    private String name_ = "";
                    private String panoid_;
                    private String pitch_;
                    private int side_;
                    private List<Integer> slocation_;
                    private int startAdddist_;
                    private String stdTag_;
                    private int type_;
                    private String uid_;

                    public static Pois parseFrom(b bVar) throws IOException {
                        return new Pois().m26961mergeFrom(bVar);
                    }

                    public Pois clearDistToStepSt() {
                        this.hasDistToStepSt = false;
                        this.distToStepSt_ = 0;
                        return this;
                    }

                    public Pois clearEndAdddist() {
                        this.hasEndAdddist = false;
                        this.endAdddist_ = 0;
                        return this;
                    }

                    public Pois clearFacePicLong() {
                        this.hasFacePicLong = false;
                        this.facePicLong_ = 0;
                        return this;
                    }

                    public Pois clearFacePicWide() {
                        this.hasFacePicWide = false;
                        this.facePicWide_ = 0;
                        return this;
                    }

                    public Pois clearFacePictureUrl() {
                        this.hasFacePictureUrl = false;
                        this.facePictureUrl_ = "";
                        return this;
                    }

                    public Pois clearHeading() {
                        this.hasHeading = false;
                        this.heading_ = "";
                        return this;
                    }

                    public Pois clearIconUrl() {
                        this.hasIconUrl = false;
                        this.iconUrl_ = "";
                        return this;
                    }

                    public Pois clearName() {
                        this.hasName = false;
                        this.name_ = "";
                        return this;
                    }

                    public Pois clearPanoid() {
                        this.hasPanoid = false;
                        this.panoid_ = "";
                        return this;
                    }

                    public Pois clearPitch() {
                        this.hasPitch = false;
                        this.pitch_ = "";
                        return this;
                    }

                    public Pois clearSide() {
                        this.hasSide = false;
                        this.side_ = 0;
                        return this;
                    }

                    public Pois clearStartAdddist() {
                        this.hasStartAdddist = false;
                        this.startAdddist_ = 0;
                        return this;
                    }

                    public Pois clearStdTag() {
                        this.hasStdTag = false;
                        this.stdTag_ = "";
                        return this;
                    }

                    public Pois clearType() {
                        this.hasType = false;
                        this.type_ = 0;
                        return this;
                    }

                    public Pois clearUid() {
                        this.hasUid = false;
                        this.uid_ = "";
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public Pois m26961mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            switch (iH) {
                                case 0:
                                    break;
                                case 10:
                                    setName(bVar.G());
                                    break;
                                case 16:
                                    addSlocation(bVar.E());
                                    break;
                                case 24:
                                    setSide(bVar.s());
                                    break;
                                case 34:
                                    setHeading(bVar.G());
                                    break;
                                case 42:
                                    setPitch(bVar.G());
                                    break;
                                case 50:
                                    setPanoid(bVar.G());
                                    break;
                                case 58:
                                    setUid(bVar.G());
                                    break;
                                case 64:
                                    addDisplayPt(bVar.E());
                                    break;
                                case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                                    setIconUrl(bVar.G());
                                    break;
                                case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                                    setFacePictureUrl(bVar.G());
                                    break;
                                case InterfaceC5441d.f15849i /* 90 */:
                                    setStdTag(bVar.G());
                                    break;
                                case InterfaceC5687r.f17513T /* 96 */:
                                    setFacePicLong(bVar.s());
                                    break;
                                case 104:
                                    setFacePicWide(bVar.s());
                                    break;
                                case 112:
                                    setStartAdddist(bVar.s());
                                    break;
                                case 120:
                                    setEndAdddist(bVar.s());
                                    break;
                                case 128:
                                    setType(bVar.s());
                                    break;
                                case InterfaceC5687r.f17588u0 /* 136 */:
                                    setDistToStepSt(bVar.s());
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

                    public Pois setDistToStepSt(int i9) {
                        this.hasDistToStepSt = true;
                        this.distToStepSt_ = i9;
                        return this;
                    }

                    public Pois setEndAdddist(int i9) {
                        this.hasEndAdddist = true;
                        this.endAdddist_ = i9;
                        return this;
                    }

                    public Pois setFacePicLong(int i9) {
                        this.hasFacePicLong = true;
                        this.facePicLong_ = i9;
                        return this;
                    }

                    public Pois setFacePicWide(int i9) {
                        this.hasFacePicWide = true;
                        this.facePicWide_ = i9;
                        return this;
                    }

                    public Pois setFacePictureUrl(String str) {
                        this.hasFacePictureUrl = true;
                        this.facePictureUrl_ = str;
                        return this;
                    }

                    public Pois setHeading(String str) {
                        this.hasHeading = true;
                        this.heading_ = str;
                        return this;
                    }

                    public Pois setIconUrl(String str) {
                        this.hasIconUrl = true;
                        this.iconUrl_ = str;
                        return this;
                    }

                    public Pois setName(String str) {
                        this.hasName = true;
                        this.name_ = str;
                        return this;
                    }

                    public Pois setPanoid(String str) {
                        this.hasPanoid = true;
                        this.panoid_ = str;
                        return this;
                    }

                    public Pois setPitch(String str) {
                        this.hasPitch = true;
                        this.pitch_ = str;
                        return this;
                    }

                    public Pois setSide(int i9) {
                        this.hasSide = true;
                        this.side_ = i9;
                        return this;
                    }

                    public Pois setStartAdddist(int i9) {
                        this.hasStartAdddist = true;
                        this.startAdddist_ = i9;
                        return this;
                    }

                    public Pois setStdTag(String str) {
                        this.hasStdTag = true;
                        this.stdTag_ = str;
                        return this;
                    }

                    public Pois setType(int i9) {
                        this.hasType = true;
                        this.type_ = i9;
                        return this;
                    }

                    public Pois setUid(String str) {
                        this.hasUid = true;
                        this.uid_ = str;
                        return this;
                    }

                    public static Pois parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (Pois) new Pois().mergeFrom(bArr);
                    }

                    public Pois addDisplayPt(int i9) {
                        if (this.displayPt_.isEmpty()) {
                            this.displayPt_ = new ArrayList();
                        }
                        this.displayPt_.add(Integer.valueOf(i9));
                        return this;
                    }

                    public Pois addSlocation(int i9) {
                        if (this.slocation_.isEmpty()) {
                            this.slocation_ = new ArrayList();
                        }
                        this.slocation_.add(Integer.valueOf(i9));
                        return this;
                    }

                    public Pois clearDisplayPt() {
                        this.displayPt_ = Collections.EMPTY_LIST;
                        return this;
                    }

                    public Pois clearSlocation() {
                        this.slocation_ = Collections.EMPTY_LIST;
                        return this;
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getDisplayPt(int i9) {
                        return this.displayPt_.get(i9).intValue();
                    }

                    public int getDisplayPtCount() {
                        return this.displayPt_.size();
                    }

                    public List<Integer> getDisplayPtList() {
                        return this.displayPt_;
                    }

                    public int getDistToStepSt() {
                        return this.distToStepSt_;
                    }

                    public int getEndAdddist() {
                        return this.endAdddist_;
                    }

                    public int getFacePicLong() {
                        return this.facePicLong_;
                    }

                    public int getFacePicWide() {
                        return this.facePicWide_;
                    }

                    public String getFacePictureUrl() {
                        return this.facePictureUrl_;
                    }

                    public String getHeading() {
                        return this.heading_;
                    }

                    public String getIconUrl() {
                        return this.iconUrl_;
                    }

                    public String getName() {
                        return this.name_;
                    }

                    public String getPanoid() {
                        return this.panoid_;
                    }

                    public String getPitch() {
                        return this.pitch_;
                    }

                    public int getSide() {
                        return this.side_;
                    }

                    public int getSlocation(int i9) {
                        return this.slocation_.get(i9).intValue();
                    }

                    public int getSlocationCount() {
                        return this.slocation_.size();
                    }

                    public List<Integer> getSlocationList() {
                        return this.slocation_;
                    }

                    public int getStartAdddist() {
                        return this.startAdddist_;
                    }

                    public String getStdTag() {
                        return this.stdTag_;
                    }

                    public int getType() {
                        return this.type_;
                    }

                    public String getUid() {
                        return this.uid_;
                    }

                    public boolean hasDistToStepSt() {
                        return this.hasDistToStepSt;
                    }

                    public boolean hasEndAdddist() {
                        return this.hasEndAdddist;
                    }

                    public boolean hasFacePicLong() {
                        return this.hasFacePicLong;
                    }

                    public boolean hasFacePicWide() {
                        return this.hasFacePicWide;
                    }

                    public boolean hasFacePictureUrl() {
                        return this.hasFacePictureUrl;
                    }

                    public boolean hasHeading() {
                        return this.hasHeading;
                    }

                    public boolean hasIconUrl() {
                        return this.hasIconUrl;
                    }

                    public boolean hasName() {
                        return this.hasName;
                    }

                    public boolean hasPanoid() {
                        return this.hasPanoid;
                    }

                    public boolean hasPitch() {
                        return this.hasPitch;
                    }

                    public boolean hasSide() {
                        return this.hasSide;
                    }

                    public boolean hasStartAdddist() {
                        return this.hasStartAdddist;
                    }

                    public boolean hasStdTag() {
                        return this.hasStdTag;
                    }

                    public boolean hasType() {
                        return this.hasType;
                    }

                    public boolean hasUid() {
                        return this.hasUid;
                    }

                    public Pois setDisplayPt(int i9, int i10) {
                        this.displayPt_.set(i9, Integer.valueOf(i10));
                        return this;
                    }

                    public Pois setSlocation(int i9, int i10) {
                        this.slocation_.set(i9, Integer.valueOf(i10));
                        return this;
                    }

                    public Pois() {
                        List<Integer> list = Collections.EMPTY_LIST;
                        this.slocation_ = list;
                        this.side_ = 0;
                        this.heading_ = "";
                        this.pitch_ = "";
                        this.panoid_ = "";
                        this.uid_ = "";
                        this.displayPt_ = list;
                        this.iconUrl_ = "";
                        this.facePictureUrl_ = "";
                        this.stdTag_ = "";
                        this.facePicLong_ = 0;
                        this.facePicWide_ = 0;
                        this.startAdddist_ = 0;
                        this.endAdddist_ = 0;
                        this.type_ = 0;
                        this.distToStepSt_ = 0;
                        this.cachedSize = -1;
                    }

                    public final Pois clear() {
                        clearName();
                        clearSlocation();
                        clearSide();
                        clearHeading();
                        clearPitch();
                        clearPanoid();
                        clearUid();
                        clearDisplayPt();
                        clearIconUrl();
                        clearFacePictureUrl();
                        clearStdTag();
                        clearFacePicLong();
                        clearFacePicWide();
                        clearStartAdddist();
                        clearEndAdddist();
                        clearType();
                        clearDistToStepSt();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iJ;
                        int iG = 0;
                        if (hasName()) {
                            iJ = CodedOutputStreamMicro.J(1, getName());
                        } else {
                            iJ = 0;
                        }
                        Iterator<Integer> it = getSlocationList().iterator();
                        int iG2 = 0;
                        while (it.hasNext()) {
                            iG2 += CodedOutputStreamMicro.G(it.next().intValue());
                        }
                        int size = iJ + iG2 + getSlocationList().size();
                        if (hasSide()) {
                            size += CodedOutputStreamMicro.t(3, getSide());
                        }
                        if (hasHeading()) {
                            size += CodedOutputStreamMicro.J(4, getHeading());
                        }
                        if (hasPitch()) {
                            size += CodedOutputStreamMicro.J(5, getPitch());
                        }
                        if (hasPanoid()) {
                            size += CodedOutputStreamMicro.J(6, getPanoid());
                        }
                        if (hasUid()) {
                            size += CodedOutputStreamMicro.J(7, getUid());
                        }
                        Iterator<Integer> it2 = getDisplayPtList().iterator();
                        while (it2.hasNext()) {
                            iG += CodedOutputStreamMicro.G(it2.next().intValue());
                        }
                        int size2 = size + iG + getDisplayPtList().size();
                        if (hasIconUrl()) {
                            size2 += CodedOutputStreamMicro.J(9, getIconUrl());
                        }
                        if (hasFacePictureUrl()) {
                            size2 += CodedOutputStreamMicro.J(10, getFacePictureUrl());
                        }
                        if (hasStdTag()) {
                            size2 += CodedOutputStreamMicro.J(11, getStdTag());
                        }
                        if (hasFacePicLong()) {
                            size2 += CodedOutputStreamMicro.t(12, getFacePicLong());
                        }
                        if (hasFacePicWide()) {
                            size2 += CodedOutputStreamMicro.t(13, getFacePicWide());
                        }
                        if (hasStartAdddist()) {
                            size2 += CodedOutputStreamMicro.t(14, getStartAdddist());
                        }
                        if (hasEndAdddist()) {
                            size2 += CodedOutputStreamMicro.t(15, getEndAdddist());
                        }
                        if (hasType()) {
                            size2 += CodedOutputStreamMicro.t(16, getType());
                        }
                        if (hasDistToStepSt()) {
                            size2 += CodedOutputStreamMicro.t(17, getDistToStepSt());
                        }
                        this.cachedSize = size2;
                        return size2;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasName()) {
                            codedOutputStreamMicro.N0(1, getName());
                        }
                        Iterator<Integer> it = getSlocationList().iterator();
                        while (it.hasNext()) {
                            codedOutputStreamMicro.J0(2, it.next().intValue());
                        }
                        if (hasSide()) {
                            codedOutputStreamMicro.r0(3, getSide());
                        }
                        if (hasHeading()) {
                            codedOutputStreamMicro.N0(4, getHeading());
                        }
                        if (hasPitch()) {
                            codedOutputStreamMicro.N0(5, getPitch());
                        }
                        if (hasPanoid()) {
                            codedOutputStreamMicro.N0(6, getPanoid());
                        }
                        if (hasUid()) {
                            codedOutputStreamMicro.N0(7, getUid());
                        }
                        Iterator<Integer> it2 = getDisplayPtList().iterator();
                        while (it2.hasNext()) {
                            codedOutputStreamMicro.J0(8, it2.next().intValue());
                        }
                        if (hasIconUrl()) {
                            codedOutputStreamMicro.N0(9, getIconUrl());
                        }
                        if (hasFacePictureUrl()) {
                            codedOutputStreamMicro.N0(10, getFacePictureUrl());
                        }
                        if (hasStdTag()) {
                            codedOutputStreamMicro.N0(11, getStdTag());
                        }
                        if (hasFacePicLong()) {
                            codedOutputStreamMicro.r0(12, getFacePicLong());
                        }
                        if (hasFacePicWide()) {
                            codedOutputStreamMicro.r0(13, getFacePicWide());
                        }
                        if (hasStartAdddist()) {
                            codedOutputStreamMicro.r0(14, getStartAdddist());
                        }
                        if (hasEndAdddist()) {
                            codedOutputStreamMicro.r0(15, getEndAdddist());
                        }
                        if (hasType()) {
                            codedOutputStreamMicro.r0(16, getType());
                        }
                        if (hasDistToStepSt()) {
                            codedOutputStreamMicro.r0(17, getDistToStepSt());
                        }
                    }
                }

                public static Steps parseFrom(b bVar) throws IOException {
                    return new Steps().m26956mergeFrom(bVar);
                }

                public Steps clearCircleRoad() {
                    this.hasCircleRoad = false;
                    this.circleRoad_ = 0;
                    return this;
                }

                public Steps clearDirection() {
                    this.hasDirection = false;
                    this.direction_ = 0;
                    return this;
                }

                public Steps clearDistance() {
                    this.hasDistance = false;
                    this.distance_ = 0;
                    return this;
                }

                public Steps clearDuration() {
                    this.hasDuration = false;
                    this.duration_ = 0;
                    return this;
                }

                public Steps clearFirstLinkEndIndex() {
                    this.hasFirstLinkEndIndex = false;
                    this.firstLinkEndIndex_ = 0;
                    return this;
                }

                public Steps clearGuideType() {
                    this.hasGuideType = false;
                    this.guideType_ = 0;
                    return this;
                }

                public Steps clearHasPanid() {
                    this.hasHasPanid = false;
                    this.hasPanid_ = 0;
                    return this;
                }

                public Steps clearInstructions() {
                    this.hasInstructions = false;
                    this.instructions_ = "";
                    return this;
                }

                public Steps clearLight() {
                    this.hasLight = false;
                    this.light_ = 0;
                    return this;
                }

                public Steps clearName() {
                    this.hasName = false;
                    this.name_ = "";
                    return this;
                }

                public Steps clearRoadWidth() {
                    this.hasRoadWidth = false;
                    this.roadWidth_ = 0;
                    return this;
                }

                public Steps clearStepStatus() {
                    this.hasStepStatus = false;
                    this.stepStatus_ = 0;
                    return this;
                }

                public Steps clearTrafficType() {
                    this.hasTrafficType = false;
                    this.trafficType_ = 0;
                    return this;
                }

                public Steps clearTurnType() {
                    this.hasTurnType = false;
                    this.turnType_ = 0;
                    return this;
                }

                public Steps clearType() {
                    this.hasType = false;
                    this.type_ = 0;
                    return this;
                }

                public Steps clearWalkType() {
                    this.hasWalkType = false;
                    this.walkType_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public Steps m26956mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        switch (iH) {
                            case 0:
                                break;
                            case 8:
                                addSpath(bVar.E());
                                break;
                            case 18:
                                setInstructions(bVar.G());
                                break;
                            case 24:
                                setType(bVar.s());
                                break;
                            case 34:
                                setName(bVar.G());
                                break;
                            case 40:
                                setFirstLinkEndIndex(bVar.s());
                                break;
                            case 48:
                                setTurnType(bVar.s());
                                break;
                            case 56:
                                setWalkType(bVar.s());
                                break;
                            case 64:
                                setLight(bVar.s());
                                break;
                            case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                                setCircleRoad(bVar.s());
                                break;
                            case 80:
                                setRoadWidth(bVar.s());
                                break;
                            case 88:
                                setDistance(bVar.s());
                                break;
                            case InterfaceC5687r.f17513T /* 96 */:
                                setDuration(bVar.s());
                                break;
                            case 106:
                                Links links = new Links();
                                bVar.u(links);
                                addLinks(links);
                                break;
                            case 114:
                                Pois pois = new Pois();
                                bVar.u(pois);
                                addPois(pois);
                                break;
                            case 120:
                                setDirection(bVar.s());
                                break;
                            case 128:
                                setHasPanid(bVar.s());
                                break;
                            case InterfaceC5687r.f17588u0 /* 136 */:
                                addSstartLocation(bVar.E());
                                break;
                            case IjkMediaMeta.FF_PROFILE_H264_HIGH_444 /* 144 */:
                                addSendLocation(bVar.E());
                                break;
                            case InterfaceC5687r.f17486F0 /* 152 */:
                                addStrafficmarkLoc(bVar.s());
                                break;
                            case 160:
                                setTrafficType(bVar.s());
                                break;
                            case 168:
                                addSpath4Navi(bVar.E());
                                break;
                            case InterfaceC5687r.f17535c1 /* 176 */:
                                setStepStatus(bVar.s());
                                break;
                            case 186:
                                Pois pois2 = new Pois();
                                bVar.u(pois2);
                                addPoirefPois(pois2);
                                break;
                            case InterfaceC5687r.f17580r1 /* 194 */:
                                DetailGuideInfoV1 detailGuideInfoV1 = new DetailGuideInfoV1();
                                bVar.u(detailGuideInfoV1);
                                addCloudGuideV1(detailGuideInfoV1);
                                break;
                            case 202:
                                DetailGuideInfoV2 detailGuideInfoV2 = new DetailGuideInfoV2();
                                bVar.u(detailGuideInfoV2);
                                addCloudGuideV2(detailGuideInfoV2);
                                break;
                            case 208:
                                setGuideType(bVar.s());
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

                public Steps setCircleRoad(int i9) {
                    this.hasCircleRoad = true;
                    this.circleRoad_ = i9;
                    return this;
                }

                public Steps setDirection(int i9) {
                    this.hasDirection = true;
                    this.direction_ = i9;
                    return this;
                }

                public Steps setDistance(int i9) {
                    this.hasDistance = true;
                    this.distance_ = i9;
                    return this;
                }

                public Steps setDuration(int i9) {
                    this.hasDuration = true;
                    this.duration_ = i9;
                    return this;
                }

                public Steps setFirstLinkEndIndex(int i9) {
                    this.hasFirstLinkEndIndex = true;
                    this.firstLinkEndIndex_ = i9;
                    return this;
                }

                public Steps setGuideType(int i9) {
                    this.hasGuideType = true;
                    this.guideType_ = i9;
                    return this;
                }

                public Steps setHasPanid(int i9) {
                    this.hasHasPanid = true;
                    this.hasPanid_ = i9;
                    return this;
                }

                public Steps setInstructions(String str) {
                    this.hasInstructions = true;
                    this.instructions_ = str;
                    return this;
                }

                public Steps setLight(int i9) {
                    this.hasLight = true;
                    this.light_ = i9;
                    return this;
                }

                public Steps setName(String str) {
                    this.hasName = true;
                    this.name_ = str;
                    return this;
                }

                public Steps setRoadWidth(int i9) {
                    this.hasRoadWidth = true;
                    this.roadWidth_ = i9;
                    return this;
                }

                public Steps setStepStatus(int i9) {
                    this.hasStepStatus = true;
                    this.stepStatus_ = i9;
                    return this;
                }

                public Steps setTrafficType(int i9) {
                    this.hasTrafficType = true;
                    this.trafficType_ = i9;
                    return this;
                }

                public Steps setTurnType(int i9) {
                    this.hasTurnType = true;
                    this.turnType_ = i9;
                    return this;
                }

                public Steps setType(int i9) {
                    this.hasType = true;
                    this.type_ = i9;
                    return this;
                }

                public Steps setWalkType(int i9) {
                    this.hasWalkType = true;
                    this.walkType_ = i9;
                    return this;
                }

                public static Steps parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Steps) new Steps().mergeFrom(bArr);
                }

                public Steps addCloudGuideV1(DetailGuideInfoV1 detailGuideInfoV1) {
                    if (detailGuideInfoV1 == null) {
                        return this;
                    }
                    if (this.cloudGuideV1_.isEmpty()) {
                        this.cloudGuideV1_ = new ArrayList();
                    }
                    this.cloudGuideV1_.add(detailGuideInfoV1);
                    return this;
                }

                public Steps addCloudGuideV2(DetailGuideInfoV2 detailGuideInfoV2) {
                    if (detailGuideInfoV2 == null) {
                        return this;
                    }
                    if (this.cloudGuideV2_.isEmpty()) {
                        this.cloudGuideV2_ = new ArrayList();
                    }
                    this.cloudGuideV2_.add(detailGuideInfoV2);
                    return this;
                }

                public Steps addLinks(Links links) {
                    if (links == null) {
                        return this;
                    }
                    if (this.links_.isEmpty()) {
                        this.links_ = new ArrayList();
                    }
                    this.links_.add(links);
                    return this;
                }

                public Steps addPoirefPois(Pois pois) {
                    if (pois == null) {
                        return this;
                    }
                    if (this.poirefPois_.isEmpty()) {
                        this.poirefPois_ = new ArrayList();
                    }
                    this.poirefPois_.add(pois);
                    return this;
                }

                public Steps addPois(Pois pois) {
                    if (pois == null) {
                        return this;
                    }
                    if (this.pois_.isEmpty()) {
                        this.pois_ = new ArrayList();
                    }
                    this.pois_.add(pois);
                    return this;
                }

                public Steps addSendLocation(int i9) {
                    if (this.sendLocation_.isEmpty()) {
                        this.sendLocation_ = new ArrayList();
                    }
                    this.sendLocation_.add(Integer.valueOf(i9));
                    return this;
                }

                public Steps addSpath(int i9) {
                    if (this.spath_.isEmpty()) {
                        this.spath_ = new ArrayList();
                    }
                    this.spath_.add(Integer.valueOf(i9));
                    return this;
                }

                public Steps addSpath4Navi(int i9) {
                    if (this.spath4Navi_.isEmpty()) {
                        this.spath4Navi_ = new ArrayList();
                    }
                    this.spath4Navi_.add(Integer.valueOf(i9));
                    return this;
                }

                public Steps addSstartLocation(int i9) {
                    if (this.sstartLocation_.isEmpty()) {
                        this.sstartLocation_ = new ArrayList();
                    }
                    this.sstartLocation_.add(Integer.valueOf(i9));
                    return this;
                }

                public Steps addStrafficmarkLoc(int i9) {
                    if (this.strafficmarkLoc_.isEmpty()) {
                        this.strafficmarkLoc_ = new ArrayList();
                    }
                    this.strafficmarkLoc_.add(Integer.valueOf(i9));
                    return this;
                }

                public Steps clearCloudGuideV1() {
                    this.cloudGuideV1_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearCloudGuideV2() {
                    this.cloudGuideV2_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearLinks() {
                    this.links_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearPoirefPois() {
                    this.poirefPois_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearPois() {
                    this.pois_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearSendLocation() {
                    this.sendLocation_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearSpath() {
                    this.spath_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearSpath4Navi() {
                    this.spath4Navi_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearSstartLocation() {
                    this.sstartLocation_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearStrafficmarkLoc() {
                    this.strafficmarkLoc_ = Collections.EMPTY_LIST;
                    return this;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getCircleRoad() {
                    return this.circleRoad_;
                }

                public DetailGuideInfoV1 getCloudGuideV1(int i9) {
                    return this.cloudGuideV1_.get(i9);
                }

                public int getCloudGuideV1Count() {
                    return this.cloudGuideV1_.size();
                }

                public List<DetailGuideInfoV1> getCloudGuideV1List() {
                    return this.cloudGuideV1_;
                }

                public DetailGuideInfoV2 getCloudGuideV2(int i9) {
                    return this.cloudGuideV2_.get(i9);
                }

                public int getCloudGuideV2Count() {
                    return this.cloudGuideV2_.size();
                }

                public List<DetailGuideInfoV2> getCloudGuideV2List() {
                    return this.cloudGuideV2_;
                }

                public int getDirection() {
                    return this.direction_;
                }

                public int getDistance() {
                    return this.distance_;
                }

                public int getDuration() {
                    return this.duration_;
                }

                public int getFirstLinkEndIndex() {
                    return this.firstLinkEndIndex_;
                }

                public int getGuideType() {
                    return this.guideType_;
                }

                public int getHasPanid() {
                    return this.hasPanid_;
                }

                public String getInstructions() {
                    return this.instructions_;
                }

                public int getLight() {
                    return this.light_;
                }

                public Links getLinks(int i9) {
                    return this.links_.get(i9);
                }

                public int getLinksCount() {
                    return this.links_.size();
                }

                public List<Links> getLinksList() {
                    return this.links_;
                }

                public String getName() {
                    return this.name_;
                }

                public Pois getPoirefPois(int i9) {
                    return this.poirefPois_.get(i9);
                }

                public int getPoirefPoisCount() {
                    return this.poirefPois_.size();
                }

                public List<Pois> getPoirefPoisList() {
                    return this.poirefPois_;
                }

                public Pois getPois(int i9) {
                    return this.pois_.get(i9);
                }

                public int getPoisCount() {
                    return this.pois_.size();
                }

                public List<Pois> getPoisList() {
                    return this.pois_;
                }

                public int getRoadWidth() {
                    return this.roadWidth_;
                }

                public int getSendLocation(int i9) {
                    return this.sendLocation_.get(i9).intValue();
                }

                public int getSendLocationCount() {
                    return this.sendLocation_.size();
                }

                public List<Integer> getSendLocationList() {
                    return this.sendLocation_;
                }

                public int getSpath(int i9) {
                    return this.spath_.get(i9).intValue();
                }

                public int getSpath4Navi(int i9) {
                    return this.spath4Navi_.get(i9).intValue();
                }

                public int getSpath4NaviCount() {
                    return this.spath4Navi_.size();
                }

                public List<Integer> getSpath4NaviList() {
                    return this.spath4Navi_;
                }

                public int getSpathCount() {
                    return this.spath_.size();
                }

                public List<Integer> getSpathList() {
                    return this.spath_;
                }

                public int getSstartLocation(int i9) {
                    return this.sstartLocation_.get(i9).intValue();
                }

                public int getSstartLocationCount() {
                    return this.sstartLocation_.size();
                }

                public List<Integer> getSstartLocationList() {
                    return this.sstartLocation_;
                }

                public int getStepStatus() {
                    return this.stepStatus_;
                }

                public int getStrafficmarkLoc(int i9) {
                    return this.strafficmarkLoc_.get(i9).intValue();
                }

                public int getStrafficmarkLocCount() {
                    return this.strafficmarkLoc_.size();
                }

                public List<Integer> getStrafficmarkLocList() {
                    return this.strafficmarkLoc_;
                }

                public int getTrafficType() {
                    return this.trafficType_;
                }

                public int getTurnType() {
                    return this.turnType_;
                }

                public int getType() {
                    return this.type_;
                }

                public int getWalkType() {
                    return this.walkType_;
                }

                public boolean hasCircleRoad() {
                    return this.hasCircleRoad;
                }

                public boolean hasDirection() {
                    return this.hasDirection;
                }

                public boolean hasDistance() {
                    return this.hasDistance;
                }

                public boolean hasDuration() {
                    return this.hasDuration;
                }

                public boolean hasFirstLinkEndIndex() {
                    return this.hasFirstLinkEndIndex;
                }

                public boolean hasGuideType() {
                    return this.hasGuideType;
                }

                public boolean hasHasPanid() {
                    return this.hasHasPanid;
                }

                public boolean hasInstructions() {
                    return this.hasInstructions;
                }

                public boolean hasLight() {
                    return this.hasLight;
                }

                public boolean hasName() {
                    return this.hasName;
                }

                public boolean hasRoadWidth() {
                    return this.hasRoadWidth;
                }

                public boolean hasStepStatus() {
                    return this.hasStepStatus;
                }

                public boolean hasTrafficType() {
                    return this.hasTrafficType;
                }

                public boolean hasTurnType() {
                    return this.hasTurnType;
                }

                public boolean hasType() {
                    return this.hasType;
                }

                public boolean hasWalkType() {
                    return this.hasWalkType;
                }

                public Steps setCloudGuideV1(int i9, DetailGuideInfoV1 detailGuideInfoV1) {
                    if (detailGuideInfoV1 == null) {
                        return this;
                    }
                    this.cloudGuideV1_.set(i9, detailGuideInfoV1);
                    return this;
                }

                public Steps setCloudGuideV2(int i9, DetailGuideInfoV2 detailGuideInfoV2) {
                    if (detailGuideInfoV2 == null) {
                        return this;
                    }
                    this.cloudGuideV2_.set(i9, detailGuideInfoV2);
                    return this;
                }

                public Steps setLinks(int i9, Links links) {
                    if (links == null) {
                        return this;
                    }
                    this.links_.set(i9, links);
                    return this;
                }

                public Steps setPoirefPois(int i9, Pois pois) {
                    if (pois == null) {
                        return this;
                    }
                    this.poirefPois_.set(i9, pois);
                    return this;
                }

                public Steps setPois(int i9, Pois pois) {
                    if (pois == null) {
                        return this;
                    }
                    this.pois_.set(i9, pois);
                    return this;
                }

                public Steps setSendLocation(int i9, int i10) {
                    this.sendLocation_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public Steps setSpath(int i9, int i10) {
                    this.spath_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public Steps setSpath4Navi(int i9, int i10) {
                    this.spath4Navi_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public Steps setSstartLocation(int i9, int i10) {
                    this.sstartLocation_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public Steps setStrafficmarkLoc(int i9, int i10) {
                    this.strafficmarkLoc_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public Steps() {
                    List list = Collections.EMPTY_LIST;
                    this.links_ = list;
                    this.pois_ = list;
                    this.spath_ = list;
                    this.instructions_ = "";
                    this.type_ = 0;
                    this.name_ = "";
                    this.firstLinkEndIndex_ = 0;
                    this.turnType_ = 0;
                    this.walkType_ = 0;
                    this.light_ = 0;
                    this.circleRoad_ = 0;
                    this.roadWidth_ = 0;
                    this.distance_ = 0;
                    this.duration_ = 0;
                    this.direction_ = 0;
                    this.hasPanid_ = 0;
                    this.sstartLocation_ = list;
                    this.sendLocation_ = list;
                    this.strafficmarkLoc_ = list;
                    this.trafficType_ = 0;
                    this.spath4Navi_ = list;
                    this.stepStatus_ = 0;
                    this.poirefPois_ = list;
                    this.cloudGuideV1_ = list;
                    this.cloudGuideV2_ = list;
                    this.guideType_ = 0;
                    this.cachedSize = -1;
                }

                public final Steps clear() {
                    clearLinks();
                    clearPois();
                    clearSpath();
                    clearInstructions();
                    clearType();
                    clearName();
                    clearFirstLinkEndIndex();
                    clearTurnType();
                    clearWalkType();
                    clearLight();
                    clearCircleRoad();
                    clearRoadWidth();
                    clearDistance();
                    clearDuration();
                    clearDirection();
                    clearHasPanid();
                    clearSstartLocation();
                    clearSendLocation();
                    clearStrafficmarkLoc();
                    clearTrafficType();
                    clearSpath4Navi();
                    clearStepStatus();
                    clearPoirefPois();
                    clearCloudGuideV1();
                    clearCloudGuideV2();
                    clearGuideType();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    Iterator<Integer> it = getSpathList().iterator();
                    int iG = 0;
                    int iG2 = 0;
                    while (it.hasNext()) {
                        iG2 += CodedOutputStreamMicro.G(it.next().intValue());
                    }
                    int size = iG2 + getSpathList().size();
                    if (hasInstructions()) {
                        size += CodedOutputStreamMicro.J(2, getInstructions());
                    }
                    if (hasType()) {
                        size += CodedOutputStreamMicro.t(3, getType());
                    }
                    if (hasName()) {
                        size += CodedOutputStreamMicro.J(4, getName());
                    }
                    if (hasFirstLinkEndIndex()) {
                        size += CodedOutputStreamMicro.t(5, getFirstLinkEndIndex());
                    }
                    if (hasTurnType()) {
                        size += CodedOutputStreamMicro.t(6, getTurnType());
                    }
                    if (hasWalkType()) {
                        size += CodedOutputStreamMicro.t(7, getWalkType());
                    }
                    if (hasLight()) {
                        size += CodedOutputStreamMicro.t(8, getLight());
                    }
                    if (hasCircleRoad()) {
                        size += CodedOutputStreamMicro.t(9, getCircleRoad());
                    }
                    if (hasRoadWidth()) {
                        size += CodedOutputStreamMicro.t(10, getRoadWidth());
                    }
                    if (hasDistance()) {
                        size += CodedOutputStreamMicro.t(11, getDistance());
                    }
                    if (hasDuration()) {
                        size += CodedOutputStreamMicro.t(12, getDuration());
                    }
                    Iterator<Links> it2 = getLinksList().iterator();
                    while (it2.hasNext()) {
                        size += CodedOutputStreamMicro.x(13, it2.next());
                    }
                    Iterator<Pois> it3 = getPoisList().iterator();
                    while (it3.hasNext()) {
                        size += CodedOutputStreamMicro.x(14, it3.next());
                    }
                    if (hasDirection()) {
                        size += CodedOutputStreamMicro.t(15, getDirection());
                    }
                    if (hasHasPanid()) {
                        size += CodedOutputStreamMicro.t(16, getHasPanid());
                    }
                    Iterator<Integer> it4 = getSstartLocationList().iterator();
                    int iG3 = 0;
                    while (it4.hasNext()) {
                        iG3 += CodedOutputStreamMicro.G(it4.next().intValue());
                    }
                    int size2 = size + iG3 + (getSstartLocationList().size() * 2);
                    Iterator<Integer> it5 = getSendLocationList().iterator();
                    int iG4 = 0;
                    while (it5.hasNext()) {
                        iG4 += CodedOutputStreamMicro.G(it5.next().intValue());
                    }
                    int size3 = size2 + iG4 + (getSendLocationList().size() * 2);
                    Iterator<Integer> it6 = getStrafficmarkLocList().iterator();
                    int iU = 0;
                    while (it6.hasNext()) {
                        iU += CodedOutputStreamMicro.u(it6.next().intValue());
                    }
                    int size4 = size3 + iU + (getStrafficmarkLocList().size() * 2);
                    if (hasTrafficType()) {
                        size4 += CodedOutputStreamMicro.t(20, getTrafficType());
                    }
                    Iterator<Integer> it7 = getSpath4NaviList().iterator();
                    while (it7.hasNext()) {
                        iG += CodedOutputStreamMicro.G(it7.next().intValue());
                    }
                    int size5 = size4 + iG + (getSpath4NaviList().size() * 2);
                    if (hasStepStatus()) {
                        size5 += CodedOutputStreamMicro.t(22, getStepStatus());
                    }
                    Iterator<Pois> it8 = getPoirefPoisList().iterator();
                    while (it8.hasNext()) {
                        size5 += CodedOutputStreamMicro.x(23, it8.next());
                    }
                    Iterator<DetailGuideInfoV1> it9 = getCloudGuideV1List().iterator();
                    while (it9.hasNext()) {
                        size5 += CodedOutputStreamMicro.x(24, it9.next());
                    }
                    Iterator<DetailGuideInfoV2> it10 = getCloudGuideV2List().iterator();
                    while (it10.hasNext()) {
                        size5 += CodedOutputStreamMicro.x(25, it10.next());
                    }
                    if (hasGuideType()) {
                        size5 += CodedOutputStreamMicro.t(26, getGuideType());
                    }
                    this.cachedSize = size5;
                    return size5;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    Iterator<Integer> it = getSpathList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.J0(1, it.next().intValue());
                    }
                    if (hasInstructions()) {
                        codedOutputStreamMicro.N0(2, getInstructions());
                    }
                    if (hasType()) {
                        codedOutputStreamMicro.r0(3, getType());
                    }
                    if (hasName()) {
                        codedOutputStreamMicro.N0(4, getName());
                    }
                    if (hasFirstLinkEndIndex()) {
                        codedOutputStreamMicro.r0(5, getFirstLinkEndIndex());
                    }
                    if (hasTurnType()) {
                        codedOutputStreamMicro.r0(6, getTurnType());
                    }
                    if (hasWalkType()) {
                        codedOutputStreamMicro.r0(7, getWalkType());
                    }
                    if (hasLight()) {
                        codedOutputStreamMicro.r0(8, getLight());
                    }
                    if (hasCircleRoad()) {
                        codedOutputStreamMicro.r0(9, getCircleRoad());
                    }
                    if (hasRoadWidth()) {
                        codedOutputStreamMicro.r0(10, getRoadWidth());
                    }
                    if (hasDistance()) {
                        codedOutputStreamMicro.r0(11, getDistance());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.r0(12, getDuration());
                    }
                    Iterator<Links> it2 = getLinksList().iterator();
                    while (it2.hasNext()) {
                        codedOutputStreamMicro.v0(13, it2.next());
                    }
                    Iterator<Pois> it3 = getPoisList().iterator();
                    while (it3.hasNext()) {
                        codedOutputStreamMicro.v0(14, it3.next());
                    }
                    if (hasDirection()) {
                        codedOutputStreamMicro.r0(15, getDirection());
                    }
                    if (hasHasPanid()) {
                        codedOutputStreamMicro.r0(16, getHasPanid());
                    }
                    Iterator<Integer> it4 = getSstartLocationList().iterator();
                    while (it4.hasNext()) {
                        codedOutputStreamMicro.J0(17, it4.next().intValue());
                    }
                    Iterator<Integer> it5 = getSendLocationList().iterator();
                    while (it5.hasNext()) {
                        codedOutputStreamMicro.J0(18, it5.next().intValue());
                    }
                    Iterator<Integer> it6 = getStrafficmarkLocList().iterator();
                    while (it6.hasNext()) {
                        codedOutputStreamMicro.r0(19, it6.next().intValue());
                    }
                    if (hasTrafficType()) {
                        codedOutputStreamMicro.r0(20, getTrafficType());
                    }
                    Iterator<Integer> it7 = getSpath4NaviList().iterator();
                    while (it7.hasNext()) {
                        codedOutputStreamMicro.J0(21, it7.next().intValue());
                    }
                    if (hasStepStatus()) {
                        codedOutputStreamMicro.r0(22, getStepStatus());
                    }
                    Iterator<Pois> it8 = getPoirefPoisList().iterator();
                    while (it8.hasNext()) {
                        codedOutputStreamMicro.v0(23, it8.next());
                    }
                    Iterator<DetailGuideInfoV1> it9 = getCloudGuideV1List().iterator();
                    while (it9.hasNext()) {
                        codedOutputStreamMicro.v0(24, it9.next());
                    }
                    Iterator<DetailGuideInfoV2> it10 = getCloudGuideV2List().iterator();
                    while (it10.hasNext()) {
                        codedOutputStreamMicro.v0(25, it10.next());
                    }
                    if (hasGuideType()) {
                        codedOutputStreamMicro.r0(26, getGuideType());
                    }
                }
            }

            public static Legs parseFrom(b bVar) throws IOException {
                return new Legs().m26953mergeFrom(bVar);
            }

            public Legs clearDistance() {
                this.hasDistance = false;
                this.distance_ = 0;
                return this;
            }

            public Legs clearDuration() {
                this.hasDuration = false;
                this.duration_ = 0;
                return this;
            }

            public Legs clearEndAddress() {
                this.hasEndAddress = false;
                this.endAddress_ = "";
                return this;
            }

            public Legs clearEndDist() {
                this.hasEndDist = false;
                this.endDist_ = 0;
                return this;
            }

            public Legs clearLegLinked() {
                this.hasLegLinked = false;
                this.legLinked_ = null;
                return this;
            }

            public Legs clearSide() {
                this.hasSide = false;
                this.side_ = 0;
                return this;
            }

            public Legs clearStartAddress() {
                this.hasStartAddress = false;
                this.startAddress_ = "";
                return this;
            }

            public Legs clearStartDist() {
                this.hasStartDist = false;
                this.startDist_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Legs m26953mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 8:
                            addSstartLocation(bVar.E());
                            break;
                        case 16:
                            addSendLocation(bVar.E());
                            break;
                        case 26:
                            setStartAddress(bVar.G());
                            break;
                        case 34:
                            setEndAddress(bVar.G());
                            break;
                        case 40:
                            setDistance(bVar.s());
                            break;
                        case 48:
                            setDuration(bVar.s());
                            break;
                        case 56:
                            setSide(bVar.s());
                            break;
                        case 64:
                            setStartDist(bVar.s());
                            break;
                        case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                            setEndDist(bVar.s());
                            break;
                        case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                            Steps steps = new Steps();
                            bVar.u(steps);
                            addSteps(steps);
                            break;
                        case InterfaceC5441d.f15849i /* 90 */:
                            ConnectedPois connectedPois = new ConnectedPois();
                            bVar.u(connectedPois);
                            addConnectedPois(connectedPois);
                            break;
                        case 98:
                            LegLinked legLinked = new LegLinked();
                            bVar.u(legLinked);
                            setLegLinked(legLinked);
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

            public Legs setDistance(int i9) {
                this.hasDistance = true;
                this.distance_ = i9;
                return this;
            }

            public Legs setDuration(int i9) {
                this.hasDuration = true;
                this.duration_ = i9;
                return this;
            }

            public Legs setEndAddress(String str) {
                this.hasEndAddress = true;
                this.endAddress_ = str;
                return this;
            }

            public Legs setEndDist(int i9) {
                this.hasEndDist = true;
                this.endDist_ = i9;
                return this;
            }

            public Legs setSide(int i9) {
                this.hasSide = true;
                this.side_ = i9;
                return this;
            }

            public Legs setStartAddress(String str) {
                this.hasStartAddress = true;
                this.startAddress_ = str;
                return this;
            }

            public Legs setStartDist(int i9) {
                this.hasStartDist = true;
                this.startDist_ = i9;
                return this;
            }

            public static Legs parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Legs) new Legs().mergeFrom(bArr);
            }

            public Legs addConnectedPois(ConnectedPois connectedPois) {
                if (connectedPois == null) {
                    return this;
                }
                if (this.connectedPois_.isEmpty()) {
                    this.connectedPois_ = new ArrayList();
                }
                this.connectedPois_.add(connectedPois);
                return this;
            }

            public Legs addSendLocation(int i9) {
                if (this.sendLocation_.isEmpty()) {
                    this.sendLocation_ = new ArrayList();
                }
                this.sendLocation_.add(Integer.valueOf(i9));
                return this;
            }

            public Legs addSstartLocation(int i9) {
                if (this.sstartLocation_.isEmpty()) {
                    this.sstartLocation_ = new ArrayList();
                }
                this.sstartLocation_.add(Integer.valueOf(i9));
                return this;
            }

            public Legs addSteps(Steps steps) {
                if (steps == null) {
                    return this;
                }
                if (this.steps_.isEmpty()) {
                    this.steps_ = new ArrayList();
                }
                this.steps_.add(steps);
                return this;
            }

            public Legs clearConnectedPois() {
                this.connectedPois_ = Collections.EMPTY_LIST;
                return this;
            }

            public Legs clearSendLocation() {
                this.sendLocation_ = Collections.EMPTY_LIST;
                return this;
            }

            public Legs clearSstartLocation() {
                this.sstartLocation_ = Collections.EMPTY_LIST;
                return this;
            }

            public Legs clearSteps() {
                this.steps_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public ConnectedPois getConnectedPois(int i9) {
                return this.connectedPois_.get(i9);
            }

            public int getConnectedPoisCount() {
                return this.connectedPois_.size();
            }

            public List<ConnectedPois> getConnectedPoisList() {
                return this.connectedPois_;
            }

            public int getDistance() {
                return this.distance_;
            }

            public int getDuration() {
                return this.duration_;
            }

            public String getEndAddress() {
                return this.endAddress_;
            }

            public int getEndDist() {
                return this.endDist_;
            }

            public LegLinked getLegLinked() {
                return this.legLinked_;
            }

            public int getSendLocation(int i9) {
                return this.sendLocation_.get(i9).intValue();
            }

            public int getSendLocationCount() {
                return this.sendLocation_.size();
            }

            public List<Integer> getSendLocationList() {
                return this.sendLocation_;
            }

            public int getSide() {
                return this.side_;
            }

            public int getSstartLocation(int i9) {
                return this.sstartLocation_.get(i9).intValue();
            }

            public int getSstartLocationCount() {
                return this.sstartLocation_.size();
            }

            public List<Integer> getSstartLocationList() {
                return this.sstartLocation_;
            }

            public String getStartAddress() {
                return this.startAddress_;
            }

            public int getStartDist() {
                return this.startDist_;
            }

            public Steps getSteps(int i9) {
                return this.steps_.get(i9);
            }

            public int getStepsCount() {
                return this.steps_.size();
            }

            public List<Steps> getStepsList() {
                return this.steps_;
            }

            public boolean hasDistance() {
                return this.hasDistance;
            }

            public boolean hasDuration() {
                return this.hasDuration;
            }

            public boolean hasEndAddress() {
                return this.hasEndAddress;
            }

            public boolean hasEndDist() {
                return this.hasEndDist;
            }

            public boolean hasLegLinked() {
                return this.hasLegLinked;
            }

            public boolean hasSide() {
                return this.hasSide;
            }

            public boolean hasStartAddress() {
                return this.hasStartAddress;
            }

            public boolean hasStartDist() {
                return this.hasStartDist;
            }

            public Legs setConnectedPois(int i9, ConnectedPois connectedPois) {
                if (connectedPois == null) {
                    return this;
                }
                this.connectedPois_.set(i9, connectedPois);
                return this;
            }

            public Legs setLegLinked(LegLinked legLinked) {
                if (legLinked == null) {
                    return clearLegLinked();
                }
                this.hasLegLinked = true;
                this.legLinked_ = legLinked;
                return this;
            }

            public Legs setSendLocation(int i9, int i10) {
                this.sendLocation_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public Legs setSstartLocation(int i9, int i10) {
                this.sstartLocation_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public Legs setSteps(int i9, Steps steps) {
                if (steps == null) {
                    return this;
                }
                this.steps_.set(i9, steps);
                return this;
            }

            public Legs() {
                List list = Collections.EMPTY_LIST;
                this.steps_ = list;
                this.sstartLocation_ = list;
                this.sendLocation_ = list;
                this.startAddress_ = "";
                this.endAddress_ = "";
                this.distance_ = 0;
                this.duration_ = 0;
                this.side_ = 0;
                this.startDist_ = 0;
                this.endDist_ = 0;
                this.connectedPois_ = list;
                this.legLinked_ = null;
                this.cachedSize = -1;
            }

            public final Legs clear() {
                clearSteps();
                clearSstartLocation();
                clearSendLocation();
                clearStartAddress();
                clearEndAddress();
                clearDistance();
                clearDuration();
                clearSide();
                clearStartDist();
                clearEndDist();
                clearConnectedPois();
                clearLegLinked();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                Iterator<Integer> it = getSstartLocationList().iterator();
                int iG = 0;
                int iG2 = 0;
                while (it.hasNext()) {
                    iG2 += CodedOutputStreamMicro.G(it.next().intValue());
                }
                int size = iG2 + getSstartLocationList().size();
                Iterator<Integer> it2 = getSendLocationList().iterator();
                while (it2.hasNext()) {
                    iG += CodedOutputStreamMicro.G(it2.next().intValue());
                }
                int size2 = size + iG + getSendLocationList().size();
                if (hasStartAddress()) {
                    size2 += CodedOutputStreamMicro.J(3, getStartAddress());
                }
                if (hasEndAddress()) {
                    size2 += CodedOutputStreamMicro.J(4, getEndAddress());
                }
                if (hasDistance()) {
                    size2 += CodedOutputStreamMicro.t(5, getDistance());
                }
                if (hasDuration()) {
                    size2 += CodedOutputStreamMicro.t(6, getDuration());
                }
                if (hasSide()) {
                    size2 += CodedOutputStreamMicro.t(7, getSide());
                }
                if (hasStartDist()) {
                    size2 += CodedOutputStreamMicro.t(8, getStartDist());
                }
                if (hasEndDist()) {
                    size2 += CodedOutputStreamMicro.t(9, getEndDist());
                }
                Iterator<Steps> it3 = getStepsList().iterator();
                while (it3.hasNext()) {
                    size2 += CodedOutputStreamMicro.x(10, it3.next());
                }
                Iterator<ConnectedPois> it4 = getConnectedPoisList().iterator();
                while (it4.hasNext()) {
                    size2 += CodedOutputStreamMicro.x(11, it4.next());
                }
                if (hasLegLinked()) {
                    size2 += CodedOutputStreamMicro.x(12, getLegLinked());
                }
                this.cachedSize = size2;
                return size2;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<Integer> it = getSstartLocationList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.J0(1, it.next().intValue());
                }
                Iterator<Integer> it2 = getSendLocationList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.J0(2, it2.next().intValue());
                }
                if (hasStartAddress()) {
                    codedOutputStreamMicro.N0(3, getStartAddress());
                }
                if (hasEndAddress()) {
                    codedOutputStreamMicro.N0(4, getEndAddress());
                }
                if (hasDistance()) {
                    codedOutputStreamMicro.r0(5, getDistance());
                }
                if (hasDuration()) {
                    codedOutputStreamMicro.r0(6, getDuration());
                }
                if (hasSide()) {
                    codedOutputStreamMicro.r0(7, getSide());
                }
                if (hasStartDist()) {
                    codedOutputStreamMicro.r0(8, getStartDist());
                }
                if (hasEndDist()) {
                    codedOutputStreamMicro.r0(9, getEndDist());
                }
                Iterator<Steps> it3 = getStepsList().iterator();
                while (it3.hasNext()) {
                    codedOutputStreamMicro.v0(10, it3.next());
                }
                Iterator<ConnectedPois> it4 = getConnectedPoisList().iterator();
                while (it4.hasNext()) {
                    codedOutputStreamMicro.v0(11, it4.next());
                }
                if (hasLegLinked()) {
                    codedOutputStreamMicro.v0(12, getLegLinked());
                }
            }
        }

        public static final class Milestone extends c {
            public static final int DIS_FIELD_NUMBER = 1;
            public static final int PT_FIELD_NUMBER = 2;
            private boolean hasDis;
            private int dis_ = 0;
            private List<Integer> pt_ = Collections.EMPTY_LIST;
            private int cachedSize = -1;

            public static Milestone parseFrom(b bVar) throws IOException {
                return new Milestone().m26962mergeFrom(bVar);
            }

            public Milestone clearDis() {
                this.hasDis = false;
                this.dis_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Milestone m26962mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setDis(bVar.s());
                    } else if (iH == 16) {
                        addPt(bVar.E());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public Milestone setDis(int i9) {
                this.hasDis = true;
                this.dis_ = i9;
                return this;
            }

            public static Milestone parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Milestone) new Milestone().mergeFrom(bArr);
            }

            public Milestone addPt(int i9) {
                if (this.pt_.isEmpty()) {
                    this.pt_ = new ArrayList();
                }
                this.pt_.add(Integer.valueOf(i9));
                return this;
            }

            public Milestone clearPt() {
                this.pt_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getDis() {
                return this.dis_;
            }

            public int getPt(int i9) {
                return this.pt_.get(i9).intValue();
            }

            public int getPtCount() {
                return this.pt_.size();
            }

            public List<Integer> getPtList() {
                return this.pt_;
            }

            public boolean hasDis() {
                return this.hasDis;
            }

            public Milestone setPt(int i9, int i10) {
                this.pt_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public final Milestone clear() {
                clearDis();
                clearPt();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iT;
                int iG = 0;
                if (hasDis()) {
                    iT = CodedOutputStreamMicro.t(1, getDis());
                } else {
                    iT = 0;
                }
                Iterator<Integer> it = getPtList().iterator();
                while (it.hasNext()) {
                    iG += CodedOutputStreamMicro.G(it.next().intValue());
                }
                int size = iT + iG + getPtList().size();
                this.cachedSize = size;
                return size;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDis()) {
                    codedOutputStreamMicro.r0(1, getDis());
                }
                Iterator<Integer> it = getPtList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.J0(2, it.next().intValue());
                }
            }
        }

        public static final class OtherInfo extends c {
            public static final int LIGHT_NUM_FIELD_NUMBER = 1;
            private boolean hasLightNum;
            private int lightNum_ = 0;
            private int cachedSize = -1;

            public static OtherInfo parseFrom(b bVar) throws IOException {
                return new OtherInfo().m26963mergeFrom(bVar);
            }

            public OtherInfo clearLightNum() {
                this.hasLightNum = false;
                this.lightNum_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public OtherInfo m26963mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setLightNum(bVar.s());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public OtherInfo setLightNum(int i9) {
                this.hasLightNum = true;
                this.lightNum_ = i9;
                return this;
            }

            public static OtherInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (OtherInfo) new OtherInfo().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getLightNum() {
                return this.lightNum_;
            }

            public boolean hasLightNum() {
                return this.hasLightNum;
            }

            public final OtherInfo clear() {
                clearLightNum();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iT;
                if (hasLightNum()) {
                    iT = CodedOutputStreamMicro.t(1, getLightNum());
                } else {
                    iT = 0;
                }
                this.cachedSize = iT;
                return iT;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasLightNum()) {
                    codedOutputStreamMicro.r0(1, getLightNum());
                }
            }
        }

        public static final class PolicyInfo extends c {
            public static final int END_FIELD_NUMBER = 4;
            public static final int LABEL_FIELD_NUMBER = 2;
            public static final int PREVIEW_ROUTE_SCENE_FIELD_NUMBER = 7;
            public static final int RESULT_CARDS_FIELD_NUMBER = 6;
            public static final int RT_IDX_FIELD_NUMBER = 1;
            public static final int START_FIELD_NUMBER = 3;
            public static final int TAXI_FIELD_NUMBER = 5;
            private int cachedSize;
            private List<Point_Info> end_;
            private boolean hasLabel;
            private boolean hasPreviewRouteScene;
            private boolean hasRtIdx;
            private boolean hasStart;
            private boolean hasTaxi;
            private PreviewRouteSceneInfo previewRouteScene_;
            private List<ResultCardInfo> resultCards_;
            private Taxi taxi_;
            private int rtIdx_ = 0;
            private String label_ = "";
            private Point_Info start_ = null;

            public static final class Point_Info extends c {
                public static final int BUILDINGNAME_FIELD_NUMBER = 9;
                public static final int BUILDING_FIELD_NUMBER = 6;
                public static final int BUILDING_INFOS_FIELD_NUMBER = 11;
                public static final int DISPT_FIELD_NUMBER = 8;
                public static final int FLOOR_FIELD_NUMBER = 5;
                public static final int FLOOR_INFO_FIELD_NUMBER = 10;
                public static final int GPT_FIELD_NUMBER = 7;
                public static final int INDOOR_LOC_TECH_FIELD_NUMBER = 13;
                public static final int NAME_FIELD_NUMBER = 2;
                public static final int PT_FIELD_NUMBER = 1;
                public static final int REALITY_POINT_GIF_URL_FIELD_NUMBER = 14;
                public static final int RT_BUS_FIELD_NUMBER = 16;
                public static final int SPT_FIELD_NUMBER = 4;
                public static final int SUBUID_FIELD_NUMBER = 15;
                public static final int T_INFO_FIELD_NUMBER = 12;
                public static final int UID_FIELD_NUMBER = 3;
                private BuildingInfos buildingInfos_;
                private String building_;
                private String buildingname_;
                private int cachedSize;
                private List<Integer> dispt_;
                private String floorInfo_;
                private String floor_;
                private List<Integer> gpt_;
                private boolean hasBuilding;
                private boolean hasBuildingInfos;
                private boolean hasBuildingname;
                private boolean hasFloor;
                private boolean hasFloorInfo;
                private boolean hasIndoorLocTech;
                private boolean hasName;
                private boolean hasPt;
                private boolean hasRealityPointGifUrl;
                private boolean hasRtBus;
                private boolean hasSubuid;
                private boolean hasUid;
                private int indoorLocTech_;
                private String realityPointGifUrl_;
                private int rtBus_;
                private List<Integer> spt_;
                private String subuid_;
                private List<TrafficHubPort> tInfo_;
                private String pt_ = "";
                private String name_ = "";
                private String uid_ = "";

                public static final class BuildingInfos extends c {
                    public static final int BID_FIELD_NUMBER = 1;
                    public static final int FLOORLIST_FIELD_NUMBER = 3;
                    public static final int NAME_FIELD_NUMBER = 2;
                    private boolean hasBid;
                    private boolean hasFloorlist;
                    private boolean hasName;
                    private String bid_ = "";
                    private String name_ = "";
                    private String floorlist_ = "";
                    private int cachedSize = -1;

                    public static BuildingInfos parseFrom(b bVar) throws IOException {
                        return new BuildingInfos().m26966mergeFrom(bVar);
                    }

                    public BuildingInfos clearBid() {
                        this.hasBid = false;
                        this.bid_ = "";
                        return this;
                    }

                    public BuildingInfos clearFloorlist() {
                        this.hasFloorlist = false;
                        this.floorlist_ = "";
                        return this;
                    }

                    public BuildingInfos clearName() {
                        this.hasName = false;
                        this.name_ = "";
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public BuildingInfos m26966mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 10) {
                                setBid(bVar.G());
                            } else if (iH == 18) {
                                setName(bVar.G());
                            } else if (iH == 26) {
                                setFloorlist(bVar.G());
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public BuildingInfos setBid(String str) {
                        this.hasBid = true;
                        this.bid_ = str;
                        return this;
                    }

                    public BuildingInfos setFloorlist(String str) {
                        this.hasFloorlist = true;
                        this.floorlist_ = str;
                        return this;
                    }

                    public BuildingInfos setName(String str) {
                        this.hasName = true;
                        this.name_ = str;
                        return this;
                    }

                    public static BuildingInfos parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (BuildingInfos) new BuildingInfos().mergeFrom(bArr);
                    }

                    public String getBid() {
                        return this.bid_;
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public String getFloorlist() {
                        return this.floorlist_;
                    }

                    public String getName() {
                        return this.name_;
                    }

                    public boolean hasBid() {
                        return this.hasBid;
                    }

                    public boolean hasFloorlist() {
                        return this.hasFloorlist;
                    }

                    public boolean hasName() {
                        return this.hasName;
                    }

                    public final BuildingInfos clear() {
                        clearBid();
                        clearName();
                        clearFloorlist();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iJ;
                        if (hasBid()) {
                            iJ = CodedOutputStreamMicro.J(1, getBid());
                        } else {
                            iJ = 0;
                        }
                        if (hasName()) {
                            iJ += CodedOutputStreamMicro.J(2, getName());
                        }
                        if (hasFloorlist()) {
                            iJ += CodedOutputStreamMicro.J(3, getFloorlist());
                        }
                        this.cachedSize = iJ;
                        return iJ;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasBid()) {
                            codedOutputStreamMicro.N0(1, getBid());
                        }
                        if (hasName()) {
                            codedOutputStreamMicro.N0(2, getName());
                        }
                        if (hasFloorlist()) {
                            codedOutputStreamMicro.N0(3, getFloorlist());
                        }
                    }
                }

                public static final class TrafficHubPort extends c {
                    public static final int NAME_FIELD_NUMBER = 1;
                    public static final int TYPE_FIELD_NUMBER = 2;
                    private boolean hasName;
                    private boolean hasType;
                    private String name_ = "";
                    private int type_ = 0;
                    private int cachedSize = -1;

                    public static TrafficHubPort parseFrom(b bVar) throws IOException {
                        return new TrafficHubPort().m26967mergeFrom(bVar);
                    }

                    public TrafficHubPort clearName() {
                        this.hasName = false;
                        this.name_ = "";
                        return this;
                    }

                    public TrafficHubPort clearType() {
                        this.hasType = false;
                        this.type_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public TrafficHubPort m26967mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 10) {
                                setName(bVar.G());
                            } else if (iH == 16) {
                                setType(bVar.E());
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public TrafficHubPort setName(String str) {
                        this.hasName = true;
                        this.name_ = str;
                        return this;
                    }

                    public TrafficHubPort setType(int i9) {
                        this.hasType = true;
                        this.type_ = i9;
                        return this;
                    }

                    public static TrafficHubPort parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (TrafficHubPort) new TrafficHubPort().mergeFrom(bArr);
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public String getName() {
                        return this.name_;
                    }

                    public int getType() {
                        return this.type_;
                    }

                    public boolean hasName() {
                        return this.hasName;
                    }

                    public boolean hasType() {
                        return this.hasType;
                    }

                    public final TrafficHubPort clear() {
                        clearName();
                        clearType();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iF;
                        if (hasName()) {
                            iF = CodedOutputStreamMicro.J(1, getName());
                        } else {
                            iF = 0;
                        }
                        if (hasType()) {
                            iF += CodedOutputStreamMicro.F(2, getType());
                        }
                        this.cachedSize = iF;
                        return iF;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasName()) {
                            codedOutputStreamMicro.N0(1, getName());
                        }
                        if (hasType()) {
                            codedOutputStreamMicro.J0(2, getType());
                        }
                    }
                }

                public static Point_Info parseFrom(b bVar) throws IOException {
                    return new Point_Info().m26965mergeFrom(bVar);
                }

                public Point_Info clearBuilding() {
                    this.hasBuilding = false;
                    this.building_ = "";
                    return this;
                }

                public Point_Info clearBuildingInfos() {
                    this.hasBuildingInfos = false;
                    this.buildingInfos_ = null;
                    return this;
                }

                public Point_Info clearBuildingname() {
                    this.hasBuildingname = false;
                    this.buildingname_ = "";
                    return this;
                }

                public Point_Info clearFloor() {
                    this.hasFloor = false;
                    this.floor_ = "";
                    return this;
                }

                public Point_Info clearFloorInfo() {
                    this.hasFloorInfo = false;
                    this.floorInfo_ = "";
                    return this;
                }

                public Point_Info clearIndoorLocTech() {
                    this.hasIndoorLocTech = false;
                    this.indoorLocTech_ = 0;
                    return this;
                }

                public Point_Info clearName() {
                    this.hasName = false;
                    this.name_ = "";
                    return this;
                }

                public Point_Info clearPt() {
                    this.hasPt = false;
                    this.pt_ = "";
                    return this;
                }

                public Point_Info clearRealityPointGifUrl() {
                    this.hasRealityPointGifUrl = false;
                    this.realityPointGifUrl_ = "";
                    return this;
                }

                public Point_Info clearRtBus() {
                    this.hasRtBus = false;
                    this.rtBus_ = 0;
                    return this;
                }

                public Point_Info clearSubuid() {
                    this.hasSubuid = false;
                    this.subuid_ = "";
                    return this;
                }

                public Point_Info clearUid() {
                    this.hasUid = false;
                    this.uid_ = "";
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public Point_Info m26965mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        switch (iH) {
                            case 0:
                                break;
                            case 10:
                                setPt(bVar.G());
                                break;
                            case 18:
                                setName(bVar.G());
                                break;
                            case 26:
                                setUid(bVar.G());
                                break;
                            case 32:
                                addSpt(bVar.E());
                                break;
                            case 42:
                                setFloor(bVar.G());
                                break;
                            case 50:
                                setBuilding(bVar.G());
                                break;
                            case 56:
                                addGpt(bVar.E());
                                break;
                            case 64:
                                addDispt(bVar.E());
                                break;
                            case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                                setBuildingname(bVar.G());
                                break;
                            case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                                setFloorInfo(bVar.G());
                                break;
                            case InterfaceC5441d.f15849i /* 90 */:
                                BuildingInfos buildingInfos = new BuildingInfos();
                                bVar.u(buildingInfos);
                                setBuildingInfos(buildingInfos);
                                break;
                            case 98:
                                TrafficHubPort trafficHubPort = new TrafficHubPort();
                                bVar.u(trafficHubPort);
                                addTInfo(trafficHubPort);
                                break;
                            case 104:
                                setIndoorLocTech(bVar.s());
                                break;
                            case 114:
                                setRealityPointGifUrl(bVar.G());
                                break;
                            case 122:
                                setSubuid(bVar.G());
                                break;
                            case 128:
                                setRtBus(bVar.s());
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

                public Point_Info setBuilding(String str) {
                    this.hasBuilding = true;
                    this.building_ = str;
                    return this;
                }

                public Point_Info setBuildingname(String str) {
                    this.hasBuildingname = true;
                    this.buildingname_ = str;
                    return this;
                }

                public Point_Info setFloor(String str) {
                    this.hasFloor = true;
                    this.floor_ = str;
                    return this;
                }

                public Point_Info setFloorInfo(String str) {
                    this.hasFloorInfo = true;
                    this.floorInfo_ = str;
                    return this;
                }

                public Point_Info setIndoorLocTech(int i9) {
                    this.hasIndoorLocTech = true;
                    this.indoorLocTech_ = i9;
                    return this;
                }

                public Point_Info setName(String str) {
                    this.hasName = true;
                    this.name_ = str;
                    return this;
                }

                public Point_Info setPt(String str) {
                    this.hasPt = true;
                    this.pt_ = str;
                    return this;
                }

                public Point_Info setRealityPointGifUrl(String str) {
                    this.hasRealityPointGifUrl = true;
                    this.realityPointGifUrl_ = str;
                    return this;
                }

                public Point_Info setRtBus(int i9) {
                    this.hasRtBus = true;
                    this.rtBus_ = i9;
                    return this;
                }

                public Point_Info setSubuid(String str) {
                    this.hasSubuid = true;
                    this.subuid_ = str;
                    return this;
                }

                public Point_Info setUid(String str) {
                    this.hasUid = true;
                    this.uid_ = str;
                    return this;
                }

                public static Point_Info parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Point_Info) new Point_Info().mergeFrom(bArr);
                }

                public Point_Info addDispt(int i9) {
                    if (this.dispt_.isEmpty()) {
                        this.dispt_ = new ArrayList();
                    }
                    this.dispt_.add(Integer.valueOf(i9));
                    return this;
                }

                public Point_Info addGpt(int i9) {
                    if (this.gpt_.isEmpty()) {
                        this.gpt_ = new ArrayList();
                    }
                    this.gpt_.add(Integer.valueOf(i9));
                    return this;
                }

                public Point_Info addSpt(int i9) {
                    if (this.spt_.isEmpty()) {
                        this.spt_ = new ArrayList();
                    }
                    this.spt_.add(Integer.valueOf(i9));
                    return this;
                }

                public Point_Info addTInfo(TrafficHubPort trafficHubPort) {
                    if (trafficHubPort == null) {
                        return this;
                    }
                    if (this.tInfo_.isEmpty()) {
                        this.tInfo_ = new ArrayList();
                    }
                    this.tInfo_.add(trafficHubPort);
                    return this;
                }

                public Point_Info clearDispt() {
                    this.dispt_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Point_Info clearGpt() {
                    this.gpt_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Point_Info clearSpt() {
                    this.spt_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Point_Info clearTInfo() {
                    this.tInfo_ = Collections.EMPTY_LIST;
                    return this;
                }

                public String getBuilding() {
                    return this.building_;
                }

                public BuildingInfos getBuildingInfos() {
                    return this.buildingInfos_;
                }

                public String getBuildingname() {
                    return this.buildingname_;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getDispt(int i9) {
                    return this.dispt_.get(i9).intValue();
                }

                public int getDisptCount() {
                    return this.dispt_.size();
                }

                public List<Integer> getDisptList() {
                    return this.dispt_;
                }

                public String getFloor() {
                    return this.floor_;
                }

                public String getFloorInfo() {
                    return this.floorInfo_;
                }

                public int getGpt(int i9) {
                    return this.gpt_.get(i9).intValue();
                }

                public int getGptCount() {
                    return this.gpt_.size();
                }

                public List<Integer> getGptList() {
                    return this.gpt_;
                }

                public int getIndoorLocTech() {
                    return this.indoorLocTech_;
                }

                public String getName() {
                    return this.name_;
                }

                public String getPt() {
                    return this.pt_;
                }

                public String getRealityPointGifUrl() {
                    return this.realityPointGifUrl_;
                }

                public int getRtBus() {
                    return this.rtBus_;
                }

                public int getSpt(int i9) {
                    return this.spt_.get(i9).intValue();
                }

                public int getSptCount() {
                    return this.spt_.size();
                }

                public List<Integer> getSptList() {
                    return this.spt_;
                }

                public String getSubuid() {
                    return this.subuid_;
                }

                public TrafficHubPort getTInfo(int i9) {
                    return this.tInfo_.get(i9);
                }

                public int getTInfoCount() {
                    return this.tInfo_.size();
                }

                public List<TrafficHubPort> getTInfoList() {
                    return this.tInfo_;
                }

                public String getUid() {
                    return this.uid_;
                }

                public boolean hasBuilding() {
                    return this.hasBuilding;
                }

                public boolean hasBuildingInfos() {
                    return this.hasBuildingInfos;
                }

                public boolean hasBuildingname() {
                    return this.hasBuildingname;
                }

                public boolean hasFloor() {
                    return this.hasFloor;
                }

                public boolean hasFloorInfo() {
                    return this.hasFloorInfo;
                }

                public boolean hasIndoorLocTech() {
                    return this.hasIndoorLocTech;
                }

                public boolean hasName() {
                    return this.hasName;
                }

                public boolean hasPt() {
                    return this.hasPt;
                }

                public boolean hasRealityPointGifUrl() {
                    return this.hasRealityPointGifUrl;
                }

                public boolean hasRtBus() {
                    return this.hasRtBus;
                }

                public boolean hasSubuid() {
                    return this.hasSubuid;
                }

                public boolean hasUid() {
                    return this.hasUid;
                }

                public Point_Info setBuildingInfos(BuildingInfos buildingInfos) {
                    if (buildingInfos == null) {
                        return clearBuildingInfos();
                    }
                    this.hasBuildingInfos = true;
                    this.buildingInfos_ = buildingInfos;
                    return this;
                }

                public Point_Info setDispt(int i9, int i10) {
                    this.dispt_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public Point_Info setGpt(int i9, int i10) {
                    this.gpt_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public Point_Info setSpt(int i9, int i10) {
                    this.spt_.set(i9, Integer.valueOf(i10));
                    return this;
                }

                public Point_Info setTInfo(int i9, TrafficHubPort trafficHubPort) {
                    if (trafficHubPort == null) {
                        return this;
                    }
                    this.tInfo_.set(i9, trafficHubPort);
                    return this;
                }

                public Point_Info() {
                    List list = Collections.EMPTY_LIST;
                    this.spt_ = list;
                    this.floor_ = "";
                    this.building_ = "";
                    this.gpt_ = list;
                    this.dispt_ = list;
                    this.buildingname_ = "";
                    this.floorInfo_ = "";
                    this.buildingInfos_ = null;
                    this.tInfo_ = list;
                    this.indoorLocTech_ = 0;
                    this.realityPointGifUrl_ = "";
                    this.subuid_ = "";
                    this.rtBus_ = 0;
                    this.cachedSize = -1;
                }

                public final Point_Info clear() {
                    clearPt();
                    clearName();
                    clearUid();
                    clearSpt();
                    clearFloor();
                    clearBuilding();
                    clearGpt();
                    clearDispt();
                    clearBuildingname();
                    clearFloorInfo();
                    clearBuildingInfos();
                    clearTInfo();
                    clearIndoorLocTech();
                    clearRealityPointGifUrl();
                    clearSubuid();
                    clearRtBus();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iJ;
                    int iG = 0;
                    if (hasPt()) {
                        iJ = CodedOutputStreamMicro.J(1, getPt());
                    } else {
                        iJ = 0;
                    }
                    if (hasName()) {
                        iJ += CodedOutputStreamMicro.J(2, getName());
                    }
                    if (hasUid()) {
                        iJ += CodedOutputStreamMicro.J(3, getUid());
                    }
                    Iterator<Integer> it = getSptList().iterator();
                    int iG2 = 0;
                    while (it.hasNext()) {
                        iG2 += CodedOutputStreamMicro.G(it.next().intValue());
                    }
                    int size = iJ + iG2 + getSptList().size();
                    if (hasFloor()) {
                        size += CodedOutputStreamMicro.J(5, getFloor());
                    }
                    if (hasBuilding()) {
                        size += CodedOutputStreamMicro.J(6, getBuilding());
                    }
                    Iterator<Integer> it2 = getGptList().iterator();
                    int iG3 = 0;
                    while (it2.hasNext()) {
                        iG3 += CodedOutputStreamMicro.G(it2.next().intValue());
                    }
                    int size2 = size + iG3 + getGptList().size();
                    Iterator<Integer> it3 = getDisptList().iterator();
                    while (it3.hasNext()) {
                        iG += CodedOutputStreamMicro.G(it3.next().intValue());
                    }
                    int size3 = size2 + iG + getDisptList().size();
                    if (hasBuildingname()) {
                        size3 += CodedOutputStreamMicro.J(9, getBuildingname());
                    }
                    if (hasFloorInfo()) {
                        size3 += CodedOutputStreamMicro.J(10, getFloorInfo());
                    }
                    if (hasBuildingInfos()) {
                        size3 += CodedOutputStreamMicro.x(11, getBuildingInfos());
                    }
                    Iterator<TrafficHubPort> it4 = getTInfoList().iterator();
                    while (it4.hasNext()) {
                        size3 += CodedOutputStreamMicro.x(12, it4.next());
                    }
                    if (hasIndoorLocTech()) {
                        size3 += CodedOutputStreamMicro.t(13, getIndoorLocTech());
                    }
                    if (hasRealityPointGifUrl()) {
                        size3 += CodedOutputStreamMicro.J(14, getRealityPointGifUrl());
                    }
                    if (hasSubuid()) {
                        size3 += CodedOutputStreamMicro.J(15, getSubuid());
                    }
                    if (hasRtBus()) {
                        size3 += CodedOutputStreamMicro.t(16, getRtBus());
                    }
                    this.cachedSize = size3;
                    return size3;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasPt()) {
                        codedOutputStreamMicro.N0(1, getPt());
                    }
                    if (hasName()) {
                        codedOutputStreamMicro.N0(2, getName());
                    }
                    if (hasUid()) {
                        codedOutputStreamMicro.N0(3, getUid());
                    }
                    Iterator<Integer> it = getSptList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.J0(4, it.next().intValue());
                    }
                    if (hasFloor()) {
                        codedOutputStreamMicro.N0(5, getFloor());
                    }
                    if (hasBuilding()) {
                        codedOutputStreamMicro.N0(6, getBuilding());
                    }
                    Iterator<Integer> it2 = getGptList().iterator();
                    while (it2.hasNext()) {
                        codedOutputStreamMicro.J0(7, it2.next().intValue());
                    }
                    Iterator<Integer> it3 = getDisptList().iterator();
                    while (it3.hasNext()) {
                        codedOutputStreamMicro.J0(8, it3.next().intValue());
                    }
                    if (hasBuildingname()) {
                        codedOutputStreamMicro.N0(9, getBuildingname());
                    }
                    if (hasFloorInfo()) {
                        codedOutputStreamMicro.N0(10, getFloorInfo());
                    }
                    if (hasBuildingInfos()) {
                        codedOutputStreamMicro.v0(11, getBuildingInfos());
                    }
                    Iterator<TrafficHubPort> it4 = getTInfoList().iterator();
                    while (it4.hasNext()) {
                        codedOutputStreamMicro.v0(12, it4.next());
                    }
                    if (hasIndoorLocTech()) {
                        codedOutputStreamMicro.r0(13, getIndoorLocTech());
                    }
                    if (hasRealityPointGifUrl()) {
                        codedOutputStreamMicro.N0(14, getRealityPointGifUrl());
                    }
                    if (hasSubuid()) {
                        codedOutputStreamMicro.N0(15, getSubuid());
                    }
                    if (hasRtBus()) {
                        codedOutputStreamMicro.r0(16, getRtBus());
                    }
                }
            }

            public static final class PreviewRouteSceneInfo extends c {
                public static final int BUTTON_TXT_FIELD_NUMBER = 2;
                public static final int IS_DISPLAY_FIELD_NUMBER = 1;
                public static final int JUMP_URL_FIELD_NUMBER = 4;
                public static final int SUPERSCRIPT_TXT_FIELD_NUMBER = 3;
                private boolean hasButtonTxt;
                private boolean hasIsDisplay;
                private boolean hasJumpUrl;
                private boolean hasSuperscriptTxt;
                private int isDisplay_ = 0;
                private String buttonTxt_ = "";
                private String superscriptTxt_ = "";
                private String jumpUrl_ = "";
                private int cachedSize = -1;

                public static PreviewRouteSceneInfo parseFrom(b bVar) throws IOException {
                    return new PreviewRouteSceneInfo().m26968mergeFrom(bVar);
                }

                public PreviewRouteSceneInfo clearButtonTxt() {
                    this.hasButtonTxt = false;
                    this.buttonTxt_ = "";
                    return this;
                }

                public PreviewRouteSceneInfo clearIsDisplay() {
                    this.hasIsDisplay = false;
                    this.isDisplay_ = 0;
                    return this;
                }

                public PreviewRouteSceneInfo clearJumpUrl() {
                    this.hasJumpUrl = false;
                    this.jumpUrl_ = "";
                    return this;
                }

                public PreviewRouteSceneInfo clearSuperscriptTxt() {
                    this.hasSuperscriptTxt = false;
                    this.superscriptTxt_ = "";
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public PreviewRouteSceneInfo m26968mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setIsDisplay(bVar.s());
                        } else if (iH == 18) {
                            setButtonTxt(bVar.G());
                        } else if (iH == 26) {
                            setSuperscriptTxt(bVar.G());
                        } else if (iH == 34) {
                            setJumpUrl(bVar.G());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public PreviewRouteSceneInfo setButtonTxt(String str) {
                    this.hasButtonTxt = true;
                    this.buttonTxt_ = str;
                    return this;
                }

                public PreviewRouteSceneInfo setIsDisplay(int i9) {
                    this.hasIsDisplay = true;
                    this.isDisplay_ = i9;
                    return this;
                }

                public PreviewRouteSceneInfo setJumpUrl(String str) {
                    this.hasJumpUrl = true;
                    this.jumpUrl_ = str;
                    return this;
                }

                public PreviewRouteSceneInfo setSuperscriptTxt(String str) {
                    this.hasSuperscriptTxt = true;
                    this.superscriptTxt_ = str;
                    return this;
                }

                public static PreviewRouteSceneInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (PreviewRouteSceneInfo) new PreviewRouteSceneInfo().mergeFrom(bArr);
                }

                public String getButtonTxt() {
                    return this.buttonTxt_;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getIsDisplay() {
                    return this.isDisplay_;
                }

                public String getJumpUrl() {
                    return this.jumpUrl_;
                }

                public String getSuperscriptTxt() {
                    return this.superscriptTxt_;
                }

                public boolean hasButtonTxt() {
                    return this.hasButtonTxt;
                }

                public boolean hasIsDisplay() {
                    return this.hasIsDisplay;
                }

                public boolean hasJumpUrl() {
                    return this.hasJumpUrl;
                }

                public boolean hasSuperscriptTxt() {
                    return this.hasSuperscriptTxt;
                }

                public final PreviewRouteSceneInfo clear() {
                    clearIsDisplay();
                    clearButtonTxt();
                    clearSuperscriptTxt();
                    clearJumpUrl();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iJ;
                    if (hasIsDisplay()) {
                        iJ = CodedOutputStreamMicro.t(1, getIsDisplay());
                    } else {
                        iJ = 0;
                    }
                    if (hasButtonTxt()) {
                        iJ += CodedOutputStreamMicro.J(2, getButtonTxt());
                    }
                    if (hasSuperscriptTxt()) {
                        iJ += CodedOutputStreamMicro.J(3, getSuperscriptTxt());
                    }
                    if (hasJumpUrl()) {
                        iJ += CodedOutputStreamMicro.J(4, getJumpUrl());
                    }
                    this.cachedSize = iJ;
                    return iJ;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasIsDisplay()) {
                        codedOutputStreamMicro.r0(1, getIsDisplay());
                    }
                    if (hasButtonTxt()) {
                        codedOutputStreamMicro.N0(2, getButtonTxt());
                    }
                    if (hasSuperscriptTxt()) {
                        codedOutputStreamMicro.N0(3, getSuperscriptTxt());
                    }
                    if (hasJumpUrl()) {
                        codedOutputStreamMicro.N0(4, getJumpUrl());
                    }
                }
            }

            public static final class ResultCardInfo extends c {
                public static final int ALTITUDE_DATA_INFO_FIELD_NUMBER = 3;
                public static final int CARD_TYPE_FIELD_NUMBER = 1;
                public static final int DATA_FIELD_NUMBER = 2;
                public static final int VIEW_TICKET_INFO_FIELD_NUMBER = 4;
                private boolean hasAltitudeDataInfo;
                private boolean hasCardType;
                private boolean hasData;
                private String cardType_ = "";
                private String data_ = "";
                private AltitudeDataInfo altitudeDataInfo_ = null;
                private List<ViewTicketsInfo> viewTicketInfo_ = Collections.EMPTY_LIST;
                private int cachedSize = -1;

                public static final class AltitudeDataInfo extends c {
                    public static final int ASCENT_ALTITUDE_FIELD_NUMBER = 3;
                    public static final int CHART_INFO_FIELD_NUMBER = 5;
                    public static final int DESCENT_ALTITUDE_FIELD_NUMBER = 4;
                    public static final int DOWNHILL_TOTAL_DIS_FIELD_NUMBER = 2;
                    public static final int UPHILL_TOTAL_DIS_FIELD_NUMBER = 1;
                    private boolean hasAscentAltitude;
                    private boolean hasDescentAltitude;
                    private boolean hasDownhillTotalDis;
                    private boolean hasUphillTotalDis;
                    private int uphillTotalDis_ = 0;
                    private int downhillTotalDis_ = 0;
                    private int ascentAltitude_ = 0;
                    private int descentAltitude_ = 0;
                    private List<AltitudeDataLineChartInfo> chartInfo_ = Collections.EMPTY_LIST;
                    private int cachedSize = -1;

                    public static final class AltitudeDataLineChartInfo extends c {
                        public static final int ALTITUDE_FIELD_NUMBER = 2;
                        public static final int DIS_FIELD_NUMBER = 1;
                        private boolean hasAltitude;
                        private boolean hasDis;
                        private int dis_ = 0;
                        private int altitude_ = 0;
                        private int cachedSize = -1;

                        public static AltitudeDataLineChartInfo parseFrom(b bVar) throws IOException {
                            return new AltitudeDataLineChartInfo().m26971mergeFrom(bVar);
                        }

                        public AltitudeDataLineChartInfo clearAltitude() {
                            this.hasAltitude = false;
                            this.altitude_ = 0;
                            return this;
                        }

                        public AltitudeDataLineChartInfo clearDis() {
                            this.hasDis = false;
                            this.dis_ = 0;
                            return this;
                        }

                        public final boolean isInitialized() {
                            return true;
                        }

                        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                        public AltitudeDataLineChartInfo m26971mergeFrom(b bVar) throws IOException {
                            while (true) {
                                int iH = bVar.H();
                                if (iH == 0) {
                                    break;
                                }
                                if (iH == 8) {
                                    setDis(bVar.s());
                                } else if (iH == 16) {
                                    setAltitude(bVar.s());
                                } else if (!parseUnknownField(bVar, iH)) {
                                    break;
                                }
                            }
                            return this;
                        }

                        public AltitudeDataLineChartInfo setAltitude(int i9) {
                            this.hasAltitude = true;
                            this.altitude_ = i9;
                            return this;
                        }

                        public AltitudeDataLineChartInfo setDis(int i9) {
                            this.hasDis = true;
                            this.dis_ = i9;
                            return this;
                        }

                        public static AltitudeDataLineChartInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                            return (AltitudeDataLineChartInfo) new AltitudeDataLineChartInfo().mergeFrom(bArr);
                        }

                        public int getAltitude() {
                            return this.altitude_;
                        }

                        public int getCachedSize() {
                            if (this.cachedSize < 0) {
                                getSerializedSize();
                            }
                            return this.cachedSize;
                        }

                        public int getDis() {
                            return this.dis_;
                        }

                        public boolean hasAltitude() {
                            return this.hasAltitude;
                        }

                        public boolean hasDis() {
                            return this.hasDis;
                        }

                        public final AltitudeDataLineChartInfo clear() {
                            clearDis();
                            clearAltitude();
                            this.cachedSize = -1;
                            return this;
                        }

                        public int getSerializedSize() {
                            int iT;
                            if (hasDis()) {
                                iT = CodedOutputStreamMicro.t(1, getDis());
                            } else {
                                iT = 0;
                            }
                            if (hasAltitude()) {
                                iT += CodedOutputStreamMicro.t(2, getAltitude());
                            }
                            this.cachedSize = iT;
                            return iT;
                        }

                        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                            if (hasDis()) {
                                codedOutputStreamMicro.r0(1, getDis());
                            }
                            if (hasAltitude()) {
                                codedOutputStreamMicro.r0(2, getAltitude());
                            }
                        }
                    }

                    public static AltitudeDataInfo parseFrom(b bVar) throws IOException {
                        return new AltitudeDataInfo().m26970mergeFrom(bVar);
                    }

                    public AltitudeDataInfo clearAscentAltitude() {
                        this.hasAscentAltitude = false;
                        this.ascentAltitude_ = 0;
                        return this;
                    }

                    public AltitudeDataInfo clearDescentAltitude() {
                        this.hasDescentAltitude = false;
                        this.descentAltitude_ = 0;
                        return this;
                    }

                    public AltitudeDataInfo clearDownhillTotalDis() {
                        this.hasDownhillTotalDis = false;
                        this.downhillTotalDis_ = 0;
                        return this;
                    }

                    public AltitudeDataInfo clearUphillTotalDis() {
                        this.hasUphillTotalDis = false;
                        this.uphillTotalDis_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public AltitudeDataInfo m26970mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 8) {
                                setUphillTotalDis(bVar.s());
                            } else if (iH == 16) {
                                setDownhillTotalDis(bVar.s());
                            } else if (iH == 24) {
                                setAscentAltitude(bVar.s());
                            } else if (iH == 32) {
                                setDescentAltitude(bVar.s());
                            } else if (iH == 42) {
                                AltitudeDataLineChartInfo altitudeDataLineChartInfo = new AltitudeDataLineChartInfo();
                                bVar.u(altitudeDataLineChartInfo);
                                addChartInfo(altitudeDataLineChartInfo);
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public AltitudeDataInfo setAscentAltitude(int i9) {
                        this.hasAscentAltitude = true;
                        this.ascentAltitude_ = i9;
                        return this;
                    }

                    public AltitudeDataInfo setDescentAltitude(int i9) {
                        this.hasDescentAltitude = true;
                        this.descentAltitude_ = i9;
                        return this;
                    }

                    public AltitudeDataInfo setDownhillTotalDis(int i9) {
                        this.hasDownhillTotalDis = true;
                        this.downhillTotalDis_ = i9;
                        return this;
                    }

                    public AltitudeDataInfo setUphillTotalDis(int i9) {
                        this.hasUphillTotalDis = true;
                        this.uphillTotalDis_ = i9;
                        return this;
                    }

                    public static AltitudeDataInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (AltitudeDataInfo) new AltitudeDataInfo().mergeFrom(bArr);
                    }

                    public AltitudeDataInfo addChartInfo(AltitudeDataLineChartInfo altitudeDataLineChartInfo) {
                        if (altitudeDataLineChartInfo == null) {
                            return this;
                        }
                        if (this.chartInfo_.isEmpty()) {
                            this.chartInfo_ = new ArrayList();
                        }
                        this.chartInfo_.add(altitudeDataLineChartInfo);
                        return this;
                    }

                    public AltitudeDataInfo clearChartInfo() {
                        this.chartInfo_ = Collections.EMPTY_LIST;
                        return this;
                    }

                    public int getAscentAltitude() {
                        return this.ascentAltitude_;
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public AltitudeDataLineChartInfo getChartInfo(int i9) {
                        return this.chartInfo_.get(i9);
                    }

                    public int getChartInfoCount() {
                        return this.chartInfo_.size();
                    }

                    public List<AltitudeDataLineChartInfo> getChartInfoList() {
                        return this.chartInfo_;
                    }

                    public int getDescentAltitude() {
                        return this.descentAltitude_;
                    }

                    public int getDownhillTotalDis() {
                        return this.downhillTotalDis_;
                    }

                    public int getUphillTotalDis() {
                        return this.uphillTotalDis_;
                    }

                    public boolean hasAscentAltitude() {
                        return this.hasAscentAltitude;
                    }

                    public boolean hasDescentAltitude() {
                        return this.hasDescentAltitude;
                    }

                    public boolean hasDownhillTotalDis() {
                        return this.hasDownhillTotalDis;
                    }

                    public boolean hasUphillTotalDis() {
                        return this.hasUphillTotalDis;
                    }

                    public AltitudeDataInfo setChartInfo(int i9, AltitudeDataLineChartInfo altitudeDataLineChartInfo) {
                        if (altitudeDataLineChartInfo == null) {
                            return this;
                        }
                        this.chartInfo_.set(i9, altitudeDataLineChartInfo);
                        return this;
                    }

                    public final AltitudeDataInfo clear() {
                        clearUphillTotalDis();
                        clearDownhillTotalDis();
                        clearAscentAltitude();
                        clearDescentAltitude();
                        clearChartInfo();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iX;
                        if (hasUphillTotalDis()) {
                            iX = CodedOutputStreamMicro.t(1, getUphillTotalDis());
                        } else {
                            iX = 0;
                        }
                        if (hasDownhillTotalDis()) {
                            iX += CodedOutputStreamMicro.t(2, getDownhillTotalDis());
                        }
                        if (hasAscentAltitude()) {
                            iX += CodedOutputStreamMicro.t(3, getAscentAltitude());
                        }
                        if (hasDescentAltitude()) {
                            iX += CodedOutputStreamMicro.t(4, getDescentAltitude());
                        }
                        Iterator<AltitudeDataLineChartInfo> it = getChartInfoList().iterator();
                        while (it.hasNext()) {
                            iX += CodedOutputStreamMicro.x(5, it.next());
                        }
                        this.cachedSize = iX;
                        return iX;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasUphillTotalDis()) {
                            codedOutputStreamMicro.r0(1, getUphillTotalDis());
                        }
                        if (hasDownhillTotalDis()) {
                            codedOutputStreamMicro.r0(2, getDownhillTotalDis());
                        }
                        if (hasAscentAltitude()) {
                            codedOutputStreamMicro.r0(3, getAscentAltitude());
                        }
                        if (hasDescentAltitude()) {
                            codedOutputStreamMicro.r0(4, getDescentAltitude());
                        }
                        Iterator<AltitudeDataLineChartInfo> it = getChartInfoList().iterator();
                        while (it.hasNext()) {
                            codedOutputStreamMicro.v0(5, it.next());
                        }
                    }
                }

                public static final class ViewTicketsInfo extends c {
                    public static final int BOOKING_TIME_TAG_FIELD_NUMBER = 3;
                    public static final int BOOKING_URL_FIELD_NUMBER = 5;
                    public static final int NAME_FIELD_NUMBER = 1;
                    public static final int PRICE_FIELD_NUMBER = 2;
                    public static final int REFUND_TYPE_TAG_FIELD_NUMBER = 4;
                    private boolean hasBookingTimeTag;
                    private boolean hasBookingUrl;
                    private boolean hasName;
                    private boolean hasPrice;
                    private boolean hasRefundTypeTag;
                    private String name_ = "";
                    private int price_ = 0;
                    private String bookingTimeTag_ = "";
                    private String refundTypeTag_ = "";
                    private String bookingUrl_ = "";
                    private int cachedSize = -1;

                    public static ViewTicketsInfo parseFrom(b bVar) throws IOException {
                        return new ViewTicketsInfo().m26972mergeFrom(bVar);
                    }

                    public ViewTicketsInfo clearBookingTimeTag() {
                        this.hasBookingTimeTag = false;
                        this.bookingTimeTag_ = "";
                        return this;
                    }

                    public ViewTicketsInfo clearBookingUrl() {
                        this.hasBookingUrl = false;
                        this.bookingUrl_ = "";
                        return this;
                    }

                    public ViewTicketsInfo clearName() {
                        this.hasName = false;
                        this.name_ = "";
                        return this;
                    }

                    public ViewTicketsInfo clearPrice() {
                        this.hasPrice = false;
                        this.price_ = 0;
                        return this;
                    }

                    public ViewTicketsInfo clearRefundTypeTag() {
                        this.hasRefundTypeTag = false;
                        this.refundTypeTag_ = "";
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public ViewTicketsInfo m26972mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 10) {
                                setName(bVar.G());
                            } else if (iH == 16) {
                                setPrice(bVar.s());
                            } else if (iH == 26) {
                                setBookingTimeTag(bVar.G());
                            } else if (iH == 34) {
                                setRefundTypeTag(bVar.G());
                            } else if (iH == 42) {
                                setBookingUrl(bVar.G());
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public ViewTicketsInfo setBookingTimeTag(String str) {
                        this.hasBookingTimeTag = true;
                        this.bookingTimeTag_ = str;
                        return this;
                    }

                    public ViewTicketsInfo setBookingUrl(String str) {
                        this.hasBookingUrl = true;
                        this.bookingUrl_ = str;
                        return this;
                    }

                    public ViewTicketsInfo setName(String str) {
                        this.hasName = true;
                        this.name_ = str;
                        return this;
                    }

                    public ViewTicketsInfo setPrice(int i9) {
                        this.hasPrice = true;
                        this.price_ = i9;
                        return this;
                    }

                    public ViewTicketsInfo setRefundTypeTag(String str) {
                        this.hasRefundTypeTag = true;
                        this.refundTypeTag_ = str;
                        return this;
                    }

                    public static ViewTicketsInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (ViewTicketsInfo) new ViewTicketsInfo().mergeFrom(bArr);
                    }

                    public String getBookingTimeTag() {
                        return this.bookingTimeTag_;
                    }

                    public String getBookingUrl() {
                        return this.bookingUrl_;
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public String getName() {
                        return this.name_;
                    }

                    public int getPrice() {
                        return this.price_;
                    }

                    public String getRefundTypeTag() {
                        return this.refundTypeTag_;
                    }

                    public boolean hasBookingTimeTag() {
                        return this.hasBookingTimeTag;
                    }

                    public boolean hasBookingUrl() {
                        return this.hasBookingUrl;
                    }

                    public boolean hasName() {
                        return this.hasName;
                    }

                    public boolean hasPrice() {
                        return this.hasPrice;
                    }

                    public boolean hasRefundTypeTag() {
                        return this.hasRefundTypeTag;
                    }

                    public final ViewTicketsInfo clear() {
                        clearName();
                        clearPrice();
                        clearBookingTimeTag();
                        clearRefundTypeTag();
                        clearBookingUrl();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iJ;
                        if (hasName()) {
                            iJ = CodedOutputStreamMicro.J(1, getName());
                        } else {
                            iJ = 0;
                        }
                        if (hasPrice()) {
                            iJ += CodedOutputStreamMicro.t(2, getPrice());
                        }
                        if (hasBookingTimeTag()) {
                            iJ += CodedOutputStreamMicro.J(3, getBookingTimeTag());
                        }
                        if (hasRefundTypeTag()) {
                            iJ += CodedOutputStreamMicro.J(4, getRefundTypeTag());
                        }
                        if (hasBookingUrl()) {
                            iJ += CodedOutputStreamMicro.J(5, getBookingUrl());
                        }
                        this.cachedSize = iJ;
                        return iJ;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasName()) {
                            codedOutputStreamMicro.N0(1, getName());
                        }
                        if (hasPrice()) {
                            codedOutputStreamMicro.r0(2, getPrice());
                        }
                        if (hasBookingTimeTag()) {
                            codedOutputStreamMicro.N0(3, getBookingTimeTag());
                        }
                        if (hasRefundTypeTag()) {
                            codedOutputStreamMicro.N0(4, getRefundTypeTag());
                        }
                        if (hasBookingUrl()) {
                            codedOutputStreamMicro.N0(5, getBookingUrl());
                        }
                    }
                }

                public static ResultCardInfo parseFrom(b bVar) throws IOException {
                    return new ResultCardInfo().m26969mergeFrom(bVar);
                }

                public ResultCardInfo clearAltitudeDataInfo() {
                    this.hasAltitudeDataInfo = false;
                    this.altitudeDataInfo_ = null;
                    return this;
                }

                public ResultCardInfo clearCardType() {
                    this.hasCardType = false;
                    this.cardType_ = "";
                    return this;
                }

                public ResultCardInfo clearData() {
                    this.hasData = false;
                    this.data_ = "";
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public ResultCardInfo m26969mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setCardType(bVar.G());
                        } else if (iH == 18) {
                            setData(bVar.G());
                        } else if (iH == 26) {
                            AltitudeDataInfo altitudeDataInfo = new AltitudeDataInfo();
                            bVar.u(altitudeDataInfo);
                            setAltitudeDataInfo(altitudeDataInfo);
                        } else if (iH == 34) {
                            ViewTicketsInfo viewTicketsInfo = new ViewTicketsInfo();
                            bVar.u(viewTicketsInfo);
                            addViewTicketInfo(viewTicketsInfo);
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public ResultCardInfo setCardType(String str) {
                    this.hasCardType = true;
                    this.cardType_ = str;
                    return this;
                }

                public ResultCardInfo setData(String str) {
                    this.hasData = true;
                    this.data_ = str;
                    return this;
                }

                public static ResultCardInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ResultCardInfo) new ResultCardInfo().mergeFrom(bArr);
                }

                public ResultCardInfo addViewTicketInfo(ViewTicketsInfo viewTicketsInfo) {
                    if (viewTicketsInfo == null) {
                        return this;
                    }
                    if (this.viewTicketInfo_.isEmpty()) {
                        this.viewTicketInfo_ = new ArrayList();
                    }
                    this.viewTicketInfo_.add(viewTicketsInfo);
                    return this;
                }

                public ResultCardInfo clearViewTicketInfo() {
                    this.viewTicketInfo_ = Collections.EMPTY_LIST;
                    return this;
                }

                public AltitudeDataInfo getAltitudeDataInfo() {
                    return this.altitudeDataInfo_;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public String getCardType() {
                    return this.cardType_;
                }

                public String getData() {
                    return this.data_;
                }

                public ViewTicketsInfo getViewTicketInfo(int i9) {
                    return this.viewTicketInfo_.get(i9);
                }

                public int getViewTicketInfoCount() {
                    return this.viewTicketInfo_.size();
                }

                public List<ViewTicketsInfo> getViewTicketInfoList() {
                    return this.viewTicketInfo_;
                }

                public boolean hasAltitudeDataInfo() {
                    return this.hasAltitudeDataInfo;
                }

                public boolean hasCardType() {
                    return this.hasCardType;
                }

                public boolean hasData() {
                    return this.hasData;
                }

                public ResultCardInfo setAltitudeDataInfo(AltitudeDataInfo altitudeDataInfo) {
                    if (altitudeDataInfo == null) {
                        return clearAltitudeDataInfo();
                    }
                    this.hasAltitudeDataInfo = true;
                    this.altitudeDataInfo_ = altitudeDataInfo;
                    return this;
                }

                public ResultCardInfo setViewTicketInfo(int i9, ViewTicketsInfo viewTicketsInfo) {
                    if (viewTicketsInfo == null) {
                        return this;
                    }
                    this.viewTicketInfo_.set(i9, viewTicketsInfo);
                    return this;
                }

                public final ResultCardInfo clear() {
                    clearCardType();
                    clearData();
                    clearAltitudeDataInfo();
                    clearViewTicketInfo();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iX;
                    if (hasCardType()) {
                        iX = CodedOutputStreamMicro.J(1, getCardType());
                    } else {
                        iX = 0;
                    }
                    if (hasData()) {
                        iX += CodedOutputStreamMicro.J(2, getData());
                    }
                    if (hasAltitudeDataInfo()) {
                        iX += CodedOutputStreamMicro.x(3, getAltitudeDataInfo());
                    }
                    Iterator<ViewTicketsInfo> it = getViewTicketInfoList().iterator();
                    while (it.hasNext()) {
                        iX += CodedOutputStreamMicro.x(4, it.next());
                    }
                    this.cachedSize = iX;
                    return iX;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCardType()) {
                        codedOutputStreamMicro.N0(1, getCardType());
                    }
                    if (hasData()) {
                        codedOutputStreamMicro.N0(2, getData());
                    }
                    if (hasAltitudeDataInfo()) {
                        codedOutputStreamMicro.v0(3, getAltitudeDataInfo());
                    }
                    Iterator<ViewTicketsInfo> it = getViewTicketInfoList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.v0(4, it.next());
                    }
                }
            }

            public static PolicyInfo parseFrom(b bVar) throws IOException {
                return new PolicyInfo().m26964mergeFrom(bVar);
            }

            public PolicyInfo clearLabel() {
                this.hasLabel = false;
                this.label_ = "";
                return this;
            }

            public PolicyInfo clearPreviewRouteScene() {
                this.hasPreviewRouteScene = false;
                this.previewRouteScene_ = null;
                return this;
            }

            public PolicyInfo clearRtIdx() {
                this.hasRtIdx = false;
                this.rtIdx_ = 0;
                return this;
            }

            public PolicyInfo clearStart() {
                this.hasStart = false;
                this.start_ = null;
                return this;
            }

            public PolicyInfo clearTaxi() {
                this.hasTaxi = false;
                this.taxi_ = null;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public PolicyInfo m26964mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setRtIdx(bVar.s());
                    } else if (iH == 18) {
                        setLabel(bVar.G());
                    } else if (iH == 26) {
                        Point_Info point_Info = new Point_Info();
                        bVar.u(point_Info);
                        setStart(point_Info);
                    } else if (iH == 34) {
                        Point_Info point_Info2 = new Point_Info();
                        bVar.u(point_Info2);
                        addEnd(point_Info2);
                    } else if (iH == 42) {
                        Taxi taxi = new Taxi();
                        bVar.u(taxi);
                        setTaxi(taxi);
                    } else if (iH == 50) {
                        ResultCardInfo resultCardInfo = new ResultCardInfo();
                        bVar.u(resultCardInfo);
                        addResultCards(resultCardInfo);
                    } else if (iH == 58) {
                        PreviewRouteSceneInfo previewRouteSceneInfo = new PreviewRouteSceneInfo();
                        bVar.u(previewRouteSceneInfo);
                        setPreviewRouteScene(previewRouteSceneInfo);
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public PolicyInfo setLabel(String str) {
                this.hasLabel = true;
                this.label_ = str;
                return this;
            }

            public PolicyInfo setRtIdx(int i9) {
                this.hasRtIdx = true;
                this.rtIdx_ = i9;
                return this;
            }

            public static PolicyInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (PolicyInfo) new PolicyInfo().mergeFrom(bArr);
            }

            public PolicyInfo addEnd(Point_Info point_Info) {
                if (point_Info == null) {
                    return this;
                }
                if (this.end_.isEmpty()) {
                    this.end_ = new ArrayList();
                }
                this.end_.add(point_Info);
                return this;
            }

            public PolicyInfo addResultCards(ResultCardInfo resultCardInfo) {
                if (resultCardInfo == null) {
                    return this;
                }
                if (this.resultCards_.isEmpty()) {
                    this.resultCards_ = new ArrayList();
                }
                this.resultCards_.add(resultCardInfo);
                return this;
            }

            public PolicyInfo clearEnd() {
                this.end_ = Collections.EMPTY_LIST;
                return this;
            }

            public PolicyInfo clearResultCards() {
                this.resultCards_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public Point_Info getEnd(int i9) {
                return this.end_.get(i9);
            }

            public int getEndCount() {
                return this.end_.size();
            }

            public List<Point_Info> getEndList() {
                return this.end_;
            }

            public String getLabel() {
                return this.label_;
            }

            public PreviewRouteSceneInfo getPreviewRouteScene() {
                return this.previewRouteScene_;
            }

            public ResultCardInfo getResultCards(int i9) {
                return this.resultCards_.get(i9);
            }

            public int getResultCardsCount() {
                return this.resultCards_.size();
            }

            public List<ResultCardInfo> getResultCardsList() {
                return this.resultCards_;
            }

            public int getRtIdx() {
                return this.rtIdx_;
            }

            public Point_Info getStart() {
                return this.start_;
            }

            public Taxi getTaxi() {
                return this.taxi_;
            }

            public boolean hasLabel() {
                return this.hasLabel;
            }

            public boolean hasPreviewRouteScene() {
                return this.hasPreviewRouteScene;
            }

            public boolean hasRtIdx() {
                return this.hasRtIdx;
            }

            public boolean hasStart() {
                return this.hasStart;
            }

            public boolean hasTaxi() {
                return this.hasTaxi;
            }

            public PolicyInfo setEnd(int i9, Point_Info point_Info) {
                if (point_Info == null) {
                    return this;
                }
                this.end_.set(i9, point_Info);
                return this;
            }

            public PolicyInfo setPreviewRouteScene(PreviewRouteSceneInfo previewRouteSceneInfo) {
                if (previewRouteSceneInfo == null) {
                    return clearPreviewRouteScene();
                }
                this.hasPreviewRouteScene = true;
                this.previewRouteScene_ = previewRouteSceneInfo;
                return this;
            }

            public PolicyInfo setResultCards(int i9, ResultCardInfo resultCardInfo) {
                if (resultCardInfo == null) {
                    return this;
                }
                this.resultCards_.set(i9, resultCardInfo);
                return this;
            }

            public PolicyInfo setStart(Point_Info point_Info) {
                if (point_Info == null) {
                    return clearStart();
                }
                this.hasStart = true;
                this.start_ = point_Info;
                return this;
            }

            public PolicyInfo setTaxi(Taxi taxi) {
                if (taxi == null) {
                    return clearTaxi();
                }
                this.hasTaxi = true;
                this.taxi_ = taxi;
                return this;
            }

            public PolicyInfo() {
                List list = Collections.EMPTY_LIST;
                this.end_ = list;
                this.taxi_ = null;
                this.resultCards_ = list;
                this.previewRouteScene_ = null;
                this.cachedSize = -1;
            }

            public final PolicyInfo clear() {
                clearRtIdx();
                clearLabel();
                clearStart();
                clearEnd();
                clearTaxi();
                clearResultCards();
                clearPreviewRouteScene();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iX;
                if (hasRtIdx()) {
                    iX = CodedOutputStreamMicro.t(1, getRtIdx());
                } else {
                    iX = 0;
                }
                if (hasLabel()) {
                    iX += CodedOutputStreamMicro.J(2, getLabel());
                }
                if (hasStart()) {
                    iX += CodedOutputStreamMicro.x(3, getStart());
                }
                Iterator<Point_Info> it = getEndList().iterator();
                while (it.hasNext()) {
                    iX += CodedOutputStreamMicro.x(4, it.next());
                }
                if (hasTaxi()) {
                    iX += CodedOutputStreamMicro.x(5, getTaxi());
                }
                Iterator<ResultCardInfo> it2 = getResultCardsList().iterator();
                while (it2.hasNext()) {
                    iX += CodedOutputStreamMicro.x(6, it2.next());
                }
                if (hasPreviewRouteScene()) {
                    iX += CodedOutputStreamMicro.x(7, getPreviewRouteScene());
                }
                this.cachedSize = iX;
                return iX;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasRtIdx()) {
                    codedOutputStreamMicro.r0(1, getRtIdx());
                }
                if (hasLabel()) {
                    codedOutputStreamMicro.N0(2, getLabel());
                }
                if (hasStart()) {
                    codedOutputStreamMicro.v0(3, getStart());
                }
                Iterator<Point_Info> it = getEndList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.v0(4, it.next());
                }
                if (hasTaxi()) {
                    codedOutputStreamMicro.v0(5, getTaxi());
                }
                Iterator<ResultCardInfo> it2 = getResultCardsList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.v0(6, it2.next());
                }
                if (hasPreviewRouteScene()) {
                    codedOutputStreamMicro.v0(7, getPreviewRouteScene());
                }
            }
        }

        public static final class Tip extends c {
            public static final int CONTENT_FIELD_NUMBER = 1;
            public static final int ICONURL_FIELD_NUMBER = 2;
            public static final int LINK_FIELD_NUMBER = 3;
            private boolean hasContent;
            private boolean hasIconurl;
            private boolean hasLink;
            private String content_ = "";
            private String iconurl_ = "";
            private String link_ = "";
            private int cachedSize = -1;

            public static Tip parseFrom(b bVar) throws IOException {
                return new Tip().m26973mergeFrom(bVar);
            }

            public Tip clearContent() {
                this.hasContent = false;
                this.content_ = "";
                return this;
            }

            public Tip clearIconurl() {
                this.hasIconurl = false;
                this.iconurl_ = "";
                return this;
            }

            public Tip clearLink() {
                this.hasLink = false;
                this.link_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Tip m26973mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        setContent(bVar.G());
                    } else if (iH == 18) {
                        setIconurl(bVar.G());
                    } else if (iH == 26) {
                        setLink(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public Tip setContent(String str) {
                this.hasContent = true;
                this.content_ = str;
                return this;
            }

            public Tip setIconurl(String str) {
                this.hasIconurl = true;
                this.iconurl_ = str;
                return this;
            }

            public Tip setLink(String str) {
                this.hasLink = true;
                this.link_ = str;
                return this;
            }

            public static Tip parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Tip) new Tip().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getContent() {
                return this.content_;
            }

            public String getIconurl() {
                return this.iconurl_;
            }

            public String getLink() {
                return this.link_;
            }

            public boolean hasContent() {
                return this.hasContent;
            }

            public boolean hasIconurl() {
                return this.hasIconurl;
            }

            public boolean hasLink() {
                return this.hasLink;
            }

            public final Tip clear() {
                clearContent();
                clearIconurl();
                clearLink();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                if (hasContent()) {
                    iJ = CodedOutputStreamMicro.J(1, getContent());
                } else {
                    iJ = 0;
                }
                if (hasIconurl()) {
                    iJ += CodedOutputStreamMicro.J(2, getIconurl());
                }
                if (hasLink()) {
                    iJ += CodedOutputStreamMicro.J(3, getLink());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasContent()) {
                    codedOutputStreamMicro.N0(1, getContent());
                }
                if (hasIconurl()) {
                    codedOutputStreamMicro.N0(2, getIconurl());
                }
                if (hasLink()) {
                    codedOutputStreamMicro.N0(3, getLink());
                }
            }
        }

        public static final class UgcInfo extends c {
            public static final int MATERIAL_ID_FIELD_NUMBER = 2;
            public static final int TYPE_FIELD_NUMBER = 1;
            private boolean hasMaterialId;
            private boolean hasType;
            private int type_ = 0;
            private String materialId_ = "";
            private int cachedSize = -1;

            public static UgcInfo parseFrom(b bVar) throws IOException {
                return new UgcInfo().m26974mergeFrom(bVar);
            }

            public UgcInfo clearMaterialId() {
                this.hasMaterialId = false;
                this.materialId_ = "";
                return this;
            }

            public UgcInfo clearType() {
                this.hasType = false;
                this.type_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public UgcInfo m26974mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setType(bVar.s());
                    } else if (iH == 18) {
                        setMaterialId(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public UgcInfo setMaterialId(String str) {
                this.hasMaterialId = true;
                this.materialId_ = str;
                return this;
            }

            public UgcInfo setType(int i9) {
                this.hasType = true;
                this.type_ = i9;
                return this;
            }

            public static UgcInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (UgcInfo) new UgcInfo().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getMaterialId() {
                return this.materialId_;
            }

            public int getType() {
                return this.type_;
            }

            public boolean hasMaterialId() {
                return this.hasMaterialId;
            }

            public boolean hasType() {
                return this.hasType;
            }

            public final UgcInfo clear() {
                clearType();
                clearMaterialId();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                if (hasType()) {
                    iJ = CodedOutputStreamMicro.t(1, getType());
                } else {
                    iJ = 0;
                }
                if (hasMaterialId()) {
                    iJ += CodedOutputStreamMicro.J(2, getMaterialId());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasType()) {
                    codedOutputStreamMicro.r0(1, getType());
                }
                if (hasMaterialId()) {
                    codedOutputStreamMicro.N0(2, getMaterialId());
                }
            }
        }

        public static Routes parseFrom(b bVar) throws IOException {
            return new Routes().m26950mergeFrom(bVar);
        }

        public Routes clearClimb() {
            this.hasClimb = false;
            this.climb_ = null;
            return this;
        }

        public Routes clearOtherinfo() {
            this.hasOtherinfo = false;
            this.otherinfo_ = null;
            return this;
        }

        public Routes clearPlcyInfo() {
            this.hasPlcyInfo = false;
            this.plcyInfo_ = null;
            return this;
        }

        public Routes clearRouteIdf() {
            this.hasRouteIdf = false;
            this.routeIdf_ = "";
            return this;
        }

        public Routes clearTip() {
            this.hasTip = false;
            this.tip_ = null;
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public Routes m26950mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                if (iH == 0) {
                    break;
                }
                if (iH == 10) {
                    Legs legs = new Legs();
                    bVar.u(legs);
                    addLegs(legs);
                } else if (iH == 18) {
                    Climb climb = new Climb();
                    bVar.u(climb);
                    setClimb(climb);
                } else if (iH == 26) {
                    Tip tip = new Tip();
                    bVar.u(tip);
                    setTip(tip);
                } else if (iH == 34) {
                    OtherInfo otherInfo = new OtherInfo();
                    bVar.u(otherInfo);
                    setOtherinfo(otherInfo);
                } else if (iH == 42) {
                    PolicyInfo policyInfo = new PolicyInfo();
                    bVar.u(policyInfo);
                    setPlcyInfo(policyInfo);
                } else if (iH == 50) {
                    Milestone milestone = new Milestone();
                    bVar.u(milestone);
                    addMsInfo(milestone);
                } else if (iH == 58) {
                    setRouteIdf(bVar.G());
                } else if (iH == 66) {
                    Guideinfo guideinfo = new Guideinfo();
                    bVar.u(guideinfo);
                    addGuideInfo(guideinfo);
                } else if (iH == 74) {
                    UgcInfo ugcInfo = new UgcInfo();
                    bVar.u(ugcInfo);
                    addUgcInfo(ugcInfo);
                } else if (!parseUnknownField(bVar, iH)) {
                    break;
                }
            }
            return this;
        }

        public Routes setRouteIdf(String str) {
            this.hasRouteIdf = true;
            this.routeIdf_ = str;
            return this;
        }

        public static Routes parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (Routes) new Routes().mergeFrom(bArr);
        }

        public Routes addGuideInfo(Guideinfo guideinfo) {
            if (guideinfo == null) {
                return this;
            }
            if (this.guideInfo_.isEmpty()) {
                this.guideInfo_ = new ArrayList();
            }
            this.guideInfo_.add(guideinfo);
            return this;
        }

        public Routes addLegs(Legs legs) {
            if (legs == null) {
                return this;
            }
            if (this.legs_.isEmpty()) {
                this.legs_ = new ArrayList();
            }
            this.legs_.add(legs);
            return this;
        }

        public Routes addMsInfo(Milestone milestone) {
            if (milestone == null) {
                return this;
            }
            if (this.msInfo_.isEmpty()) {
                this.msInfo_ = new ArrayList();
            }
            this.msInfo_.add(milestone);
            return this;
        }

        public Routes addUgcInfo(UgcInfo ugcInfo) {
            if (ugcInfo == null) {
                return this;
            }
            if (this.ugcInfo_.isEmpty()) {
                this.ugcInfo_ = new ArrayList();
            }
            this.ugcInfo_.add(ugcInfo);
            return this;
        }

        public Routes clearGuideInfo() {
            this.guideInfo_ = Collections.EMPTY_LIST;
            return this;
        }

        public Routes clearLegs() {
            this.legs_ = Collections.EMPTY_LIST;
            return this;
        }

        public Routes clearMsInfo() {
            this.msInfo_ = Collections.EMPTY_LIST;
            return this;
        }

        public Routes clearUgcInfo() {
            this.ugcInfo_ = Collections.EMPTY_LIST;
            return this;
        }

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public Climb getClimb() {
            return this.climb_;
        }

        public Guideinfo getGuideInfo(int i9) {
            return this.guideInfo_.get(i9);
        }

        public int getGuideInfoCount() {
            return this.guideInfo_.size();
        }

        public List<Guideinfo> getGuideInfoList() {
            return this.guideInfo_;
        }

        public Legs getLegs(int i9) {
            return this.legs_.get(i9);
        }

        public int getLegsCount() {
            return this.legs_.size();
        }

        public List<Legs> getLegsList() {
            return this.legs_;
        }

        public Milestone getMsInfo(int i9) {
            return this.msInfo_.get(i9);
        }

        public int getMsInfoCount() {
            return this.msInfo_.size();
        }

        public List<Milestone> getMsInfoList() {
            return this.msInfo_;
        }

        public OtherInfo getOtherinfo() {
            return this.otherinfo_;
        }

        public PolicyInfo getPlcyInfo() {
            return this.plcyInfo_;
        }

        public String getRouteIdf() {
            return this.routeIdf_;
        }

        public Tip getTip() {
            return this.tip_;
        }

        public UgcInfo getUgcInfo(int i9) {
            return this.ugcInfo_.get(i9);
        }

        public int getUgcInfoCount() {
            return this.ugcInfo_.size();
        }

        public List<UgcInfo> getUgcInfoList() {
            return this.ugcInfo_;
        }

        public boolean hasClimb() {
            return this.hasClimb;
        }

        public boolean hasOtherinfo() {
            return this.hasOtherinfo;
        }

        public boolean hasPlcyInfo() {
            return this.hasPlcyInfo;
        }

        public boolean hasRouteIdf() {
            return this.hasRouteIdf;
        }

        public boolean hasTip() {
            return this.hasTip;
        }

        public Routes setClimb(Climb climb) {
            if (climb == null) {
                return clearClimb();
            }
            this.hasClimb = true;
            this.climb_ = climb;
            return this;
        }

        public Routes setGuideInfo(int i9, Guideinfo guideinfo) {
            if (guideinfo == null) {
                return this;
            }
            this.guideInfo_.set(i9, guideinfo);
            return this;
        }

        public Routes setLegs(int i9, Legs legs) {
            if (legs == null) {
                return this;
            }
            this.legs_.set(i9, legs);
            return this;
        }

        public Routes setMsInfo(int i9, Milestone milestone) {
            if (milestone == null) {
                return this;
            }
            this.msInfo_.set(i9, milestone);
            return this;
        }

        public Routes setOtherinfo(OtherInfo otherInfo) {
            if (otherInfo == null) {
                return clearOtherinfo();
            }
            this.hasOtherinfo = true;
            this.otherinfo_ = otherInfo;
            return this;
        }

        public Routes setPlcyInfo(PolicyInfo policyInfo) {
            if (policyInfo == null) {
                return clearPlcyInfo();
            }
            this.hasPlcyInfo = true;
            this.plcyInfo_ = policyInfo;
            return this;
        }

        public Routes setTip(Tip tip) {
            if (tip == null) {
                return clearTip();
            }
            this.hasTip = true;
            this.tip_ = tip;
            return this;
        }

        public Routes setUgcInfo(int i9, UgcInfo ugcInfo) {
            if (ugcInfo == null) {
                return this;
            }
            this.ugcInfo_.set(i9, ugcInfo);
            return this;
        }

        public Routes() {
            List list = Collections.EMPTY_LIST;
            this.legs_ = list;
            this.climb_ = null;
            this.tip_ = null;
            this.otherinfo_ = null;
            this.plcyInfo_ = null;
            this.msInfo_ = list;
            this.routeIdf_ = "";
            this.guideInfo_ = list;
            this.ugcInfo_ = list;
            this.cachedSize = -1;
        }

        public final Routes clear() {
            clearLegs();
            clearClimb();
            clearTip();
            clearOtherinfo();
            clearPlcyInfo();
            clearMsInfo();
            clearRouteIdf();
            clearGuideInfo();
            clearUgcInfo();
            this.cachedSize = -1;
            return this;
        }

        public int getSerializedSize() {
            Iterator<Legs> it = getLegsList().iterator();
            int iX = 0;
            while (it.hasNext()) {
                iX += CodedOutputStreamMicro.x(1, it.next());
            }
            if (hasClimb()) {
                iX += CodedOutputStreamMicro.x(2, getClimb());
            }
            if (hasTip()) {
                iX += CodedOutputStreamMicro.x(3, getTip());
            }
            if (hasOtherinfo()) {
                iX += CodedOutputStreamMicro.x(4, getOtherinfo());
            }
            if (hasPlcyInfo()) {
                iX += CodedOutputStreamMicro.x(5, getPlcyInfo());
            }
            Iterator<Milestone> it2 = getMsInfoList().iterator();
            while (it2.hasNext()) {
                iX += CodedOutputStreamMicro.x(6, it2.next());
            }
            if (hasRouteIdf()) {
                iX += CodedOutputStreamMicro.J(7, getRouteIdf());
            }
            Iterator<Guideinfo> it3 = getGuideInfoList().iterator();
            while (it3.hasNext()) {
                iX += CodedOutputStreamMicro.x(8, it3.next());
            }
            Iterator<UgcInfo> it4 = getUgcInfoList().iterator();
            while (it4.hasNext()) {
                iX += CodedOutputStreamMicro.x(9, it4.next());
            }
            this.cachedSize = iX;
            return iX;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            Iterator<Legs> it = getLegsList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.v0(1, it.next());
            }
            if (hasClimb()) {
                codedOutputStreamMicro.v0(2, getClimb());
            }
            if (hasTip()) {
                codedOutputStreamMicro.v0(3, getTip());
            }
            if (hasOtherinfo()) {
                codedOutputStreamMicro.v0(4, getOtherinfo());
            }
            if (hasPlcyInfo()) {
                codedOutputStreamMicro.v0(5, getPlcyInfo());
            }
            Iterator<Milestone> it2 = getMsInfoList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.v0(6, it2.next());
            }
            if (hasRouteIdf()) {
                codedOutputStreamMicro.N0(7, getRouteIdf());
            }
            Iterator<Guideinfo> it3 = getGuideInfoList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.v0(8, it3.next());
            }
            Iterator<UgcInfo> it4 = getUgcInfoList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.v0(9, it4.next());
            }
        }
    }

    public static final class Taxi extends c {
        public static final int DETAIL_FIELD_NUMBER = 4;
        public static final int DISTANCE_FIELD_NUMBER = 1;
        public static final int DURATION_FIELD_NUMBER = 2;
        public static final int REMARK_FIELD_NUMBER = 3;
        private boolean hasDistance;
        private boolean hasDuration;
        private boolean hasRemark;
        private String distance_ = "";
        private String duration_ = "";
        private String remark_ = "";
        private List<Detail> detail_ = Collections.EMPTY_LIST;
        private int cachedSize = -1;

        public static final class Detail extends c {
            public static final int DESC_FIELD_NUMBER = 4;
            public static final int KM_PRICE_FIELD_NUMBER = 1;
            public static final int START_PRICE_FIELD_NUMBER = 2;
            public static final int TOTAL_PRICE_FIELD_NUMBER = 3;
            private boolean hasDesc;
            private boolean hasKmPrice;
            private boolean hasStartPrice;
            private boolean hasTotalPrice;
            private String kmPrice_ = "";
            private String startPrice_ = "";
            private String totalPrice_ = "";
            private String desc_ = "";
            private int cachedSize = -1;

            public static Detail parseFrom(b bVar) throws IOException {
                return new Detail().m26976mergeFrom(bVar);
            }

            public Detail clearDesc() {
                this.hasDesc = false;
                this.desc_ = "";
                return this;
            }

            public Detail clearKmPrice() {
                this.hasKmPrice = false;
                this.kmPrice_ = "";
                return this;
            }

            public Detail clearStartPrice() {
                this.hasStartPrice = false;
                this.startPrice_ = "";
                return this;
            }

            public Detail clearTotalPrice() {
                this.hasTotalPrice = false;
                this.totalPrice_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Detail m26976mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        setKmPrice(bVar.G());
                    } else if (iH == 18) {
                        setStartPrice(bVar.G());
                    } else if (iH == 26) {
                        setTotalPrice(bVar.G());
                    } else if (iH == 34) {
                        setDesc(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public Detail setDesc(String str) {
                this.hasDesc = true;
                this.desc_ = str;
                return this;
            }

            public Detail setKmPrice(String str) {
                this.hasKmPrice = true;
                this.kmPrice_ = str;
                return this;
            }

            public Detail setStartPrice(String str) {
                this.hasStartPrice = true;
                this.startPrice_ = str;
                return this;
            }

            public Detail setTotalPrice(String str) {
                this.hasTotalPrice = true;
                this.totalPrice_ = str;
                return this;
            }

            public static Detail parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Detail) new Detail().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getDesc() {
                return this.desc_;
            }

            public String getKmPrice() {
                return this.kmPrice_;
            }

            public String getStartPrice() {
                return this.startPrice_;
            }

            public String getTotalPrice() {
                return this.totalPrice_;
            }

            public boolean hasDesc() {
                return this.hasDesc;
            }

            public boolean hasKmPrice() {
                return this.hasKmPrice;
            }

            public boolean hasStartPrice() {
                return this.hasStartPrice;
            }

            public boolean hasTotalPrice() {
                return this.hasTotalPrice;
            }

            public final Detail clear() {
                clearKmPrice();
                clearStartPrice();
                clearTotalPrice();
                clearDesc();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                if (hasKmPrice()) {
                    iJ = CodedOutputStreamMicro.J(1, getKmPrice());
                } else {
                    iJ = 0;
                }
                if (hasStartPrice()) {
                    iJ += CodedOutputStreamMicro.J(2, getStartPrice());
                }
                if (hasTotalPrice()) {
                    iJ += CodedOutputStreamMicro.J(3, getTotalPrice());
                }
                if (hasDesc()) {
                    iJ += CodedOutputStreamMicro.J(4, getDesc());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasKmPrice()) {
                    codedOutputStreamMicro.N0(1, getKmPrice());
                }
                if (hasStartPrice()) {
                    codedOutputStreamMicro.N0(2, getStartPrice());
                }
                if (hasTotalPrice()) {
                    codedOutputStreamMicro.N0(3, getTotalPrice());
                }
                if (hasDesc()) {
                    codedOutputStreamMicro.N0(4, getDesc());
                }
            }
        }

        public static Taxi parseFrom(b bVar) throws IOException {
            return new Taxi().m26975mergeFrom(bVar);
        }

        public Taxi clearDistance() {
            this.hasDistance = false;
            this.distance_ = "";
            return this;
        }

        public Taxi clearDuration() {
            this.hasDuration = false;
            this.duration_ = "";
            return this;
        }

        public Taxi clearRemark() {
            this.hasRemark = false;
            this.remark_ = "";
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public Taxi m26975mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                if (iH == 0) {
                    break;
                }
                if (iH == 10) {
                    setDistance(bVar.G());
                } else if (iH == 18) {
                    setDuration(bVar.G());
                } else if (iH == 26) {
                    setRemark(bVar.G());
                } else if (iH == 34) {
                    Detail detail = new Detail();
                    bVar.u(detail);
                    addDetail(detail);
                } else if (!parseUnknownField(bVar, iH)) {
                    break;
                }
            }
            return this;
        }

        public Taxi setDistance(String str) {
            this.hasDistance = true;
            this.distance_ = str;
            return this;
        }

        public Taxi setDuration(String str) {
            this.hasDuration = true;
            this.duration_ = str;
            return this;
        }

        public Taxi setRemark(String str) {
            this.hasRemark = true;
            this.remark_ = str;
            return this;
        }

        public static Taxi parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (Taxi) new Taxi().mergeFrom(bArr);
        }

        public Taxi addDetail(Detail detail) {
            if (detail == null) {
                return this;
            }
            if (this.detail_.isEmpty()) {
                this.detail_ = new ArrayList();
            }
            this.detail_.add(detail);
            return this;
        }

        public Taxi clearDetail() {
            this.detail_ = Collections.EMPTY_LIST;
            return this;
        }

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public Detail getDetail(int i9) {
            return this.detail_.get(i9);
        }

        public int getDetailCount() {
            return this.detail_.size();
        }

        public List<Detail> getDetailList() {
            return this.detail_;
        }

        public String getDistance() {
            return this.distance_;
        }

        public String getDuration() {
            return this.duration_;
        }

        public String getRemark() {
            return this.remark_;
        }

        public boolean hasDistance() {
            return this.hasDistance;
        }

        public boolean hasDuration() {
            return this.hasDuration;
        }

        public boolean hasRemark() {
            return this.hasRemark;
        }

        public Taxi setDetail(int i9, Detail detail) {
            if (detail == null) {
                return this;
            }
            this.detail_.set(i9, detail);
            return this;
        }

        public final Taxi clear() {
            clearDistance();
            clearDuration();
            clearRemark();
            clearDetail();
            this.cachedSize = -1;
            return this;
        }

        public int getSerializedSize() {
            int iX;
            if (hasDistance()) {
                iX = CodedOutputStreamMicro.J(1, getDistance());
            } else {
                iX = 0;
            }
            if (hasDuration()) {
                iX += CodedOutputStreamMicro.J(2, getDuration());
            }
            if (hasRemark()) {
                iX += CodedOutputStreamMicro.J(3, getRemark());
            }
            Iterator<Detail> it = getDetailList().iterator();
            while (it.hasNext()) {
                iX += CodedOutputStreamMicro.x(4, it.next());
            }
            this.cachedSize = iX;
            return iX;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasDistance()) {
                codedOutputStreamMicro.N0(1, getDistance());
            }
            if (hasDuration()) {
                codedOutputStreamMicro.N0(2, getDuration());
            }
            if (hasRemark()) {
                codedOutputStreamMicro.N0(3, getRemark());
            }
            Iterator<Detail> it = getDetailList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.v0(4, it.next());
            }
        }
    }

    public static WalkPlan parseFrom(b bVar) throws IOException {
        return new WalkPlan().m26941mergeFrom(bVar);
    }

    public WalkPlan clearCurrentCity() {
        this.hasCurrentCity = false;
        this.currentCity_ = null;
        return this;
    }

    public WalkPlan clearOption() {
        this.hasOption = false;
        this.option_ = null;
        return this;
    }

    public WalkPlan clearTaxi() {
        this.hasTaxi = false;
        this.taxi_ = null;
        return this;
    }

    public WalkPlan clearYawStatus() {
        this.hasYawStatus = false;
        this.yawStatus_ = 0;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public WalkPlan m26941mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            if (iH == 0) {
                break;
            }
            if (iH == 10) {
                Routes routes = new Routes();
                bVar.u(routes);
                addRoutes(routes);
            } else if (iH == 18) {
                Taxi taxi = new Taxi();
                bVar.u(taxi);
                setTaxi(taxi);
            } else if (iH == 26) {
                Option option = new Option();
                bVar.u(option);
                setOption(option);
            } else if (iH == 34) {
                CurrentCity currentCity = new CurrentCity();
                bVar.u(currentCity);
                setCurrentCity(currentCity);
            } else if (iH == 42) {
                IndoorNavi indoorNavi = new IndoorNavi();
                bVar.u(indoorNavi);
                addIndoorNavis(indoorNavi);
            } else if (iH == 48) {
                setYawStatus(bVar.s());
            } else if (iH == 58) {
                ARGuide aRGuide = new ARGuide();
                bVar.u(aRGuide);
                addArGuide(aRGuide);
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public WalkPlan setYawStatus(int i9) {
        this.hasYawStatus = true;
        this.yawStatus_ = i9;
        return this;
    }

    public static WalkPlan parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (WalkPlan) new WalkPlan().mergeFrom(bArr);
    }

    public WalkPlan addArGuide(ARGuide aRGuide) {
        if (aRGuide == null) {
            return this;
        }
        if (this.arGuide_.isEmpty()) {
            this.arGuide_ = new ArrayList();
        }
        this.arGuide_.add(aRGuide);
        return this;
    }

    public WalkPlan addIndoorNavis(IndoorNavi indoorNavi) {
        if (indoorNavi == null) {
            return this;
        }
        if (this.indoorNavis_.isEmpty()) {
            this.indoorNavis_ = new ArrayList();
        }
        this.indoorNavis_.add(indoorNavi);
        return this;
    }

    public WalkPlan addRoutes(Routes routes) {
        if (routes == null) {
            return this;
        }
        if (this.routes_.isEmpty()) {
            this.routes_ = new ArrayList();
        }
        this.routes_.add(routes);
        return this;
    }

    public WalkPlan clearArGuide() {
        this.arGuide_ = Collections.EMPTY_LIST;
        return this;
    }

    public WalkPlan clearIndoorNavis() {
        this.indoorNavis_ = Collections.EMPTY_LIST;
        return this;
    }

    public WalkPlan clearRoutes() {
        this.routes_ = Collections.EMPTY_LIST;
        return this;
    }

    public ARGuide getArGuide(int i9) {
        return this.arGuide_.get(i9);
    }

    public int getArGuideCount() {
        return this.arGuide_.size();
    }

    public List<ARGuide> getArGuideList() {
        return this.arGuide_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public CurrentCity getCurrentCity() {
        return this.currentCity_;
    }

    public IndoorNavi getIndoorNavis(int i9) {
        return this.indoorNavis_.get(i9);
    }

    public int getIndoorNavisCount() {
        return this.indoorNavis_.size();
    }

    public List<IndoorNavi> getIndoorNavisList() {
        return this.indoorNavis_;
    }

    public Option getOption() {
        return this.option_;
    }

    public Routes getRoutes(int i9) {
        return this.routes_.get(i9);
    }

    public int getRoutesCount() {
        return this.routes_.size();
    }

    public List<Routes> getRoutesList() {
        return this.routes_;
    }

    public Taxi getTaxi() {
        return this.taxi_;
    }

    public int getYawStatus() {
        return this.yawStatus_;
    }

    public boolean hasCurrentCity() {
        return this.hasCurrentCity;
    }

    public boolean hasOption() {
        return this.hasOption;
    }

    public boolean hasTaxi() {
        return this.hasTaxi;
    }

    public boolean hasYawStatus() {
        return this.hasYawStatus;
    }

    public WalkPlan setArGuide(int i9, ARGuide aRGuide) {
        if (aRGuide == null) {
            return this;
        }
        this.arGuide_.set(i9, aRGuide);
        return this;
    }

    public WalkPlan setCurrentCity(CurrentCity currentCity) {
        if (currentCity == null) {
            return clearCurrentCity();
        }
        this.hasCurrentCity = true;
        this.currentCity_ = currentCity;
        return this;
    }

    public WalkPlan setIndoorNavis(int i9, IndoorNavi indoorNavi) {
        if (indoorNavi == null) {
            return this;
        }
        this.indoorNavis_.set(i9, indoorNavi);
        return this;
    }

    public WalkPlan setOption(Option option) {
        if (option == null) {
            return clearOption();
        }
        this.hasOption = true;
        this.option_ = option;
        return this;
    }

    public WalkPlan setRoutes(int i9, Routes routes) {
        if (routes == null) {
            return this;
        }
        this.routes_.set(i9, routes);
        return this;
    }

    public WalkPlan setTaxi(Taxi taxi) {
        if (taxi == null) {
            return clearTaxi();
        }
        this.hasTaxi = true;
        this.taxi_ = taxi;
        return this;
    }

    public WalkPlan() {
        List list = Collections.EMPTY_LIST;
        this.routes_ = list;
        this.option_ = null;
        this.currentCity_ = null;
        this.indoorNavis_ = list;
        this.yawStatus_ = 0;
        this.arGuide_ = list;
        this.cachedSize = -1;
    }

    public final WalkPlan clear() {
        clearTaxi();
        clearRoutes();
        clearOption();
        clearCurrentCity();
        clearIndoorNavis();
        clearYawStatus();
        clearArGuide();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        Iterator<Routes> it = getRoutesList().iterator();
        int iX = 0;
        while (it.hasNext()) {
            iX += CodedOutputStreamMicro.x(1, it.next());
        }
        if (hasTaxi()) {
            iX += CodedOutputStreamMicro.x(2, getTaxi());
        }
        if (hasOption()) {
            iX += CodedOutputStreamMicro.x(3, getOption());
        }
        if (hasCurrentCity()) {
            iX += CodedOutputStreamMicro.x(4, getCurrentCity());
        }
        Iterator<IndoorNavi> it2 = getIndoorNavisList().iterator();
        while (it2.hasNext()) {
            iX += CodedOutputStreamMicro.x(5, it2.next());
        }
        if (hasYawStatus()) {
            iX += CodedOutputStreamMicro.t(6, getYawStatus());
        }
        Iterator<ARGuide> it3 = getArGuideList().iterator();
        while (it3.hasNext()) {
            iX += CodedOutputStreamMicro.x(7, it3.next());
        }
        this.cachedSize = iX;
        return iX;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        Iterator<Routes> it = getRoutesList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.v0(1, it.next());
        }
        if (hasTaxi()) {
            codedOutputStreamMicro.v0(2, getTaxi());
        }
        if (hasOption()) {
            codedOutputStreamMicro.v0(3, getOption());
        }
        if (hasCurrentCity()) {
            codedOutputStreamMicro.v0(4, getCurrentCity());
        }
        Iterator<IndoorNavi> it2 = getIndoorNavisList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.v0(5, it2.next());
        }
        if (hasYawStatus()) {
            codedOutputStreamMicro.r0(6, getYawStatus());
        }
        Iterator<ARGuide> it3 = getArGuideList().iterator();
        while (it3.hasNext()) {
            codedOutputStreamMicro.v0(7, it3.next());
        }
    }
}
