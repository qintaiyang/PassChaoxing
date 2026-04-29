package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserPositionAndWorkplace implements Parcelable {
    public static final Parcelable.Creator<UserPositionAndWorkplace> CREATOR = new C22733a();
    private String position;
    private String workplace;
    private String workplaceCity;
    private String workplacePrivince;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.UserPositionAndWorkplace$a */
    public class C22733a implements Parcelable.Creator<UserPositionAndWorkplace> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserPositionAndWorkplace createFromParcel(Parcel parcel) {
            return new UserPositionAndWorkplace(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserPositionAndWorkplace[] newArray(int i11) {
            return new UserPositionAndWorkplace[i11];
        }
    }

    public UserPositionAndWorkplace() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserPositionAndWorkplace(Parcel parcel) {
        this.workplacePrivince = parcel.readString();
        this.workplaceCity = parcel.readString();
        this.workplace = parcel.readString();
        this.position = parcel.readString();
    }

    public String getPosition() {
        return this.position;
    }

    public String getWorkplace() {
        return this.workplace;
    }

    public String getWorkplaceCity() {
        return this.workplaceCity;
    }

    public String getWorkplacePrivince() {
        return this.workplacePrivince;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public void setWorkplace(String str) {
        this.workplace = str;
    }

    public void setWorkplaceCity(String str) {
        this.workplaceCity = str;
    }

    public void setWorkplacePrivince(String str) {
        this.workplacePrivince = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.workplacePrivince);
        parcel.writeString(this.workplaceCity);
        parcel.writeString(this.workplace);
        parcel.writeString(this.position);
    }
}
