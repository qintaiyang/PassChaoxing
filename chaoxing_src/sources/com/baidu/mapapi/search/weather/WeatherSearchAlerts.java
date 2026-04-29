package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherSearchAlerts implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchAlerts> CREATOR = new C4953a();

    /* renamed from: a */
    private String f13713a;

    /* renamed from: b */
    private String f13714b;

    /* renamed from: c */
    private String f13715c;

    /* renamed from: d */
    private String f13716d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.weather.WeatherSearchAlerts$a */
    public static class C4953a implements Parcelable.Creator<WeatherSearchAlerts> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchAlerts createFromParcel(Parcel parcel) {
            return new WeatherSearchAlerts(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchAlerts[] newArray(int i11) {
            return new WeatherSearchAlerts[i11];
        }
    }

    public WeatherSearchAlerts() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeatherSearchAlerts(Parcel parcel) {
        this.f13713a = parcel.readString();
        this.f13714b = parcel.readString();
        this.f13715c = parcel.readString();
        this.f13716d = parcel.readString();
    }

    public String getDesc() {
        return this.f13716d;
    }

    public String getLevel() {
        return this.f13714b;
    }

    public String getTitle() {
        return this.f13715c;
    }

    public String getType() {
        return this.f13713a;
    }

    public void setDesc(String str) {
        this.f13716d = str;
    }

    public void setLevel(String str) {
        this.f13714b = str;
    }

    public void setTitle(String str) {
        this.f13715c = str;
    }

    public void setType(String str) {
        this.f13713a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13713a);
        parcel.writeString(this.f13714b);
        parcel.writeString(this.f13715c);
        parcel.writeString(this.f13716d);
    }
}
