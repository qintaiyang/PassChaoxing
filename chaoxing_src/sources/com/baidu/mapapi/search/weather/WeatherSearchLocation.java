package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherSearchLocation implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchLocation> CREATOR = new C4956a();

    /* renamed from: a */
    private String f13736a;

    /* renamed from: b */
    private String f13737b;

    /* renamed from: c */
    private String f13738c;

    /* renamed from: d */
    private String f13739d;

    /* renamed from: e */
    private String f13740e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.weather.WeatherSearchLocation$a */
    public static class C4956a implements Parcelable.Creator<WeatherSearchLocation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchLocation createFromParcel(Parcel parcel) {
            return new WeatherSearchLocation(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchLocation[] newArray(int i11) {
            return new WeatherSearchLocation[i11];
        }
    }

    public WeatherSearchLocation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeatherSearchLocation(Parcel parcel) {
        this.f13736a = parcel.readString();
        this.f13737b = parcel.readString();
        this.f13738c = parcel.readString();
        this.f13739d = parcel.readString();
        this.f13740e = parcel.readString();
    }

    public String getCity() {
        return this.f13738c;
    }

    public String getCountry() {
        return this.f13736a;
    }

    public String getDistrictID() {
        return this.f13740e;
    }

    public String getDistrictName() {
        return this.f13739d;
    }

    public String getProvince() {
        return this.f13737b;
    }

    public void setCity(String str) {
        this.f13738c = str;
    }

    public void setCountry(String str) {
        this.f13736a = str;
    }

    public void setDistrictID(String str) {
        this.f13740e = str;
    }

    public void setDistrictName(String str) {
        this.f13739d = str;
    }

    public void setProvince(String str) {
        this.f13737b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13736a);
        parcel.writeString(this.f13737b);
        parcel.writeString(this.f13738c);
        parcel.writeString(this.f13739d);
        parcel.writeString(this.f13740e);
    }
}
