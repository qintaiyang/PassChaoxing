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
public final class IndoorNavi extends AbstractC32311c {
    public static final int OPTION_FIELD_NUMBER = 1;
    public static final int ROUTES_FIELD_NUMBER = 2;
    private boolean hasOption;
    private Option option_ = null;
    private List<Routes> routes_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static final class Option extends AbstractC32311c {
        public static final int ERROR_FIELD_NUMBER = 1;
        public static final int TIPS_INFO_FIELD_NUMBER = 4;
        public static final int TOTAL_FIELD_NUMBER = 2;
        public static final int TYPE_FIELD_NUMBER = 3;
        private boolean hasError;
        private boolean hasTotal;
        private boolean hasType;
        private int error_ = 0;
        private int total_ = 0;
        private int type_ = 0;
        private List<TipsInfo> tipsInfo_ = Collections.EMPTY_LIST;
        private int cachedSize = -1;

        public static final class TipsInfo extends AbstractC32311c {
            public static final int BUTTONS_FIELD_NUMBER = 2;
            public static final int TIPS_TEXT_FIELD_NUMBER = 1;
            private boolean hasTipsText;
            private String tipsText_ = "";
            private List<ButtonInfo> buttons_ = Collections.EMPTY_LIST;
            private int cachedSize = -1;

            public static final class ButtonInfo extends AbstractC32311c {
                public static final int BUTTON_LOC_FIELD_NUMBER = 1;
                public static final int BUTTON_PARAVAL_FIELD_NUMBER = 2;
                public static final int BUTTON_STATUS_FIELD_NUMBER = 4;
                public static final int BUTTON_TEXT_FIELD_NUMBER = 3;
                private boolean hasButtonLoc;
                private boolean hasButtonParaval;
                private boolean hasButtonStatus;
                private boolean hasButtonText;
                private int buttonLoc_ = 0;
                private int buttonParaval_ = 0;
                private String buttonText_ = "";
                private int buttonStatus_ = 0;
                private int cachedSize = -1;

                public static ButtonInfo parseFrom(C32310b c32310b) throws IOException {
                    return new ButtonInfo().mergeFrom(c32310b);
                }

                public ButtonInfo clearButtonLoc() {
                    this.hasButtonLoc = false;
                    this.buttonLoc_ = 0;
                    return this;
                }

                public ButtonInfo clearButtonParaval() {
                    this.hasButtonParaval = false;
                    this.buttonParaval_ = 0;
                    return this;
                }

                public ButtonInfo clearButtonStatus() {
                    this.hasButtonStatus = false;
                    this.buttonStatus_ = 0;
                    return this;
                }

                public ButtonInfo clearButtonText() {
                    this.hasButtonText = false;
                    this.buttonText_ = "";
                    return this;
                }

                public final boolean isInitialized() {
                    return true;
                }

                @Override // cx.AbstractC32311c
                public ButtonInfo mergeFrom(C32310b c32310b) throws IOException {
                    while (true) {
                        int iM131698H = c32310b.m131698H();
                        if (iM131698H == 0) {
                            break;
                        }
                        if (iM131698H == 8) {
                            setButtonLoc(c32310b.m131722s());
                        } else if (iM131698H == 16) {
                            setButtonParaval(c32310b.m131722s());
                        } else if (iM131698H == 26) {
                            setButtonText(c32310b.m131697G());
                        } else if (iM131698H == 32) {
                            setButtonStatus(c32310b.m131722s());
                        } else if (!parseUnknownField(c32310b, iM131698H)) {
                            break;
                        }
                    }
                    return this;
                }

                public ButtonInfo setButtonLoc(int i11) {
                    this.hasButtonLoc = true;
                    this.buttonLoc_ = i11;
                    return this;
                }

                public ButtonInfo setButtonParaval(int i11) {
                    this.hasButtonParaval = true;
                    this.buttonParaval_ = i11;
                    return this;
                }

                public ButtonInfo setButtonStatus(int i11) {
                    this.hasButtonStatus = true;
                    this.buttonStatus_ = i11;
                    return this;
                }

                public ButtonInfo setButtonText(String str) {
                    this.hasButtonText = true;
                    this.buttonText_ = str;
                    return this;
                }

                public static ButtonInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (ButtonInfo) new ButtonInfo().mergeFrom(bArr);
                }

                public int getButtonLoc() {
                    return this.buttonLoc_;
                }

                public int getButtonParaval() {
                    return this.buttonParaval_;
                }

                public int getButtonStatus() {
                    return this.buttonStatus_;
                }

                public String getButtonText() {
                    return this.buttonText_;
                }

                @Override // cx.AbstractC32311c
                public int getCachedSize() {
                    if (this.cachedSize < 0) {
                        getSerializedSize();
                    }
                    return this.cachedSize;
                }

                public boolean hasButtonLoc() {
                    return this.hasButtonLoc;
                }

                public boolean hasButtonParaval() {
                    return this.hasButtonParaval;
                }

                public boolean hasButtonStatus() {
                    return this.hasButtonStatus;
                }

                public boolean hasButtonText() {
                    return this.hasButtonText;
                }

                public final ButtonInfo clear() {
                    clearButtonLoc();
                    clearButtonParaval();
                    clearButtonText();
                    clearButtonStatus();
                    this.cachedSize = -1;
                    return this;
                }

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int iM108324t;
                    if (hasButtonLoc()) {
                        iM108324t = CodedOutputStreamMicro.m108324t(1, getButtonLoc());
                    } else {
                        iM108324t = 0;
                    }
                    if (hasButtonParaval()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(2, getButtonParaval());
                    }
                    if (hasButtonText()) {
                        iM108324t += CodedOutputStreamMicro.m108293J(3, getButtonText());
                    }
                    if (hasButtonStatus()) {
                        iM108324t += CodedOutputStreamMicro.m108324t(4, getButtonStatus());
                    }
                    this.cachedSize = iM108324t;
                    return iM108324t;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    if (hasButtonLoc()) {
                        codedOutputStreamMicro.m108373r0(1, getButtonLoc());
                    }
                    if (hasButtonParaval()) {
                        codedOutputStreamMicro.m108373r0(2, getButtonParaval());
                    }
                    if (hasButtonText()) {
                        codedOutputStreamMicro.m108344N0(3, getButtonText());
                    }
                    if (hasButtonStatus()) {
                        codedOutputStreamMicro.m108373r0(4, getButtonStatus());
                    }
                }
            }

            public static TipsInfo parseFrom(C32310b c32310b) throws IOException {
                return new TipsInfo().mergeFrom(c32310b);
            }

            public TipsInfo clearTipsText() {
                this.hasTipsText = false;
                this.tipsText_ = "";
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            @Override // cx.AbstractC32311c
            public TipsInfo mergeFrom(C32310b c32310b) throws IOException {
                while (true) {
                    int iM131698H = c32310b.m131698H();
                    if (iM131698H == 0) {
                        break;
                    }
                    if (iM131698H == 10) {
                        setTipsText(c32310b.m131697G());
                    } else if (iM131698H == 18) {
                        ButtonInfo buttonInfo = new ButtonInfo();
                        c32310b.m131724u(buttonInfo);
                        addButtons(buttonInfo);
                    } else if (!parseUnknownField(c32310b, iM131698H)) {
                        break;
                    }
                }
                return this;
            }

            public TipsInfo setTipsText(String str) {
                this.hasTipsText = true;
                this.tipsText_ = str;
                return this;
            }

            public static TipsInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (TipsInfo) new TipsInfo().mergeFrom(bArr);
            }

