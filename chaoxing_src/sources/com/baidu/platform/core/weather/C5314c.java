package com.baidu.platform.core.weather;

import com.baidu.mapapi.search.weather.OnGetWeatherResultListener;
import com.baidu.mapapi.search.weather.WeatherSearchOption;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.weather.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5314c extends AbstractC5137a implements IWeatherSearch {

    /* renamed from: g */
    private OnGetWeatherResultListener f15356g;

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15356g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public boolean searchWeather(WeatherSearchOption weatherSearchOption) {
        C5312a c5312a = new C5312a();
        c5312a.m16021a(SearchType.WEATHER_SEARCH);
        return m16017a(new C5313b(weatherSearchOption), this.f15356g, c5312a);
    }

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public void setOnGetWeatherSearchResultListener(OnGetWeatherResultListener onGetWeatherResultListener) {
        this.f14570c.lock();
        this.f15356g = onGetWeatherResultListener;
        this.f14570c.unlock();
    }
}
