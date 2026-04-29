package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MicroCourse implements Parcelable {
    public static final Parcelable.Creator<MicroCourse> CREATOR = new C8337a();
    private String cover;
    private String createrName;
    private String description;
    private long insertTime;
    private long lastedTime;
    private int pageCount;
    private int praiseCount;
    private String puid;
    private int readCount;
    private int status;
    private String title;
    private long updateTime;
    private String url;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.MicroCourse$a */
    public class C8337a implements Parcelable.Creator<MicroCourse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MicroCourse createFromParcel(Parcel parcel) {
            return new MicroCourse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MicroCourse[] newArray(int i11) {
            return new MicroCourse[i11];
        }
    }

    public MicroCourse(Parcel parcel) {
        this.cover = parcel.readString();
        this.insertTime = parcel.readLong();
        this.lastedTime = parcel.readLong();
        this.pageCount = parcel.readInt();
        this.praiseCount = parcel.readInt();
        this.puid = parcel.readString();
        this.readCount = parcel.readInt();
        this.status = parcel.readInt();
        this.title = parcel.readString();
        this.updateTime = parcel.readLong();
        this.url = parcel.readString();
        this.uuid = parcel.readString();
        this.createrName = parcel.readString();
        this.description = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCover() {
        return this.cover;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public String getDescription() {
        return this.description;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public long getLastedTime() {
        return this.lastedTime;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setCreaterName(String str) {
        this.createrName = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setInsertTime(long j11) {
        this.insertTime = j11;
    }

    public void setLastedTime(long j11) {
        this.lastedTime = j11;
    }

    public void setPageCount(int i11) {
        this.pageCount = i11;
    }

    public void setPraiseCount(int i11) {
        this.praiseCount = i11;
    }

    public void setPuid(String str) {
        this.puid = str;
    }

    public void setReadCount(int i11) {
        this.readCount = i11;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUpdateTime(long j11) {
        this.updateTime = j11;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.cover);
        parcel.writeLong(this.insertTime);
        parcel.writeLong(this.lastedTime);
        parcel.writeInt(this.pageCount);
        parcel.writeInt(this.praiseCount);
        parcel.writeString(this.puid);
        parcel.writeInt(this.readCount);
        parcel.writeInt(this.status);
        parcel.writeString(this.title);
        parcel.writeLong(this.updateTime);
        parcel.writeString(this.url);
        parcel.writeString(this.uuid);
        parcel.writeString(this.createrName);
        parcel.writeString(this.description);
    }

    public MicroCourse() {
    }
}