            public TipsInfo addButtons(ButtonInfo buttonInfo) {
                if (buttonInfo == null) {
                    return this;
                }
                if (this.buttons_.isEmpty()) {
                    this.buttons_ = new ArrayList();
                }
                this.buttons_.add(buttonInfo);
                return this;
            }

            public TipsInfo clearButtons() {
                this.buttons_ = Collections.EMPTY_LIST;
                return this;
            }

            public ButtonInfo getButtons(int i11) {
                return this.buttons_.get(i11);
            }

            public int getButtonsCount() {
                return this.buttons_.size();
            }

            public List<ButtonInfo> getButtonsList() {
                return this.buttons_;
            }

            @Override // cx.AbstractC32311c
            public int getCachedSize() {
                if (this.cachedSize < 0) {
                    getSerializedSize();
                }
                return this.cachedSize;
            }

            public String getTipsText() {
                return this.tipsText_;
            }

            public boolean hasTipsText() {
                return this.hasTipsText;
            }

            public TipsInfo setButtons(int i11, ButtonInfo buttonInfo) {
                if (buttonInfo == null) {
                    return this;
                }
                this.buttons_.set(i11, buttonInfo);
                return this;
            }

            public final TipsInfo clear() {
                clearTipsText();
                clearButtons();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int iM108328x;
                if (hasTipsText()) {
                    iM108328x = CodedOutputStreamMicro.m108293J(1, getTipsText());
                } else {
                    iM108328x = 0;
                }
                Iterator<ButtonInfo> it = getButtonsList().iterator();
                while (it.hasNext()) {
                    iM108328x += CodedOutputStreamMicro.m108328x(2, it.next());
                }
                this.cachedSize = iM108328x;
                return iM108328x;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                if (hasTipsText()) {
                    codedOutputStreamMicro.m108344N0(1, getTipsText());
                }
                Iterator<ButtonInfo> it = getButtonsList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108377v0(2, it.next());
                }
            }
        }

        public static Option parseFrom(C32310b c32310b) throws IOException {
            return new Option().mergeFrom(c32310b);
        }

        public Option clearError() {
            this.hasError = false;
            this.error_ = 0;
            return this;
        }

        public Option clearTotal() {
            this.hasTotal = false;
            this.total_ = 0;
            return this;
        }

        public Option clearType() {
            this.hasType = false;
            this.type_ = 0;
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
                if (iM131698H == 8) {
                    setError(c32310b.m131722s());
                } else if (iM131698H == 16) {
                    setTotal(c32310b.m131722s());
                } else if (iM131698H == 24) {
                    setType(c32310b.m131722s());
                } else if (iM131698H == 34) {
                    TipsInfo tipsInfo = new TipsInfo();
                    c32310b.m131724u(tipsInfo);
                    addTipsInfo(tipsInfo);
                } else if (!parseUnknownField(c32310b, iM131698H)) {
                    break;
                }
            }
            return this;
        }

        public Option setError(int i11) {
            this.hasError = true;
            this.error_ = i11;
            return this;
        }

        public Option setTotal(int i11) {
            this.hasTotal = true;
            this.total_ = i11;
            return this;
        }

        public Option setType(int i11) {
            this.hasType = true;
            this.type_ = i11;
            return this;
        }

        public static Option parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (Option) new Option().mergeFrom(bArr);
        }

        public Option addTipsInfo(TipsInfo tipsInfo) {
            if (tipsInfo == null) {
                return this;
            }
            if (this.tipsInfo_.isEmpty()) {
                this.tipsInfo_ = new ArrayList();
            }
            this.tipsInfo_.add(tipsInfo);
            return this;
        }

        public Option clearTipsInfo() {
            this.tipsInfo_ = Collections.EMPTY_LIST;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getCachedSize() {
            if (this.cachedSize < 0) {
                getSerializedSize();
            }
            return this.cachedSize;
        }

        public int getError() {
            return this.error_;
        }

        public TipsInfo getTipsInfo(int i11) {
            return this.tipsInfo_.get(i11);
        }

        public int getTipsInfoCount() {
            return this.tipsInfo_.size();
        }

        public List<TipsInfo> getTipsInfoList() {
            return this.tipsInfo_;
        }

        public int getTotal() {
            return this.total_;
        }

        public int getType() {
            return this.type_;
        }

        public boolean hasError() {
            return this.hasError;
        }

        public boolean hasTotal() {
            return this.hasTotal;
        }

        public boolean hasType() {
            return this.hasType;
        }

        public Option setTipsInfo(int i11, TipsInfo tipsInfo) {
            if (tipsInfo == null) {
                return this;
            }
            this.tipsInfo_.set(i11, tipsInfo);
            return this;
        }

        public final Option clear() {
            clearError();
            clearTotal();
            clearType();
            clearTipsInfo();
            this.cachedSize = -1;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            int iM108328x;
            if (hasError()) {
                iM108328x = CodedOutputStreamMicro.m108324t(1, getError());
            } else {
                iM108328x = 0;
            }
            if (hasTotal()) {
                iM108328x += CodedOutputStreamMicro.m108324t(2, getTotal());
            }
            if (hasType()) {
                iM108328x += CodedOutputStreamMicro.m108324t(3, getType());
            }
            Iterator<TipsInfo> it = getTipsInfoList().iterator();
            while (it.hasNext()) {
                iM108328x += CodedOutputStreamMicro.m108328x(4, it.next());
            }
            this.cachedSize = iM108328x;
            return iM108328x;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasError()) {
                codedOutputStreamMicro.m108373r0(1, getError());
            }
            if (hasTotal()) {
                codedOutputStreamMicro.m108373r0(2, getTotal());
            }
            if (hasType()) {
                codedOutputStreamMicro.m108373r0(3, getType());
            }
            Iterator<TipsInfo> it = getTipsInfoList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.m108377v0(4, it.next());
            }
        }
    }

    public static final class Routes extends AbstractC32311c {
        public static final int DISTANCE_FIELD_NUMBER = 1;
        public static final int DURATION_FIELD_NUMBER = 2;
        public static final int FACILITY_TYPE_FIELD_NUMBER = 7;
        public static final int LEGS_FIELD_NUMBER = 3;
        public static final int LOC_LEVEL_FIELD_NUMBER = 4;
        public static final int MBR_LEFTDOWN_LOCATION_FIELD_NUMBER = 5;
        public static final int MBR_RIGHTUP_LOCATION_FIELD_NUMBER = 6;
        private int cachedSize;
        private int distance_ = 0;
        private int duration_ = 0;
        private int facilityType_;
        private boolean hasDistance;
        private boolean hasDuration;
        private boolean hasFacilityType;
        private boolean hasLocLevel;
        private List<Legs> legs_;
        private int locLevel_;
        private List<Integer> mbrLeftdownLocation_;
        private List<Integer> mbrRightupLocation_;

        public static final class Legs extends AbstractC32311c {
            public static final int DISTANCE_FIELD_NUMBER = 3;
            public static final int DURATION_FIELD_NUMBER = 4;
            public static final int SEND_LOCATION_FIELD_NUMBER = 2;
            public static final int SSTART_LOCATION_FIELD_NUMBER = 1;
            public static final int STEPS_FIELD_NUMBER = 5;
            private int cachedSize;
            private int distance_;
            private int duration_;
            private boolean hasDistance;
            private boolean hasDuration;
            private List<Double> sendLocation_;
            private List<Double> sstartLocation_;
            private List<Steps> steps_;

            public static final class Steps extends AbstractC32311c {
                public static final int BUILDINGID_FIELD_NUMBER = 10;
                public static final int BUILDINGNAME_FIELD_NUMBER = 11;
                public static final int DISTANCE_FIELD_NUMBER = 3;
                public static final int DURATION_FIELD_NUMBER = 4;
                public static final int FLOORID_FIELD_NUMBER = 7;
                public static final int INDOORTURNTYPE_FIELD_NUMBER = 12;
                public static final int INSTRUCTIONS_FIELD_NUMBER = 5;
                public static final int POIS_FIELD_NUMBER = 9;
                public static final int SEND_LOCATION_FIELD_NUMBER = 2;
                public static final int SPATH_FIELD_NUMBER = 8;
                public static final int SSTART_LOCATION_FIELD_NUMBER = 1;
                public static final int TYPE_FIELD_NUMBER = 6;
                public static final int YAW_INFO_FIELD_NUMBER = 13;
                private String buildingid_;
                private String buildingname_;
                private int cachedSize;
                private int distance_;
                private int duration_;
                private String floorid_;
                private boolean hasBuildingid;
                private boolean hasBuildingname;
                private boolean hasDistance;
                private boolean hasDuration;
                private boolean hasFloorid;
                private boolean hasInstructions;
                private boolean hasType;
                private List<IndoorTurnType> indoorturntype_;
                private String instructions_;
                private List<Pois> pois_;
                private List<Double> sendLocation_;
                private List<Double> spath_;
                private List<Double> sstartLocation_;
                private int type_;
                private List<YawInfo> yawInfo_;

                public static final class IndoorTurnType extends AbstractC32311c {
                    public static final int SPATH_INDEX_FIELD_NUMBER = 1;
                    public static final int TURN_TYPE_FIELD_NUMBER = 2;
                    private boolean hasSpathIndex;
                    private boolean hasTurnType;
                    private int spathIndex_ = 0;
                    private int turnType_ = 0;
                    private int cachedSize = -1;

                    public static IndoorTurnType parseFrom(C32310b c32310b) throws IOException {
                        return new IndoorTurnType().mergeFrom(c32310b);
                    }

                    public IndoorTurnType clearSpathIndex() {
                        this.hasSpathIndex = false;
                        this.spathIndex_ = 0;
                        return this;
                    }

                    public IndoorTurnType clearTurnType() {
                        this.hasTurnType = false;
                        this.turnType_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    @Override // cx.AbstractC32311c
                    public IndoorTurnType mergeFrom(C32310b c32310b) throws IOException {
                        while (true) {
                            int iM131698H = c32310b.m131698H();
                            if (iM131698H == 0) {
                                break;
                            }
                            if (iM131698H == 8) {
                                setSpathIndex(c32310b.m131722s());
                            } else if (iM131698H == 16) {
                                setTurnType(c32310b.m131722s());
                            } else if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public IndoorTurnType setSpathIndex(int i11) {
                        this.hasSpathIndex = true;
                        this.spathIndex_ = i11;
                        return this;
                    }

                    public IndoorTurnType setTurnType(int i11) {
                        this.hasTurnType = true;
                        this.turnType_ = i11;
                        return this;
                    }

                    public static IndoorTurnType parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (IndoorTurnType) new IndoorTurnType().mergeFrom(bArr);
                    }

                    @Override // cx.AbstractC32311c
                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getSpathIndex() {
                        return this.spathIndex_;
                    }

                    public int getTurnType() {
                        return this.turnType_;
                    }

                    public boolean hasSpathIndex() {
                        return this.hasSpathIndex;
                    }

                    public boolean hasTurnType() {
                        return this.hasTurnType;
                    }

                    public final IndoorTurnType clear() {
                        clearSpathIndex();
                        clearTurnType();
                        this.cachedSize = -1;
                        return this;
                    }

                    @Override // cx.AbstractC32311c
                    public int getSerializedSize() {
                        int iM108324t;
                        if (hasSpathIndex()) {
                            iM108324t = CodedOutputStreamMicro.m108324t(1, getSpathIndex());
                        } else {
                            iM108324t = 0;
                        }
                        if (hasTurnType()) {
                            iM108324t += CodedOutputStreamMicro.m108324t(2, getTurnType());
                        }
                        this.cachedSize = iM108324t;
                        return iM108324t;
                    }

                    @Override // cx.AbstractC32311c
                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasSpathIndex()) {
                            codedOutputStreamMicro.m108373r0(1, getSpathIndex());
                        }
                        if (hasTurnType()) {
                            codedOutputStreamMicro.m108373r0(2, getTurnType());
                        }
                    }
                }

                public static final class Pois extends AbstractC32311c {
                    public static final int BID_FIELD_NUMBER = 5;
                    public static final int CONNDIS_FROM_S_FIELD_NUMBER = 8;
                    public static final int DETAIL_FIELD_NUMBER = 4;
                    public static final int INDEX_CONN_POI_FIELD_NUMBER = 7;
                    public static final int LOCATION_FIELD_NUMBER = 3;
                    public static final int NAME_FIELD_NUMBER = 1;
                    public static final int STYLEID_FIELD_NUMBER = 6;
                    public static final int TYPE_FIELD_NUMBER = 2;
                    private boolean hasBid;
                    private boolean hasConndisFromS;
                    private boolean hasDetail;
                    private boolean hasIndexConnPoi;
                    private boolean hasName;
                    private boolean hasStyleid;
                    private boolean hasType;
                    private String name_ = "";
                    private int type_ = 0;
                    private List<Double> location_ = Collections.EMPTY_LIST;
                    private String detail_ = "";
                    private String bid_ = "";
                    private String styleid_ = "";
                    private int indexConnPoi_ = 0;
                    private int conndisFromS_ = 0;
                    private int cachedSize = -1;

                    public static Pois parseFrom(C32310b c32310b) throws IOException {
                        return new Pois().mergeFrom(c32310b);
                    }

                    public Pois clearBid() {
                        this.hasBid = false;
                        this.bid_ = "";
                        return this;
                    }

                    public Pois clearConndisFromS() {
                        this.hasConndisFromS = false;
                        this.conndisFromS_ = 0;
                        return this;
                    }

                    public Pois clearDetail() {
                        this.hasDetail = false;
                        this.detail_ = "";
                        return this;
                    }

                    public Pois clearIndexConnPoi() {
                        this.hasIndexConnPoi = false;
                        this.indexConnPoi_ = 0;
                        return this;
                    }

                    public Pois clearName() {
                        this.hasName = false;
                        this.name_ = "";
                        return this;
                    }

                    public Pois clearStyleid() {
                        this.hasStyleid = false;
                        this.styleid_ = "";
                        return this;
                    }

                    public Pois clearType() {
                        this.hasType = false;
                        this.type_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    @Override // cx.AbstractC32311c
                    public Pois mergeFrom(C32310b c32310b) throws IOException {
                        while (true) {
                            int iM131698H = c32310b.m131698H();
                            if (iM131698H == 0) {
                                break;
                            }
                            if (iM131698H == 10) {
                                setName(c32310b.m131697G());
                            } else if (iM131698H == 16) {
                                setType(c32310b.m131722s());
                            } else if (iM131698H == 25) {
                                addLocation(c32310b.m131716m());
                            } else if (iM131698H == 34) {
                                setDetail(c32310b.m131697G());
                            } else if (iM131698H == 42) {
                                setBid(c32310b.m131697G());
                            } else if (iM131698H == 50) {
                                setStyleid(c32310b.m131697G());
                            } else if (iM131698H == 56) {
                                setIndexConnPoi(c32310b.m131722s());
                            } else if (iM131698H == 64) {
                                setConndisFromS(c32310b.m131722s());
                            } else if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public Pois setBid(String str) {
                        this.hasBid = true;
                        this.bid_ = str;
                        return this;
                    }

                    public Pois setConndisFromS(int i11) {
                        this.hasConndisFromS = true;
                        this.conndisFromS_ = i11;
                        return this;
                    }

                    public Pois setDetail(String str) {
                        this.hasDetail = true;
                        this.detail_ = str;
                        return this;
                    }

                    public Pois setIndexConnPoi(int i11) {
                        this.hasIndexConnPoi = true;
                        this.indexConnPoi_ = i11;
                        return this;
                    }

                    public Pois setName(String str) {
                        this.hasName = true;
                        this.name_ = str;
                        return this;
                    }

                    public Pois setStyleid(String str) {
                        this.hasStyleid = true;
                        this.styleid_ = str;
                        return this;
                    }

                    public Pois setType(int i11) {
                        this.hasType = true;
                        this.type_ = i11;
                        return this;
                    }

                    public static Pois parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (Pois) new Pois().mergeFrom(bArr);
                    }

                    public Pois addLocation(double d11) {
                        if (this.location_.isEmpty()) {
                            this.location_ = new ArrayList();
                        }
                        this.location_.add(Double.valueOf(d11));
                        return this;
                    }

                    public Pois clearLocation() {
                        this.location_ = Collections.EMPTY_LIST;
                        return this;
                    }

                    public String getBid() {
                        return this.bid_;
                    }

                    @Override // cx.AbstractC32311c
                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getConndisFromS() {
                        return this.conndisFromS_;
                    }

                    public String getDetail() {
                        return this.detail_;
                    }

                    public int getIndexConnPoi() {
                        return this.indexConnPoi_;
                    }

                    public double getLocation(int i11) {
                        return this.location_.get(i11).doubleValue();
                    }

                    public int getLocationCount() {
                        return this.location_.size();
                    }

                    public List<Double> getLocationList() {
                        return this.location_;
                    }

                    public String getName() {
                        return this.name_;
                    }

                    public String getStyleid() {
                        return this.styleid_;
                    }

                    public int getType() {
                        return this.type_;
                    }

                    public boolean hasBid() {
                        return this.hasBid;
                    }

                    public boolean hasConndisFromS() {
                        return this.hasConndisFromS;
                    }

                    public boolean hasDetail() {
                        return this.hasDetail;
                    }

                    public boolean hasIndexConnPoi() {
                        return this.hasIndexConnPoi;
                    }

                    public boolean hasName() {
                        return this.hasName;
                    }

                    public boolean hasStyleid() {
                        return this.hasStyleid;
                    }

                    public boolean hasType() {
                        return this.hasType;
                    }

                    public Pois setLocation(int i11, double d11) {
                        this.location_.set(i11, Double.valueOf(d11));
                        return this;
                    }

                    public final Pois clear() {
                        clearName();
                        clearType();
                        clearLocation();
                        clearDetail();
                        clearBid();
                        clearStyleid();
                        clearIndexConnPoi();
                        clearConndisFromS();
                        this.cachedSize = -1;
                        return this;
                    }

                    @Override // cx.AbstractC32311c
                    public int getSerializedSize() {
                        int iM108324t;
                        if (hasName()) {
                            iM108324t = CodedOutputStreamMicro.m108293J(1, getName());
                        } else {
                            iM108324t = 0;
                        }
                        if (hasType()) {
                            iM108324t += CodedOutputStreamMicro.m108324t(2, getType());
                        }
                        int size = iM108324t + (getLocationList().size() * 8) + getLocationList().size();
                        if (hasDetail()) {
                            size += CodedOutputStreamMicro.m108293J(4, getDetail());
                        }
                        if (hasBid()) {
                            size += CodedOutputStreamMicro.m108293J(5, getBid());
                        }
                        if (hasStyleid()) {
                            size += CodedOutputStreamMicro.m108293J(6, getStyleid());
                        }
                        if (hasIndexConnPoi()) {
                            size += CodedOutputStreamMicro.m108324t(7, getIndexConnPoi());
                        }
                        if (hasConndisFromS()) {
                            size += CodedOutputStreamMicro.m108324t(8, getConndisFromS());
                        }
                        this.cachedSize = size;
                        return size;
                    }

                    @Override // cx.AbstractC32311c
                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasName()) {
                            codedOutputStreamMicro.m108344N0(1, getName());
                        }
                        if (hasType()) {
                            codedOutputStreamMicro.m108373r0(2, getType());
                        }
                        Iterator<Double> it = getLocationList().iterator();
                        while (it.hasNext()) {
                            codedOutputStreamMicro.m108361f0(3, it.next().doubleValue());
                        }
                        if (hasDetail()) {
                            codedOutputStreamMicro.m108344N0(4, getDetail());
                        }
                        if (hasBid()) {
                            codedOutputStreamMicro.m108344N0(5, getBid());
                        }
                        if (hasStyleid()) {
                            codedOutputStreamMicro.m108344N0(6, getStyleid());
                        }
                        if (hasIndexConnPoi()) {
                            codedOutputStreamMicro.m108373r0(7, getIndexConnPoi());
                        }
                        if (hasConndisFromS()) {
                            codedOutputStreamMicro.m108373r0(8, getConndisFromS());
                        }
                    }
                }

                public static final class YawInfo extends AbstractC32311c {
                    public static final int END_SPATH_INDEX_FIELD_NUMBER = 2;
                    public static final int START_SPATH_INDEX_FIELD_NUMBER = 1;
                    public static final int YAW_THRESHOLD_FIELD_NUMBER = 3;
                    private boolean hasEndSpathIndex;
                    private boolean hasStartSpathIndex;
                    private boolean hasYawThreshold;
                    private int startSpathIndex_ = 0;
                    private int endSpathIndex_ = 0;
                    private int yawThreshold_ = 0;
                    private int cachedSize = -1;

                    public static YawInfo parseFrom(C32310b c32310b) throws IOException {
                        return new YawInfo().mergeFrom(c32310b);
                    }

                    public YawInfo clearEndSpathIndex() {
                        this.hasEndSpathIndex = false;
                        this.endSpathIndex_ = 0;
                        return this;
                    }

                    public YawInfo clearStartSpathIndex() {
                        this.hasStartSpathIndex = false;
                        this.startSpathIndex_ = 0;
                        return this;
                    }

                    public YawInfo clearYawThreshold() {
                        this.hasYawThreshold = false;
                        this.yawThreshold_ = 0;
                        return this;
                    }

                    public final boolean isInitialized() {
                        return true;
                    }

                    @Override // cx.AbstractC32311c
                    public YawInfo mergeFrom(C32310b c32310b) throws IOException {
                        while (true) {
                            int iM131698H = c32310b.m131698H();
                            if (iM131698H == 0) {
                                break;
                            }
                            if (iM131698H == 8) {
                                setStartSpathIndex(c32310b.m131722s());
                            } else if (iM131698H == 16) {
                                setEndSpathIndex(c32310b.m131722s());
                            } else if (iM131698H == 24) {
                                setYawThreshold(c32310b.m131722s());
                            } else if (!parseUnknownField(c32310b, iM131698H)) {
                                break;
                            }
                        }
                        return this;
                    }

                    public YawInfo setEndSpathIndex(int i11) {
                        this.hasEndSpathIndex = true;
                        this.endSpathIndex_ = i11;
                        return this;
                    }

                    public YawInfo setStartSpathIndex(int i11) {
                        this.hasStartSpathIndex = true;
                        this.startSpathIndex_ = i11;
                        return this;
                    }

                    public YawInfo setYawThreshold(int i11) {
                        this.hasYawThreshold = true;
                        this.yawThreshold_ = i11;
                        return this;
                    }

                    public static YawInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                        return (YawInfo) new YawInfo().mergeFrom(bArr);
                    }

                    @Override // cx.AbstractC32311c
                    public int getCachedSize() {
                        if (this.cachedSize < 0) {
                            getSerializedSize();
                        }
                        return this.cachedSize;
                    }

                    public int getEndSpathIndex() {
                        return this.endSpathIndex_;
                    }

                    public int getStartSpathIndex() {
                        return this.startSpathIndex_;
                    }

                    public int getYawThreshold() {
                        return this.yawThreshold_;
                    }

                    public boolean hasEndSpathIndex() {
                        return this.hasEndSpathIndex;
                    }

                    public boolean hasStartSpathIndex() {
                        return this.hasStartSpathIndex;
                    }

                    public boolean hasYawThreshold() {
                        return this.hasYawThreshold;
                    }

                    public final YawInfo clear() {
                        clearStartSpathIndex();
                        clearEndSpathIndex();
                        clearYawThreshold();
                        this.cachedSize = -1;
                        return this;
                    }

                    @Override // cx.AbstractC32311c
                    public int getSerializedSize() {
                        int iM108324t;
                        if (hasStartSpathIndex()) {
                            iM108324t = CodedOutputStreamMicro.m108324t(1, getStartSpathIndex());
                        } else {
                            iM108324t = 0;
                        }
                        if (hasEndSpathIndex()) {
                            iM108324t += CodedOutputStreamMicro.m108324t(2, getEndSpathIndex());
                        }
                        if (hasYawThreshold()) {
                            iM108324t += CodedOutputStreamMicro.m108324t(3, getYawThreshold());
                        }
                        this.cachedSize = iM108324t;
                        return iM108324t;
                    }

                    @Override // cx.AbstractC32311c
                    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                        if (hasStartSpathIndex()) {
                            codedOutputStreamMicro.m108373r0(1, getStartSpathIndex());
                        }
                        if (hasEndSpathIndex()) {
                            codedOutputStreamMicro.m108373r0(2, getEndSpathIndex());
                        }
                        if (hasYawThreshold()) {
                            codedOutputStreamMicro.m108373r0(3, getYawThreshold());
                        }
                    }
                }

                public static Steps parseFrom(C32310b c32310b) throws IOException {
                    return new Steps().mergeFrom(c32310b);
                }

                public Steps clearBuildingid() {
                    this.hasBuildingid = false;
                    this.buildingid_ = "";
                    return this;
                }

                public Steps clearBuildingname() {
                    this.hasBuildingname = false;
                    this.buildingname_ = "";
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

                public Steps clearFloorid() {
                    this.hasFloorid = false;
                    this.floorid_ = "";
                    return this;
                }

                public Steps clearInstructions() {
                    this.hasInstructions = false;
                    this.instructions_ = "";
                    return this;
                }

                public Steps clearType() {
                    this.hasType = false;
                    this.type_ = 0;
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
                            case 9:
                                addSstartLocation(c32310b.m131716m());
                                break;
                            case 17:
                                addSendLocation(c32310b.m131716m());
                                break;
                            case 24:
                                setDistance(c32310b.m131722s());
                                break;
                            case 32:
                                setDuration(c32310b.m131722s());
                                break;
                            case 42:
                                setInstructions(c32310b.m131697G());
                                break;
                            case 48:
                                setType(c32310b.m131722s());
                                break;
                            case 58:
                                setFloorid(c32310b.m131697G());
                                break;
                            case 65:
                                addSpath(c32310b.m131716m());
                                break;
                            case 74:
                                Pois pois = new Pois();
                                c32310b.m131724u(pois);
                                addPois(pois);
                                break;
                            case 82:
                                setBuildingid(c32310b.m131697G());
                                break;
                            case 90:
                                setBuildingname(c32310b.m131697G());
                                break;
                            case 98:
                                IndoorTurnType indoorTurnType = new IndoorTurnType();
                                c32310b.m131724u(indoorTurnType);
                                addIndoorturntype(indoorTurnType);
                                break;
                            case 106:
                                YawInfo yawInfo = new YawInfo();
                                c32310b.m131724u(yawInfo);
                                addYawInfo(yawInfo);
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

                public Steps setBuildingid(String str) {
                    this.hasBuildingid = true;
                    this.buildingid_ = str;
                    return this;
                }

                public Steps setBuildingname(String str) {
                    this.hasBuildingname = true;
                    this.buildingname_ = str;
                    return this;
                }

                public Steps setDistance(int i11) {
                    this.hasDistance = true;
                    this.distance_ = i11;
                    return this;
                }

                public Steps setDuration(int i11) {
                    this.hasDuration = true;
                    this.duration_ = i11;
                    return this;
                }

                public Steps setFloorid(String str) {
                    this.hasFloorid = true;
                    this.floorid_ = str;
                    return this;
                }

                public Steps setInstructions(String str) {
                    this.hasInstructions = true;
                    this.instructions_ = str;
                    return this;
                }

                public Steps setType(int i11) {
                    this.hasType = true;
                    this.type_ = i11;
                    return this;
                }

                public static Steps parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                    return (Steps) new Steps().mergeFrom(bArr);
                }

                public Steps addIndoorturntype(IndoorTurnType indoorTurnType) {
                    if (indoorTurnType == null) {
                        return this;
                    }
                    if (this.indoorturntype_.isEmpty()) {
                        this.indoorturntype_ = new ArrayList();
                    }
                    this.indoorturntype_.add(indoorTurnType);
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

                public Steps addSendLocation(double d11) {
                    if (this.sendLocation_.isEmpty()) {
                        this.sendLocation_ = new ArrayList();
                    }
                    this.sendLocation_.add(Double.valueOf(d11));
                    return this;
                }

                public Steps addSpath(double d11) {
                    if (this.spath_.isEmpty()) {
                        this.spath_ = new ArrayList();
                    }
                    this.spath_.add(Double.valueOf(d11));
                    return this;
                }

                public Steps addSstartLocation(double d11) {
                    if (this.sstartLocation_.isEmpty()) {
                        this.sstartLocation_ = new ArrayList();
                    }
                    this.sstartLocation_.add(Double.valueOf(d11));
                    return this;
                }

                public Steps addYawInfo(YawInfo yawInfo) {
                    if (yawInfo == null) {
                        return this;
                    }
                    if (this.yawInfo_.isEmpty()) {
                        this.yawInfo_ = new ArrayList();
                    }
                    this.yawInfo_.add(yawInfo);
                    return this;
                }

                public Steps clearIndoorturntype() {
                    this.indoorturntype_ = Collections.EMPTY_LIST;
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

                public Steps clearSstartLocation() {
                    this.sstartLocation_ = Collections.EMPTY_LIST;
                    return this;
                }

                public Steps clearYawInfo() {
                    this.yawInfo_ = Collections.EMPTY_LIST;
                    return this;
                }

                public String getBuildingid() {
                    return this.buildingid_;
                }

                public String getBuildingname() {
                    return this.buildingname_;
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

                public String getFloorid() {
                    return this.floorid_;
                }

                public IndoorTurnType getIndoorturntype(int i11) {
                    return this.indoorturntype_.get(i11);
                }

                public int getIndoorturntypeCount() {
                    return this.indoorturntype_.size();
                }

                public List<IndoorTurnType> getIndoorturntypeList() {
                    return this.indoorturntype_;
                }

                public String getInstructions() {
                    return this.instructions_;
                }

                public Pois getPois(int i11) {
                    return this.pois_.get(i11);
                }

                public int getPoisCount() {
                    return this.pois_.size();
                }

                public List<Pois> getPoisList() {
                    return this.pois_;
                }

                public double getSendLocation(int i11) {
                    return this.sendLocation_.get(i11).doubleValue();
                }

                public int getSendLocationCount() {
                    return this.sendLocation_.size();
                }

                public List<Double> getSendLocationList() {
                    return this.sendLocation_;
                }

                public double getSpath(int i11) {
                    return this.spath_.get(i11).doubleValue();
                }

                public int getSpathCount() {
                    return this.spath_.size();
                }

                public List<Double> getSpathList() {
                    return this.spath_;
                }

                public double getSstartLocation(int i11) {
                    return this.sstartLocation_.get(i11).doubleValue();
                }

                public int getSstartLocationCount() {
                    return this.sstartLocation_.size();
                }

                public List<Double> getSstartLocationList() {
                    return this.sstartLocation_;
                }

                public int getType() {
                    return this.type_;
                }

                public YawInfo getYawInfo(int i11) {
                    return this.yawInfo_.get(i11);
                }

                public int getYawInfoCount() {
                    return this.yawInfo_.size();
                }

                public List<YawInfo> getYawInfoList() {
                    return this.yawInfo_;
                }

                public boolean hasBuildingid() {
                    return this.hasBuildingid;
                }

                public boolean hasBuildingname() {
                    return this.hasBuildingname;
                }

                public boolean hasDistance() {
                    return this.hasDistance;
                }

                public boolean hasDuration() {
                    return this.hasDuration;
                }

                public boolean hasFloorid() {
                    return this.hasFloorid;
                }

                public boolean hasInstructions() {
                    return this.hasInstructions;
                }

                public boolean hasType() {
                    return this.hasType;
                }

                public Steps setIndoorturntype(int i11, IndoorTurnType indoorTurnType) {
                    if (indoorTurnType == null) {
                        return this;
                    }
                    this.indoorturntype_.set(i11, indoorTurnType);
                    return this;
                }

                public Steps setPois(int i11, Pois pois) {
                    if (pois == null) {
                        return this;
                    }
                    this.pois_.set(i11, pois);
                    return this;
                }

                public Steps setSendLocation(int i11, double d11) {
                    this.sendLocation_.set(i11, Double.valueOf(d11));
                    return this;
                }

                public Steps setSpath(int i11, double d11) {
                    this.spath_.set(i11, Double.valueOf(d11));
                    return this;
                }

                public Steps setSstartLocation(int i11, double d11) {
                    this.sstartLocation_.set(i11, Double.valueOf(d11));
                    return this;
                }

                public Steps setYawInfo(int i11, YawInfo yawInfo) {
                    if (yawInfo == null) {
                        return this;
                    }
                    this.yawInfo_.set(i11, yawInfo);
                    return this;
                }

                public Steps() {
                    List list = Collections.EMPTY_LIST;
                    this.sstartLocation_ = list;
                    this.sendLocation_ = list;
                    this.distance_ = 0;
                    this.duration_ = 0;
                    this.instructions_ = "";
                    this.type_ = 0;
                    this.floorid_ = "";
                    this.spath_ = list;
                    this.pois_ = list;
                    this.buildingid_ = "";
                    this.buildingname_ = "";
                    this.indoorturntype_ = list;
                    this.yawInfo_ = list;
                    this.cachedSize = -1;
                }

                public final Steps clear() {
                    clearSstartLocation();
                    clearSendLocation();
                    clearDistance();
                    clearDuration();
                    clearInstructions();
                    clearType();
                    clearFloorid();
                    clearSpath();
                    clearPois();
                    clearBuildingid();
                    clearBuildingname();
                    clearIndoorturntype();
                    clearYawInfo();
                    this.cachedSize = -1;
                    return this;
                }

                @Override // cx.AbstractC32311c
                public int getSerializedSize() {
                    int size = (getSstartLocationList().size() * 8) + getSstartLocationList().size() + (getSendLocationList().size() * 8) + getSendLocationList().size();
                    if (hasDistance()) {
                        size += CodedOutputStreamMicro.m108324t(3, getDistance());
                    }
                    if (hasDuration()) {
                        size += CodedOutputStreamMicro.m108324t(4, getDuration());
                    }
                    if (hasInstructions()) {
                        size += CodedOutputStreamMicro.m108293J(5, getInstructions());
                    }
                    if (hasType()) {
                        size += CodedOutputStreamMicro.m108324t(6, getType());
                    }
                    if (hasFloorid()) {
                        size += CodedOutputStreamMicro.m108293J(7, getFloorid());
                    }
                    int size2 = size + (getSpathList().size() * 8) + getSpathList().size();
                    Iterator<Pois> it = getPoisList().iterator();
                    while (it.hasNext()) {
                        size2 += CodedOutputStreamMicro.m108328x(9, it.next());
                    }
                    if (hasBuildingid()) {
                        size2 += CodedOutputStreamMicro.m108293J(10, getBuildingid());
                    }
                    if (hasBuildingname()) {
                        size2 += CodedOutputStreamMicro.m108293J(11, getBuildingname());
                    }
                    Iterator<IndoorTurnType> it2 = getIndoorturntypeList().iterator();
                    while (it2.hasNext()) {
                        size2 += CodedOutputStreamMicro.m108328x(12, it2.next());
                    }
                    Iterator<YawInfo> it3 = getYawInfoList().iterator();
                    while (it3.hasNext()) {
                        size2 += CodedOutputStreamMicro.m108328x(13, it3.next());
                    }
                    this.cachedSize = size2;
                    return size2;
                }

                @Override // cx.AbstractC32311c
                public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                    Iterator<Double> it = getSstartLocationList().iterator();
                    while (it.hasNext()) {
                        codedOutputStreamMicro.m108361f0(1, it.next().doubleValue());
                    }
                    Iterator<Double> it2 = getSendLocationList().iterator();
                    while (it2.hasNext()) {
                        codedOutputStreamMicro.m108361f0(2, it2.next().doubleValue());
                    }
                    if (hasDistance()) {
                        codedOutputStreamMicro.m108373r0(3, getDistance());
                    }
                    if (hasDuration()) {
                        codedOutputStreamMicro.m108373r0(4, getDuration());
                    }
                    if (hasInstructions()) {
                        codedOutputStreamMicro.m108344N0(5, getInstructions());
                    }
                    if (hasType()) {
                        codedOutputStreamMicro.m108373r0(6, getType());
                    }
                    if (hasFloorid()) {
                        codedOutputStreamMicro.m108344N0(7, getFloorid());
                    }
                    Iterator<Double> it3 = getSpathList().iterator();
                    while (it3.hasNext()) {
                        codedOutputStreamMicro.m108361f0(8, it3.next().doubleValue());
                    }
                    Iterator<Pois> it4 = getPoisList().iterator();
                    while (it4.hasNext()) {
                        codedOutputStreamMicro.m108377v0(9, it4.next());
                    }
                    if (hasBuildingid()) {
                        codedOutputStreamMicro.m108344N0(10, getBuildingid());
                    }
                    if (hasBuildingname()) {
                        codedOutputStreamMicro.m108344N0(11, getBuildingname());
                    }
                    Iterator<IndoorTurnType> it5 = getIndoorturntypeList().iterator();
                    while (it5.hasNext()) {
                        codedOutputStreamMicro.m108377v0(12, it5.next());
                    }
                    Iterator<YawInfo> it6 = getYawInfoList().iterator();
                    while (it6.hasNext()) {
                        codedOutputStreamMicro.m108377v0(13, it6.next());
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
                    if (iM131698H == 9) {
                        addSstartLocation(c32310b.m131716m());
                    } else if (iM131698H == 17) {
                        addSendLocation(c32310b.m131716m());
                    } else if (iM131698H == 24) {
                        setDistance(c32310b.m131722s());
                    } else if (iM131698H == 32) {
                        setDuration(c32310b.m131722s());
                    } else if (iM131698H == 42) {
                        Steps steps = new Steps();
                        c32310b.m131724u(steps);
                        addSteps(steps);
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

            public static Legs parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
                return (Legs) new Legs().mergeFrom(bArr);
            }

            public Legs addSendLocation(double d11) {
                if (this.sendLocation_.isEmpty()) {
                    this.sendLocation_ = new ArrayList();
                }
                this.sendLocation_.add(Double.valueOf(d11));
                return this;
            }

            public Legs addSstartLocation(double d11) {
                if (this.sstartLocation_.isEmpty()) {
                    this.sstartLocation_ = new ArrayList();
                }
                this.sstartLocation_.add(Double.valueOf(d11));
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

            public double getSendLocation(int i11) {
                return this.sendLocation_.get(i11).doubleValue();
            }

            public int getSendLocationCount() {
                return this.sendLocation_.size();
            }

            public List<Double> getSendLocationList() {
                return this.sendLocation_;
            }

            public double getSstartLocation(int i11) {
                return this.sstartLocation_.get(i11).doubleValue();
            }

            public int getSstartLocationCount() {
                return this.sstartLocation_.size();
            }

            public List<Double> getSstartLocationList() {
                return this.sstartLocation_;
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

            public boolean hasDistance() {
                return this.hasDistance;
            }

            public boolean hasDuration() {
                return this.hasDuration;
            }

            public Legs setSendLocation(int i11, double d11) {
                this.sendLocation_.set(i11, Double.valueOf(d11));
                return this;
            }

            public Legs setSstartLocation(int i11, double d11) {
                this.sstartLocation_.set(i11, Double.valueOf(d11));
                return this;
            }

            public Legs setSteps(int i11, Steps steps) {
                if (steps == null) {
                    return this;
                }
                this.steps_.set(i11, steps);
                return this;
            }

            public Legs() {
                List list = Collections.EMPTY_LIST;
                this.sstartLocation_ = list;
                this.sendLocation_ = list;
                this.distance_ = 0;
                this.duration_ = 0;
                this.steps_ = list;
                this.cachedSize = -1;
            }

            public final Legs clear() {
                clearSstartLocation();
                clearSendLocation();
                clearDistance();
                clearDuration();
                clearSteps();
                this.cachedSize = -1;
                return this;
            }

            @Override // cx.AbstractC32311c
            public int getSerializedSize() {
                int size = (getSstartLocationList().size() * 8) + getSstartLocationList().size() + (getSendLocationList().size() * 8) + getSendLocationList().size();
                if (hasDistance()) {
                    size += CodedOutputStreamMicro.m108324t(3, getDistance());
                }
                if (hasDuration()) {
                    size += CodedOutputStreamMicro.m108324t(4, getDuration());
                }
                Iterator<Steps> it = getStepsList().iterator();
                while (it.hasNext()) {
                    size += CodedOutputStreamMicro.m108328x(5, it.next());
                }
                this.cachedSize = size;
                return size;
            }

            @Override // cx.AbstractC32311c
            public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
                Iterator<Double> it = getSstartLocationList().iterator();
                while (it.hasNext()) {
                    codedOutputStreamMicro.m108361f0(1, it.next().doubleValue());
                }
                Iterator<Double> it2 = getSendLocationList().iterator();
                while (it2.hasNext()) {
                    codedOutputStreamMicro.m108361f0(2, it2.next().doubleValue());
                }
                if (hasDistance()) {
                    codedOutputStreamMicro.m108373r0(3, getDistance());
                }
                if (hasDuration()) {
                    codedOutputStreamMicro.m108373r0(4, getDuration());
                }
                Iterator<Steps> it3 = getStepsList().iterator();
                while (it3.hasNext()) {
                    codedOutputStreamMicro.m108377v0(5, it3.next());
                }
            }
        }

        public static Routes parseFrom(C32310b c32310b) throws IOException {
            return new Routes().mergeFrom(c32310b);
        }

        public Routes clearDistance() {
            this.hasDistance = false;
            this.distance_ = 0;
            return this;
        }

        public Routes clearDuration() {
            this.hasDuration = false;
            this.duration_ = 0;
            return this;
        }

        public Routes clearFacilityType() {
            this.hasFacilityType = false;
            this.facilityType_ = 0;
            return this;
        }

        public Routes clearLocLevel() {
            this.hasLocLevel = false;
            this.locLevel_ = 0;
            return this;
        }

        public final boolean isInitialized() {
            return true;
        }

        @Override // cx.AbstractC32311c
        public Routes mergeFrom(C32310b c32310b) throws IOException {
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
                    Legs legs = new Legs();
                    c32310b.m131724u(legs);
                    addLegs(legs);
                } else if (iM131698H == 32) {
                    setLocLevel(c32310b.m131722s());
                } else if (iM131698H == 40) {
                    addMbrLeftdownLocation(c32310b.m131722s());
                } else if (iM131698H == 48) {
                    addMbrRightupLocation(c32310b.m131722s());
                } else if (iM131698H == 56) {
                    setFacilityType(c32310b.m131722s());
                } else if (!parseUnknownField(c32310b, iM131698H)) {
                    break;
                }
            }
            return this;
        }

        public Routes setDistance(int i11) {
            this.hasDistance = true;
            this.distance_ = i11;
            return this;
        }

        public Routes setDuration(int i11) {
            this.hasDuration = true;
            this.duration_ = i11;
            return this;
        }

        public Routes setFacilityType(int i11) {
            this.hasFacilityType = true;
            this.facilityType_ = i11;
            return this;
        }

        public Routes setLocLevel(int i11) {
            this.hasLocLevel = true;
            this.locLevel_ = i11;
            return this;
        }

        public static Routes parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
            return (Routes) new Routes().mergeFrom(bArr);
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

        public Routes addMbrLeftdownLocation(int i11) {
            if (this.mbrLeftdownLocation_.isEmpty()) {
                this.mbrLeftdownLocation_ = new ArrayList();
            }
            this.mbrLeftdownLocation_.add(Integer.valueOf(i11));
            return this;
        }

        public Routes addMbrRightupLocation(int i11) {
            if (this.mbrRightupLocation_.isEmpty()) {
                this.mbrRightupLocation_ = new ArrayList();
            }
            this.mbrRightupLocation_.add(Integer.valueOf(i11));
            return this;
        }

        public Routes clearLegs() {
            this.legs_ = Collections.EMPTY_LIST;
            return this;
        }

        public Routes clearMbrLeftdownLocation() {
            this.mbrLeftdownLocation_ = Collections.EMPTY_LIST;
            return this;
        }

        public Routes clearMbrRightupLocation() {
            this.mbrRightupLocation_ = Collections.EMPTY_LIST;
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

        public int getFacilityType() {
            return this.facilityType_;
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

        public int getLocLevel() {
            return this.locLevel_;
        }

        public int getMbrLeftdownLocation(int i11) {
            return this.mbrLeftdownLocation_.get(i11).intValue();
        }

        public int getMbrLeftdownLocationCount() {
            return this.mbrLeftdownLocation_.size();
        }

        public List<Integer> getMbrLeftdownLocationList() {
            return this.mbrLeftdownLocation_;
        }

        public int getMbrRightupLocation(int i11) {
            return this.mbrRightupLocation_.get(i11).intValue();
        }

        public int getMbrRightupLocationCount() {
            return this.mbrRightupLocation_.size();
        }

        public List<Integer> getMbrRightupLocationList() {
            return this.mbrRightupLocation_;
        }

        public boolean hasDistance() {
            return this.hasDistance;
        }

        public boolean hasDuration() {
            return this.hasDuration;
        }

        public boolean hasFacilityType() {
            return this.hasFacilityType;
        }

        public boolean hasLocLevel() {
            return this.hasLocLevel;
        }

        public Routes setLegs(int i11, Legs legs) {
            if (legs == null) {
                return this;
            }
            this.legs_.set(i11, legs);
            return this;
        }

        public Routes setMbrLeftdownLocation(int i11, int i12) {
            this.mbrLeftdownLocation_.set(i11, Integer.valueOf(i12));
            return this;
        }

        public Routes setMbrRightupLocation(int i11, int i12) {
            this.mbrRightupLocation_.set(i11, Integer.valueOf(i12));
            return this;
        }

        public Routes() {
            List list = Collections.EMPTY_LIST;
            this.legs_ = list;
            this.locLevel_ = 0;
            this.mbrLeftdownLocation_ = list;
            this.mbrRightupLocation_ = list;
            this.facilityType_ = 0;
            this.cachedSize = -1;
        }

        public final Routes clear() {
            clearDistance();
            clearDuration();
            clearLegs();
            clearLocLevel();
            clearMbrLeftdownLocation();
            clearMbrRightupLocation();
            clearFacilityType();
            this.cachedSize = -1;
            return this;
        }

        @Override // cx.AbstractC32311c
        public int getSerializedSize() {
            int iM108324t;
            int iM108325u = 0;
            if (hasDistance()) {
                iM108324t = CodedOutputStreamMicro.m108324t(1, getDistance());
            } else {
                iM108324t = 0;
            }
            if (hasDuration()) {
                iM108324t += CodedOutputStreamMicro.m108324t(2, getDuration());
            }
            Iterator<Legs> it = getLegsList().iterator();
            while (it.hasNext()) {
                iM108324t += CodedOutputStreamMicro.m108328x(3, it.next());
            }
            if (hasLocLevel()) {
                iM108324t += CodedOutputStreamMicro.m108324t(4, getLocLevel());
            }
            Iterator<Integer> it2 = getMbrLeftdownLocationList().iterator();
            int iM108325u2 = 0;
            while (it2.hasNext()) {
                iM108325u2 += CodedOutputStreamMicro.m108325u(it2.next().intValue());
            }
            int size = iM108324t + iM108325u2 + getMbrLeftdownLocationList().size();
            Iterator<Integer> it3 = getMbrRightupLocationList().iterator();
            while (it3.hasNext()) {
                iM108325u += CodedOutputStreamMicro.m108325u(it3.next().intValue());
            }
            int size2 = size + iM108325u + getMbrRightupLocationList().size();
            if (hasFacilityType()) {
                size2 += CodedOutputStreamMicro.m108324t(7, getFacilityType());
            }
            this.cachedSize = size2;
            return size2;
        }

        @Override // cx.AbstractC32311c
        public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
            if (hasDistance()) {
                codedOutputStreamMicro.m108373r0(1, getDistance());
            }
            if (hasDuration()) {
                codedOutputStreamMicro.m108373r0(2, getDuration());
            }
            Iterator<Legs> it = getLegsList().iterator();
            while (it.hasNext()) {
                codedOutputStreamMicro.m108377v0(3, it.next());
            }
            if (hasLocLevel()) {
                codedOutputStreamMicro.m108373r0(4, getLocLevel());
            }
            Iterator<Integer> it2 = getMbrLeftdownLocationList().iterator();
            while (it2.hasNext()) {
                codedOutputStreamMicro.m108373r0(5, it2.next().intValue());
            }
            Iterator<Integer> it3 = getMbrRightupLocationList().iterator();
            while (it3.hasNext()) {
                codedOutputStreamMicro.m108373r0(6, it3.next().intValue());
            }
            if (hasFacilityType()) {
                codedOutputStreamMicro.m108373r0(7, getFacilityType());
            }
        }
    }

    public static IndoorNavi parseFrom(C32310b c32310b) throws IOException {
        return new IndoorNavi().mergeFrom(c32310b);
    }

    public IndoorNavi clearOption() {
        this.hasOption = false;
        this.option_ = null;
        return this;
    }

    public final boolean isInitialized() {
        return true;
    }

    @Override // cx.AbstractC32311c
    public IndoorNavi mergeFrom(C32310b c32310b) throws IOException {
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
                Routes routes = new Routes();
                c32310b.m131724u(routes);
                addRoutes(routes);
            } else if (!parseUnknownField(c32310b, iM131698H)) {
                break;
            }
        }
        return this;
    }

    public static IndoorNavi parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (IndoorNavi) new IndoorNavi().mergeFrom(bArr);
    }

    public IndoorNavi addRoutes(Routes routes) {
        if (routes == null) {
            return this;
        }
        if (this.routes_.isEmpty()) {
            this.routes_ = new ArrayList();
        }
        this.routes_.add(routes);
        return this;
    }

    public IndoorNavi clearRoutes() {
        this.routes_ = Collections.EMPTY_LIST;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public Option getOption() {
        return this.option_;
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

    public boolean hasOption() {
        return this.hasOption;
    }

    public IndoorNavi setOption(Option option) {
        if (option == null) {
            return clearOption();
        }
        this.hasOption = true;
        this.option_ = option;
        return this;
    }

    public IndoorNavi setRoutes(int i11, Routes routes) {
        if (routes == null) {
            return this;
        }
        this.routes_.set(i11, routes);
        return this;
    }

    public final IndoorNavi clear() {
        clearOption();
        clearRoutes();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108328x;
        if (hasOption()) {
            iM108328x = CodedOutputStreamMicro.m108328x(1, getOption());
        } else {
            iM108328x = 0;
        }
        Iterator<Routes> it = getRoutesList().iterator();
        while (it.hasNext()) {
            iM108328x += CodedOutputStreamMicro.m108328x(2, it.next());
        }
        this.cachedSize = iM108328x;
        return iM108328x;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasOption()) {
            codedOutputStreamMicro.m108377v0(1, getOption());
        }
        Iterator<Routes> it = getRoutesList().iterator();
        while (it.hasNext()) {
            codedOutputStreamMicro.m108377v0(2, it.next());
        }
    }
}
