package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicTagsInfo implements Parcelable {
    public static final Parcelable.Creator<TopicTagsInfo> CREATOR = new C13646a();
    private String bbsid;

    /* renamed from: id */
    private int f46797id;
    private long insertTime;
    private int isActive;
    private String name;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicTagsInfo$a */
    public class C13646a implements Parcelable.Creator<TopicTagsInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicTagsInfo createFromParcel(Parcel source) {
            return new TopicTagsInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicTagsInfo[] newArray(int size) {
            return new TopicTagsInfo[size];
        }
    }

    public TopicTagsInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicTagsInfo(Parcel in2) {
        this.bbsid = in2.readString();
        this.f46797id = in2.readInt();
        this.insertTime = in2.readLong();
        this.name = in2.readString();
        this.updateTime = in2.readLong();
        this.uuid = in2.readString();
        this.isActive = in2.readInt();
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public int getId() {
        return this.f46797id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getIsActive() {
        return this.isActive;
    }

    public String getName() {
        return this.name;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setBbsid(String pBbsid) {
        this.bbsid = pBbsid;
    }

    public void setId(int pId) {
        this.f46797id = pId;
    }

    public void setInsertTime(long pInsertTime) {
        this.insertTime = pInsertTime;
    }

    public void setIsActive(int pIsActive) {
        this.isActive = pIsActive;
    }

    public void setName(String pName) {
        this.name = pName;
    }

    public void setUpdateTime(long pUpdateTime) {
        this.updateTime = pUpdateTime;
    }

    public void setUuid(String pUuid) {
        this.uuid = pUuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bbsid);
        dest.writeInt(this.f46797id);
        dest.writeLong(this.insertTime);
        dest.writeString(this.name);
        dest.writeLong(this.updateTime);
        dest.writeString(this.uuid);
        dest.writeInt(this.isActive);
    }

    public void readFromParcel(Parcel source) {
        this.bbsid = source.readString();
        this.f46797id = source.readInt();
        this.insertTime = source.readLong();
        this.name = source.readString();
        this.updateTime = source.readLong();
        this.uuid = source.readString();
        this.isActive = source.readInt();
    }
}
