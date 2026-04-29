package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.IResourceInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssChannelInfo implements IResourceInfo, Parcelable {
    public static final int ADDED = 2;
    public static final int ADDING = 1;
    public static final Parcelable.Creator<RssChannelInfo> CREATOR = new C21831a();
    public static final int UNADDED = 0;
    private int accountId;
    private int addState;
    private String appurl;
    private int available;
    private String cataId;
    private String cataName;
    private String channel;
    private int episode;
    private String externalId;
    private int focus;
    private String imgUrl;
    private String jsonStr;
    private String logoUrl;
    private String msg;
    private int needLogin;
    private int needRegist;
    private int resourceType;
    private int sorder;
    private String usable;
    private int useClientTool;
    private String uuid;
    private String videoOwner;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssChannelInfo$a */
    public class C21831a implements Parcelable.Creator<RssChannelInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssChannelInfo createFromParcel(Parcel source) {
            return new RssChannelInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssChannelInfo[] newArray(int size) {
            return new RssChannelInfo[size];
        }
    }

    public RssChannelInfo() {
        this.resourceType = -1;
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public boolean canCancelSub() {
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAccountId() {
        return this.accountId;
    }

    public int getAddState() {
        return this.addState;
    }

    public String getAppurl() {
        return this.appurl;
    }

    public int getAvailable() {
        return this.available;
    }

    public String getCataId() {
        return this.cataId;
    }

    public String getCataName() {
        return this.cataName;
    }

    public String getChannel() {
        return this.channel;
    }

    public int getEpisode() {
        return this.episode;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public int getFocus() {
        return this.focus;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getJsonStr() {
        return this.jsonStr;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getNeedLogin() {
        return this.needLogin;
    }

    public int getNeedRegist() {
        return this.needRegist;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public int getSorder() {
        return this.sorder;
    }

    public String getUsable() {
        return this.usable;
    }

    public int getUseClientTool() {
        return this.useClientTool;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getVideoOwner() {
        return this.videoOwner;
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public int myResourceType() {
        return this.resourceType;
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public String mySiteId() {
        return this.uuid;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public void setAddState(int addState) {
        this.addState = addState;
    }

    public void setAppurl(String appurl) {
        this.appurl = appurl;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public void setCataId(String cataId) {
        this.cataId = cataId;
    }

    public void setCataName(String cataName) {
        this.cataName = cataName;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setEpisode(int episode) {
        this.episode = episode;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public void setFocus(int focus) {
        this.focus = focus;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setJsonStr(String jsonStr) {
        this.jsonStr = jsonStr;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setNeedLogin(int needLogin) {
        this.needLogin = needLogin;
    }

    public void setNeedRegist(int needRegist) {
        this.needRegist = needRegist;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setSorder(int sorder) {
        this.sorder = sorder;
    }

    public void setUsable(String usable) {
        this.usable = usable;
    }

    public void setUseClientTool(int useClientTool) {
        this.useClientTool = useClientTool;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setVideoOwner(String videoOwner) {
        this.videoOwner = videoOwner;
    }

    public String toString() {
        return "RssChannelInfo{uuid='" + this.uuid + "', channel='" + this.channel + "', cataId='" + this.cataId + "', cataName='" + this.cataName + "', imgUrl='" + this.imgUrl + "', sorder=" + this.sorder + ", addState=" + this.addState + ", resourceType=" + this.resourceType + ", videoOwner='" + this.videoOwner + "', available=" + this.available + ", logoUrl='" + this.logoUrl + "', focus=" + this.focus + ", needLogin=" + this.needLogin + ", needRegist=" + this.needRegist + ", accountId=" + this.accountId + ", useClientTool=" + this.useClientTool + ", episode=" + this.episode + ", msg='" + this.msg + "', usable='" + this.usable + "', externalId='" + this.externalId + "', jsonStr='" + this.jsonStr + "', appurl='" + this.appurl + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uuid);
        dest.writeString(this.channel);
        dest.writeString(this.cataId);
        dest.writeString(this.cataName);
        dest.writeString(this.imgUrl);
        dest.writeInt(this.sorder);
        dest.writeInt(this.addState);
        dest.writeInt(this.resourceType);
        dest.writeString(this.videoOwner);
        dest.writeInt(this.available);
        dest.writeString(this.logoUrl);
        dest.writeInt(this.focus);
        dest.writeInt(this.needLogin);
        dest.writeInt(this.needRegist);
        dest.writeInt(this.accountId);
        dest.writeInt(this.useClientTool);
        dest.writeInt(this.episode);
        dest.writeString(this.msg);
        dest.writeString(this.usable);
        dest.writeString(this.externalId);
        dest.writeString(this.jsonStr);
        dest.writeString(this.appurl);
    }

    public RssChannelInfo(Parcel in2) {
        this.resourceType = -1;
        this.uuid = in2.readString();
        this.channel = in2.readString();
        this.cataId = in2.readString();
        this.cataName = in2.readString();
        this.imgUrl = in2.readString();
        this.sorder = in2.readInt();
        this.addState = in2.readInt();
        this.resourceType = in2.readInt();
        this.videoOwner = in2.readString();
        this.available = in2.readInt();
        this.logoUrl = in2.readString();
        this.focus = in2.readInt();
        this.needLogin = in2.readInt();
        this.needRegist = in2.readInt();
        this.accountId = in2.readInt();
        this.useClientTool = in2.readInt();
        this.episode = in2.readInt();
        this.msg = in2.readString();
        this.usable = in2.readString();
        this.externalId = in2.readString();
        this.jsonStr = in2.readString();
        this.appurl = in2.readString();
    }
}
