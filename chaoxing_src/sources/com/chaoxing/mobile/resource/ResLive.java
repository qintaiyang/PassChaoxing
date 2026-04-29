package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.live.PullLinks;
import com.chaoxing.mobile.live.ReplayUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResLive implements Parcelable {
    public static final Parcelable.Creator<ResLive> CREATOR = new C20881a();
    private String ViewerName;
    private String chatName;
    private int chatRoomId;
    private String courseId;
    private String coverImgUrl;
    private int deleteInfo;
    private int directBroadcast;
    private ReplayUrl downUrl;
    private int forward;
    private String funconfig;
    private String iconUrl;
    private String introductionName;
    private int isYunShi;
    private String labelURL;
    private String liveId;
    private String liveIntroduce;
    private long liveMaxTime;
    private int liveState;
    private String liveTitle;
    private int livestatus;
    private String logo;
    private int modeType;
    private int puid;
    private PullLinks pullUrl;
    private String pushUrl;
    private int reward;
    private String source;
    private String streamName;
    private String subTitle;
    private String title;
    private int toolbarType;
    private int type;
    private String userName;
    private String vdoid;
    private String viewerUrl;
    private long watchCounts;
    private long watchMoment;
    private String ygDate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResLive$a */
    public class C20881a implements Parcelable.Creator<ResLive> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResLive createFromParcel(Parcel in2) {
            return new ResLive(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResLive[] newArray(int size) {
            return new ResLive[size];
        }
    }

    public ResLive() {
        this.chatRoomId = Integer.MIN_VALUE;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChatName() {
        return this.chatName;
    }

    public int getChatRoomId() {
        return this.chatRoomId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCoverImgUrl() {
        return this.coverImgUrl;
    }

    public int getDeleteInfo() {
        return this.deleteInfo;
    }

    public int getDirectBroadcast() {
        return this.directBroadcast;
    }

    public ReplayUrl getDownUrl() {
        return this.downUrl;
    }

    public int getForward() {
        return this.forward;
    }

    public String getFunconfig() {
        return this.funconfig;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getIntroductionName() {
        return this.introductionName;
    }

    public int getIsYunShi() {
        return this.isYunShi;
    }

    public String getLabelURL() {
        return this.labelURL;
    }

    public String getLiveId() {
        return this.liveId;
    }

    public String getLiveIntroduce() {
        return this.liveIntroduce;
    }

    public long getLiveMaxTime() {
        return this.liveMaxTime;
    }

    public int getLiveState() {
        return this.liveState;
    }

    public String getLiveTitle() {
        return this.liveTitle;
    }

    public int getLivestatus() {
        return this.livestatus;
    }

    public String getLogo() {
        return this.logo;
    }

    public int getModeType() {
        return this.modeType;
    }

    public int getPuid() {
        return this.puid;
    }

    public PullLinks getPullUrl() {
        return this.pullUrl;
    }

    public String getPushUrl() {
        return this.pushUrl;
    }

    public int getReward() {
        return this.reward;
    }

    public String getSource() {
        return this.source;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getType() {
        return this.type;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getVdoid() {
        return this.vdoid;
    }

    public String getViewerName() {
        return this.ViewerName;
    }

    public String getViewerUrl() {
        return this.viewerUrl;
    }

    public long getWatchCounts() {
        return this.watchCounts;
    }

    public long getWatchMoment() {
        return this.watchMoment;
    }

    public String getYgDate() {
        return this.ygDate;
    }

    public void setChatName(String chatName) {
        this.chatName = chatName;
    }

    public void setChatRoomId(int chatRoomId) {
        this.chatRoomId = chatRoomId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCoverImgUrl(String coverImgUrl) {
        this.coverImgUrl = coverImgUrl;
    }

    public void setDeleteInfo(int deleteInfo) {
        this.deleteInfo = deleteInfo;
    }

    public void setDirectBroadcast(int directBroadcast) {
        this.directBroadcast = directBroadcast;
    }

    public void setDownUrl(ReplayUrl downUrl) {
        this.downUrl = downUrl;
    }

    public void setForward(int forward) {
        this.forward = forward;
    }

    public void setFunconfig(String funconfig) {
        this.funconfig = funconfig;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public void setIntroductionName(String introductionName) {
        this.introductionName = introductionName;
    }

    public void setIsYunShi(int isYunShi) {
        this.isYunShi = isYunShi;
    }

    public void setLabelURL(String labelURL) {
        this.labelURL = labelURL;
    }

    public void setLiveId(String liveId) {
        this.liveId = liveId;
    }

    public void setLiveIntroduce(String liveIntroduce) {
        this.liveIntroduce = liveIntroduce;
    }

    public void setLiveMaxTime(long liveMaxTime) {
        this.liveMaxTime = liveMaxTime;
    }

    public void setLiveState(int liveState) {
        this.liveState = liveState;
    }

    public void setLiveTitle(String liveTitle) {
        this.liveTitle = liveTitle;
    }

    public void setLivestatus(int livestatus) {
        this.livestatus = livestatus;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setModeType(int modeType) {
        this.modeType = modeType;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setPullUrl(PullLinks pullUrl) {
        this.pullUrl = pullUrl;
    }

    public void setPushUrl(String pushUrl) {
        this.pushUrl = pushUrl;
    }

    public void setReward(int reward) {
        this.reward = reward;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setStreamName(String streamName) {
        this.streamName = streamName;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setVdoid(String vdoid) {
        this.vdoid = vdoid;
    }

    public void setViewerName(String viewerName) {
        this.ViewerName = viewerName;
    }

    public void setViewerUrl(String viewerUrl) {
        this.viewerUrl = viewerUrl;
    }

    public void setWatchCounts(long watchCounts) {
        this.watchCounts = watchCounts;
    }

    public void setWatchMoment(long watchMoment) {
        this.watchMoment = watchMoment;
    }

    public void setYgDate(String ygDate) {
        this.ygDate = ygDate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.liveId);
        dest.writeString(this.streamName);
        dest.writeString(this.logo);
        dest.writeString(this.subTitle);
        dest.writeString(this.title);
        dest.writeString(this.userName);
        dest.writeInt(this.toolbarType);
        dest.writeInt(this.type);
        dest.writeString(this.vdoid);
        dest.writeString(this.pushUrl);
        dest.writeInt(this.puid);
        dest.writeString(this.iconUrl);
        dest.writeString(this.ViewerName);
        dest.writeParcelable(this.pullUrl, flags);
        dest.writeParcelable(this.downUrl, flags);
        dest.writeInt(this.liveState);
        dest.writeInt(this.modeType);
        dest.writeInt(this.chatRoomId);
        dest.writeString(this.liveTitle);
        dest.writeString(this.liveIntroduce);
        dest.writeInt(this.livestatus);
        dest.writeString(this.source);
        dest.writeInt(this.directBroadcast);
        dest.writeInt(this.isYunShi);
        dest.writeString(this.viewerUrl);
        dest.writeString(this.courseId);
        dest.writeString(this.coverImgUrl);
        dest.writeString(this.ygDate);
        dest.writeInt(this.reward);
        dest.writeInt(this.forward);
        dest.writeInt(this.deleteInfo);
        dest.writeString(this.funconfig);
        dest.writeLong(this.liveMaxTime);
        dest.writeString(this.chatName);
        dest.writeString(this.introductionName);
        dest.writeString(this.labelURL);
        dest.writeLong(this.watchMoment);
        dest.writeLong(this.watchCounts);
    }

    public ResLive(Parcel in2) {
        this.chatRoomId = Integer.MIN_VALUE;
        this.liveId = in2.readString();
        this.streamName = in2.readString();
        this.logo = in2.readString();
        this.subTitle = in2.readString();
        this.title = in2.readString();
        this.userName = in2.readString();
        this.toolbarType = in2.readInt();
        this.type = in2.readInt();
        this.vdoid = in2.readString();
        this.pushUrl = in2.readString();
        this.puid = in2.readInt();
        this.iconUrl = in2.readString();
        this.ViewerName = in2.readString();
        this.pullUrl = (PullLinks) in2.readParcelable(PullLinks.class.getClassLoader());
        this.downUrl = (ReplayUrl) in2.readParcelable(ReplayUrl.class.getClassLoader());
        this.liveState = in2.readInt();
        this.modeType = in2.readInt();
        this.chatRoomId = in2.readInt();
        this.liveTitle = in2.readString();
        this.liveIntroduce = in2.readString();
        this.livestatus = in2.readInt();
        this.source = in2.readString();
        this.directBroadcast = in2.readInt();
        this.isYunShi = in2.readInt();
        this.viewerUrl = in2.readString();
        this.courseId = in2.readString();
        this.coverImgUrl = in2.readString();
        this.ygDate = in2.readString();
        this.reward = in2.readInt();
        this.forward = in2.readInt();
        this.deleteInfo = in2.readInt();
        this.funconfig = in2.readString();
        this.liveMaxTime = in2.readLong();
        this.chatName = in2.readString();
        this.introductionName = in2.readString();
        this.labelURL = in2.readString();
        this.watchMoment = in2.readLong();
        this.watchCounts = in2.readLong();
    }
}
