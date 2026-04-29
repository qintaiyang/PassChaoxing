package com.chaoxing.mobile.live;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveParams implements Parcelable {
    public static final Parcelable.Creator<LiveParams> CREATOR = new C16474a();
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
    private String liveIntroduceRichText;
    private long liveMaxTime;
    private String liveTitle;
    private int livestatus;
    private int modeType;
    private int puid;
    private PullLinks pullUrl;
    private String pushUrl;
    private String pwd;
    private int reward;
    private int showUserCountInLivingRoom;
    private String source;
    private String streamName;
    private String transferLogo;
    private int type;
    private String userName;
    private String vdoid;
    private String viewerUrl;
    private long watchMoment;
    private String ygDate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveParams$a */
    public class C16474a implements Parcelable.Creator<LiveParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveParams createFromParcel(Parcel in2) {
            return new LiveParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveParams[] newArray(int size) {
            return new LiveParams[size];
        }
    }

    public LiveParams() {
        this.chatRoomId = Integer.MIN_VALUE;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        LiveParams liveParams = (LiveParams) o11;
        if (this.streamName.equals(liveParams.streamName)) {
            return this.vdoid.equals(liveParams.vdoid);
        }
        return false;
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

    public String getLiveIntroduceRichText() {
        return this.liveIntroduceRichText;
    }

    public long getLiveMaxTime() {
        return this.liveMaxTime;
    }

    public String getLiveTitle() {
        return this.liveTitle;
    }

    public int getLivestatus() {
        return this.livestatus;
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

    public String getPwd() {
        return this.pwd;
    }

    public int getReward() {
        return this.reward;
    }

    public int getShowUserCountInLivingRoom() {
        return this.showUserCountInLivingRoom;
    }

    public String getSource() {
        return this.source;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public String getTransferLogo() {
        return this.transferLogo;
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

    public long getWatchMoment() {
        return this.watchMoment;
    }

    public String getYgDate() {
        return this.ygDate;
    }

    public int hashCode() {
        String str = this.streamName;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.vdoid;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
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

    public void setLiveIntroduceRichText(String liveIntroduceRichText) {
        this.liveIntroduceRichText = liveIntroduceRichText;
    }

    public void setLiveMaxTime(long liveMaxTime) {
        this.liveMaxTime = liveMaxTime;
    }

    public void setLiveTitle(String liveTitle) {
        this.liveTitle = liveTitle;
    }

    public void setLivestatus(int livestatus) {
        this.livestatus = livestatus;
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

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public void setReward(int reward) {
        this.reward = reward;
    }

    public void setShowUserCountInLivingRoom(int showUserCountInLivingRoom) {
        this.showUserCountInLivingRoom = showUserCountInLivingRoom;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setStreamName(String streamName) {
        this.streamName = streamName;
    }

    public void setTransferLogo(String transferLogo) {
        this.transferLogo = transferLogo;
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

    public void setWatchMoment(long watchMoment) {
        this.watchMoment = watchMoment;
    }

    public void setYgDate(String ygDate) {
        this.ygDate = ygDate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.streamName);
        dest.writeString(this.vdoid);
        dest.writeString(this.pushUrl);
        dest.writeInt(this.puid);
        dest.writeString(this.iconUrl);
        dest.writeString(this.userName);
        dest.writeString(this.ViewerName);
        dest.writeParcelable(this.pullUrl, flags);
        dest.writeInt(this.type);
        dest.writeParcelable(this.downUrl, flags);
        dest.writeInt(this.modeType);
        dest.writeInt(this.chatRoomId);
        dest.writeString(this.liveTitle);
        dest.writeString(this.liveIntroduce);
        dest.writeString(this.liveIntroduceRichText);
        dest.writeInt(this.livestatus);
        dest.writeString(this.source);
        dest.writeInt(this.directBroadcast);
        dest.writeInt(this.isYunShi);
        dest.writeString(this.viewerUrl);
        dest.writeString(this.liveId);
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
        dest.writeString(this.pwd);
        dest.writeInt(this.showUserCountInLivingRoom);
        dest.writeString(this.transferLogo);
    }

    public LiveParams(Parcel in2) {
        this.chatRoomId = Integer.MIN_VALUE;
        this.streamName = in2.readString();
        this.vdoid = in2.readString();
        this.pushUrl = in2.readString();
        this.puid = in2.readInt();
        this.iconUrl = in2.readString();
        this.userName = in2.readString();
        this.ViewerName = in2.readString();
        this.pullUrl = (PullLinks) in2.readParcelable(PullLinks.class.getClassLoader());
        this.type = in2.readInt();
        this.downUrl = (ReplayUrl) in2.readParcelable(ReplayUrl.class.getClassLoader());
        this.modeType = in2.readInt();
        this.chatRoomId = in2.readInt();
        this.liveTitle = in2.readString();
        this.liveIntroduce = in2.readString();
        this.liveIntroduceRichText = in2.readString();
        this.livestatus = in2.readInt();
        this.source = in2.readString();
        this.directBroadcast = in2.readInt();
        this.isYunShi = in2.readInt();
        this.viewerUrl = in2.readString();
        this.liveId = in2.readString();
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
        this.pwd = in2.readString();
        this.showUserCountInLivingRoom = in2.readInt();
        this.transferLogo = in2.readString();
    }
}
