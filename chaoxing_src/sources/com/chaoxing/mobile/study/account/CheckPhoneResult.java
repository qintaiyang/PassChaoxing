package com.chaoxing.mobile.study.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class CheckPhoneResult implements Parcelable {
    public static final Parcelable.Creator<CheckPhoneResult> CREATOR = new C22030a();
    private int mustPhone;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.CheckPhoneResult$a */
    public class C22030a implements Parcelable.Creator<CheckPhoneResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckPhoneResult createFromParcel(Parcel in2) {
            return new CheckPhoneResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CheckPhoneResult[] newArray(int size) {
            return new CheckPhoneResult[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getMustPhone() {
        return this.mustPhone;
    }

    public void setMustPhone(int mustPhone) {
        this.mustPhone = mustPhone;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mustPhone);
    }

    public CheckPhoneResult(Parcel in2) {
        this.mustPhone = in2.readInt();
    }
}
