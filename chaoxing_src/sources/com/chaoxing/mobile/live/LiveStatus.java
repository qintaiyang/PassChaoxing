package com.chaoxing.mobile.live;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveStatus implements Parcelable {
    public static final Parcelable.Creator<LiveStatus> CREATOR = new C16553a();
    private int forward;
    private int ifreview;
    private int isdelete;
    private String liveId;
    private int livestatus;
    private int reviewCount;
    private int reward;
    private String streamName;
    private String vdoid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveStatus$a */
    public class C16553a implements Parcelable.Creator<LiveStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveStatus createFromParcel(Parcel source) {
            return new LiveStatus(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveStatus[] newArray(int size) {
            return new LiveStatus[size];
        }
    }

    public LiveStatus() {
        this.livestatus = -1;
        this.forward = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equalsStatus(LiveStatus liveStatus) {
        return liveStatus != null && getIfreview() == liveStatus.getIfreview() && getReviewCount() == liveStatus.getReviewCount() && getLivestatus() == liveStatus.getLivestatus();
    }

    public int getForward() {
        return this.forward;
    }

    public int getIfreview() {
        return this.ifreview;
    }

    public int getIsDelete() {
        return this.isdelete;
    }

    public String getLiveId() {
        return this.liveId;
    }

    public int getLivestatus() {
        return this.livestatus;
    }

    public int getReviewCount() {
        return this.reviewCount;
    }

    public int getReward() {
        return this.reward;
    }

    public String getStreamName() {
        return this.streamName;
    }

    public String getVdoid() {
        return this.vdoid;
    }

    public void setForward(int forward) {
        this.forward = forward;
    }

    public void setIfreview(int ifreview) {
        this.ifreview = ifreview;
    }

    public void setIsDelete(int isDelete) {
        this.isdelete = isDelete;
    }

    public void setLiveId(String liveId) {
        this.liveId = liveId;
    }

    public void setLivestatus(int livestatus) {
        this.livestatus = livestatus;
    }

    public void setReviewCount(int reviewCount) {
        this.reviewCount = reviewCount;
    }

    public void setReward(int reward) {
        this.reward = reward;
    }

    public void setStreamName(String streamName) {
        this.streamName = streamName;
    }

    public void setVdoid(String vdoid) {
        this.vdoid = vdoid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.ifreview);
        dest.writeString(this.vdoid);
        dest.writeInt(this.reviewCount);
        dest.writeInt(this.livestatus);
        dest.writeString(this.streamName);
        dest.writeString(this.liveId);
        dest.writeInt(this.reward);
        dest.writeInt(this.forward);
        dest.writeInt(this.isdelete);
    }

    public LiveStatus(Parcel in2) {
        this.livestatus = -1;
        this.forward = 1;
        this.ifreview = in2.readInt();
        this.vdoid = in2.readString();
        this.reviewCount = in2.readInt();
        this.livestatus = in2.readInt();
        this.streamName = in2.readString();
        this.liveId = in2.readString();
        this.reward = in2.readInt();
        this.forward = in2.readInt();
        this.isdelete = in2.readInt();
    }
}
