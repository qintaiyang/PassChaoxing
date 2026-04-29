package com.baidu.mapapi.search.weather;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C4914a;
import com.baidu.platform.core.weather.C5314c;
import com.baidu.platform.core.weather.IWeatherSearch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherSearch extends C4914a {

    /* renamed from: a */
    IWeatherSearch f13712a = new C5314c();

    public void destroy() {
        IWeatherSearch iWeatherSearch = this.f13712a;
        if (iWeatherSearch != null) {
            iWeatherSearch.destroy();
        }
        BMapManager.destroy();
    }

    public boolean request(WeatherSearchOption weatherSearchOption) {
        IWeatherSearch iWeatherSearch = this.f13712a;
        if (iWeatherSearch == null) {
            throw new IllegalStateException("BDMapSDKException: searcher is null, please call newInstance first.");
        }
        if (weatherSearchOption != null) {
            return iWeatherSearch.searchWeather(weatherSearchOption);
        }
        throw new IllegalArgumentException("BDMapSDKException: option can not be null");
    }

    public void setWeatherSearchResultListener(OnGetWeatherResultListener onGetWeatherResultListener) {
        IWeatherSearch iWeatherSearch = this.f13712a;
        if (iWeatherSearch == null) {
            throw new IllegalStateException("BDMapSDKException: searcher is null, please call newInstance first.");
        }
        if (onGetWeatherResultListener == null) {
            throw new IllegalArgumentException("BDMapSDKException: listener can not be null");
        }
        iWeatherSearch.setOnGetWeatherSearchResultListener(onGetWeatherResultListener);
    }

    public static WeatherSearch newInstance() {
        BMapManager.init();
        return new WeatherSearch();
    }
}
