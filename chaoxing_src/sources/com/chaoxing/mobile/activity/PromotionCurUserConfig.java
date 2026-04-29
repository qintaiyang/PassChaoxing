package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PromotionCurUserConfig implements Parcelable {
    public static final Parcelable.Creator<PromotionCurUserConfig> CREATOR = new C8237a();
    private PromotionIndustry industry;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.PromotionCurUserConfig$a */
    public class C8237a implements Parcelable.Creator<PromotionCurUserConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PromotionCurUserConfig createFromParcel(Parcel in2) {
            return new PromotionCurUserConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PromotionCurUserConfig[] newArray(int size) {
            return new PromotionCurUserConfig[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PromotionIndustry getIndustry() {
        return this.industry;
    }

    public void setIndustry(PromotionIndustry industry) {
        this.industry = industry;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.industry, flags);
    }

    public PromotionCurUserConfig(Parcel in2) {
        this.industry = (PromotionIndustry) in2.readParcelable(PromotionIndustry.class.getClassLoader());
    }
}
