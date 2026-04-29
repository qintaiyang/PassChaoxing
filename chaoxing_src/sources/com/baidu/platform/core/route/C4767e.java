package com.baidu.platform.core.route;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.IndoorRouteLine;
import com.baidu.mapapi.search.route.IndoorRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.platform.base.AbstractC4612b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapController;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4767e extends AbstractC4612b {
    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public SearchResult mo12737a(String str) {
        IndoorRouteResult indoorRouteResult = new IndoorRouteResult();
        if (str == null || str.equals("")) {
            indoorRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return indoorRouteResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    indoorRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return indoorRouteResult;
                }
                if (jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    if (strOptString.equals("NETWORK_ERROR")) {
                        indoorRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return indoorRouteResult;
                    }
                    if (strOptString.equals("REQUEST_ERROR")) {
                        indoorRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return indoorRouteResult;
                    }
                    indoorRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    return indoorRouteResult;
                }
            }
            if (!m13417a(str, indoorRouteResult)) {
                indoorRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            }
            return indoorRouteResult;
        } catch (Exception unused) {
            indoorRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return indoorRouteResult;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m13417a(String str, IndoorRouteResult indoorRouteResult) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArray;
        int i9;
        JSONArray jSONArray2;
        int i10;
        JSONArray jSONArray3;
        String str2;
        String str3;
        String str4;
        if (str == null || "".equals(str)) {
            return false;
        }
        try {
            JSONObject jSONObjectOptJSONObject3 = new JSONObject(str).optJSONObject("indoor_navi");
            if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("option")) == null) {
                return false;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
            if (iOptInt != 0) {
                if (iOptInt == 6) {
                    indoorRouteResult.error = SearchResult.ERRORNO.INDOOR_ROUTE_NO_IN_BUILDING;
                    return true;
                }
                if (iOptInt != 7) {
                    return false;
                }
                indoorRouteResult.error = SearchResult.ERRORNO.INDOOR_ROUTE_NO_IN_SAME_BUILDING;
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("routes");
            if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("legs");
            if (jSONArrayOptJSONArray2 == null) {
                return false;
            }
            int i11 = 0;
            while (i11 < jSONArrayOptJSONArray2.length()) {
                IndoorRouteLine indoorRouteLine = new IndoorRouteLine();
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i11);
                if (jSONObjectOptJSONObject4 == null) {
                    jSONArray = jSONArrayOptJSONArray2;
                    i9 = i11;
                } else {
                    String str5 = "distance";
                    indoorRouteLine.setDistance(jSONObjectOptJSONObject4.optInt("distance"));
                    String str6 = "duration";
                    indoorRouteLine.setDuration(jSONObjectOptJSONObject4.optInt("duration"));
                    String str7 = "sstart_location";
                    indoorRouteLine.setStarting(RouteNode.location(m13416a(jSONObjectOptJSONObject4, "sstart_location")));
                    indoorRouteLine.setTerminal(RouteNode.location(m13416a(jSONObjectOptJSONObject4, "send_location")));
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("steps");
                    if (jSONArrayOptJSONArray3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int i12 = 0;
                        while (i12 < jSONArrayOptJSONArray3.length()) {
                            IndoorRouteLine.IndoorRouteStep indoorRouteStep = new IndoorRouteLine.IndoorRouteStep();
                            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i12);
                            if (jSONObjectOptJSONObject5 == null) {
                                jSONArray2 = jSONArrayOptJSONArray2;
                                i10 = i11;
                                jSONArray3 = jSONArrayOptJSONArray3;
                                str2 = str5;
                                str3 = str6;
                                str4 = str7;
                            } else {
                                indoorRouteStep.setDistance(jSONObjectOptJSONObject5.optInt(str5));
                                indoorRouteStep.setDuration(jSONObjectOptJSONObject5.optInt(str6));
                                indoorRouteStep.setBuildingId(jSONObjectOptJSONObject5.optString("buildingid"));
                                indoorRouteStep.setFloorId(jSONObjectOptJSONObject5.optString("floorid"));
                                indoorRouteStep.setEntrace(RouteNode.location(m13416a(jSONObjectOptJSONObject5, str7)));
                                indoorRouteStep.setExit(RouteNode.location(m13416a(jSONObjectOptJSONObject5, "send_location")));
                                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject5.optJSONArray("spath");
                                if (jSONArrayOptJSONArray4 != null) {
                                    jSONArray2 = jSONArrayOptJSONArray2;
                                    ArrayList arrayList3 = new ArrayList();
                                    double d10 = 0.0d;
                                    i10 = i11;
                                    jSONArray3 = jSONArrayOptJSONArray3;
                                    double d11 = 0.0d;
                                    int i13 = 5;
                                    while (i13 < jSONArrayOptJSONArray4.length()) {
                                        double dOptDouble = d11 + jSONArrayOptJSONArray4.optDouble(i13 + 1);
                                        String str8 = str6;
                                        double dOptDouble2 = d10 + jSONArrayOptJSONArray4.optDouble(i13);
                                        JSONArray jSONArray4 = jSONArrayOptJSONArray4;
                                        GeoPoint geoPoint = new GeoPoint(0, 0);
                                        d11 = dOptDouble;
                                        geoPoint.setLatitudeE6((int) dOptDouble);
                                        geoPoint.setLongitudeE6((int) dOptDouble2);
                                        LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
                                        arrayList3.add(Double.valueOf(latLngMc2ll.latitude));
                                        arrayList3.add(Double.valueOf(latLngMc2ll.longitude));
                                        i13 += 2;
                                        jSONArrayOptJSONArray4 = jSONArray4;
                                        str5 = str5;
                                        d10 = dOptDouble2;
                                        str6 = str8;
                                        str7 = str7;
                                    }
                                    str2 = str5;
                                    str3 = str6;
                                    str4 = str7;
                                    indoorRouteStep.setPath(arrayList3);
                                    indoorRouteStep.setInstructions(jSONObjectOptJSONObject5.optString("instructions"));
                                    JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject5.optJSONArray("pois");
                                    if (jSONArrayOptJSONArray5 != null) {
                                        ArrayList arrayList4 = new ArrayList();
                                        for (int i14 = 0; i14 < jSONArrayOptJSONArray5.length(); i14++) {
                                            JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray5.optJSONObject(i14);
                                            if (jSONObjectOptJSONObject6 != null) {
                                                IndoorRouteLine.IndoorRouteStep.IndoorStepNode indoorStepNode = new IndoorRouteLine.IndoorRouteStep.IndoorStepNode();
                                                indoorStepNode.setDetail(jSONObjectOptJSONObject6.optString("detail"));
                                                indoorStepNode.setName(jSONObjectOptJSONObject6.optString("name"));
                                                indoorStepNode.setType(jSONObjectOptJSONObject6.optInt("type"));
                                                indoorStepNode.setLocation(m13416a(jSONObjectOptJSONObject6, MapController.LOCATION_LAYER_TAG));
                                                arrayList4.add(indoorStepNode);
                                            }
                                        }
                                        indoorRouteStep.setStepNodes(arrayList4);
                                    }
                                    arrayList2.add(indoorRouteStep);
                                }
                            }
                            i12++;
                            jSONArrayOptJSONArray2 = jSONArray2;
                            i11 = i10;
                            jSONArrayOptJSONArray3 = jSONArray3;
                            str6 = str3;
                            str7 = str4;
                            str5 = str2;
                        }
                        jSONArray = jSONArrayOptJSONArray2;
                        i9 = i11;
                        if (arrayList2.size() > 0) {
                            indoorRouteLine.setSteps(arrayList2);
                        }
                    } else {
                        jSONArray = jSONArrayOptJSONArray2;
                        i9 = i11;
                    }
                    arrayList.add(indoorRouteLine);
                }
                i11 = i9 + 1;
                jSONArrayOptJSONArray2 = jSONArray;
            }
            indoorRouteResult.setRouteLines(arrayList);
            return true;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private LatLng m13416a(JSONObject jSONObject, String str) {
        if (jSONObject.optJSONArray(str) == null) {
            return null;
        }
        GeoPoint geoPoint = new GeoPoint(0, 0);
        geoPoint.setLatitudeE6((int) r4.optDouble(1));
        geoPoint.setLongitudeE6((int) r4.optDouble(0));
        return CoordUtil.mc2ll(geoPoint);
    }

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public void mo12739a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetRoutePlanResultListener)) {
            return;
        }
        ((OnGetRoutePlanResultListener) obj).onGetIndoorRouteResult((IndoorRouteResult) searchResult);
    }
}
