package com.baidu.platform.core.weather;

import com.alipay.sdk.widget.C3978d;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.weather.OnGetWeatherResultListener;
import com.baidu.mapapi.search.weather.WeatherLifeIndexes;
import com.baidu.mapapi.search.weather.WeatherResult;
import com.baidu.mapapi.search.weather.WeatherSearchAlerts;
import com.baidu.mapapi.search.weather.WeatherSearchForecastForHours;
import com.baidu.mapapi.search.weather.WeatherSearchForecasts;
import com.baidu.mapapi.search.weather.WeatherSearchLocation;
import com.baidu.mapapi.search.weather.WeatherSearchRealTime;
import com.baidu.platform.base.AbstractC4612b;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.chaoxing.aicore.request.CozeBaseRequester;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.weather.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4786a extends AbstractC4612b {
    /* renamed from: b */
    private boolean m13461b(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("forecast_hours")) == null) {
            return false;
        }
        if (weatherResult.getForecastHours() == null) {
            weatherResult.setForecastHours(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i9);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (jSONObject2 != null) {
                WeatherSearchForecastForHours weatherSearchForecastForHours = new WeatherSearchForecastForHours();
                weatherSearchForecastForHours.setClouds(jSONObject2.optInt("clouds"));
                weatherSearchForecastForHours.setDataTime(jSONObject2.optString("data_time"));
                weatherSearchForecastForHours.setHourlyPrecipitation(jSONObject2.optInt("prec_1h"));
                weatherSearchForecastForHours.setRelativeHumidity(jSONObject2.optInt("rh"));
                weatherSearchForecastForHours.setTemperature(jSONObject2.optInt("temp_fc"));
                weatherSearchForecastForHours.setPhenomenon(jSONObject2.optString(CozeBaseRequester.f15481s));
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
    private boolean m13462c(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject2;
        JSONException e10;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("forecasts")) == null) {
            return false;
        }
        if (weatherResult.getForecasts() == null) {
            weatherResult.setForecasts(new ArrayList());
        }
        JSONObject jSONObject3 = null;
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i9);
                try {
                    new WeatherSearchForecasts();
                } catch (JSONException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                    jSONObject3 = jSONObject2;
                    if (jSONObject3 == null) {
                    }
                }
            } catch (JSONException e12) {
                jSONObject2 = jSONObject3;
                e10 = e12;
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
    private boolean m13463d(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("indexes")) == null) {
            return false;
        }
        if (weatherResult.getLifeIndexes() == null) {
            weatherResult.setLifeIndexes(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i9);
            } catch (JSONException e10) {
                e10.printStackTrace();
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
    private boolean m13464e(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || weatherResult == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(MapController.LOCATION_LAYER_TAG)) == null) {
            return false;
        }
        if (weatherResult.getLocation() != null) {
            m13458a(weatherResult.getLocation(), jSONObjectOptJSONObject);
            return true;
        }
        WeatherSearchLocation weatherSearchLocation = new WeatherSearchLocation();
        m13458a(weatherSearchLocation, jSONObjectOptJSONObject);
        weatherResult.setLocation(weatherSearchLocation);
        return true;
    }

    /* renamed from: f */
    private boolean m13465f(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || weatherResult == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("now")) == null) {
            return false;
        }
        if (weatherResult.getRealTimeWeather() != null) {
            m13459a(weatherResult.getRealTimeWeather(), jSONObjectOptJSONObject);
            return true;
        }
        WeatherSearchRealTime weatherSearchRealTime = new WeatherSearchRealTime();
        m13459a(weatherSearchRealTime, jSONObjectOptJSONObject);
        weatherResult.setRealTimeWeather(weatherSearchRealTime);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SearchResult mo12737a(String str) {
        JSONObject jSONObject;
        WeatherResult weatherResult = new WeatherResult();
        if (str == null) {
            weatherResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return weatherResult;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.printStackTrace();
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
            } else if (!m12741a(str, weatherResult, true)) {
                m13466g(jSONObject, weatherResult);
            }
        }
        return weatherResult;
    }

    /* renamed from: g */
    private boolean m13466g(JSONObject jSONObject, WeatherResult weatherResult) {
        weatherResult.status = jSONObject.optInt("status");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C6276i.f19320c);
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        m13464e(jSONObjectOptJSONObject, weatherResult);
        m13465f(jSONObjectOptJSONObject, weatherResult);
        m13460a(jSONObjectOptJSONObject, weatherResult);
        m13461b(jSONObjectOptJSONObject, weatherResult);
        m13462c(jSONObjectOptJSONObject, weatherResult);
        m13463d(jSONObjectOptJSONObject, weatherResult);
        return true;
    }

    /* renamed from: a */
    private void m13458a(WeatherSearchLocation weatherSearchLocation, JSONObject jSONObject) {
        weatherSearchLocation.setCountry(jSONObject.optString("country"));
        weatherSearchLocation.setProvince(jSONObject.optString("province"));
        weatherSearchLocation.setCity(jSONObject.optString("city"));
        weatherSearchLocation.setDistrictName(jSONObject.optString("name"));
        weatherSearchLocation.setDistrictID(jSONObject.optString("id"));
    }

    /* renamed from: a */
    private void m13459a(WeatherSearchRealTime weatherSearchRealTime, JSONObject jSONObject) {
        weatherSearchRealTime.setPhenomenon(jSONObject.optString(CozeBaseRequester.f15481s));
        weatherSearchRealTime.setTemperature(jSONObject.optInt("temp"));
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
    private boolean m13460a(JSONObject jSONObject, WeatherResult weatherResult) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || weatherResult == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("alerts")) == null) {
            return false;
        }
        if (weatherResult.getWeatherAlerts() == null) {
            weatherResult.setWeatherAlerts(new ArrayList());
        }
        JSONObject jSONObject2 = null;
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            try {
                jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i9);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (jSONObject2 != null) {
                WeatherSearchAlerts weatherSearchAlerts = new WeatherSearchAlerts();
                weatherSearchAlerts.setDesc(jSONObject2.optString("desc"));
                weatherSearchAlerts.setLevel(jSONObject2.optString(MapBundleKey.MapObjKey.OBJ_LEVEL));
                weatherSearchAlerts.setTitle(jSONObject2.optString(C3978d.f8041v));
                weatherSearchAlerts.setType(jSONObject2.optString("type"));
                weatherResult.getWeatherAlerts().add(weatherSearchAlerts);
            }
        }
        return true;
    }

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public void mo12739a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetWeatherResultListener)) {
            return;
        }
        ((OnGetWeatherResultListener) obj).onGetWeatherResultListener((WeatherResult) searchResult);
    }
}
