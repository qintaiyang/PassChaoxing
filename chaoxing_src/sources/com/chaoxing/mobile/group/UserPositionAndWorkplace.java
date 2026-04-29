package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UserPositionAndWorkplace implements Parcelable {
    public static final Parcelable.Creator<UserPositionAndWorkplace> CREATOR = new C13651a();
    private String position;
    private String workplace;
    private String workplaceCity;
    private String workplacePrivince;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.UserPositionAndWorkplace$a */
    public class C13651a implements Parcelable.Creator<UserPositionAndWorkplace> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserPositionAndWorkplace createFromParcel(Parcel in2) {
            return new UserPositionAndWorkplace(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserPositionAndWorkplace[] newArray(int size) {
            return new UserPositionAndWorkplace[size];
        }
    }

    public UserPositionAndWorkplace() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserPositionAndWorkplace(Parcel in2) {
        this.workplacePrivince = in2.readString();
        this.workplaceCity = in2.readString();
        this.workplace = in2.readString();
        this.position = in2.readString();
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

    public void setPosition(String position) {
        this.position = position;
    }

    public void setWorkplace(String workplace) {
        this.workplace = workplace;
    }

    public void setWorkplaceCity(String workplaceCity) {
        this.workplaceCity = workplaceCity;
    }

    public void setWorkplacePrivince(String workplacePrivince) {
        this.workplacePrivince = workplacePrivince;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.workplacePrivince);
        dest.writeString(this.workplaceCity);
        dest.writeString(this.workplace);
        dest.writeString(this.position);
    }
}
