package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitDetail implements Parcelable {
    public static final Parcelable.Creator<UnitDetail> CREATOR = new C22729a();
    private String dxfid;
    private long fid;
    private String schoolname;
    private String status;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.UnitDetail$a */
    public class C22729a implements Parcelable.Creator<UnitDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitDetail createFromParcel(Parcel parcel) {
            return new UnitDetail(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitDetail[] newArray(int i11) {
            return new UnitDetail[i11];
        }
    }

    public UnitDetail() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitDetail(Parcel parcel) {
        this.fid = parcel.readLong();
        this.dxfid = parcel.readString();
        this.type = parcel.readInt();
        this.schoolname = parcel.readString();
        this.status = parcel.readString();
    }

    public String getDxfid() {
        return this.dxfid;
    }

    public long getFid() {
        return this.fid;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public String getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public void setDxfid(String str) {
        this.dxfid = str;
    }

    public void setFid(long j11) {
        this.fid = j11;
    }

    public void setSchoolname(String str) {
        this.schoolname = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.fid);
        parcel.writeString(this.dxfid);
        parcel.writeInt(this.type);
        parcel.writeString(this.schoolname);
        parcel.writeString(this.status);
    }
}
