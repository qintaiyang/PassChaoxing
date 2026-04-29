package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnableEditInfo implements Parcelable {
    public static final Parcelable.Creator<UnableEditInfo> CREATOR = new C24093a();
    private int department;
    private int displayname;
    private int email;
    private int phone;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.UnableEditInfo$a */
    public class C24093a implements Parcelable.Creator<UnableEditInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnableEditInfo createFromParcel(Parcel parcel) {
            return new UnableEditInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnableEditInfo[] newArray(int i11) {
            return new UnableEditInfo[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDepartment() {
        return this.department;
    }

    public int getDisplayname() {
        return this.displayname;
    }

    public int getEmail() {
        return this.email;
    }

    public int getPhone() {
        return this.phone;
    }

    public void setDepartment(int i11) {
        this.department = i11;
    }

    public void setDisplayname(int i11) {
        this.displayname = i11;
    }

    public void setEmail(int i11) {
        this.email = i11;
    }

    public void setPhone(int i11) {
        this.phone = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.phone);
        parcel.writeInt(this.displayname);
        parcel.writeInt(this.department);
        parcel.writeInt(this.email);
    }

    public UnableEditInfo(Parcel parcel) {
        this.phone = parcel.readInt();
        this.displayname = parcel.readInt();
        this.department = parcel.readInt();
        this.email = parcel.readInt();
    }
}
