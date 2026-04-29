package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MoocLiveParams implements Parcelable {
    public static final Parcelable.Creator<MoocLiveParams> CREATOR = new C7414a();
    private String ViewerName;
    private ReplayUrl downUrl;
    private String iconUrl;
    private int liveState;
    private int modeType;
    private int puid;
    private PullLinks pullUrl;
    private String pushUrl;
    private String streamName;
    private int type;
    private String userName;
    private String vdoid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.MoocLiveParams$a */
    public class C7414a implements Parcelable.Creator<MoocLiveParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoocLiveParams createFromParcel(Parcel in2) {
            return new MoocLiveParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MoocLiveParams[] newArray(int size) {
            return new MoocLiveParams[size];
        }
    }

    public MoocLiveParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MoocLiveParams(Parcel in2) {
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
        this.liveState = in2.readInt();
        this.modeType = in2.readInt();
    }

    public ReplayUrl getDownUrl() {
        return this.downUrl;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public int getLiveState() {
        return this.liveState;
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

    public String getStreamName() {
        return this.streamName;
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

    public void setDownUrl(ReplayUrl downUrl) {
        this.downUrl = downUrl;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public void setLiveState(int liveState) {
        this.liveState = liveState;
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

    public void setStreamName(String streamName) {
        this.streamName = streamName;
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
        dest.writeInt(this.liveState);
        dest.writeInt(this.modeType);
    }
}
