package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class UnitConfig implements Parcelable {
    public static final Parcelable.Creator<UnitConfig> CREATOR = new C8249a();
    private int imProvider;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.UnitConfig$a */
    public class C8249a implements Parcelable.Creator<UnitConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitConfig createFromParcel(Parcel in2) {
            return new UnitConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitConfig[] newArray(int size) {
            return new UnitConfig[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getImProvider() {
        return this.imProvider;
    }

    public void setImProvider(int imProvider) {
        this.imProvider = imProvider;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.imProvider);
    }

    public UnitConfig(Parcel in2) {
        this.imProvider = in2.readInt();
    }
}
