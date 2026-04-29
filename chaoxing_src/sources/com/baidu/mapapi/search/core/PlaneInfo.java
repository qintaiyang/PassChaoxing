package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PlaneInfo extends TransitBaseInfo {
    public static final Parcelable.Creator<PlaneInfo> CREATOR = new C4900a();

    /* renamed from: f */
    private double f13437f;

    /* renamed from: g */
    private String f13438g;

    /* renamed from: h */
    private double f13439h;

    /* renamed from: i */
    private String f13440i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.PlaneInfo$a */
    public static class C4900a implements Parcelable.Creator<PlaneInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaneInfo createFromParcel(Parcel parcel) {
            return new PlaneInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaneInfo[] newArray(int i11) {
            return new PlaneInfo[i11];
        }
    }

    public PlaneInfo() {
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PlaneInfo(Parcel parcel) {
        super(parcel);
        this.f13437f = parcel.readDouble();
        this.f13438g = parcel.readString();
        this.f13439h = parcel.readDouble();
        this.f13440i = parcel.readString();
    }

    public String getAirlines() {
        return this.f13438g;
    }

    public String getBooking() {
        return this.f13440i;
    }

    public double getDiscount() {
        return this.f13437f;
    }

    public double getPrice() {
        return this.f13439h;
    }

    public void setAirlines(String str) {
        this.f13438g = str;
    }

    public void setBooking(String str) {
        this.f13440i = str;
    }

    public void setDiscount(double d11) {
        this.f13437f = d11;
    }

    public void setPrice(double d11) {
        this.f13439h = d11;
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeDouble(this.f13437f);
        parcel.writeString(this.f13438g);
        parcel.writeDouble(this.f13439h);
        parcel.writeString(this.f13440i);
    }
}
