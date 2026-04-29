package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherSearchForecasts implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchForecasts> CREATOR = new C4955a();

    /* renamed from: a */
    private String f13725a;

    /* renamed from: b */
    private String f13726b;

    /* renamed from: c */
    private int f13727c;

    /* renamed from: d */
    private int f13728d;

    /* renamed from: e */
    private String f13729e;

    /* renamed from: f */
    private String f13730f;

    /* renamed from: g */
    private String f13731g;

    /* renamed from: h */
    private String f13732h;

    /* renamed from: i */
    private String f13733i;

    /* renamed from: j */
    private String f13734j;

    /* renamed from: k */
    private int f13735k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.weather.WeatherSearchForecasts$a */
    public static class C4955a implements Parcelable.Creator<WeatherSearchForecasts> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecasts createFromParcel(Parcel parcel) {
            return new WeatherSearchForecasts(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecasts[] newArray(int i11) {
            return new WeatherSearchForecasts[i11];
        }
    }

    public WeatherSearchForecasts() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeatherSearchForecasts(Parcel parcel) {
        this.f13725a = parcel.readString();
        this.f13726b = parcel.readString();
        this.f13727c = parcel.readInt();
        this.f13728d = parcel.readInt();
        this.f13729e = parcel.readString();
        this.f13730f = parcel.readString();
        this.f13731g = parcel.readString();
        this.f13732h = parcel.readString();
        this.f13733i = parcel.readString();
        this.f13734j = parcel.readString();
    }

    public int getAirQualityIndex() {
        return this.f13735k;
    }

    public String getDate() {
        return this.f13725a;
    }

    public int getHighestTemp() {
        return this.f13728d;
    }

    public int getLowestTemp() {
        return this.f13727c;
    }

    public String getPhenomenonDay() {
        return this.f13733i;
    }

    public String getPhenomenonNight() {
        return this.f13734j;
    }

    public String getWeek() {
        return this.f13726b;
    }

    public String getWindDirectionDay() {
        return this.f13731g;
    }

    public String getWindDirectionNight() {
        return this.f13732h;
    }

    public String getWindPowerDay() {
        return this.f13729e;
    }

    public String getWindPowerNight() {
        return this.f13730f;
    }

    public void setAirQualityIndex(int i11) {
        this.f13735k = i11;
    }

    public void setDate(String str) {
        this.f13725a = str;
    }

    public void setHighestTemp(int i11) {
        this.f13728d = i11;
    }

    public void setLowestTemp(int i11) {
        this.f13727c = i11;
    }

    public void setPhenomenonDay(String str) {
        this.f13733i = str;
    }

    public void setPhenomenonNight(String str) {
        this.f13734j = str;
    }

    public void setWeek(String str) {
        this.f13726b = str;
    }

    public void setWindDirectionDay(String str) {
        this.f13731g = str;
    }

    public void setWindDirectionNight(String str) {
        this.f13732h = str;
    }

    public void setWindPowerDay(String str) {
        this.f13729e = str;
    }

    public void setWindPowerNight(String str) {
        this.f13730f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13725a);
        parcel.writeString(this.f13726b);
        parcel.writeInt(this.f13727c);
        parcel.writeInt(this.f13728d);
        parcel.writeString(this.f13729e);
        parcel.writeString(this.f13730f);
        parcel.writeString(this.f13731g);
        parcel.writeString(this.f13732h);
        parcel.writeString(this.f13733i);
        parcel.writeString(this.f13734j);
    }
}
