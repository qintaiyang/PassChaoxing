package com.chaoxing.mobile.login.personalInfo;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UnitItem implements Parcelable {
    public static final Parcelable.Creator<UnitItem> CREATOR = new C16822a();
    private int fid;

    /* renamed from: id */
    private long f59831id;
    private String originalUname;
    private long recoverId;
    private String uname;
    private String unitname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.UnitItem$a */
    public class C16822a implements Parcelable.Creator<UnitItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitItem createFromParcel(Parcel in2) {
            return new UnitItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitItem[] newArray(int size) {
            return new UnitItem[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getFid() {
        return this.fid;
    }

    public long getId() {
        return this.f59831id;
    }

    public String getOriginalUname() {
        return this.originalUname;
    }

    public long getRecoverId() {
        return this.recoverId;
    }

    public String getUname() {
        return this.uname;
    }

    public String getUnitname() {
        return this.unitname;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setId(long id2) {
        this.f59831id = id2;
    }

    public void setOriginalUname(String originalUname) {
        this.originalUname = originalUname;
    }

    public void setRecoverId(long recoverId) {
        this.recoverId = recoverId;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public void setUnitname(String unitname) {
        this.unitname = unitname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeString(this.uname);
        dest.writeString(this.unitname);
        dest.writeLong(this.recoverId);
        dest.writeString(this.originalUname);
        dest.writeLong(this.f59831id);
    }

    public UnitItem(Parcel in2) {
        this.fid = in2.readInt();
        this.uname = in2.readString();
        this.unitname = in2.readString();
        this.recoverId = in2.readLong();
        this.originalUname = in2.readString();
        this.f59831id = in2.readLong();
    }
}
