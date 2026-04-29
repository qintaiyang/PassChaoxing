package com.baidu.platform.core.building;

import android.util.Log;
import com.baidu.mapapi.search.building.BuildingResult;
import com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.platform.base.AbstractC4612b;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.building.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4738a extends AbstractC4612b {

    /* renamed from: b */
    private static final String f13599b = "a";

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public SearchResult mo12737a(String str) {
        BuildingResult buildingResult = new BuildingResult();
        if (str == null || str.isEmpty()) {
            buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return buildingResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() == 0) {
                buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return buildingResult;
            }
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    buildingResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return buildingResult;
                }
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    strOptString.getClass();
                    if (strOptString.equals("NETWORK_ERROR")) {
                        buildingResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return buildingResult;
                    }
                    if (strOptString.equals("REQUEST_ERROR")) {
                        buildingResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return buildingResult;
                    }
                    buildingResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    return buildingResult;
                }
            }
            if (!m12741a(str, buildingResult, true)) {
                m13350a(str, buildingResult);
            }
            return buildingResult;
        } catch (JSONException e10) {
            Log.e(f13599b, "ParseBuidingResult: ", e10);
            buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return buildingResult;
        }
    }

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public void mo12739a(SearchResult searchResult, Object obj) {
        if (obj instanceof OnGetBuildingSearchResultListener) {
            ((OnGetBuildingSearchResultListener) obj).onGetBuildingResult((BuildingResult) searchResult);
        }
    }

    /* renamed from: a */
    private boolean m13350a(String str, BuildingResult buildingResult) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() == 0) {
                buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return false;
            }
            int iOptInt = jSONObject.optInt("status");
            if (iOptInt == 0) {
                buildingResult.setRelation("in".equals(jSONObject.optString("relation")) ? 1 : 0);
                return m13351a(jSONObject, buildingResult);
            }
            if (iOptInt == 1) {
                buildingResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
            } else if (iOptInt != 2) {
                buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            } else {
                buildingResult.error = SearchResult.ERRORNO.SEARCH_OPTION_ERROR;
            }
            return false;
        } catch (JSONException e10) {
            Log.e(f13599b, "ParseBuidingResult error: ", e10);
            buildingResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return false;
        }
    }

    /* renamed from: a */
    private boolean m13351a(JSONObject jSONObject, BuildingResult buildingResult) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buildinginfo");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(i9);
            if (jSONObject2 != null) {
                BuildingInfo buildingInfo = new BuildingInfo();
                float fOptLong = jSONObject2.optLong("height");
                buildingInfo.setLabel(jSONObject2.optString("label").equals("main") ? 1 : 0);
                buildingInfo.setStructID(jSONObject2.optString("struct_id"));
                buildingInfo.setHeight(fOptLong);
                buildingInfo.setAccuracy(jSONObject2.optInt("accuracy"));
                buildingInfo.setGeom(jSONObject2.optString("geom"));
                buildingInfo.setCenter(jSONObject2.optString("center"));
                arrayList.add(buildingInfo);
            }
        }
        buildingResult.setBuildingList(arrayList);
        return true;
    }
}
