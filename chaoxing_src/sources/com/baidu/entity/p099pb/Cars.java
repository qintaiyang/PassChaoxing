package com.baidu.entity.p099pb;

import com.baidu.entity.p099pb.PoiResult;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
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
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Cars extends c {
    public static final int CONTENT_FIELD_NUMBER = 2;
    public static final int OPTION_FIELD_NUMBER = 1;
    public static final int TEST_FIELD_NUMBER = 3;
    private boolean hasContent;
    private boolean hasOption;
    private boolean hasTest;
    private Option option_ = null;
    private Content content_ = null;
    private String test_ = "";
    private int cachedSize = -1;

    public static final class Content extends c {
        public static final int ACCI_INFOS_FIELD_NUMBER = 6;
        public static final int AVOID_CAR_RULES_FIELD_NUMBER = 14;
        public static final int AVOID_JAM_PREFER_FIELD_NUMBER = 17;
        public static final int COMMUTER_TITLE_DESC_FIELD_NUMBER = 16;
        public static final int CRIP_TYPE_FIELD_NUMBER = 15;
        public static final int DYNAMIC_CONTENT_FIELD_NUMBER = 18;
        public static final int HEAT_EFFECTIVE_CITY_FLAG_FIELD_NUMBER = 13;
        public static final int LOCAL_INFO_TIPS_FIELD_NUMBER = 8;
        public static final int LONG_DISTANCE_INFO_FIELD_NUMBER = 11;
        public static final int ROUTEALL = 1;
        public static final int ROUTEPART = 2;
        public static final int ROUTESTATUS_FIELD_NUMBER = 7;
        public static final int ROUTES_FIELD_NUMBER = 1;
        public static final int SESSIONID_FIELD_NUMBER = 9;
        public static final int STEPS_FIELD_NUMBER = 2;
        public static final int STEPTS_FIELD_NUMBER = 3;
        public static final int TAXIS_FIELD_NUMBER = 4;
        public static final int TRAFFICS_FIELD_NUMBER = 5;
        public static final int WALKINF_FIELD_NUMBER = 10;
        public static final int YELLOW_TIPS_LIST_FIELD_NUMBER = 12;
        private List<AcciInfos> acciInfos_;
        private List<String> avoidCarRules_;
        private AvoidJamInfoPrefer avoidJamPrefer_;
        private int cachedSize;
        private String commuterTitleDesc_;
        private int cripType_;
        private a dynamicContent_;
        private boolean hasAvoidJamPrefer;
        private boolean hasCommuterTitleDesc;
        private boolean hasCripType;
        private boolean hasDynamicContent;
        private boolean hasHeatEffectiveCityFlag;
        private boolean hasLocalInfoTips;
        private boolean hasRouteStatus;
        private boolean hasSessionid;
        private boolean hasWalkinf;
        private int heatEffectiveCityFlag_;
        private String localInfoTips_;
        private List<LongDistanceInfo> longDistanceInfo_;
        private int routeStatus_;
        private List<Routes> routes_;
        private String sessionid_;
        private List<Steps> steps_;
        private List<Stepts> stepts_;
        private List<Taxis> taxis_;
        private List<Traffics> traffics_;
        private WalkInfoT walkinf_;
        private List<YellowTipsList> yellowTipsList_;

        public static final class AcciInfos extends c {
            public static final int PATH_FIELD_NUMBER = 2;
            public static final int TIPS_FIELD_NUMBER = 1;
            private boolean hasPath;
            private boolean hasTips;
            private String tips_ = "";
            private String path_ = "";
            private int cachedSize = -1;

            public static AcciInfos parseFrom(b bVar) throws IOException {
                return new AcciInfos().m26769mergeFrom(bVar);
            }

            public AcciInfos clearPath() {
                this.hasPath = false;
                this.path_ = "";
                return this;
            }

            public AcciInfos clearTips() {
                this.hasTips = false;
                this.tips_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public AcciInfos m26769mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        setTips(bVar.G());
                    } else if (iH == 18) {
                        setPath(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public AcciInfos setPath(String str) {
                this.hasPath = true;
                this.path_ = str;
                return this;
            }

            public AcciInfos setTips(String str) {
                this.hasTips = true;
                this.tips_ = str;
                return this;
            }

            public static AcciInfos parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (AcciInfos) new AcciInfos().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getPath() {
                return this.path_;
            }

            public String getTips() {
                return this.tips_;
            }

            public boolean hasPath() {
                return this.hasPath;
            }

            public boolean hasTips() {
                return this.hasTips;
            }

            public final AcciInfos clear() {
                clearTips();
                clearPath();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                if (hasTips()) {
                    iJ = CodedOutputStreamMicro.J(1, getTips());
                } else {
                    iJ = 0;
                }
                if (hasPath()) {
                    iJ += CodedOutputStreamMicro.J(2, getPath());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasTips()) {
                    codedOutputStreamMicro.N0(1, getTips());
                }
                if (hasPath()) {
                    codedOutputStreamMicro.N0(2, getPath());
                }
            }
        }

        public static final class AvoidJamInfo extends c {
            public static final int AVOID_JAM_DISCRIPTION_FIELD_NUMBER = 3;
            public static final int AVOID_JAM_PERCENTAGE_FIELD_NUMBER = 1;
            public static final int AVOID_JAM_PERCENTAGE_TEXT_FIELD_NUMBER = 2;
            public static final int IS_DEFAULT_FIELD_NUMBER = 5;
            public static final int MRSL_FIELD_NUMBER = 4;
            private boolean hasAvoidJamDiscription;
            private boolean hasAvoidJamPercentage;
            private boolean hasAvoidJamPercentageText;
            private boolean hasIsDefault;
            private int avoidJamPercentage_ = 0;
            private String avoidJamPercentageText_ = "";
            private String avoidJamDiscription_ = "";
            private List<String> mrsl_ = Collections.EMPTY_LIST;
            private boolean isDefault_ = false;
            private int cachedSize = -1;

            public static AvoidJamInfo parseFrom(b bVar) throws IOException {
                return new AvoidJamInfo().m26770mergeFrom(bVar);
            }

            public AvoidJamInfo clearAvoidJamDiscription() {
                this.hasAvoidJamDiscription = false;
                this.avoidJamDiscription_ = "";
                return this;
            }

            public AvoidJamInfo clearAvoidJamPercentage() {
                this.hasAvoidJamPercentage = false;
                this.avoidJamPercentage_ = 0;
                return this;
            }

            public AvoidJamInfo clearAvoidJamPercentageText() {
                this.hasAvoidJamPercentageText = false;
                this.avoidJamPercentageText_ = "";
                return this;
            }

            public AvoidJamInfo clearIsDefault() {
                this.hasIsDefault = false;
                this.isDefault_ = false;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public AvoidJamInfo m26770mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setAvoidJamPercentage(bVar.s());
                    } else if (iH == 18) {
                        setAvoidJamPercentageText(bVar.G());
                    } else if (iH == 26) {
                        setAvoidJamDiscription(bVar.G());
                    } else if (iH == 34) {
                        addMrsl(bVar.G());
                    } else if (iH == 40) {
                        setIsDefault(bVar.k());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public AvoidJamInfo setAvoidJamDiscription(String str) {
                this.hasAvoidJamDiscription = true;
                this.avoidJamDiscription_ = str;
                return this;
            }

            public AvoidJamInfo setAvoidJamPercentage(int i9) {
                this.hasAvoidJamPercentage = true;
                this.avoidJamPercentage_ = i9;
                return this;
            }

            public AvoidJamInfo setAvoidJamPercentageText(String str) {
                this.hasAvoidJamPercentageText = true;
                this.avoidJamPercentageText_ = str;
                return this;
            }

            public AvoidJamInfo setIsDefault(boolean z9) {
                this.hasIsDefault = true;
                this.isDefault_ = z9;
                return this;
            }

            public static AvoidJamInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (AvoidJamInfo) new AvoidJamInfo().mergeFrom(bArr);
            }

            public AvoidJamInfo clearMrsl() {
                this.mrsl_ = Collections.EMPTY_LIST;
                return this;
            }

            public String getAvoidJamDiscription() {
                return this.avoidJamDiscription_;
            }

            public int getAvoidJamPercentage() {
                return this.avoidJamPercentage_;
            }

            public String getAvoidJamPercentageText() {
                return this.avoidJamPercentageText_;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public boolean getIsDefault() {
                return this.isDefault_;
            }

            public String getMrsl(int i9) {
                return this.mrsl_.get(i9);
            }

            public int getMrslCount() {
                return this.mrsl_.size();
            }

            public List<String> getMrslList() {
                return this.mrsl_;
            }

            public boolean hasAvoidJamDiscription() {
                return this.hasAvoidJamDiscription;
            }

            public boolean hasAvoidJamPercentage() {
                return this.hasAvoidJamPercentage;
            }

            public boolean hasAvoidJamPercentageText() {
                return this.hasAvoidJamPercentageText;
            }

            public boolean hasIsDefault() {
                return this.hasIsDefault;
            }

            public AvoidJamInfo addMrsl(String str) {
                str.getClass();
                if (this.mrsl_.isEmpty()) {
                    this.mrsl_ = new ArrayList();
                }
                this.mrsl_.add(str);
                return this;
            }

            public final AvoidJamInfo clear() {
                clearAvoidJamPercentage();
                clearAvoidJamPercentageText();
                clearAvoidJamDiscription();
                clearMrsl();
                clearIsDefault();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                int iK = 0;
                if (hasAvoidJamPercentage()) {
                    iJ = CodedOutputStreamMicro.t(1, getAvoidJamPercentage());
                } else {
                    iJ = 0;
                }
                if (hasAvoidJamPercentageText()) {
                    iJ += CodedOutputStreamMicro.J(2, getAvoidJamPercentageText());
                }
                if (hasAvoidJamDiscription()) {
                    iJ += CodedOutputStreamMicro.J(3, getAvoidJamDiscription());
                }
                Iterator<String> it = getMrslList().iterator();
                while (it.hasNext()) {
                    iK += CodedOutputStreamMicro.K(it.next());
                }
                int size = iJ + iK + getMrslList().size();
                if (hasIsDefault()) {
                    size += CodedOutputStreamMicro.b(5, getIsDefault());
                }
                this.cachedSize = size;
                return size;
            }

            public AvoidJamInfo setMrsl(int i9, String str) {
                str.getClass();
                this.mrsl_.set(i9, str);
                return this;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasAvoidJamPercentage()) {
                    codedOutputStreamMicro.r0(1, getAvoidJamPercentage());
                }
                if (hasAvoidJamPercentageText()) {
                    codedOutputStreamMicro.N0(2, getAvoidJamPercentageText());
                }
                if (hasAvoidJamDiscription()) {
                    codedOutputStreamMicro.N0(3, getAvoidJamDiscription());
                }
                Iterator<String> it = getMrslList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.N0(4, it.next());
                }
                if (hasIsDefault()) {
                    codedOutputStreamMicro.Z(5, getIsDefault());
                }
            }
        }

        public static final class AvoidJamInfoPrefer extends c {
            public static final int AVOID_JAM_INFO_FIELD_NUMBER = 1;
            public static final int PREFER_DISCRIPTION_FIELD_NUMBER = 3;
            public static final int SWITCH_AVOID_JAM_FIELD_NUMBER = 2;
            private boolean hasPreferDiscription;
            private boolean hasSwitchAvoidJam;
            private List<AvoidJamInfo> avoidJamInfo_ = Collections.EMPTY_LIST;
            private boolean switchAvoidJam_ = false;
            private String preferDiscription_ = "";
            private int cachedSize = -1;

            public static AvoidJamInfoPrefer parseFrom(b bVar) throws IOException {
                return new AvoidJamInfoPrefer().m26771mergeFrom(bVar);
            }

            public AvoidJamInfoPrefer clearPreferDiscription() {
                this.hasPreferDiscription = false;
                this.preferDiscription_ = "";
                return this;
            }

            public AvoidJamInfoPrefer clearSwitchAvoidJam() {
                this.hasSwitchAvoidJam = false;
                this.switchAvoidJam_ = false;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public AvoidJamInfoPrefer m26771mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        AvoidJamInfo avoidJamInfo = new AvoidJamInfo();
                        bVar.u(avoidJamInfo);
                        addAvoidJamInfo(avoidJamInfo);
                    } else if (iH == 16) {
                        setSwitchAvoidJam(bVar.k());
                    } else if (iH == 26) {
                        setPreferDiscription(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public AvoidJamInfoPrefer setPreferDiscription(String str) {
                this.hasPreferDiscription = true;
                this.preferDiscription_ = str;
                return this;
            }

            public AvoidJamInfoPrefer setSwitchAvoidJam(boolean z9) {
                this.hasSwitchAvoidJam = true;
                this.switchAvoidJam_ = z9;
                return this;
            }

            public static AvoidJamInfoPrefer parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (AvoidJamInfoPrefer) new AvoidJamInfoPrefer().mergeFrom(bArr);
            }

            public AvoidJamInfoPrefer addAvoidJamInfo(AvoidJamInfo avoidJamInfo) {
                if (avoidJamInfo == null) {
                    return this;
                }
                if (this.avoidJamInfo_.isEmpty()) {
                    this.avoidJamInfo_ = new ArrayList();
                }
                this.avoidJamInfo_.add(avoidJamInfo);
                return this;
            }

            public AvoidJamInfoPrefer clearAvoidJamInfo() {
                this.avoidJamInfo_ = Collections.EMPTY_LIST;
                return this;
            }

            public AvoidJamInfo getAvoidJamInfo(int i9) {
                return this.avoidJamInfo_.get(i9);
            }

            public int getAvoidJamInfoCount() {
                return this.avoidJamInfo_.size();
            }

            public List<AvoidJamInfo> getAvoidJamInfoList() {
                return this.avoidJamInfo_;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getPreferDiscription() {
                return this.preferDiscription_;
            }

            public boolean getSwitchAvoidJam() {
                return this.switchAvoidJam_;
            }

            public boolean hasPreferDiscription() {
                return this.hasPreferDiscription;
            }

            public boolean hasSwitchAvoidJam() {
                return this.hasSwitchAvoidJam;
            }

            public AvoidJamInfoPrefer setAvoidJamInfo(int i9, AvoidJamInfo avoidJamInfo) {
                if (avoidJamInfo == null) {
                    return this;
                }
                this.avoidJamInfo_.set(i9, avoidJamInfo);
                return this;
            }

            public final AvoidJamInfoPrefer clear() {
                clearAvoidJamInfo();
                clearSwitchAvoidJam();
                clearPreferDiscription();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                Iterator<AvoidJamInfo> it = getAvoidJamInfoList().iterator();
                int iJ = 0;
                while (it.hasNext()) {
                    iJ += CodedOutputStreamMicro.x(1, it.next());
                }
                if (hasSwitchAvoidJam()) {
                    iJ += CodedOutputStreamMicro.b(2, getSwitchAvoidJam());
                }
                if (hasPreferDiscription()) {
                    iJ += CodedOutputStreamMicro.J(3, getPreferDiscription());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<AvoidJamInfo> it = getAvoidJamInfoList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.v0(1, it.next());
                }
                if (hasSwitchAvoidJam()) {
                    codedOutputStreamMicro.Z(2, getSwitchAvoidJam());
                }
                if (hasPreferDiscription()) {
                    codedOutputStreamMicro.N0(3, getPreferDiscription());
                }
            }
        }

        public static final class LongDistanceInfo extends c {
            public static final int VIA_CHECKSER_FIELD_NUMBER = 4;
            public static final int VIA_CITY_INFO_FIELD_NUMBER = 1;
            public static final int VIA_MAIN_ROAD_FIELD_NUMBER = 2;
            public static final int VIA_SERVICE_FIELD_NUMBER = 3;
            private int cachedSize;
            private List<ViaCheckSer> viaCheckser_;
            private List<ViaCityInfo> viaCityInfo_;
            private List<ViaMainRoad> viaMainRoad_;
            private List<ViaService> viaService_;

            public static final class Point extends c {
                public static final int X_FIELD_NUMBER = 1;
                public static final int Y_FIELD_NUMBER = 2;
                private boolean hasX;
                private boolean hasY;

                /* renamed from: x_ */
                private double f8443x_ = 0.0d;

                /* renamed from: y_ */
                private double f8444y_ = 0.0d;
                private int cachedSize = -1;

                public static Point parseFrom(b bVar) throws IOException {
                    return new Point().m26773mergeFrom(bVar);
                }

                public Point clearX() {
                    this.hasX = false;
                    this.f8443x_ = 0.0d;
                    return this;
                }

                public Point clearY() {
                    this.hasY = false;
                    this.f8444y_ = 0.0d;
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public Point m26773mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 9) {
                            setX(bVar.m());
                        } else if (iH == 17) {
                            setY(bVar.m());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public Point setX(double d10) {
                    this.hasX = true;
                    this.f8443x_ = d10;
                    return this;
                }

                public Point setY(double d10) {
                    this.hasY = true;
                    this.f8444y_ = d10;
                    return this;
                }

                public static Point parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Point) new Point().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public double getX() {
                    return this.f8443x_;
                }

                public double getY() {
                    return this.f8444y_;
                }

                public boolean hasX() {
                    return this.hasX;
                }

                public boolean hasY() {
                    return this.hasY;
                }

                public final boolean isInitialized() {
                    return this.hasX && this.hasY;
                }

                public final Point clear() {
                    clearX();
                    clearY();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iH;
                    if (hasX()) {
                        iH = CodedOutputStreamMicro.h(1, getX());
                    } else {
                        iH = 0;
                    }
                    if (hasY()) {
                        iH += CodedOutputStreamMicro.h(2, getY());
                    }
                    this.cachedSize = iH;
                    return iH;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasX()) {
                        codedOutputStreamMicro.f0(1, getX());
                    }
                    if (hasY()) {
                        codedOutputStreamMicro.f0(2, getY());
                    }
                }
            }

            public static final class ServiceGasInfo extends c {
                public static final int BRAND_FIELD_NUMBER = 2;
                public static final int GAS_TYPE_FIELD_NUMBER = 4;
                public static final int LABEL_FIELD_NUMBER = 3;
                public static final int STATION_STATUS_FIELD_NUMBER = 1;
                private boolean hasBrand;
                private boolean hasGasType;
                private boolean hasLabel;
                private boolean hasStationStatus;
                private int stationStatus_ = 0;
                private int brand_ = 0;
                private int label_ = 0;
                private int gasType_ = 0;
                private int cachedSize = -1;

                public static ServiceGasInfo parseFrom(b bVar) throws IOException {
                    return new ServiceGasInfo().m26774mergeFrom(bVar);
                }

                public ServiceGasInfo clearBrand() {
                    this.hasBrand = false;
                    this.brand_ = 0;
                    return this;
                }

                public ServiceGasInfo clearGasType() {
                    this.hasGasType = false;
                    this.gasType_ = 0;
                    return this;
                }

                public ServiceGasInfo clearLabel() {
                    this.hasLabel = false;
                    this.label_ = 0;
                    return this;
                }

                public ServiceGasInfo clearStationStatus() {
                    this.hasStationStatus = false;
                    this.stationStatus_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public ServiceGasInfo m26774mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setStationStatus(bVar.s());
                        } else if (iH == 16) {
                            setBrand(bVar.s());
                        } else if (iH == 24) {
                            setLabel(bVar.s());
                        } else if (iH == 32) {
                            setGasType(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public ServiceGasInfo setBrand(int i9) {
                    this.hasBrand = true;
                    this.brand_ = i9;
                    return this;
                }

                public ServiceGasInfo setGasType(int i9) {
                    this.hasGasType = true;
                    this.gasType_ = i9;
                    return this;
                }

                public ServiceGasInfo setLabel(int i9) {
                    this.hasLabel = true;
                    this.label_ = i9;
                    return this;
                }

                public ServiceGasInfo setStationStatus(int i9) {
                    this.hasStationStatus = true;
                    this.stationStatus_ = i9;
                    return this;
                }

                public static ServiceGasInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ServiceGasInfo) new ServiceGasInfo().mergeFrom(bArr);
                }

                public int getBrand() {
                    return this.brand_;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getGasType() {
                    return this.gasType_;
                }

                public int getLabel() {
                    return this.label_;
                }

                public int getStationStatus() {
                    return this.stationStatus_;
                }

                public boolean hasBrand() {
                    return this.hasBrand;
                }

                public boolean hasGasType() {
                    return this.hasGasType;
                }

                public boolean hasLabel() {
                    return this.hasLabel;
                }

                public boolean hasStationStatus() {
                    return this.hasStationStatus;
                }

                public final ServiceGasInfo clear() {
                    clearStationStatus();
                    clearBrand();
                    clearLabel();
                    clearGasType();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasStationStatus()) {
                        iT = CodedOutputStreamMicro.t(1, getStationStatus());
                    } else {
                        iT = 0;
                    }
                    if (hasBrand()) {
                        iT += CodedOutputStreamMicro.t(2, getBrand());
                    }
                    if (hasLabel()) {
                        iT += CodedOutputStreamMicro.t(3, getLabel());
                    }
                    if (hasGasType()) {
                        iT += CodedOutputStreamMicro.t(4, getGasType());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasStationStatus()) {
                        codedOutputStreamMicro.r0(1, getStationStatus());
                    }
                    if (hasBrand()) {
                        codedOutputStreamMicro.r0(2, getBrand());
                    }
                    if (hasLabel()) {
                        codedOutputStreamMicro.r0(3, getLabel());
                    }
                    if (hasGasType()) {
                        codedOutputStreamMicro.r0(4, getGasType());
                    }
                }
            }

            public static final class ViaCheckSer extends c {
                public static final int CAN_BE_VIA_NODE_FIELD_NUMBER = 5;
                public static final int CHECKSER_NAME_DISTANCE_FROM_START_FIELD_NUMBER = 2;
                public static final int CHECKSER_NAME_FIELD_NUMBER = 1;
                public static final int DURATION_FIELD_NUMBER = 3;
                public static final int LABEL_POINT_FIELD_NUMBER = 4;
                private boolean hasCanBeViaNode;
                private boolean hasCheckserName;
                private boolean hasCheckserNameDistanceFromStart;
                private boolean hasDuration;
                private boolean hasLabelPoint;
                private String checkserName_ = "";
                private int checkserNameDistanceFromStart_ = 0;
                private int duration_ = 0;
                private Point labelPoint_ = null;
                private int canBeViaNode_ = 0;
                private int cachedSize = -1;

                public static ViaCheckSer parseFrom(b bVar) throws IOException {
                    return new ViaCheckSer().m26775mergeFrom(bVar);
                }

                public ViaCheckSer clearCanBeViaNode() {
                    this.hasCanBeViaNode = false;
                    this.canBeViaNode_ = 0;
                    return this;
                }

                public ViaCheckSer clearCheckserName() {
                    this.hasCheckserName = false;
                    this.checkserName_ = "";
                    return this;
                }

                public ViaCheckSer clearCheckserNameDistanceFromStart() {
                    this.hasCheckserNameDistanceFromStart = false;
                    this.checkserNameDistanceFromStart_ = 0;
                    return this;
                }

                public ViaCheckSer clearDuration() {
                    this.hasDuration = false;
                    this.duration_ = 0;
                    return this;
                }

                public ViaCheckSer clearLabelPoint() {
                    this.hasLabelPoint = false;
                    this.labelPoint_ = null;
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public ViaCheckSer m26775mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setCheckserName(bVar.G());
                        } else if (iH == 16) {
                            setCheckserNameDistanceFromStart(bVar.s());
                        } else if (iH == 24) {
                            setDuration(bVar.s());
                        } else if (iH == 34) {
                            Point point = new Point();
                            bVar.u(point);
                            setLabelPoint(point);
                        } else if (iH == 40) {
                            setCanBeViaNode(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public ViaCheckSer setCanBeViaNode(int i9) {
                    this.hasCanBeViaNode = true;
                    this.canBeViaNode_ = i9;
                    return this;
                }

                public ViaCheckSer setCheckserName(String str) {
                    this.hasCheckserName = true;
                    this.checkserName_ = str;
                    return this;
                }

                public ViaCheckSer setCheckserNameDistanceFromStart(int i9) {
                    this.hasCheckserNameDistanceFromStart = true;
                    this.checkserNameDistanceFromStart_ = i9;
                    return this;
                }

                public ViaCheckSer setDuration(int i9) {
                    this.hasDuration = true;
                    this.duration_ = i9;
                    return this;
                }

                public static ViaCheckSer parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ViaCheckSer) new ViaCheckSer().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getCanBeViaNode() {
                    return this.canBeViaNode_;
                }

                public String getCheckserName() {
                    return this.checkserName_;
                }

                public int getCheckserNameDistanceFromStart() {
                    return this.checkserNameDistanceFromStart_;
                }

                public int getDuration() {
                    return this.duration_;
                }

                public Point getLabelPoint() {
                    return this.labelPoint_;
                }

                public boolean hasCanBeViaNode() {
                    return this.hasCanBeViaNode;
                }

                public boolean hasCheckserName() {
                    return this.hasCheckserName;
                }

                public boolean hasCheckserNameDistanceFromStart() {
                    return this.hasCheckserNameDistanceFromStart;
                }

                public boolean hasDuration() {
                    return this.hasDuration;
                }

                public boolean hasLabelPoint() {
                    return this.hasLabelPoint;
                }

                public final boolean isInitialized() {
                    return this.hasCheckserName && this.hasCheckserNameDistanceFromStart && this.hasDuration && this.hasLabelPoint && this.hasCanBeViaNode && getLabelPoint().isInitialized();
                }

                public ViaCheckSer setLabelPoint(Point point) {
                    if (point == null) {
                        return clearLabelPoint();
                    }
                    this.hasLabelPoint = true;
                    this.labelPoint_ = point;
                    return this;
                }

                public final ViaCheckSer clear() {
                    clearCheckserName();
                    clearCheckserNameDistanceFromStart();
                    clearDuration();
                    clearLabelPoint();
                    clearCanBeViaNode();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasCheckserName()) {
                        iT = CodedOutputStreamMicro.J(1, getCheckserName());
                    } else {
                        iT = 0;
                    }
                    if (hasCheckserNameDistanceFromStart()) {
                        iT += CodedOutputStreamMicro.t(2, getCheckserNameDistanceFromStart());
                    }
                    if (hasDuration()) {
                        iT += CodedOutputStreamMicro.t(3, getDuration());
                    }
                    if (hasLabelPoint()) {
                        iT += CodedOutputStreamMicro.x(4, getLabelPoint());
                    }
                    if (hasCanBeViaNode()) {
                        iT += CodedOutputStreamMicro.t(5, getCanBeViaNode());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCheckserName()) {
                        codedOutputStreamMicro.N0(1, getCheckserName());
                    }
                    if (hasCheckserNameDistanceFromStart()) {
                        codedOutputStreamMicro.r0(2, getCheckserNameDistanceFromStart());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.r0(3, getDuration());
                    }
                    if (hasLabelPoint()) {
                        codedOutputStreamMicro.v0(4, getLabelPoint());
                    }
                    if (hasCanBeViaNode()) {
                        codedOutputStreamMicro.r0(5, getCanBeViaNode());
                    }
                }
            }

            public static final class ViaCityInfo extends c {
                public static final int CITY_DISTANCE_FROM_START_FIELD_NUMBER = 3;
                public static final int CITY_ID_FIELD_NUMBER = 2;
                public static final int CITY_NAME_FIELD_NUMBER = 1;
                public static final int DURATION_FIELD_NUMBER = 4;
                public static final int POINT_FIELD_NUMBER = 6;
                public static final int PRIORITY_FIELD_NUMBER = 5;
                private boolean hasCityDistanceFromStart;
                private boolean hasCityId;
                private boolean hasCityName;
                private boolean hasDuration;
                private boolean hasPoint;
                private boolean hasPriority;
                private String cityName_ = "";
                private int cityId_ = 0;
                private int cityDistanceFromStart_ = 0;
                private int duration_ = 0;
                private int priority_ = 0;
                private Point point_ = null;
                private int cachedSize = -1;

                public static ViaCityInfo parseFrom(b bVar) throws IOException {
                    return new ViaCityInfo().m26776mergeFrom(bVar);
                }

                public ViaCityInfo clearCityDistanceFromStart() {
                    this.hasCityDistanceFromStart = false;
                    this.cityDistanceFromStart_ = 0;
                    return this;
                }

                public ViaCityInfo clearCityId() {
                    this.hasCityId = false;
                    this.cityId_ = 0;
                    return this;
                }

                public ViaCityInfo clearCityName() {
                    this.hasCityName = false;
                    this.cityName_ = "";
                    return this;
                }

                public ViaCityInfo clearDuration() {
                    this.hasDuration = false;
                    this.duration_ = 0;
                    return this;
                }

                public ViaCityInfo clearPoint() {
                    this.hasPoint = false;
                    this.point_ = null;
                    return this;
                }

                public ViaCityInfo clearPriority() {
                    this.hasPriority = false;
                    this.priority_ = 0;
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public ViaCityInfo m26776mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setCityName(bVar.G());
                        } else if (iH == 16) {
                            setCityId(bVar.s());
                        } else if (iH == 24) {
                            setCityDistanceFromStart(bVar.s());
                        } else if (iH == 32) {
                            setDuration(bVar.s());
                        } else if (iH == 40) {
                            setPriority(bVar.s());
                        } else if (iH == 50) {
                            Point point = new Point();
                            bVar.u(point);
                            setPoint(point);
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public ViaCityInfo setCityDistanceFromStart(int i9) {
                    this.hasCityDistanceFromStart = true;
                    this.cityDistanceFromStart_ = i9;
                    return this;
                }

                public ViaCityInfo setCityId(int i9) {
                    this.hasCityId = true;
                    this.cityId_ = i9;
                    return this;
                }

                public ViaCityInfo setCityName(String str) {
                    this.hasCityName = true;
                    this.cityName_ = str;
                    return this;
                }

                public ViaCityInfo setDuration(int i9) {
                    this.hasDuration = true;
                    this.duration_ = i9;
                    return this;
                }

                public ViaCityInfo setPriority(int i9) {
                    this.hasPriority = true;
                    this.priority_ = i9;
                    return this;
                }

                public static ViaCityInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ViaCityInfo) new ViaCityInfo().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getCityDistanceFromStart() {
                    return this.cityDistanceFromStart_;
                }

                public int getCityId() {
                    return this.cityId_;
                }

                public String getCityName() {
                    return this.cityName_;
                }

                public int getDuration() {
                    return this.duration_;
                }

                public Point getPoint() {
                    return this.point_;
                }

                public int getPriority() {
                    return this.priority_;
                }

                public boolean hasCityDistanceFromStart() {
                    return this.hasCityDistanceFromStart;
                }

                public boolean hasCityId() {
                    return this.hasCityId;
                }

                public boolean hasCityName() {
                    return this.hasCityName;
                }

                public boolean hasDuration() {
                    return this.hasDuration;
                }

                public boolean hasPoint() {
                    return this.hasPoint;
                }

                public boolean hasPriority() {
                    return this.hasPriority;
                }

                public final boolean isInitialized() {
                    return this.hasCityName && this.hasCityId && this.hasCityDistanceFromStart && this.hasDuration && this.hasPoint && getPoint().isInitialized();
                }

                public ViaCityInfo setPoint(Point point) {
                    if (point == null) {
                        return clearPoint();
                    }
                    this.hasPoint = true;
                    this.point_ = point;
                    return this;
                }

                public final ViaCityInfo clear() {
                    clearCityName();
                    clearCityId();
                    clearCityDistanceFromStart();
                    clearDuration();
                    clearPriority();
                    clearPoint();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iX;
                    if (hasCityName()) {
                        iX = CodedOutputStreamMicro.J(1, getCityName());
                    } else {
                        iX = 0;
                    }
                    if (hasCityId()) {
                        iX += CodedOutputStreamMicro.t(2, getCityId());
                    }
                    if (hasCityDistanceFromStart()) {
                        iX += CodedOutputStreamMicro.t(3, getCityDistanceFromStart());
                    }
                    if (hasDuration()) {
                        iX += CodedOutputStreamMicro.t(4, getDuration());
                    }
                    if (hasPriority()) {
                        iX += CodedOutputStreamMicro.t(5, getPriority());
                    }
                    if (hasPoint()) {
                        iX += CodedOutputStreamMicro.x(6, getPoint());
                    }
                    this.cachedSize = iX;
                    return iX;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCityName()) {
                        codedOutputStreamMicro.N0(1, getCityName());
                    }
                    if (hasCityId()) {
                        codedOutputStreamMicro.r0(2, getCityId());
                    }
                    if (hasCityDistanceFromStart()) {
                        codedOutputStreamMicro.r0(3, getCityDistanceFromStart());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.r0(4, getDuration());
                    }
                    if (hasPriority()) {
                        codedOutputStreamMicro.r0(5, getPriority());
                    }
                    if (hasPoint()) {
                        codedOutputStreamMicro.v0(6, getPoint());
                    }
                }
            }

            public static final class ViaMainRoad extends c {
                public static final int DISTANCE_FIELD_NUMBER = 5;
                public static final int END_FIELD_NUMBER = 8;
                public static final int LABEL_POINT_FIELD_NUMBER = 6;
                public static final int LANE_COUNT_FIELD_NUMBER = 3;
                public static final int MAIN_ROAD_NAME_FIELD_NUMBER = 1;
                public static final int MAIN_ROAD_TYPE_FIELD_NUMBER = 2;
                public static final int SPEED_LIMIT_FIELD_NUMBER = 4;
                public static final int START_FIELD_NUMBER = 7;
                private boolean hasDistance;
                private boolean hasEnd;
                private boolean hasLabelPoint;
                private boolean hasLaneCount;
                private boolean hasMainRoadName;
                private boolean hasMainRoadType;
                private boolean hasSpeedLimit;
                private boolean hasStart;
                private String mainRoadName_ = "";
                private int mainRoadType_ = 0;
                private String laneCount_ = "";
                private String speedLimit_ = "";
                private int distance_ = 0;
                private Point labelPoint_ = null;
                private Point start_ = null;
                private Point end_ = null;
                private int cachedSize = -1;

                public static ViaMainRoad parseFrom(b bVar) throws IOException {
                    return new ViaMainRoad().m26777mergeFrom(bVar);
                }

                public ViaMainRoad clearDistance() {
                    this.hasDistance = false;
                    this.distance_ = 0;
                    return this;
                }

                public ViaMainRoad clearEnd() {
                    this.hasEnd = false;
                    this.end_ = null;
                    return this;
                }

                public ViaMainRoad clearLabelPoint() {
                    this.hasLabelPoint = false;
                    this.labelPoint_ = null;
                    return this;
                }

                public ViaMainRoad clearLaneCount() {
                    this.hasLaneCount = false;
                    this.laneCount_ = "";
                    return this;
                }

                public ViaMainRoad clearMainRoadName() {
                    this.hasMainRoadName = false;
                    this.mainRoadName_ = "";
                    return this;
                }

                public ViaMainRoad clearMainRoadType() {
                    this.hasMainRoadType = false;
                    this.mainRoadType_ = 0;
                    return this;
                }

                public ViaMainRoad clearSpeedLimit() {
                    this.hasSpeedLimit = false;
                    this.speedLimit_ = "";
                    return this;
                }

                public ViaMainRoad clearStart() {
                    this.hasStart = false;
                    this.start_ = null;
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public ViaMainRoad m26777mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setMainRoadName(bVar.G());
                        } else if (iH == 16) {
                            setMainRoadType(bVar.s());
                        } else if (iH == 26) {
                            setLaneCount(bVar.G());
                        } else if (iH == 34) {
                            setSpeedLimit(bVar.G());
                        } else if (iH == 40) {
                            setDistance(bVar.s());
                        } else if (iH == 50) {
                            Point point = new Point();
                            bVar.u(point);
                            setLabelPoint(point);
                        } else if (iH == 58) {
                            Point point2 = new Point();
                            bVar.u(point2);
                            setStart(point2);
                        } else if (iH == 66) {
                            Point point3 = new Point();
                            bVar.u(point3);
                            setEnd(point3);
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public ViaMainRoad setDistance(int i9) {
                    this.hasDistance = true;
                    this.distance_ = i9;
                    return this;
                }

                public ViaMainRoad setLaneCount(String str) {
                    this.hasLaneCount = true;
                    this.laneCount_ = str;
                    return this;
                }

                public ViaMainRoad setMainRoadName(String str) {
                    this.hasMainRoadName = true;
                    this.mainRoadName_ = str;
                    return this;
                }

                public ViaMainRoad setMainRoadType(int i9) {
                    this.hasMainRoadType = true;
                    this.mainRoadType_ = i9;
                    return this;
                }

                public ViaMainRoad setSpeedLimit(String str) {
                    this.hasSpeedLimit = true;
                    this.speedLimit_ = str;
                    return this;
                }

                public static ViaMainRoad parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ViaMainRoad) new ViaMainRoad().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getDistance() {
                    return this.distance_;
                }

                public Point getEnd() {
                    return this.end_;
                }

                public Point getLabelPoint() {
                    return this.labelPoint_;
                }

                public String getLaneCount() {
                    return this.laneCount_;
                }

                public String getMainRoadName() {
                    return this.mainRoadName_;
                }

                public int getMainRoadType() {
                    return this.mainRoadType_;
                }

                public String getSpeedLimit() {
                    return this.speedLimit_;
                }

                public Point getStart() {
                    return this.start_;
                }

                public boolean hasDistance() {
                    return this.hasDistance;
                }

                public boolean hasEnd() {
                    return this.hasEnd;
                }

                public boolean hasLabelPoint() {
                    return this.hasLabelPoint;
                }

                public boolean hasLaneCount() {
                    return this.hasLaneCount;
                }

                public boolean hasMainRoadName() {
                    return this.hasMainRoadName;
                }

                public boolean hasMainRoadType() {
                    return this.hasMainRoadType;
                }

                public boolean hasSpeedLimit() {
                    return this.hasSpeedLimit;
                }

                public boolean hasStart() {
                    return this.hasStart;
                }

                public final boolean isInitialized() {
                    return this.hasMainRoadName && this.hasMainRoadType && this.hasDistance && this.hasLabelPoint && this.hasStart && this.hasEnd && getLabelPoint().isInitialized() && getStart().isInitialized() && getEnd().isInitialized();
                }

                public ViaMainRoad setEnd(Point point) {
                    if (point == null) {
                        return clearEnd();
                    }
                    this.hasEnd = true;
                    this.end_ = point;
                    return this;
                }

                public ViaMainRoad setLabelPoint(Point point) {
                    if (point == null) {
                        return clearLabelPoint();
                    }
                    this.hasLabelPoint = true;
                    this.labelPoint_ = point;
                    return this;
                }

                public ViaMainRoad setStart(Point point) {
                    if (point == null) {
                        return clearStart();
                    }
                    this.hasStart = true;
                    this.start_ = point;
                    return this;
                }

                public final ViaMainRoad clear() {
                    clearMainRoadName();
                    clearMainRoadType();
                    clearLaneCount();
                    clearSpeedLimit();
                    clearDistance();
                    clearLabelPoint();
                    clearStart();
                    clearEnd();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iX;
                    if (hasMainRoadName()) {
                        iX = CodedOutputStreamMicro.J(1, getMainRoadName());
                    } else {
                        iX = 0;
                    }
                    if (hasMainRoadType()) {
                        iX += CodedOutputStreamMicro.t(2, getMainRoadType());
                    }
                    if (hasLaneCount()) {
                        iX += CodedOutputStreamMicro.J(3, getLaneCount());
                    }
                    if (hasSpeedLimit()) {
                        iX += CodedOutputStreamMicro.J(4, getSpeedLimit());
                    }
                    if (hasDistance()) {
                        iX += CodedOutputStreamMicro.t(5, getDistance());
                    }
                    if (hasLabelPoint()) {
                        iX += CodedOutputStreamMicro.x(6, getLabelPoint());
                    }
                    if (hasStart()) {
                        iX += CodedOutputStreamMicro.x(7, getStart());
                    }
                    if (hasEnd()) {
                        iX += CodedOutputStreamMicro.x(8, getEnd());
                    }
                    this.cachedSize = iX;
                    return iX;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasMainRoadName()) {
                        codedOutputStreamMicro.N0(1, getMainRoadName());
                    }
                    if (hasMainRoadType()) {
                        codedOutputStreamMicro.r0(2, getMainRoadType());
                    }
                    if (hasLaneCount()) {
                        codedOutputStreamMicro.N0(3, getLaneCount());
                    }
                    if (hasSpeedLimit()) {
                        codedOutputStreamMicro.N0(4, getSpeedLimit());
                    }
                    if (hasDistance()) {
                        codedOutputStreamMicro.r0(5, getDistance());
                    }
                    if (hasLabelPoint()) {
                        codedOutputStreamMicro.v0(6, getLabelPoint());
                    }
                    if (hasStart()) {
                        codedOutputStreamMicro.v0(7, getStart());
                    }
                    if (hasEnd()) {
                        codedOutputStreamMicro.v0(8, getEnd());
                    }
                }
            }

            public static final class ViaService extends c {
                public static final int CAN_BE_VIA_NODE_FIELD_NUMBER = 5;
                public static final int DURATION_FIELD_NUMBER = 3;
                public static final int LABEL_POINT_FIELD_NUMBER = 4;
                public static final int SERVICE_DISTANCE_FROM_START_FIELD_NUMBER = 2;
                public static final int SERVICE_GAS_INFO_FIELD_NUMBER = 7;
                public static final int SERVICE_NAME_FIELD_NUMBER = 1;
                public static final int SERVICE_SUPPORT_FIELD_NUMBER = 6;
                private boolean hasCanBeViaNode;
                private boolean hasDuration;
                private boolean hasLabelPoint;
                private boolean hasServiceDistanceFromStart;
                private boolean hasServiceGasInfo;
                private boolean hasServiceName;
                private boolean hasServiceSupport;
                private String serviceName_ = "";
                private int serviceDistanceFromStart_ = 0;
                private int duration_ = 0;
                private Point labelPoint_ = null;
                private int canBeViaNode_ = 0;
                private int serviceSupport_ = 0;
                private ServiceGasInfo serviceGasInfo_ = null;
                private int cachedSize = -1;

                public static ViaService parseFrom(b bVar) throws IOException {
                    return new ViaService().m26778mergeFrom(bVar);
                }

                public ViaService clearCanBeViaNode() {
                    this.hasCanBeViaNode = false;
                    this.canBeViaNode_ = 0;
                    return this;
                }

                public ViaService clearDuration() {
                    this.hasDuration = false;
                    this.duration_ = 0;
                    return this;
                }

                public ViaService clearLabelPoint() {
                    this.hasLabelPoint = false;
                    this.labelPoint_ = null;
                    return this;
                }

                public ViaService clearServiceDistanceFromStart() {
                    this.hasServiceDistanceFromStart = false;
                    this.serviceDistanceFromStart_ = 0;
                    return this;
                }

                public ViaService clearServiceGasInfo() {
                    this.hasServiceGasInfo = false;
                    this.serviceGasInfo_ = null;
                    return this;
                }

                public ViaService clearServiceName() {
                    this.hasServiceName = false;
                    this.serviceName_ = "";
                    return this;
                }

                public ViaService clearServiceSupport() {
                    this.hasServiceSupport = false;
                    this.serviceSupport_ = 0;
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public ViaService m26778mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setServiceName(bVar.G());
                        } else if (iH == 16) {
                            setServiceDistanceFromStart(bVar.s());
                        } else if (iH == 24) {
                            setDuration(bVar.s());
                        } else if (iH == 34) {
                            Point point = new Point();
                            bVar.u(point);
                            setLabelPoint(point);
                        } else if (iH == 40) {
                            setCanBeViaNode(bVar.s());
                        } else if (iH == 48) {
                            setServiceSupport(bVar.s());
                        } else if (iH == 58) {
                            ServiceGasInfo serviceGasInfo = new ServiceGasInfo();
                            bVar.u(serviceGasInfo);
                            setServiceGasInfo(serviceGasInfo);
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public ViaService setCanBeViaNode(int i9) {
                    this.hasCanBeViaNode = true;
                    this.canBeViaNode_ = i9;
                    return this;
                }

                public ViaService setDuration(int i9) {
                    this.hasDuration = true;
                    this.duration_ = i9;
                    return this;
                }

                public ViaService setServiceDistanceFromStart(int i9) {
                    this.hasServiceDistanceFromStart = true;
                    this.serviceDistanceFromStart_ = i9;
                    return this;
                }

                public ViaService setServiceName(String str) {
                    this.hasServiceName = true;
                    this.serviceName_ = str;
                    return this;
                }

                public ViaService setServiceSupport(int i9) {
                    this.hasServiceSupport = true;
                    this.serviceSupport_ = i9;
                    return this;
                }

                public static ViaService parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ViaService) new ViaService().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getCanBeViaNode() {
                    return this.canBeViaNode_;
                }

                public int getDuration() {
                    return this.duration_;
                }

                public Point getLabelPoint() {
                    return this.labelPoint_;
                }

                public int getServiceDistanceFromStart() {
                    return this.serviceDistanceFromStart_;
                }

                public ServiceGasInfo getServiceGasInfo() {
                    return this.serviceGasInfo_;
                }

                public String getServiceName() {
                    return this.serviceName_;
                }

                public int getServiceSupport() {
                    return this.serviceSupport_;
                }

                public boolean hasCanBeViaNode() {
                    return this.hasCanBeViaNode;
                }

                public boolean hasDuration() {
                    return this.hasDuration;
                }

                public boolean hasLabelPoint() {
                    return this.hasLabelPoint;
                }

                public boolean hasServiceDistanceFromStart() {
                    return this.hasServiceDistanceFromStart;
                }

                public boolean hasServiceGasInfo() {
                    return this.hasServiceGasInfo;
                }

                public boolean hasServiceName() {
                    return this.hasServiceName;
                }

                public boolean hasServiceSupport() {
                    return this.hasServiceSupport;
                }

                public final boolean isInitialized() {
                    return this.hasServiceName && this.hasServiceDistanceFromStart && this.hasDuration && this.hasLabelPoint && this.hasCanBeViaNode && getLabelPoint().isInitialized();
                }

                public ViaService setLabelPoint(Point point) {
                    if (point == null) {
                        return clearLabelPoint();
                    }
                    this.hasLabelPoint = true;
                    this.labelPoint_ = point;
                    return this;
                }

                public ViaService setServiceGasInfo(ServiceGasInfo serviceGasInfo) {
                    if (serviceGasInfo == null) {
                        return clearServiceGasInfo();
                    }
                    this.hasServiceGasInfo = true;
                    this.serviceGasInfo_ = serviceGasInfo;
                    return this;
                }

                public final ViaService clear() {
                    clearServiceName();
                    clearServiceDistanceFromStart();
                    clearDuration();
                    clearLabelPoint();
                    clearCanBeViaNode();
                    clearServiceSupport();
                    clearServiceGasInfo();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iX;
                    if (hasServiceName()) {
                        iX = CodedOutputStreamMicro.J(1, getServiceName());
                    } else {
                        iX = 0;
                    }
                    if (hasServiceDistanceFromStart()) {
                        iX += CodedOutputStreamMicro.t(2, getServiceDistanceFromStart());
                    }
                    if (hasDuration()) {
                        iX += CodedOutputStreamMicro.t(3, getDuration());
                    }
                    if (hasLabelPoint()) {
                        iX += CodedOutputStreamMicro.x(4, getLabelPoint());
                    }
                    if (hasCanBeViaNode()) {
                        iX += CodedOutputStreamMicro.t(5, getCanBeViaNode());
                    }
                    if (hasServiceSupport()) {
                        iX += CodedOutputStreamMicro.t(6, getServiceSupport());
                    }
                    if (hasServiceGasInfo()) {
                        iX += CodedOutputStreamMicro.x(7, getServiceGasInfo());
                    }
                    this.cachedSize = iX;
                    return iX;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasServiceName()) {
                        codedOutputStreamMicro.N0(1, getServiceName());
                    }
                    if (hasServiceDistanceFromStart()) {
                        codedOutputStreamMicro.r0(2, getServiceDistanceFromStart());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.r0(3, getDuration());
                    }
                    if (hasLabelPoint()) {
                        codedOutputStreamMicro.v0(4, getLabelPoint());
                    }
                    if (hasCanBeViaNode()) {
                        codedOutputStreamMicro.r0(5, getCanBeViaNode());
                    }
                    if (hasServiceSupport()) {
                        codedOutputStreamMicro.r0(6, getServiceSupport());
                    }
                    if (hasServiceGasInfo()) {
                        codedOutputStreamMicro.v0(7, getServiceGasInfo());
                    }
                }
            }

            public static LongDistanceInfo parseFrom(b bVar) throws IOException {
                return new LongDistanceInfo().m26772mergeFrom(bVar);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public LongDistanceInfo m26772mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        ViaCityInfo viaCityInfo = new ViaCityInfo();
                        bVar.u(viaCityInfo);
                        addViaCityInfo(viaCityInfo);
                    } else if (iH == 18) {
                        ViaMainRoad viaMainRoad = new ViaMainRoad();
                        bVar.u(viaMainRoad);
                        addViaMainRoad(viaMainRoad);
                    } else if (iH == 26) {
                        ViaService viaService = new ViaService();
                        bVar.u(viaService);
                        addViaService(viaService);
                    } else if (iH == 34) {
                        ViaCheckSer viaCheckSer = new ViaCheckSer();
                        bVar.u(viaCheckSer);
                        addViaCheckser(viaCheckSer);
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public static LongDistanceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (LongDistanceInfo) new LongDistanceInfo().mergeFrom(bArr);
            }

            public LongDistanceInfo addViaCheckser(ViaCheckSer viaCheckSer) {
                if (viaCheckSer == null) {
                    return this;
                }
                if (this.viaCheckser_.isEmpty()) {
                    this.viaCheckser_ = new ArrayList();
                }
                this.viaCheckser_.add(viaCheckSer);
                return this;
            }

            public LongDistanceInfo addViaCityInfo(ViaCityInfo viaCityInfo) {
                if (viaCityInfo == null) {
                    return this;
                }
                if (this.viaCityInfo_.isEmpty()) {
                    this.viaCityInfo_ = new ArrayList();
                }
                this.viaCityInfo_.add(viaCityInfo);
                return this;
            }

            public LongDistanceInfo addViaMainRoad(ViaMainRoad viaMainRoad) {
                if (viaMainRoad == null) {
                    return this;
                }
                if (this.viaMainRoad_.isEmpty()) {
                    this.viaMainRoad_ = new ArrayList();
                }
                this.viaMainRoad_.add(viaMainRoad);
                return this;
            }

            public LongDistanceInfo addViaService(ViaService viaService) {
                if (viaService == null) {
                    return this;
                }
                if (this.viaService_.isEmpty()) {
                    this.viaService_ = new ArrayList();
                }
                this.viaService_.add(viaService);
                return this;
            }

            public LongDistanceInfo clearViaCheckser() {
                this.viaCheckser_ = Collections.EMPTY_LIST;
                return this;
            }

            public LongDistanceInfo clearViaCityInfo() {
                this.viaCityInfo_ = Collections.EMPTY_LIST;
                return this;
            }

            public LongDistanceInfo clearViaMainRoad() {
                this.viaMainRoad_ = Collections.EMPTY_LIST;
                return this;
            }

            public LongDistanceInfo clearViaService() {
                this.viaService_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public ViaCheckSer getViaCheckser(int i9) {
                return this.viaCheckser_.get(i9);
            }

            public int getViaCheckserCount() {
                return this.viaCheckser_.size();
            }

            public List<ViaCheckSer> getViaCheckserList() {
                return this.viaCheckser_;
            }

            public ViaCityInfo getViaCityInfo(int i9) {
                return this.viaCityInfo_.get(i9);
            }

            public int getViaCityInfoCount() {
                return this.viaCityInfo_.size();
            }

            public List<ViaCityInfo> getViaCityInfoList() {
                return this.viaCityInfo_;
            }

            public ViaMainRoad getViaMainRoad(int i9) {
                return this.viaMainRoad_.get(i9);
            }

            public int getViaMainRoadCount() {
                return this.viaMainRoad_.size();
            }

            public List<ViaMainRoad> getViaMainRoadList() {
                return this.viaMainRoad_;
            }

            public ViaService getViaService(int i9) {
                return this.viaService_.get(i9);
            }

            public int getViaServiceCount() {
                return this.viaService_.size();
            }

            public List<ViaService> getViaServiceList() {
                return this.viaService_;
            }

            public LongDistanceInfo setViaCheckser(int i9, ViaCheckSer viaCheckSer) {
                if (viaCheckSer == null) {
                    return this;
                }
                this.viaCheckser_.set(i9, viaCheckSer);
                return this;
            }

            public LongDistanceInfo setViaCityInfo(int i9, ViaCityInfo viaCityInfo) {
                if (viaCityInfo == null) {
                    return this;
                }
                this.viaCityInfo_.set(i9, viaCityInfo);
                return this;
            }

            public LongDistanceInfo setViaMainRoad(int i9, ViaMainRoad viaMainRoad) {
                if (viaMainRoad == null) {
                    return this;
                }
                this.viaMainRoad_.set(i9, viaMainRoad);
                return this;
            }

            public LongDistanceInfo setViaService(int i9, ViaService viaService) {
                if (viaService == null) {
                    return this;
                }
                this.viaService_.set(i9, viaService);
                return this;
            }

            public LongDistanceInfo() {
                List list = Collections.EMPTY_LIST;
                this.viaCityInfo_ = list;
                this.viaMainRoad_ = list;
                this.viaService_ = list;
                this.viaCheckser_ = list;
                this.cachedSize = -1;
            }

            public final LongDistanceInfo clear() {
                clearViaCityInfo();
                clearViaMainRoad();
                clearViaService();
                clearViaCheckser();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                Iterator<ViaCityInfo> it = getViaCityInfoList().iterator();
                int iX = 0;
                while (it.hasNext()) {
                    iX += CodedOutputStreamMicro.x(1, it.next());
                }
                Iterator<ViaMainRoad> it2 = getViaMainRoadList().iterator();
                while (it2.hasNext()) {
                    iX += CodedOutputStreamMicro.x(2, it2.next());
                }
                Iterator<ViaService> it3 = getViaServiceList().iterator();
                while (it3.hasNext()) {
                    iX += CodedOutputStreamMicro.x(3, it3.next());
                }
                Iterator<ViaCheckSer> it4 = getViaCheckserList().iterator();
                while (it4.hasNext()) {
                    iX += CodedOutputStreamMicro.x(4, it4.next());
                }
                this.cachedSize = iX;
                return iX;
            }

            public final boolean isInitialized() {
                Iterator<ViaCityInfo> it = getViaCityInfoList().iterator();
                while (it.hasNext()) {
                    if (!it.next().isInitialized()) {
                        return false;
                    }
                }
                Iterator<ViaMainRoad> it2 = getViaMainRoadList().iterator();
                while (it2.hasNext()) {
                    if (!it2.next().isInitialized()) {
                        return false;
                    }
                }
                Iterator<ViaService> it3 = getViaServiceList().iterator();
                while (it3.hasNext()) {
                    if (!it3.next().isInitialized()) {
                        return false;
                    }
                }
                Iterator<ViaCheckSer> it4 = getViaCheckserList().iterator();
                while (it4.hasNext()) {
                    if (!it4.next().isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<ViaCityInfo> it = getViaCityInfoList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.v0(1, it.next());
                }
                Iterator<ViaMainRoad> it2 = getViaMainRoadList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.v0(2, it2.next());
                }
                Iterator<ViaService> it3 = getViaServiceList().iterator();
                while (it3.hasNext()) {
                    codedOutputStreamMicro.v0(3, it3.next());
                }
                Iterator<ViaCheckSer> it4 = getViaCheckserList().iterator();
                while (it4.hasNext()) {
                    codedOutputStreamMicro.v0(4, it4.next());
                }
            }
        }

        public static final class Point extends c {
            public static final int X_FIELD_NUMBER = 1;
            public static final int Y_FIELD_NUMBER = 2;
            private boolean hasX;
            private boolean hasY;

            /* renamed from: x_ */
            private double f8445x_ = 0.0d;

            /* renamed from: y_ */
            private double f8446y_ = 0.0d;
            private int cachedSize = -1;

            public static Point parseFrom(b bVar) throws IOException {
                return new Point().m26779mergeFrom(bVar);
            }

            public Point clearX() {
                this.hasX = false;
                this.f8445x_ = 0.0d;
                return this;
            }

            public Point clearY() {
                this.hasY = false;
                this.f8446y_ = 0.0d;
                return this;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Point m26779mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 9) {
                        setX(bVar.m());
                    } else if (iH == 17) {
                        setY(bVar.m());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public Point setX(double d10) {
                this.hasX = true;
                this.f8445x_ = d10;
                return this;
            }

            public Point setY(double d10) {
                this.hasY = true;
                this.f8446y_ = d10;
                return this;
            }

            public static Point parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Point) new Point().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public double getX() {
                return this.f8445x_;
            }

            public double getY() {
                return this.f8446y_;
            }

            public boolean hasX() {
                return this.hasX;
            }

            public boolean hasY() {
                return this.hasY;
            }

            public final boolean isInitialized() {
                return this.hasX && this.hasY;
            }

            public final Point clear() {
                clearX();
                clearY();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iH;
                if (hasX()) {
                    iH = CodedOutputStreamMicro.h(1, getX());
                } else {
                    iH = 0;
                }
                if (hasY()) {
                    iH += CodedOutputStreamMicro.h(2, getY());
                }
                this.cachedSize = iH;
                return iH;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasX()) {
                    codedOutputStreamMicro.f0(1, getX());
                }
                if (hasY()) {
                    codedOutputStreamMicro.f0(2, getY());
                }
            }
        }

        public static final class Routes extends c {
            public static final int CAMERA_INFO_FIELD_NUMBER = 28;
            public static final int CARROUTEPLANPREFERAVOIDJAM = 16;
            public static final int CARROUTEPLANPREFERCARNUM = 32;
            public static final int CARROUTEPLANPREFERDEFAULT = 1;
            public static final int CARROUTEPLANPREFERHIGHWAY = 2;
            public static final int CARROUTEPLANPREFERINVALID = 0;
            public static final int CARROUTEPLANPREFERNOHIGHWAY = 4;
            public static final int CARROUTEPLANPREFERNOTOLL = 8;
            public static final int CAR_PREFER_ARRAY_FIELD_NUMBER = 12;
            public static final int CONGESTION_LENGTH_FIELD_NUMBER = 9;
            public static final int DESC_FIELD_NUMBER = 1;
            public static final int DESC_INFO_FIELD_NUMBER = 23;
            public static final int HIT_CAR_RULES_FIELD_NUMBER = 18;
            public static final int IS_COLLECTED_FIELD_NUMBER = 22;
            public static final int IS_RP_BYPART_FIELD_NUMBER = 20;
            public static final int LEGS_FIELD_NUMBER = 3;
            public static final int LIGHT_NUM_FIELD_NUMBER = 7;
            public static final int MAIN_ROADS_FIELD_NUMBER = 5;
            public static final int MRSL_FIELD_NUMBER = 2;
            public static final int NE_LIST_PAGE_PANEL_FIELD_NUMBER = 30;
            public static final int NE_PANEL_INFO_FIELD_NUMBER = 25;
            public static final int NE_ROUTE_LABEL_FIELD_NUMBER = 32;
            public static final int OIL_TOLL_FIELD_NUMBER = 24;
            public static final int ROUTE_DESC_FIELD_NUMBER = 16;
            public static final int ROUTE_EVENT_FIELD_NUMBER = 27;
            public static final int ROUTE_LABEL_DESC_FIELD_NUMBER = 31;
            public static final int ROUTE_LABEL_FIELD_NUMBER = 26;
            public static final int ROUTE_LABEL_NAME_FIELD_NUMBER = 13;
            public static final int ROUTE_LABEL_TIPS_FIELD_NUMBER = 14;
            public static final int ROUTE_MD5_FIELD_NUMBER = 17;
            public static final int ROUTE_UNIQ_ID_FIELD_NUMBER = 21;
            public static final int STREET_VIEW_FIELD_NUMBER = 29;
            public static final int TAB_FIELD_NUMBER = 10;
            public static final int TAX_PRICE_FIELD_NUMBER = 19;
            public static final int TOLL_FIELD_NUMBER = 6;
            public static final int TRAFFIC_CONDITION_FIELD_NUMBER = 4;
            public static final int TRANS_ROUTE_TAG_INFO_FIELD_NUMBER = 33;
            public static final int UGC_TIPS_FIELD_NUMBER = 15;
            public static final int WAITING_TIME_FIELD_NUMBER = 8;
            public static final int WHOLE_CONDITION_FIELD_NUMBER = 11;
            private int cachedSize;
            private List<CameraInfo> cameraInfo_;
            private CarPreferInfoArray carPreferArray_;
            private int congestionLength_;
            private DescribeInfo descInfo_;
            private boolean hasCarPreferArray;
            private boolean hasCongestionLength;
            private boolean hasDesc;
            private boolean hasDescInfo;
            private boolean hasIsCollected;
            private boolean hasIsRpBypart;
            private boolean hasLightNum;
            private boolean hasMainRoads;
            private boolean hasMrsl;
            private boolean hasNeRouteLabel;
            private boolean hasOilToll;
            private boolean hasRouteDesc;
            private boolean hasRouteLabel;
            private boolean hasRouteLabelDesc;
            private boolean hasRouteLabelName;
            private boolean hasRouteLabelTips;
            private boolean hasRouteMd5;
            private boolean hasRouteUniqId;
            private boolean hasStreetView;
            private boolean hasTab;
            private boolean hasTaxPrice;
            private boolean hasToll;
            private boolean hasTrafficCondition;
            private boolean hasUgcTips;
            private boolean hasWaitingTime;
            private boolean hasWholeCondition;
            private List<String> hitCarRules_;
            private int isCollected_;
            private int isRpBypart_;
            private List<Legs> legs_;
            private int lightNum_;
            private String mainRoads_;
            private List<NEPanelInfo> neListPagePanel_;
            private List<NEPanelInfo> nePanelInfo_;
            private NETransRouteLabel neRouteLabel_;
            private int oilToll_;
            private String routeDesc_;
            private List<RouteEvent> routeEvent_;
            private String routeLabelDesc_;
            private String routeLabelName_;
            private String routeLabelTips_;
            private RouteLabelInfo routeLabel_;
            private String routeMd5_;
            private String routeUniqId_;
            private DstStreetView streetView_;
            private String tab_;
            private String taxPrice_;
            private int toll_;
            private int trafficCondition_;
            private List<RouteLabelUnit> transRouteTagInfo_;
            private String ugcTips_;
            private String waitingTime_;
            private WholeCondition wholeCondition_;
            private String desc_ = "";
            private String mrsl_ = "";

            public static final class CameraInfo extends c {
                public static final int DIST_FIELD_NUMBER = 2;
                public static final int ICON_ID_FIELD_NUMBER = 5;
                public static final int POS_FIELD_NUMBER = 3;
                public static final int PRIORITY_FIELD_NUMBER = 4;
                public static final int SPEED_LIMIT_FIELD_NUMBER = 6;
                public static final int TYPE_FIELD_NUMBER = 1;
                private boolean hasDist;
                private boolean hasIconId;
                private boolean hasPos;
                private boolean hasPriority;
                private boolean hasSpeedLimit;
                private boolean hasType;
                private int type_ = 0;
                private int dist_ = 0;
                private Point pos_ = null;
                private int priority_ = 0;
                private int iconId_ = 0;
                private int speedLimit_ = 0;
                private int cachedSize = -1;

                public static CameraInfo parseFrom(b bVar) throws IOException {
                    return new CameraInfo().m26781mergeFrom(bVar);
                }

                public CameraInfo clearDist() {
                    this.hasDist = false;
                    this.dist_ = 0;
                    return this;
                }

                public CameraInfo clearIconId() {
                    this.hasIconId = false;
                    this.iconId_ = 0;
                    return this;
                }

                public CameraInfo clearPos() {
                    this.hasPos = false;
                    this.pos_ = null;
                    return this;
                }

                public CameraInfo clearPriority() {
                    this.hasPriority = false;
                    this.priority_ = 0;
                    return this;
                }

                public CameraInfo clearSpeedLimit() {
                    this.hasSpeedLimit = false;
                    this.speedLimit_ = 0;
                    return this;
                }

                public CameraInfo clearType() {
                    this.hasType = false;
                    this.type_ = 0;
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public CameraInfo m26781mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setType(bVar.s());
                        } else if (iH == 16) {
                            setDist(bVar.s());
                        } else if (iH == 26) {
                            Point point = new Point();
                            bVar.u(point);
                            setPos(point);
                        } else if (iH == 32) {
                            setPriority(bVar.s());
                        } else if (iH == 40) {
                            setIconId(bVar.s());
                        } else if (iH == 48) {
                            setSpeedLimit(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public CameraInfo setDist(int i9) {
                    this.hasDist = true;
                    this.dist_ = i9;
                    return this;
                }

                public CameraInfo setIconId(int i9) {
                    this.hasIconId = true;
                    this.iconId_ = i9;
                    return this;
                }

                public CameraInfo setPriority(int i9) {
                    this.hasPriority = true;
                    this.priority_ = i9;
                    return this;
                }

                public CameraInfo setSpeedLimit(int i9) {
                    this.hasSpeedLimit = true;
                    this.speedLimit_ = i9;
                    return this;
                }

                public CameraInfo setType(int i9) {
                    this.hasType = true;
                    this.type_ = i9;
                    return this;
                }

                public static CameraInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (CameraInfo) new CameraInfo().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getDist() {
                    return this.dist_;
                }

                public int getIconId() {
                    return this.iconId_;
                }

                public Point getPos() {
                    return this.pos_;
                }

                public int getPriority() {
                    return this.priority_;
                }

                public int getSpeedLimit() {
                    return this.speedLimit_;
                }

                public int getType() {
                    return this.type_;
                }

                public boolean hasDist() {
                    return this.hasDist;
                }

                public boolean hasIconId() {
                    return this.hasIconId;
                }

                public boolean hasPos() {
                    return this.hasPos;
                }

                public boolean hasPriority() {
                    return this.hasPriority;
                }

                public boolean hasSpeedLimit() {
                    return this.hasSpeedLimit;
                }

                public boolean hasType() {
                    return this.hasType;
                }

                public CameraInfo setPos(Point point) {
                    if (point == null) {
                        return clearPos();
                    }
                    this.hasPos = true;
                    this.pos_ = point;
                    return this;
                }

                public final CameraInfo clear() {
                    clearType();
                    clearDist();
                    clearPos();
                    clearPriority();
                    clearIconId();
                    clearSpeedLimit();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasType()) {
                        iT = CodedOutputStreamMicro.t(1, getType());
                    } else {
                        iT = 0;
                    }
                    if (hasDist()) {
                        iT += CodedOutputStreamMicro.t(2, getDist());
                    }
                    if (hasPos()) {
                        iT += CodedOutputStreamMicro.x(3, getPos());
                    }
                    if (hasPriority()) {
                        iT += CodedOutputStreamMicro.t(4, getPriority());
                    }
                    if (hasIconId()) {
                        iT += CodedOutputStreamMicro.t(5, getIconId());
                    }
                    if (hasSpeedLimit()) {
                        iT += CodedOutputStreamMicro.t(6, getSpeedLimit());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public final boolean isInitialized() {
                    if (hasPos() && !getPos().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasType()) {
                        codedOutputStreamMicro.r0(1, getType());
                    }
                    if (hasDist()) {
                        codedOutputStreamMicro.r0(2, getDist());
                    }
                    if (hasPos()) {
                        codedOutputStreamMicro.v0(3, getPos());
                    }
                    if (hasPriority()) {
                        codedOutputStreamMicro.r0(4, getPriority());
                    }
                    if (hasIconId()) {
                        codedOutputStreamMicro.r0(5, getIconId());
                    }
                    if (hasSpeedLimit()) {
                        codedOutputStreamMicro.r0(6, getSpeedLimit());
                    }
                }
            }

            public static final class CarPreferInfo extends c {
                public static final int CAR_PREFER_TAB_FIELD_NUMBER = 2;
                public static final int CAR_PREFER_VAL_FIELD_NUMBER = 1;
                private boolean hasCarPreferTab;
                private boolean hasCarPreferVal;
                private int carPreferVal_ = 0;
                private a carPreferTab_ = a.c;
                private int cachedSize = -1;

                public static CarPreferInfo parseFrom(b bVar) throws IOException {
                    return new CarPreferInfo().m26782mergeFrom(bVar);
                }

                public CarPreferInfo clearCarPreferTab() {
                    this.hasCarPreferTab = false;
                    this.carPreferTab_ = a.c;
                    return this;
                }

                public CarPreferInfo clearCarPreferVal() {
                    this.hasCarPreferVal = false;
                    this.carPreferVal_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public CarPreferInfo m26782mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setCarPreferVal(bVar.s());
                        } else if (iH == 18) {
                            setCarPreferTab(bVar.l());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public CarPreferInfo setCarPreferTab(a aVar) {
                    this.hasCarPreferTab = true;
                    this.carPreferTab_ = aVar;
                    return this;
                }

                public CarPreferInfo setCarPreferVal(int i9) {
                    this.hasCarPreferVal = true;
                    this.carPreferVal_ = i9;
                    return this;
                }

                public static CarPreferInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (CarPreferInfo) new CarPreferInfo().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public a getCarPreferTab() {
                    return this.carPreferTab_;
                }

                public int getCarPreferVal() {
                    return this.carPreferVal_;
                }

                public boolean hasCarPreferTab() {
                    return this.hasCarPreferTab;
                }

                public boolean hasCarPreferVal() {
                    return this.hasCarPreferVal;
                }

                public final CarPreferInfo clear() {
                    clearCarPreferVal();
                    clearCarPreferTab();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iF;
                    if (hasCarPreferVal()) {
                        iF = CodedOutputStreamMicro.t(1, getCarPreferVal());
                    } else {
                        iF = 0;
                    }
                    if (hasCarPreferTab()) {
                        iF += CodedOutputStreamMicro.f(2, getCarPreferTab());
                    }
                    this.cachedSize = iF;
                    return iF;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCarPreferVal()) {
                        codedOutputStreamMicro.r0(1, getCarPreferVal());
                    }
                    if (hasCarPreferTab()) {
                        codedOutputStreamMicro.d0(2, getCarPreferTab());
                    }
                }
            }

            public static final class CarPreferInfoArray extends c {
                public static final int CAR_CITY_CODE_FIELD_NUMBER = 2;
                public static final int CAR_INFO_ARRAY_FIELD_NUMBER = 1;
                public static final int LOCAL_ENABLE_TIPS_FIELD_NUMBER = 3;
                private boolean hasCarCityCode;
                private boolean hasLocalEnableTips;
                private List<CarPreferInfo> carInfoArray_ = Collections.EMPTY_LIST;
                private int carCityCode_ = -1;
                private a localEnableTips_ = a.c;
                private int cachedSize = -1;

                public static CarPreferInfoArray parseFrom(b bVar) throws IOException {
                    return new CarPreferInfoArray().m26783mergeFrom(bVar);
                }

                public CarPreferInfoArray clearCarCityCode() {
                    this.hasCarCityCode = false;
                    this.carCityCode_ = -1;
                    return this;
                }

                public CarPreferInfoArray clearLocalEnableTips() {
                    this.hasLocalEnableTips = false;
                    this.localEnableTips_ = a.c;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public CarPreferInfoArray m26783mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            CarPreferInfo carPreferInfo = new CarPreferInfo();
                            bVar.u(carPreferInfo);
                            addCarInfoArray(carPreferInfo);
                        } else if (iH == 16) {
                            setCarCityCode(bVar.s());
                        } else if (iH == 26) {
                            setLocalEnableTips(bVar.l());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public CarPreferInfoArray setCarCityCode(int i9) {
                    this.hasCarCityCode = true;
                    this.carCityCode_ = i9;
                    return this;
                }

                public CarPreferInfoArray setLocalEnableTips(a aVar) {
                    this.hasLocalEnableTips = true;
                    this.localEnableTips_ = aVar;
                    return this;
                }

                public static CarPreferInfoArray parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (CarPreferInfoArray) new CarPreferInfoArray().mergeFrom(bArr);
                }

                public CarPreferInfoArray addCarInfoArray(CarPreferInfo carPreferInfo) {
                    if (carPreferInfo == null) {
                        return this;
                    }
                    if (this.carInfoArray_.isEmpty()) {
                        this.carInfoArray_ = new ArrayList();
                    }
                    this.carInfoArray_.add(carPreferInfo);
                    return this;
                }

                public CarPreferInfoArray clearCarInfoArray() {
                    this.carInfoArray_ = Collections.EMPTY_LIST;
                    return this;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getCarCityCode() {
                    return this.carCityCode_;
                }

                public CarPreferInfo getCarInfoArray(int i9) {
                    return this.carInfoArray_.get(i9);
                }

                public int getCarInfoArrayCount() {
                    return this.carInfoArray_.size();
                }

                public List<CarPreferInfo> getCarInfoArrayList() {
                    return this.carInfoArray_;
                }

                public a getLocalEnableTips() {
                    return this.localEnableTips_;
                }

                public boolean hasCarCityCode() {
                    return this.hasCarCityCode;
                }

                public boolean hasLocalEnableTips() {
                    return this.hasLocalEnableTips;
                }

                public CarPreferInfoArray setCarInfoArray(int i9, CarPreferInfo carPreferInfo) {
                    if (carPreferInfo == null) {
                        return this;
                    }
                    this.carInfoArray_.set(i9, carPreferInfo);
                    return this;
                }

                public final CarPreferInfoArray clear() {
                    clearCarInfoArray();
                    clearCarCityCode();
                    clearLocalEnableTips();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    Iterator<CarPreferInfo> it = getCarInfoArrayList().iterator();
                    int iF = 0;
                    while (it.hasNext()) {
                        iF += CodedOutputStreamMicro.x(1, it.next());
                    }
                    if (hasCarCityCode()) {
                        iF += CodedOutputStreamMicro.t(2, getCarCityCode());
                    }
                    if (hasLocalEnableTips()) {
                        iF += CodedOutputStreamMicro.f(3, getLocalEnableTips());
                    }
                    this.cachedSize = iF;
                    return iF;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    Iterator<CarPreferInfo> it = getCarInfoArrayList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.v0(1, it.next());
                    }
                    if (hasCarCityCode()) {
                        codedOutputStreamMicro.r0(2, getCarCityCode());
                    }
                    if (hasLocalEnableTips()) {
                        codedOutputStreamMicro.d0(3, getLocalEnableTips());
                    }
                }
            }

            public static final class DescribeInfo extends c {
                public static final int ATTR_STR_FIELD_NUMBER = 2;
                public static final int LABEL_TYPE_FIELD_NUMBER = 1;
                public static final int POS_FIELD_NUMBER = 5;
                public static final int RC_STR_FIELD_NUMBER = 4;
                public static final int ROAD_STR_FIELD_NUMBER = 3;
                private boolean hasAttrStr;
                private boolean hasLabelType;
                private boolean hasPos;
                private boolean hasRcStr;
                private boolean hasRoadStr;
                private int labelType_ = 0;
                private String attrStr_ = "";
                private String roadStr_ = "";
                private String rcStr_ = "";
                private Point pos_ = null;
                private int cachedSize = -1;

                public static DescribeInfo parseFrom(b bVar) throws IOException {
                    return new DescribeInfo().m26784mergeFrom(bVar);
                }

                public DescribeInfo clearAttrStr() {
                    this.hasAttrStr = false;
                    this.attrStr_ = "";
                    return this;
                }

                public DescribeInfo clearLabelType() {
                    this.hasLabelType = false;
                    this.labelType_ = 0;
                    return this;
                }

                public DescribeInfo clearPos() {
                    this.hasPos = false;
                    this.pos_ = null;
                    return this;
                }

                public DescribeInfo clearRcStr() {
                    this.hasRcStr = false;
                    this.rcStr_ = "";
                    return this;
                }

                public DescribeInfo clearRoadStr() {
                    this.hasRoadStr = false;
                    this.roadStr_ = "";
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public DescribeInfo m26784mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setLabelType(bVar.s());
                        } else if (iH == 18) {
                            setAttrStr(bVar.G());
                        } else if (iH == 26) {
                            setRoadStr(bVar.G());
                        } else if (iH == 34) {
                            setRcStr(bVar.G());
                        } else if (iH == 42) {
                            Point point = new Point();
                            bVar.u(point);
                            setPos(point);
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public DescribeInfo setAttrStr(String str) {
                    this.hasAttrStr = true;
                    this.attrStr_ = str;
                    return this;
                }

                public DescribeInfo setLabelType(int i9) {
                    this.hasLabelType = true;
                    this.labelType_ = i9;
                    return this;
                }

                public DescribeInfo setRcStr(String str) {
                    this.hasRcStr = true;
                    this.rcStr_ = str;
                    return this;
                }

                public DescribeInfo setRoadStr(String str) {
                    this.hasRoadStr = true;
                    this.roadStr_ = str;
                    return this;
                }

                public static DescribeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (DescribeInfo) new DescribeInfo().mergeFrom(bArr);
                }

                public String getAttrStr() {
                    return this.attrStr_;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getLabelType() {
                    return this.labelType_;
                }

                public Point getPos() {
                    return this.pos_;
                }

                public String getRcStr() {
                    return this.rcStr_;
                }

                public String getRoadStr() {
                    return this.roadStr_;
                }

                public boolean hasAttrStr() {
                    return this.hasAttrStr;
                }

                public boolean hasLabelType() {
                    return this.hasLabelType;
                }

                public boolean hasPos() {
                    return this.hasPos;
                }

                public boolean hasRcStr() {
                    return this.hasRcStr;
                }

                public boolean hasRoadStr() {
                    return this.hasRoadStr;
                }

                public DescribeInfo setPos(Point point) {
                    if (point == null) {
                        return clearPos();
                    }
                    this.hasPos = true;
                    this.pos_ = point;
                    return this;
                }

                public final DescribeInfo clear() {
                    clearLabelType();
                    clearAttrStr();
                    clearRoadStr();
                    clearRcStr();
                    clearPos();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iX;
                    if (hasLabelType()) {
                        iX = CodedOutputStreamMicro.t(1, getLabelType());
                    } else {
                        iX = 0;
                    }
                    if (hasAttrStr()) {
                        iX += CodedOutputStreamMicro.J(2, getAttrStr());
                    }
                    if (hasRoadStr()) {
                        iX += CodedOutputStreamMicro.J(3, getRoadStr());
                    }
                    if (hasRcStr()) {
                        iX += CodedOutputStreamMicro.J(4, getRcStr());
                    }
                    if (hasPos()) {
                        iX += CodedOutputStreamMicro.x(5, getPos());
                    }
                    this.cachedSize = iX;
                    return iX;
                }

                public final boolean isInitialized() {
                    if (hasPos() && !getPos().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasLabelType()) {
                        codedOutputStreamMicro.r0(1, getLabelType());
                    }
                    if (hasAttrStr()) {
                        codedOutputStreamMicro.N0(2, getAttrStr());
                    }
                    if (hasRoadStr()) {
                        codedOutputStreamMicro.N0(3, getRoadStr());
                    }
                    if (hasRcStr()) {
                        codedOutputStreamMicro.N0(4, getRcStr());
                    }
                    if (hasPos()) {
                        codedOutputStreamMicro.v0(5, getPos());
                    }
                }
            }

            public static final class DstStreetView extends c {
                public static final int IMAGE_TYPE_FIELD_NUMBER = 4;
                public static final int IMAGE_URL_FIELD_NUMBER = 3;
                public static final int POINT_FIELD_NUMBER = 2;
                public static final int STREET_VIEW_URL_FIELD_NUMBER = 1;
                private boolean hasImageType;
                private boolean hasImageUrl;
                private boolean hasPoint;
                private boolean hasStreetViewUrl;
                private String streetViewUrl_ = "";
                private Point point_ = null;
                private String imageUrl_ = "";
                private int imageType_ = 0;
                private int cachedSize = -1;

                public static DstStreetView parseFrom(b bVar) throws IOException {
                    return new DstStreetView().m26785mergeFrom(bVar);
                }

                public DstStreetView clearImageType() {
                    this.hasImageType = false;
                    this.imageType_ = 0;
                    return this;
                }

                public DstStreetView clearImageUrl() {
                    this.hasImageUrl = false;
                    this.imageUrl_ = "";
                    return this;
                }

                public DstStreetView clearPoint() {
                    this.hasPoint = false;
                    this.point_ = null;
                    return this;
                }

                public DstStreetView clearStreetViewUrl() {
                    this.hasStreetViewUrl = false;
                    this.streetViewUrl_ = "";
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public DstStreetView m26785mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setStreetViewUrl(bVar.G());
                        } else if (iH == 18) {
                            Point point = new Point();
                            bVar.u(point);
                            setPoint(point);
                        } else if (iH == 26) {
                            setImageUrl(bVar.G());
                        } else if (iH == 32) {
                            setImageType(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public DstStreetView setImageType(int i9) {
                    this.hasImageType = true;
                    this.imageType_ = i9;
                    return this;
                }

                public DstStreetView setImageUrl(String str) {
                    this.hasImageUrl = true;
                    this.imageUrl_ = str;
                    return this;
                }

                public DstStreetView setStreetViewUrl(String str) {
                    this.hasStreetViewUrl = true;
                    this.streetViewUrl_ = str;
                    return this;
                }

                public static DstStreetView parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (DstStreetView) new DstStreetView().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getImageType() {
                    return this.imageType_;
                }

                public String getImageUrl() {
                    return this.imageUrl_;
                }

                public Point getPoint() {
                    return this.point_;
                }

                public String getStreetViewUrl() {
                    return this.streetViewUrl_;
                }

                public boolean hasImageType() {
                    return this.hasImageType;
                }

                public boolean hasImageUrl() {
                    return this.hasImageUrl;
                }

                public boolean hasPoint() {
                    return this.hasPoint;
                }

                public boolean hasStreetViewUrl() {
                    return this.hasStreetViewUrl;
                }

                public DstStreetView setPoint(Point point) {
                    if (point == null) {
                        return clearPoint();
                    }
                    this.hasPoint = true;
                    this.point_ = point;
                    return this;
                }

                public final DstStreetView clear() {
                    clearStreetViewUrl();
                    clearPoint();
                    clearImageUrl();
                    clearImageType();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasStreetViewUrl()) {
                        iT = CodedOutputStreamMicro.J(1, getStreetViewUrl());
                    } else {
                        iT = 0;
                    }
                    if (hasPoint()) {
                        iT += CodedOutputStreamMicro.x(2, getPoint());
                    }
                    if (hasImageUrl()) {
                        iT += CodedOutputStreamMicro.J(3, getImageUrl());
                    }
                    if (hasImageType()) {
                        iT += CodedOutputStreamMicro.t(4, getImageType());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public final boolean isInitialized() {
                    if (hasPoint() && !getPoint().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasStreetViewUrl()) {
                        codedOutputStreamMicro.N0(1, getStreetViewUrl());
                    }
                    if (hasPoint()) {
                        codedOutputStreamMicro.v0(2, getPoint());
                    }
                    if (hasImageUrl()) {
                        codedOutputStreamMicro.N0(3, getImageUrl());
                    }
                    if (hasImageType()) {
                        codedOutputStreamMicro.r0(4, getImageType());
                    }
                }
            }

            public static final class Legs extends c {
                public static final int DISTANCE_FIELD_NUMBER = 1;
                public static final int DURATION_FIELD_NUMBER = 2;
                public static final int DURATION_INFO_FIELD_NUMBER = 5;
                public static final int DURATION_WHOLEDAY_FIELD_NUMBER = 6;
                public static final int MRSL_FIELD_NUMBER = 4;
                public static final int STEPIS_FIELD_NUMBER = 3;
                private boolean hasDistance;
                private boolean hasDuration;
                private boolean hasDurationInfo;
                private boolean hasDurationWholeday;
                private boolean hasMrsl;
                private int distance_ = 0;
                private int duration_ = 0;
                private List<Stepis> stepis_ = Collections.EMPTY_LIST;
                private String mrsl_ = "";
                private DurationInfo durationInfo_ = null;
                private DurationWholeday durationWholeday_ = null;
                private int cachedSize = -1;

                public static final class DurationInfo extends c {
                    public static final int INFOS_FIELD_NUMBER = 3;
                    public static final int INTERVAL_FIELD_NUMBER = 1;
                    public static final int TIMESTAMP_FIELD_NUMBER = 2;
                    private boolean hasInterval;
                    private boolean hasTimestamp;
                    private List<Infos> infos_ = Collections.EMPTY_LIST;
                    private int interval_ = 0;
                    private String timestamp_ = "";
                    private int cachedSize = -1;

                    public static final class Infos extends c {
                        public static final int DURATION_FIELD_NUMBER = 2;
                        public static final int INDEX_FIELD_NUMBER = 1;
                        private boolean hasDuration;
                        private boolean hasIndex;
                        private int index_ = 0;
                        private int duration_ = 0;
                        private int cachedSize = -1;

                        public static Infos parseFrom(b bVar) throws IOException {
                            return new Infos().m26788mergeFrom(bVar);
                        }

                        public Infos clearDuration() {
                            this.hasDuration = false;
                            this.duration_ = 0;
                            return this;
                        }

                        public Infos clearIndex() {
                            this.hasIndex = false;
                            this.index_ = 0;
                            return this;
                        }

                        public final boolean isInitialized() {
                            return true;
                        }

                        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                        public Infos m26788mergeFrom(b bVar) throws IOException {
                            while (true) {
                                int iH = bVar.H();
                                if (iH == 0) {
                                    break;
                                }
                                if (iH == 8) {
                                    setIndex(bVar.s());
                                } else if (iH == 16) {
                                    setDuration(bVar.s());
                                } else if (!parseUnknownField(bVar, iH)) {
                                    break;
                                }
                            }
                            return this;
                        }

                        public Infos setDuration(int i9) {
                            this.hasDuration = true;
                            this.duration_ = i9;
                            return this;
                        }

                        public Infos setIndex(int i9) {
                            this.hasIndex = true;
                            this.index_ = i9;
                            return this;
                        }

                        public static Infos parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                            return (Infos) new Infos().mergeFrom(bArr);
                        }

                        public int getCachedSize() {
                            if (this.cachedSize < 0) {
                                getSerializedSize();
                            }
                            return this.cachedSize;
                        }

                        public int getDuration() {
                            return this.duration_;
                        }

                        public int getIndex() {
                            return this.index_;
                        }

                        public boolean hasDuration() {
                            return this.hasDuration;
                        }

                        public boolean hasIndex() {
                            return this.hasIndex;
                        }

                        public final Infos clear() {
                            clearIndex();
                            clearDuration();
                            this.cachedSize = -1;
                            return this;
                        }

                        public int getSerializedSize() {
                            int iT;
                            if (hasIndex()) {
                                iT = CodedOutputStreamMicro.t(1, getIndex());
                            } else {
                                iT = 0;
                            }
                            if (hasDuration()) {
                                iT += CodedOutputStreamMicro.t(2, getDuration());
                            }
                            this.cachedSize = iT;
                            return iT;
                        }

                        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                            if (hasIndex()) {
                                codedOutputStreamMicro.r0(1, getIndex());
                            }
                            if (hasDuration()) {
                                codedOutputStreamMicro.r0(2, getDuration());
                            }
                        }
                    }

                    public static DurationInfo parseFrom(b bVar) throws IOException {
                        return new DurationInfo().m26787mergeFrom(bVar);
                    }

                    public DurationInfo clearInterval() {
                        this.hasInterval = false;
                        this.interval_ = 0;
                        return this;
                    }

                    public DurationInfo clearTimestamp() {
                        this.hasTimestamp = false;
                        this.timestamp_ = "";
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public DurationInfo m26787mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 8) {
                                setInterval(bVar.s());
                            } else if (iH == 18) {
                                setTimestamp(bVar.G());
                            } else if (iH == 26) {
                                Infos infos = new Infos();
                                bVar.u(infos);
                                addInfos(infos);
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public DurationInfo setInterval(int i9) {
                        this.hasInterval = true;
                        this.interval_ = i9;
                        return this;
                    }

                    public DurationInfo setTimestamp(String str) {
                        this.hasTimestamp = true;
                        this.timestamp_ = str;
                        return this;
                    }

                    public static DurationInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (DurationInfo) new DurationInfo().mergeFrom(bArr);
                    }

                    public DurationInfo addInfos(Infos infos) {
                        if (infos == null) {
                            return this;
                        }
                        if (this.infos_.isEmpty()) {
                            this.infos_ = new ArrayList();
                        }
                        this.infos_.add(infos);
                        return this;
                    }

                    public DurationInfo clearInfos() {
                        this.infos_ = Collections.EMPTY_LIST;
                        return this;
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public Infos getInfos(int i9) {
                        return this.infos_.get(i9);
                    }

                    public int getInfosCount() {
                        return this.infos_.size();
                    }

                    public List<Infos> getInfosList() {
                        return this.infos_;
                    }

                    public int getInterval() {
                        return this.interval_;
                    }

                    public String getTimestamp() {
                        return this.timestamp_;
                    }

                    public boolean hasInterval() {
                        return this.hasInterval;
                    }

                    public boolean hasTimestamp() {
                        return this.hasTimestamp;
                    }

                    public DurationInfo setInfos(int i9, Infos infos) {
                        if (infos == null) {
                            return this;
                        }
                        this.infos_.set(i9, infos);
                        return this;
                    }

                    public final DurationInfo clear() {
                        clearInfos();
                        clearInterval();
                        clearTimestamp();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iX;
                        if (hasInterval()) {
                            iX = CodedOutputStreamMicro.t(1, getInterval());
                        } else {
                            iX = 0;
                        }
                        if (hasTimestamp()) {
                            iX += CodedOutputStreamMicro.J(2, getTimestamp());
                        }
                        Iterator<Infos> it = getInfosList().iterator();
                        while (it.hasNext()) {
                            iX += CodedOutputStreamMicro.x(3, it.next());
                        }
                        this.cachedSize = iX;
                        return iX;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasInterval()) {
                            codedOutputStreamMicro.r0(1, getInterval());
                        }
                        if (hasTimestamp()) {
                            codedOutputStreamMicro.N0(2, getTimestamp());
                        }
                        Iterator<Infos> it = getInfosList().iterator();
                        while (it.hasNext()) {
                            codedOutputStreamMicro.v0(3, it.next());
                        }
                    }
                }

                public static final class DurationWholeday extends c {
                    public static final int INFOS_FIELD_NUMBER = 3;
                    public static final int INTERVAL_FIELD_NUMBER = 1;
                    public static final int TIMESTAMP_FIELD_NUMBER = 2;
                    private boolean hasInterval;
                    private boolean hasTimestamp;
                    private List<Infos> infos_ = Collections.EMPTY_LIST;
                    private int interval_ = 0;
                    private String timestamp_ = "";
                    private int cachedSize = -1;

                    public static final class Infos extends c {
                        public static final int DURATION_FIELD_NUMBER = 2;
                        public static final int INDEX_FIELD_NUMBER = 1;
                        private boolean hasDuration;
                        private boolean hasIndex;
                        private int index_ = 0;
                        private int duration_ = 0;
                        private int cachedSize = -1;

                        public static Infos parseFrom(b bVar) throws IOException {
                            return new Infos().m26790mergeFrom(bVar);
                        }

                        public Infos clearDuration() {
                            this.hasDuration = false;
                            this.duration_ = 0;
                            return this;
                        }

                        public Infos clearIndex() {
                            this.hasIndex = false;
                            this.index_ = 0;
                            return this;
                        }

                        public final boolean isInitialized() {
                            return true;
                        }

                        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                        public Infos m26790mergeFrom(b bVar) throws IOException {
                            while (true) {
                                int iH = bVar.H();
                                if (iH == 0) {
                                    break;
                                }
                                if (iH == 8) {
                                    setIndex(bVar.s());
                                } else if (iH == 16) {
                                    setDuration(bVar.s());
                                } else if (!parseUnknownField(bVar, iH)) {
                                    break;
                                }
                            }
                            return this;
                        }

                        public Infos setDuration(int i9) {
                            this.hasDuration = true;
                            this.duration_ = i9;
                            return this;
                        }

                        public Infos setIndex(int i9) {
                            this.hasIndex = true;
                            this.index_ = i9;
                            return this;
                        }

                        public static Infos parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                            return (Infos) new Infos().mergeFrom(bArr);
                        }

                        public int getCachedSize() {
                            if (this.cachedSize < 0) {
                                getSerializedSize();
                            }
                            return this.cachedSize;
                        }

                        public int getDuration() {
                            return this.duration_;
                        }

                        public int getIndex() {
                            return this.index_;
                        }

                        public boolean hasDuration() {
                            return this.hasDuration;
                        }

                        public boolean hasIndex() {
                            return this.hasIndex;
                        }

                        public final Infos clear() {
                            clearIndex();
                            clearDuration();
                            this.cachedSize = -1;
                            return this;
                        }

                        public int getSerializedSize() {
                            int iT;
                            if (hasIndex()) {
                                iT = CodedOutputStreamMicro.t(1, getIndex());
                            } else {
                                iT = 0;
                            }
                            if (hasDuration()) {
                                iT += CodedOutputStreamMicro.t(2, getDuration());
                            }
                            this.cachedSize = iT;
                            return iT;
                        }

                        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                            if (hasIndex()) {
                                codedOutputStreamMicro.r0(1, getIndex());
                            }
                            if (hasDuration()) {
                                codedOutputStreamMicro.r0(2, getDuration());
                            }
                        }
                    }

                    public static DurationWholeday parseFrom(b bVar) throws IOException {
                        return new DurationWholeday().m26789mergeFrom(bVar);
                    }

                    public DurationWholeday clearInterval() {
                        this.hasInterval = false;
                        this.interval_ = 0;
                        return this;
                    }

                    public DurationWholeday clearTimestamp() {
                        this.hasTimestamp = false;
                        this.timestamp_ = "";
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public DurationWholeday m26789mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 8) {
                                setInterval(bVar.s());
                            } else if (iH == 18) {
                                setTimestamp(bVar.G());
                            } else if (iH == 26) {
                                Infos infos = new Infos();
                                bVar.u(infos);
                                addInfos(infos);
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public DurationWholeday setInterval(int i9) {
                        this.hasInterval = true;
                        this.interval_ = i9;
                        return this;
                    }

                    public DurationWholeday setTimestamp(String str) {
                        this.hasTimestamp = true;
                        this.timestamp_ = str;
                        return this;
                    }

                    public static DurationWholeday parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (DurationWholeday) new DurationWholeday().mergeFrom(bArr);
                    }

                    public DurationWholeday addInfos(Infos infos) {
                        if (infos == null) {
                            return this;
                        }
                        if (this.infos_.isEmpty()) {
                            this.infos_ = new ArrayList();
                        }
                        this.infos_.add(infos);
                        return this;
                    }

                    public DurationWholeday clearInfos() {
                        this.infos_ = Collections.EMPTY_LIST;
                        return this;
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public Infos getInfos(int i9) {
                        return this.infos_.get(i9);
                    }

                    public int getInfosCount() {
                        return this.infos_.size();
                    }

                    public List<Infos> getInfosList() {
                        return this.infos_;
                    }

                    public int getInterval() {
                        return this.interval_;
                    }

                    public String getTimestamp() {
                        return this.timestamp_;
                    }

                    public boolean hasInterval() {
                        return this.hasInterval;
                    }

                    public boolean hasTimestamp() {
                        return this.hasTimestamp;
                    }

                    public DurationWholeday setInfos(int i9, Infos infos) {
                        if (infos == null) {
                            return this;
                        }
                        this.infos_.set(i9, infos);
                        return this;
                    }

                    public final DurationWholeday clear() {
                        clearInfos();
                        clearInterval();
                        clearTimestamp();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iX;
                        if (hasInterval()) {
                            iX = CodedOutputStreamMicro.t(1, getInterval());
                        } else {
                            iX = 0;
                        }
                        if (hasTimestamp()) {
                            iX += CodedOutputStreamMicro.J(2, getTimestamp());
                        }
                        Iterator<Infos> it = getInfosList().iterator();
                        while (it.hasNext()) {
                            iX += CodedOutputStreamMicro.x(3, it.next());
                        }
                        this.cachedSize = iX;
                        return iX;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasInterval()) {
                            codedOutputStreamMicro.r0(1, getInterval());
                        }
                        if (hasTimestamp()) {
                            codedOutputStreamMicro.N0(2, getTimestamp());
                        }
                        Iterator<Infos> it = getInfosList().iterator();
                        while (it.hasNext()) {
                            codedOutputStreamMicro.v0(3, it.next());
                        }
                    }
                }

                public static final class Stepis extends c {
                    public static final int N_FIELD_NUMBER = 1;
                    public static final int S_FIELD_NUMBER = 2;
                    private boolean hasN;
                    private boolean hasS;

                    /* renamed from: n_ */
                    private int f8447n_ = 0;

                    /* renamed from: s_ */
                    private int f8448s_ = 0;
                    private int cachedSize = -1;

                    public static Stepis parseFrom(b bVar) throws IOException {
                        return new Stepis().m26791mergeFrom(bVar);
                    }

                    public Stepis clearN() {
                        this.hasN = false;
                        this.f8447n_ = 0;
                        return this;
                    }

                    public Stepis clearS() {
                        this.hasS = false;
                        this.f8448s_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public Stepis m26791mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 8) {
                                setN(bVar.s());
                            } else if (iH == 16) {
                                setS(bVar.s());
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public Stepis setN(int i9) {
                        this.hasN = true;
                        this.f8447n_ = i9;
                        return this;
                    }

                    public Stepis setS(int i9) {
                        this.hasS = true;
                        this.f8448s_ = i9;
                        return this;
                    }

                    public static Stepis parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (Stepis) new Stepis().mergeFrom(bArr);
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getN() {
                        return this.f8447n_;
                    }

                    public int getS() {
                        return this.f8448s_;
                    }

                    public boolean hasN() {
                        return this.hasN;
                    }

                    public boolean hasS() {
                        return this.hasS;
                    }

                    public final Stepis clear() {
                        clearN();
                        clearS();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iT;
                        if (hasN()) {
                            iT = CodedOutputStreamMicro.t(1, getN());
                        } else {
                            iT = 0;
                        }
                        if (hasS()) {
                            iT += CodedOutputStreamMicro.t(2, getS());
                        }
                        this.cachedSize = iT;
                        return iT;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasN()) {
                            codedOutputStreamMicro.r0(1, getN());
                        }
                        if (hasS()) {
                            codedOutputStreamMicro.r0(2, getS());
                        }
                    }
                }

                public static Legs parseFrom(b bVar) throws IOException {
                    return new Legs().m26786mergeFrom(bVar);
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

                public Legs clearDurationInfo() {
                    this.hasDurationInfo = false;
                    this.durationInfo_ = null;
                    return this;
                }

                public Legs clearDurationWholeday() {
                    this.hasDurationWholeday = false;
                    this.durationWholeday_ = null;
                    return this;
                }

                public Legs clearMrsl() {
                    this.hasMrsl = false;
                    this.mrsl_ = "";
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public Legs m26786mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setDistance(bVar.s());
                        } else if (iH == 16) {
                            setDuration(bVar.s());
                        } else if (iH == 26) {
                            Stepis stepis = new Stepis();
                            bVar.u(stepis);
                            addStepis(stepis);
                        } else if (iH == 34) {
                            setMrsl(bVar.G());
                        } else if (iH == 42) {
                            DurationInfo durationInfo = new DurationInfo();
                            bVar.u(durationInfo);
                            setDurationInfo(durationInfo);
                        } else if (iH == 50) {
                            DurationWholeday durationWholeday = new DurationWholeday();
                            bVar.u(durationWholeday);
                            setDurationWholeday(durationWholeday);
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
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

                public Legs setMrsl(String str) {
                    this.hasMrsl = true;
                    this.mrsl_ = str;
                    return this;
                }

                public static Legs parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Legs) new Legs().mergeFrom(bArr);
                }

                public Legs addStepis(Stepis stepis) {
                    if (stepis == null) {
                        return this;
                    }
                    if (this.stepis_.isEmpty()) {
                        this.stepis_ = new ArrayList();
                    }
                    this.stepis_.add(stepis);
                    return this;
                }

                public Legs clearStepis() {
                    this.stepis_ = Collections.EMPTY_LIST;
                    return this;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getDistance() {
                    return this.distance_;
                }

                public int getDuration() {
                    return this.duration_;
                }

                public DurationInfo getDurationInfo() {
                    return this.durationInfo_;
                }

                public DurationWholeday getDurationWholeday() {
                    return this.durationWholeday_;
                }

                public String getMrsl() {
                    return this.mrsl_;
                }

                public Stepis getStepis(int i9) {
                    return this.stepis_.get(i9);
                }

                public int getStepisCount() {
                    return this.stepis_.size();
                }

                public List<Stepis> getStepisList() {
                    return this.stepis_;
                }

                public boolean hasDistance() {
                    return this.hasDistance;
                }

                public boolean hasDuration() {
                    return this.hasDuration;
                }

                public boolean hasDurationInfo() {
                    return this.hasDurationInfo;
                }

                public boolean hasDurationWholeday() {
                    return this.hasDurationWholeday;
                }

                public boolean hasMrsl() {
                    return this.hasMrsl;
                }

                public Legs setDurationInfo(DurationInfo durationInfo) {
                    if (durationInfo == null) {
                        return clearDurationInfo();
                    }
                    this.hasDurationInfo = true;
                    this.durationInfo_ = durationInfo;
                    return this;
                }

                public Legs setDurationWholeday(DurationWholeday durationWholeday) {
                    if (durationWholeday == null) {
                        return clearDurationWholeday();
                    }
                    this.hasDurationWholeday = true;
                    this.durationWholeday_ = durationWholeday;
                    return this;
                }

                public Legs setStepis(int i9, Stepis stepis) {
                    if (stepis == null) {
                        return this;
                    }
                    this.stepis_.set(i9, stepis);
                    return this;
                }

                public final Legs clear() {
                    clearDistance();
                    clearDuration();
                    clearStepis();
                    clearMrsl();
                    clearDurationInfo();
                    clearDurationWholeday();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iX;
                    if (hasDistance()) {
                        iX = CodedOutputStreamMicro.t(1, getDistance());
                    } else {
                        iX = 0;
                    }
                    if (hasDuration()) {
                        iX += CodedOutputStreamMicro.t(2, getDuration());
                    }
                    Iterator<Stepis> it = getStepisList().iterator();
                    while (it.hasNext()) {
                        iX += CodedOutputStreamMicro.x(3, it.next());
                    }
                    if (hasMrsl()) {
                        iX += CodedOutputStreamMicro.J(4, getMrsl());
                    }
                    if (hasDurationInfo()) {
                        iX += CodedOutputStreamMicro.x(5, getDurationInfo());
                    }
                    if (hasDurationWholeday()) {
                        iX += CodedOutputStreamMicro.x(6, getDurationWholeday());
                    }
                    this.cachedSize = iX;
                    return iX;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasDistance()) {
                        codedOutputStreamMicro.r0(1, getDistance());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.r0(2, getDuration());
                    }
                    Iterator<Stepis> it = getStepisList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.v0(3, it.next());
                    }
                    if (hasMrsl()) {
                        codedOutputStreamMicro.N0(4, getMrsl());
                    }
                    if (hasDurationInfo()) {
                        codedOutputStreamMicro.v0(5, getDurationInfo());
                    }
                    if (hasDurationWholeday()) {
                        codedOutputStreamMicro.v0(6, getDurationWholeday());
                    }
                }
            }

            public static final class NEPanelInfo extends c {
                public static final int ICON_TYPE_FIELD_NUMBER = 7;
                public static final int NE_COPYWRITING_FIELD_NUMBER = 1;
                public static final int NE_JUMP_PAGE_INDEX_FIELD_NUMBER = 2;
                public static final int NE_JUMP_PAGE_URL_FIELD_NUMBER = 3;
                public static final int PATTERN_ID_FIELD_NUMBER = 5;
                public static final int SUB_CW_FIELD_NUMBER = 4;
                public static final int TAG_FIELD_NUMBER = 6;
                private boolean hasIconType;
                private boolean hasNeCopywriting;
                private boolean hasNeJumpPageIndex;
                private boolean hasNeJumpPageUrl;
                private boolean hasPatternId;
                private boolean hasSubCw;
                private boolean hasTag;
                private String neCopywriting_ = "";
                private int neJumpPageIndex_ = 0;
                private String neJumpPageUrl_ = "";
                private String subCw_ = "";
                private int patternId_ = 0;
                private int tag_ = 0;
                private int iconType_ = 0;
                private int cachedSize = -1;

                public static NEPanelInfo parseFrom(b bVar) throws IOException {
                    return new NEPanelInfo().m26792mergeFrom(bVar);
                }

                public NEPanelInfo clearIconType() {
                    this.hasIconType = false;
                    this.iconType_ = 0;
                    return this;
                }

                public NEPanelInfo clearNeCopywriting() {
                    this.hasNeCopywriting = false;
                    this.neCopywriting_ = "";
                    return this;
                }

                public NEPanelInfo clearNeJumpPageIndex() {
                    this.hasNeJumpPageIndex = false;
                    this.neJumpPageIndex_ = 0;
                    return this;
                }

                public NEPanelInfo clearNeJumpPageUrl() {
                    this.hasNeJumpPageUrl = false;
                    this.neJumpPageUrl_ = "";
                    return this;
                }

                public NEPanelInfo clearPatternId() {
                    this.hasPatternId = false;
                    this.patternId_ = 0;
                    return this;
                }

                public NEPanelInfo clearSubCw() {
                    this.hasSubCw = false;
                    this.subCw_ = "";
                    return this;
                }

                public NEPanelInfo clearTag() {
                    this.hasTag = false;
                    this.tag_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public NEPanelInfo m26792mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setNeCopywriting(bVar.G());
                        } else if (iH == 16) {
                            setNeJumpPageIndex(bVar.s());
                        } else if (iH == 26) {
                            setNeJumpPageUrl(bVar.G());
                        } else if (iH == 34) {
                            setSubCw(bVar.G());
                        } else if (iH == 40) {
                            setPatternId(bVar.s());
                        } else if (iH == 48) {
                            setTag(bVar.s());
                        } else if (iH == 56) {
                            setIconType(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public NEPanelInfo setIconType(int i9) {
                    this.hasIconType = true;
                    this.iconType_ = i9;
                    return this;
                }

                public NEPanelInfo setNeCopywriting(String str) {
                    this.hasNeCopywriting = true;
                    this.neCopywriting_ = str;
                    return this;
                }

                public NEPanelInfo setNeJumpPageIndex(int i9) {
                    this.hasNeJumpPageIndex = true;
                    this.neJumpPageIndex_ = i9;
                    return this;
                }

                public NEPanelInfo setNeJumpPageUrl(String str) {
                    this.hasNeJumpPageUrl = true;
                    this.neJumpPageUrl_ = str;
                    return this;
                }

                public NEPanelInfo setPatternId(int i9) {
                    this.hasPatternId = true;
                    this.patternId_ = i9;
                    return this;
                }

                public NEPanelInfo setSubCw(String str) {
                    this.hasSubCw = true;
                    this.subCw_ = str;
                    return this;
                }

                public NEPanelInfo setTag(int i9) {
                    this.hasTag = true;
                    this.tag_ = i9;
                    return this;
                }

                public static NEPanelInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (NEPanelInfo) new NEPanelInfo().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getIconType() {
                    return this.iconType_;
                }

                public String getNeCopywriting() {
                    return this.neCopywriting_;
                }

                public int getNeJumpPageIndex() {
                    return this.neJumpPageIndex_;
                }

                public String getNeJumpPageUrl() {
                    return this.neJumpPageUrl_;
                }

                public int getPatternId() {
                    return this.patternId_;
                }

                public String getSubCw() {
                    return this.subCw_;
                }

                public int getTag() {
                    return this.tag_;
                }

                public boolean hasIconType() {
                    return this.hasIconType;
                }

                public boolean hasNeCopywriting() {
                    return this.hasNeCopywriting;
                }

                public boolean hasNeJumpPageIndex() {
                    return this.hasNeJumpPageIndex;
                }

                public boolean hasNeJumpPageUrl() {
                    return this.hasNeJumpPageUrl;
                }

                public boolean hasPatternId() {
                    return this.hasPatternId;
                }

                public boolean hasSubCw() {
                    return this.hasSubCw;
                }

                public boolean hasTag() {
                    return this.hasTag;
                }

                public final NEPanelInfo clear() {
                    clearNeCopywriting();
                    clearNeJumpPageIndex();
                    clearNeJumpPageUrl();
                    clearSubCw();
                    clearPatternId();
                    clearTag();
                    clearIconType();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasNeCopywriting()) {
                        iT = CodedOutputStreamMicro.J(1, getNeCopywriting());
                    } else {
                        iT = 0;
                    }
                    if (hasNeJumpPageIndex()) {
                        iT += CodedOutputStreamMicro.t(2, getNeJumpPageIndex());
                    }
                    if (hasNeJumpPageUrl()) {
                        iT += CodedOutputStreamMicro.J(3, getNeJumpPageUrl());
                    }
                    if (hasSubCw()) {
                        iT += CodedOutputStreamMicro.J(4, getSubCw());
                    }
                    if (hasPatternId()) {
                        iT += CodedOutputStreamMicro.t(5, getPatternId());
                    }
                    if (hasTag()) {
                        iT += CodedOutputStreamMicro.t(6, getTag());
                    }
                    if (hasIconType()) {
                        iT += CodedOutputStreamMicro.t(7, getIconType());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasNeCopywriting()) {
                        codedOutputStreamMicro.N0(1, getNeCopywriting());
                    }
                    if (hasNeJumpPageIndex()) {
                        codedOutputStreamMicro.r0(2, getNeJumpPageIndex());
                    }
                    if (hasNeJumpPageUrl()) {
                        codedOutputStreamMicro.N0(3, getNeJumpPageUrl());
                    }
                    if (hasSubCw()) {
                        codedOutputStreamMicro.N0(4, getSubCw());
                    }
                    if (hasPatternId()) {
                        codedOutputStreamMicro.r0(5, getPatternId());
                    }
                    if (hasTag()) {
                        codedOutputStreamMicro.r0(6, getTag());
                    }
                    if (hasIconType()) {
                        codedOutputStreamMicro.r0(7, getIconType());
                    }
                }
            }

            public static final class NETransRouteLabel extends c {
                public static final int ICON_TYPE_FIELD_NUMBER = 1;
                private boolean hasIconType;
                private int iconType_ = 0;
                private int cachedSize = -1;

                public static NETransRouteLabel parseFrom(b bVar) throws IOException {
                    return new NETransRouteLabel().m26793mergeFrom(bVar);
                }

                public NETransRouteLabel clearIconType() {
                    this.hasIconType = false;
                    this.iconType_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public NETransRouteLabel m26793mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setIconType(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public NETransRouteLabel setIconType(int i9) {
                    this.hasIconType = true;
                    this.iconType_ = i9;
                    return this;
                }

                public static NETransRouteLabel parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (NETransRouteLabel) new NETransRouteLabel().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getIconType() {
                    return this.iconType_;
                }

                public boolean hasIconType() {
                    return this.hasIconType;
                }

                public final NETransRouteLabel clear() {
                    clearIconType();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasIconType()) {
                        iT = CodedOutputStreamMicro.t(1, getIconType());
                    } else {
                        iT = 0;
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasIconType()) {
                        codedOutputStreamMicro.r0(1, getIconType());
                    }
                }
            }

            public static final class RouteEvent extends c {
                public static final int CONTENT_FIELD_NUMBER = 6;
                public static final int EVENT_ID_FIELD_NUMBER = 2;
                public static final int EVENT_TYPE_FIELD_NUMBER = 1;
                public static final int PATTERN_ID_FIELD_NUMBER = 5;
                public static final int POS_FIELD_NUMBER = 3;
                public static final int ROOM_ID_FIELD_NUMBER = 7;
                public static final int WEIGHT_FIELD_NUMBER = 4;
                private boolean hasContent;
                private boolean hasEventId;
                private boolean hasEventType;
                private boolean hasPatternId;
                private boolean hasPos;
                private boolean hasRoomId;
                private boolean hasWeight;
                private int eventType_ = 0;
                private long eventId_ = 0;
                private Point pos_ = null;
                private int weight_ = 0;
                private int patternId_ = 0;
                private String content_ = "";
                private long roomId_ = 0;
                private int cachedSize = -1;

                public static RouteEvent parseFrom(b bVar) throws IOException {
                    return new RouteEvent().m26794mergeFrom(bVar);
                }

                public RouteEvent clearContent() {
                    this.hasContent = false;
                    this.content_ = "";
                    return this;
                }

                public RouteEvent clearEventId() {
                    this.hasEventId = false;
                    this.eventId_ = 0L;
                    return this;
                }

                public RouteEvent clearEventType() {
                    this.hasEventType = false;
                    this.eventType_ = 0;
                    return this;
                }

                public RouteEvent clearPatternId() {
                    this.hasPatternId = false;
                    this.patternId_ = 0;
                    return this;
                }

                public RouteEvent clearPos() {
                    this.hasPos = false;
                    this.pos_ = null;
                    return this;
                }

                public RouteEvent clearRoomId() {
                    this.hasRoomId = false;
                    this.roomId_ = 0L;
                    return this;
                }

                public RouteEvent clearWeight() {
                    this.hasWeight = false;
                    this.weight_ = 0;
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public RouteEvent m26794mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setEventType(bVar.s());
                        } else if (iH == 16) {
                            setEventId(bVar.t());
                        } else if (iH == 26) {
                            Point point = new Point();
                            bVar.u(point);
                            setPos(point);
                        } else if (iH == 32) {
                            setWeight(bVar.s());
                        } else if (iH == 40) {
                            setPatternId(bVar.s());
                        } else if (iH == 50) {
                            setContent(bVar.G());
                        } else if (iH == 56) {
                            setRoomId(bVar.t());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public RouteEvent setContent(String str) {
                    this.hasContent = true;
                    this.content_ = str;
                    return this;
                }

                public RouteEvent setEventId(long j9) {
                    this.hasEventId = true;
                    this.eventId_ = j9;
                    return this;
                }

                public RouteEvent setEventType(int i9) {
                    this.hasEventType = true;
                    this.eventType_ = i9;
                    return this;
                }

                public RouteEvent setPatternId(int i9) {
                    this.hasPatternId = true;
                    this.patternId_ = i9;
                    return this;
                }

                public RouteEvent setRoomId(long j9) {
                    this.hasRoomId = true;
                    this.roomId_ = j9;
                    return this;
                }

                public RouteEvent setWeight(int i9) {
                    this.hasWeight = true;
                    this.weight_ = i9;
                    return this;
                }

                public static RouteEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (RouteEvent) new RouteEvent().mergeFrom(bArr);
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

                public long getEventId() {
                    return this.eventId_;
                }

                public int getEventType() {
                    return this.eventType_;
                }

                public int getPatternId() {
                    return this.patternId_;
                }

                public Point getPos() {
                    return this.pos_;
                }

                public long getRoomId() {
                    return this.roomId_;
                }

                public int getWeight() {
                    return this.weight_;
                }

                public boolean hasContent() {
                    return this.hasContent;
                }

                public boolean hasEventId() {
                    return this.hasEventId;
                }

                public boolean hasEventType() {
                    return this.hasEventType;
                }

                public boolean hasPatternId() {
                    return this.hasPatternId;
                }

                public boolean hasPos() {
                    return this.hasPos;
                }

                public boolean hasRoomId() {
                    return this.hasRoomId;
                }

                public boolean hasWeight() {
                    return this.hasWeight;
                }

                public RouteEvent setPos(Point point) {
                    if (point == null) {
                        return clearPos();
                    }
                    this.hasPos = true;
                    this.pos_ = point;
                    return this;
                }

                public final RouteEvent clear() {
                    clearEventType();
                    clearEventId();
                    clearPos();
                    clearWeight();
                    clearPatternId();
                    clearContent();
                    clearRoomId();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iV;
                    if (hasEventType()) {
                        iV = CodedOutputStreamMicro.t(1, getEventType());
                    } else {
                        iV = 0;
                    }
                    if (hasEventId()) {
                        iV += CodedOutputStreamMicro.v(2, getEventId());
                    }
                    if (hasPos()) {
                        iV += CodedOutputStreamMicro.x(3, getPos());
                    }
                    if (hasWeight()) {
                        iV += CodedOutputStreamMicro.t(4, getWeight());
                    }
                    if (hasPatternId()) {
                        iV += CodedOutputStreamMicro.t(5, getPatternId());
                    }
                    if (hasContent()) {
                        iV += CodedOutputStreamMicro.J(6, getContent());
                    }
                    if (hasRoomId()) {
                        iV += CodedOutputStreamMicro.v(7, getRoomId());
                    }
                    this.cachedSize = iV;
                    return iV;
                }

                public final boolean isInitialized() {
                    if (hasPos() && !getPos().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasEventType()) {
                        codedOutputStreamMicro.r0(1, getEventType());
                    }
                    if (hasEventId()) {
                        codedOutputStreamMicro.t0(2, getEventId());
                    }
                    if (hasPos()) {
                        codedOutputStreamMicro.v0(3, getPos());
                    }
                    if (hasWeight()) {
                        codedOutputStreamMicro.r0(4, getWeight());
                    }
                    if (hasPatternId()) {
                        codedOutputStreamMicro.r0(5, getPatternId());
                    }
                    if (hasContent()) {
                        codedOutputStreamMicro.N0(6, getContent());
                    }
                    if (hasRoomId()) {
                        codedOutputStreamMicro.t0(7, getRoomId());
                    }
                }
            }

            public static final class RouteLabelInfo extends c {
                public static final int LABELS_FIELD_NUMBER = 1;
                private List<DynamicLabel> labels_ = Collections.EMPTY_LIST;
                private int cachedSize = -1;

                public static final class DynamicLabel extends c {
                    public static final int CONTENT_FIELD_NUMBER = 3;
                    public static final int LABEL_TYPE_FIELD_NUMBER = 2;
                    public static final int POS_FIELD_NUMBER = 4;
                    public static final int ROUTE_NO_FIELD_NUMBER = 1;
                    private boolean hasContent;
                    private boolean hasLabelType;
                    private boolean hasPos;
                    private boolean hasRouteNo;
                    private int routeNo_ = 0;
                    private int labelType_ = 0;
                    private String content_ = "";
                    private Point pos_ = null;
                    private int cachedSize = -1;

                    public static DynamicLabel parseFrom(b bVar) throws IOException {
                        return new DynamicLabel().m26796mergeFrom(bVar);
                    }

                    public DynamicLabel clearContent() {
                        this.hasContent = false;
                        this.content_ = "";
                        return this;
                    }

                    public DynamicLabel clearLabelType() {
                        this.hasLabelType = false;
                        this.labelType_ = 0;
                        return this;
                    }

                    public DynamicLabel clearPos() {
                        this.hasPos = false;
                        this.pos_ = null;
                        return this;
                    }

                    public DynamicLabel clearRouteNo() {
                        this.hasRouteNo = false;
                        this.routeNo_ = 0;
                        return this;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public DynamicLabel m26796mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 8) {
                                setRouteNo(bVar.s());
                            } else if (iH == 16) {
                                setLabelType(bVar.s());
                            } else if (iH == 26) {
                                setContent(bVar.G());
                            } else if (iH == 34) {
                                Point point = new Point();
                                bVar.u(point);
                                setPos(point);
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public DynamicLabel setContent(String str) {
                        this.hasContent = true;
                        this.content_ = str;
                        return this;
                    }

                    public DynamicLabel setLabelType(int i9) {
                        this.hasLabelType = true;
                        this.labelType_ = i9;
                        return this;
                    }

                    public DynamicLabel setRouteNo(int i9) {
                        this.hasRouteNo = true;
                        this.routeNo_ = i9;
                        return this;
                    }

                    public static DynamicLabel parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (DynamicLabel) new DynamicLabel().mergeFrom(bArr);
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

                    public int getLabelType() {
                        return this.labelType_;
                    }

                    public Point getPos() {
                        return this.pos_;
                    }

                    public int getRouteNo() {
                        return this.routeNo_;
                    }

                    public boolean hasContent() {
                        return this.hasContent;
                    }

                    public boolean hasLabelType() {
                        return this.hasLabelType;
                    }

                    public boolean hasPos() {
                        return this.hasPos;
                    }

                    public boolean hasRouteNo() {
                        return this.hasRouteNo;
                    }

                    public DynamicLabel setPos(Point point) {
                        if (point == null) {
                            return clearPos();
                        }
                        this.hasPos = true;
                        this.pos_ = point;
                        return this;
                    }

                    public final DynamicLabel clear() {
                        clearRouteNo();
                        clearLabelType();
                        clearContent();
                        clearPos();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iX;
                        if (hasRouteNo()) {
                            iX = CodedOutputStreamMicro.t(1, getRouteNo());
                        } else {
                            iX = 0;
                        }
                        if (hasLabelType()) {
                            iX += CodedOutputStreamMicro.t(2, getLabelType());
                        }
                        if (hasContent()) {
                            iX += CodedOutputStreamMicro.J(3, getContent());
                        }
                        if (hasPos()) {
                            iX += CodedOutputStreamMicro.x(4, getPos());
                        }
                        this.cachedSize = iX;
                        return iX;
                    }

                    public final boolean isInitialized() {
                        if (hasPos() && !getPos().isInitialized()) {
                            return false;
                        }
                        return true;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasRouteNo()) {
                            codedOutputStreamMicro.r0(1, getRouteNo());
                        }
                        if (hasLabelType()) {
                            codedOutputStreamMicro.r0(2, getLabelType());
                        }
                        if (hasContent()) {
                            codedOutputStreamMicro.N0(3, getContent());
                        }
                        if (hasPos()) {
                            codedOutputStreamMicro.v0(4, getPos());
                        }
                    }
                }

                public static RouteLabelInfo parseFrom(b bVar) throws IOException {
                    return new RouteLabelInfo().m26795mergeFrom(bVar);
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public RouteLabelInfo m26795mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            DynamicLabel dynamicLabel = new DynamicLabel();
                            bVar.u(dynamicLabel);
                            addLabels(dynamicLabel);
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public static RouteLabelInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (RouteLabelInfo) new RouteLabelInfo().mergeFrom(bArr);
                }

                public RouteLabelInfo addLabels(DynamicLabel dynamicLabel) {
                    if (dynamicLabel == null) {
                        return this;
                    }
                    if (this.labels_.isEmpty()) {
                        this.labels_ = new ArrayList();
                    }
                    this.labels_.add(dynamicLabel);
                    return this;
                }

                public RouteLabelInfo clearLabels() {
                    this.labels_ = Collections.EMPTY_LIST;
                    return this;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public DynamicLabel getLabels(int i9) {
                    return this.labels_.get(i9);
                }

                public int getLabelsCount() {
                    return this.labels_.size();
                }

                public List<DynamicLabel> getLabelsList() {
                    return this.labels_;
                }

                public RouteLabelInfo setLabels(int i9, DynamicLabel dynamicLabel) {
                    if (dynamicLabel == null) {
                        return this;
                    }
                    this.labels_.set(i9, dynamicLabel);
                    return this;
                }

                public final RouteLabelInfo clear() {
                    clearLabels();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    Iterator<DynamicLabel> it = getLabelsList().iterator();
                    int iX = 0;
                    while (it.hasNext()) {
                        iX += CodedOutputStreamMicro.x(1, it.next());
                    }
                    this.cachedSize = iX;
                    return iX;
                }

                public final boolean isInitialized() {
                    Iterator<DynamicLabel> it = getLabelsList().iterator();
                    while (it.hasNext()) {
                        if (!it.next().isInitialized()) {
                            return false;
                        }
                    }
                    return true;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    Iterator<DynamicLabel> it = getLabelsList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.v0(1, it.next());
                    }
                }
            }

            public static final class RouteLabelUnit extends c {
                public static final int LABEL_DESC_FIELD_NUMBER = 2;
                public static final int LABEL_FLAG_FIELD_NUMBER = 3;
                public static final int LABEL_NAME_FIELD_NUMBER = 1;
                private boolean hasLabelDesc;
                private boolean hasLabelFlag;
                private boolean hasLabelName;
                private String labelName_ = "";
                private String labelDesc_ = "";
                private boolean labelFlag_ = false;
                private int cachedSize = -1;

                public static RouteLabelUnit parseFrom(b bVar) throws IOException {
                    return new RouteLabelUnit().m26797mergeFrom(bVar);
                }

                public RouteLabelUnit clearLabelDesc() {
                    this.hasLabelDesc = false;
                    this.labelDesc_ = "";
                    return this;
                }

                public RouteLabelUnit clearLabelFlag() {
                    this.hasLabelFlag = false;
                    this.labelFlag_ = false;
                    return this;
                }

                public RouteLabelUnit clearLabelName() {
                    this.hasLabelName = false;
                    this.labelName_ = "";
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public RouteLabelUnit m26797mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setLabelName(bVar.G());
                        } else if (iH == 18) {
                            setLabelDesc(bVar.G());
                        } else if (iH == 24) {
                            setLabelFlag(bVar.k());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public RouteLabelUnit setLabelDesc(String str) {
                    this.hasLabelDesc = true;
                    this.labelDesc_ = str;
                    return this;
                }

                public RouteLabelUnit setLabelFlag(boolean z9) {
                    this.hasLabelFlag = true;
                    this.labelFlag_ = z9;
                    return this;
                }

                public RouteLabelUnit setLabelName(String str) {
                    this.hasLabelName = true;
                    this.labelName_ = str;
                    return this;
                }

                public static RouteLabelUnit parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (RouteLabelUnit) new RouteLabelUnit().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public String getLabelDesc() {
                    return this.labelDesc_;
                }

                public boolean getLabelFlag() {
                    return this.labelFlag_;
                }

                public String getLabelName() {
                    return this.labelName_;
                }

                public boolean hasLabelDesc() {
                    return this.hasLabelDesc;
                }

                public boolean hasLabelFlag() {
                    return this.hasLabelFlag;
                }

                public boolean hasLabelName() {
                    return this.hasLabelName;
                }

                public final RouteLabelUnit clear() {
                    clearLabelName();
                    clearLabelDesc();
                    clearLabelFlag();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iB;
                    if (hasLabelName()) {
                        iB = CodedOutputStreamMicro.J(1, getLabelName());
                    } else {
                        iB = 0;
                    }
                    if (hasLabelDesc()) {
                        iB += CodedOutputStreamMicro.J(2, getLabelDesc());
                    }
                    if (hasLabelFlag()) {
                        iB += CodedOutputStreamMicro.b(3, getLabelFlag());
                    }
                    this.cachedSize = iB;
                    return iB;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasLabelName()) {
                        codedOutputStreamMicro.N0(1, getLabelName());
                    }
                    if (hasLabelDesc()) {
                        codedOutputStreamMicro.N0(2, getLabelDesc());
                    }
                    if (hasLabelFlag()) {
                        codedOutputStreamMicro.Z(3, getLabelFlag());
                    }
                }
            }

            public static final class WholeCondition extends c {
                public static final int LENGTH_FIELD_NUMBER = 2;
                public static final int TYPE_FIELD_NUMBER = 1;
                private boolean hasLength;
                private boolean hasType;
                private int type_ = 0;
                private int length_ = 0;
                private int cachedSize = -1;

                public static WholeCondition parseFrom(b bVar) throws IOException {
                    return new WholeCondition().m26798mergeFrom(bVar);
                }

                public WholeCondition clearLength() {
                    this.hasLength = false;
                    this.length_ = 0;
                    return this;
                }

                public WholeCondition clearType() {
                    this.hasType = false;
                    this.type_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public WholeCondition m26798mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setType(bVar.s());
                        } else if (iH == 16) {
                            setLength(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public WholeCondition setLength(int i9) {
                    this.hasLength = true;
                    this.length_ = i9;
                    return this;
                }

                public WholeCondition setType(int i9) {
                    this.hasType = true;
                    this.type_ = i9;
                    return this;
                }

                public static WholeCondition parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (WholeCondition) new WholeCondition().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getLength() {
                    return this.length_;
                }

                public int getType() {
                    return this.type_;
                }

                public boolean hasLength() {
                    return this.hasLength;
                }

                public boolean hasType() {
                    return this.hasType;
                }

                public final WholeCondition clear() {
                    clearType();
                    clearLength();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasType()) {
                        iT = CodedOutputStreamMicro.t(1, getType());
                    } else {
                        iT = 0;
                    }
                    if (hasLength()) {
                        iT += CodedOutputStreamMicro.t(2, getLength());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasType()) {
                        codedOutputStreamMicro.r0(1, getType());
                    }
                    if (hasLength()) {
                        codedOutputStreamMicro.r0(2, getLength());
                    }
                }
            }

            public static Routes parseFrom(b bVar) throws IOException {
                return new Routes().m26780mergeFrom(bVar);
            }

            public Routes clearCarPreferArray() {
                this.hasCarPreferArray = false;
                this.carPreferArray_ = null;
                return this;
            }

            public Routes clearCongestionLength() {
                this.hasCongestionLength = false;
                this.congestionLength_ = 0;
                return this;
            }

            public Routes clearDesc() {
                this.hasDesc = false;
                this.desc_ = "";
                return this;
            }

            public Routes clearDescInfo() {
                this.hasDescInfo = false;
                this.descInfo_ = null;
                return this;
            }

            public Routes clearIsCollected() {
                this.hasIsCollected = false;
                this.isCollected_ = 0;
                return this;
            }

            public Routes clearIsRpBypart() {
                this.hasIsRpBypart = false;
                this.isRpBypart_ = 0;
                return this;
            }

            public Routes clearLightNum() {
                this.hasLightNum = false;
                this.lightNum_ = 0;
                return this;
            }

            public Routes clearMainRoads() {
                this.hasMainRoads = false;
                this.mainRoads_ = "";
                return this;
            }

            public Routes clearMrsl() {
                this.hasMrsl = false;
                this.mrsl_ = "";
                return this;
            }

            public Routes clearNeRouteLabel() {
                this.hasNeRouteLabel = false;
                this.neRouteLabel_ = null;
                return this;
            }

            public Routes clearOilToll() {
                this.hasOilToll = false;
                this.oilToll_ = 0;
                return this;
            }

            public Routes clearRouteDesc() {
                this.hasRouteDesc = false;
                this.routeDesc_ = "";
                return this;
            }

            public Routes clearRouteLabel() {
                this.hasRouteLabel = false;
                this.routeLabel_ = null;
                return this;
            }

            public Routes clearRouteLabelDesc() {
                this.hasRouteLabelDesc = false;
                this.routeLabelDesc_ = "";
                return this;
            }

            public Routes clearRouteLabelName() {
                this.hasRouteLabelName = false;
                this.routeLabelName_ = "";
                return this;
            }

            public Routes clearRouteLabelTips() {
                this.hasRouteLabelTips = false;
                this.routeLabelTips_ = "";
                return this;
            }

            public Routes clearRouteMd5() {
                this.hasRouteMd5 = false;
                this.routeMd5_ = "";
                return this;
            }

            public Routes clearRouteUniqId() {
                this.hasRouteUniqId = false;
                this.routeUniqId_ = "";
                return this;
            }

            public Routes clearStreetView() {
                this.hasStreetView = false;
                this.streetView_ = null;
                return this;
            }

            public Routes clearTab() {
                this.hasTab = false;
                this.tab_ = "";
                return this;
            }

            public Routes clearTaxPrice() {
                this.hasTaxPrice = false;
                this.taxPrice_ = "";
                return this;
            }

            public Routes clearToll() {
                this.hasToll = false;
                this.toll_ = 0;
                return this;
            }

            public Routes clearTrafficCondition() {
                this.hasTrafficCondition = false;
                this.trafficCondition_ = 0;
                return this;
            }

            public Routes clearUgcTips() {
                this.hasUgcTips = false;
                this.ugcTips_ = "";
                return this;
            }

            public Routes clearWaitingTime() {
                this.hasWaitingTime = false;
                this.waitingTime_ = "";
                return this;
            }

            public Routes clearWholeCondition() {
                this.hasWholeCondition = false;
                this.wholeCondition_ = null;
                return this;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Routes m26780mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 10:
                            setDesc(bVar.G());
                            break;
                        case 18:
                            setMrsl(bVar.G());
                            break;
                        case 26:
                            Legs legs = new Legs();
                            bVar.u(legs);
                            addLegs(legs);
                            break;
                        case 32:
                            setTrafficCondition(bVar.s());
                            break;
                        case 42:
                            setMainRoads(bVar.G());
                            break;
                        case 48:
                            setToll(bVar.s());
                            break;
                        case 56:
                            setLightNum(bVar.s());
                            break;
                        case 66:
                            setWaitingTime(bVar.G());
                            break;
                        case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                            setCongestionLength(bVar.s());
                            break;
                        case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                            setTab(bVar.G());
                            break;
                        case InterfaceC5441d.f15849i /* 90 */:
                            WholeCondition wholeCondition = new WholeCondition();
                            bVar.u(wholeCondition);
                            setWholeCondition(wholeCondition);
                            break;
                        case 98:
                            CarPreferInfoArray carPreferInfoArray = new CarPreferInfoArray();
                            bVar.u(carPreferInfoArray);
                            setCarPreferArray(carPreferInfoArray);
                            break;
                        case 106:
                            setRouteLabelName(bVar.G());
                            break;
                        case 114:
                            setRouteLabelTips(bVar.G());
                            break;
                        case 122:
                            setUgcTips(bVar.G());
                            break;
                        case InterfaceC5687r.f17579r0 /* 130 */:
                            setRouteDesc(bVar.G());
                            break;
                        case 138:
                            setRouteMd5(bVar.G());
                            break;
                        case InterfaceC5687r.f17599z0 /* 146 */:
                            addHitCarRules(bVar.G());
                            break;
                        case InterfaceC5687r.f17490H0 /* 154 */:
                            setTaxPrice(bVar.G());
                            break;
                        case 160:
                            setIsRpBypart(bVar.s());
                            break;
                        case InterfaceC5687r.f17520W0 /* 170 */:
                            setRouteUniqId(bVar.G());
                            break;
                        case InterfaceC5687r.f17535c1 /* 176 */:
                            setIsCollected(bVar.s());
                            break;
                        case 186:
                            DescribeInfo describeInfo = new DescribeInfo();
                            bVar.u(describeInfo);
                            setDescInfo(describeInfo);
                            break;
                        case InterfaceC5687r.f17574p1 /* 192 */:
                            setOilToll(bVar.s());
                            break;
                        case 202:
                            NEPanelInfo nEPanelInfo = new NEPanelInfo();
                            bVar.u(nEPanelInfo);
                            addNePanelInfo(nEPanelInfo);
                            break;
                        case 210:
                            RouteLabelInfo routeLabelInfo = new RouteLabelInfo();
                            bVar.u(routeLabelInfo);
                            setRouteLabel(routeLabelInfo);
                            break;
                        case DefaultImageHeaderParser.f14424j /* 218 */:
                            RouteEvent routeEvent = new RouteEvent();
                            bVar.u(routeEvent);
                            addRouteEvent(routeEvent);
                            break;
                        case 226:
                            CameraInfo cameraInfo = new CameraInfo();
                            bVar.u(cameraInfo);
                            addCameraInfo(cameraInfo);
                            break;
                        case 234:
                            DstStreetView dstStreetView = new DstStreetView();
                            bVar.u(dstStreetView);
                            setStreetView(dstStreetView);
                            break;
                        case 242:
                            NEPanelInfo nEPanelInfo2 = new NEPanelInfo();
                            bVar.u(nEPanelInfo2);
                            addNeListPagePanel(nEPanelInfo2);
                            break;
                        case 250:
                            setRouteLabelDesc(bVar.G());
                            break;
                        case 258:
                            NETransRouteLabel nETransRouteLabel = new NETransRouteLabel();
                            bVar.u(nETransRouteLabel);
                            setNeRouteLabel(nETransRouteLabel);
                            break;
                        case 266:
                            RouteLabelUnit routeLabelUnit = new RouteLabelUnit();
                            bVar.u(routeLabelUnit);
                            addTransRouteTagInfo(routeLabelUnit);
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

            public Routes setCongestionLength(int i9) {
                this.hasCongestionLength = true;
                this.congestionLength_ = i9;
                return this;
            }

            public Routes setDesc(String str) {
                this.hasDesc = true;
                this.desc_ = str;
                return this;
            }

            public Routes setIsCollected(int i9) {
                this.hasIsCollected = true;
                this.isCollected_ = i9;
                return this;
            }

            public Routes setIsRpBypart(int i9) {
                this.hasIsRpBypart = true;
                this.isRpBypart_ = i9;
                return this;
            }

            public Routes setLightNum(int i9) {
                this.hasLightNum = true;
                this.lightNum_ = i9;
                return this;
            }

            public Routes setMainRoads(String str) {
                this.hasMainRoads = true;
                this.mainRoads_ = str;
                return this;
            }

            public Routes setMrsl(String str) {
                this.hasMrsl = true;
                this.mrsl_ = str;
                return this;
            }

            public Routes setOilToll(int i9) {
                this.hasOilToll = true;
                this.oilToll_ = i9;
                return this;
            }

            public Routes setRouteDesc(String str) {
                this.hasRouteDesc = true;
                this.routeDesc_ = str;
                return this;
            }

            public Routes setRouteLabelDesc(String str) {
                this.hasRouteLabelDesc = true;
                this.routeLabelDesc_ = str;
                return this;
            }

            public Routes setRouteLabelName(String str) {
                this.hasRouteLabelName = true;
                this.routeLabelName_ = str;
                return this;
            }

            public Routes setRouteLabelTips(String str) {
                this.hasRouteLabelTips = true;
                this.routeLabelTips_ = str;
                return this;
            }

            public Routes setRouteMd5(String str) {
                this.hasRouteMd5 = true;
                this.routeMd5_ = str;
                return this;
            }

            public Routes setRouteUniqId(String str) {
                this.hasRouteUniqId = true;
                this.routeUniqId_ = str;
                return this;
            }

            public Routes setTab(String str) {
                this.hasTab = true;
                this.tab_ = str;
                return this;
            }

            public Routes setTaxPrice(String str) {
                this.hasTaxPrice = true;
                this.taxPrice_ = str;
                return this;
            }

            public Routes setToll(int i9) {
                this.hasToll = true;
                this.toll_ = i9;
                return this;
            }

            public Routes setTrafficCondition(int i9) {
                this.hasTrafficCondition = true;
                this.trafficCondition_ = i9;
                return this;
            }

            public Routes setUgcTips(String str) {
                this.hasUgcTips = true;
                this.ugcTips_ = str;
                return this;
            }

            public Routes setWaitingTime(String str) {
                this.hasWaitingTime = true;
                this.waitingTime_ = str;
                return this;
            }

            public static Routes parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Routes) new Routes().mergeFrom(bArr);
            }

            public Routes addCameraInfo(CameraInfo cameraInfo) {
                if (cameraInfo == null) {
                    return this;
                }
                if (this.cameraInfo_.isEmpty()) {
                    this.cameraInfo_ = new ArrayList();
                }
                this.cameraInfo_.add(cameraInfo);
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

            public Routes addNeListPagePanel(NEPanelInfo nEPanelInfo) {
                if (nEPanelInfo == null) {
                    return this;
                }
                if (this.neListPagePanel_.isEmpty()) {
                    this.neListPagePanel_ = new ArrayList();
                }
                this.neListPagePanel_.add(nEPanelInfo);
                return this;
            }

            public Routes addNePanelInfo(NEPanelInfo nEPanelInfo) {
                if (nEPanelInfo == null) {
                    return this;
                }
                if (this.nePanelInfo_.isEmpty()) {
                    this.nePanelInfo_ = new ArrayList();
                }
                this.nePanelInfo_.add(nEPanelInfo);
                return this;
            }

            public Routes addRouteEvent(RouteEvent routeEvent) {
                if (routeEvent == null) {
                    return this;
                }
                if (this.routeEvent_.isEmpty()) {
                    this.routeEvent_ = new ArrayList();
                }
                this.routeEvent_.add(routeEvent);
                return this;
            }

            public Routes addTransRouteTagInfo(RouteLabelUnit routeLabelUnit) {
                if (routeLabelUnit == null) {
                    return this;
                }
                if (this.transRouteTagInfo_.isEmpty()) {
                    this.transRouteTagInfo_ = new ArrayList();
                }
                this.transRouteTagInfo_.add(routeLabelUnit);
                return this;
            }

            public Routes clearCameraInfo() {
                this.cameraInfo_ = Collections.EMPTY_LIST;
                return this;
            }

            public Routes clearHitCarRules() {
                this.hitCarRules_ = Collections.EMPTY_LIST;
                return this;
            }

            public Routes clearLegs() {
                this.legs_ = Collections.EMPTY_LIST;
                return this;
            }

            public Routes clearNeListPagePanel() {
                this.neListPagePanel_ = Collections.EMPTY_LIST;
                return this;
            }

            public Routes clearNePanelInfo() {
                this.nePanelInfo_ = Collections.EMPTY_LIST;
                return this;
            }

            public Routes clearRouteEvent() {
                this.routeEvent_ = Collections.EMPTY_LIST;
                return this;
            }

            public Routes clearTransRouteTagInfo() {
                this.transRouteTagInfo_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public CameraInfo getCameraInfo(int i9) {
                return this.cameraInfo_.get(i9);
            }

            public int getCameraInfoCount() {
                return this.cameraInfo_.size();
            }

            public List<CameraInfo> getCameraInfoList() {
                return this.cameraInfo_;
            }

            public CarPreferInfoArray getCarPreferArray() {
                return this.carPreferArray_;
            }

            public int getCongestionLength() {
                return this.congestionLength_;
            }

            public String getDesc() {
                return this.desc_;
            }

            public DescribeInfo getDescInfo() {
                return this.descInfo_;
            }

            public String getHitCarRules(int i9) {
                return this.hitCarRules_.get(i9);
            }

            public int getHitCarRulesCount() {
                return this.hitCarRules_.size();
            }

            public List<String> getHitCarRulesList() {
                return this.hitCarRules_;
            }

            public int getIsCollected() {
                return this.isCollected_;
            }

            public int getIsRpBypart() {
                return this.isRpBypart_;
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

            public int getLightNum() {
                return this.lightNum_;
            }

            public String getMainRoads() {
                return this.mainRoads_;
            }

            public String getMrsl() {
                return this.mrsl_;
            }

            public NEPanelInfo getNeListPagePanel(int i9) {
                return this.neListPagePanel_.get(i9);
            }

            public int getNeListPagePanelCount() {
                return this.neListPagePanel_.size();
            }

            public List<NEPanelInfo> getNeListPagePanelList() {
                return this.neListPagePanel_;
            }

            public NEPanelInfo getNePanelInfo(int i9) {
                return this.nePanelInfo_.get(i9);
            }

            public int getNePanelInfoCount() {
                return this.nePanelInfo_.size();
            }

            public List<NEPanelInfo> getNePanelInfoList() {
                return this.nePanelInfo_;
            }

            public NETransRouteLabel getNeRouteLabel() {
                return this.neRouteLabel_;
            }

            public int getOilToll() {
                return this.oilToll_;
            }

            public String getRouteDesc() {
                return this.routeDesc_;
            }

            public RouteEvent getRouteEvent(int i9) {
                return this.routeEvent_.get(i9);
            }

            public int getRouteEventCount() {
                return this.routeEvent_.size();
            }

            public List<RouteEvent> getRouteEventList() {
                return this.routeEvent_;
            }

            public RouteLabelInfo getRouteLabel() {
                return this.routeLabel_;
            }

            public String getRouteLabelDesc() {
                return this.routeLabelDesc_;
            }

            public String getRouteLabelName() {
                return this.routeLabelName_;
            }

            public String getRouteLabelTips() {
                return this.routeLabelTips_;
            }

            public String getRouteMd5() {
                return this.routeMd5_;
            }

            public String getRouteUniqId() {
                return this.routeUniqId_;
            }

            public DstStreetView getStreetView() {
                return this.streetView_;
            }

            public String getTab() {
                return this.tab_;
            }

            public String getTaxPrice() {
                return this.taxPrice_;
            }

            public int getToll() {
                return this.toll_;
            }

            public int getTrafficCondition() {
                return this.trafficCondition_;
            }

            public RouteLabelUnit getTransRouteTagInfo(int i9) {
                return this.transRouteTagInfo_.get(i9);
            }

            public int getTransRouteTagInfoCount() {
                return this.transRouteTagInfo_.size();
            }

            public List<RouteLabelUnit> getTransRouteTagInfoList() {
                return this.transRouteTagInfo_;
            }

            public String getUgcTips() {
                return this.ugcTips_;
            }

            public String getWaitingTime() {
                return this.waitingTime_;
            }

            public WholeCondition getWholeCondition() {
                return this.wholeCondition_;
            }

            public boolean hasCarPreferArray() {
                return this.hasCarPreferArray;
            }

            public boolean hasCongestionLength() {
                return this.hasCongestionLength;
            }

            public boolean hasDesc() {
                return this.hasDesc;
            }

            public boolean hasDescInfo() {
                return this.hasDescInfo;
            }

            public boolean hasIsCollected() {
                return this.hasIsCollected;
            }

            public boolean hasIsRpBypart() {
                return this.hasIsRpBypart;
            }

            public boolean hasLightNum() {
                return this.hasLightNum;
            }

            public boolean hasMainRoads() {
                return this.hasMainRoads;
            }

            public boolean hasMrsl() {
                return this.hasMrsl;
            }

            public boolean hasNeRouteLabel() {
                return this.hasNeRouteLabel;
            }

            public boolean hasOilToll() {
                return this.hasOilToll;
            }

            public boolean hasRouteDesc() {
                return this.hasRouteDesc;
            }

            public boolean hasRouteLabel() {
                return this.hasRouteLabel;
            }

            public boolean hasRouteLabelDesc() {
                return this.hasRouteLabelDesc;
            }

            public boolean hasRouteLabelName() {
                return this.hasRouteLabelName;
            }

            public boolean hasRouteLabelTips() {
                return this.hasRouteLabelTips;
            }

            public boolean hasRouteMd5() {
                return this.hasRouteMd5;
            }

            public boolean hasRouteUniqId() {
                return this.hasRouteUniqId;
            }

            public boolean hasStreetView() {
                return this.hasStreetView;
            }

            public boolean hasTab() {
                return this.hasTab;
            }

            public boolean hasTaxPrice() {
                return this.hasTaxPrice;
            }

            public boolean hasToll() {
                return this.hasToll;
            }

            public boolean hasTrafficCondition() {
                return this.hasTrafficCondition;
            }

            public boolean hasUgcTips() {
                return this.hasUgcTips;
            }

            public boolean hasWaitingTime() {
                return this.hasWaitingTime;
            }

            public boolean hasWholeCondition() {
                return this.hasWholeCondition;
            }

            public Routes setCameraInfo(int i9, CameraInfo cameraInfo) {
                if (cameraInfo == null) {
                    return this;
                }
                this.cameraInfo_.set(i9, cameraInfo);
                return this;
            }

            public Routes setCarPreferArray(CarPreferInfoArray carPreferInfoArray) {
                if (carPreferInfoArray == null) {
                    return clearCarPreferArray();
                }
                this.hasCarPreferArray = true;
                this.carPreferArray_ = carPreferInfoArray;
                return this;
            }

            public Routes setDescInfo(DescribeInfo describeInfo) {
                if (describeInfo == null) {
                    return clearDescInfo();
                }
                this.hasDescInfo = true;
                this.descInfo_ = describeInfo;
                return this;
            }

            public Routes setLegs(int i9, Legs legs) {
                if (legs == null) {
                    return this;
                }
                this.legs_.set(i9, legs);
                return this;
            }

            public Routes setNeListPagePanel(int i9, NEPanelInfo nEPanelInfo) {
                if (nEPanelInfo == null) {
                    return this;
                }
                this.neListPagePanel_.set(i9, nEPanelInfo);
                return this;
            }

            public Routes setNePanelInfo(int i9, NEPanelInfo nEPanelInfo) {
                if (nEPanelInfo == null) {
                    return this;
                }
                this.nePanelInfo_.set(i9, nEPanelInfo);
                return this;
            }

            public Routes setNeRouteLabel(NETransRouteLabel nETransRouteLabel) {
                if (nETransRouteLabel == null) {
                    return clearNeRouteLabel();
                }
                this.hasNeRouteLabel = true;
                this.neRouteLabel_ = nETransRouteLabel;
                return this;
            }

            public Routes setRouteEvent(int i9, RouteEvent routeEvent) {
                if (routeEvent == null) {
                    return this;
                }
                this.routeEvent_.set(i9, routeEvent);
                return this;
            }

            public Routes setRouteLabel(RouteLabelInfo routeLabelInfo) {
                if (routeLabelInfo == null) {
                    return clearRouteLabel();
                }
                this.hasRouteLabel = true;
                this.routeLabel_ = routeLabelInfo;
                return this;
            }

            public Routes setStreetView(DstStreetView dstStreetView) {
                if (dstStreetView == null) {
                    return clearStreetView();
                }
                this.hasStreetView = true;
                this.streetView_ = dstStreetView;
                return this;
            }

            public Routes setTransRouteTagInfo(int i9, RouteLabelUnit routeLabelUnit) {
                if (routeLabelUnit == null) {
                    return this;
                }
                this.transRouteTagInfo_.set(i9, routeLabelUnit);
                return this;
            }

            public Routes setWholeCondition(WholeCondition wholeCondition) {
                if (wholeCondition == null) {
                    return clearWholeCondition();
                }
                this.hasWholeCondition = true;
                this.wholeCondition_ = wholeCondition;
                return this;
            }

            public Routes() {
                List list = Collections.EMPTY_LIST;
                this.legs_ = list;
                this.trafficCondition_ = 0;
                this.mainRoads_ = "";
                this.toll_ = 0;
                this.lightNum_ = 0;
                this.waitingTime_ = "";
                this.congestionLength_ = 0;
                this.tab_ = "";
                this.wholeCondition_ = null;
                this.carPreferArray_ = null;
                this.routeLabelName_ = "";
                this.routeLabelTips_ = "";
                this.ugcTips_ = "";
                this.routeDesc_ = "";
                this.routeMd5_ = "";
                this.hitCarRules_ = list;
                this.taxPrice_ = "";
                this.isRpBypart_ = 0;
                this.routeUniqId_ = "";
                this.isCollected_ = 0;
                this.descInfo_ = null;
                this.oilToll_ = 0;
                this.nePanelInfo_ = list;
                this.routeLabel_ = null;
                this.routeEvent_ = list;
                this.cameraInfo_ = list;
                this.streetView_ = null;
                this.neListPagePanel_ = list;
                this.routeLabelDesc_ = "";
                this.neRouteLabel_ = null;
                this.transRouteTagInfo_ = list;
                this.cachedSize = -1;
            }

            public Routes addHitCarRules(String str) {
                str.getClass();
                if (this.hitCarRules_.isEmpty()) {
                    this.hitCarRules_ = new ArrayList();
                }
                this.hitCarRules_.add(str);
                return this;
            }

            public final Routes clear() {
                clearDesc();
                clearMrsl();
                clearLegs();
                clearTrafficCondition();
                clearMainRoads();
                clearToll();
                clearLightNum();
                clearWaitingTime();
                clearCongestionLength();
                clearTab();
                clearWholeCondition();
                clearCarPreferArray();
                clearRouteLabelName();
                clearRouteLabelTips();
                clearUgcTips();
                clearRouteDesc();
                clearRouteMd5();
                clearHitCarRules();
                clearTaxPrice();
                clearIsRpBypart();
                clearRouteUniqId();
                clearIsCollected();
                clearDescInfo();
                clearOilToll();
                clearNePanelInfo();
                clearRouteLabel();
                clearRouteEvent();
                clearCameraInfo();
                clearStreetView();
                clearNeListPagePanel();
                clearRouteLabelDesc();
                clearNeRouteLabel();
                clearTransRouteTagInfo();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                int iK = 0;
                if (hasDesc()) {
                    iJ = CodedOutputStreamMicro.J(1, getDesc());
                } else {
                    iJ = 0;
                }
                if (hasMrsl()) {
                    iJ += CodedOutputStreamMicro.J(2, getMrsl());
                }
                Iterator<Legs> it = getLegsList().iterator();
                while (it.hasNext()) {
                    iJ += CodedOutputStreamMicro.x(3, it.next());
                }
                if (hasTrafficCondition()) {
                    iJ += CodedOutputStreamMicro.t(4, getTrafficCondition());
                }
                if (hasMainRoads()) {
                    iJ += CodedOutputStreamMicro.J(5, getMainRoads());
                }
                if (hasToll()) {
                    iJ += CodedOutputStreamMicro.t(6, getToll());
                }
                if (hasLightNum()) {
                    iJ += CodedOutputStreamMicro.t(7, getLightNum());
                }
                if (hasWaitingTime()) {
                    iJ += CodedOutputStreamMicro.J(8, getWaitingTime());
                }
                if (hasCongestionLength()) {
                    iJ += CodedOutputStreamMicro.t(9, getCongestionLength());
                }
                if (hasTab()) {
                    iJ += CodedOutputStreamMicro.J(10, getTab());
                }
                if (hasWholeCondition()) {
                    iJ += CodedOutputStreamMicro.x(11, getWholeCondition());
                }
                if (hasCarPreferArray()) {
                    iJ += CodedOutputStreamMicro.x(12, getCarPreferArray());
                }
                if (hasRouteLabelName()) {
                    iJ += CodedOutputStreamMicro.J(13, getRouteLabelName());
                }
                if (hasRouteLabelTips()) {
                    iJ += CodedOutputStreamMicro.J(14, getRouteLabelTips());
                }
                if (hasUgcTips()) {
                    iJ += CodedOutputStreamMicro.J(15, getUgcTips());
                }
                if (hasRouteDesc()) {
                    iJ += CodedOutputStreamMicro.J(16, getRouteDesc());
                }
                if (hasRouteMd5()) {
                    iJ += CodedOutputStreamMicro.J(17, getRouteMd5());
                }
                Iterator<String> it2 = getHitCarRulesList().iterator();
                while (it2.hasNext()) {
                    iK += CodedOutputStreamMicro.K(it2.next());
                }
                int size = iJ + iK + (getHitCarRulesList().size() * 2);
                if (hasTaxPrice()) {
                    size += CodedOutputStreamMicro.J(19, getTaxPrice());
                }
                if (hasIsRpBypart()) {
                    size += CodedOutputStreamMicro.t(20, getIsRpBypart());
                }
                if (hasRouteUniqId()) {
                    size += CodedOutputStreamMicro.J(21, getRouteUniqId());
                }
                if (hasIsCollected()) {
                    size += CodedOutputStreamMicro.t(22, getIsCollected());
                }
                if (hasDescInfo()) {
                    size += CodedOutputStreamMicro.x(23, getDescInfo());
                }
                if (hasOilToll()) {
                    size += CodedOutputStreamMicro.t(24, getOilToll());
                }
                Iterator<NEPanelInfo> it3 = getNePanelInfoList().iterator();
                while (it3.hasNext()) {
                    size += CodedOutputStreamMicro.x(25, it3.next());
                }
                if (hasRouteLabel()) {
                    size += CodedOutputStreamMicro.x(26, getRouteLabel());
                }
                Iterator<RouteEvent> it4 = getRouteEventList().iterator();
                while (it4.hasNext()) {
                    size += CodedOutputStreamMicro.x(27, it4.next());
                }
                Iterator<CameraInfo> it5 = getCameraInfoList().iterator();
                while (it5.hasNext()) {
                    size += CodedOutputStreamMicro.x(28, it5.next());
                }
                if (hasStreetView()) {
                    size += CodedOutputStreamMicro.x(29, getStreetView());
                }
                Iterator<NEPanelInfo> it6 = getNeListPagePanelList().iterator();
                while (it6.hasNext()) {
                    size += CodedOutputStreamMicro.x(30, it6.next());
                }
                if (hasRouteLabelDesc()) {
                    size += CodedOutputStreamMicro.J(31, getRouteLabelDesc());
                }
                if (hasNeRouteLabel()) {
                    size += CodedOutputStreamMicro.x(32, getNeRouteLabel());
                }
                Iterator<RouteLabelUnit> it7 = getTransRouteTagInfoList().iterator();
                while (it7.hasNext()) {
                    size += CodedOutputStreamMicro.x(33, it7.next());
                }
                this.cachedSize = size;
                return size;
            }

            public final boolean isInitialized() {
                if (hasDescInfo() && !getDescInfo().isInitialized()) {
                    return false;
                }
                if (hasRouteLabel() && !getRouteLabel().isInitialized()) {
                    return false;
                }
                Iterator<RouteEvent> it = getRouteEventList().iterator();
                while (it.hasNext()) {
                    if (!it.next().isInitialized()) {
                        return false;
                    }
                }
                Iterator<CameraInfo> it2 = getCameraInfoList().iterator();
                while (it2.hasNext()) {
                    if (!it2.next().isInitialized()) {
                        return false;
                    }
                }
                if (hasStreetView() && !getStreetView().isInitialized()) {
                    return false;
                }
                return true;
            }

            public Routes setHitCarRules(int i9, String str) {
                str.getClass();
                this.hitCarRules_.set(i9, str);
                return this;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDesc()) {
                    codedOutputStreamMicro.N0(1, getDesc());
                }
                if (hasMrsl()) {
                    codedOutputStreamMicro.N0(2, getMrsl());
                }
                Iterator<Legs> it = getLegsList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.v0(3, it.next());
                }
                if (hasTrafficCondition()) {
                    codedOutputStreamMicro.r0(4, getTrafficCondition());
                }
                if (hasMainRoads()) {
                    codedOutputStreamMicro.N0(5, getMainRoads());
                }
                if (hasToll()) {
                    codedOutputStreamMicro.r0(6, getToll());
                }
                if (hasLightNum()) {
                    codedOutputStreamMicro.r0(7, getLightNum());
                }
                if (hasWaitingTime()) {
                    codedOutputStreamMicro.N0(8, getWaitingTime());
                }
                if (hasCongestionLength()) {
                    codedOutputStreamMicro.r0(9, getCongestionLength());
                }
                if (hasTab()) {
                    codedOutputStreamMicro.N0(10, getTab());
                }
                if (hasWholeCondition()) {
                    codedOutputStreamMicro.v0(11, getWholeCondition());
                }
                if (hasCarPreferArray()) {
                    codedOutputStreamMicro.v0(12, getCarPreferArray());
                }
                if (hasRouteLabelName()) {
                    codedOutputStreamMicro.N0(13, getRouteLabelName());
                }
                if (hasRouteLabelTips()) {
                    codedOutputStreamMicro.N0(14, getRouteLabelTips());
                }
                if (hasUgcTips()) {
                    codedOutputStreamMicro.N0(15, getUgcTips());
                }
                if (hasRouteDesc()) {
                    codedOutputStreamMicro.N0(16, getRouteDesc());
                }
                if (hasRouteMd5()) {
                    codedOutputStreamMicro.N0(17, getRouteMd5());
                }
                Iterator<String> it2 = getHitCarRulesList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.N0(18, it2.next());
                }
                if (hasTaxPrice()) {
                    codedOutputStreamMicro.N0(19, getTaxPrice());
                }
                if (hasIsRpBypart()) {
                    codedOutputStreamMicro.r0(20, getIsRpBypart());
                }
                if (hasRouteUniqId()) {
                    codedOutputStreamMicro.N0(21, getRouteUniqId());
                }
                if (hasIsCollected()) {
                    codedOutputStreamMicro.r0(22, getIsCollected());
                }
                if (hasDescInfo()) {
                    codedOutputStreamMicro.v0(23, getDescInfo());
                }
                if (hasOilToll()) {
                    codedOutputStreamMicro.r0(24, getOilToll());
                }
                Iterator<NEPanelInfo> it3 = getNePanelInfoList().iterator();
                while (it3.hasNext()) {
                    codedOutputStreamMicro.v0(25, it3.next());
                }
                if (hasRouteLabel()) {
                    codedOutputStreamMicro.v0(26, getRouteLabel());
                }
                Iterator<RouteEvent> it4 = getRouteEventList().iterator();
                while (it4.hasNext()) {
                    codedOutputStreamMicro.v0(27, it4.next());
                }
                Iterator<CameraInfo> it5 = getCameraInfoList().iterator();
                while (it5.hasNext()) {
                    codedOutputStreamMicro.v0(28, it5.next());
                }
                if (hasStreetView()) {
                    codedOutputStreamMicro.v0(29, getStreetView());
                }
                Iterator<NEPanelInfo> it6 = getNeListPagePanelList().iterator();
                while (it6.hasNext()) {
                    codedOutputStreamMicro.v0(30, it6.next());
                }
                if (hasRouteLabelDesc()) {
                    codedOutputStreamMicro.N0(31, getRouteLabelDesc());
                }
                if (hasNeRouteLabel()) {
                    codedOutputStreamMicro.v0(32, getNeRouteLabel());
                }
                Iterator<RouteLabelUnit> it7 = getTransRouteTagInfoList().iterator();
                while (it7.hasNext()) {
                    codedOutputStreamMicro.v0(33, it7.next());
                }
            }
        }

        public static final class Steps extends c {
            public static final int DIRECTION_FIELD_NUMBER = 1;
            public static final int DISTANCE_FIELD_NUMBER = 2;
            public static final int END_INSTRUCTIONS_FIELD_NUMBER = 7;
            public static final int INSTRUCTIONS_FIELD_NUMBER = 3;
            public static final int IS_UNKNOWN_ROAD_FIELD_NUMBER = 13;
            public static final int LEVEL_FIELD_NUMBER = 10;
            public static final int PATH_FIELD_NUMBER = 4;
            public static final int ROAD_TYPE_FIELD_NUMBER = 12;
            public static final int SPATH_FIELD_NUMBER = 8;
            public static final int START_INSTRUCTIONS_FIELD_NUMBER = 6;
            public static final int STEPRCS_FIELD_NUMBER = 11;
            public static final int TURN_FIELD_NUMBER = 5;
            public static final int USROADNAME_FIELD_NUMBER = 9;
            private int cachedSize;
            private boolean hasDirection;
            private boolean hasDistance;
            private boolean hasEndInstructions;
            private boolean hasInstructions;
            private boolean hasIsUnknownRoad;
            private boolean hasLevel;
            private boolean hasPath;
            private boolean hasRoadType;
            private boolean hasStartInstructions;
            private boolean hasTurn;
            private boolean hasUsroadname;
            private int isUnknownRoad_;
            private int level_;
            private int roadType_;
            private List<Integer> spath_;
            private List<Steprcs> steprcs_;
            private String usroadname_;
            private int direction_ = 0;
            private int distance_ = 0;
            private String instructions_ = "";
            private String path_ = "";
            private int turn_ = 0;
            private String startInstructions_ = "";
            private String endInstructions_ = "";

            public static final class Steprcs extends c {
                public static final int END_FIELD_NUMBER = 1;
                public static final int STATUS_FIELD_NUMBER = 2;
                private boolean hasEnd;
                private boolean hasStatus;
                private int end_ = 0;
                private int status_ = 0;
                private int cachedSize = -1;

                public static Steprcs parseFrom(b bVar) throws IOException {
                    return new Steprcs().m26800mergeFrom(bVar);
                }

                public Steprcs clearEnd() {
                    this.hasEnd = false;
                    this.end_ = 0;
                    return this;
                }

                public Steprcs clearStatus() {
                    this.hasStatus = false;
                    this.status_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public Steprcs m26800mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setEnd(bVar.s());
                        } else if (iH == 16) {
                            setStatus(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public Steprcs setEnd(int i9) {
                    this.hasEnd = true;
                    this.end_ = i9;
                    return this;
                }

                public Steprcs setStatus(int i9) {
                    this.hasStatus = true;
                    this.status_ = i9;
                    return this;
                }

                public static Steprcs parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Steprcs) new Steprcs().mergeFrom(bArr);
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getEnd() {
                    return this.end_;
                }

                public int getStatus() {
                    return this.status_;
                }

                public boolean hasEnd() {
                    return this.hasEnd;
                }

                public boolean hasStatus() {
                    return this.hasStatus;
                }

                public final Steprcs clear() {
                    clearEnd();
                    clearStatus();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasEnd()) {
                        iT = CodedOutputStreamMicro.t(1, getEnd());
                    } else {
                        iT = 0;
                    }
                    if (hasStatus()) {
                        iT += CodedOutputStreamMicro.t(2, getStatus());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasEnd()) {
                        codedOutputStreamMicro.r0(1, getEnd());
                    }
                    if (hasStatus()) {
                        codedOutputStreamMicro.r0(2, getStatus());
                    }
                }
            }

            public static Steps parseFrom(b bVar) throws IOException {
                return new Steps().m26799mergeFrom(bVar);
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

            public Steps clearEndInstructions() {
                this.hasEndInstructions = false;
                this.endInstructions_ = "";
                return this;
            }

            public Steps clearInstructions() {
                this.hasInstructions = false;
                this.instructions_ = "";
                return this;
            }

            public Steps clearIsUnknownRoad() {
                this.hasIsUnknownRoad = false;
                this.isUnknownRoad_ = 0;
                return this;
            }

            public Steps clearLevel() {
                this.hasLevel = false;
                this.level_ = 0;
                return this;
            }

            public Steps clearPath() {
                this.hasPath = false;
                this.path_ = "";
                return this;
            }

            public Steps clearRoadType() {
                this.hasRoadType = false;
                this.roadType_ = 0;
                return this;
            }

            public Steps clearStartInstructions() {
                this.hasStartInstructions = false;
                this.startInstructions_ = "";
                return this;
            }

            public Steps clearTurn() {
                this.hasTurn = false;
                this.turn_ = 0;
                return this;
            }

            public Steps clearUsroadname() {
                this.hasUsroadname = false;
                this.usroadname_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Steps m26799mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 8:
                            setDirection(bVar.s());
                            break;
                        case 16:
                            setDistance(bVar.s());
                            break;
                        case 26:
                            setInstructions(bVar.G());
                            break;
                        case 34:
                            setPath(bVar.G());
                            break;
                        case 40:
                            setTurn(bVar.s());
                            break;
                        case 50:
                            setStartInstructions(bVar.G());
                            break;
                        case 58:
                            setEndInstructions(bVar.G());
                            break;
                        case 64:
                            addSpath(bVar.E());
                            break;
                        case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                            setUsroadname(bVar.G());
                            break;
                        case 80:
                            setLevel(bVar.s());
                            break;
                        case InterfaceC5441d.f15849i /* 90 */:
                            Steprcs steprcs = new Steprcs();
                            bVar.u(steprcs);
                            addSteprcs(steprcs);
                            break;
                        case InterfaceC5687r.f17513T /* 96 */:
                            setRoadType(bVar.s());
                            break;
                        case 104:
                            setIsUnknownRoad(bVar.s());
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

            public Steps setEndInstructions(String str) {
                this.hasEndInstructions = true;
                this.endInstructions_ = str;
                return this;
            }

            public Steps setInstructions(String str) {
                this.hasInstructions = true;
                this.instructions_ = str;
                return this;
            }

            public Steps setIsUnknownRoad(int i9) {
                this.hasIsUnknownRoad = true;
                this.isUnknownRoad_ = i9;
                return this;
            }

            public Steps setLevel(int i9) {
                this.hasLevel = true;
                this.level_ = i9;
                return this;
            }

            public Steps setPath(String str) {
                this.hasPath = true;
                this.path_ = str;
                return this;
            }

            public Steps setRoadType(int i9) {
                this.hasRoadType = true;
                this.roadType_ = i9;
                return this;
            }

            public Steps setStartInstructions(String str) {
                this.hasStartInstructions = true;
                this.startInstructions_ = str;
                return this;
            }

            public Steps setTurn(int i9) {
                this.hasTurn = true;
                this.turn_ = i9;
                return this;
            }

            public Steps setUsroadname(String str) {
                this.hasUsroadname = true;
                this.usroadname_ = str;
                return this;
            }

            public static Steps parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Steps) new Steps().mergeFrom(bArr);
            }

            public Steps addSpath(int i9) {
                if (this.spath_.isEmpty()) {
                    this.spath_ = new ArrayList();
                }
                this.spath_.add(Integer.valueOf(i9));
                return this;
            }

            public Steps addSteprcs(Steprcs steprcs) {
                if (steprcs == null) {
                    return this;
                }
                if (this.steprcs_.isEmpty()) {
                    this.steprcs_ = new ArrayList();
                }
                this.steprcs_.add(steprcs);
                return this;
            }

            public Steps clearSpath() {
                this.spath_ = Collections.EMPTY_LIST;
                return this;
            }

            public Steps clearSteprcs() {
                this.steprcs_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getDirection() {
                return this.direction_;
            }

            public int getDistance() {
                return this.distance_;
            }

            public String getEndInstructions() {
                return this.endInstructions_;
            }

            public String getInstructions() {
                return this.instructions_;
            }

            public int getIsUnknownRoad() {
                return this.isUnknownRoad_;
            }

            public int getLevel() {
                return this.level_;
            }

            public String getPath() {
                return this.path_;
            }

            public int getRoadType() {
                return this.roadType_;
            }

            public int getSpath(int i9) {
                return this.spath_.get(i9).intValue();
            }

            public int getSpathCount() {
                return this.spath_.size();
            }

            public List<Integer> getSpathList() {
                return this.spath_;
            }

            public String getStartInstructions() {
                return this.startInstructions_;
            }

            public Steprcs getSteprcs(int i9) {
                return this.steprcs_.get(i9);
            }

            public int getSteprcsCount() {
                return this.steprcs_.size();
            }

            public List<Steprcs> getSteprcsList() {
                return this.steprcs_;
            }

            public int getTurn() {
                return this.turn_;
            }

            public String getUsroadname() {
                return this.usroadname_;
            }

            public boolean hasDirection() {
                return this.hasDirection;
            }

            public boolean hasDistance() {
                return this.hasDistance;
            }

            public boolean hasEndInstructions() {
                return this.hasEndInstructions;
            }

            public boolean hasInstructions() {
                return this.hasInstructions;
            }

            public boolean hasIsUnknownRoad() {
                return this.hasIsUnknownRoad;
            }

            public boolean hasLevel() {
                return this.hasLevel;
            }

            public boolean hasPath() {
                return this.hasPath;
            }

            public boolean hasRoadType() {
                return this.hasRoadType;
            }

            public boolean hasStartInstructions() {
                return this.hasStartInstructions;
            }

            public boolean hasTurn() {
                return this.hasTurn;
            }

            public boolean hasUsroadname() {
                return this.hasUsroadname;
            }

            public Steps setSpath(int i9, int i10) {
                this.spath_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public Steps setSteprcs(int i9, Steprcs steprcs) {
                if (steprcs == null) {
                    return this;
                }
                this.steprcs_.set(i9, steprcs);
                return this;
            }

            public Steps() {
                List list = Collections.EMPTY_LIST;
                this.spath_ = list;
                this.usroadname_ = "";
                this.level_ = 0;
                this.steprcs_ = list;
                this.roadType_ = 0;
                this.isUnknownRoad_ = 0;
                this.cachedSize = -1;
            }

            public final Steps clear() {
                clearDirection();
                clearDistance();
                clearInstructions();
                clearPath();
                clearTurn();
                clearStartInstructions();
                clearEndInstructions();
                clearSpath();
                clearUsroadname();
                clearLevel();
                clearSteprcs();
                clearRoadType();
                clearIsUnknownRoad();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                int iG = 0;
                if (hasDirection()) {
                    iJ = CodedOutputStreamMicro.t(1, getDirection());
                } else {
                    iJ = 0;
                }
                if (hasDistance()) {
                    iJ += CodedOutputStreamMicro.t(2, getDistance());
                }
                if (hasInstructions()) {
                    iJ += CodedOutputStreamMicro.J(3, getInstructions());
                }
                if (hasPath()) {
                    iJ += CodedOutputStreamMicro.J(4, getPath());
                }
                if (hasTurn()) {
                    iJ += CodedOutputStreamMicro.t(5, getTurn());
                }
                if (hasStartInstructions()) {
                    iJ += CodedOutputStreamMicro.J(6, getStartInstructions());
                }
                if (hasEndInstructions()) {
                    iJ += CodedOutputStreamMicro.J(7, getEndInstructions());
                }
                Iterator<Integer> it = getSpathList().iterator();
                while (it.hasNext()) {
                    iG += CodedOutputStreamMicro.G(it.next().intValue());
                }
                int size = iJ + iG + getSpathList().size();
                if (hasUsroadname()) {
                    size += CodedOutputStreamMicro.J(9, getUsroadname());
                }
                if (hasLevel()) {
                    size += CodedOutputStreamMicro.t(10, getLevel());
                }
                Iterator<Steprcs> it2 = getSteprcsList().iterator();
                while (it2.hasNext()) {
                    size += CodedOutputStreamMicro.x(11, it2.next());
                }
                if (hasRoadType()) {
                    size += CodedOutputStreamMicro.t(12, getRoadType());
                }
                if (hasIsUnknownRoad()) {
                    size += CodedOutputStreamMicro.t(13, getIsUnknownRoad());
                }
                this.cachedSize = size;
                return size;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDirection()) {
                    codedOutputStreamMicro.r0(1, getDirection());
                }
                if (hasDistance()) {
                    codedOutputStreamMicro.r0(2, getDistance());
                }
                if (hasInstructions()) {
                    codedOutputStreamMicro.N0(3, getInstructions());
                }
                if (hasPath()) {
                    codedOutputStreamMicro.N0(4, getPath());
                }
                if (hasTurn()) {
                    codedOutputStreamMicro.r0(5, getTurn());
                }
                if (hasStartInstructions()) {
                    codedOutputStreamMicro.N0(6, getStartInstructions());
                }
                if (hasEndInstructions()) {
                    codedOutputStreamMicro.N0(7, getEndInstructions());
                }
                Iterator<Integer> it = getSpathList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.J0(8, it.next().intValue());
                }
                if (hasUsroadname()) {
                    codedOutputStreamMicro.N0(9, getUsroadname());
                }
                if (hasLevel()) {
                    codedOutputStreamMicro.r0(10, getLevel());
                }
                Iterator<Steprcs> it2 = getSteprcsList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.v0(11, it2.next());
                }
                if (hasRoadType()) {
                    codedOutputStreamMicro.r0(12, getRoadType());
                }
                if (hasIsUnknownRoad()) {
                    codedOutputStreamMicro.r0(13, getIsUnknownRoad());
                }
            }
        }

        public static final class Stepts extends c {
            public static final int END_FIELD_NUMBER = 1;
            public static final int STATUS_FIELD_NUMBER = 2;
            private int cachedSize;
            private List<Integer> end_;
            private List<Integer> status_;

            public static Stepts parseFrom(b bVar) throws IOException {
                return new Stepts().m26801mergeFrom(bVar);
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Stepts m26801mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        addEnd(bVar.s());
                    } else if (iH == 16) {
                        addStatus(bVar.s());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public static Stepts parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Stepts) new Stepts().mergeFrom(bArr);
            }

            public Stepts addEnd(int i9) {
                if (this.end_.isEmpty()) {
                    this.end_ = new ArrayList();
                }
                this.end_.add(Integer.valueOf(i9));
                return this;
            }

            public Stepts addStatus(int i9) {
                if (this.status_.isEmpty()) {
                    this.status_ = new ArrayList();
                }
                this.status_.add(Integer.valueOf(i9));
                return this;
            }

            public Stepts clearEnd() {
                this.end_ = Collections.EMPTY_LIST;
                return this;
            }

            public Stepts clearStatus() {
                this.status_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getEnd(int i9) {
                return this.end_.get(i9).intValue();
            }

            public int getEndCount() {
                return this.end_.size();
            }

            public List<Integer> getEndList() {
                return this.end_;
            }

            public int getStatus(int i9) {
                return this.status_.get(i9).intValue();
            }

            public int getStatusCount() {
                return this.status_.size();
            }

            public List<Integer> getStatusList() {
                return this.status_;
            }

            public Stepts setEnd(int i9, int i10) {
                this.end_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public Stepts setStatus(int i9, int i10) {
                this.status_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public Stepts() {
                List<Integer> list = Collections.EMPTY_LIST;
                this.end_ = list;
                this.status_ = list;
                this.cachedSize = -1;
            }

            public final Stepts clear() {
                clearEnd();
                clearStatus();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                Iterator<Integer> it = getEndList().iterator();
                int iU = 0;
                int iU2 = 0;
                while (it.hasNext()) {
                    iU2 += CodedOutputStreamMicro.u(it.next().intValue());
                }
                int size = iU2 + getEndList().size();
                Iterator<Integer> it2 = getStatusList().iterator();
                while (it2.hasNext()) {
                    iU += CodedOutputStreamMicro.u(it2.next().intValue());
                }
                int size2 = size + iU + getStatusList().size();
                this.cachedSize = size2;
                return size2;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<Integer> it = getEndList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.r0(1, it.next().intValue());
                }
                Iterator<Integer> it2 = getStatusList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.r0(2, it2.next().intValue());
                }
            }
        }

        public static final class Taxis extends c {
            public static final int TOTAL_PRICE_FIELD_NUMBER = 1;
            private boolean hasTotalPrice;
            private String totalPrice_ = "";
            private int cachedSize = -1;

            public static Taxis parseFrom(b bVar) throws IOException {
                return new Taxis().m26802mergeFrom(bVar);
            }

            public Taxis clearTotalPrice() {
                this.hasTotalPrice = false;
                this.totalPrice_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Taxis m26802mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        setTotalPrice(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public Taxis setTotalPrice(String str) {
                this.hasTotalPrice = true;
                this.totalPrice_ = str;
                return this;
            }

            public static Taxis parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Taxis) new Taxis().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getTotalPrice() {
                return this.totalPrice_;
            }

            public boolean hasTotalPrice() {
                return this.hasTotalPrice;
            }

            public final Taxis clear() {
                clearTotalPrice();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                if (hasTotalPrice()) {
                    iJ = CodedOutputStreamMicro.J(1, getTotalPrice());
                } else {
                    iJ = 0;
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasTotalPrice()) {
                    codedOutputStreamMicro.N0(1, getTotalPrice());
                }
            }
        }

        public static final class Traffics extends c {
            public static final int CONGESTION_LENGTH_FIELD_NUMBER = 3;
            public static final int DIGEST_FIELD_NUMBER = 1;
            public static final int LEGS_FIELD_NUMBER = 2;
            public static final int UGC_TIPS_FIELD_NUMBER = 4;
            private boolean hasCongestionLength;
            private boolean hasDigest;
            private boolean hasUgcTips;
            private String digest_ = "";
            private List<Legs> legs_ = Collections.EMPTY_LIST;
            private int congestionLength_ = 0;
            private String ugcTips_ = "";
            private int cachedSize = -1;

            public static final class Legs extends c {
                public static final int DISTANCE_FIELD_NUMBER = 1;
                public static final int DURATION_FIELD_NUMBER = 2;
                public static final int MRSL_FIELD_NUMBER = 4;
                public static final int STEPTIS_FIELD_NUMBER = 3;
                private boolean hasDistance;
                private boolean hasDuration;
                private boolean hasMrsl;
                private int distance_ = 0;
                private int duration_ = 0;
                private List<Steptis> steptis_ = Collections.EMPTY_LIST;
                private String mrsl_ = "";
                private int cachedSize = -1;

                public static final class Steptis extends c {
                    public static final int N_FIELD_NUMBER = 1;
                    public static final int S_FIELD_NUMBER = 2;
                    private boolean hasN;
                    private boolean hasS;

                    /* renamed from: n_ */
                    private int f8449n_ = 0;

                    /* renamed from: s_ */
                    private int f8450s_ = 0;
                    private int cachedSize = -1;

                    public static Steptis parseFrom(b bVar) throws IOException {
                        return new Steptis().m26805mergeFrom(bVar);
                    }

                    public Steptis clearN() {
                        this.hasN = false;
                        this.f8449n_ = 0;
                        return this;
                    }

                    public Steptis clearS() {
                        this.hasS = false;
                        this.f8450s_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                    public Steptis m26805mergeFrom(b bVar) throws IOException {
                        while (true) {
                            int iH = bVar.H();
                            if (iH == 0) {
                                break;
                            }
                            if (iH == 8) {
                                setN(bVar.s());
                            } else if (iH == 16) {
                                setS(bVar.s());
                            } else if (!parseUnknownField(bVar, iH)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public Steptis setN(int i9) {
                        this.hasN = true;
                        this.f8449n_ = i9;
                        return this;
                    }

                    public Steptis setS(int i9) {
                        this.hasS = true;
                        this.f8450s_ = i9;
                        return this;
                    }

                    public static Steptis parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (Steptis) new Steptis().mergeFrom(bArr);
                    }

                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getN() {
                        return this.f8449n_;
                    }

                    public int getS() {
                        return this.f8450s_;
                    }

                    public boolean hasN() {
                        return this.hasN;
                    }

                    public boolean hasS() {
                        return this.hasS;
                    }

                    public final Steptis clear() {
                        clearN();
                        clearS();
                        this.cachedSize = -1;
                        return this;
                    }

                    public int getSerializedSize() {
                        int iT;
                        if (hasN()) {
                            iT = CodedOutputStreamMicro.t(1, getN());
                        } else {
                            iT = 0;
                        }
                        if (hasS()) {
                            iT += CodedOutputStreamMicro.t(2, getS());
                        }
                        this.cachedSize = iT;
                        return iT;
                    }

                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasN()) {
                            codedOutputStreamMicro.r0(1, getN());
                        }
                        if (hasS()) {
                            codedOutputStreamMicro.r0(2, getS());
                        }
                    }
                }

                public static Legs parseFrom(b bVar) throws IOException {
                    return new Legs().m26804mergeFrom(bVar);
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

                public Legs clearMrsl() {
                    this.hasMrsl = false;
                    this.mrsl_ = "";
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public Legs m26804mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setDistance(bVar.s());
                        } else if (iH == 16) {
                            setDuration(bVar.s());
                        } else if (iH == 26) {
                            Steptis steptis = new Steptis();
                            bVar.u(steptis);
                            addSteptis(steptis);
                        } else if (iH == 34) {
                            setMrsl(bVar.G());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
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

                public Legs setMrsl(String str) {
                    this.hasMrsl = true;
                    this.mrsl_ = str;
                    return this;
                }

                public static Legs parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Legs) new Legs().mergeFrom(bArr);
                }

                public Legs addSteptis(Steptis steptis) {
                    if (steptis == null) {
                        return this;
                    }
                    if (this.steptis_.isEmpty()) {
                        this.steptis_ = new ArrayList();
                    }
                    this.steptis_.add(steptis);
                    return this;
                }

                public Legs clearSteptis() {
                    this.steptis_ = Collections.EMPTY_LIST;
                    return this;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getDistance() {
                    return this.distance_;
                }

                public int getDuration() {
                    return this.duration_;
                }

                public String getMrsl() {
                    return this.mrsl_;
                }

                public Steptis getSteptis(int i9) {
                    return this.steptis_.get(i9);
                }

                public int getSteptisCount() {
                    return this.steptis_.size();
                }

                public List<Steptis> getSteptisList() {
                    return this.steptis_;
                }

                public boolean hasDistance() {
                    return this.hasDistance;
                }

                public boolean hasDuration() {
                    return this.hasDuration;
                }

                public boolean hasMrsl() {
                    return this.hasMrsl;
                }

                public Legs setSteptis(int i9, Steptis steptis) {
                    if (steptis == null) {
                        return this;
                    }
                    this.steptis_.set(i9, steptis);
                    return this;
                }

                public final Legs clear() {
                    clearDistance();
                    clearDuration();
                    clearSteptis();
                    clearMrsl();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iJ;
                    if (hasDistance()) {
                        iJ = CodedOutputStreamMicro.t(1, getDistance());
                    } else {
                        iJ = 0;
                    }
                    if (hasDuration()) {
                        iJ += CodedOutputStreamMicro.t(2, getDuration());
                    }
                    Iterator<Steptis> it = getSteptisList().iterator();
                    while (it.hasNext()) {
                        iJ += CodedOutputStreamMicro.x(3, it.next());
                    }
                    if (hasMrsl()) {
                        iJ += CodedOutputStreamMicro.J(4, getMrsl());
                    }
                    this.cachedSize = iJ;
                    return iJ;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasDistance()) {
                        codedOutputStreamMicro.r0(1, getDistance());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.r0(2, getDuration());
                    }
                    Iterator<Steptis> it = getSteptisList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.v0(3, it.next());
                    }
                    if (hasMrsl()) {
                        codedOutputStreamMicro.N0(4, getMrsl());
                    }
                }
            }

            public static Traffics parseFrom(b bVar) throws IOException {
                return new Traffics().m26803mergeFrom(bVar);
            }

            public Traffics clearCongestionLength() {
                this.hasCongestionLength = false;
                this.congestionLength_ = 0;
                return this;
            }

            public Traffics clearDigest() {
                this.hasDigest = false;
                this.digest_ = "";
                return this;
            }

            public Traffics clearUgcTips() {
                this.hasUgcTips = false;
                this.ugcTips_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public Traffics m26803mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        setDigest(bVar.G());
                    } else if (iH == 18) {
                        Legs legs = new Legs();
                        bVar.u(legs);
                        addLegs(legs);
                    } else if (iH == 24) {
                        setCongestionLength(bVar.s());
                    } else if (iH == 34) {
                        setUgcTips(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public Traffics setCongestionLength(int i9) {
                this.hasCongestionLength = true;
                this.congestionLength_ = i9;
                return this;
            }

            public Traffics setDigest(String str) {
                this.hasDigest = true;
                this.digest_ = str;
                return this;
            }

            public Traffics setUgcTips(String str) {
                this.hasUgcTips = true;
                this.ugcTips_ = str;
                return this;
            }

            public static Traffics parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Traffics) new Traffics().mergeFrom(bArr);
            }

            public Traffics addLegs(Legs legs) {
                if (legs == null) {
                    return this;
                }
                if (this.legs_.isEmpty()) {
                    this.legs_ = new ArrayList();
                }
                this.legs_.add(legs);
                return this;
            }

            public Traffics clearLegs() {
                this.legs_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getCongestionLength() {
                return this.congestionLength_;
            }

            public String getDigest() {
                return this.digest_;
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

            public String getUgcTips() {
                return this.ugcTips_;
            }

            public boolean hasCongestionLength() {
                return this.hasCongestionLength;
            }

            public boolean hasDigest() {
                return this.hasDigest;
            }

            public boolean hasUgcTips() {
                return this.hasUgcTips;
            }

            public Traffics setLegs(int i9, Legs legs) {
                if (legs == null) {
                    return this;
                }
                this.legs_.set(i9, legs);
                return this;
            }

            public final Traffics clear() {
                clearDigest();
                clearLegs();
                clearCongestionLength();
                clearUgcTips();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                if (hasDigest()) {
                    iJ = CodedOutputStreamMicro.J(1, getDigest());
                } else {
                    iJ = 0;
                }
                Iterator<Legs> it = getLegsList().iterator();
                while (it.hasNext()) {
                    iJ += CodedOutputStreamMicro.x(2, it.next());
                }
                if (hasCongestionLength()) {
                    iJ += CodedOutputStreamMicro.t(3, getCongestionLength());
                }
                if (hasUgcTips()) {
                    iJ += CodedOutputStreamMicro.J(4, getUgcTips());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDigest()) {
                    codedOutputStreamMicro.N0(1, getDigest());
                }
                Iterator<Legs> it = getLegsList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.v0(2, it.next());
                }
                if (hasCongestionLength()) {
                    codedOutputStreamMicro.r0(3, getCongestionLength());
                }
                if (hasUgcTips()) {
                    codedOutputStreamMicro.N0(4, getUgcTips());
                }
            }
        }

        public static final class WalkInfoT extends c {
            public static final int DIST_FIELD_NUMBER = 1;
            public static final int PT_FIELD_NUMBER = 2;
            private boolean hasDist;
            private int dist_ = 0;
            private List<Integer> pt_ = Collections.EMPTY_LIST;
            private int cachedSize = -1;

            public static WalkInfoT parseFrom(b bVar) throws IOException {
                return new WalkInfoT().m26806mergeFrom(bVar);
            }

            public WalkInfoT clearDist() {
                this.hasDist = false;
                this.dist_ = 0;
                return this;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public WalkInfoT m26806mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setDist(bVar.s());
                    } else if (iH == 16) {
                        addPt(bVar.s());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public WalkInfoT setDist(int i9) {
                this.hasDist = true;
                this.dist_ = i9;
                return this;
            }

            public static WalkInfoT parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (WalkInfoT) new WalkInfoT().mergeFrom(bArr);
            }

            public WalkInfoT addPt(int i9) {
                if (this.pt_.isEmpty()) {
                    this.pt_ = new ArrayList();
                }
                this.pt_.add(Integer.valueOf(i9));
                return this;
            }

            public WalkInfoT clearPt() {
                this.pt_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getDist() {
                return this.dist_;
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

            public boolean hasDist() {
                return this.hasDist;
            }

            public final boolean isInitialized() {
                return this.hasDist;
            }

            public WalkInfoT setPt(int i9, int i10) {
                this.pt_.set(i9, Integer.valueOf(i10));
                return this;
            }

            public final WalkInfoT clear() {
                clearDist();
                clearPt();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iT;
                int iU = 0;
                if (hasDist()) {
                    iT = CodedOutputStreamMicro.t(1, getDist());
                } else {
                    iT = 0;
                }
                Iterator<Integer> it = getPtList().iterator();
                while (it.hasNext()) {
                    iU += CodedOutputStreamMicro.u(it.next().intValue());
                }
                int size = iT + iU + getPtList().size();
                this.cachedSize = size;
                return size;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDist()) {
                    codedOutputStreamMicro.r0(1, getDist());
                }
                Iterator<Integer> it = getPtList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.r0(2, it.next().intValue());
                }
            }
        }

        public static final class YellowTipsList extends c {
            public static final int MRSL_FIELD_NUMBER = 2;
            public static final int YELLOW_TIPS_INFO_FIELD_NUMBER = 1;
            private boolean hasMrsl;
            private List<YellowTipsInfo> yellowTipsInfo_ = Collections.EMPTY_LIST;
            private String mrsl_ = "";
            private int cachedSize = -1;

            public static final class YellowTipsInfo extends c {
                public static final int ASSIST_INFO_FIELD_NUMBER = 3;
                public static final int BACK_COLOR_ID_FIELD_NUMBER = 6;
                public static final int DISPLAY_POS_FIELD_NUMBER = 20;
                public static final int END_BTN_FIELD_NUMBER = 7;
                public static final int EVENT_ID_FIELD_NUMBER = 13;
                public static final int EVENT_TYPE_FIELD_NUMBER = 14;
                public static final int EXPLAIN_BUBBLE_FIELD_NUMBER = 19;
                public static final int EXPLAIN_SUB_TITLE_FIELD_NUMBER = 18;
                public static final int EXPLAIN_TITLE_FIELD_NUMBER = 8;
                public static final int ICON_ID_FIELD_NUMBER = 5;
                public static final int IMAGE_EXPLAIN_FIELD_NUMBER = 16;
                public static final int IMAGE_URL_FIELD_NUMBER = 15;
                public static final int JUMP_FLAG_FIELD_NUMBER = 11;
                public static final int NEW_PATTERN_FIELD_NUMBER = 17;
                public static final int PANEL_FLAG_FIELD_NUMBER = 12;
                public static final int PERMIT_INFO_ID_FIELD_NUMBER = 9;
                public static final int ROAD_NO_FIELD_NUMBER = 10;
                public static final int SUB_TITLE_FIELD_NUMBER = 2;
                public static final int TIP_ID_FIELD_NUMBER = 4;
                public static final int TITLE_FIELD_NUMBER = 1;
                private int cachedSize;
                private int displayPos_;
                private List<end_button_info> endBtn_;
                private String eventId_;
                private int eventType_;
                private explain_bubble_t explainBubble_;
                private String explainSubTitle_;
                private String explainTitle_;
                private boolean hasAssistInfo;
                private boolean hasBackColorId;
                private boolean hasDisplayPos;
                private boolean hasEventId;
                private boolean hasEventType;
                private boolean hasExplainBubble;
                private boolean hasExplainSubTitle;
                private boolean hasExplainTitle;
                private boolean hasIconId;
                private boolean hasJumpFlag;
                private boolean hasNewPattern;
                private boolean hasPanelFlag;
                private boolean hasPermitInfoId;
                private boolean hasRoadNo;
                private boolean hasSubTitle;
                private boolean hasTipId;
                private boolean hasTitle;
                private List<String> imageExplain_;
                private List<String> imageUrl_;
                private int jumpFlag_;
                private int newPattern_;
                private int panelFlag_;
                private String permitInfoId_;
                private int roadNo_;
                private String title_ = "";
                private String subTitle_ = "";
                private String assistInfo_ = "";
                private int tipId_ = 0;
                private int iconId_ = 0;
                private int backColorId_ = 0;

                public static YellowTipsInfo parseFrom(b bVar) throws IOException {
                    return new YellowTipsInfo().m26808mergeFrom(bVar);
                }

                public YellowTipsInfo clearAssistInfo() {
                    this.hasAssistInfo = false;
                    this.assistInfo_ = "";
                    return this;
                }

                public YellowTipsInfo clearBackColorId() {
                    this.hasBackColorId = false;
                    this.backColorId_ = 0;
                    return this;
                }

                public YellowTipsInfo clearDisplayPos() {
                    this.hasDisplayPos = false;
                    this.displayPos_ = 0;
                    return this;
                }

                public YellowTipsInfo clearEventId() {
                    this.hasEventId = false;
                    this.eventId_ = "";
                    return this;
                }

                public YellowTipsInfo clearEventType() {
                    this.hasEventType = false;
                    this.eventType_ = 0;
                    return this;
                }

                public YellowTipsInfo clearExplainBubble() {
                    this.hasExplainBubble = false;
                    this.explainBubble_ = null;
                    return this;
                }

                public YellowTipsInfo clearExplainSubTitle() {
                    this.hasExplainSubTitle = false;
                    this.explainSubTitle_ = "";
                    return this;
                }

                public YellowTipsInfo clearExplainTitle() {
                    this.hasExplainTitle = false;
                    this.explainTitle_ = "";
                    return this;
                }

                public YellowTipsInfo clearIconId() {
                    this.hasIconId = false;
                    this.iconId_ = 0;
                    return this;
                }

                public YellowTipsInfo clearJumpFlag() {
                    this.hasJumpFlag = false;
                    this.jumpFlag_ = 0;
                    return this;
                }

                public YellowTipsInfo clearNewPattern() {
                    this.hasNewPattern = false;
                    this.newPattern_ = 0;
                    return this;
                }

                public YellowTipsInfo clearPanelFlag() {
                    this.hasPanelFlag = false;
                    this.panelFlag_ = 0;
                    return this;
                }

                public YellowTipsInfo clearPermitInfoId() {
                    this.hasPermitInfoId = false;
                    this.permitInfoId_ = "";
                    return this;
                }

                public YellowTipsInfo clearRoadNo() {
                    this.hasRoadNo = false;
                    this.roadNo_ = 0;
                    return this;
                }

                public YellowTipsInfo clearSubTitle() {
                    this.hasSubTitle = false;
                    this.subTitle_ = "";
                    return this;
                }

                public YellowTipsInfo clearTipId() {
                    this.hasTipId = false;
                    this.tipId_ = 0;
                    return this;
                }

                public YellowTipsInfo clearTitle() {
                    this.hasTitle = false;
                    this.title_ = "";
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public YellowTipsInfo m26808mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        switch (iH) {
                            case 0:
                                break;
                            case 10:
                                setTitle(bVar.G());
                                break;
                            case 18:
                                setSubTitle(bVar.G());
                                break;
                            case 26:
                                setAssistInfo(bVar.G());
                                break;
                            case 32:
                                setTipId(bVar.s());
                                break;
                            case 40:
                                setIconId(bVar.s());
                                break;
                            case 48:
                                setBackColorId(bVar.s());
                                break;
                            case 58:
                                end_button_info end_button_infoVar = new end_button_info();
                                bVar.u(end_button_infoVar);
                                addEndBtn(end_button_infoVar);
                                break;
                            case 66:
                                setExplainTitle(bVar.G());
                                break;
                            case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                                setPermitInfoId(bVar.G());
                                break;
                            case 80:
                                setRoadNo(bVar.s());
                                break;
                            case 88:
                                setJumpFlag(bVar.s());
                                break;
                            case InterfaceC5687r.f17513T /* 96 */:
                                setPanelFlag(bVar.s());
                                break;
                            case 106:
                                setEventId(bVar.G());
                                break;
                            case 112:
                                setEventType(bVar.s());
                                break;
                            case 122:
                                addImageUrl(bVar.G());
                                break;
                            case InterfaceC5687r.f17579r0 /* 130 */:
                                addImageExplain(bVar.G());
                                break;
                            case InterfaceC5687r.f17588u0 /* 136 */:
                                setNewPattern(bVar.s());
                                break;
                            case InterfaceC5687r.f17599z0 /* 146 */:
                                setExplainSubTitle(bVar.G());
                                break;
                            case InterfaceC5687r.f17490H0 /* 154 */:
                                explain_bubble_t explain_bubble_tVar = new explain_bubble_t();
                                bVar.u(explain_bubble_tVar);
                                setExplainBubble(explain_bubble_tVar);
                                break;
                            case 160:
                                setDisplayPos(bVar.s());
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

                public YellowTipsInfo setAssistInfo(String str) {
                    this.hasAssistInfo = true;
                    this.assistInfo_ = str;
                    return this;
                }

                public YellowTipsInfo setBackColorId(int i9) {
                    this.hasBackColorId = true;
                    this.backColorId_ = i9;
                    return this;
                }

                public YellowTipsInfo setDisplayPos(int i9) {
                    this.hasDisplayPos = true;
                    this.displayPos_ = i9;
                    return this;
                }

                public YellowTipsInfo setEventId(String str) {
                    this.hasEventId = true;
                    this.eventId_ = str;
                    return this;
                }

                public YellowTipsInfo setEventType(int i9) {
                    this.hasEventType = true;
                    this.eventType_ = i9;
                    return this;
                }

                public YellowTipsInfo setExplainSubTitle(String str) {
                    this.hasExplainSubTitle = true;
                    this.explainSubTitle_ = str;
                    return this;
                }

                public YellowTipsInfo setExplainTitle(String str) {
                    this.hasExplainTitle = true;
                    this.explainTitle_ = str;
                    return this;
                }

                public YellowTipsInfo setIconId(int i9) {
                    this.hasIconId = true;
                    this.iconId_ = i9;
                    return this;
                }

                public YellowTipsInfo setJumpFlag(int i9) {
                    this.hasJumpFlag = true;
                    this.jumpFlag_ = i9;
                    return this;
                }

                public YellowTipsInfo setNewPattern(int i9) {
                    this.hasNewPattern = true;
                    this.newPattern_ = i9;
                    return this;
                }

                public YellowTipsInfo setPanelFlag(int i9) {
                    this.hasPanelFlag = true;
                    this.panelFlag_ = i9;
                    return this;
                }

                public YellowTipsInfo setPermitInfoId(String str) {
                    this.hasPermitInfoId = true;
                    this.permitInfoId_ = str;
                    return this;
                }

                public YellowTipsInfo setRoadNo(int i9) {
                    this.hasRoadNo = true;
                    this.roadNo_ = i9;
                    return this;
                }

                public YellowTipsInfo setSubTitle(String str) {
                    this.hasSubTitle = true;
                    this.subTitle_ = str;
                    return this;
                }

                public YellowTipsInfo setTipId(int i9) {
                    this.hasTipId = true;
                    this.tipId_ = i9;
                    return this;
                }

                public YellowTipsInfo setTitle(String str) {
                    this.hasTitle = true;
                    this.title_ = str;
                    return this;
                }

                public static YellowTipsInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (YellowTipsInfo) new YellowTipsInfo().mergeFrom(bArr);
                }

                public YellowTipsInfo addEndBtn(end_button_info end_button_infoVar) {
                    if (end_button_infoVar == null) {
                        return this;
                    }
                    if (this.endBtn_.isEmpty()) {
                        this.endBtn_ = new ArrayList();
                    }
                    this.endBtn_.add(end_button_infoVar);
                    return this;
                }

                public YellowTipsInfo clearEndBtn() {
                    this.endBtn_ = Collections.EMPTY_LIST;
                    return this;
                }

                public YellowTipsInfo clearImageExplain() {
                    this.imageExplain_ = Collections.EMPTY_LIST;
                    return this;
                }

                public YellowTipsInfo clearImageUrl() {
                    this.imageUrl_ = Collections.EMPTY_LIST;
                    return this;
                }

                public String getAssistInfo() {
                    return this.assistInfo_;
                }

                public int getBackColorId() {
                    return this.backColorId_;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getDisplayPos() {
                    return this.displayPos_;
                }

                public end_button_info getEndBtn(int i9) {
                    return this.endBtn_.get(i9);
                }

                public int getEndBtnCount() {
                    return this.endBtn_.size();
                }

                public List<end_button_info> getEndBtnList() {
                    return this.endBtn_;
                }

                public String getEventId() {
                    return this.eventId_;
                }

                public int getEventType() {
                    return this.eventType_;
                }

                public explain_bubble_t getExplainBubble() {
                    return this.explainBubble_;
                }

                public String getExplainSubTitle() {
                    return this.explainSubTitle_;
                }

                public String getExplainTitle() {
                    return this.explainTitle_;
                }

                public int getIconId() {
                    return this.iconId_;
                }

                public String getImageExplain(int i9) {
                    return this.imageExplain_.get(i9);
                }

                public int getImageExplainCount() {
                    return this.imageExplain_.size();
                }

                public List<String> getImageExplainList() {
                    return this.imageExplain_;
                }

                public String getImageUrl(int i9) {
                    return this.imageUrl_.get(i9);
                }

                public int getImageUrlCount() {
                    return this.imageUrl_.size();
                }

                public List<String> getImageUrlList() {
                    return this.imageUrl_;
                }

                public int getJumpFlag() {
                    return this.jumpFlag_;
                }

                public int getNewPattern() {
                    return this.newPattern_;
                }

                public int getPanelFlag() {
                    return this.panelFlag_;
                }

                public String getPermitInfoId() {
                    return this.permitInfoId_;
                }

                public int getRoadNo() {
                    return this.roadNo_;
                }

                public String getSubTitle() {
                    return this.subTitle_;
                }

                public int getTipId() {
                    return this.tipId_;
                }

                public String getTitle() {
                    return this.title_;
                }

                public boolean hasAssistInfo() {
                    return this.hasAssistInfo;
                }

                public boolean hasBackColorId() {
                    return this.hasBackColorId;
                }

                public boolean hasDisplayPos() {
                    return this.hasDisplayPos;
                }

                public boolean hasEventId() {
                    return this.hasEventId;
                }

                public boolean hasEventType() {
                    return this.hasEventType;
                }

                public boolean hasExplainBubble() {
                    return this.hasExplainBubble;
                }

                public boolean hasExplainSubTitle() {
                    return this.hasExplainSubTitle;
                }

                public boolean hasExplainTitle() {
                    return this.hasExplainTitle;
                }

                public boolean hasIconId() {
                    return this.hasIconId;
                }

                public boolean hasJumpFlag() {
                    return this.hasJumpFlag;
                }

                public boolean hasNewPattern() {
                    return this.hasNewPattern;
                }

                public boolean hasPanelFlag() {
                    return this.hasPanelFlag;
                }

                public boolean hasPermitInfoId() {
                    return this.hasPermitInfoId;
                }

                public boolean hasRoadNo() {
                    return this.hasRoadNo;
                }

                public boolean hasSubTitle() {
                    return this.hasSubTitle;
                }

                public boolean hasTipId() {
                    return this.hasTipId;
                }

                public boolean hasTitle() {
                    return this.hasTitle;
                }

                public final boolean isInitialized() {
                    if (!this.hasTitle || !this.hasTipId) {
                        return false;
                    }
                    Iterator<end_button_info> it = getEndBtnList().iterator();
                    while (it.hasNext()) {
                        if (!it.next().isInitialized()) {
                            return false;
                        }
                    }
                    return !hasExplainBubble() || getExplainBubble().isInitialized();
                }

                public YellowTipsInfo setEndBtn(int i9, end_button_info end_button_infoVar) {
                    if (end_button_infoVar == null) {
                        return this;
                    }
                    this.endBtn_.set(i9, end_button_infoVar);
                    return this;
                }

                public YellowTipsInfo setExplainBubble(explain_bubble_t explain_bubble_tVar) {
                    if (explain_bubble_tVar == null) {
                        return clearExplainBubble();
                    }
                    this.hasExplainBubble = true;
                    this.explainBubble_ = explain_bubble_tVar;
                    return this;
                }

                public YellowTipsInfo() {
                    List list = Collections.EMPTY_LIST;
                    this.endBtn_ = list;
                    this.explainTitle_ = "";
                    this.permitInfoId_ = "";
                    this.roadNo_ = 0;
                    this.jumpFlag_ = 0;
                    this.panelFlag_ = 0;
                    this.eventId_ = "";
                    this.eventType_ = 0;
                    this.imageUrl_ = list;
                    this.imageExplain_ = list;
                    this.newPattern_ = 0;
                    this.explainSubTitle_ = "";
                    this.explainBubble_ = null;
                    this.displayPos_ = 0;
                    this.cachedSize = -1;
                }

                public YellowTipsInfo addImageExplain(String str) {
                    str.getClass();
                    if (this.imageExplain_.isEmpty()) {
                        this.imageExplain_ = new ArrayList();
                    }
                    this.imageExplain_.add(str);
                    return this;
                }

                public YellowTipsInfo addImageUrl(String str) {
                    str.getClass();
                    if (this.imageUrl_.isEmpty()) {
                        this.imageUrl_ = new ArrayList();
                    }
                    this.imageUrl_.add(str);
                    return this;
                }

                public final YellowTipsInfo clear() {
                    clearTitle();
                    clearSubTitle();
                    clearAssistInfo();
                    clearTipId();
                    clearIconId();
                    clearBackColorId();
                    clearEndBtn();
                    clearExplainTitle();
                    clearPermitInfoId();
                    clearRoadNo();
                    clearJumpFlag();
                    clearPanelFlag();
                    clearEventId();
                    clearEventType();
                    clearImageUrl();
                    clearImageExplain();
                    clearNewPattern();
                    clearExplainSubTitle();
                    clearExplainBubble();
                    clearDisplayPos();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    int iK = 0;
                    if (hasTitle()) {
                        iT = CodedOutputStreamMicro.J(1, getTitle());
                    } else {
                        iT = 0;
                    }
                    if (hasSubTitle()) {
                        iT += CodedOutputStreamMicro.J(2, getSubTitle());
                    }
                    if (hasAssistInfo()) {
                        iT += CodedOutputStreamMicro.J(3, getAssistInfo());
                    }
                    if (hasTipId()) {
                        iT += CodedOutputStreamMicro.t(4, getTipId());
                    }
                    if (hasIconId()) {
                        iT += CodedOutputStreamMicro.t(5, getIconId());
                    }
                    if (hasBackColorId()) {
                        iT += CodedOutputStreamMicro.t(6, getBackColorId());
                    }
                    Iterator<end_button_info> it = getEndBtnList().iterator();
                    while (it.hasNext()) {
                        iT += CodedOutputStreamMicro.x(7, it.next());
                    }
                    if (hasExplainTitle()) {
                        iT += CodedOutputStreamMicro.J(8, getExplainTitle());
                    }
                    if (hasPermitInfoId()) {
                        iT += CodedOutputStreamMicro.J(9, getPermitInfoId());
                    }
                    if (hasRoadNo()) {
                        iT += CodedOutputStreamMicro.t(10, getRoadNo());
                    }
                    if (hasJumpFlag()) {
                        iT += CodedOutputStreamMicro.t(11, getJumpFlag());
                    }
                    if (hasPanelFlag()) {
                        iT += CodedOutputStreamMicro.t(12, getPanelFlag());
                    }
                    if (hasEventId()) {
                        iT += CodedOutputStreamMicro.J(13, getEventId());
                    }
                    if (hasEventType()) {
                        iT += CodedOutputStreamMicro.t(14, getEventType());
                    }
                    Iterator<String> it2 = getImageUrlList().iterator();
                    int iK2 = 0;
                    while (it2.hasNext()) {
                        iK2 += CodedOutputStreamMicro.K(it2.next());
                    }
                    int size = iT + iK2 + getImageUrlList().size();
                    Iterator<String> it3 = getImageExplainList().iterator();
                    while (it3.hasNext()) {
                        iK += CodedOutputStreamMicro.K(it3.next());
                    }
                    int size2 = size + iK + (getImageExplainList().size() * 2);
                    if (hasNewPattern()) {
                        size2 += CodedOutputStreamMicro.t(17, getNewPattern());
                    }
                    if (hasExplainSubTitle()) {
                        size2 += CodedOutputStreamMicro.J(18, getExplainSubTitle());
                    }
                    if (hasExplainBubble()) {
                        size2 += CodedOutputStreamMicro.x(19, getExplainBubble());
                    }
                    if (hasDisplayPos()) {
                        size2 += CodedOutputStreamMicro.t(20, getDisplayPos());
                    }
                    this.cachedSize = size2;
                    return size2;
                }

                public YellowTipsInfo setImageExplain(int i9, String str) {
                    str.getClass();
                    this.imageExplain_.set(i9, str);
                    return this;
                }

                public YellowTipsInfo setImageUrl(int i9, String str) {
                    str.getClass();
                    this.imageUrl_.set(i9, str);
                    return this;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasTitle()) {
                        codedOutputStreamMicro.N0(1, getTitle());
                    }
                    if (hasSubTitle()) {
                        codedOutputStreamMicro.N0(2, getSubTitle());
                    }
                    if (hasAssistInfo()) {
                        codedOutputStreamMicro.N0(3, getAssistInfo());
                    }
                    if (hasTipId()) {
                        codedOutputStreamMicro.r0(4, getTipId());
                    }
                    if (hasIconId()) {
                        codedOutputStreamMicro.r0(5, getIconId());
                    }
                    if (hasBackColorId()) {
                        codedOutputStreamMicro.r0(6, getBackColorId());
                    }
                    Iterator<end_button_info> it = getEndBtnList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.v0(7, it.next());
                    }
                    if (hasExplainTitle()) {
                        codedOutputStreamMicro.N0(8, getExplainTitle());
                    }
                    if (hasPermitInfoId()) {
                        codedOutputStreamMicro.N0(9, getPermitInfoId());
                    }
                    if (hasRoadNo()) {
                        codedOutputStreamMicro.r0(10, getRoadNo());
                    }
                    if (hasJumpFlag()) {
                        codedOutputStreamMicro.r0(11, getJumpFlag());
                    }
                    if (hasPanelFlag()) {
                        codedOutputStreamMicro.r0(12, getPanelFlag());
                    }
                    if (hasEventId()) {
                        codedOutputStreamMicro.N0(13, getEventId());
                    }
                    if (hasEventType()) {
                        codedOutputStreamMicro.r0(14, getEventType());
                    }
                    Iterator<String> it2 = getImageUrlList().iterator();
                    while (it2.hasNext()) {
                        codedOutputStreamMicro.N0(15, it2.next());
                    }
                    Iterator<String> it3 = getImageExplainList().iterator();
                    while (it3.hasNext()) {
                        codedOutputStreamMicro.N0(16, it3.next());
                    }
                    if (hasNewPattern()) {
                        codedOutputStreamMicro.r0(17, getNewPattern());
                    }
                    if (hasExplainSubTitle()) {
                        codedOutputStreamMicro.N0(18, getExplainSubTitle());
                    }
                    if (hasExplainBubble()) {
                        codedOutputStreamMicro.v0(19, getExplainBubble());
                    }
                    if (hasDisplayPos()) {
                        codedOutputStreamMicro.r0(20, getDisplayPos());
                    }
                }
            }

            public static final class end_button_info extends c {
                public static final int BACKGROUND_COLOR_FIELD_NUMBER = 8;
                public static final int BORDER_COLOR_FIELD_NUMBER = 7;
                public static final int BTN_TITLE_FIELD_NUMBER = 1;
                public static final int CITYID_FIELD_NUMBER = 6;
                public static final int CNAME_FIELD_NUMBER = 5;
                public static final int END_INPUT_FIELD_NUMBER = 2;
                public static final int SHOW_POINT_FIELD_NUMBER = 3;
                public static final int UID_FIELD_NUMBER = 4;
                private boolean hasBackgroundColor;
                private boolean hasBorderColor;
                private boolean hasBtnTitle;
                private boolean hasCityid;
                private boolean hasCname;
                private boolean hasEndInput;
                private boolean hasShowPoint;
                private boolean hasUid;
                private String btnTitle_ = "";
                private String endInput_ = "";
                private Point showPoint_ = null;
                private String uid_ = "";
                private String cname_ = "";
                private int cityid_ = 0;
                private int borderColor_ = 0;
                private int backgroundColor_ = 0;
                private int cachedSize = -1;

                public static end_button_info parseFrom(b bVar) throws IOException {
                    return new end_button_info().m26809mergeFrom(bVar);
                }

                public end_button_info clearBackgroundColor() {
                    this.hasBackgroundColor = false;
                    this.backgroundColor_ = 0;
                    return this;
                }

                public end_button_info clearBorderColor() {
                    this.hasBorderColor = false;
                    this.borderColor_ = 0;
                    return this;
                }

                public end_button_info clearBtnTitle() {
                    this.hasBtnTitle = false;
                    this.btnTitle_ = "";
                    return this;
                }

                public end_button_info clearCityid() {
                    this.hasCityid = false;
                    this.cityid_ = 0;
                    return this;
                }

                public end_button_info clearCname() {
                    this.hasCname = false;
                    this.cname_ = "";
                    return this;
                }

                public end_button_info clearEndInput() {
                    this.hasEndInput = false;
                    this.endInput_ = "";
                    return this;
                }

                public end_button_info clearShowPoint() {
                    this.hasShowPoint = false;
                    this.showPoint_ = null;
                    return this;
                }

                public end_button_info clearUid() {
                    this.hasUid = false;
                    this.uid_ = "";
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public end_button_info m26809mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 10) {
                            setBtnTitle(bVar.G());
                        } else if (iH == 18) {
                            setEndInput(bVar.G());
                        } else if (iH == 26) {
                            Point point = new Point();
                            bVar.u(point);
                            setShowPoint(point);
                        } else if (iH == 34) {
                            setUid(bVar.G());
                        } else if (iH == 42) {
                            setCname(bVar.G());
                        } else if (iH == 48) {
                            setCityid(bVar.s());
                        } else if (iH == 56) {
                            setBorderColor(bVar.s());
                        } else if (iH == 64) {
                            setBackgroundColor(bVar.s());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public end_button_info setBackgroundColor(int i9) {
                    this.hasBackgroundColor = true;
                    this.backgroundColor_ = i9;
                    return this;
                }

                public end_button_info setBorderColor(int i9) {
                    this.hasBorderColor = true;
                    this.borderColor_ = i9;
                    return this;
                }

                public end_button_info setBtnTitle(String str) {
                    this.hasBtnTitle = true;
                    this.btnTitle_ = str;
                    return this;
                }

                public end_button_info setCityid(int i9) {
                    this.hasCityid = true;
                    this.cityid_ = i9;
                    return this;
                }

                public end_button_info setCname(String str) {
                    this.hasCname = true;
                    this.cname_ = str;
                    return this;
                }

                public end_button_info setEndInput(String str) {
                    this.hasEndInput = true;
                    this.endInput_ = str;
                    return this;
                }

                public end_button_info setUid(String str) {
                    this.hasUid = true;
                    this.uid_ = str;
                    return this;
                }

                public static end_button_info parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (end_button_info) new end_button_info().mergeFrom(bArr);
                }

                public int getBackgroundColor() {
                    return this.backgroundColor_;
                }

                public int getBorderColor() {
                    return this.borderColor_;
                }

                public String getBtnTitle() {
                    return this.btnTitle_;
                }

                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getCityid() {
                    return this.cityid_;
                }

                public String getCname() {
                    return this.cname_;
                }

                public String getEndInput() {
                    return this.endInput_;
                }

                public Point getShowPoint() {
                    return this.showPoint_;
                }

                public String getUid() {
                    return this.uid_;
                }

                public boolean hasBackgroundColor() {
                    return this.hasBackgroundColor;
                }

                public boolean hasBorderColor() {
                    return this.hasBorderColor;
                }

                public boolean hasBtnTitle() {
                    return this.hasBtnTitle;
                }

                public boolean hasCityid() {
                    return this.hasCityid;
                }

                public boolean hasCname() {
                    return this.hasCname;
                }

                public boolean hasEndInput() {
                    return this.hasEndInput;
                }

                public boolean hasShowPoint() {
                    return this.hasShowPoint;
                }

                public boolean hasUid() {
                    return this.hasUid;
                }

                public end_button_info setShowPoint(Point point) {
                    if (point == null) {
                        return clearShowPoint();
                    }
                    this.hasShowPoint = true;
                    this.showPoint_ = point;
                    return this;
                }

                public final end_button_info clear() {
                    clearBtnTitle();
                    clearEndInput();
                    clearShowPoint();
                    clearUid();
                    clearCname();
                    clearCityid();
                    clearBorderColor();
                    clearBackgroundColor();
                    this.cachedSize = -1;
                    return this;
                }

                public int getSerializedSize() {
                    int iT;
                    if (hasBtnTitle()) {
                        iT = CodedOutputStreamMicro.J(1, getBtnTitle());
                    } else {
                        iT = 0;
                    }
                    if (hasEndInput()) {
                        iT += CodedOutputStreamMicro.J(2, getEndInput());
                    }
                    if (hasShowPoint()) {
                        iT += CodedOutputStreamMicro.x(3, getShowPoint());
                    }
                    if (hasUid()) {
                        iT += CodedOutputStreamMicro.J(4, getUid());
                    }
                    if (hasCname()) {
                        iT += CodedOutputStreamMicro.J(5, getCname());
                    }
                    if (hasCityid()) {
                        iT += CodedOutputStreamMicro.t(6, getCityid());
                    }
                    if (hasBorderColor()) {
                        iT += CodedOutputStreamMicro.t(7, getBorderColor());
                    }
                    if (hasBackgroundColor()) {
                        iT += CodedOutputStreamMicro.t(8, getBackgroundColor());
                    }
                    this.cachedSize = iT;
                    return iT;
                }

                public final boolean isInitialized() {
                    if (hasShowPoint() && !getShowPoint().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasBtnTitle()) {
                        codedOutputStreamMicro.N0(1, getBtnTitle());
                    }
                    if (hasEndInput()) {
                        codedOutputStreamMicro.N0(2, getEndInput());
                    }
                    if (hasShowPoint()) {
                        codedOutputStreamMicro.v0(3, getShowPoint());
                    }
                    if (hasUid()) {
                        codedOutputStreamMicro.N0(4, getUid());
                    }
                    if (hasCname()) {
                        codedOutputStreamMicro.N0(5, getCname());
                    }
                    if (hasCityid()) {
                        codedOutputStreamMicro.r0(6, getCityid());
                    }
                    if (hasBorderColor()) {
                        codedOutputStreamMicro.r0(7, getBorderColor());
                    }
                    if (hasBackgroundColor()) {
                        codedOutputStreamMicro.r0(8, getBackgroundColor());
                    }
                }
            }

            public static final class explain_bubble_t extends c {
                public static final int CONTENT_FIELD_NUMBER = 3;
                public static final int POINT_FIELD_NUMBER = 2;
                public static final int SUB_CONTENT_FIELD_NUMBER = 4;
                public static final int TYPE_FIELD_NUMBER = 1;
                private boolean hasContent;
                private boolean hasPoint;
                private boolean hasSubContent;
                private boolean hasType;
                private int type_ = 0;
                private Point point_ = null;
                private String content_ = "";
                private String subContent_ = "";
                private int cachedSize = -1;

                public static explain_bubble_t parseFrom(b bVar) throws IOException {
                    return new explain_bubble_t().m26810mergeFrom(bVar);
                }

                public explain_bubble_t clearContent() {
                    this.hasContent = false;
                    this.content_ = "";
                    return this;
                }

                public explain_bubble_t clearPoint() {
                    this.hasPoint = false;
                    this.point_ = null;
                    return this;
                }

                public explain_bubble_t clearSubContent() {
                    this.hasSubContent = false;
                    this.subContent_ = "";
                    return this;
                }

                public explain_bubble_t clearType() {
                    this.hasType = false;
                    this.type_ = 0;
                    return this;
                }

                /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
                public explain_bubble_t m26810mergeFrom(b bVar) throws IOException {
                    while (true) {
                        int iH = bVar.H();
                        if (iH == 0) {
                            break;
                        }
                        if (iH == 8) {
                            setType(bVar.s());
                        } else if (iH == 18) {
                            Point point = new Point();
                            bVar.u(point);
                            setPoint(point);
                        } else if (iH == 26) {
                            setContent(bVar.G());
                        } else if (iH == 34) {
                            setSubContent(bVar.G());
                        } else if (!parseUnknownField(bVar, iH)) {
                            break;
                        }
                    }
                    return this;
                }

                public explain_bubble_t setContent(String str) {
                    this.hasContent = true;
                    this.content_ = str;
                    return this;
                }

                public explain_bubble_t setSubContent(String str) {
                    this.hasSubContent = true;
                    this.subContent_ = str;
                    return this;
                }

                public explain_bubble_t setType(int i9) {
                    this.hasType = true;
                    this.type_ = i9;
                    return this;
                }

                public static explain_bubble_t parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (explain_bubble_t) new explain_bubble_t().mergeFrom(bArr);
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

                public Point getPoint() {
                    return this.point_;
                }

                public String getSubContent() {
                    return this.subContent_;
                }

                public int getType() {
                    return this.type_;
                }

                public boolean hasContent() {
                    return this.hasContent;
                }

                public boolean hasPoint() {
                    return this.hasPoint;
                }

                public boolean hasSubContent() {
                    return this.hasSubContent;
                }

                public boolean hasType() {
                    return this.hasType;
                }

                public explain_bubble_t setPoint(Point point) {
                    if (point == null) {
                        return clearPoint();
                    }
                    this.hasPoint = true;
                    this.point_ = point;
                    return this;
                }

                public final explain_bubble_t clear() {
                    clearType();
                    clearPoint();
                    clearContent();
                    clearSubContent();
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
                    if (hasPoint()) {
                        iJ += CodedOutputStreamMicro.x(2, getPoint());
                    }
                    if (hasContent()) {
                        iJ += CodedOutputStreamMicro.J(3, getContent());
                    }
                    if (hasSubContent()) {
                        iJ += CodedOutputStreamMicro.J(4, getSubContent());
                    }
                    this.cachedSize = iJ;
                    return iJ;
                }

                public final boolean isInitialized() {
                    if (hasPoint() && !getPoint().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasType()) {
                        codedOutputStreamMicro.r0(1, getType());
                    }
                    if (hasPoint()) {
                        codedOutputStreamMicro.v0(2, getPoint());
                    }
                    if (hasContent()) {
                        codedOutputStreamMicro.N0(3, getContent());
                    }
                    if (hasSubContent()) {
                        codedOutputStreamMicro.N0(4, getSubContent());
                    }
                }
            }

            public static YellowTipsList parseFrom(b bVar) throws IOException {
                return new YellowTipsList().m26807mergeFrom(bVar);
            }

            public YellowTipsList clearMrsl() {
                this.hasMrsl = false;
                this.mrsl_ = "";
                return this;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public YellowTipsList m26807mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        YellowTipsInfo yellowTipsInfo = new YellowTipsInfo();
                        bVar.u(yellowTipsInfo);
                        addYellowTipsInfo(yellowTipsInfo);
                    } else if (iH == 18) {
                        setMrsl(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public YellowTipsList setMrsl(String str) {
                this.hasMrsl = true;
                this.mrsl_ = str;
                return this;
            }

            public static YellowTipsList parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (YellowTipsList) new YellowTipsList().mergeFrom(bArr);
            }

            public YellowTipsList addYellowTipsInfo(YellowTipsInfo yellowTipsInfo) {
                if (yellowTipsInfo == null) {
                    return this;
                }
                if (this.yellowTipsInfo_.isEmpty()) {
                    this.yellowTipsInfo_ = new ArrayList();
                }
                this.yellowTipsInfo_.add(yellowTipsInfo);
                return this;
            }

            public YellowTipsList clearYellowTipsInfo() {
                this.yellowTipsInfo_ = Collections.EMPTY_LIST;
                return this;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getMrsl() {
                return this.mrsl_;
            }

            public YellowTipsInfo getYellowTipsInfo(int i9) {
                return this.yellowTipsInfo_.get(i9);
            }

            public int getYellowTipsInfoCount() {
                return this.yellowTipsInfo_.size();
            }

            public List<YellowTipsInfo> getYellowTipsInfoList() {
                return this.yellowTipsInfo_;
            }

            public boolean hasMrsl() {
                return this.hasMrsl;
            }

            public YellowTipsList setYellowTipsInfo(int i9, YellowTipsInfo yellowTipsInfo) {
                if (yellowTipsInfo == null) {
                    return this;
                }
                this.yellowTipsInfo_.set(i9, yellowTipsInfo);
                return this;
            }

            public final YellowTipsList clear() {
                clearYellowTipsInfo();
                clearMrsl();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                Iterator<YellowTipsInfo> it = getYellowTipsInfoList().iterator();
                int iJ = 0;
                while (it.hasNext()) {
                    iJ += CodedOutputStreamMicro.x(1, it.next());
                }
                if (hasMrsl()) {
                    iJ += CodedOutputStreamMicro.J(2, getMrsl());
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public final boolean isInitialized() {
                Iterator<YellowTipsInfo> it = getYellowTipsInfoList().iterator();
                while (it.hasNext()) {
                    if (!it.next().isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<YellowTipsInfo> it = getYellowTipsInfoList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.v0(1, it.next());
                }
                if (hasMrsl()) {
                    codedOutputStreamMicro.N0(2, getMrsl());
                }
            }
        }

        public static Content parseFrom(b bVar) throws IOException {
            return new Content().m26768mergeFrom(bVar);
        }

        public Content clearAvoidJamPrefer() {
            this.hasAvoidJamPrefer = false;
            this.avoidJamPrefer_ = null;
            return this;
        }

        public Content clearCommuterTitleDesc() {
            this.hasCommuterTitleDesc = false;
            this.commuterTitleDesc_ = "";
            return this;
        }

        public Content clearCripType() {
            this.hasCripType = false;
            this.cripType_ = 0;
            return this;
        }

        public Content clearDynamicContent() {
            this.hasDynamicContent = false;
            this.dynamicContent_ = a.c;
            return this;
        }

        public Content clearHeatEffectiveCityFlag() {
            this.hasHeatEffectiveCityFlag = false;
            this.heatEffectiveCityFlag_ = 0;
            return this;
        }

        public Content clearLocalInfoTips() {
            this.hasLocalInfoTips = false;
            this.localInfoTips_ = "";
            return this;
        }

        public Content clearRouteStatus() {
            this.hasRouteStatus = false;
            this.routeStatus_ = 1;
            return this;
        }

        public Content clearSessionid() {
            this.hasSessionid = false;
            this.sessionid_ = "";
            return this;
        }

        public Content clearWalkinf() {
            this.hasWalkinf = false;
            this.walkinf_ = null;
            return this;
        }

        /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public Content m26768mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                switch (iH) {
                    case 0:
                        break;
                    case 10:
                        Routes routes = new Routes();
                        bVar.u(routes);
                        addRoutes(routes);
                        break;
                    case 18:
                        Steps steps = new Steps();
                        bVar.u(steps);
                        addSteps(steps);
                        break;
                    case 26:
                        Stepts stepts = new Stepts();
                        bVar.u(stepts);
                        addStepts(stepts);
                        break;
                    case 34:
                        Taxis taxis = new Taxis();
                        bVar.u(taxis);
                        addTaxis(taxis);
                        break;
                    case 42:
                        Traffics traffics = new Traffics();
                        bVar.u(traffics);
                        addTraffics(traffics);
                        break;
                    case 50:
                        AcciInfos acciInfos = new AcciInfos();
                        bVar.u(acciInfos);
                        addAcciInfos(acciInfos);
                        break;
                    case 56:
                        setRouteStatus(bVar.s());
                        break;
                    case 66:
                        setLocalInfoTips(bVar.G());
                        break;
                    case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                        setSessionid(bVar.G());
                        break;
                    case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                        WalkInfoT walkInfoT = new WalkInfoT();
                        bVar.u(walkInfoT);
                        setWalkinf(walkInfoT);
                        break;
                    case InterfaceC5441d.f15849i /* 90 */:
                        LongDistanceInfo longDistanceInfo = new LongDistanceInfo();
                        bVar.u(longDistanceInfo);
                        addLongDistanceInfo(longDistanceInfo);
                        break;
                    case 98:
                        YellowTipsList yellowTipsList = new YellowTipsList();
                        bVar.u(yellowTipsList);
                        addYellowTipsList(yellowTipsList);
                        break;
                    case 104:
                        setHeatEffectiveCityFlag(bVar.s());
                        break;
                    case 114:
                        addAvoidCarRules(bVar.G());
                        break;
                    case 120:
                        setCripType(bVar.s());
                        break;
                    case InterfaceC5687r.f17579r0 /* 130 */:
                        setCommuterTitleDesc(bVar.G());
                        break;
                    case 138:
                        AvoidJamInfoPrefer avoidJamInfoPrefer = new AvoidJamInfoPrefer();
                        bVar.u(avoidJamInfoPrefer);
                        setAvoidJamPrefer(avoidJamInfoPrefer);
                        break;
                    case InterfaceC5687r.f17599z0 /* 146 */:
                        setDynamicContent(bVar.l());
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

        public Content setCommuterTitleDesc(String str) {
            this.hasCommuterTitleDesc = true;
            this.commuterTitleDesc_ = str;
            return this;
        }

        public Content setCripType(int i9) {
            this.hasCripType = true;
            this.cripType_ = i9;
            return this;
        }

        public Content setDynamicContent(a aVar) {
            this.hasDynamicContent = true;
            this.dynamicContent_ = aVar;
            return this;
        }

        public Content setHeatEffectiveCityFlag(int i9) {
            this.hasHeatEffectiveCityFlag = true;
            this.heatEffectiveCityFlag_ = i9;
            return this;
        }

        public Content setLocalInfoTips(String str) {
            this.hasLocalInfoTips = true;
            this.localInfoTips_ = str;
            return this;
        }

        public Content setRouteStatus(int i9) {
            this.hasRouteStatus = true;
            this.routeStatus_ = i9;
            return this;
        }

        public Content setSessionid(String str) {
            this.hasSessionid = true;
            this.sessionid_ = str;
            return this;
        }

        public static Content parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (Content) new Content().mergeFrom(bArr);
        }

        public Content addAcciInfos(AcciInfos acciInfos) {
            if (acciInfos == null) {
                return this;
            }
            if (this.acciInfos_.isEmpty()) {
                this.acciInfos_ = new ArrayList();
            }
            this.acciInfos_.add(acciInfos);
            return this;
        }

        public Content addLongDistanceInfo(LongDistanceInfo longDistanceInfo) {
            if (longDistanceInfo == null) {
                return this;
            }
            if (this.longDistanceInfo_.isEmpty()) {
                this.longDistanceInfo_ = new ArrayList();
            }
            this.longDistanceInfo_.add(longDistanceInfo);
            return this;
        }

        public Content addRoutes(Routes routes) {
            if (routes == null) {
                return this;
            }
            if (this.routes_.isEmpty()) {
                this.routes_ = new ArrayList();
            }
            this.routes_.add(routes);
            return this;
        }

        public Content addSteps(Steps steps) {
            if (steps == null) {
                return this;
            }
            if (this.steps_.isEmpty()) {
                this.steps_ = new ArrayList();
            }
            this.steps_.add(steps);
            return this;
        }

        public Content addStepts(Stepts stepts) {
            if (stepts == null) {
                return this;
            }
            if (this.stepts_.isEmpty()) {
                this.stepts_ = new ArrayList();
            }
            this.stepts_.add(stepts);
            return this;
        }

        public Content addTaxis(Taxis taxis) {
            if (taxis == null) {
                return this;
            }
            if (this.taxis_.isEmpty()) {
                this.taxis_ = new ArrayList();
            }
            this.taxis_.add(taxis);
            return this;
        }

        public Content addTraffics(Traffics traffics) {
            if (traffics == null) {
                return this;
            }
            if (this.traffics_.isEmpty()) {
                this.traffics_ = new ArrayList();
            }
            this.traffics_.add(traffics);
            return this;
        }

        public Content addYellowTipsList(YellowTipsList yellowTipsList) {
            if (yellowTipsList == null) {
                return this;
            }
            if (this.yellowTipsList_.isEmpty()) {
                this.yellowTipsList_ = new ArrayList();
            }
            this.yellowTipsList_.add(yellowTipsList);
            return this;
        }

        public Content clearAcciInfos() {
            this.acciInfos_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearAvoidCarRules() {
            this.avoidCarRules_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearLongDistanceInfo() {
            this.longDistanceInfo_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearRoutes() {
            this.routes_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearSteps() {
            this.steps_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearStepts() {
            this.stepts_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearTaxis() {
            this.taxis_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearTraffics() {
            this.traffics_ = Collections.EMPTY_LIST;
            return this;
        }

        public Content clearYellowTipsList() {
            this.yellowTipsList_ = Collections.EMPTY_LIST;
            return this;
        }

        public AcciInfos getAcciInfos(int i9) {
            return this.acciInfos_.get(i9);
        }

        public int getAcciInfosCount() {
            return this.acciInfos_.size();
        }

        public List<AcciInfos> getAcciInfosList() {
            return this.acciInfos_;
        }

        public String getAvoidCarRules(int i9) {
            return this.avoidCarRules_.get(i9);
        }

        public int getAvoidCarRulesCount() {
            return this.avoidCarRules_.size();
        }

        public List<String> getAvoidCarRulesList() {
            return this.avoidCarRules_;
        }

        public AvoidJamInfoPrefer getAvoidJamPrefer() {
            return this.avoidJamPrefer_;
        }

        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public String getCommuterTitleDesc() {
            return this.commuterTitleDesc_;
        }

        public int getCripType() {
            return this.cripType_;
        }

        public a getDynamicContent() {
            return this.dynamicContent_;
        }

        public int getHeatEffectiveCityFlag() {
            return this.heatEffectiveCityFlag_;
        }

        public String getLocalInfoTips() {
            return this.localInfoTips_;
        }

        public LongDistanceInfo getLongDistanceInfo(int i9) {
            return this.longDistanceInfo_.get(i9);
        }

        public int getLongDistanceInfoCount() {
            return this.longDistanceInfo_.size();
        }

        public List<LongDistanceInfo> getLongDistanceInfoList() {
            return this.longDistanceInfo_;
        }

        public int getRouteStatus() {
            return this.routeStatus_;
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

        public String getSessionid() {
            return this.sessionid_;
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

        public Stepts getStepts(int i9) {
            return this.stepts_.get(i9);
        }

        public int getSteptsCount() {
            return this.stepts_.size();
        }

        public List<Stepts> getSteptsList() {
            return this.stepts_;
        }

        public Taxis getTaxis(int i9) {
            return this.taxis_.get(i9);
        }

        public int getTaxisCount() {
            return this.taxis_.size();
        }

        public List<Taxis> getTaxisList() {
            return this.taxis_;
        }

        public Traffics getTraffics(int i9) {
            return this.traffics_.get(i9);
        }

        public int getTrafficsCount() {
            return this.traffics_.size();
        }

        public List<Traffics> getTrafficsList() {
            return this.traffics_;
        }

        public WalkInfoT getWalkinf() {
            return this.walkinf_;
        }

        public YellowTipsList getYellowTipsList(int i9) {
            return this.yellowTipsList_.get(i9);
        }

        public int getYellowTipsListCount() {
            return this.yellowTipsList_.size();
        }

        public List<YellowTipsList> getYellowTipsListList() {
            return this.yellowTipsList_;
        }

        public boolean hasAvoidJamPrefer() {
            return this.hasAvoidJamPrefer;
        }

        public boolean hasCommuterTitleDesc() {
            return this.hasCommuterTitleDesc;
        }

        public boolean hasCripType() {
            return this.hasCripType;
        }

        public boolean hasDynamicContent() {
            return this.hasDynamicContent;
        }

        public boolean hasHeatEffectiveCityFlag() {
            return this.hasHeatEffectiveCityFlag;
        }

        public boolean hasLocalInfoTips() {
            return this.hasLocalInfoTips;
        }

        public boolean hasRouteStatus() {
            return this.hasRouteStatus;
        }

        public boolean hasSessionid() {
            return this.hasSessionid;
        }

        public boolean hasWalkinf() {
            return this.hasWalkinf;
        }

        public Content setAcciInfos(int i9, AcciInfos acciInfos) {
            if (acciInfos == null) {
                return this;
            }
            this.acciInfos_.set(i9, acciInfos);
            return this;
        }

        public Content setAvoidJamPrefer(AvoidJamInfoPrefer avoidJamInfoPrefer) {
            if (avoidJamInfoPrefer == null) {
                return clearAvoidJamPrefer();
            }
            this.hasAvoidJamPrefer = true;
            this.avoidJamPrefer_ = avoidJamInfoPrefer;
            return this;
        }

        public Content setLongDistanceInfo(int i9, LongDistanceInfo longDistanceInfo) {
            if (longDistanceInfo == null) {
                return this;
            }
            this.longDistanceInfo_.set(i9, longDistanceInfo);
            return this;
        }

        public Content setRoutes(int i9, Routes routes) {
            if (routes == null) {
                return this;
            }
            this.routes_.set(i9, routes);
            return this;
        }

        public Content setSteps(int i9, Steps steps) {
            if (steps == null) {
                return this;
            }
            this.steps_.set(i9, steps);
            return this;
        }

        public Content setStepts(int i9, Stepts stepts) {
            if (stepts == null) {
                return this;
            }
            this.stepts_.set(i9, stepts);
            return this;
        }

        public Content setTaxis(int i9, Taxis taxis) {
            if (taxis == null) {
                return this;
            }
            this.taxis_.set(i9, taxis);
            return this;
        }

        public Content setTraffics(int i9, Traffics traffics) {
            if (traffics == null) {
                return this;
            }
            this.traffics_.set(i9, traffics);
            return this;
        }

        public Content setWalkinf(WalkInfoT walkInfoT) {
            if (walkInfoT == null) {
                return clearWalkinf();
            }
            this.hasWalkinf = true;
            this.walkinf_ = walkInfoT;
            return this;
        }

        public Content setYellowTipsList(int i9, YellowTipsList yellowTipsList) {
            if (yellowTipsList == null) {
                return this;
            }
            this.yellowTipsList_.set(i9, yellowTipsList);
            return this;
        }

        public Content() {
            List list = Collections.EMPTY_LIST;
            this.routes_ = list;
            this.steps_ = list;
            this.stepts_ = list;
            this.taxis_ = list;
            this.traffics_ = list;
            this.acciInfos_ = list;
            this.routeStatus_ = 1;
            this.localInfoTips_ = "";
            this.sessionid_ = "";
            this.walkinf_ = null;
            this.longDistanceInfo_ = list;
            this.yellowTipsList_ = list;
            this.heatEffectiveCityFlag_ = 0;
            this.avoidCarRules_ = list;
            this.cripType_ = 0;
            this.commuterTitleDesc_ = "";
            this.avoidJamPrefer_ = null;
            this.dynamicContent_ = a.c;
            this.cachedSize = -1;
        }

        public Content addAvoidCarRules(String str) {
            str.getClass();
            if (this.avoidCarRules_.isEmpty()) {
                this.avoidCarRules_ = new ArrayList();
            }
            this.avoidCarRules_.add(str);
            return this;
        }

        public final Content clear() {
            clearRoutes();
            clearSteps();
            clearStepts();
            clearTaxis();
            clearTraffics();
            clearAcciInfos();
            clearRouteStatus();
            clearLocalInfoTips();
            clearSessionid();
            clearWalkinf();
            clearLongDistanceInfo();
            clearYellowTipsList();
            clearHeatEffectiveCityFlag();
            clearAvoidCarRules();
            clearCripType();
            clearCommuterTitleDesc();
            clearAvoidJamPrefer();
            clearDynamicContent();
            this.cachedSize = -1;
            return this;
        }

        public int getSerializedSize() {
            Iterator<Routes> it = getRoutesList().iterator();
            int iK = 0;
            int iT = 0;
            while (it.hasNext()) {
                iT += CodedOutputStreamMicro.x(1, it.next());
            }
            Iterator<Steps> it2 = getStepsList().iterator();
            while (it2.hasNext()) {
                iT += CodedOutputStreamMicro.x(2, it2.next());
            }
            Iterator<Stepts> it3 = getSteptsList().iterator();
            while (it3.hasNext()) {
                iT += CodedOutputStreamMicro.x(3, it3.next());
            }
            Iterator<Taxis> it4 = getTaxisList().iterator();
            while (it4.hasNext()) {
                iT += CodedOutputStreamMicro.x(4, it4.next());
            }
            Iterator<Traffics> it5 = getTrafficsList().iterator();
            while (it5.hasNext()) {
                iT += CodedOutputStreamMicro.x(5, it5.next());
            }
            Iterator<AcciInfos> it6 = getAcciInfosList().iterator();
            while (it6.hasNext()) {
                iT += CodedOutputStreamMicro.x(6, it6.next());
            }
            if (hasRouteStatus()) {
                iT += CodedOutputStreamMicro.t(7, getRouteStatus());
            }
            if (hasLocalInfoTips()) {
                iT += CodedOutputStreamMicro.J(8, getLocalInfoTips());
            }
            if (hasSessionid()) {
                iT += CodedOutputStreamMicro.J(9, getSessionid());
            }
            if (hasWalkinf()) {
                iT += CodedOutputStreamMicro.x(10, getWalkinf());
            }
            Iterator<LongDistanceInfo> it7 = getLongDistanceInfoList().iterator();
            while (it7.hasNext()) {
                iT += CodedOutputStreamMicro.x(11, it7.next());
            }
            Iterator<YellowTipsList> it8 = getYellowTipsListList().iterator();
            while (it8.hasNext()) {
                iT += CodedOutputStreamMicro.x(12, it8.next());
            }
            if (hasHeatEffectiveCityFlag()) {
                iT += CodedOutputStreamMicro.t(13, getHeatEffectiveCityFlag());
            }
            Iterator<String> it9 = getAvoidCarRulesList().iterator();
            while (it9.hasNext()) {
                iK += CodedOutputStreamMicro.K(it9.next());
            }
            int size = iT + iK + getAvoidCarRulesList().size();
            if (hasCripType()) {
                size += CodedOutputStreamMicro.t(15, getCripType());
            }
            if (hasCommuterTitleDesc()) {
                size += CodedOutputStreamMicro.J(16, getCommuterTitleDesc());
            }
            if (hasAvoidJamPrefer()) {
                size += CodedOutputStreamMicro.x(17, getAvoidJamPrefer());
            }
            if (hasDynamicContent()) {
                size += CodedOutputStreamMicro.f(18, getDynamicContent());
            }
            this.cachedSize = size;
            return size;
        }

        public final boolean isInitialized() {
            Iterator<Routes> it = getRoutesList().iterator();
            while (it.hasNext()) {
                if (!it.next().isInitialized()) {
                    return false;
                }
            }
            if (hasWalkinf() && !getWalkinf().isInitialized()) {
                return false;
            }
            Iterator<LongDistanceInfo> it2 = getLongDistanceInfoList().iterator();
            while (it2.hasNext()) {
                if (!it2.next().isInitialized()) {
                    return false;
                }
            }
            Iterator<YellowTipsList> it3 = getYellowTipsListList().iterator();
            while (it3.hasNext()) {
                if (!it3.next().isInitialized()) {
                    return false;
                }
            }
            return true;
        }

        public Content setAvoidCarRules(int i9, String str) {
            str.getClass();
            this.avoidCarRules_.set(i9, str);
            return this;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            Iterator<Routes> it = getRoutesList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.v0(1, it.next());
            }
            Iterator<Steps> it2 = getStepsList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.v0(2, it2.next());
            }
            Iterator<Stepts> it3 = getSteptsList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.v0(3, it3.next());
            }
            Iterator<Taxis> it4 = getTaxisList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.v0(4, it4.next());
            }
            Iterator<Traffics> it5 = getTrafficsList().iterator();
            while (it5.hasNext()) {
                codedOutputStreamMicro.v0(5, it5.next());
            }
            Iterator<AcciInfos> it6 = getAcciInfosList().iterator();
            while (it6.hasNext()) {
                codedOutputStreamMicro.v0(6, it6.next());
            }
            if (hasRouteStatus()) {
                codedOutputStreamMicro.r0(7, getRouteStatus());
            }
            if (hasLocalInfoTips()) {
                codedOutputStreamMicro.N0(8, getLocalInfoTips());
            }
            if (hasSessionid()) {
                codedOutputStreamMicro.N0(9, getSessionid());
            }
            if (hasWalkinf()) {
                codedOutputStreamMicro.v0(10, getWalkinf());
            }
            Iterator<LongDistanceInfo> it7 = getLongDistanceInfoList().iterator();
            while (it7.hasNext()) {
                codedOutputStreamMicro.v0(11, it7.next());
            }
            Iterator<YellowTipsList> it8 = getYellowTipsListList().iterator();
            while (it8.hasNext()) {
                codedOutputStreamMicro.v0(12, it8.next());
            }
            if (hasHeatEffectiveCityFlag()) {
                codedOutputStreamMicro.r0(13, getHeatEffectiveCityFlag());
            }
            Iterator<String> it9 = getAvoidCarRulesList().iterator();
            while (it9.hasNext()) {
                codedOutputStreamMicro.N0(14, it9.next());
            }
            if (hasCripType()) {
                codedOutputStreamMicro.r0(15, getCripType());
            }
            if (hasCommuterTitleDesc()) {
                codedOutputStreamMicro.N0(16, getCommuterTitleDesc());
            }
            if (hasAvoidJamPrefer()) {
                codedOutputStreamMicro.v0(17, getAvoidJamPrefer());
            }
            if (hasDynamicContent()) {
                codedOutputStreamMicro.d0(18, getDynamicContent());
            }
        }
    }

    public static final class Option extends c {
        public static final int AVOID_JAM_FIELD_NUMBER = 1;
        public static final int END_BID_FIELD_NUMBER = 15;
        public static final int END_FIELD_NUMBER = 6;
        public static final int END_NAME_FIELD_NUMBER = 4;
        public static final int FUTURE_ROUTEETA_INFO_FIELD_NUMBER = 16;
        public static final int IS_LONG_DISTANCE_FIELD_NUMBER = 12;
        public static final int IS_RC_PREDICATION_FIELD_NUMBER = 17;
        public static final int LOCAL_INFO_URL_FIELD_NUMBER = 11;
        public static final int NAVI_TYPE_FIELD_NUMBER = 13;
        public static final int PREFER_FIELD_NUMBER = 8;
        public static final int ROUTE_PLAN_NET_MODE_FIELD_NUMBER = 10;
        public static final int Route_Plan_Net_Mode_Offline = 1;
        public static final int Route_Plan_Net_Mode_Offline2Online = 3;
        public static final int Route_Plan_Net_Mode_Online = 0;
        public static final int Route_Plan_Net_Mode_Online2Offline = 2;
        public static final int START_BID_FIELD_NUMBER = 14;
        public static final int START_FIELD_NUMBER = 5;
        public static final int START_NAME_FIELD_NUMBER = 3;
        public static final int STRONG_WEAK_FLAG_FIELD_NUMBER = 18;
        public static final int SY_FIELD_NUMBER = 7;
        public static final int TOTAL_FIELD_NUMBER = 2;
        public static final int VIA_NAME_FIELD_NUMBER = 9;
        private int cachedSize;
        private List<String> endBid_;
        private List<End> end_;
        private List<FutureRouteEtaInfo> futureRouteetaInfo_;
        private boolean hasAvoidJam;
        private boolean hasEndName;
        private boolean hasIsLongDistance;
        private boolean hasIsRcPredication;
        private boolean hasLocalInfoUrl;
        private boolean hasNaviType;
        private boolean hasPrefer;
        private boolean hasRoutePlanNetMode;
        private boolean hasStart;
        private boolean hasStartBid;
        private boolean hasStartName;
        private boolean hasStrongWeakFlag;
        private boolean hasSy;
        private boolean hasTotal;
        private int isLongDistance_;
        private int isRcPredication_;
        private LocalInfoUrl localInfoUrl_;
        private int naviType_;
        private int prefer_;
        private int routePlanNetMode_;
        private String startBid_;
        private int strongWeakFlag_;
        private int sy_;
        private List<String> viaName_;
        private int avoidJam_ = 0;
        private int total_ = 0;
        private String startName_ = "";
        private String endName_ = "";
        private Start start_ = null;

        public static final class End extends c {
            public static final int ADDR_FIELD_NUMBER = 11;
            public static final int BUS_STOP_FIELD_NUMBER = 4;
            public static final int BWANDA_FIELD_NUMBER = 6;
            public static final int CITYID_FIELD_NUMBER = 7;
            public static final int CITYNAME_FIELD_NUMBER = 8;
            public static final int DIRECTION_FIELD_NUMBER = 13;
            public static final int DIST_FIELD_NUMBER = 12;
            public static final int ICON_TYPE_FIELD_NUMBER = 14;
            public static final int IMAGE_URL_FIELD_NUMBER = 10;
            public static final int NEW_CATALOGID_FIELD_NUMBER = 9;
            public static final int ORIGIN_IDX_FIELD_NUMBER = 15;
            public static final int PT_FIELD_NUMBER = 1;
            public static final int SPT_FIELD_NUMBER = 5;
            public static final int UID_FIELD_NUMBER = 2;
            public static final int WD_FIELD_NUMBER = 3;
            private boolean hasAddr;
            private boolean hasBusStop;
            private boolean hasBwanda;
            private boolean hasCityid;
            private boolean hasCityname;
            private boolean hasDirection;
            private boolean hasDist;
            private boolean hasIconType;
            private boolean hasImageUrl;
            private boolean hasNewCatalogid;
            private boolean hasOriginIdx;
            private boolean hasPt;
            private boolean hasUid;
            private boolean hasWd;
            private String pt_ = "";
            private String uid_ = "";
            private String wd_ = "";
            private int busStop_ = 0;
            private List<Integer> spt_ = Collections.EMPTY_LIST;
            private int bwanda_ = 0;
            private int cityid_ = 0;
            private String cityname_ = "";
            private int newCatalogid_ = 0;
            private a imageUrl_ = a.c;
            private String addr_ = "";
            private int dist_ = 0;
            private int direction_ = 0;
            private int iconType_ = 0;
            private int originIdx_ = 0;
            private int cachedSize = -1;

            public static End parseFrom(b bVar) throws IOException {
                return new End().m26812mergeFrom(bVar);
            }

            public End clearAddr() {
                this.hasAddr = false;
                this.addr_ = "";
                return this;
            }

            public End clearBusStop() {
                this.hasBusStop = false;
                this.busStop_ = 0;
                return this;
            }

            public End clearBwanda() {
                this.hasBwanda = false;
                this.bwanda_ = 0;
                return this;
            }

            public End clearCityid() {
                this.hasCityid = false;
                this.cityid_ = 0;
                return this;
            }

            public End clearCityname() {
                this.hasCityname = false;
                this.cityname_ = "";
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

            public End clearIconType() {
                this.hasIconType = false;
                this.iconType_ = 0;
                return this;
            }

            public End clearImageUrl() {
                this.hasImageUrl = false;
                this.imageUrl_ = a.c;
                return this;
            }

            public End clearNewCatalogid() {
                this.hasNewCatalogid = false;
                this.newCatalogid_ = 0;
                return this;
            }

            public End clearOriginIdx() {
                this.hasOriginIdx = false;
                this.originIdx_ = 0;
                return this;
            }

            public End clearPt() {
                this.hasPt = false;
                this.pt_ = "";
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
            public End m26812mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 10:
                            setPt(bVar.G());
                            break;
                        case 18:
                            setUid(bVar.G());
                            break;
                        case 26:
                            setWd(bVar.G());
                            break;
                        case 32:
                            setBusStop(bVar.s());
                            break;
                        case 40:
                            addSpt(bVar.E());
                            break;
                        case 48:
                            setBwanda(bVar.s());
                            break;
                        case 56:
                            setCityid(bVar.s());
                            break;
                        case 66:
                            setCityname(bVar.G());
                            break;
                        case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                            setNewCatalogid(bVar.s());
                            break;
                        case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                            setImageUrl(bVar.l());
                            break;
                        case InterfaceC5441d.f15849i /* 90 */:
                            setAddr(bVar.G());
                            break;
                        case InterfaceC5687r.f17513T /* 96 */:
                            setDist(bVar.s());
                            break;
                        case 104:
                            setDirection(bVar.s());
                            break;
                        case 112:
                            setIconType(bVar.s());
                            break;
                        case 120:
                            setOriginIdx(bVar.s());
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

            public End setBusStop(int i9) {
                this.hasBusStop = true;
                this.busStop_ = i9;
                return this;
            }

            public End setBwanda(int i9) {
                this.hasBwanda = true;
                this.bwanda_ = i9;
                return this;
            }

            public End setCityid(int i9) {
                this.hasCityid = true;
                this.cityid_ = i9;
                return this;
            }

            public End setCityname(String str) {
                this.hasCityname = true;
                this.cityname_ = str;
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

            public End setIconType(int i9) {
                this.hasIconType = true;
                this.iconType_ = i9;
                return this;
            }

            public End setImageUrl(a aVar) {
                this.hasImageUrl = true;
                this.imageUrl_ = aVar;
                return this;
            }

            public End setNewCatalogid(int i9) {
                this.hasNewCatalogid = true;
                this.newCatalogid_ = i9;
                return this;
            }

            public End setOriginIdx(int i9) {
                this.hasOriginIdx = true;
                this.originIdx_ = i9;
                return this;
            }

            public End setPt(String str) {
                this.hasPt = true;
                this.pt_ = str;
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

            public String getAddr() {
                return this.addr_;
            }

            public int getBusStop() {
                return this.busStop_;
            }

            public int getBwanda() {
                return this.bwanda_;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getCityid() {
                return this.cityid_;
            }

            public String getCityname() {
                return this.cityname_;
            }

            public int getDirection() {
                return this.direction_;
            }

            public int getDist() {
                return this.dist_;
            }

            public int getIconType() {
                return this.iconType_;
            }

            public a getImageUrl() {
                return this.imageUrl_;
            }

            public int getNewCatalogid() {
                return this.newCatalogid_;
            }

            public int getOriginIdx() {
                return this.originIdx_;
            }

            public String getPt() {
                return this.pt_;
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

            public boolean hasAddr() {
                return this.hasAddr;
            }

            public boolean hasBusStop() {
                return this.hasBusStop;
            }

            public boolean hasBwanda() {
                return this.hasBwanda;
            }

            public boolean hasCityid() {
                return this.hasCityid;
            }

            public boolean hasCityname() {
                return this.hasCityname;
            }

            public boolean hasDirection() {
                return this.hasDirection;
            }

            public boolean hasDist() {
                return this.hasDist;
            }

            public boolean hasIconType() {
                return this.hasIconType;
            }

            public boolean hasImageUrl() {
                return this.hasImageUrl;
            }

            public boolean hasNewCatalogid() {
                return this.hasNewCatalogid;
            }

            public boolean hasOriginIdx() {
                return this.hasOriginIdx;
            }

            public boolean hasPt() {
                return this.hasPt;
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
                clearUid();
                clearWd();
                clearBusStop();
                clearSpt();
                clearBwanda();
                clearCityid();
                clearCityname();
                clearNewCatalogid();
                clearImageUrl();
                clearAddr();
                clearDist();
                clearDirection();
                clearIconType();
                clearOriginIdx();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iT;
                int iG = 0;
                if (hasPt()) {
                    iT = CodedOutputStreamMicro.J(1, getPt());
                } else {
                    iT = 0;
                }
                if (hasUid()) {
                    iT += CodedOutputStreamMicro.J(2, getUid());
                }
                if (hasWd()) {
                    iT += CodedOutputStreamMicro.J(3, getWd());
                }
                if (hasBusStop()) {
                    iT += CodedOutputStreamMicro.t(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    iG += CodedOutputStreamMicro.G(it.next().intValue());
                }
                int size = iT + iG + getSptList().size();
                if (hasBwanda()) {
                    size += CodedOutputStreamMicro.t(6, getBwanda());
                }
                if (hasCityid()) {
                    size += CodedOutputStreamMicro.t(7, getCityid());
                }
                if (hasCityname()) {
                    size += CodedOutputStreamMicro.J(8, getCityname());
                }
                if (hasNewCatalogid()) {
                    size += CodedOutputStreamMicro.t(9, getNewCatalogid());
                }
                if (hasImageUrl()) {
                    size += CodedOutputStreamMicro.f(10, getImageUrl());
                }
                if (hasAddr()) {
                    size += CodedOutputStreamMicro.J(11, getAddr());
                }
                if (hasDist()) {
                    size += CodedOutputStreamMicro.t(12, getDist());
                }
                if (hasDirection()) {
                    size += CodedOutputStreamMicro.t(13, getDirection());
                }
                if (hasIconType()) {
                    size += CodedOutputStreamMicro.t(14, getIconType());
                }
                if (hasOriginIdx()) {
                    size += CodedOutputStreamMicro.t(15, getOriginIdx());
                }
                this.cachedSize = size;
                return size;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasPt()) {
                    codedOutputStreamMicro.N0(1, getPt());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.N0(2, getUid());
                }
                if (hasWd()) {
                    codedOutputStreamMicro.N0(3, getWd());
                }
                if (hasBusStop()) {
                    codedOutputStreamMicro.r0(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.J0(5, it.next().intValue());
                }
                if (hasBwanda()) {
                    codedOutputStreamMicro.r0(6, getBwanda());
                }
                if (hasCityid()) {
                    codedOutputStreamMicro.r0(7, getCityid());
                }
                if (hasCityname()) {
                    codedOutputStreamMicro.N0(8, getCityname());
                }
                if (hasNewCatalogid()) {
                    codedOutputStreamMicro.r0(9, getNewCatalogid());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.d0(10, getImageUrl());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.N0(11, getAddr());
                }
                if (hasDist()) {
                    codedOutputStreamMicro.r0(12, getDist());
                }
                if (hasDirection()) {
                    codedOutputStreamMicro.r0(13, getDirection());
                }
                if (hasIconType()) {
                    codedOutputStreamMicro.r0(14, getIconType());
                }
                if (hasOriginIdx()) {
                    codedOutputStreamMicro.r0(15, getOriginIdx());
                }
            }
        }

        public static final class FutureRouteEtaInfo extends c {
            public static final int DURATION_FIELD_NUMBER = 2;
            public static final int TIMESTAMP_FIELD_NUMBER = 1;
            private boolean hasDuration;
            private boolean hasTimestamp;
            private int timestamp_ = 0;
            private int duration_ = 0;
            private int cachedSize = -1;

            public static FutureRouteEtaInfo parseFrom(b bVar) throws IOException {
                return new FutureRouteEtaInfo().m26813mergeFrom(bVar);
            }

            public FutureRouteEtaInfo clearDuration() {
                this.hasDuration = false;
                this.duration_ = 0;
                return this;
            }

            public FutureRouteEtaInfo clearTimestamp() {
                this.hasTimestamp = false;
                this.timestamp_ = 0;
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public FutureRouteEtaInfo m26813mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 8) {
                        setTimestamp(bVar.s());
                    } else if (iH == 16) {
                        setDuration(bVar.s());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public FutureRouteEtaInfo setDuration(int i9) {
                this.hasDuration = true;
                this.duration_ = i9;
                return this;
            }

            public FutureRouteEtaInfo setTimestamp(int i9) {
                this.hasTimestamp = true;
                this.timestamp_ = i9;
                return this;
            }

            public static FutureRouteEtaInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (FutureRouteEtaInfo) new FutureRouteEtaInfo().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getDuration() {
                return this.duration_;
            }

            public int getTimestamp() {
                return this.timestamp_;
            }

            public boolean hasDuration() {
                return this.hasDuration;
            }

            public boolean hasTimestamp() {
                return this.hasTimestamp;
            }

            public final FutureRouteEtaInfo clear() {
                clearTimestamp();
                clearDuration();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iT;
                if (hasTimestamp()) {
                    iT = CodedOutputStreamMicro.t(1, getTimestamp());
                } else {
                    iT = 0;
                }
                if (hasDuration()) {
                    iT += CodedOutputStreamMicro.t(2, getDuration());
                }
                this.cachedSize = iT;
                return iT;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasTimestamp()) {
                    codedOutputStreamMicro.r0(1, getTimestamp());
                }
                if (hasDuration()) {
                    codedOutputStreamMicro.r0(2, getDuration());
                }
            }
        }

        public static final class LocalInfoUrl extends c {
            public static final int URL_FIELD_NUMBER = 1;
            private boolean hasUrl;
            private String url_ = "";
            private int cachedSize = -1;

            public static LocalInfoUrl parseFrom(b bVar) throws IOException {
                return new LocalInfoUrl().m26814mergeFrom(bVar);
            }

            public LocalInfoUrl clearUrl() {
                this.hasUrl = false;
                this.url_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
            public LocalInfoUrl m26814mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    if (iH == 0) {
                        break;
                    }
                    if (iH == 10) {
                        setUrl(bVar.G());
                    } else if (!parseUnknownField(bVar, iH)) {
                        break;
                    }
                }
                return this;
            }

            public LocalInfoUrl setUrl(String str) {
                this.hasUrl = true;
                this.url_ = str;
                return this;
            }

            public static LocalInfoUrl parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (LocalInfoUrl) new LocalInfoUrl().mergeFrom(bArr);
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getUrl() {
                return this.url_;
            }

            public boolean hasUrl() {
                return this.hasUrl;
            }

            public final LocalInfoUrl clear() {
                clearUrl();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iJ;
                if (hasUrl()) {
                    iJ = CodedOutputStreamMicro.J(1, getUrl());
                } else {
                    iJ = 0;
                }
                this.cachedSize = iJ;
                return iJ;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasUrl()) {
                    codedOutputStreamMicro.N0(1, getUrl());
                }
            }
        }

        public static final class Start extends c {
            public static final int ADDR_FIELD_NUMBER = 10;
            public static final int BUS_STOP_FIELD_NUMBER = 4;
            public static final int CITYID_FIELD_NUMBER = 6;
            public static final int CITYNAME_FIELD_NUMBER = 7;
            public static final int DIRECTION_FIELD_NUMBER = 12;
            public static final int DIST_FIELD_NUMBER = 11;
            public static final int IMAGE_URL_FIELD_NUMBER = 9;
            public static final int NEW_CATALOGID_FIELD_NUMBER = 8;
            public static final int PT_FIELD_NUMBER = 1;
            public static final int SPT_FIELD_NUMBER = 5;
            public static final int UID_FIELD_NUMBER = 2;
            public static final int WD_FIELD_NUMBER = 3;
            private boolean hasAddr;
            private boolean hasBusStop;
            private boolean hasCityid;
            private boolean hasCityname;
            private boolean hasDirection;
            private boolean hasDist;
            private boolean hasImageUrl;
            private boolean hasNewCatalogid;
            private boolean hasPt;
            private boolean hasUid;
            private boolean hasWd;
            private String pt_ = "";
            private String uid_ = "";
            private String wd_ = "";
            private int busStop_ = 0;
            private List<Integer> spt_ = Collections.EMPTY_LIST;
            private int cityid_ = 0;
            private String cityname_ = "";
            private int newCatalogid_ = 0;
            private a imageUrl_ = a.c;
            private String addr_ = "";
            private int dist_ = 0;
            private int direction_ = 0;
            private int cachedSize = -1;

            public static Start parseFrom(b bVar) throws IOException {
                return new Start().m26815mergeFrom(bVar);
            }

            public Start clearAddr() {
                this.hasAddr = false;
                this.addr_ = "";
                return this;
            }

            public Start clearBusStop() {
                this.hasBusStop = false;
                this.busStop_ = 0;
                return this;
            }

            public Start clearCityid() {
                this.hasCityid = false;
                this.cityid_ = 0;
                return this;
            }

            public Start clearCityname() {
                this.hasCityname = false;
                this.cityname_ = "";
                return this;
            }

            public Start clearDirection() {
                this.hasDirection = false;
                this.direction_ = 0;
                return this;
            }

            public Start clearDist() {
                this.hasDist = false;
                this.dist_ = 0;
                return this;
            }

            public Start clearImageUrl() {
                this.hasImageUrl = false;
                this.imageUrl_ = a.c;
                return this;
            }

            public Start clearNewCatalogid() {
                this.hasNewCatalogid = false;
                this.newCatalogid_ = 0;
                return this;
            }

            public Start clearPt() {
                this.hasPt = false;
                this.pt_ = "";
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
            public Start m26815mergeFrom(b bVar) throws IOException {
                while (true) {
                    int iH = bVar.H();
                    switch (iH) {
                        case 0:
                            break;
                        case 10:
                            setPt(bVar.G());
                            break;
                        case 18:
                            setUid(bVar.G());
                            break;
                        case 26:
                            setWd(bVar.G());
                            break;
                        case 32:
                            setBusStop(bVar.s());
                            break;
                        case 40:
                            addSpt(bVar.E());
                            break;
                        case 48:
                            setCityid(bVar.s());
                            break;
                        case 58:
                            setCityname(bVar.G());
                            break;
                        case 64:
                            setNewCatalogid(bVar.s());
                            break;
                        case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                            setImageUrl(bVar.l());
                            break;
                        case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                            setAddr(bVar.G());
                            break;
                        case 88:
                            setDist(bVar.s());
                            break;
                        case InterfaceC5687r.f17513T /* 96 */:
                            setDirection(bVar.s());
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

            public Start setBusStop(int i9) {
                this.hasBusStop = true;
                this.busStop_ = i9;
                return this;
            }

            public Start setCityid(int i9) {
                this.hasCityid = true;
                this.cityid_ = i9;
                return this;
            }

            public Start setCityname(String str) {
                this.hasCityname = true;
                this.cityname_ = str;
                return this;
            }

            public Start setDirection(int i9) {
                this.hasDirection = true;
                this.direction_ = i9;
                return this;
            }

            public Start setDist(int i9) {
                this.hasDist = true;
                this.dist_ = i9;
                return this;
            }

            public Start setImageUrl(a aVar) {
                this.hasImageUrl = true;
                this.imageUrl_ = aVar;
                return this;
            }

            public Start setNewCatalogid(int i9) {
                this.hasNewCatalogid = true;
                this.newCatalogid_ = i9;
                return this;
            }

            public Start setPt(String str) {
                this.hasPt = true;
                this.pt_ = str;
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

            public String getAddr() {
                return this.addr_;
            }

            public int getBusStop() {
                return this.busStop_;
            }

            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getCityid() {
                return this.cityid_;
            }

            public String getCityname() {
                return this.cityname_;
            }

            public int getDirection() {
                return this.direction_;
            }

            public int getDist() {
                return this.dist_;
            }

            public a getImageUrl() {
                return this.imageUrl_;
            }

            public int getNewCatalogid() {
                return this.newCatalogid_;
            }

            public String getPt() {
                return this.pt_;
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

            public boolean hasAddr() {
                return this.hasAddr;
            }

            public boolean hasBusStop() {
                return this.hasBusStop;
            }

            public boolean hasCityid() {
                return this.hasCityid;
            }

            public boolean hasCityname() {
                return this.hasCityname;
            }

            public boolean hasDirection() {
                return this.hasDirection;
            }

            public boolean hasDist() {
                return this.hasDist;
            }

            public boolean hasImageUrl() {
                return this.hasImageUrl;
            }

            public boolean hasNewCatalogid() {
                return this.hasNewCatalogid;
            }

            public boolean hasPt() {
                return this.hasPt;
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
                clearUid();
                clearWd();
                clearBusStop();
                clearSpt();
                clearCityid();
                clearCityname();
                clearNewCatalogid();
                clearImageUrl();
                clearAddr();
                clearDist();
                clearDirection();
                this.cachedSize = -1;
                return this;
            }

            public int getSerializedSize() {
                int iT;
                int iG = 0;
                if (hasPt()) {
                    iT = CodedOutputStreamMicro.J(1, getPt());
                } else {
                    iT = 0;
                }
                if (hasUid()) {
                    iT += CodedOutputStreamMicro.J(2, getUid());
                }
                if (hasWd()) {
                    iT += CodedOutputStreamMicro.J(3, getWd());
                }
                if (hasBusStop()) {
                    iT += CodedOutputStreamMicro.t(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    iG += CodedOutputStreamMicro.G(it.next().intValue());
                }
                int size = iT + iG + getSptList().size();
                if (hasCityid()) {
                    size += CodedOutputStreamMicro.t(6, getCityid());
                }
                if (hasCityname()) {
                    size += CodedOutputStreamMicro.J(7, getCityname());
                }
                if (hasNewCatalogid()) {
                    size += CodedOutputStreamMicro.t(8, getNewCatalogid());
                }
                if (hasImageUrl()) {
                    size += CodedOutputStreamMicro.f(9, getImageUrl());
                }
                if (hasAddr()) {
                    size += CodedOutputStreamMicro.J(10, getAddr());
                }
                if (hasDist()) {
                    size += CodedOutputStreamMicro.t(11, getDist());
                }
                if (hasDirection()) {
                    size += CodedOutputStreamMicro.t(12, getDirection());
                }
                this.cachedSize = size;
                return size;
            }

            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasPt()) {
                    codedOutputStreamMicro.N0(1, getPt());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.N0(2, getUid());
                }
                if (hasWd()) {
                    codedOutputStreamMicro.N0(3, getWd());
                }
                if (hasBusStop()) {
                    codedOutputStreamMicro.r0(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.J0(5, it.next().intValue());
                }
                if (hasCityid()) {
                    codedOutputStreamMicro.r0(6, getCityid());
                }
                if (hasCityname()) {
                    codedOutputStreamMicro.N0(7, getCityname());
                }
                if (hasNewCatalogid()) {
                    codedOutputStreamMicro.r0(8, getNewCatalogid());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.d0(9, getImageUrl());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.N0(10, getAddr());
                }
                if (hasDist()) {
                    codedOutputStreamMicro.r0(11, getDist());
                }
                if (hasDirection()) {
                    codedOutputStreamMicro.r0(12, getDirection());
                }
            }
        }

        public static Option parseFrom(b bVar) throws IOException {
            return new Option().m26811mergeFrom(bVar);
        }

        public Option clearAvoidJam() {
            this.hasAvoidJam = false;
            this.avoidJam_ = 0;
            return this;
        }

        public Option clearEndName() {
            this.hasEndName = false;
            this.endName_ = "";
            return this;
        }

        public Option clearIsLongDistance() {
            this.hasIsLongDistance = false;
            this.isLongDistance_ = 0;
            return this;
        }

        public Option clearIsRcPredication() {
            this.hasIsRcPredication = false;
            this.isRcPredication_ = 0;
            return this;
        }

        public Option clearLocalInfoUrl() {
            this.hasLocalInfoUrl = false;
            this.localInfoUrl_ = null;
            return this;
        }

        public Option clearNaviType() {
            this.hasNaviType = false;
            this.naviType_ = 0;
            return this;
        }

        public Option clearPrefer() {
            this.hasPrefer = false;
            this.prefer_ = 0;
            return this;
        }

        public Option clearRoutePlanNetMode() {
            this.hasRoutePlanNetMode = false;
            this.routePlanNetMode_ = 0;
            return this;
        }

        public Option clearStart() {
            this.hasStart = false;
            this.start_ = null;
            return this;
        }

        public Option clearStartBid() {
            this.hasStartBid = false;
            this.startBid_ = "";
            return this;
        }

        public Option clearStartName() {
            this.hasStartName = false;
            this.startName_ = "";
            return this;
        }

        public Option clearStrongWeakFlag() {
            this.hasStrongWeakFlag = false;
            this.strongWeakFlag_ = 0;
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
        public Option m26811mergeFrom(b bVar) throws IOException {
            while (true) {
                int iH = bVar.H();
                switch (iH) {
                    case 0:
                        break;
                    case 8:
                        setAvoidJam(bVar.s());
                        break;
                    case 16:
                        setTotal(bVar.s());
                        break;
                    case 26:
                        setStartName(bVar.G());
                        break;
                    case 34:
                        setEndName(bVar.G());
                        break;
                    case 42:
                        Start start = new Start();
                        bVar.u(start);
                        setStart(start);
                        break;
                    case 50:
                        End end = new End();
                        bVar.u(end);
                        addEnd(end);
                        break;
                    case 56:
                        setSy(bVar.s());
                        break;
                    case 64:
                        setPrefer(bVar.s());
                        break;
                    case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                        addViaName(bVar.G());
                        break;
                    case 80:
                        setRoutePlanNetMode(bVar.s());
                        break;
                    case InterfaceC5441d.f15849i /* 90 */:
                        LocalInfoUrl localInfoUrl = new LocalInfoUrl();
                        bVar.u(localInfoUrl);
                        setLocalInfoUrl(localInfoUrl);
                        break;
                    case InterfaceC5687r.f17513T /* 96 */:
                        setIsLongDistance(bVar.s());
                        break;
                    case 104:
                        setNaviType(bVar.s());
                        break;
                    case 114:
                        setStartBid(bVar.G());
                        break;
                    case 122:
                        addEndBid(bVar.G());
                        break;
                    case InterfaceC5687r.f17579r0 /* 130 */:
                        FutureRouteEtaInfo futureRouteEtaInfo = new FutureRouteEtaInfo();
                        bVar.u(futureRouteEtaInfo);
                        addFutureRouteetaInfo(futureRouteEtaInfo);
                        break;
                    case InterfaceC5687r.f17588u0 /* 136 */:
                        setIsRcPredication(bVar.s());
                        break;
                    case IjkMediaMeta.FF_PROFILE_H264_HIGH_444 /* 144 */:
                        setStrongWeakFlag(bVar.s());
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

        public Option setEndName(String str) {
            this.hasEndName = true;
            this.endName_ = str;
            return this;
        }

        public Option setIsLongDistance(int i9) {
            this.hasIsLongDistance = true;
            this.isLongDistance_ = i9;
            return this;
        }

        public Option setIsRcPredication(int i9) {
            this.hasIsRcPredication = true;
            this.isRcPredication_ = i9;
            return this;
        }

        public Option setNaviType(int i9) {
            this.hasNaviType = true;
            this.naviType_ = i9;
            return this;
        }

        public Option setPrefer(int i9) {
            this.hasPrefer = true;
            this.prefer_ = i9;
            return this;
        }

        public Option setRoutePlanNetMode(int i9) {
            this.hasRoutePlanNetMode = true;
            this.routePlanNetMode_ = i9;
            return this;
        }

        public Option setStartBid(String str) {
            this.hasStartBid = true;
            this.startBid_ = str;
            return this;
        }

        public Option setStartName(String str) {
            this.hasStartName = true;
            this.startName_ = str;
            return this;
        }

        public Option setStrongWeakFlag(int i9) {
            this.hasStrongWeakFlag = true;
            this.strongWeakFlag_ = i9;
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

        public Option addFutureRouteetaInfo(FutureRouteEtaInfo futureRouteEtaInfo) {
            if (futureRouteEtaInfo == null) {
                return this;
            }
            if (this.futureRouteetaInfo_.isEmpty()) {
                this.futureRouteetaInfo_ = new ArrayList();
            }
            this.futureRouteetaInfo_.add(futureRouteEtaInfo);
            return this;
        }

        public Option clearEnd() {
            this.end_ = Collections.EMPTY_LIST;
            return this;
        }

        public Option clearEndBid() {
            this.endBid_ = Collections.EMPTY_LIST;
            return this;
        }

        public Option clearFutureRouteetaInfo() {
            this.futureRouteetaInfo_ = Collections.EMPTY_LIST;
            return this;
        }

        public Option clearViaName() {
            this.viaName_ = Collections.EMPTY_LIST;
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

        public End getEnd(int i9) {
            return this.end_.get(i9);
        }

        public String getEndBid(int i9) {
            return this.endBid_.get(i9);
        }

        public int getEndBidCount() {
            return this.endBid_.size();
        }

        public List<String> getEndBidList() {
            return this.endBid_;
        }

        public int getEndCount() {
            return this.end_.size();
        }

        public List<End> getEndList() {
            return this.end_;
        }

        public String getEndName() {
            return this.endName_;
        }

        public FutureRouteEtaInfo getFutureRouteetaInfo(int i9) {
            return this.futureRouteetaInfo_.get(i9);
        }

        public int getFutureRouteetaInfoCount() {
            return this.futureRouteetaInfo_.size();
        }

        public List<FutureRouteEtaInfo> getFutureRouteetaInfoList() {
            return this.futureRouteetaInfo_;
        }

        public int getIsLongDistance() {
            return this.isLongDistance_;
        }

        public int getIsRcPredication() {
            return this.isRcPredication_;
        }

        public LocalInfoUrl getLocalInfoUrl() {
            return this.localInfoUrl_;
        }

        public int getNaviType() {
            return this.naviType_;
        }

        public int getPrefer() {
            return this.prefer_;
        }

        public int getRoutePlanNetMode() {
            return this.routePlanNetMode_;
        }

        public Start getStart() {
            return this.start_;
        }

        public String getStartBid() {
            return this.startBid_;
        }

        public String getStartName() {
            return this.startName_;
        }

        public int getStrongWeakFlag() {
            return this.strongWeakFlag_;
        }

        public int getSy() {
            return this.sy_;
        }

        public int getTotal() {
            return this.total_;
        }

        public String getViaName(int i9) {
            return this.viaName_.get(i9);
        }

        public int getViaNameCount() {
            return this.viaName_.size();
        }

        public List<String> getViaNameList() {
            return this.viaName_;
        }

        public boolean hasAvoidJam() {
            return this.hasAvoidJam;
        }

        public boolean hasEndName() {
            return this.hasEndName;
        }

        public boolean hasIsLongDistance() {
            return this.hasIsLongDistance;
        }

        public boolean hasIsRcPredication() {
            return this.hasIsRcPredication;
        }

        public boolean hasLocalInfoUrl() {
            return this.hasLocalInfoUrl;
        }

        public boolean hasNaviType() {
            return this.hasNaviType;
        }

        public boolean hasPrefer() {
            return this.hasPrefer;
        }

        public boolean hasRoutePlanNetMode() {
            return this.hasRoutePlanNetMode;
        }

        public boolean hasStart() {
            return this.hasStart;
        }

        public boolean hasStartBid() {
            return this.hasStartBid;
        }

        public boolean hasStartName() {
            return this.hasStartName;
        }

        public boolean hasStrongWeakFlag() {
            return this.hasStrongWeakFlag;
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

        public Option setFutureRouteetaInfo(int i9, FutureRouteEtaInfo futureRouteEtaInfo) {
            if (futureRouteEtaInfo == null) {
                return this;
            }
            this.futureRouteetaInfo_.set(i9, futureRouteEtaInfo);
            return this;
        }

        public Option setLocalInfoUrl(LocalInfoUrl localInfoUrl) {
            if (localInfoUrl == null) {
                return clearLocalInfoUrl();
            }
            this.hasLocalInfoUrl = true;
            this.localInfoUrl_ = localInfoUrl;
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

        public Option() {
            List list = Collections.EMPTY_LIST;
            this.end_ = list;
            this.sy_ = 0;
            this.prefer_ = 0;
            this.viaName_ = list;
            this.routePlanNetMode_ = 0;
            this.localInfoUrl_ = null;
            this.isLongDistance_ = 0;
            this.naviType_ = 0;
            this.startBid_ = "";
            this.endBid_ = list;
            this.futureRouteetaInfo_ = list;
            this.isRcPredication_ = 0;
            this.strongWeakFlag_ = 0;
            this.cachedSize = -1;
        }

        public Option addEndBid(String str) {
            str.getClass();
            if (this.endBid_.isEmpty()) {
                this.endBid_ = new ArrayList();
            }
            this.endBid_.add(str);
            return this;
        }

        public Option addViaName(String str) {
            str.getClass();
            if (this.viaName_.isEmpty()) {
                this.viaName_ = new ArrayList();
            }
            this.viaName_.add(str);
            return this;
        }

        public final Option clear() {
            clearAvoidJam();
            clearTotal();
            clearStartName();
            clearEndName();
            clearStart();
            clearEnd();
            clearSy();
            clearPrefer();
            clearViaName();
            clearRoutePlanNetMode();
            clearLocalInfoUrl();
            clearIsLongDistance();
            clearNaviType();
            clearStartBid();
            clearEndBid();
            clearFutureRouteetaInfo();
            clearIsRcPredication();
            clearStrongWeakFlag();
            this.cachedSize = -1;
            return this;
        }

        public int getSerializedSize() {
            int iT;
            int iK = 0;
            if (hasAvoidJam()) {
                iT = CodedOutputStreamMicro.t(1, getAvoidJam());
            } else {
                iT = 0;
            }
            if (hasTotal()) {
                iT += CodedOutputStreamMicro.t(2, getTotal());
            }
            if (hasStartName()) {
                iT += CodedOutputStreamMicro.J(3, getStartName());
            }
            if (hasEndName()) {
                iT += CodedOutputStreamMicro.J(4, getEndName());
            }
            if (hasStart()) {
                iT += CodedOutputStreamMicro.x(5, getStart());
            }
            Iterator<End> it = getEndList().iterator();
            while (it.hasNext()) {
                iT += CodedOutputStreamMicro.x(6, it.next());
            }
            if (hasSy()) {
                iT += CodedOutputStreamMicro.t(7, getSy());
            }
            if (hasPrefer()) {
                iT += CodedOutputStreamMicro.t(8, getPrefer());
            }
            Iterator<String> it2 = getViaNameList().iterator();
            int iK2 = 0;
            while (it2.hasNext()) {
                iK2 += CodedOutputStreamMicro.K(it2.next());
            }
            int size = iT + iK2 + getViaNameList().size();
            if (hasRoutePlanNetMode()) {
                size += CodedOutputStreamMicro.t(10, getRoutePlanNetMode());
            }
            if (hasLocalInfoUrl()) {
                size += CodedOutputStreamMicro.x(11, getLocalInfoUrl());
            }
            if (hasIsLongDistance()) {
                size += CodedOutputStreamMicro.t(12, getIsLongDistance());
            }
            if (hasNaviType()) {
                size += CodedOutputStreamMicro.t(13, getNaviType());
            }
            if (hasStartBid()) {
                size += CodedOutputStreamMicro.J(14, getStartBid());
            }
            Iterator<String> it3 = getEndBidList().iterator();
            while (it3.hasNext()) {
                iK += CodedOutputStreamMicro.K(it3.next());
            }
            int size2 = size + iK + getEndBidList().size();
            Iterator<FutureRouteEtaInfo> it4 = getFutureRouteetaInfoList().iterator();
            while (it4.hasNext()) {
                size2 += CodedOutputStreamMicro.x(16, it4.next());
            }
            if (hasIsRcPredication()) {
                size2 += CodedOutputStreamMicro.t(17, getIsRcPredication());
            }
            if (hasStrongWeakFlag()) {
                size2 += CodedOutputStreamMicro.t(18, getStrongWeakFlag());
            }
            this.cachedSize = size2;
            return size2;
        }

        public Option setEndBid(int i9, String str) {
            str.getClass();
            this.endBid_.set(i9, str);
            return this;
        }

        public Option setViaName(int i9, String str) {
            str.getClass();
            this.viaName_.set(i9, str);
            return this;
        }

        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasAvoidJam()) {
                codedOutputStreamMicro.r0(1, getAvoidJam());
            }
            if (hasTotal()) {
                codedOutputStreamMicro.r0(2, getTotal());
            }
            if (hasStartName()) {
                codedOutputStreamMicro.N0(3, getStartName());
            }
            if (hasEndName()) {
                codedOutputStreamMicro.N0(4, getEndName());
            }
            if (hasStart()) {
                codedOutputStreamMicro.v0(5, getStart());
            }
            Iterator<End> it = getEndList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.v0(6, it.next());
            }
            if (hasSy()) {
                codedOutputStreamMicro.r0(7, getSy());
            }
            if (hasPrefer()) {
                codedOutputStreamMicro.r0(8, getPrefer());
            }
            Iterator<String> it2 = getViaNameList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.N0(9, it2.next());
            }
            if (hasRoutePlanNetMode()) {
                codedOutputStreamMicro.r0(10, getRoutePlanNetMode());
            }
            if (hasLocalInfoUrl()) {
                codedOutputStreamMicro.v0(11, getLocalInfoUrl());
            }
            if (hasIsLongDistance()) {
                codedOutputStreamMicro.r0(12, getIsLongDistance());
            }
            if (hasNaviType()) {
                codedOutputStreamMicro.r0(13, getNaviType());
            }
            if (hasStartBid()) {
                codedOutputStreamMicro.N0(14, getStartBid());
            }
            Iterator<String> it3 = getEndBidList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.N0(15, it3.next());
            }
            Iterator<FutureRouteEtaInfo> it4 = getFutureRouteetaInfoList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.v0(16, it4.next());
            }
            if (hasIsRcPredication()) {
                codedOutputStreamMicro.r0(17, getIsRcPredication());
            }
            if (hasStrongWeakFlag()) {
                codedOutputStreamMicro.r0(18, getStrongWeakFlag());
            }
        }
    }

    public static Cars parseFrom(b bVar) throws IOException {
        return new Cars().m26767mergeFrom(bVar);
    }

    public Cars clearContent() {
        this.hasContent = false;
        this.content_ = null;
        return this;
    }

    public Cars clearOption() {
        this.hasOption = false;
        this.option_ = null;
        return this;
    }

    public Cars clearTest() {
        this.hasTest = false;
        this.test_ = "";
        return this;
    }

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public Cars m26767mergeFrom(b bVar) throws IOException {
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
                Content content = new Content();
                bVar.u(content);
                setContent(content);
            } else if (iH == 26) {
                setTest(bVar.G());
            } else if (!parseUnknownField(bVar, iH)) {
                break;
            }
        }
        return this;
    }

    public Cars setTest(String str) {
        this.hasTest = true;
        this.test_ = str;
        return this;
    }

    public static Cars parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (Cars) new Cars().mergeFrom(bArr);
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

    public Option getOption() {
        return this.option_;
    }

    public String getTest() {
        return this.test_;
    }

    public boolean hasContent() {
        return this.hasContent;
    }

    public boolean hasOption() {
        return this.hasOption;
    }

    public boolean hasTest() {
        return this.hasTest;
    }

    public Cars setContent(Content content) {
        if (content == null) {
            return clearContent();
        }
        this.hasContent = true;
        this.content_ = content;
        return this;
    }

    public Cars setOption(Option option) {
        if (option == null) {
            return clearOption();
        }
        this.hasOption = true;
        this.option_ = option;
        return this;
    }

    public final Cars clear() {
        clearOption();
        clearContent();
        clearTest();
        this.cachedSize = -1;
        return this;
    }

    public int getSerializedSize() {
        int iJ;
        if (hasOption()) {
            iJ = CodedOutputStreamMicro.x(1, getOption());
        } else {
            iJ = 0;
        }
        if (hasContent()) {
            iJ += CodedOutputStreamMicro.x(2, getContent());
        }
        if (hasTest()) {
            iJ += CodedOutputStreamMicro.J(3, getTest());
        }
        this.cachedSize = iJ;
        return iJ;
    }

    public final boolean isInitialized() {
        if (hasContent() && !getContent().isInitialized()) {
            return false;
        }
        return true;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasOption()) {
            codedOutputStreamMicro.v0(1, getOption());
        }
        if (hasContent()) {
            codedOutputStreamMicro.v0(2, getContent());
        }
        if (hasTest()) {
            codedOutputStreamMicro.N0(3, getTest());
        }
    }
}
