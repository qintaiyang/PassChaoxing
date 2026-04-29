package com.chaoxing.mobile.resource.flower;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserStatisData implements Parcelable {
    public static final Parcelable.Creator<UserStatisData> CREATOR = new C21115a();
    private UserFlowerData flowerData;
    private int mySubjectSubscriCount;
    private float starCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.UserStatisData$a */
    public class C21115a implements Parcelable.Creator<UserStatisData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserStatisData createFromParcel(Parcel in2) {
            return new UserStatisData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserStatisData[] newArray(int size) {
            return new UserStatisData[size];
        }
    }

    public UserStatisData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserStatisData(Parcel in2) {
        this.flowerData = (UserFlowerData) in2.readParcelable(UserFlowerData.class.getClassLoader());
        this.starCount = in2.readFloat();
        this.mySubjectSubscriCount = in2.readInt();
    }

    public UserFlowerData getFlowerData() {
        return this.flowerData;
    }

    public int getMySubjectSubscriCount() {
        return this.mySubjectSubscriCount;
    }

    public float getStarCount() {
        return this.starCount;
    }

    public void setFlowerData(UserFlowerData flowerData) {
        this.flowerData = flowerData;
    }

    public void setMySubjectSubscriCount(int mySubjectSubscriCount) {
        this.mySubjectSubscriCount = mySubjectSubscriCount;
    }

    public void setStarCount(float starCount) {
        this.starCount = starCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.flowerData, flags);
        dest.writeFloat(this.starCount);
        dest.writeInt(this.mySubjectSubscriCount);
    }
}
