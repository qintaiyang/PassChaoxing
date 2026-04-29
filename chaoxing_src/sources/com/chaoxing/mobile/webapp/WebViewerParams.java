package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebViewerParams implements Parcelable {
    public static final Parcelable.Creator<WebViewerParams> CREATOR = new C22875a();
    public static final int LOAD_TYPE_BOOKMARK_REMARKS = 4;
    public static final int LOAD_TYPE_BROWSER = 2;
    public static final int LOAD_TYPE_NEW_PAGE = 1;
    public static final int LOAD_TYPE_SELF = 0;
    public static final int LOAD_TYPE_VISIT_ADDRESS = 3;
    public static final int STATE_SHOW_BACK_BTN_ON_FRONT_PAGE = 0;
    public static final int STATE_SHOW_CLOSE_BTN_ON_FORWARD_PAGE = 1;
    public static final int STATE_SHOW_WEB_HOME_BTN = 1;
    public static final int STATE_SHOW_WEB_HOME_BTN_ON_FRONT_PAGE = 0;
    public static final int STATE_SYSTEMT_BTN_BACK_FALSE = 1;
    public static final int STATE_SYSTEMT_BTN_BACK_TRUE = 0;
    public static final int STATE_UNSHOW_BACK_BTN_ON_FRONT_PAGE = 1;
    public static final int STATE_UNSHOW_CLOSE_BTN_ON_FORWARD_PAGE = 0;
    public static final int STATE_UNSHOW_WEB_HOME_BTN = 0;
    public static final int STATE_UNSHOW_WEB_HOME_BTN_ON_FRONT_PAGE = 1;
    public static final int STATE_UNUSE_CLIENT_TOOL = 0;
    public static final int STATE_USE_CLIENT_TOOL = 1;
    public static final int STATE_USE_CLIENT_TOOL_RED_PACKET = 3;
    private int accountType;
    private String action;
    private int autoRotateFlag;
    private int cacheMode;
    private boolean canLandscape;
    private boolean canPull;
    private int checkLogin;
    private String content;
    private int curriculumJSInsertFlag;
    private int defaultFullScreen;
    private String extraUrl;
    private String extras;
    private int favoritesType;
    private String homeAction;
    private String homeBroadcastAction;
    public HashMap<String, Integer> hosts;
    private String html;
    private String imgUrl;
    private int isOffline;
    private int loadType;
    private int noreferrer;
    private String postData;
    private HashMap<String, String> postFields;
    private String referer;
    private HashMap<String, String> reportFields;
    private String reqHeader;
    private String requestMethod;
    private int requestSignFlag;
    private boolean scalability;
    private int screenCastEnable;
    private int showBackBtnOnFrontPage;
    private int showCloseBtnOnForwardPage;
    private int showWebHomeBtn;
    private int showWebHomeBtnOnFrontPage;
    private int systemBtnCanBack;
    private String title;
    private int toolbarType;
    private int transparentWebView;
    private String url;
    private int useClientTool;
    private int volumeEnable;
    private String webUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum METHOD_TYPES {
        GET,
        POST
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.WebViewerParams$a */
    public class C22875a implements Parcelable.Creator<WebViewerParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebViewerParams createFromParcel(Parcel source) {
            return new WebViewerParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WebViewerParams[] newArray(int size) {
            return new WebViewerParams[size];
        }
    }

    public WebViewerParams() {
        this.title = "";
        this.url = "";
        this.webUrl = "";
        this.imgUrl = "";
        this.content = "";
        this.postData = "";
        this.extraUrl = "";
        this.isOffline = 0;
        this.html = "";
        this.scalability = false;
        this.showCloseBtnOnForwardPage = 1;
        this.toolbarType = -1;
        this.canLandscape = false;
        this.cacheMode = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAccountType() {
        return this.accountType;
    }

    public String getAction() {
        return this.action;
    }

    public int getAutoRotateFlag() {
        return this.autoRotateFlag;
    }

    public int getCacheMode() {
        return this.cacheMode;
    }

    public int getCheckLogin() {
        return this.checkLogin;
    }

    public String getContent() {
        return this.content;
    }

    public int getCurriculumJSInsertFlag() {
        return this.curriculumJSInsertFlag;
    }

    public int getDefaultFullScreen() {
        return this.defaultFullScreen;
    }

    public String getExtraUrl() {
        return this.extraUrl;
    }

    public String getExtras() {
        return this.extras;
    }

    public int getFavoritesType() {
        return this.favoritesType;
    }

    public String getHomeAction() {
        return this.homeAction;
    }

    public String getHomeBroadcastAction() {
        return this.homeBroadcastAction;
    }

    public HashMap<String, Integer> getHosts() {
        return this.hosts;
    }

    public String getHtml() {
        return this.html;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getIsOffline() {
        return this.isOffline;
    }

    public int getLoadType() {
        return this.loadType;
    }

    public int getNoreferrer() {
        return this.noreferrer;
    }

    public String getPostData() {
        return this.postData;
    }

    public HashMap<String, String> getPostFields() {
        return this.postFields;
    }

    public String getReferer() {
        return this.referer;
    }

    public HashMap<String, String> getReportFields() {
        return this.reportFields;
    }

    public String getReqHeader() {
        return this.reqHeader;
    }

    public String getRequestMethod() {
        return this.requestMethod;
    }

    public int getRequestSignFlag() {
        return this.requestSignFlag;
    }

    public int getScreenCastEnable() {
        return this.screenCastEnable;
    }

    public int getShowBackBtnOnFrontPage() {
        return this.showBackBtnOnFrontPage;
    }

    public int getShowCloseBtnOnForwardPage() {
        return this.showCloseBtnOnForwardPage;
    }

    public int getShowWebHomeBtn() {
        return this.showWebHomeBtn;
    }

    public int getShowWebHomeBtnOnFrontPage() {
        return this.showWebHomeBtnOnFrontPage;
    }

    public int getSystemBtnCanBack() {
        return this.systemBtnCanBack;
    }

    public String getTitle() {
        return this.title;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getTransparentWebView() {
        return this.transparentWebView;
    }

    public String getUrl() {
        if (TextUtils.isEmpty(this.url)) {
            this.url = this.webUrl;
        }
        return this.url;
    }

    public int getUseClientTool() {
        return this.useClientTool;
    }

    public int getVolumeEnable() {
        return this.volumeEnable;
    }

    public boolean isCanLandscape() {
        return this.canLandscape;
    }

    public boolean isCanPull() {
        return this.canPull;
    }

    public boolean isScalability() {
        return this.scalability;
    }

    public void setAccountType(int accountType) {
        this.accountType = accountType;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setAutoRotateFlag(int autoRotateFlag) {
        this.autoRotateFlag = autoRotateFlag;
    }

    public void setCacheMode(int cacheMode) {
        this.cacheMode = cacheMode;
    }

    public void setCanLandscape(boolean canLandscape) {
        this.canLandscape = canLandscape;
    }

    public void setCanPull(boolean canPull) {
        this.canPull = canPull;
    }

    public void setCheckLogin(int checkLogin) {
        this.checkLogin = checkLogin;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCurriculumJSInsertFlag(int curriculumJSInsertFlag) {
        this.curriculumJSInsertFlag = curriculumJSInsertFlag;
    }

    public void setDefaultFullScreen(int defaultFullScreen) {
        this.defaultFullScreen = defaultFullScreen;
    }

    public void setExtraUrl(String extraUrl) {
        this.extraUrl = extraUrl;
    }

    public void setExtras(String extras) {
        this.extras = extras;
    }

    public void setFavoritesType(int favoritesType) {
        this.favoritesType = favoritesType;
    }

    public void setHomeAction(String homeAction) {
        this.homeAction = homeAction;
    }

    public void setHomeBroadcastAction(String homeBroadcastAction) {
        this.homeBroadcastAction = homeBroadcastAction;
    }

    public void setHosts(HashMap<String, Integer> hosts) {
        this.hosts = hosts;
    }

    public void setHtml(String html) {
        this.html = html;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setIsOffline(int isOffline) {
        this.isOffline = isOffline;
    }

    public void setLoadType(int loadType) {
        this.loadType = loadType;
    }

    public void setNoreferrer(int noreferrer) {
        this.noreferrer = noreferrer;
    }

    @Deprecated
    public void setPostData(String postData) {
        this.postData = postData;
    }

    public void setPostFields(HashMap<String, String> postFields) {
        this.postFields = postFields;
    }

    public void setReferer(String referer) {
        this.referer = referer;
    }

    public void setReportFields(HashMap<String, String> reportFields) {
        this.reportFields = reportFields;
    }

    public void setReqHeader(String reqHeader) {
        this.reqHeader = reqHeader;
    }

    public void setRequestMethod(String requestMethod) {
        this.requestMethod = requestMethod;
    }

    public void setRequestSignFlag(int requestSignFlag) {
        this.requestSignFlag = requestSignFlag;
    }

    public void setScalability(boolean scalability) {
        this.scalability = scalability;
    }

    public void setScreenCastControl(int enable) {
        this.screenCastEnable = enable;
    }

    public void setShowBackBtnOnFrontPage(int showBackBtnOnFrontPage) {
        this.showBackBtnOnFrontPage = showBackBtnOnFrontPage;
    }

    public void setShowCloseBtnOnForwardPage(int showCloseBtnOnForwardPage) {
        this.showCloseBtnOnForwardPage = showCloseBtnOnForwardPage;
    }

    public void setShowWebHomeBtn(int showWebHomeBtn) {
        this.showWebHomeBtn = showWebHomeBtn;
    }

    public void setShowWebHomeBtnOnFrontPage(int showWebHomeBtnOnFrontPage) {
        this.showWebHomeBtnOnFrontPage = showWebHomeBtnOnFrontPage;
    }

    public void setSystemBtnCanBack(int systemBtnCanBack) {
        this.systemBtnCanBack = systemBtnCanBack;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setTransparentWebView(int transparentWebView) {
        this.transparentWebView = transparentWebView;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUseClientTool(int useClientTool) {
        this.useClientTool = useClientTool;
    }

    public void setVolumeEnable(int volumeEnable) {
        this.volumeEnable = volumeEnable;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeString(this.url);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.imgUrl);
        parcel.writeString(this.content);
        parcel.writeString(this.postData);
        parcel.writeString(this.extraUrl);
        parcel.writeInt(this.loadType);
        parcel.writeInt(this.checkLogin);
        parcel.writeInt(this.accountType);
        parcel.writeByte(this.canPull ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isOffline);
        parcel.writeString(this.html);
        parcel.writeInt(this.useClientTool);
        parcel.writeInt(this.showWebHomeBtn);
        parcel.writeByte(this.scalability ? (byte) 1 : (byte) 0);
        parcel.writeString(this.action);
        parcel.writeInt(this.favoritesType);
        parcel.writeInt(this.showBackBtnOnFrontPage);
        parcel.writeInt(this.showWebHomeBtnOnFrontPage);
        parcel.writeString(this.homeAction);
        parcel.writeString(this.homeBroadcastAction);
        parcel.writeInt(this.systemBtnCanBack);
        parcel.writeInt(this.showCloseBtnOnForwardPage);
        parcel.writeInt(this.toolbarType);
        parcel.writeByte(this.canLandscape ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.curriculumJSInsertFlag);
        parcel.writeInt(this.transparentWebView);
        parcel.writeString(this.extras);
        parcel.writeInt(this.cacheMode);
        parcel.writeString(this.referer);
        parcel.writeInt(this.autoRotateFlag);
        parcel.writeInt(this.screenCastEnable);
        parcel.writeInt(this.volumeEnable);
        parcel.writeInt(this.defaultFullScreen);
        parcel.writeSerializable(this.postFields);
        parcel.writeSerializable(this.reportFields);
        parcel.writeString(this.reqHeader);
        parcel.writeString(this.requestMethod);
        parcel.writeSerializable(this.hosts);
        parcel.writeInt(this.noreferrer);
        parcel.writeInt(this.requestSignFlag);
    }

    public WebViewerParams(Parcel in2) {
        this.title = "";
        this.url = "";
        this.webUrl = "";
        this.imgUrl = "";
        this.content = "";
        this.postData = "";
        this.extraUrl = "";
        this.isOffline = 0;
        this.html = "";
        this.scalability = false;
        this.showCloseBtnOnForwardPage = 1;
        this.toolbarType = -1;
        this.canLandscape = false;
        this.cacheMode = -1;
        this.title = in2.readString();
        this.url = in2.readString();
        this.webUrl = in2.readString();
        this.imgUrl = in2.readString();
        this.content = in2.readString();
        this.postData = in2.readString();
        this.extraUrl = in2.readString();
        this.loadType = in2.readInt();
        this.checkLogin = in2.readInt();
        this.accountType = in2.readInt();
        this.canPull = in2.readByte() != 0;
        this.isOffline = in2.readInt();
        this.html = in2.readString();
        this.useClientTool = in2.readInt();
        this.showWebHomeBtn = in2.readInt();
        this.scalability = in2.readByte() != 0;
        this.action = in2.readString();
        this.favoritesType = in2.readInt();
        this.showBackBtnOnFrontPage = in2.readInt();
        this.showWebHomeBtnOnFrontPage = in2.readInt();
        this.homeAction = in2.readString();
        this.homeBroadcastAction = in2.readString();
        this.systemBtnCanBack = in2.readInt();
        this.showCloseBtnOnForwardPage = in2.readInt();
        this.toolbarType = in2.readInt();
        this.canLandscape = in2.readByte() != 0;
        this.curriculumJSInsertFlag = in2.readInt();
        this.transparentWebView = in2.readInt();
        this.extras = in2.readString();
        this.cacheMode = in2.readInt();
        this.referer = in2.readString();
        this.autoRotateFlag = in2.readInt();
        this.screenCastEnable = in2.readInt();
        this.volumeEnable = in2.readInt();
        this.defaultFullScreen = in2.readInt();
        this.postFields = (HashMap) in2.readSerializable();
        this.reportFields = (HashMap) in2.readSerializable();
        this.reqHeader = in2.readString();
        this.requestMethod = in2.readString();
        this.hosts = (HashMap) in2.readSerializable();
        this.noreferrer = in2.readInt();
        this.requestSignFlag = in2.readInt();
    }
}
