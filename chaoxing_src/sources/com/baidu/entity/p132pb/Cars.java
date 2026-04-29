package com.baidu.entity.p132pb;

import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.REF_AR_DO;
import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32310b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p501d1.InterfaceC32369r;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Cars extends AbstractC32311c {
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

    public static final class Content extends AbstractC32311c {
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
        private C32309a dynamicContent_;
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

        public static final class AcciInfos extends AbstractC32311c {
            public static final int PATH_FIELD_NUMBER = 2;
            public static final int TIPS_FIELD_NUMBER = 1;
            private boolean hasPath;
            private boolean hasTips;
            private String tips_ = "";
            private String path_ = "";
            private int cachedSize = -1;

            public static AcciInfos parseFrom(C32310b c32310b) throws IOException {
                return new AcciInfos().mergeFrom(c32310b);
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

            @Override // cx.AbstractC32311c
            public AcciInfos mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        setTips(c32310b.m131697G());
                    } else if (iM131698H == 18) {
                        setPath(c32310b.m131697G());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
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

            @Override // cx.AbstractC32311c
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasTips()) {
                    iM108293J = CodedOutputStreamMicro.m108293J(1, getTips());
                } else {
                    iM108293J = 0;
                }
                if (hasPath()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getPath());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasTips()) {
                    codedOutputStreamMicro.m108344N0(1, getTips());
                }
                if (hasPath()) {
                    codedOutputStreamMicro.m108344N0(2, getPath());
                }
            }
        }

        public static final class AvoidJamInfo extends AbstractC32311c {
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

            public static AvoidJamInfo parseFrom(C32310b c32310b) throws IOException {
                return new AvoidJamInfo().mergeFrom(c32310b);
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

            @Override // cx.AbstractC32311c
            public AvoidJamInfo mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 8) {
                        setAvoidJamPercentage(c32310b.m131722s());
                    } else if (iM131698H == 18) {
                        setAvoidJamPercentageText(c32310b.m131697G());
                    } else if (iM131698H == 26) {
                        setAvoidJamDiscription(c32310b.m131697G());
                    } else if (iM131698H == 34) {
                        addMrsl(c32310b.m131697G());
                    } else if (iM131698H == 40) {
                        setIsDefault(c32310b.m131714k());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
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

            public AvoidJamInfo setAvoidJamPercentage(int i11) {
                this.hasAvoidJamPercentage = true;
                this.avoidJamPercentage_ = i11;
                return this;
            }

            public AvoidJamInfo setAvoidJamPercentageText(String str) {
                this.hasAvoidJamPercentageText = true;
                this.avoidJamPercentageText_ = str;
                return this;
            }

            public AvoidJamInfo setIsDefault(boolean z11) {
                this.hasIsDefault = true;
                this.isDefault_ = z11;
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

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public boolean getIsDefault() {
                return this.isDefault_;
            }

            public String getMrsl(int i11) {
                return this.mrsl_.get(i11);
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                int iM108294K = 0;
                if (hasAvoidJamPercentage()) {
                    iM108293J = CodedOutputStreamMicro.m108324t(1, getAvoidJamPercentage());
                } else {
                    iM108293J = 0;
                }
                if (hasAvoidJamPercentageText()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getAvoidJamPercentageText());
                }
                if (hasAvoidJamDiscription()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(3, getAvoidJamDiscription());
                }
                Iterator<String> it = getMrslList().iterator();
                while (it.hasNext()) {
                    iM108294K += CodedOutputStreamMicro.m108294K(it.next());
                }
                int size = iM108293J + iM108294K + getMrslList().size();
                if (hasIsDefault()) {
                    size += CodedOutputStreamMicro.m108306b(5, getIsDefault());
                }
                this.cachedSize = size;
                return size;
            }

            public AvoidJamInfo setMrsl(int i11, String str) {
                str.getClass();
                this.mrsl_.set(i11, str);
                return this;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasAvoidJamPercentage()) {
                    codedOutputStreamMicro.m108373r0(1, getAvoidJamPercentage());
                }
                if (hasAvoidJamPercentageText()) {
                    codedOutputStreamMicro.m108344N0(2, getAvoidJamPercentageText());
                }
                if (hasAvoidJamDiscription()) {
                    codedOutputStreamMicro.m108344N0(3, getAvoidJamDiscription());
                }
                Iterator<String> it = getMrslList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108344N0(4, it.next());
                }
                if (hasIsDefault()) {
                    codedOutputStreamMicro.m108354Z(5, getIsDefault());
                }
            }
        }

        public static final class AvoidJamInfoPrefer extends AbstractC32311c {
            public static final int AVOID_JAM_INFO_FIELD_NUMBER = 1;
            public static final int PREFER_DISCRIPTION_FIELD_NUMBER = 3;
            public static final int SWITCH_AVOID_JAM_FIELD_NUMBER = 2;
            private boolean hasPreferDiscription;
            private boolean hasSwitchAvoidJam;
            private List<AvoidJamInfo> avoidJamInfo_ = Collections.EMPTY_LIST;
            private boolean switchAvoidJam_ = false;
            private String preferDiscription_ = "";
            private int cachedSize = -1;

            public static AvoidJamInfoPrefer parseFrom(C32310b c32310b) throws IOException {
                return new AvoidJamInfoPrefer().mergeFrom(c32310b);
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

            @Override // cx.AbstractC32311c
            public AvoidJamInfoPrefer mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        AvoidJamInfo avoidJamInfo = new AvoidJamInfo();
                        c32310b.m131724u(avoidJamInfo);
                        addAvoidJamInfo(avoidJamInfo);
                    } else if (iM131698H == 16) {
                        setSwitchAvoidJam(c32310b.m131714k());
                    } else if (iM131698H == 26) {
                        setPreferDiscription(c32310b.m131697G());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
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

            public AvoidJamInfoPrefer setSwitchAvoidJam(boolean z11) {
                this.hasSwitchAvoidJam = true;
                this.switchAvoidJam_ = z11;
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

            public AvoidJamInfo getAvoidJamInfo(int i11) {
                return this.avoidJamInfo_.get(i11);
            }

            public int getAvoidJamInfoCount() {
                return this.avoidJamInfo_.size();
            }

            public List<AvoidJamInfo> getAvoidJamInfoList() {
                return this.avoidJamInfo_;
            }

            @Override // cx.AbstractC32311c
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

            public AvoidJamInfoPrefer setAvoidJamInfo(int i11, AvoidJamInfo avoidJamInfo) {
                if (avoidJamInfo == null) {
                    return this;
                }
                this.avoidJamInfo_.set(i11, avoidJamInfo);
                return this;
            }

            public final AvoidJamInfoPrefer clear() {
                clearAvoidJamInfo();
                clearSwitchAvoidJam();
                clearPreferDiscription();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                Iterator<AvoidJamInfo> it = getAvoidJamInfoList().iterator();
                int iM108293J = 0;
                while (it.hasNext()) {
                    iM108293J += CodedOutputStreamMicro.m108328x(1, it.next());
                }
                if (hasSwitchAvoidJam()) {
                    iM108293J += CodedOutputStreamMicro.m108306b(2, getSwitchAvoidJam());
                }
                if (hasPreferDiscription()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(3, getPreferDiscription());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<AvoidJamInfo> it = getAvoidJamInfoList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108377v0(1, it.next());
                }
                if (hasSwitchAvoidJam()) {
                    codedOutputStreamMicro.m108354Z(2, getSwitchAvoidJam());
                }
                if (hasPreferDiscription()) {
                    codedOutputStreamMicro.m108344N0(3, getPreferDiscription());
                }
            }
        }

        public static final class LongDistanceInfo extends AbstractC32311c {
            public static final int VIA_CHECKSER_FIELD_NUMBER = 4;
            public static final int VIA_CITY_INFO_FIELD_NUMBER = 1;
            public static final int VIA_MAIN_ROAD_FIELD_NUMBER = 2;
            public static final int VIA_SERVICE_FIELD_NUMBER = 3;
            private int cachedSize;
            private List<ViaCheckSer> viaCheckser_;
            private List<ViaCityInfo> viaCityInfo_;
            private List<ViaMainRoad> viaMainRoad_;
            private List<ViaService> viaService_;

            public static final class Point extends AbstractC32311c {
                public static final int X_FIELD_NUMBER = 1;
                public static final int Y_FIELD_NUMBER = 2;
                private boolean hasX;
                private boolean hasY;

                /* renamed from: x_ */
                private double f10170x_ = 0.0d;

                /* renamed from: y_ */
                private double f10171y_ = 0.0d;
                private int cachedSize = -1;

                public static Point parseFrom(C32310b c32310b) throws IOException {
                    return new Point().mergeFrom(c32310b);
                }

                public Point clearX() {
                    this.hasX = false;
                    this.f10170x_ = 0.0d;
                    return this;
                }

                public Point clearY() {
                    this.hasY = false;
                    this.f10171y_ = 0.0d;
                    return this;
                }

                @Override // cx.AbstractC32311c
                public Point mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 9) {
                            setX(c32310b.m131716m());
                        } else if (iM131698H == 17) {
                            setY(c32310b.m131716m());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public Point setX(double d11) {
                    this.hasX = true;
                    this.f10170x_ = d11;
                    return this;
                }

                public Point setY(double d11) {
                    this.hasY = true;
                    this.f10171y_ = d11;
                    return this;
                }

                public static Point parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Point) new Point().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public double getX() {
                    return this.f10170x_;
                }

                public double getY() {
                    return this.f10171y_;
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108312h;
                    if (hasX()) {
                        iM108312h = CodedOutputStreamMicro.m108312h(1, getX());
                    } else {
                        iM108312h = 0;
                    }
                    if (hasY()) {
                        iM108312h += CodedOutputStreamMicro.m108312h(2, getY());
                    }
                    this.cachedSize = iM108312h;
                    return iM108312h;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasX()) {
                        codedOutputStreamMicro.m108361f0(1, getX());
                    }
                    if (hasY()) {
                        codedOutputStreamMicro.m108361f0(2, getY());
                    }
                }
            }

            public static final class ServiceGasInfo extends AbstractC32311c {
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

                public static ServiceGasInfo parseFrom(C32310b c32310b) throws IOException {
                    return new ServiceGasInfo().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public ServiceGasInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setStationStatus(c32310b.m131722s());
                        } else if (iM131698H == 16) {
                            setBrand(c32310b.m131722s());
                        } else if (iM131698H == 24) {
                            setLabel(c32310b.m131722s());
                        } else if (iM131698H == 32) {
                            setGasType(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public ServiceGasInfo setBrand(int i11) {
                    this.hasBrand = true;
                    this.brand_ = i11;
                    return this;
                }

                public ServiceGasInfo setGasType(int i11) {
                    this.hasGasType = true;
                    this.gasType_ = i11;
                    return this;
                }

                public ServiceGasInfo setLabel(int i11) {
                    this.hasLabel = true;
                    this.label_ = i11;
                    return this;
                }

                public ServiceGasInfo setStationStatus(int i11) {
                    this.hasStationStatus = true;
                    this.stationStatus_ = i11;
                    return this;
                }

                public static ServiceGasInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ServiceGasInfo) new ServiceGasInfo().mergeFrom(bArr);
                }

                public int getBrand() {
                    return this.brand_;
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasStationStatus()) {
                        iM108324t = CodedOutputStreamMicro.m108324t(1, getStationStatus());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasBrand()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(2, getBrand());
                    }
                    if (hasLabel()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(3, getLabel());
                    }
                    if (hasGasType()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(4, getGasType());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasStationStatus()) {
                        codedOutputStreamMicro.m108373r0(1, getStationStatus());
                    }
                    if (hasBrand()) {
                        codedOutputStreamMicro.m108373r0(2, getBrand());
                    }
                    if (hasLabel()) {
                        codedOutputStreamMicro.m108373r0(3, getLabel());
                    }
                    if (hasGasType()) {
                        codedOutputStreamMicro.m108373r0(4, getGasType());
                    }
                }
            }

            public static final class ViaCheckSer extends AbstractC32311c {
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

                public static ViaCheckSer parseFrom(C32310b c32310b) throws IOException {
                    return new ViaCheckSer().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public ViaCheckSer mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            setCheckserName(c32310b.m131697G());
                        } else if (iM131698H == 16) {
                            setCheckserNameDistanceFromStart(c32310b.m131722s());
                        } else if (iM131698H == 24) {
                            setDuration(c32310b.m131722s());
                        } else if (iM131698H == 34) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setLabelPoint(point);
                        } else if (iM131698H == 40) {
                            setCanBeViaNode(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public ViaCheckSer setCanBeViaNode(int i11) {
                    this.hasCanBeViaNode = true;
                    this.canBeViaNode_ = i11;
                    return this;
                }

                public ViaCheckSer setCheckserName(String str) {
                    this.hasCheckserName = true;
                    this.checkserName_ = str;
                    return this;
                }

                public ViaCheckSer setCheckserNameDistanceFromStart(int i11) {
                    this.hasCheckserNameDistanceFromStart = true;
                    this.checkserNameDistanceFromStart_ = i11;
                    return this;
                }

                public ViaCheckSer setDuration(int i11) {
                    this.hasDuration = true;
                    this.duration_ = i11;
                    return this;
                }

                public static ViaCheckSer parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ViaCheckSer) new ViaCheckSer().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasCheckserName()) {
                        iM108324t = CodedOutputStreamMicro.m108293J(1, getCheckserName());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasCheckserNameDistanceFromStart()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(2, getCheckserNameDistanceFromStart());
                    }
                    if (hasDuration()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(3, getDuration());
                    }
                    if (hasLabelPoint()) {
                        iM108324t += CodedOutputStreamMicro.m108328x(4, getLabelPoint());
                    }
                    if (hasCanBeViaNode()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(5, getCanBeViaNode());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCheckserName()) {
                        codedOutputStreamMicro.m108344N0(1, getCheckserName());
                    }
                    if (hasCheckserNameDistanceFromStart()) {
                        codedOutputStreamMicro.m108373r0(2, getCheckserNameDistanceFromStart());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.m108373r0(3, getDuration());
                    }
                    if (hasLabelPoint()) {
                        codedOutputStreamMicro.m108377v0(4, getLabelPoint());
                    }
                    if (hasCanBeViaNode()) {
                        codedOutputStreamMicro.m108373r0(5, getCanBeViaNode());
                    }
                }
            }

            public static final class ViaCityInfo extends AbstractC32311c {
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

                public static ViaCityInfo parseFrom(C32310b c32310b) throws IOException {
                    return new ViaCityInfo().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public ViaCityInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            setCityName(c32310b.m131697G());
                        } else if (iM131698H == 16) {
                            setCityId(c32310b.m131722s());
                        } else if (iM131698H == 24) {
                            setCityDistanceFromStart(c32310b.m131722s());
                        } else if (iM131698H == 32) {
                            setDuration(c32310b.m131722s());
                        } else if (iM131698H == 40) {
                            setPriority(c32310b.m131722s());
                        } else if (iM131698H == 50) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setPoint(point);
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public ViaCityInfo setCityDistanceFromStart(int i11) {
                    this.hasCityDistanceFromStart = true;
                    this.cityDistanceFromStart_ = i11;
                    return this;
                }

                public ViaCityInfo setCityId(int i11) {
                    this.hasCityId = true;
                    this.cityId_ = i11;
                    return this;
                }

                public ViaCityInfo setCityName(String str) {
                    this.hasCityName = true;
                    this.cityName_ = str;
                    return this;
                }

                public ViaCityInfo setDuration(int i11) {
                    this.hasDuration = true;
                    this.duration_ = i11;
                    return this;
                }

                public ViaCityInfo setPriority(int i11) {
                    this.hasPriority = true;
                    this.priority_ = i11;
                    return this;
                }

                public static ViaCityInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ViaCityInfo) new ViaCityInfo().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108328x;
                    if (hasCityName()) {
                        iM108328x = CodedOutputStreamMicro.m108293J(1, getCityName());
                    } else {
                        iM108328x = 0;
                    }
                    if (hasCityId()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(2, getCityId());
                    }
                    if (hasCityDistanceFromStart()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(3, getCityDistanceFromStart());
                    }
                    if (hasDuration()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(4, getDuration());
                    }
                    if (hasPriority()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(5, getPriority());
                    }
                    if (hasPoint()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(6, getPoint());
                    }
                    this.cachedSize = iM108328x;
                    return iM108328x;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCityName()) {
                        codedOutputStreamMicro.m108344N0(1, getCityName());
                    }
                    if (hasCityId()) {
                        codedOutputStreamMicro.m108373r0(2, getCityId());
                    }
                    if (hasCityDistanceFromStart()) {
                        codedOutputStreamMicro.m108373r0(3, getCityDistanceFromStart());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.m108373r0(4, getDuration());
                    }
                    if (hasPriority()) {
                        codedOutputStreamMicro.m108373r0(5, getPriority());
                    }
                    if (hasPoint()) {
                        codedOutputStreamMicro.m108377v0(6, getPoint());
                    }
                }
            }

            public static final class ViaMainRoad extends AbstractC32311c {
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

                public static ViaMainRoad parseFrom(C32310b c32310b) throws IOException {
                    return new ViaMainRoad().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public ViaMainRoad mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            setMainRoadName(c32310b.m131697G());
                        } else if (iM131698H == 16) {
                            setMainRoadType(c32310b.m131722s());
                        } else if (iM131698H == 26) {
                            setLaneCount(c32310b.m131697G());
                        } else if (iM131698H == 34) {
                            setSpeedLimit(c32310b.m131697G());
                        } else if (iM131698H == 40) {
                            setDistance(c32310b.m131722s());
                        } else if (iM131698H == 50) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setLabelPoint(point);
                        } else if (iM131698H == 58) {
                            Point point2 = new Point();
                            c32310b.m131724u(point2);
                            setStart(point2);
                        } else if (iM131698H == 66) {
                            Point point3 = new Point();
                            c32310b.m131724u(point3);
                            setEnd(point3);
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public ViaMainRoad setDistance(int i11) {
                    this.hasDistance = true;
                    this.distance_ = i11;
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

                public ViaMainRoad setMainRoadType(int i11) {
                    this.hasMainRoadType = true;
                    this.mainRoadType_ = i11;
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

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108328x;
                    if (hasMainRoadName()) {
                        iM108328x = CodedOutputStreamMicro.m108293J(1, getMainRoadName());
                    } else {
                        iM108328x = 0;
                    }
                    if (hasMainRoadType()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(2, getMainRoadType());
                    }
                    if (hasLaneCount()) {
                        iM108328x += CodedOutputStreamMicro.m108293J(3, getLaneCount());
                    }
                    if (hasSpeedLimit()) {
                        iM108328x += CodedOutputStreamMicro.m108293J(4, getSpeedLimit());
                    }
                    if (hasDistance()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(5, getDistance());
                    }
                    if (hasLabelPoint()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(6, getLabelPoint());
                    }
                    if (hasStart()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(7, getStart());
                    }
                    if (hasEnd()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(8, getEnd());
                    }
                    this.cachedSize = iM108328x;
                    return iM108328x;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasMainRoadName()) {
                        codedOutputStreamMicro.m108344N0(1, getMainRoadName());
                    }
                    if (hasMainRoadType()) {
                        codedOutputStreamMicro.m108373r0(2, getMainRoadType());
                    }
                    if (hasLaneCount()) {
                        codedOutputStreamMicro.m108344N0(3, getLaneCount());
                    }
                    if (hasSpeedLimit()) {
                        codedOutputStreamMicro.m108344N0(4, getSpeedLimit());
                    }
                    if (hasDistance()) {
                        codedOutputStreamMicro.m108373r0(5, getDistance());
                    }
                    if (hasLabelPoint()) {
                        codedOutputStreamMicro.m108377v0(6, getLabelPoint());
                    }
                    if (hasStart()) {
                        codedOutputStreamMicro.m108377v0(7, getStart());
                    }
                    if (hasEnd()) {
                        codedOutputStreamMicro.m108377v0(8, getEnd());
                    }
                }
            }

            public static final class ViaService extends AbstractC32311c {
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

                public static ViaService parseFrom(C32310b c32310b) throws IOException {
                    return new ViaService().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public ViaService mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            setServiceName(c32310b.m131697G());
                        } else if (iM131698H == 16) {
                            setServiceDistanceFromStart(c32310b.m131722s());
                        } else if (iM131698H == 24) {
                            setDuration(c32310b.m131722s());
                        } else if (iM131698H == 34) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setLabelPoint(point);
                        } else if (iM131698H == 40) {
                            setCanBeViaNode(c32310b.m131722s());
                        } else if (iM131698H == 48) {
                            setServiceSupport(c32310b.m131722s());
                        } else if (iM131698H == 58) {
                            ServiceGasInfo serviceGasInfo = new ServiceGasInfo();
                            c32310b.m131724u(serviceGasInfo);
                            setServiceGasInfo(serviceGasInfo);
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public ViaService setCanBeViaNode(int i11) {
                    this.hasCanBeViaNode = true;
                    this.canBeViaNode_ = i11;
                    return this;
                }

                public ViaService setDuration(int i11) {
                    this.hasDuration = true;
                    this.duration_ = i11;
                    return this;
                }

                public ViaService setServiceDistanceFromStart(int i11) {
                    this.hasServiceDistanceFromStart = true;
                    this.serviceDistanceFromStart_ = i11;
                    return this;
                }

                public ViaService setServiceName(String str) {
                    this.hasServiceName = true;
                    this.serviceName_ = str;
                    return this;
                }

                public ViaService setServiceSupport(int i11) {
                    this.hasServiceSupport = true;
                    this.serviceSupport_ = i11;
                    return this;
                }

                public static ViaService parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ViaService) new ViaService().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108328x;
                    if (hasServiceName()) {
                        iM108328x = CodedOutputStreamMicro.m108293J(1, getServiceName());
                    } else {
                        iM108328x = 0;
                    }
                    if (hasServiceDistanceFromStart()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(2, getServiceDistanceFromStart());
                    }
                    if (hasDuration()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(3, getDuration());
                    }
                    if (hasLabelPoint()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(4, getLabelPoint());
                    }
                    if (hasCanBeViaNode()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(5, getCanBeViaNode());
                    }
                    if (hasServiceSupport()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(6, getServiceSupport());
                    }
                    if (hasServiceGasInfo()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(7, getServiceGasInfo());
                    }
                    this.cachedSize = iM108328x;
                    return iM108328x;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasServiceName()) {
                        codedOutputStreamMicro.m108344N0(1, getServiceName());
                    }
                    if (hasServiceDistanceFromStart()) {
                        codedOutputStreamMicro.m108373r0(2, getServiceDistanceFromStart());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.m108373r0(3, getDuration());
                    }
                    if (hasLabelPoint()) {
                        codedOutputStreamMicro.m108377v0(4, getLabelPoint());
                    }
                    if (hasCanBeViaNode()) {
                        codedOutputStreamMicro.m108373r0(5, getCanBeViaNode());
                    }
                    if (hasServiceSupport()) {
                        codedOutputStreamMicro.m108373r0(6, getServiceSupport());
                    }
                    if (hasServiceGasInfo()) {
                        codedOutputStreamMicro.m108377v0(7, getServiceGasInfo());
                    }
                }
            }

            public static LongDistanceInfo parseFrom(C32310b c32310b) throws IOException {
                return new LongDistanceInfo().mergeFrom(c32310b);
            }

            @Override // cx.AbstractC32311c
            public LongDistanceInfo mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        ViaCityInfo viaCityInfo = new ViaCityInfo();
                        c32310b.m131724u(viaCityInfo);
                        addViaCityInfo(viaCityInfo);
                    } else if (iM131698H == 18) {
                        ViaMainRoad viaMainRoad = new ViaMainRoad();
                        c32310b.m131724u(viaMainRoad);
                        addViaMainRoad(viaMainRoad);
                    } else if (iM131698H == 26) {
                        ViaService viaService = new ViaService();
                        c32310b.m131724u(viaService);
                        addViaService(viaService);
                    } else if (iM131698H == 34) {
                        ViaCheckSer viaCheckSer = new ViaCheckSer();
                        c32310b.m131724u(viaCheckSer);
                        addViaCheckser(viaCheckSer);
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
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

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public ViaCheckSer getViaCheckser(int i11) {
                return this.viaCheckser_.get(i11);
            }

            public int getViaCheckserCount() {
                return this.viaCheckser_.size();
            }

            public List<ViaCheckSer> getViaCheckserList() {
                return this.viaCheckser_;
            }

            public ViaCityInfo getViaCityInfo(int i11) {
                return this.viaCityInfo_.get(i11);
            }

            public int getViaCityInfoCount() {
                return this.viaCityInfo_.size();
            }

            public List<ViaCityInfo> getViaCityInfoList() {
                return this.viaCityInfo_;
            }

            public ViaMainRoad getViaMainRoad(int i11) {
                return this.viaMainRoad_.get(i11);
            }

            public int getViaMainRoadCount() {
                return this.viaMainRoad_.size();
            }

            public List<ViaMainRoad> getViaMainRoadList() {
                return this.viaMainRoad_;
            }

            public ViaService getViaService(int i11) {
                return this.viaService_.get(i11);
            }

            public int getViaServiceCount() {
                return this.viaService_.size();
            }

            public List<ViaService> getViaServiceList() {
                return this.viaService_;
            }

            public LongDistanceInfo setViaCheckser(int i11, ViaCheckSer viaCheckSer) {
                if (viaCheckSer == null) {
                    return this;
                }
                this.viaCheckser_.set(i11, viaCheckSer);
                return this;
            }

            public LongDistanceInfo setViaCityInfo(int i11, ViaCityInfo viaCityInfo) {
                if (viaCityInfo == null) {
                    return this;
                }
                this.viaCityInfo_.set(i11, viaCityInfo);
                return this;
            }

            public LongDistanceInfo setViaMainRoad(int i11, ViaMainRoad viaMainRoad) {
                if (viaMainRoad == null) {
                    return this;
                }
                this.viaMainRoad_.set(i11, viaMainRoad);
                return this;
            }

            public LongDistanceInfo setViaService(int i11, ViaService viaService) {
                if (viaService == null) {
                    return this;
                }
                this.viaService_.set(i11, viaService);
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                Iterator<ViaCityInfo> it = getViaCityInfoList().iterator();
                int iM108328x = 0;
                while (it.hasNext()) {
                    iM108328x += CodedOutputStreamMicro.m108328x(1, it.next());
                }
                Iterator<ViaMainRoad> it2 = getViaMainRoadList().iterator();
                while (it2.hasNext()) {
                    iM108328x += CodedOutputStreamMicro.m108328x(2, it2.next());
                }
                Iterator<ViaService> it3 = getViaServiceList().iterator();
                while (it3.hasNext()) {
                    iM108328x += CodedOutputStreamMicro.m108328x(3, it3.next());
                }
                Iterator<ViaCheckSer> it4 = getViaCheckserList().iterator();
                while (it4.hasNext()) {
                    iM108328x += CodedOutputStreamMicro.m108328x(4, it4.next());
                }
                this.cachedSize = iM108328x;
                return iM108328x;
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

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<ViaCityInfo> it = getViaCityInfoList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108377v0(1, it.next());
                }
                Iterator<ViaMainRoad> it2 = getViaMainRoadList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.m108377v0(2, it2.next());
                }
                Iterator<ViaService> it3 = getViaServiceList().iterator();
                while (it3.hasNext()) {
                    codedOutputStreamMicro.m108377v0(3, it3.next());
                }
                Iterator<ViaCheckSer> it4 = getViaCheckserList().iterator();
                while (it4.hasNext()) {
                    codedOutputStreamMicro.m108377v0(4, it4.next());
                }
            }
        }

        public static final class Point extends AbstractC32311c {
            public static final int X_FIELD_NUMBER = 1;
            public static final int Y_FIELD_NUMBER = 2;
            private boolean hasX;
            private boolean hasY;

            /* renamed from: x_ */
            private double f10172x_ = 0.0d;

            /* renamed from: y_ */
            private double f10173y_ = 0.0d;
            private int cachedSize = -1;

            public static Point parseFrom(C32310b c32310b) throws IOException {
                return new Point().mergeFrom(c32310b);
            }

            public Point clearX() {
                this.hasX = false;
                this.f10172x_ = 0.0d;
                return this;
            }

            public Point clearY() {
                this.hasY = false;
                this.f10173y_ = 0.0d;
                return this;
            }

            @Override // cx.AbstractC32311c
            public Point mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 9) {
                        setX(c32310b.m131716m());
                    } else if (iM131698H == 17) {
                        setY(c32310b.m131716m());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public Point setX(double d11) {
                this.hasX = true;
                this.f10172x_ = d11;
                return this;
            }

            public Point setY(double d11) {
                this.hasY = true;
                this.f10173y_ = d11;
                return this;
            }

            public static Point parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Point) new Point().mergeFrom(bArr);
            }

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public double getX() {
                return this.f10172x_;
            }

            public double getY() {
                return this.f10173y_;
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108312h;
                if (hasX()) {
                    iM108312h = CodedOutputStreamMicro.m108312h(1, getX());
                } else {
                    iM108312h = 0;
                }
                if (hasY()) {
                    iM108312h += CodedOutputStreamMicro.m108312h(2, getY());
                }
                this.cachedSize = iM108312h;
                return iM108312h;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasX()) {
                    codedOutputStreamMicro.m108361f0(1, getX());
                }
                if (hasY()) {
                    codedOutputStreamMicro.m108361f0(2, getY());
                }
            }
        }

        public static final class Routes extends AbstractC32311c {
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

            public static final class CameraInfo extends AbstractC32311c {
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

                public static CameraInfo parseFrom(C32310b c32310b) throws IOException {
                    return new CameraInfo().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public CameraInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setType(c32310b.m131722s());
                        } else if (iM131698H == 16) {
                            setDist(c32310b.m131722s());
                        } else if (iM131698H == 26) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setPos(point);
                        } else if (iM131698H == 32) {
                            setPriority(c32310b.m131722s());
                        } else if (iM131698H == 40) {
                            setIconId(c32310b.m131722s());
                        } else if (iM131698H == 48) {
                            setSpeedLimit(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public CameraInfo setDist(int i11) {
                    this.hasDist = true;
                    this.dist_ = i11;
                    return this;
                }

                public CameraInfo setIconId(int i11) {
                    this.hasIconId = true;
                    this.iconId_ = i11;
                    return this;
                }

                public CameraInfo setPriority(int i11) {
                    this.hasPriority = true;
                    this.priority_ = i11;
                    return this;
                }

                public CameraInfo setSpeedLimit(int i11) {
                    this.hasSpeedLimit = true;
                    this.speedLimit_ = i11;
                    return this;
                }

                public CameraInfo setType(int i11) {
                    this.hasType = true;
                    this.type_ = i11;
                    return this;
                }

                public static CameraInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (CameraInfo) new CameraInfo().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasType()) {
                        iM108324t = CodedOutputStreamMicro.m108324t(1, getType());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasDist()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(2, getDist());
                    }
                    if (hasPos()) {
                        iM108324t += CodedOutputStreamMicro.m108328x(3, getPos());
                    }
                    if (hasPriority()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(4, getPriority());
                    }
                    if (hasIconId()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(5, getIconId());
                    }
                    if (hasSpeedLimit()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(6, getSpeedLimit());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                public final boolean isInitialized() {
                    if (hasPos() && !getPos().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasType()) {
                        codedOutputStreamMicro.m108373r0(1, getType());
                    }
                    if (hasDist()) {
                        codedOutputStreamMicro.m108373r0(2, getDist());
                    }
                    if (hasPos()) {
                        codedOutputStreamMicro.m108377v0(3, getPos());
                    }
                    if (hasPriority()) {
                        codedOutputStreamMicro.m108373r0(4, getPriority());
                    }
                    if (hasIconId()) {
                        codedOutputStreamMicro.m108373r0(5, getIconId());
                    }
                    if (hasSpeedLimit()) {
                        codedOutputStreamMicro.m108373r0(6, getSpeedLimit());
                    }
                }
            }

            public static final class CarPreferInfo extends AbstractC32311c {
                public static final int CAR_PREFER_TAB_FIELD_NUMBER = 2;
                public static final int CAR_PREFER_VAL_FIELD_NUMBER = 1;
                private boolean hasCarPreferTab;
                private boolean hasCarPreferVal;
                private int carPreferVal_ = 0;
                private C32309a carPreferTab_ = C32309a.f124847c;
                private int cachedSize = -1;

                public static CarPreferInfo parseFrom(C32310b c32310b) throws IOException {
                    return new CarPreferInfo().mergeFrom(c32310b);
                }

                public CarPreferInfo clearCarPreferTab() {
                    this.hasCarPreferTab = false;
                    this.carPreferTab_ = C32309a.f124847c;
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

                @Override // cx.AbstractC32311c
                public CarPreferInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setCarPreferVal(c32310b.m131722s());
                        } else if (iM131698H == 18) {
                            setCarPreferTab(c32310b.m131715l());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public CarPreferInfo setCarPreferTab(C32309a c32309a) {
                    this.hasCarPreferTab = true;
                    this.carPreferTab_ = c32309a;
                    return this;
                }

                public CarPreferInfo setCarPreferVal(int i11) {
                    this.hasCarPreferVal = true;
                    this.carPreferVal_ = i11;
                    return this;
                }

                public static CarPreferInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (CarPreferInfo) new CarPreferInfo().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public C32309a getCarPreferTab() {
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108310f;
                    if (hasCarPreferVal()) {
                        iM108310f = CodedOutputStreamMicro.m108324t(1, getCarPreferVal());
                    } else {
                        iM108310f = 0;
                    }
                    if (hasCarPreferTab()) {
                        iM108310f += CodedOutputStreamMicro.m108310f(2, getCarPreferTab());
                    }
                    this.cachedSize = iM108310f;
                    return iM108310f;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasCarPreferVal()) {
                        codedOutputStreamMicro.m108373r0(1, getCarPreferVal());
                    }
                    if (hasCarPreferTab()) {
                        codedOutputStreamMicro.m108359d0(2, getCarPreferTab());
                    }
                }
            }

            public static final class CarPreferInfoArray extends AbstractC32311c {
                public static final int CAR_CITY_CODE_FIELD_NUMBER = 2;
                public static final int CAR_INFO_ARRAY_FIELD_NUMBER = 1;
                public static final int LOCAL_ENABLE_TIPS_FIELD_NUMBER = 3;
                private boolean hasCarCityCode;
                private boolean hasLocalEnableTips;
                private List<CarPreferInfo> carInfoArray_ = Collections.EMPTY_LIST;
                private int carCityCode_ = -1;
                private C32309a localEnableTips_ = C32309a.f124847c;
                private int cachedSize = -1;

                public static CarPreferInfoArray parseFrom(C32310b c32310b) throws IOException {
                    return new CarPreferInfoArray().mergeFrom(c32310b);
                }

                public CarPreferInfoArray clearCarCityCode() {
                    this.hasCarCityCode = false;
                    this.carCityCode_ = -1;
                    return this;
                }

                public CarPreferInfoArray clearLocalEnableTips() {
                    this.hasLocalEnableTips = false;
                    this.localEnableTips_ = C32309a.f124847c;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                @Override // cx.AbstractC32311c
                public CarPreferInfoArray mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            CarPreferInfo carPreferInfo = new CarPreferInfo();
                            c32310b.m131724u(carPreferInfo);
                            addCarInfoArray(carPreferInfo);
                        } else if (iM131698H == 16) {
                            setCarCityCode(c32310b.m131722s());
                        } else if (iM131698H == 26) {
                            setLocalEnableTips(c32310b.m131715l());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public CarPreferInfoArray setCarCityCode(int i11) {
                    this.hasCarCityCode = true;
                    this.carCityCode_ = i11;
                    return this;
                }

                public CarPreferInfoArray setLocalEnableTips(C32309a c32309a) {
                    this.hasLocalEnableTips = true;
                    this.localEnableTips_ = c32309a;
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

                @Override // cx.AbstractC32311c
                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getCarCityCode() {
                    return this.carCityCode_;
                }

                public CarPreferInfo getCarInfoArray(int i11) {
                    return this.carInfoArray_.get(i11);
                }

                public int getCarInfoArrayCount() {
                    return this.carInfoArray_.size();
                }

                public List<CarPreferInfo> getCarInfoArrayList() {
                    return this.carInfoArray_;
                }

                public C32309a getLocalEnableTips() {
                    return this.localEnableTips_;
                }

                public boolean hasCarCityCode() {
                    return this.hasCarCityCode;
                }

                public boolean hasLocalEnableTips() {
                    return this.hasLocalEnableTips;
                }

                public CarPreferInfoArray setCarInfoArray(int i11, CarPreferInfo carPreferInfo) {
                    if (carPreferInfo == null) {
                        return this;
                    }
                    this.carInfoArray_.set(i11, carPreferInfo);
                    return this;
                }

                public final CarPreferInfoArray clear() {
                    clearCarInfoArray();
                    clearCarCityCode();
                    clearLocalEnableTips();
                    this.cachedSize = -1;
                    return this;
                }

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    Iterator<CarPreferInfo> it = getCarInfoArrayList().iterator();
                    int iM108310f = 0;
                    while (it.hasNext()) {
                        iM108310f += CodedOutputStreamMicro.m108328x(1, it.next());
                    }
                    if (hasCarCityCode()) {
                        iM108310f += CodedOutputStreamMicro.m108324t(2, getCarCityCode());
                    }
                    if (hasLocalEnableTips()) {
                        iM108310f += CodedOutputStreamMicro.m108310f(3, getLocalEnableTips());
                    }
                    this.cachedSize = iM108310f;
                    return iM108310f;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    Iterator<CarPreferInfo> it = getCarInfoArrayList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.m108377v0(1, it.next());
                    }
                    if (hasCarCityCode()) {
                        codedOutputStreamMicro.m108373r0(2, getCarCityCode());
                    }
                    if (hasLocalEnableTips()) {
                        codedOutputStreamMicro.m108359d0(3, getLocalEnableTips());
                    }
                }
            }

            public static final class DescribeInfo extends AbstractC32311c {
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

                public static DescribeInfo parseFrom(C32310b c32310b) throws IOException {
                    return new DescribeInfo().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public DescribeInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setLabelType(c32310b.m131722s());
                        } else if (iM131698H == 18) {
                            setAttrStr(c32310b.m131697G());
                        } else if (iM131698H == 26) {
                            setRoadStr(c32310b.m131697G());
                        } else if (iM131698H == 34) {
                            setRcStr(c32310b.m131697G());
                        } else if (iM131698H == 42) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setPos(point);
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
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

                public DescribeInfo setLabelType(int i11) {
                    this.hasLabelType = true;
                    this.labelType_ = i11;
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

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108328x;
                    if (hasLabelType()) {
                        iM108328x = CodedOutputStreamMicro.m108324t(1, getLabelType());
                    } else {
                        iM108328x = 0;
                    }
                    if (hasAttrStr()) {
                        iM108328x += CodedOutputStreamMicro.m108293J(2, getAttrStr());
                    }
                    if (hasRoadStr()) {
                        iM108328x += CodedOutputStreamMicro.m108293J(3, getRoadStr());
                    }
                    if (hasRcStr()) {
                        iM108328x += CodedOutputStreamMicro.m108293J(4, getRcStr());
                    }
                    if (hasPos()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(5, getPos());
                    }
                    this.cachedSize = iM108328x;
                    return iM108328x;
                }

                public final boolean isInitialized() {
                    if (hasPos() && !getPos().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasLabelType()) {
                        codedOutputStreamMicro.m108373r0(1, getLabelType());
                    }
                    if (hasAttrStr()) {
                        codedOutputStreamMicro.m108344N0(2, getAttrStr());
                    }
                    if (hasRoadStr()) {
                        codedOutputStreamMicro.m108344N0(3, getRoadStr());
                    }
                    if (hasRcStr()) {
                        codedOutputStreamMicro.m108344N0(4, getRcStr());
                    }
                    if (hasPos()) {
                        codedOutputStreamMicro.m108377v0(5, getPos());
                    }
                }
            }

            public static final class DstStreetView extends AbstractC32311c {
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

                public static DstStreetView parseFrom(C32310b c32310b) throws IOException {
                    return new DstStreetView().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public DstStreetView mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            setStreetViewUrl(c32310b.m131697G());
                        } else if (iM131698H == 18) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setPoint(point);
                        } else if (iM131698H == 26) {
                            setImageUrl(c32310b.m131697G());
                        } else if (iM131698H == 32) {
                            setImageType(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public DstStreetView setImageType(int i11) {
                    this.hasImageType = true;
                    this.imageType_ = i11;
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

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasStreetViewUrl()) {
                        iM108324t = CodedOutputStreamMicro.m108293J(1, getStreetViewUrl());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasPoint()) {
                        iM108324t += CodedOutputStreamMicro.m108328x(2, getPoint());
                    }
                    if (hasImageUrl()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(3, getImageUrl());
                    }
                    if (hasImageType()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(4, getImageType());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                public final boolean isInitialized() {
                    if (hasPoint() && !getPoint().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasStreetViewUrl()) {
                        codedOutputStreamMicro.m108344N0(1, getStreetViewUrl());
                    }
                    if (hasPoint()) {
                        codedOutputStreamMicro.m108377v0(2, getPoint());
                    }
                    if (hasImageUrl()) {
                        codedOutputStreamMicro.m108344N0(3, getImageUrl());
                    }
                    if (hasImageType()) {
                        codedOutputStreamMicro.m108373r0(4, getImageType());
                    }
                }
            }

            public static final class Legs extends AbstractC32311c {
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

                public static final class DurationInfo extends AbstractC32311c {
                    public static final int INFOS_FIELD_NUMBER = 3;
                    public static final int INTERVAL_FIELD_NUMBER = 1;
                    public static final int TIMESTAMP_FIELD_NUMBER = 2;
                    private boolean hasInterval;
                    private boolean hasTimestamp;
                    private List<Infos> infos_ = Collections.EMPTY_LIST;
                    private int interval_ = 0;
                    private String timestamp_ = "";
                    private int cachedSize = -1;

                    public static final class Infos extends AbstractC32311c {
                        public static final int DURATION_FIELD_NUMBER = 2;
                        public static final int INDEX_FIELD_NUMBER = 1;
                        private boolean hasDuration;
                        private boolean hasIndex;
                        private int index_ = 0;
                        private int duration_ = 0;
                        private int cachedSize = -1;

                        public static Infos parseFrom(C32310b c32310b) throws IOException {
                            return new Infos().mergeFrom(c32310b);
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

                        @Override // cx.AbstractC32311c
                        public Infos mergeFrom(C32310b c32310b) throws IOException {
                            while (true) {
                                int iM131698H = c32310b.m131698H();
                                if (iM131698H == 0) {
                                    break;
                                }
                                if (iM131698H == 8) {
                                    setIndex(c32310b.m131722s());
                                } else if (iM131698H == 16) {
                                    setDuration(c32310b.m131722s());
                                } else if (!parseUnknownField(c32310b, iM131698H)) {
                                    break;
                                }
                            }
                            return this;
                        }

                        public Infos setDuration(int i11) {
                            this.hasDuration = true;
                            this.duration_ = i11;
                            return this;
                        }

                        public Infos setIndex(int i11) {
                            this.hasIndex = true;
                            this.index_ = i11;
                            return this;
                        }

                        public static Infos parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                            return (Infos) new Infos().mergeFrom(bArr);
                        }

                        @Override // cx.AbstractC32311c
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

                        @Override // cx.AbstractC32311c
                        public int getSerializedSize() {
                            int iM108324t;
                            if (hasIndex()) {
                                iM108324t = CodedOutputStreamMicro.m108324t(1, getIndex());
                            } else {
                                iM108324t = 0;
                            }
                            if (hasDuration()) {
                                iM108324t += CodedOutputStreamMicro.m108324t(2, getDuration());
                            }
                            this.cachedSize = iM108324t;
                            return iM108324t;
                        }

                        @Override // cx.AbstractC32311c
                        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                            if (hasIndex()) {
                                codedOutputStreamMicro.m108373r0(1, getIndex());
                            }
                            if (hasDuration()) {
                                codedOutputStreamMicro.m108373r0(2, getDuration());
                            }
                        }
                    }

                    public static DurationInfo parseFrom(C32310b c32310b) throws IOException {
                        return new DurationInfo().mergeFrom(c32310b);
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

                    @Override // cx.AbstractC32311c
                    public DurationInfo mergeFrom(C32310b c32310b) throws IOException {
                        while (true) {
                            int iM131698H = c32310b.m131698H();
                            if (iM131698H == 0) {
                                break;
                            }
                            if (iM131698H == 8) {
                                setInterval(c32310b.m131722s());
                            } else if (iM131698H == 18) {
                                setTimestamp(c32310b.m131697G());
                            } else if (iM131698H == 26) {
                                Infos infos = new Infos();
                                c32310b.m131724u(infos);
                                addInfos(infos);
                            } else if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public DurationInfo setInterval(int i11) {
                        this.hasInterval = true;
                        this.interval_ = i11;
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

                    @Override // cx.AbstractC32311c
                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public Infos getInfos(int i11) {
                        return this.infos_.get(i11);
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

                    public DurationInfo setInfos(int i11, Infos infos) {
                        if (infos == null) {
                            return this;
                        }
                        this.infos_.set(i11, infos);
                        return this;
                    }

                    public final DurationInfo clear() {
                        clearInfos();
                        clearInterval();
                        clearTimestamp();
                        this.cachedSize = -1;
                        return this;
                    }

                    @Override // cx.AbstractC32311c
                    public int getSerializedSize() {
                        int iM108328x;
                        if (hasInterval()) {
                            iM108328x = CodedOutputStreamMicro.m108324t(1, getInterval());
                        } else {
                            iM108328x = 0;
                        }
                        if (hasTimestamp()) {
                            iM108328x += CodedOutputStreamMicro.m108293J(2, getTimestamp());
                        }
                        Iterator<Infos> it = getInfosList().iterator();
                        while (it.hasNext()) {
                            iM108328x += CodedOutputStreamMicro.m108328x(3, it.next());
                        }
                        this.cachedSize = iM108328x;
                        return iM108328x;
                    }

                    @Override // cx.AbstractC32311c
                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasInterval()) {
                            codedOutputStreamMicro.m108373r0(1, getInterval());
                        }
                        if (hasTimestamp()) {
                            codedOutputStreamMicro.m108344N0(2, getTimestamp());
                        }
                        Iterator<Infos> it = getInfosList().iterator();
                        while (it.hasNext()) {
                            codedOutputStreamMicro.m108377v0(3, it.next());
                        }
                    }
                }

                public static final class DurationWholeday extends AbstractC32311c {
                    public static final int INFOS_FIELD_NUMBER = 3;
                    public static final int INTERVAL_FIELD_NUMBER = 1;
                    public static final int TIMESTAMP_FIELD_NUMBER = 2;
                    private boolean hasInterval;
                    private boolean hasTimestamp;
                    private List<Infos> infos_ = Collections.EMPTY_LIST;
                    private int interval_ = 0;
                    private String timestamp_ = "";
                    private int cachedSize = -1;

                    public static final class Infos extends AbstractC32311c {
                        public static final int DURATION_FIELD_NUMBER = 2;
                        public static final int INDEX_FIELD_NUMBER = 1;
                        private boolean hasDuration;
                        private boolean hasIndex;
                        private int index_ = 0;
                        private int duration_ = 0;
                        private int cachedSize = -1;

                        public static Infos parseFrom(C32310b c32310b) throws IOException {
                            return new Infos().mergeFrom(c32310b);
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

                        @Override // cx.AbstractC32311c
                        public Infos mergeFrom(C32310b c32310b) throws IOException {
                            while (true) {
                                int iM131698H = c32310b.m131698H();
                                if (iM131698H == 0) {
                                    break;
                                }
                                if (iM131698H == 8) {
                                    setIndex(c32310b.m131722s());
                                } else if (iM131698H == 16) {
                                    setDuration(c32310b.m131722s());
                                } else if (!parseUnknownField(c32310b, iM131698H)) {
                                    break;
                                }
                            }
                            return this;
                        }

                        public Infos setDuration(int i11) {
                            this.hasDuration = true;
                            this.duration_ = i11;
                            return this;
                        }

                        public Infos setIndex(int i11) {
                            this.hasIndex = true;
                            this.index_ = i11;
                            return this;
                        }

                        public static Infos parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                            return (Infos) new Infos().mergeFrom(bArr);
                        }

                        @Override // cx.AbstractC32311c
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

                        @Override // cx.AbstractC32311c
                        public int getSerializedSize() {
                            int iM108324t;
                            if (hasIndex()) {
                                iM108324t = CodedOutputStreamMicro.m108324t(1, getIndex());
                            } else {
                                iM108324t = 0;
                            }
                            if (hasDuration()) {
                                iM108324t += CodedOutputStreamMicro.m108324t(2, getDuration());
                            }
                            this.cachedSize = iM108324t;
                            return iM108324t;
                        }

                        @Override // cx.AbstractC32311c
                        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                            if (hasIndex()) {
                                codedOutputStreamMicro.m108373r0(1, getIndex());
                            }
                            if (hasDuration()) {
                                codedOutputStreamMicro.m108373r0(2, getDuration());
                            }
                        }
                    }

                    public static DurationWholeday parseFrom(C32310b c32310b) throws IOException {
                        return new DurationWholeday().mergeFrom(c32310b);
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

                    @Override // cx.AbstractC32311c
                    public DurationWholeday mergeFrom(C32310b c32310b) throws IOException {
                        while (true) {
                            int iM131698H = c32310b.m131698H();
                            if (iM131698H == 0) {
                                break;
                            }
                            if (iM131698H == 8) {
                                setInterval(c32310b.m131722s());
                            } else if (iM131698H == 18) {
                                setTimestamp(c32310b.m131697G());
                            } else if (iM131698H == 26) {
                                Infos infos = new Infos();
                                c32310b.m131724u(infos);
                                addInfos(infos);
                            } else if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public DurationWholeday setInterval(int i11) {
                        this.hasInterval = true;
                        this.interval_ = i11;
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

                    @Override // cx.AbstractC32311c
                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public Infos getInfos(int i11) {
                        return this.infos_.get(i11);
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

                    public DurationWholeday setInfos(int i11, Infos infos) {
                        if (infos == null) {
                            return this;
                        }
                        this.infos_.set(i11, infos);
                        return this;
                    }

                    public final DurationWholeday clear() {
                        clearInfos();
                        clearInterval();
                        clearTimestamp();
                        this.cachedSize = -1;
                        return this;
                    }

                    @Override // cx.AbstractC32311c
                    public int getSerializedSize() {
                        int iM108328x;
                        if (hasInterval()) {
                            iM108328x = CodedOutputStreamMicro.m108324t(1, getInterval());
                        } else {
                            iM108328x = 0;
                        }
                        if (hasTimestamp()) {
                            iM108328x += CodedOutputStreamMicro.m108293J(2, getTimestamp());
                        }
                        Iterator<Infos> it = getInfosList().iterator();
                        while (it.hasNext()) {
                            iM108328x += CodedOutputStreamMicro.m108328x(3, it.next());
                        }
                        this.cachedSize = iM108328x;
                        return iM108328x;
                    }

                    @Override // cx.AbstractC32311c
                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasInterval()) {
                            codedOutputStreamMicro.m108373r0(1, getInterval());
                        }
                        if (hasTimestamp()) {
                            codedOutputStreamMicro.m108344N0(2, getTimestamp());
                        }
                        Iterator<Infos> it = getInfosList().iterator();
                        while (it.hasNext()) {
                            codedOutputStreamMicro.m108377v0(3, it.next());
                        }
                    }
                }

                public static final class Stepis extends AbstractC32311c {
                    public static final int N_FIELD_NUMBER = 1;
                    public static final int S_FIELD_NUMBER = 2;
                    private boolean hasN;
                    private boolean hasS;

                    /* renamed from: n_ */
                    private int f10174n_ = 0;

                    /* renamed from: s_ */
                    private int f10175s_ = 0;
                    private int cachedSize = -1;

                    public static Stepis parseFrom(C32310b c32310b) throws IOException {
                        return new Stepis().mergeFrom(c32310b);
                    }

                    public Stepis clearN() {
                        this.hasN = false;
                        this.f10174n_ = 0;
                        return this;
                    }

                    public Stepis clearS() {
                        this.hasS = false;
                        this.f10175s_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    @Override // cx.AbstractC32311c
                    public Stepis mergeFrom(C32310b c32310b) throws IOException {
                        while (true) {
                            int iM131698H = c32310b.m131698H();
                            if (iM131698H == 0) {
                                break;
                            }
                            if (iM131698H == 8) {
                                setN(c32310b.m131722s());
                            } else if (iM131698H == 16) {
                                setS(c32310b.m131722s());
                            } else if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public Stepis setN(int i11) {
                        this.hasN = true;
                        this.f10174n_ = i11;
                        return this;
                    }

                    public Stepis setS(int i11) {
                        this.hasS = true;
                        this.f10175s_ = i11;
                        return this;
                    }

                    public static Stepis parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (Stepis) new Stepis().mergeFrom(bArr);
                    }

                    @Override // cx.AbstractC32311c
                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getN() {
                        return this.f10174n_;
                    }

                    public int getS() {
                        return this.f10175s_;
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

                    @Override // cx.AbstractC32311c
                    public int getSerializedSize() {
                        int iM108324t;
                        if (hasN()) {
                            iM108324t = CodedOutputStreamMicro.m108324t(1, getN());
                        } else {
                            iM108324t = 0;
                        }
                        if (hasS()) {
                            iM108324t += CodedOutputStreamMicro.m108324t(2, getS());
                        }
                        this.cachedSize = iM108324t;
                        return iM108324t;
                    }

                    @Override // cx.AbstractC32311c
                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasN()) {
                            codedOutputStreamMicro.m108373r0(1, getN());
                        }
                        if (hasS()) {
                            codedOutputStreamMicro.m108373r0(2, getS());
                        }
                    }
                }

                public static Legs parseFrom(C32310b c32310b) throws IOException {
                    return new Legs().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public Legs mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setDistance(c32310b.m131722s());
                        } else if (iM131698H == 16) {
                            setDuration(c32310b.m131722s());
                        } else if (iM131698H == 26) {
                            Stepis stepis = new Stepis();
                            c32310b.m131724u(stepis);
                            addStepis(stepis);
                        } else if (iM131698H == 34) {
                            setMrsl(c32310b.m131697G());
                        } else if (iM131698H == 42) {
                            DurationInfo durationInfo = new DurationInfo();
                            c32310b.m131724u(durationInfo);
                            setDurationInfo(durationInfo);
                        } else if (iM131698H == 50) {
                            DurationWholeday durationWholeday = new DurationWholeday();
                            c32310b.m131724u(durationWholeday);
                            setDurationWholeday(durationWholeday);
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public Legs setDistance(int i11) {
                    this.hasDistance = true;
                    this.distance_ = i11;
                    return this;
                }

                public Legs setDuration(int i11) {
                    this.hasDuration = true;
                    this.duration_ = i11;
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

                @Override // cx.AbstractC32311c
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

                public Stepis getStepis(int i11) {
                    return this.stepis_.get(i11);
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

                public Legs setStepis(int i11, Stepis stepis) {
                    if (stepis == null) {
                        return this;
                    }
                    this.stepis_.set(i11, stepis);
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108328x;
                    if (hasDistance()) {
                        iM108328x = CodedOutputStreamMicro.m108324t(1, getDistance());
                    } else {
                        iM108328x = 0;
                    }
                    if (hasDuration()) {
                        iM108328x += CodedOutputStreamMicro.m108324t(2, getDuration());
                    }
                    Iterator<Stepis> it = getStepisList().iterator();
                    while (it.hasNext()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(3, it.next());
                    }
                    if (hasMrsl()) {
                        iM108328x += CodedOutputStreamMicro.m108293J(4, getMrsl());
                    }
                    if (hasDurationInfo()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(5, getDurationInfo());
                    }
                    if (hasDurationWholeday()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(6, getDurationWholeday());
                    }
                    this.cachedSize = iM108328x;
                    return iM108328x;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasDistance()) {
                        codedOutputStreamMicro.m108373r0(1, getDistance());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.m108373r0(2, getDuration());
                    }
                    Iterator<Stepis> it = getStepisList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.m108377v0(3, it.next());
                    }
                    if (hasMrsl()) {
                        codedOutputStreamMicro.m108344N0(4, getMrsl());
                    }
                    if (hasDurationInfo()) {
                        codedOutputStreamMicro.m108377v0(5, getDurationInfo());
                    }
                    if (hasDurationWholeday()) {
                        codedOutputStreamMicro.m108377v0(6, getDurationWholeday());
                    }
                }
            }

            public static final class NEPanelInfo extends AbstractC32311c {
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

                public static NEPanelInfo parseFrom(C32310b c32310b) throws IOException {
                    return new NEPanelInfo().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public NEPanelInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            setNeCopywriting(c32310b.m131697G());
                        } else if (iM131698H == 16) {
                            setNeJumpPageIndex(c32310b.m131722s());
                        } else if (iM131698H == 26) {
                            setNeJumpPageUrl(c32310b.m131697G());
                        } else if (iM131698H == 34) {
                            setSubCw(c32310b.m131697G());
                        } else if (iM131698H == 40) {
                            setPatternId(c32310b.m131722s());
                        } else if (iM131698H == 48) {
                            setTag(c32310b.m131722s());
                        } else if (iM131698H == 56) {
                            setIconType(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public NEPanelInfo setIconType(int i11) {
                    this.hasIconType = true;
                    this.iconType_ = i11;
                    return this;
                }

                public NEPanelInfo setNeCopywriting(String str) {
                    this.hasNeCopywriting = true;
                    this.neCopywriting_ = str;
                    return this;
                }

                public NEPanelInfo setNeJumpPageIndex(int i11) {
                    this.hasNeJumpPageIndex = true;
                    this.neJumpPageIndex_ = i11;
                    return this;
                }

                public NEPanelInfo setNeJumpPageUrl(String str) {
                    this.hasNeJumpPageUrl = true;
                    this.neJumpPageUrl_ = str;
                    return this;
                }

                public NEPanelInfo setPatternId(int i11) {
                    this.hasPatternId = true;
                    this.patternId_ = i11;
                    return this;
                }

                public NEPanelInfo setSubCw(String str) {
                    this.hasSubCw = true;
                    this.subCw_ = str;
                    return this;
                }

                public NEPanelInfo setTag(int i11) {
                    this.hasTag = true;
                    this.tag_ = i11;
                    return this;
                }

                public static NEPanelInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (NEPanelInfo) new NEPanelInfo().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasNeCopywriting()) {
                        iM108324t = CodedOutputStreamMicro.m108293J(1, getNeCopywriting());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasNeJumpPageIndex()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(2, getNeJumpPageIndex());
                    }
                    if (hasNeJumpPageUrl()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(3, getNeJumpPageUrl());
                    }
                    if (hasSubCw()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(4, getSubCw());
                    }
                    if (hasPatternId()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(5, getPatternId());
                    }
                    if (hasTag()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(6, getTag());
                    }
                    if (hasIconType()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(7, getIconType());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasNeCopywriting()) {
                        codedOutputStreamMicro.m108344N0(1, getNeCopywriting());
                    }
                    if (hasNeJumpPageIndex()) {
                        codedOutputStreamMicro.m108373r0(2, getNeJumpPageIndex());
                    }
                    if (hasNeJumpPageUrl()) {
                        codedOutputStreamMicro.m108344N0(3, getNeJumpPageUrl());
                    }
                    if (hasSubCw()) {
                        codedOutputStreamMicro.m108344N0(4, getSubCw());
                    }
                    if (hasPatternId()) {
                        codedOutputStreamMicro.m108373r0(5, getPatternId());
                    }
                    if (hasTag()) {
                        codedOutputStreamMicro.m108373r0(6, getTag());
                    }
                    if (hasIconType()) {
                        codedOutputStreamMicro.m108373r0(7, getIconType());
                    }
                }
            }

            public static final class NETransRouteLabel extends AbstractC32311c {
                public static final int ICON_TYPE_FIELD_NUMBER = 1;
                private boolean hasIconType;
                private int iconType_ = 0;
                private int cachedSize = -1;

                public static NETransRouteLabel parseFrom(C32310b c32310b) throws IOException {
                    return new NETransRouteLabel().mergeFrom(c32310b);
                }

                public NETransRouteLabel clearIconType() {
                    this.hasIconType = false;
                    this.iconType_ = 0;
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                @Override // cx.AbstractC32311c
                public NETransRouteLabel mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setIconType(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public NETransRouteLabel setIconType(int i11) {
                    this.hasIconType = true;
                    this.iconType_ = i11;
                    return this;
                }

                public static NETransRouteLabel parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (NETransRouteLabel) new NETransRouteLabel().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasIconType()) {
                        iM108324t = CodedOutputStreamMicro.m108324t(1, getIconType());
                    } else {
                        iM108324t = 0;
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasIconType()) {
                        codedOutputStreamMicro.m108373r0(1, getIconType());
                    }
                }
            }

            public static final class RouteEvent extends AbstractC32311c {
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

                public static RouteEvent parseFrom(C32310b c32310b) throws IOException {
                    return new RouteEvent().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public RouteEvent mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setEventType(c32310b.m131722s());
                        } else if (iM131698H == 16) {
                            setEventId(c32310b.m131723t());
                        } else if (iM131698H == 26) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setPos(point);
                        } else if (iM131698H == 32) {
                            setWeight(c32310b.m131722s());
                        } else if (iM131698H == 40) {
                            setPatternId(c32310b.m131722s());
                        } else if (iM131698H == 50) {
                            setContent(c32310b.m131697G());
                        } else if (iM131698H == 56) {
                            setRoomId(c32310b.m131723t());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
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

                public RouteEvent setEventId(long j11) {
                    this.hasEventId = true;
                    this.eventId_ = j11;
                    return this;
                }

                public RouteEvent setEventType(int i11) {
                    this.hasEventType = true;
                    this.eventType_ = i11;
                    return this;
                }

                public RouteEvent setPatternId(int i11) {
                    this.hasPatternId = true;
                    this.patternId_ = i11;
                    return this;
                }

                public RouteEvent setRoomId(long j11) {
                    this.hasRoomId = true;
                    this.roomId_ = j11;
                    return this;
                }

                public RouteEvent setWeight(int i11) {
                    this.hasWeight = true;
                    this.weight_ = i11;
                    return this;
                }

                public static RouteEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (RouteEvent) new RouteEvent().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108326v;
                    if (hasEventType()) {
                        iM108326v = CodedOutputStreamMicro.m108324t(1, getEventType());
                    } else {
                        iM108326v = 0;
                    }
                    if (hasEventId()) {
                        iM108326v += CodedOutputStreamMicro.m108326v(2, getEventId());
                    }
                    if (hasPos()) {
                        iM108326v += CodedOutputStreamMicro.m108328x(3, getPos());
                    }
                    if (hasWeight()) {
                        iM108326v += CodedOutputStreamMicro.m108324t(4, getWeight());
                    }
                    if (hasPatternId()) {
                        iM108326v += CodedOutputStreamMicro.m108324t(5, getPatternId());
                    }
                    if (hasContent()) {
                        iM108326v += CodedOutputStreamMicro.m108293J(6, getContent());
                    }
                    if (hasRoomId()) {
                        iM108326v += CodedOutputStreamMicro.m108326v(7, getRoomId());
                    }
                    this.cachedSize = iM108326v;
                    return iM108326v;
                }

                public final boolean isInitialized() {
                    if (hasPos() && !getPos().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasEventType()) {
                        codedOutputStreamMicro.m108373r0(1, getEventType());
                    }
                    if (hasEventId()) {
                        codedOutputStreamMicro.m108375t0(2, getEventId());
                    }
                    if (hasPos()) {
                        codedOutputStreamMicro.m108377v0(3, getPos());
                    }
                    if (hasWeight()) {
                        codedOutputStreamMicro.m108373r0(4, getWeight());
                    }
                    if (hasPatternId()) {
                        codedOutputStreamMicro.m108373r0(5, getPatternId());
                    }
                    if (hasContent()) {
                        codedOutputStreamMicro.m108344N0(6, getContent());
                    }
                    if (hasRoomId()) {
                        codedOutputStreamMicro.m108375t0(7, getRoomId());
                    }
                }
            }

            public static final class RouteLabelInfo extends AbstractC32311c {
                public static final int LABELS_FIELD_NUMBER = 1;
                private List<DynamicLabel> labels_ = Collections.EMPTY_LIST;
                private int cachedSize = -1;

                public static final class DynamicLabel extends AbstractC32311c {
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

                    public static DynamicLabel parseFrom(C32310b c32310b) throws IOException {
                        return new DynamicLabel().mergeFrom(c32310b);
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

                    @Override // cx.AbstractC32311c
                    public DynamicLabel mergeFrom(C32310b c32310b) throws IOException {
                        while (true) {
                            int iM131698H = c32310b.m131698H();
                            if (iM131698H == 0) {
                                break;
                            }
                            if (iM131698H == 8) {
                                setRouteNo(c32310b.m131722s());
                            } else if (iM131698H == 16) {
                                setLabelType(c32310b.m131722s());
                            } else if (iM131698H == 26) {
                                setContent(c32310b.m131697G());
                            } else if (iM131698H == 34) {
                                Point point = new Point();
                                c32310b.m131724u(point);
                                setPos(point);
                            } else if (!parseUnknownField(c32310b, iM131698H)) {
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

                    public DynamicLabel setLabelType(int i11) {
                        this.hasLabelType = true;
                        this.labelType_ = i11;
                        return this;
                    }

                    public DynamicLabel setRouteNo(int i11) {
                        this.hasRouteNo = true;
                        this.routeNo_ = i11;
                        return this;
                    }

                    public static DynamicLabel parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (DynamicLabel) new DynamicLabel().mergeFrom(bArr);
                    }

                    @Override // cx.AbstractC32311c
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

                    @Override // cx.AbstractC32311c
                    public int getSerializedSize() {
                        int iM108328x;
                        if (hasRouteNo()) {
                            iM108328x = CodedOutputStreamMicro.m108324t(1, getRouteNo());
                        } else {
                            iM108328x = 0;
                        }
                        if (hasLabelType()) {
                            iM108328x += CodedOutputStreamMicro.m108324t(2, getLabelType());
                        }
                        if (hasContent()) {
                            iM108328x += CodedOutputStreamMicro.m108293J(3, getContent());
                        }
                        if (hasPos()) {
                            iM108328x += CodedOutputStreamMicro.m108328x(4, getPos());
                        }
                        this.cachedSize = iM108328x;
                        return iM108328x;
                    }

                    public final boolean isInitialized() {
                        if (hasPos() && !getPos().isInitialized()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // cx.AbstractC32311c
                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasRouteNo()) {
                            codedOutputStreamMicro.m108373r0(1, getRouteNo());
                        }
                        if (hasLabelType()) {
                            codedOutputStreamMicro.m108373r0(2, getLabelType());
                        }
                        if (hasContent()) {
                            codedOutputStreamMicro.m108344N0(3, getContent());
                        }
                        if (hasPos()) {
                            codedOutputStreamMicro.m108377v0(4, getPos());
                        }
                    }
                }

                public static RouteLabelInfo parseFrom(C32310b c32310b) throws IOException {
                    return new RouteLabelInfo().mergeFrom(c32310b);
                }

                @Override // cx.AbstractC32311c
                public RouteLabelInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            DynamicLabel dynamicLabel = new DynamicLabel();
                            c32310b.m131724u(dynamicLabel);
                            addLabels(dynamicLabel);
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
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

                @Override // cx.AbstractC32311c
                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public DynamicLabel getLabels(int i11) {
                    return this.labels_.get(i11);
                }

                public int getLabelsCount() {
                    return this.labels_.size();
                }

                public List<DynamicLabel> getLabelsList() {
                    return this.labels_;
                }

                public RouteLabelInfo setLabels(int i11, DynamicLabel dynamicLabel) {
                    if (dynamicLabel == null) {
                        return this;
                    }
                    this.labels_.set(i11, dynamicLabel);
                    return this;
                }

                public final RouteLabelInfo clear() {
                    clearLabels();
                    this.cachedSize = -1;
                    return this;
                }

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    Iterator<DynamicLabel> it = getLabelsList().iterator();
                    int iM108328x = 0;
                    while (it.hasNext()) {
                        iM108328x += CodedOutputStreamMicro.m108328x(1, it.next());
                    }
                    this.cachedSize = iM108328x;
                    return iM108328x;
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

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    Iterator<DynamicLabel> it = getLabelsList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.m108377v0(1, it.next());
                    }
                }
            }

            public static final class RouteLabelUnit extends AbstractC32311c {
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

                public static RouteLabelUnit parseFrom(C32310b c32310b) throws IOException {
                    return new RouteLabelUnit().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public RouteLabelUnit mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            setLabelName(c32310b.m131697G());
                        } else if (iM131698H == 18) {
                            setLabelDesc(c32310b.m131697G());
                        } else if (iM131698H == 24) {
                            setLabelFlag(c32310b.m131714k());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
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

                public RouteLabelUnit setLabelFlag(boolean z11) {
                    this.hasLabelFlag = true;
                    this.labelFlag_ = z11;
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

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108306b;
                    if (hasLabelName()) {
                        iM108306b = CodedOutputStreamMicro.m108293J(1, getLabelName());
                    } else {
                        iM108306b = 0;
                    }
                    if (hasLabelDesc()) {
                        iM108306b += CodedOutputStreamMicro.m108293J(2, getLabelDesc());
                    }
                    if (hasLabelFlag()) {
                        iM108306b += CodedOutputStreamMicro.m108306b(3, getLabelFlag());
                    }
                    this.cachedSize = iM108306b;
                    return iM108306b;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasLabelName()) {
                        codedOutputStreamMicro.m108344N0(1, getLabelName());
                    }
                    if (hasLabelDesc()) {
                        codedOutputStreamMicro.m108344N0(2, getLabelDesc());
                    }
                    if (hasLabelFlag()) {
                        codedOutputStreamMicro.m108354Z(3, getLabelFlag());
                    }
                }
            }

            public static final class WholeCondition extends AbstractC32311c {
                public static final int LENGTH_FIELD_NUMBER = 2;
                public static final int TYPE_FIELD_NUMBER = 1;
                private boolean hasLength;
                private boolean hasType;
                private int type_ = 0;
                private int length_ = 0;
                private int cachedSize = -1;

                public static WholeCondition parseFrom(C32310b c32310b) throws IOException {
                    return new WholeCondition().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public WholeCondition mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setType(c32310b.m131722s());
                        } else if (iM131698H == 16) {
                            setLength(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public WholeCondition setLength(int i11) {
                    this.hasLength = true;
                    this.length_ = i11;
                    return this;
                }

                public WholeCondition setType(int i11) {
                    this.hasType = true;
                    this.type_ = i11;
                    return this;
                }

                public static WholeCondition parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (WholeCondition) new WholeCondition().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasType()) {
                        iM108324t = CodedOutputStreamMicro.m108324t(1, getType());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasLength()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(2, getLength());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasType()) {
                        codedOutputStreamMicro.m108373r0(1, getType());
                    }
                    if (hasLength()) {
                        codedOutputStreamMicro.m108373r0(2, getLength());
                    }
                }
            }

            public static Routes parseFrom(C32310b c32310b) throws IOException {
                return new Routes().mergeFrom(c32310b);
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

            @Override // cx.AbstractC32311c
            public Routes mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    switch (iM131698H) {
                        case 0:
                            break;
                        case 10:
                            setDesc(c32310b.m131697G());
                            break;
                        case 18:
                            setMrsl(c32310b.m131697G());
                            break;
                        case 26:
                            Legs legs = new Legs();
                            c32310b.m131724u(legs);
                            addLegs(legs);
                            break;
                        case 32:
                            setTrafficCondition(c32310b.m131722s());
                            break;
                        case 42:
                            setMainRoads(c32310b.m131697G());
                            break;
                        case 48:
                            setToll(c32310b.m131722s());
                            break;
                        case 56:
                            setLightNum(c32310b.m131722s());
                            break;
                        case 66:
                            setWaitingTime(c32310b.m131697G());
                            break;
                        case 72:
                            setCongestionLength(c32310b.m131722s());
                            break;
                        case 82:
                            setTab(c32310b.m131697G());
                            break;
                        case 90:
                            WholeCondition wholeCondition = new WholeCondition();
                            c32310b.m131724u(wholeCondition);
                            setWholeCondition(wholeCondition);
                            break;
                        case 98:
                            CarPreferInfoArray carPreferInfoArray = new CarPreferInfoArray();
                            c32310b.m131724u(carPreferInfoArray);
                            setCarPreferArray(carPreferInfoArray);
                            break;
                        case 106:
                            setRouteLabelName(c32310b.m131697G());
                            break;
                        case 114:
                            setRouteLabelTips(c32310b.m131697G());
                            break;
                        case 122:
                            setUgcTips(c32310b.m131697G());
                            break;
                        case 130:
                            setRouteDesc(c32310b.m131697G());
                            break;
                        case 138:
                            setRouteMd5(c32310b.m131697G());
                            break;
                        case 146:
                            addHitCarRules(c32310b.m131697G());
                            break;
                        case InterfaceC32369r.f125147H0 /* 154 */:
                            setTaxPrice(c32310b.m131697G());
                            break;
                        case 160:
                            setIsRpBypart(c32310b.m131722s());
                            break;
                        case InterfaceC32369r.f125177W0 /* 170 */:
                            setRouteUniqId(c32310b.m131697G());
                            break;
                        case InterfaceC32369r.f125192c1 /* 176 */:
                            setIsCollected(c32310b.m131722s());
                            break;
                        case 186:
                            DescribeInfo describeInfo = new DescribeInfo();
                            c32310b.m131724u(describeInfo);
                            setDescInfo(describeInfo);
                            break;
                        case 192:
                            setOilToll(c32310b.m131722s());
                            break;
                        case 202:
                            NEPanelInfo nEPanelInfo = new NEPanelInfo();
                            c32310b.m131724u(nEPanelInfo);
                            addNePanelInfo(nEPanelInfo);
                            break;
                        case 210:
                            RouteLabelInfo routeLabelInfo = new RouteLabelInfo();
                            c32310b.m131724u(routeLabelInfo);
                            setRouteLabel(routeLabelInfo);
                            break;
                        case 218:
                            RouteEvent routeEvent = new RouteEvent();
                            c32310b.m131724u(routeEvent);
                            addRouteEvent(routeEvent);
                            break;
                        case REF_AR_DO._TAG /* 226 */:
                            CameraInfo cameraInfo = new CameraInfo();
                            c32310b.m131724u(cameraInfo);
                            addCameraInfo(cameraInfo);
                            break;
                        case 234:
                            DstStreetView dstStreetView = new DstStreetView();
                            c32310b.m131724u(dstStreetView);
                            setStreetView(dstStreetView);
                            break;
                        case OneKeyOperationActivity.f53343q /* 242 */:
                            NEPanelInfo nEPanelInfo2 = new NEPanelInfo();
                            c32310b.m131724u(nEPanelInfo2);
                            addNeListPagePanel(nEPanelInfo2);
                            break;
                        case 250:
                            setRouteLabelDesc(c32310b.m131697G());
                            break;
                        case 258:
                            NETransRouteLabel nETransRouteLabel = new NETransRouteLabel();
                            c32310b.m131724u(nETransRouteLabel);
                            setNeRouteLabel(nETransRouteLabel);
                            break;
                        case 266:
                            RouteLabelUnit routeLabelUnit = new RouteLabelUnit();
                            c32310b.m131724u(routeLabelUnit);
                            addTransRouteTagInfo(routeLabelUnit);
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

            public Routes setCongestionLength(int i11) {
                this.hasCongestionLength = true;
                this.congestionLength_ = i11;
                return this;
            }

            public Routes setDesc(String str) {
                this.hasDesc = true;
                this.desc_ = str;
                return this;
            }

            public Routes setIsCollected(int i11) {
                this.hasIsCollected = true;
                this.isCollected_ = i11;
                return this;
            }

            public Routes setIsRpBypart(int i11) {
                this.hasIsRpBypart = true;
                this.isRpBypart_ = i11;
                return this;
            }

            public Routes setLightNum(int i11) {
                this.hasLightNum = true;
                this.lightNum_ = i11;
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

            public Routes setOilToll(int i11) {
                this.hasOilToll = true;
                this.oilToll_ = i11;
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

            public Routes setToll(int i11) {
                this.hasToll = true;
                this.toll_ = i11;
                return this;
            }

            public Routes setTrafficCondition(int i11) {
                this.hasTrafficCondition = true;
                this.trafficCondition_ = i11;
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

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public CameraInfo getCameraInfo(int i11) {
                return this.cameraInfo_.get(i11);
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

            public String getHitCarRules(int i11) {
                return this.hitCarRules_.get(i11);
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

            public Legs getLegs(int i11) {
                return this.legs_.get(i11);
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

            public NEPanelInfo getNeListPagePanel(int i11) {
                return this.neListPagePanel_.get(i11);
            }

            public int getNeListPagePanelCount() {
                return this.neListPagePanel_.size();
            }

            public List<NEPanelInfo> getNeListPagePanelList() {
                return this.neListPagePanel_;
            }

            public NEPanelInfo getNePanelInfo(int i11) {
                return this.nePanelInfo_.get(i11);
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

            public RouteEvent getRouteEvent(int i11) {
                return this.routeEvent_.get(i11);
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

            public RouteLabelUnit getTransRouteTagInfo(int i11) {
                return this.transRouteTagInfo_.get(i11);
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

            public Routes setCameraInfo(int i11, CameraInfo cameraInfo) {
                if (cameraInfo == null) {
                    return this;
                }
                this.cameraInfo_.set(i11, cameraInfo);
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

            public Routes setLegs(int i11, Legs legs) {
                if (legs == null) {
                    return this;
                }
                this.legs_.set(i11, legs);
                return this;
            }

            public Routes setNeListPagePanel(int i11, NEPanelInfo nEPanelInfo) {
                if (nEPanelInfo == null) {
                    return this;
                }
                this.neListPagePanel_.set(i11, nEPanelInfo);
                return this;
            }

            public Routes setNePanelInfo(int i11, NEPanelInfo nEPanelInfo) {
                if (nEPanelInfo == null) {
                    return this;
                }
                this.nePanelInfo_.set(i11, nEPanelInfo);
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

            public Routes setRouteEvent(int i11, RouteEvent routeEvent) {
                if (routeEvent == null) {
                    return this;
                }
                this.routeEvent_.set(i11, routeEvent);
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

            public Routes setTransRouteTagInfo(int i11, RouteLabelUnit routeLabelUnit) {
                if (routeLabelUnit == null) {
                    return this;
                }
                this.transRouteTagInfo_.set(i11, routeLabelUnit);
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                int iM108294K = 0;
                if (hasDesc()) {
                    iM108293J = CodedOutputStreamMicro.m108293J(1, getDesc());
                } else {
                    iM108293J = 0;
                }
                if (hasMrsl()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getMrsl());
                }
                Iterator<Legs> it = getLegsList().iterator();
                while (it.hasNext()) {
                    iM108293J += CodedOutputStreamMicro.m108328x(3, it.next());
                }
                if (hasTrafficCondition()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(4, getTrafficCondition());
                }
                if (hasMainRoads()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(5, getMainRoads());
                }
                if (hasToll()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(6, getToll());
                }
                if (hasLightNum()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(7, getLightNum());
                }
                if (hasWaitingTime()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(8, getWaitingTime());
                }
                if (hasCongestionLength()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(9, getCongestionLength());
                }
                if (hasTab()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(10, getTab());
                }
                if (hasWholeCondition()) {
                    iM108293J += CodedOutputStreamMicro.m108328x(11, getWholeCondition());
                }
                if (hasCarPreferArray()) {
                    iM108293J += CodedOutputStreamMicro.m108328x(12, getCarPreferArray());
                }
                if (hasRouteLabelName()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(13, getRouteLabelName());
                }
                if (hasRouteLabelTips()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(14, getRouteLabelTips());
                }
                if (hasUgcTips()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(15, getUgcTips());
                }
                if (hasRouteDesc()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(16, getRouteDesc());
                }
                if (hasRouteMd5()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(17, getRouteMd5());
                }
                Iterator<String> it2 = getHitCarRulesList().iterator();
                while (it2.hasNext()) {
                    iM108294K += CodedOutputStreamMicro.m108294K(it2.next());
                }
                int size = iM108293J + iM108294K + (getHitCarRulesList().size() * 2);
                if (hasTaxPrice()) {
                    size += CodedOutputStreamMicro.m108293J(19, getTaxPrice());
                }
                if (hasIsRpBypart()) {
                    size += CodedOutputStreamMicro.m108324t(20, getIsRpBypart());
                }
                if (hasRouteUniqId()) {
                    size += CodedOutputStreamMicro.m108293J(21, getRouteUniqId());
                }
                if (hasIsCollected()) {
                    size += CodedOutputStreamMicro.m108324t(22, getIsCollected());
                }
                if (hasDescInfo()) {
                    size += CodedOutputStreamMicro.m108328x(23, getDescInfo());
                }
                if (hasOilToll()) {
                    size += CodedOutputStreamMicro.m108324t(24, getOilToll());
                }
                Iterator<NEPanelInfo> it3 = getNePanelInfoList().iterator();
                while (it3.hasNext()) {
                    size += CodedOutputStreamMicro.m108328x(25, it3.next());
                }
                if (hasRouteLabel()) {
                    size += CodedOutputStreamMicro.m108328x(26, getRouteLabel());
                }
                Iterator<RouteEvent> it4 = getRouteEventList().iterator();
                while (it4.hasNext()) {
                    size += CodedOutputStreamMicro.m108328x(27, it4.next());
                }
                Iterator<CameraInfo> it5 = getCameraInfoList().iterator();
                while (it5.hasNext()) {
                    size += CodedOutputStreamMicro.m108328x(28, it5.next());
                }
                if (hasStreetView()) {
                    size += CodedOutputStreamMicro.m108328x(29, getStreetView());
                }
                Iterator<NEPanelInfo> it6 = getNeListPagePanelList().iterator();
                while (it6.hasNext()) {
                    size += CodedOutputStreamMicro.m108328x(30, it6.next());
                }
                if (hasRouteLabelDesc()) {
                    size += CodedOutputStreamMicro.m108293J(31, getRouteLabelDesc());
                }
                if (hasNeRouteLabel()) {
                    size += CodedOutputStreamMicro.m108328x(32, getNeRouteLabel());
                }
                Iterator<RouteLabelUnit> it7 = getTransRouteTagInfoList().iterator();
                while (it7.hasNext()) {
                    size += CodedOutputStreamMicro.m108328x(33, it7.next());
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

            public Routes setHitCarRules(int i11, String str) {
                str.getClass();
                this.hitCarRules_.set(i11, str);
                return this;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDesc()) {
                    codedOutputStreamMicro.m108344N0(1, getDesc());
                }
                if (hasMrsl()) {
                    codedOutputStreamMicro.m108344N0(2, getMrsl());
                }
                Iterator<Legs> it = getLegsList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108377v0(3, it.next());
                }
                if (hasTrafficCondition()) {
                    codedOutputStreamMicro.m108373r0(4, getTrafficCondition());
                }
                if (hasMainRoads()) {
                    codedOutputStreamMicro.m108344N0(5, getMainRoads());
                }
                if (hasToll()) {
                    codedOutputStreamMicro.m108373r0(6, getToll());
                }
                if (hasLightNum()) {
                    codedOutputStreamMicro.m108373r0(7, getLightNum());
                }
                if (hasWaitingTime()) {
                    codedOutputStreamMicro.m108344N0(8, getWaitingTime());
                }
                if (hasCongestionLength()) {
                    codedOutputStreamMicro.m108373r0(9, getCongestionLength());
                }
                if (hasTab()) {
                    codedOutputStreamMicro.m108344N0(10, getTab());
                }
                if (hasWholeCondition()) {
                    codedOutputStreamMicro.m108377v0(11, getWholeCondition());
                }
                if (hasCarPreferArray()) {
                    codedOutputStreamMicro.m108377v0(12, getCarPreferArray());
                }
                if (hasRouteLabelName()) {
                    codedOutputStreamMicro.m108344N0(13, getRouteLabelName());
                }
                if (hasRouteLabelTips()) {
                    codedOutputStreamMicro.m108344N0(14, getRouteLabelTips());
                }
                if (hasUgcTips()) {
                    codedOutputStreamMicro.m108344N0(15, getUgcTips());
                }
                if (hasRouteDesc()) {
                    codedOutputStreamMicro.m108344N0(16, getRouteDesc());
                }
                if (hasRouteMd5()) {
                    codedOutputStreamMicro.m108344N0(17, getRouteMd5());
                }
                Iterator<String> it2 = getHitCarRulesList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.m108344N0(18, it2.next());
                }
                if (hasTaxPrice()) {
                    codedOutputStreamMicro.m108344N0(19, getTaxPrice());
                }
                if (hasIsRpBypart()) {
                    codedOutputStreamMicro.m108373r0(20, getIsRpBypart());
                }
                if (hasRouteUniqId()) {
                    codedOutputStreamMicro.m108344N0(21, getRouteUniqId());
                }
                if (hasIsCollected()) {
                    codedOutputStreamMicro.m108373r0(22, getIsCollected());
                }
                if (hasDescInfo()) {
                    codedOutputStreamMicro.m108377v0(23, getDescInfo());
                }
                if (hasOilToll()) {
                    codedOutputStreamMicro.m108373r0(24, getOilToll());
                }
                Iterator<NEPanelInfo> it3 = getNePanelInfoList().iterator();
                while (it3.hasNext()) {
                    codedOutputStreamMicro.m108377v0(25, it3.next());
                }
                if (hasRouteLabel()) {
                    codedOutputStreamMicro.m108377v0(26, getRouteLabel());
                }
                Iterator<RouteEvent> it4 = getRouteEventList().iterator();
                while (it4.hasNext()) {
                    codedOutputStreamMicro.m108377v0(27, it4.next());
                }
                Iterator<CameraInfo> it5 = getCameraInfoList().iterator();
                while (it5.hasNext()) {
                    codedOutputStreamMicro.m108377v0(28, it5.next());
                }
                if (hasStreetView()) {
                    codedOutputStreamMicro.m108377v0(29, getStreetView());
                }
                Iterator<NEPanelInfo> it6 = getNeListPagePanelList().iterator();
                while (it6.hasNext()) {
                    codedOutputStreamMicro.m108377v0(30, it6.next());
                }
                if (hasRouteLabelDesc()) {
                    codedOutputStreamMicro.m108344N0(31, getRouteLabelDesc());
                }
                if (hasNeRouteLabel()) {
                    codedOutputStreamMicro.m108377v0(32, getNeRouteLabel());
                }
                Iterator<RouteLabelUnit> it7 = getTransRouteTagInfoList().iterator();
                while (it7.hasNext()) {
                    codedOutputStreamMicro.m108377v0(33, it7.next());
                }
            }
        }

        public static final class Steps extends AbstractC32311c {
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

            public static final class Steprcs extends AbstractC32311c {
                public static final int END_FIELD_NUMBER = 1;
                public static final int STATUS_FIELD_NUMBER = 2;
                private boolean hasEnd;
                private boolean hasStatus;
                private int end_ = 0;
                private int status_ = 0;
                private int cachedSize = -1;

                public static Steprcs parseFrom(C32310b c32310b) throws IOException {
                    return new Steprcs().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public Steprcs mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setEnd(c32310b.m131722s());
                        } else if (iM131698H == 16) {
                            setStatus(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public Steprcs setEnd(int i11) {
                    this.hasEnd = true;
                    this.end_ = i11;
                    return this;
                }

                public Steprcs setStatus(int i11) {
                    this.hasStatus = true;
                    this.status_ = i11;
                    return this;
                }

                public static Steprcs parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Steprcs) new Steprcs().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasEnd()) {
                        iM108324t = CodedOutputStreamMicro.m108324t(1, getEnd());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasStatus()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(2, getStatus());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasEnd()) {
                        codedOutputStreamMicro.m108373r0(1, getEnd());
                    }
                    if (hasStatus()) {
                        codedOutputStreamMicro.m108373r0(2, getStatus());
                    }
                }
            }

            public static Steps parseFrom(C32310b c32310b) throws IOException {
                return new Steps().mergeFrom(c32310b);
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

            @Override // cx.AbstractC32311c
            public Steps mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    switch (iM131698H) {
                        case 0:
                            break;
                        case 8:
                            setDirection(c32310b.m131722s());
                            break;
                        case 16:
                            setDistance(c32310b.m131722s());
                            break;
                        case 26:
                            setInstructions(c32310b.m131697G());
                            break;
                        case 34:
                            setPath(c32310b.m131697G());
                            break;
                        case 40:
                            setTurn(c32310b.m131722s());
                            break;
                        case 50:
                            setStartInstructions(c32310b.m131697G());
                            break;
                        case 58:
                            setEndInstructions(c32310b.m131697G());
                            break;
                        case 64:
                            addSpath(c32310b.m131695E());
                            break;
                        case 74:
                            setUsroadname(c32310b.m131697G());
                            break;
                        case 80:
                            setLevel(c32310b.m131722s());
                            break;
                        case 90:
                            Steprcs steprcs = new Steprcs();
                            c32310b.m131724u(steprcs);
                            addSteprcs(steprcs);
                            break;
                        case 96:
                            setRoadType(c32310b.m131722s());
                            break;
                        case 104:
                            setIsUnknownRoad(c32310b.m131722s());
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

            public Steps setDirection(int i11) {
                this.hasDirection = true;
                this.direction_ = i11;
                return this;
            }

            public Steps setDistance(int i11) {
                this.hasDistance = true;
                this.distance_ = i11;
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

            public Steps setIsUnknownRoad(int i11) {
                this.hasIsUnknownRoad = true;
                this.isUnknownRoad_ = i11;
                return this;
            }

            public Steps setLevel(int i11) {
                this.hasLevel = true;
                this.level_ = i11;
                return this;
            }

            public Steps setPath(String str) {
                this.hasPath = true;
                this.path_ = str;
                return this;
            }

            public Steps setRoadType(int i11) {
                this.hasRoadType = true;
                this.roadType_ = i11;
                return this;
            }

            public Steps setStartInstructions(String str) {
                this.hasStartInstructions = true;
                this.startInstructions_ = str;
                return this;
            }

            public Steps setTurn(int i11) {
                this.hasTurn = true;
                this.turn_ = i11;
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

            public Steps addSpath(int i11) {
                if (this.spath_.isEmpty()) {
                    this.spath_ = new ArrayList();
                }
                this.spath_.add(Integer.valueOf(i11));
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

            @Override // cx.AbstractC32311c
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

            public int getSpath(int i11) {
                return this.spath_.get(i11).intValue();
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

            public Steprcs getSteprcs(int i11) {
                return this.steprcs_.get(i11);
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

            public Steps setSpath(int i11, int i12) {
                this.spath_.set(i11, Integer.valueOf(i12));
                return this;
            }

            public Steps setSteprcs(int i11, Steprcs steprcs) {
                if (steprcs == null) {
                    return this;
                }
                this.steprcs_.set(i11, steprcs);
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                int iM108290G = 0;
                if (hasDirection()) {
                    iM108293J = CodedOutputStreamMicro.m108324t(1, getDirection());
                } else {
                    iM108293J = 0;
                }
                if (hasDistance()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(2, getDistance());
                }
                if (hasInstructions()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(3, getInstructions());
                }
                if (hasPath()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(4, getPath());
                }
                if (hasTurn()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(5, getTurn());
                }
                if (hasStartInstructions()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(6, getStartInstructions());
                }
                if (hasEndInstructions()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(7, getEndInstructions());
                }
                Iterator<Integer> it = getSpathList().iterator();
                while (it.hasNext()) {
                    iM108290G += CodedOutputStreamMicro.m108290G(it.next().intValue());
                }
                int size = iM108293J + iM108290G + getSpathList().size();
                if (hasUsroadname()) {
                    size += CodedOutputStreamMicro.m108293J(9, getUsroadname());
                }
                if (hasLevel()) {
                    size += CodedOutputStreamMicro.m108324t(10, getLevel());
                }
                Iterator<Steprcs> it2 = getSteprcsList().iterator();
                while (it2.hasNext()) {
                    size += CodedOutputStreamMicro.m108328x(11, it2.next());
                }
                if (hasRoadType()) {
                    size += CodedOutputStreamMicro.m108324t(12, getRoadType());
                }
                if (hasIsUnknownRoad()) {
                    size += CodedOutputStreamMicro.m108324t(13, getIsUnknownRoad());
                }
                this.cachedSize = size;
                return size;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDirection()) {
                    codedOutputStreamMicro.m108373r0(1, getDirection());
                }
                if (hasDistance()) {
                    codedOutputStreamMicro.m108373r0(2, getDistance());
                }
                if (hasInstructions()) {
                    codedOutputStreamMicro.m108344N0(3, getInstructions());
                }
                if (hasPath()) {
                    codedOutputStreamMicro.m108344N0(4, getPath());
                }
                if (hasTurn()) {
                    codedOutputStreamMicro.m108373r0(5, getTurn());
                }
                if (hasStartInstructions()) {
                    codedOutputStreamMicro.m108344N0(6, getStartInstructions());
                }
                if (hasEndInstructions()) {
                    codedOutputStreamMicro.m108344N0(7, getEndInstructions());
                }
                Iterator<Integer> it = getSpathList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108340J0(8, it.next().intValue());
                }
                if (hasUsroadname()) {
                    codedOutputStreamMicro.m108344N0(9, getUsroadname());
                }
                if (hasLevel()) {
                    codedOutputStreamMicro.m108373r0(10, getLevel());
                }
                Iterator<Steprcs> it2 = getSteprcsList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.m108377v0(11, it2.next());
                }
                if (hasRoadType()) {
                    codedOutputStreamMicro.m108373r0(12, getRoadType());
                }
                if (hasIsUnknownRoad()) {
                    codedOutputStreamMicro.m108373r0(13, getIsUnknownRoad());
                }
            }
        }

        public static final class Stepts extends AbstractC32311c {
            public static final int END_FIELD_NUMBER = 1;
            public static final int STATUS_FIELD_NUMBER = 2;
            private int cachedSize;
            private List<Integer> end_;
            private List<Integer> status_;

            public static Stepts parseFrom(C32310b c32310b) throws IOException {
                return new Stepts().mergeFrom(c32310b);
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public Stepts mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 8) {
                        addEnd(c32310b.m131722s());
                    } else if (iM131698H == 16) {
                        addStatus(c32310b.m131722s());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public static Stepts parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Stepts) new Stepts().mergeFrom(bArr);
            }

            public Stepts addEnd(int i11) {
                if (this.end_.isEmpty()) {
                    this.end_ = new ArrayList();
                }
                this.end_.add(Integer.valueOf(i11));
                return this;
            }

            public Stepts addStatus(int i11) {
                if (this.status_.isEmpty()) {
                    this.status_ = new ArrayList();
                }
                this.status_.add(Integer.valueOf(i11));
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

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getEnd(int i11) {
                return this.end_.get(i11).intValue();
            }

            public int getEndCount() {
                return this.end_.size();
            }

            public List<Integer> getEndList() {
                return this.end_;
            }

            public int getStatus(int i11) {
                return this.status_.get(i11).intValue();
            }

            public int getStatusCount() {
                return this.status_.size();
            }

            public List<Integer> getStatusList() {
                return this.status_;
            }

            public Stepts setEnd(int i11, int i12) {
                this.end_.set(i11, Integer.valueOf(i12));
                return this;
            }

            public Stepts setStatus(int i11, int i12) {
                this.status_.set(i11, Integer.valueOf(i12));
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                Iterator<Integer> it = getEndList().iterator();
                int iM108325u = 0;
                int iM108325u2 = 0;
                while (it.hasNext()) {
                    iM108325u2 += CodedOutputStreamMicro.m108325u(it.next().intValue());
                }
                int size = iM108325u2 + getEndList().size();
                Iterator<Integer> it2 = getStatusList().iterator();
                while (it2.hasNext()) {
                    iM108325u += CodedOutputStreamMicro.m108325u(it2.next().intValue());
                }
                int size2 = size + iM108325u + getStatusList().size();
                this.cachedSize = size2;
                return size2;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<Integer> it = getEndList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108373r0(1, it.next().intValue());
                }
                Iterator<Integer> it2 = getStatusList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.m108373r0(2, it2.next().intValue());
                }
            }
        }

        public static final class Taxis extends AbstractC32311c {
            public static final int TOTAL_PRICE_FIELD_NUMBER = 1;
            private boolean hasTotalPrice;
            private String totalPrice_ = "";
            private int cachedSize = -1;

            public static Taxis parseFrom(C32310b c32310b) throws IOException {
                return new Taxis().mergeFrom(c32310b);
            }

            public Taxis clearTotalPrice() {
                this.hasTotalPrice = false;
                this.totalPrice_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public Taxis mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        setTotalPrice(c32310b.m131697G());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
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

            @Override // cx.AbstractC32311c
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasTotalPrice()) {
                    iM108293J = CodedOutputStreamMicro.m108293J(1, getTotalPrice());
                } else {
                    iM108293J = 0;
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasTotalPrice()) {
                    codedOutputStreamMicro.m108344N0(1, getTotalPrice());
                }
            }
        }

        public static final class Traffics extends AbstractC32311c {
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

            public static final class Legs extends AbstractC32311c {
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

                public static final class Steptis extends AbstractC32311c {
                    public static final int N_FIELD_NUMBER = 1;
                    public static final int S_FIELD_NUMBER = 2;
                    private boolean hasN;
                    private boolean hasS;

                    /* renamed from: n_ */
                    private int f10176n_ = 0;

                    /* renamed from: s_ */
                    private int f10177s_ = 0;
                    private int cachedSize = -1;

                    public static Steptis parseFrom(C32310b c32310b) throws IOException {
                        return new Steptis().mergeFrom(c32310b);
                    }

                    public Steptis clearN() {
                        this.hasN = false;
                        this.f10176n_ = 0;
                        return this;
                    }

                    public Steptis clearS() {
                        this.hasS = false;
                        this.f10177s_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    @Override // cx.AbstractC32311c
                    public Steptis mergeFrom(C32310b c32310b) throws IOException {
                        while (true) {
                            int iM131698H = c32310b.m131698H();
                            if (iM131698H == 0) {
                                break;
                            }
                            if (iM131698H == 8) {
                                setN(c32310b.m131722s());
                            } else if (iM131698H == 16) {
                                setS(c32310b.m131722s());
                            } else if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public Steptis setN(int i11) {
                        this.hasN = true;
                        this.f10176n_ = i11;
                        return this;
                    }

                    public Steptis setS(int i11) {
                        this.hasS = true;
                        this.f10177s_ = i11;
                        return this;
                    }

                    public static Steptis parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (Steptis) new Steptis().mergeFrom(bArr);
                    }

                    @Override // cx.AbstractC32311c
                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getN() {
                        return this.f10176n_;
                    }

                    public int getS() {
                        return this.f10177s_;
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

                    @Override // cx.AbstractC32311c
                    public int getSerializedSize() {
                        int iM108324t;
                        if (hasN()) {
                            iM108324t = CodedOutputStreamMicro.m108324t(1, getN());
                        } else {
                            iM108324t = 0;
                        }
                        if (hasS()) {
                            iM108324t += CodedOutputStreamMicro.m108324t(2, getS());
                        }
                        this.cachedSize = iM108324t;
                        return iM108324t;
                    }

                    @Override // cx.AbstractC32311c
                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasN()) {
                            codedOutputStreamMicro.m108373r0(1, getN());
                        }
                        if (hasS()) {
                            codedOutputStreamMicro.m108373r0(2, getS());
                        }
                    }
                }

                public static Legs parseFrom(C32310b c32310b) throws IOException {
                    return new Legs().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public Legs mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setDistance(c32310b.m131722s());
                        } else if (iM131698H == 16) {
                            setDuration(c32310b.m131722s());
                        } else if (iM131698H == 26) {
                            Steptis steptis = new Steptis();
                            c32310b.m131724u(steptis);
                            addSteptis(steptis);
                        } else if (iM131698H == 34) {
                            setMrsl(c32310b.m131697G());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public Legs setDistance(int i11) {
                    this.hasDistance = true;
                    this.distance_ = i11;
                    return this;
                }

                public Legs setDuration(int i11) {
                    this.hasDuration = true;
                    this.duration_ = i11;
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

                @Override // cx.AbstractC32311c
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

                public Steptis getSteptis(int i11) {
                    return this.steptis_.get(i11);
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

                public Legs setSteptis(int i11, Steptis steptis) {
                    if (steptis == null) {
                        return this;
                    }
                    this.steptis_.set(i11, steptis);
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108293J;
                    if (hasDistance()) {
                        iM108293J = CodedOutputStreamMicro.m108324t(1, getDistance());
                    } else {
                        iM108293J = 0;
                    }
                    if (hasDuration()) {
                        iM108293J += CodedOutputStreamMicro.m108324t(2, getDuration());
                    }
                    Iterator<Steptis> it = getSteptisList().iterator();
                    while (it.hasNext()) {
                        iM108293J += CodedOutputStreamMicro.m108328x(3, it.next());
                    }
                    if (hasMrsl()) {
                        iM108293J += CodedOutputStreamMicro.m108293J(4, getMrsl());
                    }
                    this.cachedSize = iM108293J;
                    return iM108293J;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasDistance()) {
                        codedOutputStreamMicro.m108373r0(1, getDistance());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.m108373r0(2, getDuration());
                    }
                    Iterator<Steptis> it = getSteptisList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.m108377v0(3, it.next());
                    }
                    if (hasMrsl()) {
                        codedOutputStreamMicro.m108344N0(4, getMrsl());
                    }
                }
            }

            public static Traffics parseFrom(C32310b c32310b) throws IOException {
                return new Traffics().mergeFrom(c32310b);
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

            @Override // cx.AbstractC32311c
            public Traffics mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        setDigest(c32310b.m131697G());
                    } else if (iM131698H == 18) {
                        Legs legs = new Legs();
                        c32310b.m131724u(legs);
                        addLegs(legs);
                    } else if (iM131698H == 24) {
                        setCongestionLength(c32310b.m131722s());
                    } else if (iM131698H == 34) {
                        setUgcTips(c32310b.m131697G());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public Traffics setCongestionLength(int i11) {
                this.hasCongestionLength = true;
                this.congestionLength_ = i11;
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

            @Override // cx.AbstractC32311c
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

            public Legs getLegs(int i11) {
                return this.legs_.get(i11);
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

            public Traffics setLegs(int i11, Legs legs) {
                if (legs == null) {
                    return this;
                }
                this.legs_.set(i11, legs);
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasDigest()) {
                    iM108293J = CodedOutputStreamMicro.m108293J(1, getDigest());
                } else {
                    iM108293J = 0;
                }
                Iterator<Legs> it = getLegsList().iterator();
                while (it.hasNext()) {
                    iM108293J += CodedOutputStreamMicro.m108328x(2, it.next());
                }
                if (hasCongestionLength()) {
                    iM108293J += CodedOutputStreamMicro.m108324t(3, getCongestionLength());
                }
                if (hasUgcTips()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(4, getUgcTips());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDigest()) {
                    codedOutputStreamMicro.m108344N0(1, getDigest());
                }
                Iterator<Legs> it = getLegsList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108377v0(2, it.next());
                }
                if (hasCongestionLength()) {
                    codedOutputStreamMicro.m108373r0(3, getCongestionLength());
                }
                if (hasUgcTips()) {
                    codedOutputStreamMicro.m108344N0(4, getUgcTips());
                }
            }
        }

        public static final class WalkInfoT extends AbstractC32311c {
            public static final int DIST_FIELD_NUMBER = 1;
            public static final int PT_FIELD_NUMBER = 2;
            private boolean hasDist;
            private int dist_ = 0;
            private List<Integer> pt_ = Collections.EMPTY_LIST;
            private int cachedSize = -1;

            public static WalkInfoT parseFrom(C32310b c32310b) throws IOException {
                return new WalkInfoT().mergeFrom(c32310b);
            }

            public WalkInfoT clearDist() {
                this.hasDist = false;
                this.dist_ = 0;
                return this;
            }

            @Override // cx.AbstractC32311c
            public WalkInfoT mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 8) {
                        setDist(c32310b.m131722s());
                    } else if (iM131698H == 16) {
                        addPt(c32310b.m131722s());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public WalkInfoT setDist(int i11) {
                this.hasDist = true;
                this.dist_ = i11;
                return this;
            }

            public static WalkInfoT parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (WalkInfoT) new WalkInfoT().mergeFrom(bArr);
            }

            public WalkInfoT addPt(int i11) {
                if (this.pt_.isEmpty()) {
                    this.pt_ = new ArrayList();
                }
                this.pt_.add(Integer.valueOf(i11));
                return this;
            }

            public WalkInfoT clearPt() {
                this.pt_ = Collections.EMPTY_LIST;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public int getDist() {
                return this.dist_;
            }

            public int getPt(int i11) {
                return this.pt_.get(i11).intValue();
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

            public WalkInfoT setPt(int i11, int i12) {
                this.pt_.set(i11, Integer.valueOf(i12));
                return this;
            }

            public final WalkInfoT clear() {
                clearDist();
                clearPt();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108324t;
                int iM108325u = 0;
                if (hasDist()) {
                    iM108324t = CodedOutputStreamMicro.m108324t(1, getDist());
                } else {
                    iM108324t = 0;
                }
                Iterator<Integer> it = getPtList().iterator();
                while (it.hasNext()) {
                    iM108325u += CodedOutputStreamMicro.m108325u(it.next().intValue());
                }
                int size = iM108324t + iM108325u + getPtList().size();
                this.cachedSize = size;
                return size;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasDist()) {
                    codedOutputStreamMicro.m108373r0(1, getDist());
                }
                Iterator<Integer> it = getPtList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108373r0(2, it.next().intValue());
                }
            }
        }

        public static final class YellowTipsList extends AbstractC32311c {
            public static final int MRSL_FIELD_NUMBER = 2;
            public static final int YELLOW_TIPS_INFO_FIELD_NUMBER = 1;
            private boolean hasMrsl;
            private List<YellowTipsInfo> yellowTipsInfo_ = Collections.EMPTY_LIST;
            private String mrsl_ = "";
            private int cachedSize = -1;

            public static final class YellowTipsInfo extends AbstractC32311c {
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

                public static YellowTipsInfo parseFrom(C32310b c32310b) throws IOException {
                    return new YellowTipsInfo().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public YellowTipsInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        switch (iM131698H) {
                            case 0:
                                break;
                            case 10:
                                setTitle(c32310b.m131697G());
                                break;
                            case 18:
                                setSubTitle(c32310b.m131697G());
                                break;
                            case 26:
                                setAssistInfo(c32310b.m131697G());
                                break;
                            case 32:
                                setTipId(c32310b.m131722s());
                                break;
                            case 40:
                                setIconId(c32310b.m131722s());
                                break;
                            case 48:
                                setBackColorId(c32310b.m131722s());
                                break;
                            case 58:
                                end_button_info end_button_infoVar = new end_button_info();
                                c32310b.m131724u(end_button_infoVar);
                                addEndBtn(end_button_infoVar);
                                break;
                            case 66:
                                setExplainTitle(c32310b.m131697G());
                                break;
                            case 74:
                                setPermitInfoId(c32310b.m131697G());
                                break;
                            case 80:
                                setRoadNo(c32310b.m131722s());
                                break;
                            case 88:
                                setJumpFlag(c32310b.m131722s());
                                break;
                            case 96:
                                setPanelFlag(c32310b.m131722s());
                                break;
                            case 106:
                                setEventId(c32310b.m131697G());
                                break;
                            case 112:
                                setEventType(c32310b.m131722s());
                                break;
                            case 122:
                                addImageUrl(c32310b.m131697G());
                                break;
                            case 130:
                                addImageExplain(c32310b.m131697G());
                                break;
                            case InterfaceC32369r.f125245u0 /* 136 */:
                                setNewPattern(c32310b.m131722s());
                                break;
                            case 146:
                                setExplainSubTitle(c32310b.m131697G());
                                break;
                            case InterfaceC32369r.f125147H0 /* 154 */:
                                explain_bubble_t explain_bubble_tVar = new explain_bubble_t();
                                c32310b.m131724u(explain_bubble_tVar);
                                setExplainBubble(explain_bubble_tVar);
                                break;
                            case 160:
                                setDisplayPos(c32310b.m131722s());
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

                public YellowTipsInfo setAssistInfo(String str) {
                    this.hasAssistInfo = true;
                    this.assistInfo_ = str;
                    return this;
                }

                public YellowTipsInfo setBackColorId(int i11) {
                    this.hasBackColorId = true;
                    this.backColorId_ = i11;
                    return this;
                }

                public YellowTipsInfo setDisplayPos(int i11) {
                    this.hasDisplayPos = true;
                    this.displayPos_ = i11;
                    return this;
                }

                public YellowTipsInfo setEventId(String str) {
                    this.hasEventId = true;
                    this.eventId_ = str;
                    return this;
                }

                public YellowTipsInfo setEventType(int i11) {
                    this.hasEventType = true;
                    this.eventType_ = i11;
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

                public YellowTipsInfo setIconId(int i11) {
                    this.hasIconId = true;
                    this.iconId_ = i11;
                    return this;
                }

                public YellowTipsInfo setJumpFlag(int i11) {
                    this.hasJumpFlag = true;
                    this.jumpFlag_ = i11;
                    return this;
                }

                public YellowTipsInfo setNewPattern(int i11) {
                    this.hasNewPattern = true;
                    this.newPattern_ = i11;
                    return this;
                }

                public YellowTipsInfo setPanelFlag(int i11) {
                    this.hasPanelFlag = true;
                    this.panelFlag_ = i11;
                    return this;
                }

                public YellowTipsInfo setPermitInfoId(String str) {
                    this.hasPermitInfoId = true;
                    this.permitInfoId_ = str;
                    return this;
                }

                public YellowTipsInfo setRoadNo(int i11) {
                    this.hasRoadNo = true;
                    this.roadNo_ = i11;
                    return this;
                }

                public YellowTipsInfo setSubTitle(String str) {
                    this.hasSubTitle = true;
                    this.subTitle_ = str;
                    return this;
                }

                public YellowTipsInfo setTipId(int i11) {
                    this.hasTipId = true;
                    this.tipId_ = i11;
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

                @Override // cx.AbstractC32311c
                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public int getDisplayPos() {
                    return this.displayPos_;
                }

                public end_button_info getEndBtn(int i11) {
                    return this.endBtn_.get(i11);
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

                public String getImageExplain(int i11) {
                    return this.imageExplain_.get(i11);
                }

                public int getImageExplainCount() {
                    return this.imageExplain_.size();
                }

                public List<String> getImageExplainList() {
                    return this.imageExplain_;
                }

                public String getImageUrl(int i11) {
                    return this.imageUrl_.get(i11);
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

                public YellowTipsInfo setEndBtn(int i11, end_button_info end_button_infoVar) {
                    if (end_button_infoVar == null) {
                        return this;
                    }
                    this.endBtn_.set(i11, end_button_infoVar);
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    int iM108294K = 0;
                    if (hasTitle()) {
                        iM108324t = CodedOutputStreamMicro.m108293J(1, getTitle());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasSubTitle()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(2, getSubTitle());
                    }
                    if (hasAssistInfo()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(3, getAssistInfo());
                    }
                    if (hasTipId()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(4, getTipId());
                    }
                    if (hasIconId()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(5, getIconId());
                    }
                    if (hasBackColorId()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(6, getBackColorId());
                    }
                    Iterator<end_button_info> it = getEndBtnList().iterator();
                    while (it.hasNext()) {
                        iM108324t += CodedOutputStreamMicro.m108328x(7, it.next());
                    }
                    if (hasExplainTitle()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(8, getExplainTitle());
                    }
                    if (hasPermitInfoId()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(9, getPermitInfoId());
                    }
                    if (hasRoadNo()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(10, getRoadNo());
                    }
                    if (hasJumpFlag()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(11, getJumpFlag());
                    }
                    if (hasPanelFlag()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(12, getPanelFlag());
                    }
                    if (hasEventId()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(13, getEventId());
                    }
                    if (hasEventType()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(14, getEventType());
                    }
                    Iterator<String> it2 = getImageUrlList().iterator();
                    int iM108294K2 = 0;
                    while (it2.hasNext()) {
                        iM108294K2 += CodedOutputStreamMicro.m108294K(it2.next());
                    }
                    int size = iM108324t + iM108294K2 + getImageUrlList().size();
                    Iterator<String> it3 = getImageExplainList().iterator();
                    while (it3.hasNext()) {
                        iM108294K += CodedOutputStreamMicro.m108294K(it3.next());
                    }
                    int size2 = size + iM108294K + (getImageExplainList().size() * 2);
                    if (hasNewPattern()) {
                        size2 += CodedOutputStreamMicro.m108324t(17, getNewPattern());
                    }
                    if (hasExplainSubTitle()) {
                        size2 += CodedOutputStreamMicro.m108293J(18, getExplainSubTitle());
                    }
                    if (hasExplainBubble()) {
                        size2 += CodedOutputStreamMicro.m108328x(19, getExplainBubble());
                    }
                    if (hasDisplayPos()) {
                        size2 += CodedOutputStreamMicro.m108324t(20, getDisplayPos());
                    }
                    this.cachedSize = size2;
                    return size2;
                }

                public YellowTipsInfo setImageExplain(int i11, String str) {
                    str.getClass();
                    this.imageExplain_.set(i11, str);
                    return this;
                }

                public YellowTipsInfo setImageUrl(int i11, String str) {
                    str.getClass();
                    this.imageUrl_.set(i11, str);
                    return this;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasTitle()) {
                        codedOutputStreamMicro.m108344N0(1, getTitle());
                    }
                    if (hasSubTitle()) {
                        codedOutputStreamMicro.m108344N0(2, getSubTitle());
                    }
                    if (hasAssistInfo()) {
                        codedOutputStreamMicro.m108344N0(3, getAssistInfo());
                    }
                    if (hasTipId()) {
                        codedOutputStreamMicro.m108373r0(4, getTipId());
                    }
                    if (hasIconId()) {
                        codedOutputStreamMicro.m108373r0(5, getIconId());
                    }
                    if (hasBackColorId()) {
                        codedOutputStreamMicro.m108373r0(6, getBackColorId());
                    }
                    Iterator<end_button_info> it = getEndBtnList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.m108377v0(7, it.next());
                    }
                    if (hasExplainTitle()) {
                        codedOutputStreamMicro.m108344N0(8, getExplainTitle());
                    }
                    if (hasPermitInfoId()) {
                        codedOutputStreamMicro.m108344N0(9, getPermitInfoId());
                    }
                    if (hasRoadNo()) {
                        codedOutputStreamMicro.m108373r0(10, getRoadNo());
                    }
                    if (hasJumpFlag()) {
                        codedOutputStreamMicro.m108373r0(11, getJumpFlag());
                    }
                    if (hasPanelFlag()) {
                        codedOutputStreamMicro.m108373r0(12, getPanelFlag());
                    }
                    if (hasEventId()) {
                        codedOutputStreamMicro.m108344N0(13, getEventId());
                    }
                    if (hasEventType()) {
                        codedOutputStreamMicro.m108373r0(14, getEventType());
                    }
                    Iterator<String> it2 = getImageUrlList().iterator();
                    while (it2.hasNext()) {
                        codedOutputStreamMicro.m108344N0(15, it2.next());
                    }
                    Iterator<String> it3 = getImageExplainList().iterator();
                    while (it3.hasNext()) {
                        codedOutputStreamMicro.m108344N0(16, it3.next());
                    }
                    if (hasNewPattern()) {
                        codedOutputStreamMicro.m108373r0(17, getNewPattern());
                    }
                    if (hasExplainSubTitle()) {
                        codedOutputStreamMicro.m108344N0(18, getExplainSubTitle());
                    }
                    if (hasExplainBubble()) {
                        codedOutputStreamMicro.m108377v0(19, getExplainBubble());
                    }
                    if (hasDisplayPos()) {
                        codedOutputStreamMicro.m108373r0(20, getDisplayPos());
                    }
                }
            }

            public static final class end_button_info extends AbstractC32311c {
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

                public static end_button_info parseFrom(C32310b c32310b) throws IOException {
                    return new end_button_info().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public end_button_info mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 10) {
                            setBtnTitle(c32310b.m131697G());
                        } else if (iM131698H == 18) {
                            setEndInput(c32310b.m131697G());
                        } else if (iM131698H == 26) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setShowPoint(point);
                        } else if (iM131698H == 34) {
                            setUid(c32310b.m131697G());
                        } else if (iM131698H == 42) {
                            setCname(c32310b.m131697G());
                        } else if (iM131698H == 48) {
                            setCityid(c32310b.m131722s());
                        } else if (iM131698H == 56) {
                            setBorderColor(c32310b.m131722s());
                        } else if (iM131698H == 64) {
                            setBackgroundColor(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public end_button_info setBackgroundColor(int i11) {
                    this.hasBackgroundColor = true;
                    this.backgroundColor_ = i11;
                    return this;
                }

                public end_button_info setBorderColor(int i11) {
                    this.hasBorderColor = true;
                    this.borderColor_ = i11;
                    return this;
                }

                public end_button_info setBtnTitle(String str) {
                    this.hasBtnTitle = true;
                    this.btnTitle_ = str;
                    return this;
                }

                public end_button_info setCityid(int i11) {
                    this.hasCityid = true;
                    this.cityid_ = i11;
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

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasBtnTitle()) {
                        iM108324t = CodedOutputStreamMicro.m108293J(1, getBtnTitle());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasEndInput()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(2, getEndInput());
                    }
                    if (hasShowPoint()) {
                        iM108324t += CodedOutputStreamMicro.m108328x(3, getShowPoint());
                    }
                    if (hasUid()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(4, getUid());
                    }
                    if (hasCname()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(5, getCname());
                    }
                    if (hasCityid()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(6, getCityid());
                    }
                    if (hasBorderColor()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(7, getBorderColor());
                    }
                    if (hasBackgroundColor()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(8, getBackgroundColor());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                public final boolean isInitialized() {
                    if (hasShowPoint() && !getShowPoint().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasBtnTitle()) {
                        codedOutputStreamMicro.m108344N0(1, getBtnTitle());
                    }
                    if (hasEndInput()) {
                        codedOutputStreamMicro.m108344N0(2, getEndInput());
                    }
                    if (hasShowPoint()) {
                        codedOutputStreamMicro.m108377v0(3, getShowPoint());
                    }
                    if (hasUid()) {
                        codedOutputStreamMicro.m108344N0(4, getUid());
                    }
                    if (hasCname()) {
                        codedOutputStreamMicro.m108344N0(5, getCname());
                    }
                    if (hasCityid()) {
                        codedOutputStreamMicro.m108373r0(6, getCityid());
                    }
                    if (hasBorderColor()) {
                        codedOutputStreamMicro.m108373r0(7, getBorderColor());
                    }
                    if (hasBackgroundColor()) {
                        codedOutputStreamMicro.m108373r0(8, getBackgroundColor());
                    }
                }
            }

            public static final class explain_bubble_t extends AbstractC32311c {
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

                public static explain_bubble_t parseFrom(C32310b c32310b) throws IOException {
                    return new explain_bubble_t().mergeFrom(c32310b);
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

                @Override // cx.AbstractC32311c
                public explain_bubble_t mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setType(c32310b.m131722s());
                        } else if (iM131698H == 18) {
                            Point point = new Point();
                            c32310b.m131724u(point);
                            setPoint(point);
                        } else if (iM131698H == 26) {
                            setContent(c32310b.m131697G());
                        } else if (iM131698H == 34) {
                            setSubContent(c32310b.m131697G());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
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

                public explain_bubble_t setType(int i11) {
                    this.hasType = true;
                    this.type_ = i11;
                    return this;
                }

                public static explain_bubble_t parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (explain_bubble_t) new explain_bubble_t().mergeFrom(bArr);
                }

                @Override // cx.AbstractC32311c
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

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108293J;
                    if (hasType()) {
                        iM108293J = CodedOutputStreamMicro.m108324t(1, getType());
                    } else {
                        iM108293J = 0;
                    }
                    if (hasPoint()) {
                        iM108293J += CodedOutputStreamMicro.m108328x(2, getPoint());
                    }
                    if (hasContent()) {
                        iM108293J += CodedOutputStreamMicro.m108293J(3, getContent());
                    }
                    if (hasSubContent()) {
                        iM108293J += CodedOutputStreamMicro.m108293J(4, getSubContent());
                    }
                    this.cachedSize = iM108293J;
                    return iM108293J;
                }

                public final boolean isInitialized() {
                    if (hasPoint() && !getPoint().isInitialized()) {
                        return false;
                    }
                    return true;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasType()) {
                        codedOutputStreamMicro.m108373r0(1, getType());
                    }
                    if (hasPoint()) {
                        codedOutputStreamMicro.m108377v0(2, getPoint());
                    }
                    if (hasContent()) {
                        codedOutputStreamMicro.m108344N0(3, getContent());
                    }
                    if (hasSubContent()) {
                        codedOutputStreamMicro.m108344N0(4, getSubContent());
                    }
                }
            }

            public static YellowTipsList parseFrom(C32310b c32310b) throws IOException {
                return new YellowTipsList().mergeFrom(c32310b);
            }

            public YellowTipsList clearMrsl() {
                this.hasMrsl = false;
                this.mrsl_ = "";
                return this;
            }

            @Override // cx.AbstractC32311c
            public YellowTipsList mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        YellowTipsInfo yellowTipsInfo = new YellowTipsInfo();
                        c32310b.m131724u(yellowTipsInfo);
                        addYellowTipsInfo(yellowTipsInfo);
                    } else if (iM131698H == 18) {
                        setMrsl(c32310b.m131697G());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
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

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getMrsl() {
                return this.mrsl_;
            }

            public YellowTipsInfo getYellowTipsInfo(int i11) {
                return this.yellowTipsInfo_.get(i11);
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

            public YellowTipsList setYellowTipsInfo(int i11, YellowTipsInfo yellowTipsInfo) {
                if (yellowTipsInfo == null) {
                    return this;
                }
                this.yellowTipsInfo_.set(i11, yellowTipsInfo);
                return this;
            }

            public final YellowTipsList clear() {
                clearYellowTipsInfo();
                clearMrsl();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                Iterator<YellowTipsInfo> it = getYellowTipsInfoList().iterator();
                int iM108293J = 0;
                while (it.hasNext()) {
                    iM108293J += CodedOutputStreamMicro.m108328x(1, it.next());
                }
                if (hasMrsl()) {
                    iM108293J += CodedOutputStreamMicro.m108293J(2, getMrsl());
                }
                this.cachedSize = iM108293J;
                return iM108293J;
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

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<YellowTipsInfo> it = getYellowTipsInfoList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108377v0(1, it.next());
                }
                if (hasMrsl()) {
                    codedOutputStreamMicro.m108344N0(2, getMrsl());
                }
            }
        }

        public static Content parseFrom(C32310b c32310b) throws IOException {
            return new Content().mergeFrom(c32310b);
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
            this.dynamicContent_ = C32309a.f124847c;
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

        @Override // cx.AbstractC32311c
        public Content mergeFrom(C32310b c32310b) throws IOException {
            while (true) {
                int iM131698H = c32310b.m131698H();
                switch (iM131698H) {
                    case 0:
                        break;
                    case 10:
                        Routes routes = new Routes();
                        c32310b.m131724u(routes);
                        addRoutes(routes);
                        break;
                    case 18:
                        Steps steps = new Steps();
                        c32310b.m131724u(steps);
                        addSteps(steps);
                        break;
                    case 26:
                        Stepts stepts = new Stepts();
                        c32310b.m131724u(stepts);
                        addStepts(stepts);
                        break;
                    case 34:
                        Taxis taxis = new Taxis();
                        c32310b.m131724u(taxis);
                        addTaxis(taxis);
                        break;
                    case 42:
                        Traffics traffics = new Traffics();
                        c32310b.m131724u(traffics);
                        addTraffics(traffics);
                        break;
                    case 50:
                        AcciInfos acciInfos = new AcciInfos();
                        c32310b.m131724u(acciInfos);
                        addAcciInfos(acciInfos);
                        break;
                    case 56:
                        setRouteStatus(c32310b.m131722s());
                        break;
                    case 66:
                        setLocalInfoTips(c32310b.m131697G());
                        break;
                    case 74:
                        setSessionid(c32310b.m131697G());
                        break;
                    case 82:
                        WalkInfoT walkInfoT = new WalkInfoT();
                        c32310b.m131724u(walkInfoT);
                        setWalkinf(walkInfoT);
                        break;
                    case 90:
                        LongDistanceInfo longDistanceInfo = new LongDistanceInfo();
                        c32310b.m131724u(longDistanceInfo);
                        addLongDistanceInfo(longDistanceInfo);
                        break;
                    case 98:
                        YellowTipsList yellowTipsList = new YellowTipsList();
                        c32310b.m131724u(yellowTipsList);
                        addYellowTipsList(yellowTipsList);
                        break;
                    case 104:
                        setHeatEffectiveCityFlag(c32310b.m131722s());
                        break;
                    case 114:
                        addAvoidCarRules(c32310b.m131697G());
                        break;
                    case 120:
                        setCripType(c32310b.m131722s());
                        break;
                    case 130:
                        setCommuterTitleDesc(c32310b.m131697G());
                        break;
                    case 138:
                        AvoidJamInfoPrefer avoidJamInfoPrefer = new AvoidJamInfoPrefer();
                        c32310b.m131724u(avoidJamInfoPrefer);
                        setAvoidJamPrefer(avoidJamInfoPrefer);
                        break;
                    case 146:
                        setDynamicContent(c32310b.m131715l());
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

        public Content setCommuterTitleDesc(String str) {
            this.hasCommuterTitleDesc = true;
            this.commuterTitleDesc_ = str;
            return this;
        }

        public Content setCripType(int i11) {
            this.hasCripType = true;
            this.cripType_ = i11;
            return this;
        }

        public Content setDynamicContent(C32309a c32309a) {
            this.hasDynamicContent = true;
            this.dynamicContent_ = c32309a;
            return this;
        }

        public Content setHeatEffectiveCityFlag(int i11) {
            this.hasHeatEffectiveCityFlag = true;
            this.heatEffectiveCityFlag_ = i11;
            return this;
        }

        public Content setLocalInfoTips(String str) {
            this.hasLocalInfoTips = true;
            this.localInfoTips_ = str;
            return this;
        }

        public Content setRouteStatus(int i11) {
            this.hasRouteStatus = true;
            this.routeStatus_ = i11;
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

        public AcciInfos getAcciInfos(int i11) {
            return this.acciInfos_.get(i11);
        }

        public int getAcciInfosCount() {
            return this.acciInfos_.size();
        }

        public List<AcciInfos> getAcciInfosList() {
            return this.acciInfos_;
        }

        public String getAvoidCarRules(int i11) {
            return this.avoidCarRules_.get(i11);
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

        @Override // cx.AbstractC32311c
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

        public C32309a getDynamicContent() {
            return this.dynamicContent_;
        }

        public int getHeatEffectiveCityFlag() {
            return this.heatEffectiveCityFlag_;
        }

        public String getLocalInfoTips() {
            return this.localInfoTips_;
        }

        public LongDistanceInfo getLongDistanceInfo(int i11) {
            return this.longDistanceInfo_.get(i11);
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

        public Routes getRoutes(int i11) {
            return this.routes_.get(i11);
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

        public Steps getSteps(int i11) {
            return this.steps_.get(i11);
        }

        public int getStepsCount() {
            return this.steps_.size();
        }

        public List<Steps> getStepsList() {
            return this.steps_;
        }

        public Stepts getStepts(int i11) {
            return this.stepts_.get(i11);
        }

        public int getSteptsCount() {
            return this.stepts_.size();
        }

        public List<Stepts> getSteptsList() {
            return this.stepts_;
        }

        public Taxis getTaxis(int i11) {
            return this.taxis_.get(i11);
        }

        public int getTaxisCount() {
            return this.taxis_.size();
        }

        public List<Taxis> getTaxisList() {
            return this.taxis_;
        }

        public Traffics getTraffics(int i11) {
            return this.traffics_.get(i11);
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

        public YellowTipsList getYellowTipsList(int i11) {
            return this.yellowTipsList_.get(i11);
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

        public Content setAcciInfos(int i11, AcciInfos acciInfos) {
            if (acciInfos == null) {
                return this;
            }
            this.acciInfos_.set(i11, acciInfos);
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

        public Content setLongDistanceInfo(int i11, LongDistanceInfo longDistanceInfo) {
            if (longDistanceInfo == null) {
                return this;
            }
            this.longDistanceInfo_.set(i11, longDistanceInfo);
            return this;
        }

        public Content setRoutes(int i11, Routes routes) {
            if (routes == null) {
                return this;
            }
            this.routes_.set(i11, routes);
            return this;
        }

        public Content setSteps(int i11, Steps steps) {
            if (steps == null) {
                return this;
            }
            this.steps_.set(i11, steps);
            return this;
        }

        public Content setStepts(int i11, Stepts stepts) {
            if (stepts == null) {
                return this;
            }
            this.stepts_.set(i11, stepts);
            return this;
        }

        public Content setTaxis(int i11, Taxis taxis) {
            if (taxis == null) {
                return this;
            }
            this.taxis_.set(i11, taxis);
            return this;
        }

        public Content setTraffics(int i11, Traffics traffics) {
            if (traffics == null) {
                return this;
            }
            this.traffics_.set(i11, traffics);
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

        public Content setYellowTipsList(int i11, YellowTipsList yellowTipsList) {
            if (yellowTipsList == null) {
                return this;
            }
            this.yellowTipsList_.set(i11, yellowTipsList);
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
            this.dynamicContent_ = C32309a.f124847c;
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

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            Iterator<Routes> it = getRoutesList().iterator();
            int iM108294K = 0;
            int iM108324t = 0;
            while (it.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(1, it.next());
            }
            Iterator<Steps> it2 = getStepsList().iterator();
            while (it2.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(2, it2.next());
            }
            Iterator<Stepts> it3 = getSteptsList().iterator();
            while (it3.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(3, it3.next());
            }
            Iterator<Taxis> it4 = getTaxisList().iterator();
            while (it4.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(4, it4.next());
            }
            Iterator<Traffics> it5 = getTrafficsList().iterator();
            while (it5.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(5, it5.next());
            }
            Iterator<AcciInfos> it6 = getAcciInfosList().iterator();
            while (it6.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(6, it6.next());
            }
            if (hasRouteStatus()) {
                iM108324t += CodedOutputStreamMicro.m108324t(7, getRouteStatus());
            }
            if (hasLocalInfoTips()) {
                iM108324t += CodedOutputStreamMicro.m108293J(8, getLocalInfoTips());
            }
            if (hasSessionid()) {
                iM108324t += CodedOutputStreamMicro.m108293J(9, getSessionid());
            }
            if (hasWalkinf()) {
                iM108324t += CodedOutputStreamMicro.m108328x(10, getWalkinf());
            }
            Iterator<LongDistanceInfo> it7 = getLongDistanceInfoList().iterator();
            while (it7.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(11, it7.next());
            }
            Iterator<YellowTipsList> it8 = getYellowTipsListList().iterator();
            while (it8.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(12, it8.next());
            }
            if (hasHeatEffectiveCityFlag()) {
                iM108324t += CodedOutputStreamMicro.m108324t(13, getHeatEffectiveCityFlag());
            }
            Iterator<String> it9 = getAvoidCarRulesList().iterator();
            while (it9.hasNext()) {
                iM108294K += CodedOutputStreamMicro.m108294K(it9.next());
            }
            int size = iM108324t + iM108294K + getAvoidCarRulesList().size();
            if (hasCripType()) {
                size += CodedOutputStreamMicro.m108324t(15, getCripType());
            }
            if (hasCommuterTitleDesc()) {
                size += CodedOutputStreamMicro.m108293J(16, getCommuterTitleDesc());
            }
            if (hasAvoidJamPrefer()) {
                size += CodedOutputStreamMicro.m108328x(17, getAvoidJamPrefer());
            }
            if (hasDynamicContent()) {
                size += CodedOutputStreamMicro.m108310f(18, getDynamicContent());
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

        public Content setAvoidCarRules(int i11, String str) {
            str.getClass();
            this.avoidCarRules_.set(i11, str);
            return this;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            Iterator<Routes> it = getRoutesList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.m108377v0(1, it.next());
            }
            Iterator<Steps> it2 = getStepsList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.m108377v0(2, it2.next());
            }
            Iterator<Stepts> it3 = getSteptsList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.m108377v0(3, it3.next());
            }
            Iterator<Taxis> it4 = getTaxisList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.m108377v0(4, it4.next());
            }
            Iterator<Traffics> it5 = getTrafficsList().iterator();
            while (it5.hasNext()) {
                codedOutputStreamMicro.m108377v0(5, it5.next());
            }
            Iterator<AcciInfos> it6 = getAcciInfosList().iterator();
            while (it6.hasNext()) {
                codedOutputStreamMicro.m108377v0(6, it6.next());
            }
            if (hasRouteStatus()) {
                codedOutputStreamMicro.m108373r0(7, getRouteStatus());
            }
            if (hasLocalInfoTips()) {
                codedOutputStreamMicro.m108344N0(8, getLocalInfoTips());
            }
            if (hasSessionid()) {
                codedOutputStreamMicro.m108344N0(9, getSessionid());
            }
            if (hasWalkinf()) {
                codedOutputStreamMicro.m108377v0(10, getWalkinf());
            }
            Iterator<LongDistanceInfo> it7 = getLongDistanceInfoList().iterator();
            while (it7.hasNext()) {
                codedOutputStreamMicro.m108377v0(11, it7.next());
            }
            Iterator<YellowTipsList> it8 = getYellowTipsListList().iterator();
            while (it8.hasNext()) {
                codedOutputStreamMicro.m108377v0(12, it8.next());
            }
            if (hasHeatEffectiveCityFlag()) {
                codedOutputStreamMicro.m108373r0(13, getHeatEffectiveCityFlag());
            }
            Iterator<String> it9 = getAvoidCarRulesList().iterator();
            while (it9.hasNext()) {
                codedOutputStreamMicro.m108344N0(14, it9.next());
            }
            if (hasCripType()) {
                codedOutputStreamMicro.m108373r0(15, getCripType());
            }
            if (hasCommuterTitleDesc()) {
                codedOutputStreamMicro.m108344N0(16, getCommuterTitleDesc());
            }
            if (hasAvoidJamPrefer()) {
                codedOutputStreamMicro.m108377v0(17, getAvoidJamPrefer());
            }
            if (hasDynamicContent()) {
                codedOutputStreamMicro.m108359d0(18, getDynamicContent());
            }
        }
    }

    public static final class Option extends AbstractC32311c {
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

        public static final class End extends AbstractC32311c {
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
            private C32309a imageUrl_ = C32309a.f124847c;
            private String addr_ = "";
            private int dist_ = 0;
            private int direction_ = 0;
            private int iconType_ = 0;
            private int originIdx_ = 0;
            private int cachedSize = -1;

            public static End parseFrom(C32310b c32310b) throws IOException {
                return new End().mergeFrom(c32310b);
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
                this.imageUrl_ = C32309a.f124847c;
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

            @Override // cx.AbstractC32311c
            public End mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    switch (iM131698H) {
                        case 0:
                            break;
                        case 10:
                            setPt(c32310b.m131697G());
                            break;
                        case 18:
                            setUid(c32310b.m131697G());
                            break;
                        case 26:
                            setWd(c32310b.m131697G());
                            break;
                        case 32:
                            setBusStop(c32310b.m131722s());
                            break;
                        case 40:
                            addSpt(c32310b.m131695E());
                            break;
                        case 48:
                            setBwanda(c32310b.m131722s());
                            break;
                        case 56:
                            setCityid(c32310b.m131722s());
                            break;
                        case 66:
                            setCityname(c32310b.m131697G());
                            break;
                        case 72:
                            setNewCatalogid(c32310b.m131722s());
                            break;
                        case 82:
                            setImageUrl(c32310b.m131715l());
                            break;
                        case 90:
                            setAddr(c32310b.m131697G());
                            break;
                        case 96:
                            setDist(c32310b.m131722s());
                            break;
                        case 104:
                            setDirection(c32310b.m131722s());
                            break;
                        case 112:
                            setIconType(c32310b.m131722s());
                            break;
                        case 120:
                            setOriginIdx(c32310b.m131722s());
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

            public End setBusStop(int i11) {
                this.hasBusStop = true;
                this.busStop_ = i11;
                return this;
            }

            public End setBwanda(int i11) {
                this.hasBwanda = true;
                this.bwanda_ = i11;
                return this;
            }

            public End setCityid(int i11) {
                this.hasCityid = true;
                this.cityid_ = i11;
                return this;
            }

            public End setCityname(String str) {
                this.hasCityname = true;
                this.cityname_ = str;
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

            public End setIconType(int i11) {
                this.hasIconType = true;
                this.iconType_ = i11;
                return this;
            }

            public End setImageUrl(C32309a c32309a) {
                this.hasImageUrl = true;
                this.imageUrl_ = c32309a;
                return this;
            }

            public End setNewCatalogid(int i11) {
                this.hasNewCatalogid = true;
                this.newCatalogid_ = i11;
                return this;
            }

            public End setOriginIdx(int i11) {
                this.hasOriginIdx = true;
                this.originIdx_ = i11;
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

            public End addSpt(int i11) {
                if (this.spt_.isEmpty()) {
                    this.spt_ = new ArrayList();
                }
                this.spt_.add(Integer.valueOf(i11));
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

            @Override // cx.AbstractC32311c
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

            public C32309a getImageUrl() {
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

            public int getSpt(int i11) {
                return this.spt_.get(i11).intValue();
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

            public End setSpt(int i11, int i12) {
                this.spt_.set(i11, Integer.valueOf(i12));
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108324t;
                int iM108290G = 0;
                if (hasPt()) {
                    iM108324t = CodedOutputStreamMicro.m108293J(1, getPt());
                } else {
                    iM108324t = 0;
                }
                if (hasUid()) {
                    iM108324t += CodedOutputStreamMicro.m108293J(2, getUid());
                }
                if (hasWd()) {
                    iM108324t += CodedOutputStreamMicro.m108293J(3, getWd());
                }
                if (hasBusStop()) {
                    iM108324t += CodedOutputStreamMicro.m108324t(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    iM108290G += CodedOutputStreamMicro.m108290G(it.next().intValue());
                }
                int size = iM108324t + iM108290G + getSptList().size();
                if (hasBwanda()) {
                    size += CodedOutputStreamMicro.m108324t(6, getBwanda());
                }
                if (hasCityid()) {
                    size += CodedOutputStreamMicro.m108324t(7, getCityid());
                }
                if (hasCityname()) {
                    size += CodedOutputStreamMicro.m108293J(8, getCityname());
                }
                if (hasNewCatalogid()) {
                    size += CodedOutputStreamMicro.m108324t(9, getNewCatalogid());
                }
                if (hasImageUrl()) {
                    size += CodedOutputStreamMicro.m108310f(10, getImageUrl());
                }
                if (hasAddr()) {
                    size += CodedOutputStreamMicro.m108293J(11, getAddr());
                }
                if (hasDist()) {
                    size += CodedOutputStreamMicro.m108324t(12, getDist());
                }
                if (hasDirection()) {
                    size += CodedOutputStreamMicro.m108324t(13, getDirection());
                }
                if (hasIconType()) {
                    size += CodedOutputStreamMicro.m108324t(14, getIconType());
                }
                if (hasOriginIdx()) {
                    size += CodedOutputStreamMicro.m108324t(15, getOriginIdx());
                }
                this.cachedSize = size;
                return size;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasPt()) {
                    codedOutputStreamMicro.m108344N0(1, getPt());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.m108344N0(2, getUid());
                }
                if (hasWd()) {
                    codedOutputStreamMicro.m108344N0(3, getWd());
                }
                if (hasBusStop()) {
                    codedOutputStreamMicro.m108373r0(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108340J0(5, it.next().intValue());
                }
                if (hasBwanda()) {
                    codedOutputStreamMicro.m108373r0(6, getBwanda());
                }
                if (hasCityid()) {
                    codedOutputStreamMicro.m108373r0(7, getCityid());
                }
                if (hasCityname()) {
                    codedOutputStreamMicro.m108344N0(8, getCityname());
                }
                if (hasNewCatalogid()) {
                    codedOutputStreamMicro.m108373r0(9, getNewCatalogid());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.m108359d0(10, getImageUrl());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.m108344N0(11, getAddr());
                }
                if (hasDist()) {
                    codedOutputStreamMicro.m108373r0(12, getDist());
                }
                if (hasDirection()) {
                    codedOutputStreamMicro.m108373r0(13, getDirection());
                }
                if (hasIconType()) {
                    codedOutputStreamMicro.m108373r0(14, getIconType());
                }
                if (hasOriginIdx()) {
                    codedOutputStreamMicro.m108373r0(15, getOriginIdx());
                }
            }
        }

        public static final class FutureRouteEtaInfo extends AbstractC32311c {
            public static final int DURATION_FIELD_NUMBER = 2;
            public static final int TIMESTAMP_FIELD_NUMBER = 1;
            private boolean hasDuration;
            private boolean hasTimestamp;
            private int timestamp_ = 0;
            private int duration_ = 0;
            private int cachedSize = -1;

            public static FutureRouteEtaInfo parseFrom(C32310b c32310b) throws IOException {
                return new FutureRouteEtaInfo().mergeFrom(c32310b);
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

            @Override // cx.AbstractC32311c
            public FutureRouteEtaInfo mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 8) {
                        setTimestamp(c32310b.m131722s());
                    } else if (iM131698H == 16) {
                        setDuration(c32310b.m131722s());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public FutureRouteEtaInfo setDuration(int i11) {
                this.hasDuration = true;
                this.duration_ = i11;
                return this;
            }

            public FutureRouteEtaInfo setTimestamp(int i11) {
                this.hasTimestamp = true;
                this.timestamp_ = i11;
                return this;
            }

            public static FutureRouteEtaInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (FutureRouteEtaInfo) new FutureRouteEtaInfo().mergeFrom(bArr);
            }

            @Override // cx.AbstractC32311c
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108324t;
                if (hasTimestamp()) {
                    iM108324t = CodedOutputStreamMicro.m108324t(1, getTimestamp());
                } else {
                    iM108324t = 0;
                }
                if (hasDuration()) {
                    iM108324t += CodedOutputStreamMicro.m108324t(2, getDuration());
                }
                this.cachedSize = iM108324t;
                return iM108324t;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasTimestamp()) {
                    codedOutputStreamMicro.m108373r0(1, getTimestamp());
                }
                if (hasDuration()) {
                    codedOutputStreamMicro.m108373r0(2, getDuration());
                }
            }
        }

        public static final class LocalInfoUrl extends AbstractC32311c {
            public static final int URL_FIELD_NUMBER = 1;
            private boolean hasUrl;
            private String url_ = "";
            private int cachedSize = -1;

            public static LocalInfoUrl parseFrom(C32310b c32310b) throws IOException {
                return new LocalInfoUrl().mergeFrom(c32310b);
            }

            public LocalInfoUrl clearUrl() {
                this.hasUrl = false;
                this.url_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public LocalInfoUrl mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        setUrl(c32310b.m131697G());
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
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

            @Override // cx.AbstractC32311c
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108293J;
                if (hasUrl()) {
                    iM108293J = CodedOutputStreamMicro.m108293J(1, getUrl());
                } else {
                    iM108293J = 0;
                }
                this.cachedSize = iM108293J;
                return iM108293J;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasUrl()) {
                    codedOutputStreamMicro.m108344N0(1, getUrl());
                }
            }
        }

        public static final class Start extends AbstractC32311c {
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
            private C32309a imageUrl_ = C32309a.f124847c;
            private String addr_ = "";
            private int dist_ = 0;
            private int direction_ = 0;
            private int cachedSize = -1;

            public static Start parseFrom(C32310b c32310b) throws IOException {
                return new Start().mergeFrom(c32310b);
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
                this.imageUrl_ = C32309a.f124847c;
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

            @Override // cx.AbstractC32311c
            public Start mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    switch (iM131698H) {
                        case 0:
                            break;
                        case 10:
                            setPt(c32310b.m131697G());
                            break;
                        case 18:
                            setUid(c32310b.m131697G());
                            break;
                        case 26:
                            setWd(c32310b.m131697G());
                            break;
                        case 32:
                            setBusStop(c32310b.m131722s());
                            break;
                        case 40:
                            addSpt(c32310b.m131695E());
                            break;
                        case 48:
                            setCityid(c32310b.m131722s());
                            break;
                        case 58:
                            setCityname(c32310b.m131697G());
                            break;
                        case 64:
                            setNewCatalogid(c32310b.m131722s());
                            break;
                        case 74:
                            setImageUrl(c32310b.m131715l());
                            break;
                        case 82:
                            setAddr(c32310b.m131697G());
                            break;
                        case 88:
                            setDist(c32310b.m131722s());
                            break;
                        case 96:
                            setDirection(c32310b.m131722s());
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

            public Start setBusStop(int i11) {
                this.hasBusStop = true;
                this.busStop_ = i11;
                return this;
            }

            public Start setCityid(int i11) {
                this.hasCityid = true;
                this.cityid_ = i11;
                return this;
            }

            public Start setCityname(String str) {
                this.hasCityname = true;
                this.cityname_ = str;
                return this;
            }

            public Start setDirection(int i11) {
                this.hasDirection = true;
                this.direction_ = i11;
                return this;
            }

            public Start setDist(int i11) {
                this.hasDist = true;
                this.dist_ = i11;
                return this;
            }

            public Start setImageUrl(C32309a c32309a) {
                this.hasImageUrl = true;
                this.imageUrl_ = c32309a;
                return this;
            }

            public Start setNewCatalogid(int i11) {
                this.hasNewCatalogid = true;
                this.newCatalogid_ = i11;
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

            public Start addSpt(int i11) {
                if (this.spt_.isEmpty()) {
                    this.spt_ = new ArrayList();
                }
                this.spt_.add(Integer.valueOf(i11));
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

            @Override // cx.AbstractC32311c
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

            public C32309a getImageUrl() {
                return this.imageUrl_;
            }

            public int getNewCatalogid() {
                return this.newCatalogid_;
            }

            public String getPt() {
                return this.pt_;
            }

            public int getSpt(int i11) {
                return this.spt_.get(i11).intValue();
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

            public Start setSpt(int i11, int i12) {
                this.spt_.set(i11, Integer.valueOf(i12));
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

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108324t;
                int iM108290G = 0;
                if (hasPt()) {
                    iM108324t = CodedOutputStreamMicro.m108293J(1, getPt());
                } else {
                    iM108324t = 0;
                }
                if (hasUid()) {
                    iM108324t += CodedOutputStreamMicro.m108293J(2, getUid());
                }
                if (hasWd()) {
                    iM108324t += CodedOutputStreamMicro.m108293J(3, getWd());
                }
                if (hasBusStop()) {
                    iM108324t += CodedOutputStreamMicro.m108324t(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    iM108290G += CodedOutputStreamMicro.m108290G(it.next().intValue());
                }
                int size = iM108324t + iM108290G + getSptList().size();
                if (hasCityid()) {
                    size += CodedOutputStreamMicro.m108324t(6, getCityid());
                }
                if (hasCityname()) {
                    size += CodedOutputStreamMicro.m108293J(7, getCityname());
                }
                if (hasNewCatalogid()) {
                    size += CodedOutputStreamMicro.m108324t(8, getNewCatalogid());
                }
                if (hasImageUrl()) {
                    size += CodedOutputStreamMicro.m108310f(9, getImageUrl());
                }
                if (hasAddr()) {
                    size += CodedOutputStreamMicro.m108293J(10, getAddr());
                }
                if (hasDist()) {
                    size += CodedOutputStreamMicro.m108324t(11, getDist());
                }
                if (hasDirection()) {
                    size += CodedOutputStreamMicro.m108324t(12, getDirection());
                }
                this.cachedSize = size;
                return size;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasPt()) {
                    codedOutputStreamMicro.m108344N0(1, getPt());
                }
                if (hasUid()) {
                    codedOutputStreamMicro.m108344N0(2, getUid());
                }
                if (hasWd()) {
                    codedOutputStreamMicro.m108344N0(3, getWd());
                }
                if (hasBusStop()) {
                    codedOutputStreamMicro.m108373r0(4, getBusStop());
                }
                Iterator<Integer> it = getSptList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108340J0(5, it.next().intValue());
                }
                if (hasCityid()) {
                    codedOutputStreamMicro.m108373r0(6, getCityid());
                }
                if (hasCityname()) {
                    codedOutputStreamMicro.m108344N0(7, getCityname());
                }
                if (hasNewCatalogid()) {
                    codedOutputStreamMicro.m108373r0(8, getNewCatalogid());
                }
                if (hasImageUrl()) {
                    codedOutputStreamMicro.m108359d0(9, getImageUrl());
                }
                if (hasAddr()) {
                    codedOutputStreamMicro.m108344N0(10, getAddr());
                }
                if (hasDist()) {
                    codedOutputStreamMicro.m108373r0(11, getDist());
                }
                if (hasDirection()) {
                    codedOutputStreamMicro.m108373r0(12, getDirection());
                }
            }
        }

        public static Option parseFrom(C32310b c32310b) throws IOException {
            return new Option().mergeFrom(c32310b);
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

        @Override // cx.AbstractC32311c
        public Option mergeFrom(C32310b c32310b) throws IOException {
            while (true) {
                int iM131698H = c32310b.m131698H();
                switch (iM131698H) {
                    case 0:
                        break;
                    case 8:
                        setAvoidJam(c32310b.m131722s());
                        break;
                    case 16:
                        setTotal(c32310b.m131722s());
                        break;
                    case 26:
                        setStartName(c32310b.m131697G());
                        break;
                    case 34:
                        setEndName(c32310b.m131697G());
                        break;
                    case 42:
                        Start start = new Start();
                        c32310b.m131724u(start);
                        setStart(start);
                        break;
                    case 50:
                        End end = new End();
                        c32310b.m131724u(end);
                        addEnd(end);
                        break;
                    case 56:
                        setSy(c32310b.m131722s());
                        break;
                    case 64:
                        setPrefer(c32310b.m131722s());
                        break;
                    case 74:
                        addViaName(c32310b.m131697G());
                        break;
                    case 80:
                        setRoutePlanNetMode(c32310b.m131722s());
                        break;
                    case 90:
                        LocalInfoUrl localInfoUrl = new LocalInfoUrl();
                        c32310b.m131724u(localInfoUrl);
                        setLocalInfoUrl(localInfoUrl);
                        break;
                    case 96:
                        setIsLongDistance(c32310b.m131722s());
                        break;
                    case 104:
                        setNaviType(c32310b.m131722s());
                        break;
                    case 114:
                        setStartBid(c32310b.m131697G());
                        break;
                    case 122:
                        addEndBid(c32310b.m131697G());
                        break;
                    case 130:
                        FutureRouteEtaInfo futureRouteEtaInfo = new FutureRouteEtaInfo();
                        c32310b.m131724u(futureRouteEtaInfo);
                        addFutureRouteetaInfo(futureRouteEtaInfo);
                        break;
                    case InterfaceC32369r.f125245u0 /* 136 */:
                        setIsRcPredication(c32310b.m131722s());
                        break;
                    case 144:
                        setStrongWeakFlag(c32310b.m131722s());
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

        public Option setAvoidJam(int i11) {
            this.hasAvoidJam = true;
            this.avoidJam_ = i11;
            return this;
        }

        public Option setEndName(String str) {
            this.hasEndName = true;
            this.endName_ = str;
            return this;
        }

        public Option setIsLongDistance(int i11) {
            this.hasIsLongDistance = true;
            this.isLongDistance_ = i11;
            return this;
        }

        public Option setIsRcPredication(int i11) {
            this.hasIsRcPredication = true;
            this.isRcPredication_ = i11;
            return this;
        }

        public Option setNaviType(int i11) {
            this.hasNaviType = true;
            this.naviType_ = i11;
            return this;
        }

        public Option setPrefer(int i11) {
            this.hasPrefer = true;
            this.prefer_ = i11;
            return this;
        }

        public Option setRoutePlanNetMode(int i11) {
            this.hasRoutePlanNetMode = true;
            this.routePlanNetMode_ = i11;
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

        public Option setStrongWeakFlag(int i11) {
            this.hasStrongWeakFlag = true;
            this.strongWeakFlag_ = i11;
            return this;
        }

        public Option setSy(int i11) {
            this.hasSy = true;
            this.sy_ = i11;
            return this;
        }

        public Option setTotal(int i11) {
            this.hasTotal = true;
            this.total_ = i11;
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

        public String getEndBid(int i11) {
            return this.endBid_.get(i11);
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

        public FutureRouteEtaInfo getFutureRouteetaInfo(int i11) {
            return this.futureRouteetaInfo_.get(i11);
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

        public String getViaName(int i11) {
            return this.viaName_.get(i11);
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

        public Option setEnd(int i11, End end) {
            if (end == null) {
                return this;
            }
            this.end_.set(i11, end);
            return this;
        }

        public Option setFutureRouteetaInfo(int i11, FutureRouteEtaInfo futureRouteEtaInfo) {
            if (futureRouteEtaInfo == null) {
                return this;
            }
            this.futureRouteetaInfo_.set(i11, futureRouteEtaInfo);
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

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            int iM108324t;
            int iM108294K = 0;
            if (hasAvoidJam()) {
                iM108324t = CodedOutputStreamMicro.m108324t(1, getAvoidJam());
            } else {
                iM108324t = 0;
            }
            if (hasTotal()) {
                iM108324t += CodedOutputStreamMicro.m108324t(2, getTotal());
            }
            if (hasStartName()) {
                iM108324t += CodedOutputStreamMicro.m108293J(3, getStartName());
            }
            if (hasEndName()) {
                iM108324t += CodedOutputStreamMicro.m108293J(4, getEndName());
            }
            if (hasStart()) {
                iM108324t += CodedOutputStreamMicro.m108328x(5, getStart());
            }
            Iterator<End> it = getEndList().iterator();
            while (it.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(6, it.next());
            }
            if (hasSy()) {
                iM108324t += CodedOutputStreamMicro.m108324t(7, getSy());
            }
            if (hasPrefer()) {
                iM108324t += CodedOutputStreamMicro.m108324t(8, getPrefer());
            }
            Iterator<String> it2 = getViaNameList().iterator();
            int iM108294K2 = 0;
            while (it2.hasNext()) {
                iM108294K2 += CodedOutputStreamMicro.m108294K(it2.next());
            }
            int size = iM108324t + iM108294K2 + getViaNameList().size();
            if (hasRoutePlanNetMode()) {
                size += CodedOutputStreamMicro.m108324t(10, getRoutePlanNetMode());
            }
            if (hasLocalInfoUrl()) {
                size += CodedOutputStreamMicro.m108328x(11, getLocalInfoUrl());
            }
            if (hasIsLongDistance()) {
                size += CodedOutputStreamMicro.m108324t(12, getIsLongDistance());
            }
            if (hasNaviType()) {
                size += CodedOutputStreamMicro.m108324t(13, getNaviType());
            }
            if (hasStartBid()) {
                size += CodedOutputStreamMicro.m108293J(14, getStartBid());
            }
            Iterator<String> it3 = getEndBidList().iterator();
            while (it3.hasNext()) {
                iM108294K += CodedOutputStreamMicro.m108294K(it3.next());
            }
            int size2 = size + iM108294K + getEndBidList().size();
            Iterator<FutureRouteEtaInfo> it4 = getFutureRouteetaInfoList().iterator();
            while (it4.hasNext()) {
                size2 += CodedOutputStreamMicro.m108328x(16, it4.next());
            }
            if (hasIsRcPredication()) {
                size2 += CodedOutputStreamMicro.m108324t(17, getIsRcPredication());
            }
            if (hasStrongWeakFlag()) {
                size2 += CodedOutputStreamMicro.m108324t(18, getStrongWeakFlag());
            }
            this.cachedSize = size2;
            return size2;
        }

        public Option setEndBid(int i11, String str) {
            str.getClass();
            this.endBid_.set(i11, str);
            return this;
        }

        public Option setViaName(int i11, String str) {
            str.getClass();
            this.viaName_.set(i11, str);
            return this;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasAvoidJam()) {
                codedOutputStreamMicro.m108373r0(1, getAvoidJam());
            }
            if (hasTotal()) {
                codedOutputStreamMicro.m108373r0(2, getTotal());
            }
            if (hasStartName()) {
                codedOutputStreamMicro.m108344N0(3, getStartName());
            }
            if (hasEndName()) {
                codedOutputStreamMicro.m108344N0(4, getEndName());
            }
            if (hasStart()) {
                codedOutputStreamMicro.m108377v0(5, getStart());
            }
            Iterator<End> it = getEndList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.m108377v0(6, it.next());
            }
            if (hasSy()) {
                codedOutputStreamMicro.m108373r0(7, getSy());
            }
            if (hasPrefer()) {
                codedOutputStreamMicro.m108373r0(8, getPrefer());
            }
            Iterator<String> it2 = getViaNameList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.m108344N0(9, it2.next());
            }
            if (hasRoutePlanNetMode()) {
                codedOutputStreamMicro.m108373r0(10, getRoutePlanNetMode());
            }
            if (hasLocalInfoUrl()) {
                codedOutputStreamMicro.m108377v0(11, getLocalInfoUrl());
            }
            if (hasIsLongDistance()) {
                codedOutputStreamMicro.m108373r0(12, getIsLongDistance());
            }
            if (hasNaviType()) {
                codedOutputStreamMicro.m108373r0(13, getNaviType());
            }
            if (hasStartBid()) {
                codedOutputStreamMicro.m108344N0(14, getStartBid());
            }
            Iterator<String> it3 = getEndBidList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.m108344N0(15, it3.next());
            }
            Iterator<FutureRouteEtaInfo> it4 = getFutureRouteetaInfoList().iterator();
            while (it4.hasNext()) {
                codedOutputStreamMicro.m108377v0(16, it4.next());
            }
            if (hasIsRcPredication()) {
                codedOutputStreamMicro.m108373r0(17, getIsRcPredication());
            }
            if (hasStrongWeakFlag()) {
                codedOutputStreamMicro.m108373r0(18, getStrongWeakFlag());
            }
        }
    }

    public static Cars parseFrom(C32310b c32310b) throws IOException {
        return new Cars().mergeFrom(c32310b);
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

    @Override // cx.AbstractC32311c
    public Cars mergeFrom(C32310b c32310b) throws IOException {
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
                Content content = new Content();
                c32310b.m131724u(content);
                setContent(content);
            } else if (iM131698H == 26) {
                setTest(c32310b.m131697G());
            } else if (!parseUnknownField(c32310b, iM131698H)) {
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

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108293J;
        if (hasOption()) {
            iM108293J = CodedOutputStreamMicro.m108328x(1, getOption());
        } else {
            iM108293J = 0;
        }
        if (hasContent()) {
            iM108293J += CodedOutputStreamMicro.m108328x(2, getContent());
        }
        if (hasTest()) {
            iM108293J += CodedOutputStreamMicro.m108293J(3, getTest());
        }
        this.cachedSize = iM108293J;
        return iM108293J;
    }

    public final boolean isInitialized() {
        if (hasContent() && !getContent().isInitialized()) {
            return false;
        }
        return true;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasOption()) {
            codedOutputStreamMicro.m108377v0(1, getOption());
        }
        if (hasContent()) {
            codedOutputStreamMicro.m108377v0(2, getContent());
        }
        if (hasTest()) {
            codedOutputStreamMicro.m108344N0(3, getTest());
        }
    }
}
