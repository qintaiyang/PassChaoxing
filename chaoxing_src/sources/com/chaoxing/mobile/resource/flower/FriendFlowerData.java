package com.chaoxing.mobile.resource.flower;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FriendFlowerData implements Parcelable {
    public static final Parcelable.Creator<FriendFlowerData> CREATOR = new C21098a();
    private UserFlowerData count;
    private String puid;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.FriendFlowerData$a */
    public class C21098a implements Parcelable.Creator<FriendFlowerData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FriendFlowerData createFromParcel(Parcel source) {
            return new FriendFlowerData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FriendFlowerData[] newArray(int size) {
            return new FriendFlowerData[size];
        }
    }

    public FriendFlowerData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FriendFlowerData(Parcel in2) {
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
        dest.writeParcelable(this.count, flags);
        dest.writeString(this.uid);
        dest.writeString(this.puid);
    }
}
