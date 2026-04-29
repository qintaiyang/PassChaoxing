package com.chaoxing.mobile.resource.flower;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserFlower implements Parcelable {
    public static final Parcelable.Creator<UserFlower> CREATOR = new C21105a();
    private UserFlowerData count;
    private String puid;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlower$a */
    public class C21105a implements Parcelable.Creator<UserFlower> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserFlower createFromParcel(Parcel source) {
            return new UserFlower(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserFlower[] newArray(int size) {
            return new UserFlower[size];
        }
    }

    public UserFlower() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserFlower(Parcel in2) {
        this.count = (UserFlowerData) in2.readParcelable(UserFlowerData.class.getClassLoader());
        this.uid = in2.readString();
        this.puid = in2.readString();
    }

    public UserFlowerData getCount() {
        return this.count;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getUid() {
        return this.uid;
    }

    public void setCount(UserFlowerData count) {
        this.count = count;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.count, 0);
        dest.writeString(this.uid);
        dest.writeString(this.puid);
    }
}
