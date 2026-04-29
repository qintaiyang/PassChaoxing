package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OperationAuth implements Parcelable {
    public static final Parcelable.Creator<OperationAuth> CREATOR = new C22727a();
    private int role;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.OperationAuth$a */
    public class C22727a implements Parcelable.Creator<OperationAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OperationAuth createFromParcel(Parcel parcel) {
            return new OperationAuth(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OperationAuth[] newArray(int i11) {
            return new OperationAuth[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getRole() {
        return this.role;
    }

    public void setRole(int i11) {
        this.role = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.role);
    }

    public OperationAuth(Parcel parcel) {
        this.role = parcel.readInt();
    }
}
