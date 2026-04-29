package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SubjectSettings implements Parcelable {
    public static final Parcelable.Creator<SubjectSettings> CREATOR = new C8296a();
    private String aid;
    private String appid;
    private String appname;
    private String appurl;
    private int available;
    private int bind;
    private String cataid;
    private String cover;
    private String coverUrl;
    private String description;
    private String dxid;
    private int isWebapp;
    private int level;
    private String loginUrl;
    private String loginkey;
    private String logopath;
    private int logoshowtype;
    private int needLogin;
    private int needRegist;
    private int norder;
    private String npName;
    private String otherConfig;
    private String properties;
    private int rights;
    private SourceConfig sourceConfig;
    private String sourcePuid;
    private int toolbarType;
    private String usable;
    private int useClientTool;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.SubjectSettings$a */
    public class C8296a implements Parcelable.Creator<SubjectSettings> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubjectSettings createFromParcel(Parcel parcel) {
            return new SubjectSettings(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubjectSettings[] newArray(int i11) {
            return new SubjectSettings[i11];
        }
    }

    public SubjectSettings() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubjectSettings(Parcel parcel) {
        this.aid = parcel.readString();
        this.appid = parcel.readString();
        this.appname = parcel.readString();
        this.appurl = parcel.readString();
        this.available = parcel.readInt();
        this.bind = parcel.readInt();
        this.cataid = parcel.readString();
        this.description = parcel.readString();
        this.isWebapp = parcel.readInt();
        this.loginUrl = parcel.readString();
        this.loginkey = parcel.readString();
        this.logopath = parcel.readString();
        this.logoshowtype = parcel.readInt();
        this.needLogin = parcel.readInt();
        this.needRegist = parcel.readInt();
        this.norder = parcel.readInt();
        this.otherConfig = parcel.readString();
        this.properties = parcel.readString();
        this.rights = parcel.readInt();
        this.usable = parcel.readString();
        this.useClientTool = parcel.readInt();
        this.toolbarType = parcel.readInt();
        this.level = parcel.readInt();
        this.dxid = parcel.readString();
        this.npName = parcel.readString();
        this.coverUrl = parcel.readString();
        this.cover = parcel.readString();
        this.sourceConfig = (SourceConfig) parcel.readParcelable(SourceConfig.class.getClassLoader());
        this.sourcePuid = parcel.readString();
    }

    public String getAid() {
        return this.aid;
    }

    public String getAppid() {
        return this.appid;
    }

    public String getAppname() {
        return this.appname;
    }

    public String getAppurl() {
        return this.appurl;
    }

    public int getAvailable() {
        return this.available;
    }

    public int getBind() {
        return this.bind;
    }

    public String getCataid() {
        return this.cataid;
    }

    public String getCover() {
        return this.cover;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDxid() {
        return this.dxid;
    }

    public int getIsWebapp() {
        return this.isWebapp;
    }

    public int getLevel() {
        return this.level;
    }

    public String getLoginUrl() {
        return this.loginUrl;
    }

    public String getLoginkey() {
        return this.loginkey;
    }

    public String getLogopath() {
        return this.logopath;
    }

    public int getLogoshowtype() {
        return this.logoshowtype;
    }

    public int getNeedLogin() {
        return this.needLogin;
    }

    public int getNeedRegist() {
        return this.needRegist;
    }

    public int getNorder() {
        return this.norder;
    }

    public String getNpName() {
        return this.npName;
    }

    public String getOtherConfig() {
        return this.otherConfig;
    }

    public String getProperties() {
        return this.properties;
    }

    public int getRights() {
        return this.rights;
    }

    public SourceConfig getSourceConfig() {
        return this.sourceConfig;
    }

    public String getSourcePuid() {
        return this.sourcePuid;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String getUsable() {
        return this.usable;
    }

    public int getUseClientTool() {
        return this.useClientTool;
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setAppid(String str) {
        this.appid = str;
    }

    public void setAppname(String str) {
        this.appname = str;
    }

    public void setAppurl(String str) {
        this.appurl = str;
    }

    public void setAvailable(int i11) {
        this.available = i11;
    }

    public void setBind(int i11) {
        this.bind = i11;
    }

    public void setCataid(String str) {
        this.cataid = str;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDxid(String str) {
        this.dxid = str;
    }

    public void setIsWebapp(int i11) {
        this.isWebapp = i11;
    }

    public void setLevel(int i11) {
        this.level = i11;
    }

    public void setLoginUrl(String str) {
        this.loginUrl = str;
    }

    public void setLoginkey(String str) {
        this.loginkey = str;
    }

    public void setLogopath(String str) {
        this.logopath = str;
    }

    public void setLogoshowtype(int i11) {
        this.logoshowtype = i11;
    }

    public void setNeedLogin(int i11) {
        this.needLogin = i11;
    }

    public void setNeedRegist(int i11) {
        this.needRegist = i11;
    }

    public void setNorder(int i11) {
        this.norder = i11;
    }

    public void setNpName(String str) {
        this.npName = str;
    }

    public void setOtherConfig(String str) {
        this.otherConfig = str;
    }

    public void setProperties(String str) {
        this.properties = str;
    }

    public void setRights(int i11) {
        this.rights = i11;
    }

    public void setSourceConfig(SourceConfig sourceConfig) {
        this.sourceConfig = sourceConfig;
    }

    public void setSourcePuid(String str) {
        this.sourcePuid = str;
    }

    public void setToolbarType(int i11) {
        this.toolbarType = i11;
    }

    public void setUsable(String str) {
        this.usable = str;
    }

    public void setUseClientTool(int i11) {
        this.useClientTool = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.aid);
        parcel.writeString(this.appid);
        parcel.writeString(this.appname);
        parcel.writeString(this.appurl);
        parcel.writeInt(this.available);
        parcel.writeInt(this.bind);
        parcel.writeString(this.cataid);
        parcel.writeString(this.description);
        parcel.writeInt(this.isWebapp);
        parcel.writeString(this.loginUrl);
        parcel.writeString(this.loginkey);
        parcel.writeString(this.logopath);
        parcel.writeInt(this.logoshowtype);
        parcel.writeInt(this.needLogin);
        parcel.writeInt(this.needRegist);
        parcel.writeInt(this.norder);
        parcel.writeString(this.otherConfig);
        parcel.writeString(this.properties);
        parcel.writeInt(this.rights);
        parcel.writeString(this.usable);
        parcel.writeInt(this.useClientTool);
        parcel.writeInt(this.toolbarType);
        parcel.writeInt(this.level);
        parcel.writeString(this.dxid);
        parcel.writeString(this.npName);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.cover);
        parcel.writeParcelable(this.sourceConfig, i11);
        parcel.writeString(this.sourcePuid);
    }
}
