package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ExternalReadDetailsInfo implements Parcelable {
    public static final Parcelable.Creator<ExternalReadDetailsInfo> CREATOR = new C19027a();

    /* renamed from: id */
    private int f69643id;
    private long insertTime;

    /* renamed from: ip */
    private String f69644ip;
    private String ipLocation;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.ExternalReadDetailsInfo$a */
    public class C19027a implements Parcelable.Creator<ExternalReadDetailsInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExternalReadDetailsInfo createFromParcel(Parcel source) {
            return new ExternalReadDetailsInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExternalReadDetailsInfo[] newArray(int size) {
            return new ExternalReadDetailsInfo[size];
        }
    }

    public ExternalReadDetailsInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ExternalReadDetailsInfo(Parcel in2) {
        this.f69643id = in2.readInt();
        this.ipLocation = in2.readString();
        this.f69644ip = in2.readString();
        this.insertTime = in2.readLong();
    }

    public int getId() {
        return this.f69643id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getIp() {
        return this.f69644ip;
    }

    public String getIpLocation() {
        return this.ipLocation;
    }

    public void setId(int pId) {
        this.f69643id = pId;
    }

    public void setInsertTime(long pInsertTime) {
        this.insertTime = pInsertTime;
    }

    public void setIp(String pIp) {
        this.f69644ip = pIp;
    }

    public void setIpLocation(String pIpLocation) {
        this.ipLocation = pIpLocation;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f69643id);
        dest.writeString(this.ipLocation);
        dest.writeString(this.f69644ip);
        dest.writeLong(this.insertTime);
    }
}
