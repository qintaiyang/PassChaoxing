package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class Industry implements Parcelable {
    public static final Parcelable.Creator<Industry> CREATOR = new C8218a();
    private int noMoney;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.Industry$a */
    public class C8218a implements Parcelable.Creator<Industry> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Industry createFromParcel(Parcel in2) {
            return new Industry(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Industry[] newArray(int size) {
            return new Industry[size];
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

    public Industry(Parcel in2) {
        this.noMoney = in2.readInt();
    }
}
