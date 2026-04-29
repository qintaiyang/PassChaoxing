package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserConfig implements Parcelable {
    public static final Parcelable.Creator<UserConfig> CREATOR = new C24096a();
    private int noHpXsqy;
    private Recommend recommend;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.UserConfig$a */
    public class C24096a implements Parcelable.Creator<UserConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserConfig createFromParcel(Parcel parcel) {
            return new UserConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserConfig[] newArray(int i11) {
            return new UserConfig[i11];
        }
    }

    public UserConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserConfig(Parcel parcel) {
        this.recommend = (Recommend) parcel.readParcelable(Recommend.class.getClassLoader());
        this.noHpXsqy = parcel.readInt();
    }

    public int getNoHpXsqy() {
        return this.noHpXsqy;
    }

    public Recommend getRecommend() {
        return this.recommend;
    }

    public void setNoHpXsqy(int i11) {
        this.noHpXsqy = i11;
    }

    public void setRecommend(Recommend recommend) {
        this.recommend = recommend;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.recommend, i11);
        parcel.writeInt(this.noHpXsqy);
    }
}
