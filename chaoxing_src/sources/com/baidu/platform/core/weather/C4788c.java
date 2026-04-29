package com.baidu.platform.core.weather;

import com.baidu.mapapi.search.weather.OnGetWeatherResultListener;
import com.baidu.mapapi.search.weather.WeatherSearchOption;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.weather.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4788c extends AbstractC4611a implements IWeatherSearch {

    /* renamed from: g */
    private OnGetWeatherResultListener f13629g;

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13629g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public boolean searchWeather(WeatherSearchOption weatherSearchOption) {
        C4786a c4786a = new C4786a();
        c4786a.m12740a(SearchType.WEATHER_SEARCH);
        return m12736a(new C4787b(weatherSearchOption), this.f13629g, c4786a);
    }

    @Override // com.baidu.platform.core.weather.IWeatherSearch
    public void setOnGetWeatherSearchResultListener(OnGetWeatherResultListener onGetWeatherResultListener) {
        this.f12843c.lock();
        this.f13629g = onGetWeatherResultListener;
        this.f12843c.unlock();
    }
}
