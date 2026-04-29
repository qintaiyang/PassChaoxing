package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LimiteLinkData implements Parcelable {
    public static final Parcelable.Creator<LimiteLinkData> CREATOR = new C8588a();
    private int deleted;
    private String fid;

    /* renamed from: id */
    private int f28160id;
    private String senTypeUuid;
    private int type;
    private long updateTime;
    private String value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.LimiteLinkData$a */
    public class C8588a implements Parcelable.Creator<LimiteLinkData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LimiteLinkData createFromParcel(Parcel source) {
            return new LimiteLinkData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LimiteLinkData[] newArray(int size) {
            return new LimiteLinkData[size];
        }
    }

    public LimiteLinkData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LimiteLinkData(Parcel in2) {
        this.f28160id = in2.readInt();
        this.type = in2.readInt();
        this.value = in2.readString();
        this.senTypeUuid = in2.readString();
        this.deleted = in2.readInt();
        this.fid = in2.readString();
        this.updateTime = in2.readLong();
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getFid() {
        return this.fid;
    }

    public int getId() {
        return this.f28160id;
    }

    public String getSenTypeUuid() {
        return this.senTypeUuid;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getValue() {
        return this.value;
    }

    public void setDeleted(int deleted) {
        this.deleted = deleted;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setId(int id2) {
        this.f28160id = id2;
    }

    public void setSenTypeUuid(String pSenTypeUuid) {
        this.senTypeUuid = pSenTypeUuid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f28160id);
        dest.writeInt(this.type);
        dest.writeString(this.value);
        dest.writeString(this.senTypeUuid);
        dest.writeInt(this.deleted);
        dest.writeString(this.fid);
        dest.writeLong(this.updateTime);
    }

    public void readFromParcel(Parcel source) {
        this.f28160id = source.readInt();
        this.type = source.readInt();
        this.value = source.readString();
        this.senTypeUuid = source.readString();
        this.deleted = source.readInt();
        this.fid = source.readString();
        this.updateTime = source.readLong();
    }
}
