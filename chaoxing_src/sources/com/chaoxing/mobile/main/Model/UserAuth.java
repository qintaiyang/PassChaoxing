package com.chaoxing.mobile.main.Model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserAuth implements Parcelable {
    public static final Parcelable.Creator<UserAuth> CREATOR = new C16886a();
    private CurrentUserAuth operationAuth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.Model.UserAuth$a */
    public class C16886a implements Parcelable.Creator<UserAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserAuth createFromParcel(Parcel in2) {
            return new UserAuth(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserAuth[] newArray(int size) {
            return new UserAuth[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CurrentUserAuth getOperationAuth() {
        return this.operationAuth;
    }

    public void setOperationAuth(CurrentUserAuth operationAuth) {
        this.operationAuth = operationAuth;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.operationAuth, flags);
    }

    public UserAuth(Parcel in2) {
        this.operationAuth = (CurrentUserAuth) in2.readParcelable(CurrentUserAuth.class.getClassLoader());
    }
}
