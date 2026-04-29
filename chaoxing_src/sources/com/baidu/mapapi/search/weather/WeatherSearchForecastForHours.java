package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherSearchForecastForHours implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchForecastForHours> CREATOR = new C4954a();

    /* renamed from: a */
    private int f13717a;

    /* renamed from: b */
    private String f13718b;

    /* renamed from: c */
    private String f13719c;

    /* renamed from: d */
    private String f13720d;

    /* renamed from: e */
    private int f13721e;

    /* renamed from: f */
    private int f13722f;

    /* renamed from: g */
    private String f13723g;

    /* renamed from: h */
    private int f13724h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.weather.WeatherSearchForecastForHours$a */
    public static class C4954a implements Parcelable.Creator<WeatherSearchForecastForHours> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecastForHours createFromParcel(Parcel parcel) {
            return new WeatherSearchForecastForHours(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecastForHours[] newArray(int i11) {
            return new WeatherSearchForecastForHours[i11];
        }
    }

    public WeatherSearchForecastForHours() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeatherSearchForecastForHours(Parcel parcel) {
        this.f13717a = parcel.readInt();
        this.f13718b = parcel.readString();
        this.f13719c = parcel.readString();
        this.f13720d = parcel.readString();
        this.f13721e = parcel.readInt();
        this.f13722f = parcel.readInt();
        this.f13723g = parcel.readString();
        this.f13724h = parcel.readInt();
    }

    public int getClouds() {
        return this.f13722f;
    }

    public String getDataTime() {
        return this.f13718b;
    }

    public int getHourlyPrecipitation() {
        return this.f13724h;
    }

    public String getPhenomenon() {
        return this.f13723g;
    }

    public int getRelativeHumidity() {
        return this.f13717a;
    }

    public int getTemperature() {
        return this.f13721e;
    }

    public String getWindDirection() {
        return this.f13719c;
    }

    public String getWindPower() {
        return this.f13720d;
    }

    public void setClouds(int i11) {
        this.f13722f = i11;
    }

    public void setDataTime(String str) {
        this.f13718b = str;
    }

    public void setHourlyPrecipitation(int i11) {
        this.f13724h = i11;
    }

    public void setPhenomenon(String str) {
        this.f13723g = str;
    }

    public void setRelativeHumidity(int i11) {
        this.f13717a = i11;
    }

    public void setTemperature(int i11) {
        this.f13721e = i11;
    }

    public void setWindDirection(String str) {
        this.f13719c = str;
    }

    public void setWindPower(String str) {
        this.f13720d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f13717a);
        parcel.writeString(this.f13718b);
        parcel.writeString(this.f13719c);
        parcel.writeString(this.f13720d);
        parcel.writeInt(this.f13721e);
        parcel.writeInt(this.f13722f);
        parcel.writeString(this.f13723g);
        parcel.writeInt(this.f13724h);
    }
}
