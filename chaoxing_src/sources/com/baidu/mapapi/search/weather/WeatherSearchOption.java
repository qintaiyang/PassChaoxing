package com.baidu.mapapi.search.weather;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WeatherSearchOption {

    /* renamed from: b */
    private String f13742b;

    /* renamed from: c */
    private LatLng f13743c;

    /* renamed from: a */
    private WeatherServerType f13741a = WeatherServerType.WEATHER_SERVER_TYPE_DEFAULT;

    /* renamed from: d */
    private WeatherDataType f13744d = WeatherDataType.WEATHER_DATA_TYPE_REAL_TIME;

    /* renamed from: e */
    private LanguageType f13745e = LanguageType.LanguageTypeChinese;

    public WeatherSearchOption districtID(String str) {
        this.f13742b = str;
        return this;
    }

    public WeatherDataType getDataType() {
        return this.f13744d;
    }

    public String getDistrictID() {
        return this.f13742b;
    }

    public LanguageType getLanguageType() {
        return this.f13745e;
    }

    public LatLng getLocation() {
        return this.f13743c;
    }

    public WeatherServerType getServerType() {
        return this.f13741a;
    }

    public WeatherSearchOption languageType(LanguageType languageType) {
        this.f13745e = languageType;
        return this;
    }

    public WeatherSearchOption location(LatLng latLng) {
        this.f13743c = latLng;
        return this;
    }

    public WeatherSearchOption serverType(WeatherServerType weatherServerType) {
        this.f13741a = weatherServerType;
        return this;
    }

    public WeatherSearchOption weatherDataType(WeatherDataType weatherDataType) {
        this.f13744d = weatherDataType;
        return this;
    }
}
