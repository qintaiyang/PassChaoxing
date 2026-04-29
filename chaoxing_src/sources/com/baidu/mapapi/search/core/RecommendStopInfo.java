package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RecommendStopInfo implements Parcelable {
    public static final Parcelable.Creator<RecommendStopInfo> CREATOR = new C4906a();

    /* renamed from: a */
    private String f13465a;

    /* renamed from: b */
    private LatLng f13466b;

    /* renamed from: c */
    private double f13467c;

    /* renamed from: d */
    private String f13468d;

    /* renamed from: e */
    private String f13469e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.RecommendStopInfo$a */
    public static class C4906a implements Parcelable.Creator<RecommendStopInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopInfo createFromParcel(Parcel parcel) {
            return new RecommendStopInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopInfo[] newArray(int i11) {
            return new RecommendStopInfo[i11];
        }
    }

    public RecommendStopInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendStopInfo(Parcel parcel) {
        this.f13465a = parcel.readString();
        this.f13466b = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.f13467c = parcel.readDouble();
        this.f13469e = parcel.readString();
        this.f13468d = parcel.readString();
    }

    public String getAddress() {
        return this.f13469e;
    }

    public double getDistance() {
        return this.f13467c;
    }

    public String getId() {
        return this.f13468d;
    }

    public LatLng getLocation() {
        return this.f13466b;
    }

    public String getName() {
        return this.f13465a;
    }

    public void setAddress(String str) {
        this.f13469e = str;
    }

    public void setDistance(double d11) {
        this.f13467c = d11;
    }

    public void setId(String str) {
        this.f13468d = str;
    }

    public void setLocation(LatLng latLng) {
        this.f13466b = latLng;
    }

    public void setName(String str) {
        this.f13465a = str;
    }

    public String toString() {
        return "RecommendStopInfo{mName='" + this.f13465a + "', mLocation=" + this.f13466b + ", mDistance=" + this.f13467c + ", mId='" + this.f13468d + "', mAddress='" + this.f13469e + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13465a);
        parcel.writeParcelable(this.f13466b, i11);
        parcel.writeDouble(this.f13467c);
        parcel.writeString(this.f13469e);
        parcel.writeString(this.f13468d);
    }
}
