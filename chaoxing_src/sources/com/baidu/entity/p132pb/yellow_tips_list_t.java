package com.baidu.entity.p132pb;

import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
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
import p501d1.C32365n;
import p501d1.InterfaceC32369r;
import p775n3.C37860b;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class yellow_tips_list_t extends AbstractC32311c {
    public static final int ASSIST_INFO_FIELD_NUMBER = 3;
    public static final int BACK_COLOR_ID_FIELD_NUMBER = 6;
    public static final int BUTTON_ACTION_FIELD_NUMBER = 40;
    public static final int CARLIMIT_INFO_ID_FIELD_NUMBER = 43;
    public static final int CITY_ID_FIELD_NUMBER = 34;
    public static final int COPY_WRITINGS_FIELD_NUMBER = 21;
    public static final int DISPLAY_POS_FIELD_NUMBER = 25;
    public static final int END_BTN_FIELD_NUMBER = 7;
    public static final int EVENT_ID_FIELD_NUMBER = 18;
    public static final int EXPALN_TITLE_FIELD_NUMBER = 10;
    public static final int EXPLAIN_BUBBLE_FIELD_NUMBER = 24;
    public static final int EXPLAIN_SUB_TITLE_FIELD_NUMBER = 23;
    public static final int FIRST_LINE_FIELD_NUMBER = 29;
    public static final int GIF_URL_DARK_FIELD_NUMBER = 47;
    public static final int GIF_URL_FIELD_NUMBER = 46;
    public static final int GROUP_ID_FIELD_NUMBER = 32;
    public static final int ICON_ID_FIELD_NUMBER = 5;
    public static final int IDSS_CARD_ID_FIELD_NUMBER = 45;
    public static final int IMAGE_URL_FIELD_NUMBER = 20;
    public static final int JUMP_FLAG_FIELD_NUMBER = 16;
    public static final int LENGTH_FIELD_NUMBER = 12;
    public static final int LITTLE_ACTION_FIELD_NUMBER = 41;
    public static final int MAIN_ACTION_FIELD_NUMBER = 42;
    public static final int NEW_PATTERN_FIELD_NUMBER = 22;
    public static final int PANEL_FLAG_FIELD_NUMBER = 17;
    public static final int PERMIT_INFO_ID_FIELD_NUMBER = 14;
    public static final int ROAD_NAME_FIELD_NUMBER = 11;
    public static final int ROAD_NO_FIELD_NUMBER = 15;
    public static final int ROUTE_PREVIEW_OFF_FIELD_NUMBER = 31;
    public static final int ROUTE_TAG_OFF_FIELD_NUMBER = 33;
    public static final int SECOND_LINE_FIELD_NUMBER = 30;
    public static final int SUB_TITLE_FIELD_NUMBER = 2;
    public static final int TAG_FIELD_NUMBER = 27;
    public static final int TAG_INFO_FIELD_NUMBER = 28;
    public static final int TIME_S_FIELD_NUMBER = 19;
    public static final int TIPS_BROADCAST_FIELD_NUMBER = 9;
    public static final int TIPS_COPY_FIELD_NUMBER = 8;
    public static final int TIPS_TYPE_FIELD_NUMBER = 26;
    public static final int TIP_ID_FIELD_NUMBER = 4;
    public static final int TITLE_FIELD_NUMBER = 1;
    public static final int TRAFFIC_LIMIT_INFO_ID_FIELD_NUMBER = 44;
    public static final int TYPE_FIELD_NUMBER = 13;
    public static final int UI_TYPE_FIELD_NUMBER = 48;
    private C32309a assistInfo_;
    private int backColorId_;
    private action_t buttonAction_;
    private int cachedSize;
    private C32309a carlimitInfoId_;
    private C32309a cityId_;
    private List<C32309a> copyWritings_;
    private int displayPos_;
    private List<end_button_info> endBtn_;
    private long eventId_;
    private C32309a expalnTitle_;
    private explain_bubble_t explainBubble_;
    private C32309a explainSubTitle_;
    private C32309a firstLine_;
    private C32309a gifUrlDark_;
    private C32309a gifUrl_;
    private int groupId_;
    private boolean hasAssistInfo;
    private boolean hasBackColorId;
    private boolean hasButtonAction;
    private boolean hasCarlimitInfoId;
    private boolean hasCityId;
    private boolean hasDisplayPos;
    private boolean hasEventId;
    private boolean hasExpalnTitle;
    private boolean hasExplainBubble;
    private boolean hasExplainSubTitle;
    private boolean hasFirstLine;
    private boolean hasGifUrl;
    private boolean hasGifUrlDark;
    private boolean hasGroupId;
    private boolean hasIconId;
    private boolean hasIdssCardId;
    private boolean hasJumpFlag;
    private boolean hasLength;
    private boolean hasLittleAction;
    private boolean hasMainAction;
    private boolean hasNewPattern;
    private boolean hasPanelFlag;
    private boolean hasPermitInfoId;
    private boolean hasRoadName;
    private boolean hasRoadNo;
    private boolean hasRoutePreviewOff;
    private boolean hasRouteTagOff;
    private boolean hasSubTitle;
    private boolean hasTag;
    private boolean hasTagInfo;
    private boolean hasTimeS;
    private boolean hasTipId;
    private boolean hasTipsBroadcast;
    private boolean hasTipsCopy;
    private boolean hasTipsType;
    private boolean hasTitle;
    private boolean hasType;
    private boolean hasUiType;
    private int iconId_;
    private int idssCardId_;
    private List<C32309a> imageUrl_;
    private boolean jumpFlag_;
    private int length_;
    private action_t littleAction_;
    private action_t mainAction_;
    private boolean newPattern_;
    private boolean panelFlag_;
    private C32309a permitInfoId_;
    private C32309a roadName_;
    private int roadNo_;
    private boolean routePreviewOff_;
    private boolean routeTagOff_;
    private List<C32309a> secondLine_;
    private C32309a subTitle_;
    private C32309a tagInfo_;
    private C32309a tag_;
    private int timeS_;
    private int tipId_;
    private C32309a tipsBroadcast_;
    private C32309a tipsCopy_;
    private int tipsType_;
    private C32309a title_;
    private List<C32309a> trafficLimitInfoId_;
    private int type_;
    private int uiType_;

    public static yellow_tips_list_t parseFrom(C32310b c32310b) throws IOException {
        return new yellow_tips_list_t().mergeFrom(c32310b);
    }

    public yellow_tips_list_t clearAssistInfo() {
        this.hasAssistInfo = false;
        this.assistInfo_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearBackColorId() {
        this.hasBackColorId = false;
        this.backColorId_ = 0;
        return this;
    }

    public yellow_tips_list_t clearButtonAction() {
        this.hasButtonAction = false;
        this.buttonAction_ = null;
        return this;
    }

    public yellow_tips_list_t clearCarlimitInfoId() {
        this.hasCarlimitInfoId = false;
        this.carlimitInfoId_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearCityId() {
        this.hasCityId = false;
        this.cityId_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearDisplayPos() {
        this.hasDisplayPos = false;
        this.displayPos_ = 0;
        return this;
    }

    public yellow_tips_list_t clearEventId() {
        this.hasEventId = false;
        this.eventId_ = 0L;
        return this;
    }

    public yellow_tips_list_t clearExpalnTitle() {
        this.hasExpalnTitle = false;
        this.expalnTitle_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearExplainBubble() {
        this.hasExplainBubble = false;
        this.explainBubble_ = null;
        return this;
    }

    public yellow_tips_list_t clearExplainSubTitle() {
        this.hasExplainSubTitle = false;
        this.explainSubTitle_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearFirstLine() {
        this.hasFirstLine = false;
        this.firstLine_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearGifUrl() {
        this.hasGifUrl = false;
        this.gifUrl_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearGifUrlDark() {
        this.hasGifUrlDark = false;
        this.gifUrlDark_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearGroupId() {
        this.hasGroupId = false;
        this.groupId_ = 0;
        return this;
    }

    public yellow_tips_list_t clearIconId() {
        this.hasIconId = false;
        this.iconId_ = 0;
        return this;
    }

    public yellow_tips_list_t clearIdssCardId() {
        this.hasIdssCardId = false;
        this.idssCardId_ = 0;
        return this;
    }

    public yellow_tips_list_t clearJumpFlag() {
        this.hasJumpFlag = false;
        this.jumpFlag_ = false;
        return this;
    }

    public yellow_tips_list_t clearLength() {
        this.hasLength = false;
        this.length_ = 0;
        return this;
    }

    public yellow_tips_list_t clearLittleAction() {
        this.hasLittleAction = false;
        this.littleAction_ = null;
        return this;
    }

    public yellow_tips_list_t clearMainAction() {
        this.hasMainAction = false;
        this.mainAction_ = null;
        return this;
    }

    public yellow_tips_list_t clearNewPattern() {
        this.hasNewPattern = false;
        this.newPattern_ = false;
        return this;
    }

    public yellow_tips_list_t clearPanelFlag() {
        this.hasPanelFlag = false;
        this.panelFlag_ = false;
        return this;
    }

    public yellow_tips_list_t clearPermitInfoId() {
        this.hasPermitInfoId = false;
        this.permitInfoId_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearRoadName() {
        this.hasRoadName = false;
        this.roadName_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearRoadNo() {
        this.hasRoadNo = false;
        this.roadNo_ = 0;
        return this;
    }

    public yellow_tips_list_t clearRoutePreviewOff() {
        this.hasRoutePreviewOff = false;
        this.routePreviewOff_ = false;
        return this;
    }

    public yellow_tips_list_t clearRouteTagOff() {
        this.hasRouteTagOff = false;
        this.routeTagOff_ = false;
        return this;
    }

    public yellow_tips_list_t clearSubTitle() {
        this.hasSubTitle = false;
        this.subTitle_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearTag() {
        this.hasTag = false;
        this.tag_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearTagInfo() {
        this.hasTagInfo = false;
        this.tagInfo_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearTimeS() {
        this.hasTimeS = false;
        this.timeS_ = 0;
        return this;
    }

    public yellow_tips_list_t clearTipId() {
        this.hasTipId = false;
        this.tipId_ = 0;
        return this;
    }

    public yellow_tips_list_t clearTipsBroadcast() {
        this.hasTipsBroadcast = false;
        this.tipsBroadcast_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearTipsCopy() {
        this.hasTipsCopy = false;
        this.tipsCopy_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearTipsType() {
        this.hasTipsType = false;
        this.tipsType_ = 0;
        return this;
    }

    public yellow_tips_list_t clearTitle() {
        this.hasTitle = false;
        this.title_ = C32309a.f124847c;
        return this;
    }

    public yellow_tips_list_t clearType() {
        this.hasType = false;
        this.type_ = 0;
        return this;
    }

    public yellow_tips_list_t clearUiType() {
        this.hasUiType = false;
        this.uiType_ = 0;
        return this;
    }

    @Override // cx.AbstractC32311c
    public yellow_tips_list_t mergeFrom(C32310b c32310b) throws IOException {
        while (true) {
            int iM131698H = c32310b.m131698H();
            switch (iM131698H) {
                case 0:
                    break;
                case 10:
                    setTitle(c32310b.m131715l());
                    break;
                case 18:
                    setSubTitle(c32310b.m131715l());
                    break;
                case 26:
                    setAssistInfo(c32310b.m131715l());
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
                    setTipsCopy(c32310b.m131715l());
                    break;
                case 74:
                    setTipsBroadcast(c32310b.m131715l());
                    break;
                case 82:
                    setExpalnTitle(c32310b.m131715l());
                    break;
                case 90:
                    setRoadName(c32310b.m131715l());
                    break;
                case 96:
                    setLength(c32310b.m131722s());
                    break;
                case 104:
                    setType(c32310b.m131722s());
                    break;
                case 114:
                    setPermitInfoId(c32310b.m131715l());
                    break;
                case 120:
                    setRoadNo(c32310b.m131722s());
                    break;
                case 128:
                    setJumpFlag(c32310b.m131714k());
                    break;
                case InterfaceC32369r.f125245u0 /* 136 */:
                    setPanelFlag(c32310b.m131714k());
                    break;
                case 144:
                    setEventId(c32310b.m131723t());
                    break;
                case 152:
                    setTimeS(c32310b.m131722s());
                    break;
                case 162:
                    addImageUrl(c32310b.m131715l());
                    break;
                case InterfaceC32369r.f125177W0 /* 170 */:
                    addCopyWritings(c32310b.m131715l());
                    break;
                case InterfaceC32369r.f125192c1 /* 176 */:
                    setNewPattern(c32310b.m131714k());
                    break;
                case 186:
                    setExplainSubTitle(c32310b.m131715l());
                    break;
                case InterfaceC32369r.f125237r1 /* 194 */:
                    explain_bubble_t explain_bubble_tVar = new explain_bubble_t();
                    c32310b.m131724u(explain_bubble_tVar);
                    setExplainBubble(explain_bubble_tVar);
                    break;
                case 200:
                    setDisplayPos(c32310b.m131722s());
                    break;
                case 208:
                    setTipsType(c32310b.m131722s());
                    break;
                case 218:
                    setTag(c32310b.m131715l());
                    break;
                case REF_AR_DO._TAG /* 226 */:
                    setTagInfo(c32310b.m131715l());
                    break;
                case 234:
                    setFirstLine(c32310b.m131715l());
                    break;
                case OneKeyOperationActivity.f53343q /* 242 */:
                    addSecondLine(c32310b.m131715l());
                    break;
                case C32365n.f125066m /* 248 */:
                    setRoutePreviewOff(c32310b.m131714k());
                    break;
                case 256:
                    setGroupId(c32310b.m131722s());
                    break;
                case 264:
                    setRouteTagOff(c32310b.m131714k());
                    break;
                case DefaultImageHeaderParser.f16155n /* 274 */:
                    setCityId(c32310b.m131715l());
                    break;
                case 322:
                    action_t action_tVar = new action_t();
                    c32310b.m131724u(action_tVar);
                    setButtonAction(action_tVar);
                    break;
                case 330:
                    action_t action_tVar2 = new action_t();
                    c32310b.m131724u(action_tVar2);
                    setLittleAction(action_tVar2);
                    break;
                case 338:
                    action_t action_tVar3 = new action_t();
                    c32310b.m131724u(action_tVar3);
                    setMainAction(action_tVar3);
                    break;
                case 346:
                    setCarlimitInfoId(c32310b.m131715l());
                    break;
                case 354:
                    addTrafficLimitInfoId(c32310b.m131715l());
                    break;
                case 360:
                    setIdssCardId(c32310b.m131722s());
                    break;
                case 370:
                    setGifUrl(c32310b.m131715l());
                    break;
                case 378:
                    setGifUrlDark(c32310b.m131715l());
                    break;
                case C37860b.f139807b /* 384 */:
                    setUiType(c32310b.m131722s());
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

    public yellow_tips_list_t setAssistInfo(C32309a c32309a) {
        this.hasAssistInfo = true;
        this.assistInfo_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setBackColorId(int i11) {
        this.hasBackColorId = true;
        this.backColorId_ = i11;
        return this;
    }

    public yellow_tips_list_t setCarlimitInfoId(C32309a c32309a) {
        this.hasCarlimitInfoId = true;
        this.carlimitInfoId_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setCityId(C32309a c32309a) {
        this.hasCityId = true;
        this.cityId_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setDisplayPos(int i11) {
        this.hasDisplayPos = true;
        this.displayPos_ = i11;
        return this;
    }

    public yellow_tips_list_t setEventId(long j11) {
        this.hasEventId = true;
        this.eventId_ = j11;
        return this;
    }

    public yellow_tips_list_t setExpalnTitle(C32309a c32309a) {
        this.hasExpalnTitle = true;
        this.expalnTitle_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setExplainSubTitle(C32309a c32309a) {
        this.hasExplainSubTitle = true;
        this.explainSubTitle_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setFirstLine(C32309a c32309a) {
        this.hasFirstLine = true;
        this.firstLine_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setGifUrl(C32309a c32309a) {
        this.hasGifUrl = true;
        this.gifUrl_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setGifUrlDark(C32309a c32309a) {
        this.hasGifUrlDark = true;
        this.gifUrlDark_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setGroupId(int i11) {
        this.hasGroupId = true;
        this.groupId_ = i11;
        return this;
    }

    public yellow_tips_list_t setIconId(int i11) {
        this.hasIconId = true;
        this.iconId_ = i11;
        return this;
    }

    public yellow_tips_list_t setIdssCardId(int i11) {
        this.hasIdssCardId = true;
        this.idssCardId_ = i11;
        return this;
    }

    public yellow_tips_list_t setJumpFlag(boolean z11) {
        this.hasJumpFlag = true;
        this.jumpFlag_ = z11;
        return this;
    }

    public yellow_tips_list_t setLength(int i11) {
        this.hasLength = true;
        this.length_ = i11;
        return this;
    }

    public yellow_tips_list_t setNewPattern(boolean z11) {
        this.hasNewPattern = true;
        this.newPattern_ = z11;
        return this;
    }

    public yellow_tips_list_t setPanelFlag(boolean z11) {
        this.hasPanelFlag = true;
        this.panelFlag_ = z11;
        return this;
    }

    public yellow_tips_list_t setPermitInfoId(C32309a c32309a) {
        this.hasPermitInfoId = true;
        this.permitInfoId_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setRoadName(C32309a c32309a) {
        this.hasRoadName = true;
        this.roadName_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setRoadNo(int i11) {
        this.hasRoadNo = true;
        this.roadNo_ = i11;
        return this;
    }

    public yellow_tips_list_t setRoutePreviewOff(boolean z11) {
        this.hasRoutePreviewOff = true;
        this.routePreviewOff_ = z11;
        return this;
    }

    public yellow_tips_list_t setRouteTagOff(boolean z11) {
        this.hasRouteTagOff = true;
        this.routeTagOff_ = z11;
        return this;
    }

    public yellow_tips_list_t setSubTitle(C32309a c32309a) {
        this.hasSubTitle = true;
        this.subTitle_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setTag(C32309a c32309a) {
        this.hasTag = true;
        this.tag_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setTagInfo(C32309a c32309a) {
        this.hasTagInfo = true;
        this.tagInfo_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setTimeS(int i11) {
        this.hasTimeS = true;
        this.timeS_ = i11;
        return this;
    }

    public yellow_tips_list_t setTipId(int i11) {
        this.hasTipId = true;
        this.tipId_ = i11;
        return this;
    }

    public yellow_tips_list_t setTipsBroadcast(C32309a c32309a) {
        this.hasTipsBroadcast = true;
        this.tipsBroadcast_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setTipsCopy(C32309a c32309a) {
        this.hasTipsCopy = true;
        this.tipsCopy_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setTipsType(int i11) {
        this.hasTipsType = true;
        this.tipsType_ = i11;
        return this;
    }

    public yellow_tips_list_t setTitle(C32309a c32309a) {
        this.hasTitle = true;
        this.title_ = c32309a;
        return this;
    }

    public yellow_tips_list_t setType(int i11) {
        this.hasType = true;
        this.type_ = i11;
        return this;
    }

    public yellow_tips_list_t setUiType(int i11) {
        this.hasUiType = true;
        this.uiType_ = i11;
        return this;
    }

    public static yellow_tips_list_t parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (yellow_tips_list_t) new yellow_tips_list_t().mergeFrom(bArr);
    }

    public yellow_tips_list_t addEndBtn(end_button_info end_button_infoVar) {
        if (end_button_infoVar == null) {
            return this;
        }
        if (this.endBtn_.isEmpty()) {
            this.endBtn_ = new ArrayList();
        }
        this.endBtn_.add(end_button_infoVar);
        return this;
    }

    public yellow_tips_list_t clearCopyWritings() {
        this.copyWritings_ = Collections.EMPTY_LIST;
        return this;
    }

    public yellow_tips_list_t clearEndBtn() {
        this.endBtn_ = Collections.EMPTY_LIST;
        return this;
    }

    public yellow_tips_list_t clearImageUrl() {
        this.imageUrl_ = Collections.EMPTY_LIST;
        return this;
    }

    public yellow_tips_list_t clearSecondLine() {
        this.secondLine_ = Collections.EMPTY_LIST;
        return this;
    }

    public yellow_tips_list_t clearTrafficLimitInfoId() {
        this.trafficLimitInfoId_ = Collections.EMPTY_LIST;
        return this;
    }

    public C32309a getAssistInfo() {
        return this.assistInfo_;
    }

    public int getBackColorId() {
        return this.backColorId_;
    }

    public action_t getButtonAction() {
        return this.buttonAction_;
    }

    @Override // cx.AbstractC32311c
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public C32309a getCarlimitInfoId() {
        return this.carlimitInfoId_;
    }

    public C32309a getCityId() {
        return this.cityId_;
    }

    public C32309a getCopyWritings(int i11) {
        return this.copyWritings_.get(i11);
    }

    public int getCopyWritingsCount() {
        return this.copyWritings_.size();
    }

    public List<C32309a> getCopyWritingsList() {
        return this.copyWritings_;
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

    public long getEventId() {
        return this.eventId_;
    }

    public C32309a getExpalnTitle() {
        return this.expalnTitle_;
    }

    public explain_bubble_t getExplainBubble() {
        return this.explainBubble_;
    }

    public C32309a getExplainSubTitle() {
        return this.explainSubTitle_;
    }

    public C32309a getFirstLine() {
        return this.firstLine_;
    }

    public C32309a getGifUrl() {
        return this.gifUrl_;
    }

    public C32309a getGifUrlDark() {
        return this.gifUrlDark_;
    }

    public int getGroupId() {
        return this.groupId_;
    }

    public int getIconId() {
        return this.iconId_;
    }

    public int getIdssCardId() {
        return this.idssCardId_;
    }

    public C32309a getImageUrl(int i11) {
        return this.imageUrl_.get(i11);
    }

    public int getImageUrlCount() {
        return this.imageUrl_.size();
    }

    public List<C32309a> getImageUrlList() {
        return this.imageUrl_;
    }

    public boolean getJumpFlag() {
        return this.jumpFlag_;
    }

    public int getLength() {
        return this.length_;
    }

    public action_t getLittleAction() {
        return this.littleAction_;
    }

    public action_t getMainAction() {
        return this.mainAction_;
    }

    public boolean getNewPattern() {
        return this.newPattern_;
    }

    public boolean getPanelFlag() {
        return this.panelFlag_;
    }

    public C32309a getPermitInfoId() {
        return this.permitInfoId_;
    }

    public C32309a getRoadName() {
        return this.roadName_;
    }

    public int getRoadNo() {
        return this.roadNo_;
    }

    public boolean getRoutePreviewOff() {
        return this.routePreviewOff_;
    }

    public boolean getRouteTagOff() {
        return this.routeTagOff_;
    }

    public C32309a getSecondLine(int i11) {
        return this.secondLine_.get(i11);
    }

    public int getSecondLineCount() {
        return this.secondLine_.size();
    }

    public List<C32309a> getSecondLineList() {
        return this.secondLine_;
    }

    public C32309a getSubTitle() {
        return this.subTitle_;
    }

    public C32309a getTag() {
        return this.tag_;
    }

    public C32309a getTagInfo() {
        return this.tagInfo_;
    }

    public int getTimeS() {
        return this.timeS_;
    }

    public int getTipId() {
        return this.tipId_;
    }

    public C32309a getTipsBroadcast() {
        return this.tipsBroadcast_;
    }

    public C32309a getTipsCopy() {
        return this.tipsCopy_;
    }

    public int getTipsType() {
        return this.tipsType_;
    }

    public C32309a getTitle() {
        return this.title_;
    }

    public C32309a getTrafficLimitInfoId(int i11) {
        return this.trafficLimitInfoId_.get(i11);
    }

    public int getTrafficLimitInfoIdCount() {
        return this.trafficLimitInfoId_.size();
    }

    public List<C32309a> getTrafficLimitInfoIdList() {
        return this.trafficLimitInfoId_;
    }

    public int getType() {
        return this.type_;
    }

    public int getUiType() {
        return this.uiType_;
    }

    public boolean hasAssistInfo() {
        return this.hasAssistInfo;
    }

    public boolean hasBackColorId() {
        return this.hasBackColorId;
    }

    public boolean hasButtonAction() {
        return this.hasButtonAction;
    }

    public boolean hasCarlimitInfoId() {
        return this.hasCarlimitInfoId;
    }

    public boolean hasCityId() {
        return this.hasCityId;
    }

    public boolean hasDisplayPos() {
        return this.hasDisplayPos;
    }

    public boolean hasEventId() {
        return this.hasEventId;
    }

    public boolean hasExpalnTitle() {
        return this.hasExpalnTitle;
    }

    public boolean hasExplainBubble() {
        return this.hasExplainBubble;
    }

    public boolean hasExplainSubTitle() {
        return this.hasExplainSubTitle;
    }

    public boolean hasFirstLine() {
        return this.hasFirstLine;
    }

    public boolean hasGifUrl() {
        return this.hasGifUrl;
    }

    public boolean hasGifUrlDark() {
        return this.hasGifUrlDark;
    }

    public boolean hasGroupId() {
        return this.hasGroupId;
    }

    public boolean hasIconId() {
        return this.hasIconId;
    }

    public boolean hasIdssCardId() {
        return this.hasIdssCardId;
    }

    public boolean hasJumpFlag() {
        return this.hasJumpFlag;
    }

    public boolean hasLength() {
        return this.hasLength;
    }

    public boolean hasLittleAction() {
        return this.hasLittleAction;
    }

    public boolean hasMainAction() {
        return this.hasMainAction;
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

    public boolean hasRoadName() {
        return this.hasRoadName;
    }

    public boolean hasRoadNo() {
        return this.hasRoadNo;
    }

    public boolean hasRoutePreviewOff() {
        return this.hasRoutePreviewOff;
    }

    public boolean hasRouteTagOff() {
        return this.hasRouteTagOff;
    }

    public boolean hasSubTitle() {
        return this.hasSubTitle;
    }

    public boolean hasTag() {
        return this.hasTag;
    }

    public boolean hasTagInfo() {
        return this.hasTagInfo;
    }

    public boolean hasTimeS() {
        return this.hasTimeS;
    }

    public boolean hasTipId() {
        return this.hasTipId;
    }

    public boolean hasTipsBroadcast() {
        return this.hasTipsBroadcast;
    }

    public boolean hasTipsCopy() {
        return this.hasTipsCopy;
    }

    public boolean hasTipsType() {
        return this.hasTipsType;
    }

    public boolean hasTitle() {
        return this.hasTitle;
    }

    public boolean hasType() {
        return this.hasType;
    }

    public boolean hasUiType() {
        return this.hasUiType;
    }

    public final boolean isInitialized() {
        return this.hasTitle && this.hasTipId;
    }

    public yellow_tips_list_t setButtonAction(action_t action_tVar) {
        if (action_tVar == null) {
            return clearButtonAction();
        }
        this.hasButtonAction = true;
        this.buttonAction_ = action_tVar;
        return this;
    }

    public yellow_tips_list_t setEndBtn(int i11, end_button_info end_button_infoVar) {
        if (end_button_infoVar == null) {
            return this;
        }
        this.endBtn_.set(i11, end_button_infoVar);
        return this;
    }

    public yellow_tips_list_t setExplainBubble(explain_bubble_t explain_bubble_tVar) {
        if (explain_bubble_tVar == null) {
            return clearExplainBubble();
        }
        this.hasExplainBubble = true;
        this.explainBubble_ = explain_bubble_tVar;
        return this;
    }

    public yellow_tips_list_t setLittleAction(action_t action_tVar) {
        if (action_tVar == null) {
            return clearLittleAction();
        }
        this.hasLittleAction = true;
        this.littleAction_ = action_tVar;
        return this;
    }

    public yellow_tips_list_t setMainAction(action_t action_tVar) {
        if (action_tVar == null) {
            return clearMainAction();
        }
        this.hasMainAction = true;
        this.mainAction_ = action_tVar;
        return this;
    }

    public yellow_tips_list_t() {
        C32309a c32309a = C32309a.f124847c;
        this.title_ = c32309a;
        this.subTitle_ = c32309a;
        this.assistInfo_ = c32309a;
        this.tipId_ = 0;
        this.iconId_ = 0;
        this.backColorId_ = 0;
        List list = Collections.EMPTY_LIST;
        this.endBtn_ = list;
        this.tipsCopy_ = c32309a;
        this.tipsBroadcast_ = c32309a;
        this.expalnTitle_ = c32309a;
        this.roadName_ = c32309a;
        this.length_ = 0;
        this.type_ = 0;
        this.permitInfoId_ = c32309a;
        this.roadNo_ = 0;
        this.jumpFlag_ = false;
        this.panelFlag_ = false;
        this.eventId_ = 0L;
        this.timeS_ = 0;
        this.imageUrl_ = list;
        this.copyWritings_ = list;
        this.newPattern_ = false;
        this.explainSubTitle_ = c32309a;
        this.explainBubble_ = null;
        this.displayPos_ = 0;
        this.tipsType_ = 0;
        this.tag_ = c32309a;
        this.tagInfo_ = c32309a;
        this.firstLine_ = c32309a;
        this.secondLine_ = list;
        this.routePreviewOff_ = false;
        this.groupId_ = 0;
        this.routeTagOff_ = false;
        this.cityId_ = c32309a;
        this.buttonAction_ = null;
        this.littleAction_ = null;
        this.mainAction_ = null;
        this.carlimitInfoId_ = c32309a;
        this.trafficLimitInfoId_ = list;
        this.idssCardId_ = 0;
        this.gifUrl_ = c32309a;
        this.gifUrlDark_ = c32309a;
        this.uiType_ = 0;
        this.cachedSize = -1;
    }

    public yellow_tips_list_t addCopyWritings(C32309a c32309a) {
        c32309a.getClass();
        if (this.copyWritings_.isEmpty()) {
            this.copyWritings_ = new ArrayList();
        }
        this.copyWritings_.add(c32309a);
        return this;
    }

    public yellow_tips_list_t addImageUrl(C32309a c32309a) {
        c32309a.getClass();
        if (this.imageUrl_.isEmpty()) {
            this.imageUrl_ = new ArrayList();
        }
        this.imageUrl_.add(c32309a);
        return this;
    }

    public yellow_tips_list_t addSecondLine(C32309a c32309a) {
        c32309a.getClass();
        if (this.secondLine_.isEmpty()) {
            this.secondLine_ = new ArrayList();
        }
        this.secondLine_.add(c32309a);
        return this;
    }

    public yellow_tips_list_t addTrafficLimitInfoId(C32309a c32309a) {
        c32309a.getClass();
        if (this.trafficLimitInfoId_.isEmpty()) {
            this.trafficLimitInfoId_ = new ArrayList();
        }
        this.trafficLimitInfoId_.add(c32309a);
        return this;
    }

    public final yellow_tips_list_t clear() {
        clearTitle();
        clearSubTitle();
        clearAssistInfo();
        clearTipId();
        clearIconId();
        clearBackColorId();
        clearEndBtn();
        clearTipsCopy();
        clearTipsBroadcast();
        clearExpalnTitle();
        clearRoadName();
        clearLength();
        clearType();
        clearPermitInfoId();
        clearRoadNo();
        clearJumpFlag();
        clearPanelFlag();
        clearEventId();
        clearTimeS();
        clearImageUrl();
        clearCopyWritings();
        clearNewPattern();
        clearExplainSubTitle();
        clearExplainBubble();
        clearDisplayPos();
        clearTipsType();
        clearTag();
        clearTagInfo();
        clearFirstLine();
        clearSecondLine();
        clearRoutePreviewOff();
        clearGroupId();
        clearRouteTagOff();
        clearCityId();
        clearButtonAction();
        clearLittleAction();
        clearMainAction();
        clearCarlimitInfoId();
        clearTrafficLimitInfoId();
        clearIdssCardId();
        clearGifUrl();
        clearGifUrlDark();
        clearUiType();
        this.cachedSize = -1;
        return this;
    }

    @Override // cx.AbstractC32311c
    public int getSerializedSize() {
        int iM108324t;
        int iM108311g = 0;
        if (hasTitle()) {
            iM108324t = CodedOutputStreamMicro.m108310f(1, getTitle());
        } else {
            iM108324t = 0;
        }
        if (hasSubTitle()) {
            iM108324t += CodedOutputStreamMicro.m108310f(2, getSubTitle());
        }
        if (hasAssistInfo()) {
            iM108324t += CodedOutputStreamMicro.m108310f(3, getAssistInfo());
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
        if (hasTipsCopy()) {
            iM108324t += CodedOutputStreamMicro.m108310f(8, getTipsCopy());
        }
        if (hasTipsBroadcast()) {
            iM108324t += CodedOutputStreamMicro.m108310f(9, getTipsBroadcast());
        }
        if (hasExpalnTitle()) {
            iM108324t += CodedOutputStreamMicro.m108310f(10, getExpalnTitle());
        }
        if (hasRoadName()) {
            iM108324t += CodedOutputStreamMicro.m108310f(11, getRoadName());
        }
        if (hasLength()) {
            iM108324t += CodedOutputStreamMicro.m108324t(12, getLength());
        }
        if (hasType()) {
            iM108324t += CodedOutputStreamMicro.m108324t(13, getType());
        }
        if (hasPermitInfoId()) {
            iM108324t += CodedOutputStreamMicro.m108310f(14, getPermitInfoId());
        }
        if (hasRoadNo()) {
            iM108324t += CodedOutputStreamMicro.m108324t(15, getRoadNo());
        }
        if (hasJumpFlag()) {
            iM108324t += CodedOutputStreamMicro.m108306b(16, getJumpFlag());
        }
        if (hasPanelFlag()) {
            iM108324t += CodedOutputStreamMicro.m108306b(17, getPanelFlag());
        }
        if (hasEventId()) {
            iM108324t += CodedOutputStreamMicro.m108326v(18, getEventId());
        }
        if (hasTimeS()) {
            iM108324t += CodedOutputStreamMicro.m108324t(19, getTimeS());
        }
        Iterator<C32309a> it2 = getImageUrlList().iterator();
        int iM108311g2 = 0;
        while (it2.hasNext()) {
            iM108311g2 += CodedOutputStreamMicro.m108311g(it2.next());
        }
        int size = iM108324t + iM108311g2 + (getImageUrlList().size() * 2);
        Iterator<C32309a> it3 = getCopyWritingsList().iterator();
        int iM108311g3 = 0;
        while (it3.hasNext()) {
            iM108311g3 += CodedOutputStreamMicro.m108311g(it3.next());
        }
        int size2 = size + iM108311g3 + (getCopyWritingsList().size() * 2);
        if (hasNewPattern()) {
            size2 += CodedOutputStreamMicro.m108306b(22, getNewPattern());
        }
        if (hasExplainSubTitle()) {
            size2 += CodedOutputStreamMicro.m108310f(23, getExplainSubTitle());
        }
        if (hasExplainBubble()) {
            size2 += CodedOutputStreamMicro.m108328x(24, getExplainBubble());
        }
        if (hasDisplayPos()) {
            size2 += CodedOutputStreamMicro.m108324t(25, getDisplayPos());
        }
        if (hasTipsType()) {
            size2 += CodedOutputStreamMicro.m108324t(26, getTipsType());
        }
        if (hasTag()) {
            size2 += CodedOutputStreamMicro.m108310f(27, getTag());
        }
        if (hasTagInfo()) {
            size2 += CodedOutputStreamMicro.m108310f(28, getTagInfo());
        }
        if (hasFirstLine()) {
            size2 += CodedOutputStreamMicro.m108310f(29, getFirstLine());
        }
        Iterator<C32309a> it4 = getSecondLineList().iterator();
        int iM108311g4 = 0;
        while (it4.hasNext()) {
            iM108311g4 += CodedOutputStreamMicro.m108311g(it4.next());
        }
        int size3 = size2 + iM108311g4 + (getSecondLineList().size() * 2);
        if (hasRoutePreviewOff()) {
            size3 += CodedOutputStreamMicro.m108306b(31, getRoutePreviewOff());
        }
        if (hasGroupId()) {
            size3 += CodedOutputStreamMicro.m108324t(32, getGroupId());
        }
        if (hasRouteTagOff()) {
            size3 += CodedOutputStreamMicro.m108306b(33, getRouteTagOff());
        }
        if (hasCityId()) {
            size3 += CodedOutputStreamMicro.m108310f(34, getCityId());
        }
        if (hasButtonAction()) {
            size3 += CodedOutputStreamMicro.m108328x(40, getButtonAction());
        }
        if (hasLittleAction()) {
            size3 += CodedOutputStreamMicro.m108328x(41, getLittleAction());
        }
        if (hasMainAction()) {
            size3 += CodedOutputStreamMicro.m108328x(42, getMainAction());
        }
        if (hasCarlimitInfoId()) {
            size3 += CodedOutputStreamMicro.m108310f(43, getCarlimitInfoId());
        }
        Iterator<C32309a> it5 = getTrafficLimitInfoIdList().iterator();
        while (it5.hasNext()) {
            iM108311g += CodedOutputStreamMicro.m108311g(it5.next());
        }
        int size4 = size3 + iM108311g + (getTrafficLimitInfoIdList().size() * 2);
        if (hasIdssCardId()) {
            size4 += CodedOutputStreamMicro.m108324t(45, getIdssCardId());
        }
        if (hasGifUrl()) {
            size4 += CodedOutputStreamMicro.m108310f(46, getGifUrl());
        }
        if (hasGifUrlDark()) {
            size4 += CodedOutputStreamMicro.m108310f(47, getGifUrlDark());
        }
        if (hasUiType()) {
            size4 += CodedOutputStreamMicro.m108324t(48, getUiType());
        }
        this.cachedSize = size4;
        return size4;
    }

    public yellow_tips_list_t setCopyWritings(int i11, C32309a c32309a) {
        c32309a.getClass();
        this.copyWritings_.set(i11, c32309a);
        return this;
    }

    public yellow_tips_list_t setImageUrl(int i11, C32309a c32309a) {
        c32309a.getClass();
        this.imageUrl_.set(i11, c32309a);
        return this;
    }

    public yellow_tips_list_t setSecondLine(int i11, C32309a c32309a) {
        c32309a.getClass();
        this.secondLine_.set(i11, c32309a);
        return this;
    }

    public yellow_tips_list_t setTrafficLimitInfoId(int i11, C32309a c32309a) {
        c32309a.getClass();
        this.trafficLimitInfoId_.set(i11, c32309a);
        return this;
    }

    @Override // cx.AbstractC32311c
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasTitle()) {
            codedOutputStreamMicro.m108359d0(1, getTitle());
        }
        if (hasSubTitle()) {
            codedOutputStreamMicro.m108359d0(2, getSubTitle());
        }
        if (hasAssistInfo()) {
            codedOutputStreamMicro.m108359d0(3, getAssistInfo());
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
        if (hasTipsCopy()) {
            codedOutputStreamMicro.m108359d0(8, getTipsCopy());
        }
        if (hasTipsBroadcast()) {
            codedOutputStreamMicro.m108359d0(9, getTipsBroadcast());
        }
        if (hasExpalnTitle()) {
            codedOutputStreamMicro.m108359d0(10, getExpalnTitle());
        }
        if (hasRoadName()) {
            codedOutputStreamMicro.m108359d0(11, getRoadName());
        }
        if (hasLength()) {
            codedOutputStreamMicro.m108373r0(12, getLength());
        }
        if (hasType()) {
            codedOutputStreamMicro.m108373r0(13, getType());
        }
        if (hasPermitInfoId()) {
            codedOutputStreamMicro.m108359d0(14, getPermitInfoId());
        }
        if (hasRoadNo()) {
            codedOutputStreamMicro.m108373r0(15, getRoadNo());
        }
        if (hasJumpFlag()) {
            codedOutputStreamMicro.m108354Z(16, getJumpFlag());
        }
        if (hasPanelFlag()) {
            codedOutputStreamMicro.m108354Z(17, getPanelFlag());
        }
        if (hasEventId()) {
            codedOutputStreamMicro.m108375t0(18, getEventId());
        }
        if (hasTimeS()) {
            codedOutputStreamMicro.m108373r0(19, getTimeS());
        }
        Iterator<C32309a> it2 = getImageUrlList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.m108359d0(20, it2.next());
        }
        Iterator<C32309a> it3 = getCopyWritingsList().iterator();
        while (it3.hasNext()) {
            codedOutputStreamMicro.m108359d0(21, it3.next());
        }
        if (hasNewPattern()) {
            codedOutputStreamMicro.m108354Z(22, getNewPattern());
        }
        if (hasExplainSubTitle()) {
            codedOutputStreamMicro.m108359d0(23, getExplainSubTitle());
        }
        if (hasExplainBubble()) {
            codedOutputStreamMicro.m108377v0(24, getExplainBubble());
        }
        if (hasDisplayPos()) {
            codedOutputStreamMicro.m108373r0(25, getDisplayPos());
        }
        if (hasTipsType()) {
            codedOutputStreamMicro.m108373r0(26, getTipsType());
        }
        if (hasTag()) {
            codedOutputStreamMicro.m108359d0(27, getTag());
        }
        if (hasTagInfo()) {
            codedOutputStreamMicro.m108359d0(28, getTagInfo());
        }
        if (hasFirstLine()) {
            codedOutputStreamMicro.m108359d0(29, getFirstLine());
        }
        Iterator<C32309a> it4 = getSecondLineList().iterator();
        while (it4.hasNext()) {
            codedOutputStreamMicro.m108359d0(30, it4.next());
        }
        if (hasRoutePreviewOff()) {
            codedOutputStreamMicro.m108354Z(31, getRoutePreviewOff());
        }
        if (hasGroupId()) {
            codedOutputStreamMicro.m108373r0(32, getGroupId());
        }
        if (hasRouteTagOff()) {
            codedOutputStreamMicro.m108354Z(33, getRouteTagOff());
        }
        if (hasCityId()) {
            codedOutputStreamMicro.m108359d0(34, getCityId());
        }
        if (hasButtonAction()) {
            codedOutputStreamMicro.m108377v0(40, getButtonAction());
        }
        if (hasLittleAction()) {
            codedOutputStreamMicro.m108377v0(41, getLittleAction());
        }
        if (hasMainAction()) {
            codedOutputStreamMicro.m108377v0(42, getMainAction());
        }
        if (hasCarlimitInfoId()) {
            codedOutputStreamMicro.m108359d0(43, getCarlimitInfoId());
        }
        Iterator<C32309a> it5 = getTrafficLimitInfoIdList().iterator();
        while (it5.hasNext()) {
            codedOutputStreamMicro.m108359d0(44, it5.next());
        }
        if (hasIdssCardId()) {
            codedOutputStreamMicro.m108373r0(45, getIdssCardId());
        }
        if (hasGifUrl()) {
            codedOutputStreamMicro.m108359d0(46, getGifUrl());
        }
        if (hasGifUrlDark()) {
            codedOutputStreamMicro.m108359d0(47, getGifUrlDark());
        }
        if (hasUiType()) {
            codedOutputStreamMicro.m108373r0(48, getUiType());
        }
    }
}
