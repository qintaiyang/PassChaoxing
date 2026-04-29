package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PromotionIndustry implements Parcelable {
    public static final Parcelable.Creator<PromotionIndustry> CREATOR = new C8239a();
    private int noMoney;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.PromotionIndustry$a */
    public class C8239a implements Parcelable.Creator<PromotionIndustry> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PromotionIndustry createFromParcel(Parcel in2) {
            return new PromotionIndustry(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PromotionIndustry[] newArray(int size) {
            return new PromotionIndustry[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getNoMoney() {
        return this.noMoney;
    }

    public void setNoMoney(int noMoney) {
        this.noMoney = noMoney;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.noMoney);
    }

    public PromotionIndustry(Parcel in2) {
        this.noMoney = in2.readInt();
    }
}
