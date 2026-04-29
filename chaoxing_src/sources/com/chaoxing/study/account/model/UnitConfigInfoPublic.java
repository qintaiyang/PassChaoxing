package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitConfigInfoPublic implements Parcelable {
    public static final Parcelable.Creator<UnitConfigInfoPublic> CREATOR = new C24095a();
    private int fid;
    private String schoolname;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.UnitConfigInfoPublic$a */
    public class C24095a implements Parcelable.Creator<UnitConfigInfoPublic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitConfigInfoPublic createFromParcel(Parcel parcel) {
            return new UnitConfigInfoPublic(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitConfigInfoPublic[] newArray(int i11) {
            return new UnitConfigInfoPublic[i11];
        }
    }

    public UnitConfigInfoPublic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitConfigInfoPublic(Parcel parcel) {
        this.fid = parcel.readInt();
        this.schoolname = parcel.readString();
        this.uname = parcel.readString();
    }

    public int getFid() {
        return this.fid;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public String getUname() {
        return this.uname;
    }

    public void setFid(int i11) {
        this.fid = i11;
    }

    public void setSchoolname(String str) {
        this.schoolname = str;
    }

    public void setUname(String str) {
        this.uname = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.fid);
        parcel.writeString(this.schoolname);
        parcel.writeString(this.uname);
    }
}
