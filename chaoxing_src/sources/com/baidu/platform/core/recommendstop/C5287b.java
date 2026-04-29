package com.baidu.platform.core.recommendstop;

import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RecommendStationStopInfo;
import com.baidu.mapapi.search.core.RecommendStopInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.recommendstop.OnGetRecommendStopResultListener;
import com.baidu.mapapi.search.recommendstop.RecommendStopResult;
import com.baidu.platform.base.AbstractC5138b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.recommendstop.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5287b extends AbstractC5138b {

    /* renamed from: b */
    private static final String f15343b = "b";

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public SearchResult mo16018a(String str) {
        RecommendStopResult recommendStopResult = new RecommendStopResult();
        if (str == null || str.isEmpty()) {
            recommendStopResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return recommendStopResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() == 0) {
                recommendStopResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return recommendStopResult;
            }
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    recommendStopResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return recommendStopResult;
                }
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    strOptString.getClass();
                    if (strOptString.equals("NETWORK_ERROR")) {
                        recommendStopResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return recommendStopResult;
                    }
                    if (strOptString.equals("REQUEST_ERROR")) {
                        recommendStopResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return recommendStopResult;
                    }
                    recommendStopResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    return recommendStopResult;
                }
            }
            if (!m16022a(str, recommendStopResult, true)) {
                m16675a(str, recommendStopResult);
            }
            return recommendStopResult;
        } catch (JSONException e11) {
            Log.e(f15343b, "Parse RecommendStopResult result error", e11);
            recommendStopResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return recommendStopResult;
        }
    }

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public void mo16020a(SearchResult searchResult, Object obj) {
        if (obj instanceof OnGetRecommendStopResultListener) {
            ((OnGetRecommendStopResultListener) obj).onGetRecommendStopResult((RecommendStopResult) searchResult);
        }
    }

    /* renamed from: a */
    private boolean m16675a(String str, RecommendStopResult recommendStopResult) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() == 0) {
                recommendStopResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return false;
            }
            int iOptInt = jSONObject.optInt("status");
            if (iOptInt == 0) {
                return m16676a(jSONObject, recommendStopResult);
            }
            if (iOptInt == 1) {
                recommendStopResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
            } else if (iOptInt != 2) {
                recommendStopResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            } else {
                recommendStopResult.error = SearchResult.ERRORNO.SEARCH_OPTION_ERROR;
            }
            return false;
        } catch (JSONException e11) {
            Log.e(f15343b, "Parse RecommendStop error", e11);
            recommendStopResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return false;
        }
    }

    /* renamed from: a */
    private List<RecommendStopInfo> m16674a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i11);
            if (jSONObject != null && jSONObject.length() != 0) {
                RecommendStopInfo recommendStopInfo = new RecommendStopInfo();
                recommendStopInfo.setName(jSONObject.optString("name"));
                recommendStopInfo.setDistance(jSONObject.optDouble("distance"));
                recommendStopInfo.setAddress(jSONObject.optString("address"));
                recommendStopInfo.setId(jSONObject.optString("id"));
                recommendStopInfo.setLocation(m16673a(jSONObject));
                arrayList.add(recommendStopInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private boolean m16676a(JSONObject jSONObject, RecommendStopResult recommendStopResult) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return false;
        }
        recommendStopResult.error = SearchResult.ERRORNO.NO_ERROR;
        if (jSONObject.has("recommendStops")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recommendStops");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                recommendStopResult.setRecommendStopInfoList(m16674a(jSONArrayOptJSONArray));
                return true;
            }
            recommendStopResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return false;
        }
        if (!jSONObject.has("station_info")) {
            return true;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("station_info");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray2.opt(i11);
                if (jSONObject2 != null && jSONObject2.length() != 0) {
                    RecommendStationStopInfo recommendStationStopInfo = new RecommendStationStopInfo();
                    recommendStationStopInfo.setStationName(jSONObject2.optString("station_name"));
                    recommendStationStopInfo.setRecommendStopInfoList(m16674a(jSONObject2.optJSONArray("recommendstops")));
                    arrayList.add(recommendStationStopInfo);
                }
            }
            recommendStopResult.setStationInfoList(arrayList);
            return true;
        }
        recommendStopResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        return false;
    }

    /* renamed from: a */
    private LatLng m16673a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        double dOptDouble = jSONObject.optDouble("bd09ll_y");
        double dOptDouble2 = jSONObject.optDouble("bd09ll_x");
        double dOptDouble3 = jSONObject.optDouble("gcj02ll_y");
        double dOptDouble4 = jSONObject.optDouble("gcj02ll_x");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            if (Double.compare(dOptDouble3, 0.0d) != 0 || Double.compare(dOptDouble4, 0.0d) != 0) {
                return new LatLng(dOptDouble3, dOptDouble4);
            }
        } else if (Double.compare(dOptDouble, 0.0d) != 0 || Double.compare(dOptDouble2, 0.0d) != 0) {
            return new LatLng(dOptDouble, dOptDouble2);
        }
        return null;
    }
}
