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
import p179d1.C5683n;
import p179d1.InterfaceC5687r;
import p285n3.C6280b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class yellow_tips_list_t extends c {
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
    private a assistInfo_;
    private int backColorId_;
    private action_t buttonAction_;
    private int cachedSize;
    private a carlimitInfoId_;
    private a cityId_;
    private List<a> copyWritings_;
    private int displayPos_;
    private List<end_button_info> endBtn_;
    private long eventId_;
    private a expalnTitle_;
    private explain_bubble_t explainBubble_;
    private a explainSubTitle_;
    private a firstLine_;
    private a gifUrlDark_;
    private a gifUrl_;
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
    private List<a> imageUrl_;
    private boolean jumpFlag_;
    private int length_;
    private action_t littleAction_;
    private action_t mainAction_;
    private boolean newPattern_;
    private boolean panelFlag_;
    private a permitInfoId_;
    private a roadName_;
    private int roadNo_;
    private boolean routePreviewOff_;
    private boolean routeTagOff_;
    private List<a> secondLine_;
    private a subTitle_;
    private a tagInfo_;
    private a tag_;
    private int timeS_;
    private int tipId_;
    private a tipsBroadcast_;
    private a tipsCopy_;
    private int tipsType_;
    private a title_;
    private List<a> trafficLimitInfoId_;
    private int type_;
    private int uiType_;

    public static yellow_tips_list_t parseFrom(b bVar) throws IOException {
        return new yellow_tips_list_t().m26981mergeFrom(bVar);
    }

    public yellow_tips_list_t clearAssistInfo() {
        this.hasAssistInfo = false;
        this.assistInfo_ = a.c;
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
        this.carlimitInfoId_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearCityId() {
        this.hasCityId = false;
        this.cityId_ = a.c;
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
        this.expalnTitle_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearExplainBubble() {
        this.hasExplainBubble = false;
        this.explainBubble_ = null;
        return this;
    }

    public yellow_tips_list_t clearExplainSubTitle() {
        this.hasExplainSubTitle = false;
        this.explainSubTitle_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearFirstLine() {
        this.hasFirstLine = false;
        this.firstLine_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearGifUrl() {
        this.hasGifUrl = false;
        this.gifUrl_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearGifUrlDark() {
        this.hasGifUrlDark = false;
        this.gifUrlDark_ = a.c;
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
        this.permitInfoId_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearRoadName() {
        this.hasRoadName = false;
        this.roadName_ = a.c;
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
        this.subTitle_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearTag() {
        this.hasTag = false;
        this.tag_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearTagInfo() {
        this.hasTagInfo = false;
        this.tagInfo_ = a.c;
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
        this.tipsBroadcast_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearTipsCopy() {
        this.hasTipsCopy = false;
        this.tipsCopy_ = a.c;
        return this;
    }

    public yellow_tips_list_t clearTipsType() {
        this.hasTipsType = false;
        this.tipsType_ = 0;
        return this;
    }

    public yellow_tips_list_t clearTitle() {
        this.hasTitle = false;
        this.title_ = a.c;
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

    /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public yellow_tips_list_t m26981mergeFrom(b bVar) throws IOException {
        while (true) {
            int iH = bVar.H();
            switch (iH) {
                case 0:
                    break;
                case 10:
                    setTitle(bVar.l());
                    break;
                case 18:
                    setSubTitle(bVar.l());
                    break;
                case 26:
                    setAssistInfo(bVar.l());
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
                    setTipsCopy(bVar.l());
                    break;
                case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                    setTipsBroadcast(bVar.l());
                    break;
                case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                    setExpalnTitle(bVar.l());
                    break;
                case InterfaceC5441d.f15849i /* 90 */:
                    setRoadName(bVar.l());
                    break;
                case InterfaceC5687r.f17513T /* 96 */:
                    setLength(bVar.s());
                    break;
                case 104:
                    setType(bVar.s());
                    break;
                case 114:
                    setPermitInfoId(bVar.l());
                    break;
                case 120:
                    setRoadNo(bVar.s());
                    break;
                case 128:
                    setJumpFlag(bVar.k());
                    break;
                case InterfaceC5687r.f17588u0 /* 136 */:
                    setPanelFlag(bVar.k());
                    break;
                case IjkMediaMeta.FF_PROFILE_H264_HIGH_444 /* 144 */:
                    setEventId(bVar.t());
                    break;
                case InterfaceC5687r.f17486F0 /* 152 */:
                    setTimeS(bVar.s());
                    break;
                case 162:
                    addImageUrl(bVar.l());
                    break;
                case InterfaceC5687r.f17520W0 /* 170 */:
                    addCopyWritings(bVar.l());
                    break;
                case InterfaceC5687r.f17535c1 /* 176 */:
                    setNewPattern(bVar.k());
                    break;
                case 186:
                    setExplainSubTitle(bVar.l());
                    break;
                case InterfaceC5687r.f17580r1 /* 194 */:
                    explain_bubble_t explain_bubble_tVar = new explain_bubble_t();
                    bVar.u(explain_bubble_tVar);
                    setExplainBubble(explain_bubble_tVar);
                    break;
                case 200:
                    setDisplayPos(bVar.s());
                    break;
                case 208:
                    setTipsType(bVar.s());
                    break;
                case DefaultImageHeaderParser.f14424j /* 218 */:
                    setTag(bVar.l());
                    break;
                case 226:
                    setTagInfo(bVar.l());
                    break;
                case 234:
                    setFirstLine(bVar.l());
                    break;
                case 242:
                    addSecondLine(bVar.l());
                    break;
                case C5683n.f17409m /* 248 */:
                    setRoutePreviewOff(bVar.k());
                    break;
                case 256:
                    setGroupId(bVar.s());
                    break;
                case 264:
                    setRouteTagOff(bVar.k());
                    break;
                case DefaultImageHeaderParser.f14428n /* 274 */:
                    setCityId(bVar.l());
                    break;
                case 322:
                    action_t action_tVar = new action_t();
                    bVar.u(action_tVar);
                    setButtonAction(action_tVar);
                    break;
                case 330:
                    action_t action_tVar2 = new action_t();
                    bVar.u(action_tVar2);
                    setLittleAction(action_tVar2);
                    break;
                case 338:
                    action_t action_tVar3 = new action_t();
                    bVar.u(action_tVar3);
                    setMainAction(action_tVar3);
                    break;
                case 346:
                    setCarlimitInfoId(bVar.l());
                    break;
                case 354:
                    addTrafficLimitInfoId(bVar.l());
                    break;
                case 360:
                    setIdssCardId(bVar.s());
                    break;
                case 370:
                    setGifUrl(bVar.l());
                    break;
                case 378:
                    setGifUrlDark(bVar.l());
                    break;
                case C6280b.f19335b /* 384 */:
                    setUiType(bVar.s());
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

    public yellow_tips_list_t setAssistInfo(a aVar) {
        this.hasAssistInfo = true;
        this.assistInfo_ = aVar;
        return this;
    }

    public yellow_tips_list_t setBackColorId(int i9) {
        this.hasBackColorId = true;
        this.backColorId_ = i9;
        return this;
    }

    public yellow_tips_list_t setCarlimitInfoId(a aVar) {
        this.hasCarlimitInfoId = true;
        this.carlimitInfoId_ = aVar;
        return this;
    }

    public yellow_tips_list_t setCityId(a aVar) {
        this.hasCityId = true;
        this.cityId_ = aVar;
        return this;
    }

    public yellow_tips_list_t setDisplayPos(int i9) {
        this.hasDisplayPos = true;
        this.displayPos_ = i9;
        return this;
    }

    public yellow_tips_list_t setEventId(long j9) {
        this.hasEventId = true;
        this.eventId_ = j9;
        return this;
    }

    public yellow_tips_list_t setExpalnTitle(a aVar) {
        this.hasExpalnTitle = true;
        this.expalnTitle_ = aVar;
        return this;
    }

    public yellow_tips_list_t setExplainSubTitle(a aVar) {
        this.hasExplainSubTitle = true;
        this.explainSubTitle_ = aVar;
        return this;
    }

    public yellow_tips_list_t setFirstLine(a aVar) {
        this.hasFirstLine = true;
        this.firstLine_ = aVar;
        return this;
    }

    public yellow_tips_list_t setGifUrl(a aVar) {
        this.hasGifUrl = true;
        this.gifUrl_ = aVar;
        return this;
    }

    public yellow_tips_list_t setGifUrlDark(a aVar) {
        this.hasGifUrlDark = true;
        this.gifUrlDark_ = aVar;
        return this;
    }

    public yellow_tips_list_t setGroupId(int i9) {
        this.hasGroupId = true;
        this.groupId_ = i9;
        return this;
    }

    public yellow_tips_list_t setIconId(int i9) {
        this.hasIconId = true;
        this.iconId_ = i9;
        return this;
    }

    public yellow_tips_list_t setIdssCardId(int i9) {
        this.hasIdssCardId = true;
        this.idssCardId_ = i9;
        return this;
    }

    public yellow_tips_list_t setJumpFlag(boolean z9) {
        this.hasJumpFlag = true;
        this.jumpFlag_ = z9;
        return this;
    }

    public yellow_tips_list_t setLength(int i9) {
        this.hasLength = true;
        this.length_ = i9;
        return this;
    }

    public yellow_tips_list_t setNewPattern(boolean z9) {
        this.hasNewPattern = true;
        this.newPattern_ = z9;
        return this;
    }

    public yellow_tips_list_t setPanelFlag(boolean z9) {
        this.hasPanelFlag = true;
        this.panelFlag_ = z9;
        return this;
    }

    public yellow_tips_list_t setPermitInfoId(a aVar) {
        this.hasPermitInfoId = true;
        this.permitInfoId_ = aVar;
        return this;
    }

    public yellow_tips_list_t setRoadName(a aVar) {
        this.hasRoadName = true;
        this.roadName_ = aVar;
        return this;
    }

    public yellow_tips_list_t setRoadNo(int i9) {
        this.hasRoadNo = true;
        this.roadNo_ = i9;
        return this;
    }

    public yellow_tips_list_t setRoutePreviewOff(boolean z9) {
        this.hasRoutePreviewOff = true;
        this.routePreviewOff_ = z9;
        return this;
    }

    public yellow_tips_list_t setRouteTagOff(boolean z9) {
        this.hasRouteTagOff = true;
        this.routeTagOff_ = z9;
        return this;
    }

    public yellow_tips_list_t setSubTitle(a aVar) {
        this.hasSubTitle = true;
        this.subTitle_ = aVar;
        return this;
    }

    public yellow_tips_list_t setTag(a aVar) {
        this.hasTag = true;
        this.tag_ = aVar;
        return this;
    }

    public yellow_tips_list_t setTagInfo(a aVar) {
        this.hasTagInfo = true;
        this.tagInfo_ = aVar;
        return this;
    }

    public yellow_tips_list_t setTimeS(int i9) {
        this.hasTimeS = true;
        this.timeS_ = i9;
        return this;
    }

    public yellow_tips_list_t setTipId(int i9) {
        this.hasTipId = true;
        this.tipId_ = i9;
        return this;
    }

    public yellow_tips_list_t setTipsBroadcast(a aVar) {
        this.hasTipsBroadcast = true;
        this.tipsBroadcast_ = aVar;
        return this;
    }

    public yellow_tips_list_t setTipsCopy(a aVar) {
        this.hasTipsCopy = true;
        this.tipsCopy_ = aVar;
        return this;
    }

    public yellow_tips_list_t setTipsType(int i9) {
        this.hasTipsType = true;
        this.tipsType_ = i9;
        return this;
    }

    public yellow_tips_list_t setTitle(a aVar) {
        this.hasTitle = true;
        this.title_ = aVar;
        return this;
    }

    public yellow_tips_list_t setType(int i9) {
        this.hasType = true;
        this.type_ = i9;
        return this;
    }

    public yellow_tips_list_t setUiType(int i9) {
        this.hasUiType = true;
        this.uiType_ = i9;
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

    public a getAssistInfo() {
        return this.assistInfo_;
    }

    public int getBackColorId() {
        return this.backColorId_;
    }

    public action_t getButtonAction() {
        return this.buttonAction_;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getCarlimitInfoId() {
        return this.carlimitInfoId_;
    }

    public a getCityId() {
        return this.cityId_;
    }

    public a getCopyWritings(int i9) {
        return this.copyWritings_.get(i9);
    }

    public int getCopyWritingsCount() {
        return this.copyWritings_.size();
    }

    public List<a> getCopyWritingsList() {
        return this.copyWritings_;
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

    public long getEventId() {
        return this.eventId_;
    }

    public a getExpalnTitle() {
        return this.expalnTitle_;
    }

    public explain_bubble_t getExplainBubble() {
        return this.explainBubble_;
    }

    public a getExplainSubTitle() {
        return this.explainSubTitle_;
    }

    public a getFirstLine() {
        return this.firstLine_;
    }

    public a getGifUrl() {
        return this.gifUrl_;
    }

    public a getGifUrlDark() {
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

    public a getImageUrl(int i9) {
        return this.imageUrl_.get(i9);
    }

    public int getImageUrlCount() {
        return this.imageUrl_.size();
    }

    public List<a> getImageUrlList() {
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

    public a getPermitInfoId() {
        return this.permitInfoId_;
    }

    public a getRoadName() {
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

    public a getSecondLine(int i9) {
        return this.secondLine_.get(i9);
    }

    public int getSecondLineCount() {
        return this.secondLine_.size();
    }

    public List<a> getSecondLineList() {
        return this.secondLine_;
    }

    public a getSubTitle() {
        return this.subTitle_;
    }

    public a getTag() {
        return this.tag_;
    }

    public a getTagInfo() {
        return this.tagInfo_;
    }

    public int getTimeS() {
        return this.timeS_;
    }

    public int getTipId() {
        return this.tipId_;
    }

    public a getTipsBroadcast() {
        return this.tipsBroadcast_;
    }

    public a getTipsCopy() {
        return this.tipsCopy_;
    }

    public int getTipsType() {
        return this.tipsType_;
    }

    public a getTitle() {
        return this.title_;
    }

    public a getTrafficLimitInfoId(int i9) {
        return this.trafficLimitInfoId_.get(i9);
    }

    public int getTrafficLimitInfoIdCount() {
        return this.trafficLimitInfoId_.size();
    }

    public List<a> getTrafficLimitInfoIdList() {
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

    public yellow_tips_list_t setEndBtn(int i9, end_button_info end_button_infoVar) {
        if (end_button_infoVar == null) {
            return this;
        }
        this.endBtn_.set(i9, end_button_infoVar);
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
        a aVar = a.c;
        this.title_ = aVar;
        this.subTitle_ = aVar;
        this.assistInfo_ = aVar;
        this.tipId_ = 0;
        this.iconId_ = 0;
        this.backColorId_ = 0;
        List<end_button_info> list = Collections.EMPTY_LIST;
        this.endBtn_ = list;
        this.tipsCopy_ = aVar;
        this.tipsBroadcast_ = aVar;
        this.expalnTitle_ = aVar;
        this.roadName_ = aVar;
        this.length_ = 0;
        this.type_ = 0;
        this.permitInfoId_ = aVar;
        this.roadNo_ = 0;
        this.jumpFlag_ = false;
        this.panelFlag_ = false;
        this.eventId_ = 0L;
        this.timeS_ = 0;
        this.imageUrl_ = list;
        this.copyWritings_ = list;
        this.newPattern_ = false;
        this.explainSubTitle_ = aVar;
        this.explainBubble_ = null;
        this.displayPos_ = 0;
        this.tipsType_ = 0;
        this.tag_ = aVar;
        this.tagInfo_ = aVar;
        this.firstLine_ = aVar;
        this.secondLine_ = list;
        this.routePreviewOff_ = false;
        this.groupId_ = 0;
        this.routeTagOff_ = false;
        this.cityId_ = aVar;
        this.buttonAction_ = null;
        this.littleAction_ = null;
        this.mainAction_ = null;
        this.carlimitInfoId_ = aVar;
        this.trafficLimitInfoId_ = list;
        this.idssCardId_ = 0;
        this.gifUrl_ = aVar;
        this.gifUrlDark_ = aVar;
        this.uiType_ = 0;
        this.cachedSize = -1;
    }

    public yellow_tips_list_t addCopyWritings(a aVar) {
        aVar.getClass();
        if (this.copyWritings_.isEmpty()) {
            this.copyWritings_ = new ArrayList();
        }
        this.copyWritings_.add(aVar);
        return this;
    }

    public yellow_tips_list_t addImageUrl(a aVar) {
        aVar.getClass();
        if (this.imageUrl_.isEmpty()) {
            this.imageUrl_ = new ArrayList();
        }
        this.imageUrl_.add(aVar);
        return this;
    }

    public yellow_tips_list_t addSecondLine(a aVar) {
        aVar.getClass();
        if (this.secondLine_.isEmpty()) {
            this.secondLine_ = new ArrayList();
        }
        this.secondLine_.add(aVar);
        return this;
    }

    public yellow_tips_list_t addTrafficLimitInfoId(a aVar) {
        aVar.getClass();
        if (this.trafficLimitInfoId_.isEmpty()) {
            this.trafficLimitInfoId_ = new ArrayList();
        }
        this.trafficLimitInfoId_.add(aVar);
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

    public int getSerializedSize() {
        int iT;
        int iG = 0;
        if (hasTitle()) {
            iT = CodedOutputStreamMicro.f(1, getTitle());
        } else {
            iT = 0;
        }
        if (hasSubTitle()) {
            iT += CodedOutputStreamMicro.f(2, getSubTitle());
        }
        if (hasAssistInfo()) {
            iT += CodedOutputStreamMicro.f(3, getAssistInfo());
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
        if (hasTipsCopy()) {
            iT += CodedOutputStreamMicro.f(8, getTipsCopy());
        }
        if (hasTipsBroadcast()) {
            iT += CodedOutputStreamMicro.f(9, getTipsBroadcast());
        }
        if (hasExpalnTitle()) {
            iT += CodedOutputStreamMicro.f(10, getExpalnTitle());
        }
        if (hasRoadName()) {
            iT += CodedOutputStreamMicro.f(11, getRoadName());
        }
        if (hasLength()) {
            iT += CodedOutputStreamMicro.t(12, getLength());
        }
        if (hasType()) {
            iT += CodedOutputStreamMicro.t(13, getType());
        }
        if (hasPermitInfoId()) {
            iT += CodedOutputStreamMicro.f(14, getPermitInfoId());
        }
        if (hasRoadNo()) {
            iT += CodedOutputStreamMicro.t(15, getRoadNo());
        }
        if (hasJumpFlag()) {
            iT += CodedOutputStreamMicro.b(16, getJumpFlag());
        }
        if (hasPanelFlag()) {
            iT += CodedOutputStreamMicro.b(17, getPanelFlag());
        }
        if (hasEventId()) {
            iT += CodedOutputStreamMicro.v(18, getEventId());
        }
        if (hasTimeS()) {
            iT += CodedOutputStreamMicro.t(19, getTimeS());
        }
        Iterator<a> it2 = getImageUrlList().iterator();
        int iG2 = 0;
        while (it2.hasNext()) {
            iG2 += CodedOutputStreamMicro.g(it2.next());
        }
        int size = iT + iG2 + (getImageUrlList().size() * 2);
        Iterator<a> it3 = getCopyWritingsList().iterator();
        int iG3 = 0;
        while (it3.hasNext()) {
            iG3 += CodedOutputStreamMicro.g(it3.next());
        }
        int size2 = size + iG3 + (getCopyWritingsList().size() * 2);
        if (hasNewPattern()) {
            size2 += CodedOutputStreamMicro.b(22, getNewPattern());
        }
        if (hasExplainSubTitle()) {
            size2 += CodedOutputStreamMicro.f(23, getExplainSubTitle());
        }
        if (hasExplainBubble()) {
            size2 += CodedOutputStreamMicro.x(24, getExplainBubble());
        }
        if (hasDisplayPos()) {
            size2 += CodedOutputStreamMicro.t(25, getDisplayPos());
        }
        if (hasTipsType()) {
            size2 += CodedOutputStreamMicro.t(26, getTipsType());
        }
        if (hasTag()) {
            size2 += CodedOutputStreamMicro.f(27, getTag());
        }
        if (hasTagInfo()) {
            size2 += CodedOutputStreamMicro.f(28, getTagInfo());
        }
        if (hasFirstLine()) {
            size2 += CodedOutputStreamMicro.f(29, getFirstLine());
        }
        Iterator<a> it4 = getSecondLineList().iterator();
        int iG4 = 0;
        while (it4.hasNext()) {
            iG4 += CodedOutputStreamMicro.g(it4.next());
        }
        int size3 = size2 + iG4 + (getSecondLineList().size() * 2);
        if (hasRoutePreviewOff()) {
            size3 += CodedOutputStreamMicro.b(31, getRoutePreviewOff());
        }
        if (hasGroupId()) {
            size3 += CodedOutputStreamMicro.t(32, getGroupId());
        }
        if (hasRouteTagOff()) {
            size3 += CodedOutputStreamMicro.b(33, getRouteTagOff());
        }
        if (hasCityId()) {
            size3 += CodedOutputStreamMicro.f(34, getCityId());
        }
        if (hasButtonAction()) {
            size3 += CodedOutputStreamMicro.x(40, getButtonAction());
        }
        if (hasLittleAction()) {
            size3 += CodedOutputStreamMicro.x(41, getLittleAction());
        }
        if (hasMainAction()) {
            size3 += CodedOutputStreamMicro.x(42, getMainAction());
        }
        if (hasCarlimitInfoId()) {
            size3 += CodedOutputStreamMicro.f(43, getCarlimitInfoId());
        }
        Iterator<a> it5 = getTrafficLimitInfoIdList().iterator();
        while (it5.hasNext()) {
            iG += CodedOutputStreamMicro.g(it5.next());
        }
        int size4 = size3 + iG + (getTrafficLimitInfoIdList().size() * 2);
        if (hasIdssCardId()) {
            size4 += CodedOutputStreamMicro.t(45, getIdssCardId());
        }
        if (hasGifUrl()) {
            size4 += CodedOutputStreamMicro.f(46, getGifUrl());
        }
        if (hasGifUrlDark()) {
            size4 += CodedOutputStreamMicro.f(47, getGifUrlDark());
        }
        if (hasUiType()) {
            size4 += CodedOutputStreamMicro.t(48, getUiType());
        }
        this.cachedSize = size4;
        return size4;
    }

    public yellow_tips_list_t setCopyWritings(int i9, a aVar) {
        aVar.getClass();
        this.copyWritings_.set(i9, aVar);
        return this;
    }

    public yellow_tips_list_t setImageUrl(int i9, a aVar) {
        aVar.getClass();
        this.imageUrl_.set(i9, aVar);
        return this;
    }

    public yellow_tips_list_t setSecondLine(int i9, a aVar) {
        aVar.getClass();
        this.secondLine_.set(i9, aVar);
        return this;
    }

    public yellow_tips_list_t setTrafficLimitInfoId(int i9, a aVar) {
        aVar.getClass();
        this.trafficLimitInfoId_.set(i9, aVar);
        return this;
    }

    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasTitle()) {
            codedOutputStreamMicro.d0(1, getTitle());
        }
        if (hasSubTitle()) {
            codedOutputStreamMicro.d0(2, getSubTitle());
        }
        if (hasAssistInfo()) {
            codedOutputStreamMicro.d0(3, getAssistInfo());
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
        if (hasTipsCopy()) {
            codedOutputStreamMicro.d0(8, getTipsCopy());
        }
        if (hasTipsBroadcast()) {
            codedOutputStreamMicro.d0(9, getTipsBroadcast());
        }
        if (hasExpalnTitle()) {
            codedOutputStreamMicro.d0(10, getExpalnTitle());
        }
        if (hasRoadName()) {
            codedOutputStreamMicro.d0(11, getRoadName());
        }
        if (hasLength()) {
            codedOutputStreamMicro.r0(12, getLength());
        }
        if (hasType()) {
            codedOutputStreamMicro.r0(13, getType());
        }
        if (hasPermitInfoId()) {
            codedOutputStreamMicro.d0(14, getPermitInfoId());
        }
        if (hasRoadNo()) {
            codedOutputStreamMicro.r0(15, getRoadNo());
        }
        if (hasJumpFlag()) {
            codedOutputStreamMicro.Z(16, getJumpFlag());
        }
        if (hasPanelFlag()) {
            codedOutputStreamMicro.Z(17, getPanelFlag());
        }
        if (hasEventId()) {
            codedOutputStreamMicro.t0(18, getEventId());
        }
        if (hasTimeS()) {
            codedOutputStreamMicro.r0(19, getTimeS());
        }
        Iterator<a> it2 = getImageUrlList().iterator();
        while (it2.hasNext()) {
            codedOutputStreamMicro.d0(20, it2.next());
        }
        Iterator<a> it3 = getCopyWritingsList().iterator();
        while (it3.hasNext()) {
            codedOutputStreamMicro.d0(21, it3.next());
        }
        if (hasNewPattern()) {
            codedOutputStreamMicro.Z(22, getNewPattern());
        }
        if (hasExplainSubTitle()) {
            codedOutputStreamMicro.d0(23, getExplainSubTitle());
        }
        if (hasExplainBubble()) {
            codedOutputStreamMicro.v0(24, getExplainBubble());
        }
        if (hasDisplayPos()) {
            codedOutputStreamMicro.r0(25, getDisplayPos());
        }
        if (hasTipsType()) {
            codedOutputStreamMicro.r0(26, getTipsType());
        }
        if (hasTag()) {
            codedOutputStreamMicro.d0(27, getTag());
        }
        if (hasTagInfo()) {
            codedOutputStreamMicro.d0(28, getTagInfo());
        }
        if (hasFirstLine()) {
            codedOutputStreamMicro.d0(29, getFirstLine());
        }
        Iterator<a> it4 = getSecondLineList().iterator();
        while (it4.hasNext()) {
            codedOutputStreamMicro.d0(30, it4.next());
        }
        if (hasRoutePreviewOff()) {
            codedOutputStreamMicro.Z(31, getRoutePreviewOff());
        }
        if (hasGroupId()) {
            codedOutputStreamMicro.r0(32, getGroupId());
        }
        if (hasRouteTagOff()) {
            codedOutputStreamMicro.Z(33, getRouteTagOff());
        }
        if (hasCityId()) {
            codedOutputStreamMicro.d0(34, getCityId());
        }
        if (hasButtonAction()) {
            codedOutputStreamMicro.v0(40, getButtonAction());
        }
        if (hasLittleAction()) {
            codedOutputStreamMicro.v0(41, getLittleAction());
        }
        if (hasMainAction()) {
            codedOutputStreamMicro.v0(42, getMainAction());
        }
        if (hasCarlimitInfoId()) {
            codedOutputStreamMicro.d0(43, getCarlimitInfoId());
        }
        Iterator<a> it5 = getTrafficLimitInfoIdList().iterator();
        while (it5.hasNext()) {
            codedOutputStreamMicro.d0(44, it5.next());
        }
        if (hasIdssCardId()) {
            codedOutputStreamMicro.r0(45, getIdssCardId());
        }
        if (hasGifUrl()) {
            codedOutputStreamMicro.d0(46, getGifUrl());
        }
        if (hasGifUrlDark()) {
            codedOutputStreamMicro.d0(47, getGifUrlDark());
        }
        if (hasUiType()) {
            codedOutputStreamMicro.r0(48, getUiType());
        }
    }
}
