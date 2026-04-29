package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResMicroCourse implements Parcelable {
    public static final Parcelable.Creator<ResMicroCourse> CREATOR = new C20882a();
    private String cover;
    private long insertTime;
    private String puid;
    private String title;
    private String url;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResMicroCourse$a */
    public class C20882a implements Parcelable.Creator<ResMicroCourse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResMicroCourse createFromParcel(Parcel in2) {
            return new ResMicroCourse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResMicroCourse[] newArray(int size) {
            return new ResMicroCourse[size];
        }
    }

    public ResMicroCourse(Parcel in2) {
        this.cover = in2.readString();
        this.insertTime = in2.readLong();
        this.puid = in2.readString();
        this.title = in2.readString();
        this.url = in2.readString();
        this.uuid = in2.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCover() {
        return this.cover;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cover);
        dest.writeLong(this.insertTime);
        dest.writeString(this.puid);
        dest.writeString(this.title);
        dest.writeString(this.url);
        dest.writeString(this.uuid);
    }

    public ResMicroCourse() {
    }
}
