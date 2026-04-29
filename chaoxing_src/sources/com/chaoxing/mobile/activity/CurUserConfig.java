package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class CurUserConfig implements Parcelable {
    public static final Parcelable.Creator<CurUserConfig> CREATOR = new C8216a();
    private Industry industry;
    private UnitConfig unitConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.CurUserConfig$a */
    public class C8216a implements Parcelable.Creator<CurUserConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CurUserConfig createFromParcel(Parcel in2) {
            return new CurUserConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CurUserConfig[] newArray(int size) {
            return new CurUserConfig[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Industry getIndustry() {
        return this.industry;
    }

    public UnitConfig getUnitConfig() {
        return this.unitConfig;
    }

    public void setIndustry(Industry industry) {
        this.industry = industry;
    }

    public void setUnitConfig(UnitConfig unitConfig) {
        this.unitConfig = unitConfig;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.industry, flags);
        dest.writeParcelable(this.unitConfig, flags);
    }

    public CurUserConfig(Parcel in2) {
        this.industry = (Industry) in2.readParcelable(Industry.class.getClassLoader());
        this.unitConfig = (UnitConfig) in2.readParcelable(UnitConfig.class.getClassLoader());
    }
}
