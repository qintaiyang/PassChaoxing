package com.chaoxing.reminder.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LiveParams implements Parcelable {
    public static final Parcelable.Creator<LiveParams> CREATOR = new C23968a();
    private String ViewerName;
    private int chatRoomId;
    private ReplayUrl downUrl;
    private String iconUrl;
    private int ifRemind;
    private int ifReview;
    private int modeType;
    private String pageNum;
    private int puid;
    private PullLinks pullUrl;
    private String pushUrl;
    private String streamName;
    private String thumb;
    private int type;
    private String userName;
    private String vdoid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.bean.LiveParams$a */
    public class C23968a implements Parcelable.Creator<LiveParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveParams createFromParcel(Parcel parcel) {
            return new LiveParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveParams[] newArray(int i11) {
            return new LiveParams[i11];
        }
    }

    public LiveParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveParams(Parcel parcel) {
        this.streamName = parcel.readString();
        this.vdoid = parcel.readString();
        this.pushUrl = parcel.readString();
        this.puid = parcel.readInt();
        this.iconUrl = parcel.readString();
        this.userName = parcel.readString();
        this.ViewerName = parcel.readString();
        this.pullUrl = (PullLinks) parcel.readParcelable(PullLinks.class.getClassLoader());
        this.type = parcel.readInt();
        this.downUrl = (ReplayUrl) parcel.readParcelable(ReplayUrl.class.getClassLoader());
        this.modeType = parcel.readInt();
        this.ifReview = parcel.readInt();
        this.ifRemind = parcel.readInt();
        this.chatRoomId = parcel.readInt();
        this.pageNum = parcel.readString();
        this.thumb = parcel.readString();
    }

    public int getChatRoomId() {
        return this.chatRoomId;
    }

    public ReplayUrl getDownUrl() {
        return this.downUrl;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public int getIfRemind() {
        return this.ifRemind;
    }

    public int getIfReview() {
        return this.ifReview;
    }

    public int getModeType() {
        return this.modeType;
    }

    public String getPageNum() {
        return this.pageNum;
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

    public String getStreamName() {
        return this.streamName;
    }

    public String getThumb() {
        return this.thumb;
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

    public void setChatRoomId(int i11) {
        this.chatRoomId = i11;
    }

    public void setDownUrl(ReplayUrl replayUrl) {
        this.downUrl = replayUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setIfRemind(int i11) {
        this.ifRemind = i11;
    }

    public void setIfReview(int i11) {
        this.ifReview = i11;
    }

    public void setModeType(int i11) {
        this.modeType = i11;
    }

    public void setPageNum(String str) {
        this.pageNum = str;
    }

    public void setPuid(int i11) {
        this.puid = i11;
    }

    public void setPullUrl(PullLinks pullLinks) {
        this.pullUrl = pullLinks;
    }

    public void setPushUrl(String str) {
        this.pushUrl = str;
    }

    public void setStreamName(String str) {
        this.streamName = str;
    }

    public void setThumb(String str) {
        this.thumb = str;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setVdoid(String str) {
        this.vdoid = str;
    }

    public void setViewerName(String str) {
        this.ViewerName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.streamName);
        parcel.writeString(this.vdoid);
        parcel.writeString(this.pushUrl);
        parcel.writeInt(this.puid);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.userName);
        parcel.writeString(this.ViewerName);
        parcel.writeParcelable(this.pullUrl, i11);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.downUrl, i11);
        parcel.writeInt(this.modeType);
        parcel.writeInt(this.ifReview);
        parcel.writeInt(this.ifRemind);
        parcel.writeInt(this.chatRoomId);
        parcel.writeString(this.pageNum);
        parcel.writeString(this.thumb);
    }
}
