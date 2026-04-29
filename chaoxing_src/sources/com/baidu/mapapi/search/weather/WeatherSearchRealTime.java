package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherSearchRealTime implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchRealTime> CREATOR = new C4957a();

    /* renamed from: a */
    private int f13746a;

    /* renamed from: b */
    private int f13747b;

    /* renamed from: c */
    private String f13748c;

    /* renamed from: d */
    private String f13749d;

    /* renamed from: e */
    private String f13750e;

    /* renamed from: f */
    private int f13751f;

    /* renamed from: g */
    private String f13752g;

    /* renamed from: h */
    private int f13753h;

    /* renamed from: i */
    private float f13754i;

    /* renamed from: j */
    private int f13755j;

    /* renamed from: k */
    private int f13756k;

    /* renamed from: l */
    private int f13757l;

    /* renamed from: m */
    private int f13758m;

    /* renamed from: n */
    private int f13759n;

    /* renamed from: o */
    private int f13760o;

    /* renamed from: p */
    private int f13761p;

    /* renamed from: q */
    private float f13762q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.weather.WeatherSearchRealTime$a */
    public static class C4957a implements Parcelable.Creator<WeatherSearchRealTime> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchRealTime createFromParcel(Parcel parcel) {
            return new WeatherSearchRealTime(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchRealTime[] newArray(int i11) {
            return new WeatherSearchRealTime[i11];
        }
    }

    public WeatherSearchRealTime() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeatherSearchRealTime(Parcel parcel) {
        this.f13746a = parcel.readInt();
        this.f13747b = parcel.readInt();
        this.f13748c = parcel.readString();
        this.f13749d = parcel.readString();
        this.f13750e = parcel.readString();
        this.f13751f = parcel.readInt();
        this.f13752g = parcel.readString();
    }

    public int getAirQualityIndex() {
        return this.f13760o;
    }

    public float getCO() {
        return this.f13762q;
    }

    public int getClouds() {
        return this.f13753h;
    }

    public float getHourlyPrecipitation() {
        return this.f13754i;
    }

    public int getNO2() {
        return this.f13758m;
    }

    public int getO3() {
        return this.f13756k;
    }

    public int getPM10() {
        return this.f13761p;
    }

    public int getPM2_5() {
        return this.f13757l;
    }

    public String getPhenomenon() {
        return this.f13748c;
    }

    public int getRelativeHumidity() {
        return this.f13746a;
    }

    public int getSO2() {
        return this.f13759n;
    }

    public int getSensoryTemp() {
        return this.f13747b;
    }

    public int getTemperature() {
        return this.f13751f;
    }

    public String getUpdateTime() {
        return this.f13750e;
    }

    public int getVisibility() {
        return this.f13755j;
    }

    public String getWindDirection() {
        return this.f13749d;
    }

    public String getWindPower() {
        return this.f13752g;
    }

    public void setAirQualityIndex(int i11) {
        this.f13760o = i11;
    }

    public void setCO(float f11) {
        this.f13762q = f11;
    }

    public void setClouds(int i11) {
        this.f13753h = i11;
    }

    public void setHourlyPrecipitation(float f11) {
        this.f13754i = f11;
    }

    public void setNO2(int i11) {
        this.f13758m = i11;
    }

    public void setO3(int i11) {
        this.f13756k = i11;
    }

    public void setPM10(int i11) {
        this.f13761p = i11;
    }

    public void setPM2_5(int i11) {
        this.f13757l = i11;
    }

    public void setPhenomenon(String str) {
        this.f13748c = str;
    }

    public void setRelativeHumidity(int i11) {
        this.f13746a = i11;
    }

    public void setSO2(int i11) {
        this.f13759n = i11;
    }

    public void setSensoryTemp(int i11) {
        this.f13747b = i11;
    }

    public void setTemperature(int i11) {
        this.f13751f = i11;
    }

    public void setUpdateTime(String str) {
        this.f13750e = str;
    }

    public void setVisibility(int i11) {
        this.f13755j = i11;
    }

    public void setWindDirection(String str) {
        this.f13749d = str;
    }

    public void setWindPower(String str) {
        this.f13752g = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f13746a);
        parcel.writeInt(this.f13747b);
        parcel.writeString(this.f13748c);
        parcel.writeString(this.f13749d);
        parcel.writeString(this.f13750e);
        parcel.writeInt(this.f13751f);
        parcel.writeString(this.f13752g);
    }
}
