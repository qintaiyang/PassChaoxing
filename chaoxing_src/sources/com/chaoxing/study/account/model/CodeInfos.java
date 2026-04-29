package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CodeInfos implements Parcelable {
    public static final Parcelable.Creator<CodeInfos> CREATOR = new C24082a();
    private HomeConfig homeConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.CodeInfos$a */
    public class C24082a implements Parcelable.Creator<CodeInfos> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CodeInfos createFromParcel(Parcel parcel) {
            return new CodeInfos(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CodeInfos[] newArray(int i11) {
            return new CodeInfos[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HomeConfig getHomeConfig() {
        return this.homeConfig;
    }

    public void setHomeConfig(HomeConfig homeConfig) {
        this.homeConfig = homeConfig;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.homeConfig, i11);
    }

    public CodeInfos(Parcel parcel) {
        this.homeConfig = (HomeConfig) parcel.readParcelable(HomeConfig.class.getClassLoader());
    }
}
