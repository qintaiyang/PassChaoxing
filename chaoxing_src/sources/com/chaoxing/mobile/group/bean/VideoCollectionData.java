package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VideoCollectionData implements Parcelable {
    public static final Parcelable.Creator<VideoCollectionData> CREATOR = new C13729a();
    private String coverUrl;
    private String title;
    private long updateTime;
    private String uuid;
    private String videoCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.VideoCollectionData$a */
    public class C13729a implements Parcelable.Creator<VideoCollectionData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoCollectionData createFromParcel(Parcel source) {
            return new VideoCollectionData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoCollectionData[] newArray(int size) {
            return new VideoCollectionData[size];
        }
    }

    public VideoCollectionData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoCollectionData(Parcel in2) {
        this.uuid = in2.readString();
        this.title = in2.readString();
        this.coverUrl = in2.readString();
        this.updateTime = in2.readLong();
        this.videoCount = in2.readString();
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getVideoCount() {
        return this.videoCount;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setVideoCount(String videoCount) {
        this.videoCount = videoCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uuid);
        dest.writeString(this.title);
        dest.writeString(this.coverUrl);
        dest.writeLong(this.updateTime);
        dest.writeString(this.videoCount);
    }
}
