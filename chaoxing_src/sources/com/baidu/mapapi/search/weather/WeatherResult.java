package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<WeatherResult> CREATOR = new C4952a();

    /* renamed from: a */
    private WeatherSearchRealTime f13706a;

    /* renamed from: b */
    private WeatherSearchLocation f13707b;

    /* renamed from: c */
    private List<WeatherSearchForecasts> f13708c;

    /* renamed from: d */
    private List<WeatherSearchForecastForHours> f13709d;

    /* renamed from: e */
    private List<WeatherLifeIndexes> f13710e;

    /* renamed from: f */
    private List<WeatherSearchAlerts> f13711f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.weather.WeatherResult$a */
    public static class C4952a implements Parcelable.Creator<WeatherResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherResult createFromParcel(Parcel parcel) {
            return new WeatherResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherResult[] newArray(int i11) {
            return new WeatherResult[i11];
        }
    }

    public WeatherResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeatherResult(Parcel parcel) {
        super(parcel);
        this.f13706a = (WeatherSearchRealTime) parcel.readParcelable(WeatherSearchRealTime.class.getClassLoader());
        this.f13707b = (WeatherSearchLocation) parcel.readParcelable(WeatherSearchLocation.class.getClassLoader());
        this.f13708c = parcel.createTypedArrayList(WeatherSearchForecasts.CREATOR);
        this.f13709d = parcel.createTypedArrayList(WeatherSearchForecastForHours.CREATOR);
        this.f13710e = parcel.createTypedArrayList(WeatherLifeIndexes.CREATOR);
        this.f13711f = parcel.createTypedArrayList(WeatherSearchAlerts.CREATOR);
    }

    public List<WeatherSearchForecastForHours> getForecastHours() {
        return this.f13709d;
    }

    public List<WeatherSearchForecasts> getForecasts() {
        return this.f13708c;
    }

    public List<WeatherLifeIndexes> getLifeIndexes() {
        return this.f13710e;
    }

    public WeatherSearchLocation getLocation() {
        return this.f13707b;
    }

    public WeatherSearchRealTime getRealTimeWeather() {
        return this.f13706a;
    }

    public List<WeatherSearchAlerts> getWeatherAlerts() {
        return this.f13711f;
    }

    public void setForecastHours(List<WeatherSearchForecastForHours> list) {
        this.f13709d = list;
    }

    public void setForecasts(List<WeatherSearchForecasts> list) {
        this.f13708c = list;
    }

    public void setLifeIndexes(List<WeatherLifeIndexes> list) {
        this.f13710e = list;
    }

    public void setLocation(WeatherSearchLocation weatherSearchLocation) {
        this.f13707b = weatherSearchLocation;
    }

    public void setRealTimeWeather(WeatherSearchRealTime weatherSearchRealTime) {
        this.f13706a = weatherSearchRealTime;
    }

    public void setWeatherAlerts(List<WeatherSearchAlerts> list) {
        this.f13711f = list;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeParcelable(this.f13706a, i11);
        parcel.writeParcelable(this.f13707b, i11);
        parcel.writeTypedList(this.f13708c);
        parcel.writeTypedList(this.f13709d);
        parcel.writeTypedList(this.f13710e);
        parcel.writeTypedList(this.f13711f);
    }
}
