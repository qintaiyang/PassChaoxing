package com.baidu.platform.core.weather;

import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.weather.OnGetWeatherResultListener;
import com.baidu.mapapi.search.weather.WeatherLifeIndexes;
import com.baidu.mapapi.search.weather.WeatherResult;
import com.baidu.mapapi.search.weather.WeatherSearchAlerts;
import com.baidu.mapapi.search.weather.WeatherSearchForecastForHours;
import com.baidu.mapapi.search.weather.WeatherSearchForecasts;
import com.baidu.mapapi.search.weather.WeatherSearchLocation;
import com.baidu.mapapi.search.weather.WeatherSearchRealTime;
import com.baidu.platform.base.AbstractC5138b;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.pro.C30777bt;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.weather.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5312a extends AbstractC5138b {
    /* renamed from: b */
    private boolean m16742b(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("forecast_hours")) == null) {
            return false;
        }
        if (weatherResult.getForecastHours() == null) {
            weatherResult.setForecastHours(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (jSONObject2 != null) {
                WeatherSearchForecastForHours weatherSearchForecastForHours = new WeatherSearchForecastForHours();
                weatherSearchForecastForHours.setClouds(jSONObject2.optInt("clouds"));
                weatherSearchForecastForHours.setDataTime(jSONObject2.optString("data_time"));
                weatherSearchForecastForHours.setHourlyPrecipitation(jSONObject2.optInt("prec_1h"));
                weatherSearchForecastForHours.setRelativeHumidity(jSONObject2.optInt("rh"));
                weatherSearchForecastForHours.setTemperature(jSONObject2.optInt("temp_fc"));
                weatherSearchForecastForHours.setPhenomenon(jSONObject2.optString("text"));
                weatherSearchForecastForHours.setWindDirection(jSONObject2.optString("wind_dir"));
                weatherSearchForecastForHours.setWindPower(jSONObject2.optString("wind_class"));
                weatherResult.getForecastHours().add(weatherSearchForecastForHours);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m16743c(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject2;
        JSONException e11;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("forecasts")) == null) {
            return false;
        }
        if (weatherResult.getForecasts() == null) {
            weatherResult.setForecasts(new ArrayList());
        }
        JSONObject jSONObject3 = null;
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                try {
                    new WeatherSearchForecasts();
                } catch (JSONException e12) {
                    e11 = e12;
                    e11.printStackTrace();
                    jSONObject3 = jSONObject2;
                    if (jSONObject3 == null) {
                    }
                }
            } catch (JSONException e13) {
                jSONObject2 = jSONObject3;
                e11 = e13;
            }
            jSONObject3 = jSONObject2;
            if (jSONObject3 == null) {
                WeatherSearchForecasts weatherSearchForecasts = new WeatherSearchForecasts();
                weatherSearchForecasts.setDate(jSONObject3.optString("date"));
                weatherSearchForecasts.setHighestTemp(jSONObject3.optInt("high"));
                weatherSearchForecasts.setLowestTemp(jSONObject3.optInt("low"));
                weatherSearchForecasts.setPhenomenonDay(jSONObject3.optString("text_day"));
                weatherSearchForecasts.setPhenomenonNight(jSONObject3.optString("text_night"));
                weatherSearchForecasts.setWeek(jSONObject3.optString("week"));
                weatherSearchForecasts.setWindDirectionDay(jSONObject3.optString("wd_day"));
                weatherSearchForecasts.setWindPowerDay(jSONObject3.optString("wc_day"));
                weatherSearchForecasts.setWindDirectionNight(jSONObject3.optString("wd_night"));
                weatherSearchForecasts.setWindPowerNight(jSONObject3.optString("wc_night"));
                weatherSearchForecasts.setAirQualityIndex(jSONObject3.optInt("aqi"));
                weatherResult.getForecasts().add(weatherSearchForecasts);
            }
        }
        return true;
    }

    /* renamed from: d */
    private boolean m16744d(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("indexes")) == null) {
            return false;
        }
        if (weatherResult.getLifeIndexes() == null) {
            weatherResult.setLifeIndexes(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (jSONObject2 != null) {
                WeatherLifeIndexes weatherLifeIndexes = new WeatherLifeIndexes();
                weatherLifeIndexes.setBrief(jSONObject2.optString("brief"));
                weatherLifeIndexes.setDetail(jSONObject2.optString("detail"));
                weatherLifeIndexes.setName(jSONObject2.optString("name"));
                weatherResult.getLifeIndexes().add(weatherLifeIndexes);
            }
        }
        return true;
    }

    /* renamed from: e */
    private boolean m16745e(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || weatherResult == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("location")) == null) {
            return false;
        }
        if (weatherResult.getLocation() != null) {
            m16739a(weatherResult.getLocation(), jSONObjectOptJSONObject);
            return true;
        }
        WeatherSearchLocation weatherSearchLocation = new WeatherSearchLocation();
        m16739a(weatherSearchLocation, jSONObjectOptJSONObject);
        weatherResult.setLocation(weatherSearchLocation);
        return true;
    }

    /* renamed from: f */
    private boolean m16746f(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || weatherResult == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("now")) == null) {
            return false;
        }
        if (weatherResult.getRealTimeWeather() != null) {
            m16740a(weatherResult.getRealTimeWeather(), jSONObjectOptJSONObject);
            return true;
        }
        WeatherSearchRealTime weatherSearchRealTime = new WeatherSearchRealTime();
        m16740a(weatherSearchRealTime, jSONObjectOptJSONObject);
        weatherResult.setRealTimeWeather(weatherSearchRealTime);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SearchResult mo16018a(String str) {
        JSONObject jSONObject;
        WeatherResult weatherResult = new WeatherResult();
        if (str == null) {
            weatherResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return weatherResult;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e11) {
            e11.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            weatherResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return weatherResult;
        }
        if (jSONObject.has("SDK_InnerError")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
            if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                weatherResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                return weatherResult;
            }
            if (jSONObjectOptJSONObject.has("httpStateError")) {
                String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                strOptString.getClass();
                if (strOptString.equals("NETWORK_ERROR")) {
                    weatherResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                } else if (strOptString.equals("REQUEST_ERROR")) {
                    weatherResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                } else {
                    weatherResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                }
            } else if (!m16022a(str, weatherResult, true)) {
                m16747g(jSONObject, weatherResult);
            }
        }
        return weatherResult;
    }

    /* renamed from: g */
    private boolean m16747g(JSONObject jSONObject, WeatherResult weatherResult) {
        weatherResult.status = jSONObject.optInt("status");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        m16745e(jSONObjectOptJSONObject, weatherResult);
        m16746f(jSONObjectOptJSONObject, weatherResult);
        m16741a(jSONObjectOptJSONObject, weatherResult);
        m16742b(jSONObjectOptJSONObject, weatherResult);
        m16743c(jSONObjectOptJSONObject, weatherResult);
        m16744d(jSONObjectOptJSONObject, weatherResult);
        return true;
    }

    /* renamed from: a */
    private void m16739a(WeatherSearchLocation weatherSearchLocation, JSONObject jSONObject) {
        weatherSearchLocation.setCountry(jSONObject.optString(C30777bt.f117938O));
        weatherSearchLocation.setProvince(jSONObject.optString("province"));
        weatherSearchLocation.setCity(jSONObject.optString("city"));
        weatherSearchLocation.setDistrictName(jSONObject.optString("name"));
        weatherSearchLocation.setDistrictID(jSONObject.optString("id"));
    }

    /* renamed from: a */
    private void m16740a(WeatherSearchRealTime weatherSearchRealTime, JSONObject jSONObject) {
        weatherSearchRealTime.setPhenomenon(jSONObject.optString("text"));
        weatherSearchRealTime.setTemperature(jSONObject.optInt(C39258a.f142641e));
        weatherSearchRealTime.setSensoryTemp(jSONObject.optInt("feels_like"));
        weatherSearchRealTime.setRelativeHumidity(jSONObject.optInt("rh"));
        weatherSearchRealTime.setWindPower(jSONObject.optString("wind_class"));
        weatherSearchRealTime.setWindDirection(jSONObject.optString("wind_dir"));
        weatherSearchRealTime.setUpdateTime(jSONObject.optString("uptime"));
        weatherSearchRealTime.setCO((float) jSONObject.optDouble("co"));
        weatherSearchRealTime.setNO2(jSONObject.optInt("no2"));
        weatherSearchRealTime.setPM10(jSONObject.optInt("pm10"));
        weatherSearchRealTime.setPM2_5(jSONObject.optInt("pm25"));
        weatherSearchRealTime.setClouds(jSONObject.optInt("clouds"));
        weatherSearchRealTime.setAirQualityIndex(jSONObject.optInt("aqi"));
        weatherSearchRealTime.setSO2(jSONObject.optInt("so2"));
        weatherSearchRealTime.setVisibility(jSONObject.optInt("vis"));
        weatherSearchRealTime.setO3(jSONObject.optInt("o3"));
        weatherSearchRealTime.setHourlyPrecipitation(jSONObject.optInt("prec_1h"));
    }

    /* renamed from: a */
    private boolean m16741a(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("alerts")) == null) {
            return false;
        }
        if (weatherResult.getWeatherAlerts() == null) {
            weatherResult.setWeatherAlerts(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (jSONObject2 != null) {
                WeatherSearchAlerts weatherSearchAlerts = new WeatherSearchAlerts();
                weatherSearchAlerts.setDesc(jSONObject2.optString(SocialConstants.PARAM_APP_DESC));
                weatherSearchAlerts.setLevel(jSONObject2.optString("level"));
                weatherSearchAlerts.setTitle(jSONObject2.optString("title"));
                weatherSearchAlerts.setType(jSONObject2.optString("type"));
                weatherResult.getWeatherAlerts().add(weatherSearchAlerts);
            }
        }
        return true;
    }

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public void mo16020a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetWeatherResultListener)) {
            return;
        }
        ((OnGetWeatherResultListener) obj).onGetWeatherResultListener((WeatherResult) searchResult);
    }
}
