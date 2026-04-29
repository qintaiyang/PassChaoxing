package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TransInfo implements Parcelable {
    public static final Parcelable.Creator<TransInfo> CREATOR = new C13648a();
    private String aid;
    private String appid;
    private String appname;
    private String appurl;
    private int available;
    private int bind;
    private String cataid;
    private String description;
    private int isWebapp;
    private String loginUrl;
    private String loginkey;
    private String logopath;
    private int logoshowtype;
    private int needLogin;
    private int needRegist;
    private int norder;
    private String otherConfig;
    private String properties;
    private int rights;
    private String usable;
    private int useClientTool;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TransInfo$a */
    public class C13648a implements Parcelable.Creator<TransInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransInfo createFromParcel(Parcel in2) {
            return new TransInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TransInfo[] newArray(int size) {
            return new TransInfo[size];
        }
    }

    public TransInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TransInfo(Parcel in2) {
        this.aid = in2.readString();
        this.appid = in2.readString();
        this.appname = in2.readString();
        this.appurl = in2.readString();
        this.available = in2.readInt();
        this.bind = in2.readInt();
        this.cataid = in2.readString();
        this.description = in2.readString();
        this.isWebapp = in2.readInt();
        this.loginUrl = in2.readString();
        this.loginkey = in2.readString();
        this.logopath = in2.readString();
        this.logoshowtype = in2.readInt();
        this.needLogin = in2.readInt();
        this.needRegist = in2.readInt();
        this.norder = in2.readInt();
        this.otherConfig = in2.readString();
        this.properties = in2.readString();
        this.rights = in2.readInt();
        this.usable = in2.readString();
        this.useClientTool = in2.readInt();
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

    public String getDescription() {
        return this.description;
    }

    public int getIsWebapp() {
        return this.isWebapp;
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

    public String getOtherConfig() {
        return this.otherConfig;
    }

    public String getProperties() {
        return this.properties;
    }

    public int getRights() {
        return this.rights;
    }

    public String getUsable() {
        return this.usable;
    }

    public int getUseClientTool() {
        return this.useClientTool;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public void setAppname(String appname) {
        this.appname = appname;
    }

    public void setAppurl(String appurl) {
        this.appurl = appurl;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public void setBind(int bind) {
        this.bind = bind;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setIsWebapp(int isWebapp) {
        this.isWebapp = isWebapp;
    }

    public void setLoginUrl(String loginUrl) {
        this.loginUrl = loginUrl;
    }

    public void setLoginkey(String loginkey) {
        this.loginkey = loginkey;
    }

    public void setLogopath(String logopath) {
        this.logopath = logopath;
    }

    public void setLogoshowtype(int logoshowtype) {
        this.logoshowtype = logoshowtype;
    }

    public void setNeedLogin(int needLogin) {
        this.needLogin = needLogin;
    }

    public void setNeedRegist(int needRegist) {
        this.needRegist = needRegist;
    }

    public void setNorder(int norder) {
        this.norder = norder;
    }

    public void setOtherConfig(String otherConfig) {
        this.otherConfig = otherConfig;
    }

    public void setProperties(String properties) {
        this.properties = properties;
    }

    public void setRights(int rights) {
        this.rights = rights;
    }

    public void setUsable(String usable) {
        this.usable = usable;
    }

    public void setUseClientTool(int useClientTool) {
        this.useClientTool = useClientTool;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.aid);
        dest.writeString(this.appid);
        dest.writeString(this.appname);
        dest.writeString(this.appurl);
        dest.writeInt(this.available);
        dest.writeInt(this.bind);
        dest.writeString(this.cataid);
        dest.writeString(this.description);
        dest.writeInt(this.isWebapp);
        dest.writeString(this.loginUrl);
        dest.writeString(this.loginkey);
        dest.writeString(this.logopath);
        dest.writeInt(this.logoshowtype);
        dest.writeInt(this.needLogin);
        dest.writeInt(this.needRegist);
        dest.writeInt(this.norder);
        dest.writeString(this.otherConfig);
        dest.writeString(this.properties);
        dest.writeInt(this.rights);
        dest.writeString(this.usable);
        dest.writeInt(this.useClientTool);
    }
}
