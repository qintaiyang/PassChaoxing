package com.baidu.geofence.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DPoint implements Parcelable {
    public static final Parcelable.Creator<DPoint> CREATOR = new Parcelable.Creator<DPoint>() { // from class: com.baidu.geofence.model.DPoint.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DPoint createFromParcel(Parcel parcel) {
            return new DPoint(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DPoint[] newArray(int i11) {
            return new DPoint[i11];
        }
    };

    /* renamed from: a */
    private double f10290a;

    /* renamed from: b */
    private double f10291b;

    public DPoint(double d11, double d12) {
        this.f10290a = d11;
        this.f10291b = d12;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private DPoint(Parcel parcel) {
        this.f10290a = parcel.readDouble();
        this.f10291b = parcel.readDouble();
    }

    public double getLatitude() {
        return this.f10290a;
    }

    public double getLongitude() {
        return this.f10291b;
    }

    public void setLatitude(double d11) {
        this.f10290a = d11;
    }

    public void setLongitude(double d11) {
        this.f10291b = d11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeDouble(this.f10290a);
        parcel.writeDouble(this.f10291b);
    }
}
