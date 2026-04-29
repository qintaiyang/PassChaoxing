package com.chaoxing.mobile.study.home.mainpage2.video.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoLabel implements Parcelable {
    public static final Parcelable.Creator<VideoLabel> CREATOR = new C22503a();
    private String bbsid;

    /* renamed from: id */
    private int f83033id;
    private long insertTime;
    private int sort;
    private String title;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabel$a */
    public class C22503a implements Parcelable.Creator<VideoLabel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoLabel createFromParcel(Parcel in2) {
            return new VideoLabel(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoLabel[] newArray(int size) {
            return new VideoLabel[size];
        }
    }

    public VideoLabel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoLabel(Parcel in2) {
        this.bbsid = in2.readString();
        this.f83033id = in2.readInt();
        this.uuid = in2.readString();
        this.title = in2.readString();
        this.sort = in2.readInt();
        this.insertTime = in2.readLong();
        this.updateTime = in2.readLong();
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public int getId() {
        return this.f83033id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getSort() {
        return this.sort;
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

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setId(int id2) {
        this.f83033id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setSort(int sort) {
        this.sort = sort;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bbsid);
        dest.writeInt(this.f83033id);
        dest.writeString(this.uuid);
        dest.writeString(this.title);
        dest.writeInt(this.sort);
        dest.writeLong(this.insertTime);
        dest.writeLong(this.updateTime);
    }
}
