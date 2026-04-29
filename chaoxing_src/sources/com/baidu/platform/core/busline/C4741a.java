package com.baidu.platform.core.busline;

import com.android.common.utils.DateUtils;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.busline.BusLineResult;
import com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.platform.base.AbstractC4612b;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.busline.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4741a extends AbstractC4612b {
    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public SearchResult mo12737a(String str) {
        BusLineResult busLineResult = new BusLineResult();
        if (str == null || str.equals("")) {
            busLineResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return busLineResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    busLineResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return busLineResult;
                }
                if (jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    if (strOptString.equals("NETWORK_ERROR")) {
                        busLineResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return busLineResult;
                    }
                    if (strOptString.equals("REQUEST_ERROR")) {
                        busLineResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return busLineResult;
                    }
                    busLineResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    return busLineResult;
                }
            }
            if (!m12741a(str, busLineResult, false) && !m13355a(str, busLineResult)) {
                busLineResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            }
            return busLineResult;
        } catch (Exception unused) {
            busLineResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return busLineResult;
        }
    }

    /* renamed from: a */
    public boolean m13355a(String str, BusLineResult busLineResult) {
        JSONArray jSONArrayOptJSONArray;
        if (str != null && !"".equals(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C6276i.f19320c);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bsl");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("content")) == null || jSONArrayOptJSONArray.length() <= 0) {
                    return false;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(0);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.dateFormat_HHmm);
                try {
                    busLineResult.setStartTime(simpleDateFormat.parse(jSONObjectOptJSONObject3.optString("startTime")));
                    busLineResult.setEndTime(simpleDateFormat.parse(jSONObjectOptJSONObject3.optString("endTime")));
                } catch (ParseException e10) {
                    e10.printStackTrace();
                }
                busLineResult.setBusLineName(jSONObjectOptJSONObject3.optString("name"));
                busLineResult.setMonthTicket(jSONObjectOptJSONObject3.optInt("isMonTicket") == 1);
                busLineResult.setUid(jSONObjectOptJSONObject3.optString("uid"));
                busLineResult.setBasePrice(jSONObjectOptJSONObject3.optInt("ticketPrice") / 100.0f);
                busLineResult.setLineDirection(jSONObjectOptJSONObject3.optString("line_direction"));
                busLineResult.setMaxPrice(jSONObjectOptJSONObject3.optInt("maxPrice") / 100.0f);
                ArrayList arrayList = new ArrayList();
                List<List<LatLng>> listDecodeLocationList2D = CoordUtil.decodeLocationList2D(jSONObjectOptJSONObject3.optString(MapBundleKey.MapObjKey.OBJ_GEO));
                if (listDecodeLocationList2D != null) {
                    for (List<LatLng> list : listDecodeLocationList2D) {
                        BusLineResult.BusStep busStep = new BusLineResult.BusStep();
                        busStep.setWayPoints(list);
                        arrayList.add(busStep);
                    }
                }
                if (arrayList.size() > 0) {
                    busLineResult.setSteps(arrayList);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("stations");
                if (jSONArrayOptJSONArray2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i9);
                        if (jSONObjectOptJSONObject4 != null) {
                            BusLineResult.BusStation busStation = new BusLineResult.BusStation();
                            busStation.setTitle(jSONObjectOptJSONObject4.optString("name"));
                            busStation.setLocation(CoordUtil.decodeLocation(jSONObjectOptJSONObject4.optString(MapBundleKey.MapObjKey.OBJ_GEO)));
                            busStation.setUid(jSONObjectOptJSONObject4.optString("uid"));
                            arrayList2.add(busStation);
                        }
                    }
                    if (arrayList2.size() > 0) {
                        busLineResult.setStations(arrayList2);
                    }
                }
                busLineResult.error = SearchResult.ERRORNO.NO_ERROR;
                return true;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public void mo12739a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetBusLineSearchResultListener)) {
            return;
        }
        ((OnGetBusLineSearchResultListener) obj).onGetBusLineResult((BusLineResult) searchResult);
    }
}
