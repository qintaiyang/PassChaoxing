package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PriceInfo implements Parcelable {
    public static final Parcelable.Creator<PriceInfo> CREATOR = new C4905a();

    /* renamed from: a */
    private int f13461a;

    /* renamed from: b */
    private double f13462b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.PriceInfo$a */
    public static class C4905a implements Parcelable.Creator<PriceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PriceInfo createFromParcel(Parcel parcel) {
            return new PriceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PriceInfo[] newArray(int i11) {
            return new PriceInfo[i11];
        }
    }

    public PriceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PriceInfo(Parcel parcel) {
        this.f13461a = parcel.readInt();
        this.f13462b = parcel.readDouble();
    }

    public double getTicketPrice() {
        return this.f13462b;
    }

    public int getTicketType() {
        return this.f13461a;
    }

    public void setTicketPrice(double d11) {
        this.f13462b = d11;
    }

    public void setTicketType(int i11) {
        this.f13461a = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f13461a);
        parcel.writeDouble(this.f13462b);
    }
}
