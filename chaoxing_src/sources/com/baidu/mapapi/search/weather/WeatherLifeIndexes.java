package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherLifeIndexes implements Parcelable {
    public static final Parcelable.Creator<WeatherLifeIndexes> CREATOR = new C4951a();

    /* renamed from: a */
    private String f13703a;

    /* renamed from: b */
    private String f13704b;

    /* renamed from: c */
    private String f13705c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.weather.WeatherLifeIndexes$a */
    public static class C4951a implements Parcelable.Creator<WeatherLifeIndexes> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherLifeIndexes createFromParcel(Parcel parcel) {
            return new WeatherLifeIndexes(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherLifeIndexes[] newArray(int i11) {
            return new WeatherLifeIndexes[i11];
        }
    }

    public WeatherLifeIndexes() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeatherLifeIndexes(Parcel parcel) {
        setName(parcel.readString());
        setBrief(parcel.readString());
        setDetail(parcel.readString());
    }

    public String getBrief() {
        return this.f13704b;
    }

    public String getDetail() {
        return this.f13705c;
    }

    public String getName() {
        return this.f13703a;
    }

    public void setBrief(String str) {
        this.f13704b = str;
    }

    public void setDetail(String str) {
        this.f13705c = str;
    }

    public void setName(String str) {
        this.f13703a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(getName());
        parcel.writeString(getBrief());
        parcel.writeString(getDetail());
    }
}
