package com.chaoxing.mobile.main.Model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CurrentUserAuth implements Parcelable {
    public static final Parcelable.Creator<CurrentUserAuth> CREATOR = new C16881a();
    private int role;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.Model.CurrentUserAuth$a */
    public class C16881a implements Parcelable.Creator<CurrentUserAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CurrentUserAuth createFromParcel(Parcel in2) {
            return new CurrentUserAuth(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CurrentUserAuth[] newArray(int size) {
            return new CurrentUserAuth[size];
        }
    }

    public CurrentUserAuth(Parcel in2) {
        this.role = in2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getRole() {
        return this.role;
    }

    public boolean isCustomerService() {
        return this.role == 2;
    }

    public boolean isManager() {
        return this.role == 1;
    }

    public void setRole(int role) {
        this.role = role;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.role);
    }

    public CurrentUserAuth() {
    }
}
