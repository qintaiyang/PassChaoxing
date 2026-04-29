package com.baidu.platform.core.route;

import com.baidu.mapapi.common.Logger;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.route.DrivingRouteLine;
import com.baidu.mapapi.search.route.DrivingRouteResult;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.chaoxing.mobile.login.C16774n;
import com.meizu.cloud.pushsdk.notification.model.ActVideoSetting;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5291c extends C5298j {
    /* renamed from: b */
    private boolean m16692b(String str, DrivingRouteResult drivingRouteResult) {
        JSONArray jSONArray;
        int i11;
        boolean z11 = false;
        if (str == null || "".equals(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("error");
            if (iOptInt != 0) {
                if (iOptInt != 4) {
                    return false;
                }
                drivingRouteResult.error = SearchResult.ERRORNO.ST_EN_TOO_NEAR;
                return true;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("cars");
            if (jSONObjectOptJSONObject2 == null) {
                return false;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("option");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("content");
            if (jSONObjectOptJSONObject3 == null || jSONObjectOptJSONObject4 == null) {
                return false;
            }
            RouteNode routeNodeM16689b = m16689b(jSONObjectOptJSONObject3.optJSONObject("start"));
            ArrayList arrayList = new ArrayList();
            RouteNode routeNodeM16687a = m16687a(jSONObjectOptJSONObject3.optJSONArray("end"), arrayList);
            List<DrivingRouteLine.DrivingStep> listM16688a = m16688a(jSONObjectOptJSONObject4.optJSONArray("steps"), jSONObjectOptJSONObject4.optJSONArray("stepts"));
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("routes");
            if (jSONArrayOptJSONArray == null) {
                return false;
            }
            int i12 = 0;
            while (i12 < jSONArrayOptJSONArray.length()) {
                DrivingRouteLine drivingRouteLine = new DrivingRouteLine();
                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray.optJSONObject(i12);
                if (jSONObjectOptJSONObject5 == null) {
                    jSONArray = jSONArrayOptJSONArray;
                    i11 = i12;
                } else {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject5.optJSONArray("legs");
                    if (jSONArrayOptJSONArray2 == null) {
                        return z11;
                    }
                    int length = jSONArrayOptJSONArray2.length();
                    ArrayList arrayList3 = new ArrayList();
                    jSONArray = jSONArrayOptJSONArray;
                    i11 = i12;
                    int i13 = 0;
                    int iOptInt2 = 0;
                    int iOptInt3 = 0;
                    while (i13 < length) {
                        int i14 = length;
                        JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray2.optJSONObject(i13);
                        int i15 = i13;
                        if (jSONObjectOptJSONObject6 != null) {
                            iOptInt3 += jSONObjectOptJSONObject6.optInt("distance");
                            iOptInt2 += jSONObjectOptJSONObject6.optInt("duration");
                            List<DrivingRouteLine.DrivingStep> listM16691b = m16691b(jSONObjectOptJSONObject6.optJSONArray("stepis"), listM16688a);
                            if (listM16691b != null) {
                                arrayList3.addAll(listM16691b);
                            }
                        }
                        i13 = i15 + 1;
                        length = i14;
                    }
                    drivingRouteLine.setStarting(routeNodeM16689b);
                    drivingRouteLine.setTerminal(routeNodeM16687a);
                    if (arrayList.size() == 0) {
                        drivingRouteLine.setWayPoints(null);
                    } else {
                        drivingRouteLine.setWayPoints(arrayList);
                    }
                    drivingRouteLine.setDistance(iOptInt3);
                    drivingRouteLine.setDuration(iOptInt2);
                    drivingRouteLine.setCongestionDistance(jSONObjectOptJSONObject5.optInt("congestion_length"));
                    drivingRouteLine.setLightNum(jSONObjectOptJSONObject5.optInt("light_num"));
                    drivingRouteLine.setToll(jSONObjectOptJSONObject5.optInt("toll"));
                    if (arrayList3.size() == 0) {
                        drivingRouteLine.setSteps(null);
                    } else {
                        drivingRouteLine.setSteps(arrayList3);
                    }
                    arrayList2.add(drivingRouteLine);
                }
                i12 = i11 + 1;
                jSONArrayOptJSONArray = jSONArray;
                z11 = false;
            }
            drivingRouteResult.setRouteLines(arrayList2);
            drivingRouteResult.setTaxiInfos(m16693c(jSONObjectOptJSONObject4.optString("taxis")));
            return true;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private List<TaxiInfo> m16693c(String str) {
        if (str != null && str.length() > 0) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    if (jSONObject != null) {
                        TaxiInfo taxiInfo = new TaxiInfo();
                        String strOptString = jSONObject.optString("total_price");
                        if (strOptString == null || strOptString.equals("")) {
                            taxiInfo.setTotalPrice(0.0f);
                        } else {
                            taxiInfo.setTotalPrice(Float.parseFloat(strOptString));
                        }
                        arrayList.add(taxiInfo);
                    }
                }
                return arrayList;
            } catch (JSONException e11) {
                if (Logger.debugEnable()) {
                    e11.printStackTrace();
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m16695a(String str, DrivingRouteResult drivingRouteResult) {
        if (str == null || str.equals("")) {
            drivingRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    drivingRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return;
                }
                if (jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    if (strOptString.equals("NETWORK_ERROR")) {
                        drivingRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return;
                    } else if (strOptString.equals("REQUEST_ERROR")) {
                        drivingRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return;
                    } else {
                        drivingRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                        return;
                    }
                }
            }
            if (m16022a(str, drivingRouteResult, false) || m16692b(str, drivingRouteResult)) {
                return;
            }
            drivingRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        } catch (Exception unused) {
            drivingRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        }
    }

    /* renamed from: c */
    private int[] m16694c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("end");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("status");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        int length2 = jSONArrayOptJSONArray2.length();
        int i11 = 0;
        while (i11 < length) {
            int iOptInt = jSONArrayOptJSONArray.optInt(i11);
            int iOptInt2 = i11 < length2 ? jSONArrayOptJSONArray2.optInt(i11) : 0;
            for (int i12 = 0; i12 < iOptInt; i12++) {
                arrayList.add(Integer.valueOf(iOptInt2));
            }
            i11++;
        }
        int[] iArr = new int[arrayList.size()];
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
        }
        return iArr;
    }

    /* renamed from: a */
    private RouteNode m16687a(JSONArray jSONArray, List<RouteNode> list) {
        int length;
        if (jSONArray != null && (length = jSONArray.length()) > 0) {
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    RouteNode routeNodeM16689b = m16689b(jSONObjectOptJSONObject);
                    if (i11 == length - 1) {
                        return routeNodeM16689b;
                    }
                    list.add(routeNodeM16689b);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<DrivingRouteLine.DrivingStep> m16688a(JSONArray jSONArray, JSONArray jSONArray2) {
        int length;
        int length2;
        boolean z11;
        int i11;
        int i12;
        int i13;
        if (jSONArray == null || (length = jSONArray.length()) <= 0) {
            return null;
        }
        if (jSONArray2 != null) {
            length2 = jSONArray2.length();
            if (length2 > 0) {
                z11 = true;
            }
            ArrayList arrayList = new ArrayList();
            int i14 = 0;
            for (i11 = 0; i11 < length; i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    DrivingRouteLine.DrivingStep drivingStep = new DrivingRouteLine.DrivingStep();
                    drivingStep.setDistance(jSONObjectOptJSONObject.optInt("distance"));
                    drivingStep.setDirection(jSONObjectOptJSONObject.optInt("direction") * 30);
                    String strOptString = jSONObjectOptJSONObject.optString("instructions");
                    if (strOptString != null && strOptString.length() >= 4) {
                        strOptString = strOptString.replaceAll("/?[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
                    }
                    drivingStep.setInstructions(strOptString);
                    String strOptString2 = jSONObjectOptJSONObject.optString("start_instructions");
                    if (strOptString2 == null) {
                        int distance = drivingStep.getDistance();
                        if (distance < 1000) {
                            strOptString2 = " - " + distance + "米";
                            i12 = length2;
                            i13 = 1;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(" - ");
                            i12 = length2;
                            i13 = 1;
                            sb2.append(distance / 1000.0d);
                            sb2.append("公里");
                            strOptString2 = sb2.toString();
                        }
                        if (i14 <= arrayList.size()) {
                            strOptString2 = ((DrivingRouteLine.DrivingStep) arrayList.get(i14 - 1)).getExitInstructions() + strOptString2;
                        }
                    } else {
                        i12 = length2;
                        i13 = 1;
                    }
                    drivingStep.setEntranceInstructions(strOptString2);
                    drivingStep.setExitInstructions(jSONObjectOptJSONObject.optString("end_instructions"));
                    drivingStep.setNumTurns(jSONObjectOptJSONObject.optInt("turn"));
                    drivingStep.setRoadLevel(jSONObjectOptJSONObject.optInt("road_level"));
                    drivingStep.setRoadName(jSONObjectOptJSONObject.optString("road_name"));
                    List<LatLng> listM16690b = m16690b(jSONObjectOptJSONObject.optJSONArray("spath"));
                    drivingStep.setPathList(listM16690b);
                    if (listM16690b != null) {
                        RouteNode routeNode = new RouteNode();
                        routeNode.setLocation(listM16690b.get(0));
                        drivingStep.setEntrance(routeNode);
                        RouteNode routeNode2 = new RouteNode();
                        routeNode2.setLocation(listM16690b.get(listM16690b.size() - i13));
                        drivingStep.setExit(routeNode2);
                    }
                    length2 = i12;
                    if (z11 && i11 < length2) {
                        drivingStep.setTrafficList(m16694c(jSONArray2.optJSONObject(i11)));
                    }
                    i14++;
                    arrayList.add(drivingStep);
                }
            }
            return arrayList;
        }
        length2 = 0;
        z11 = false;
        ArrayList arrayList2 = new ArrayList();
        int i142 = 0;
        while (i11 < length) {
        }
        return arrayList2;
    }

    /* renamed from: b */
    private RouteNode m16689b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(jSONObject.optString(ActVideoSetting.WIFI_DISPLAY));
        routeNode.setUid(jSONObject.optString("uid"));
        GeoPoint geoPoint = new GeoPoint(0, 0);
        if (jSONObject.optJSONArray("spt") != null) {
            geoPoint.setLongitudeE6(r5.optInt(0));
            geoPoint.setLatitudeE6(r5.optInt(1));
        }
        routeNode.setLocation(CoordUtil.mc2ll(geoPoint));
        return routeNode;
    }

    /* renamed from: b */
    private List<LatLng> m16690b(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) < 6) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        double dOptInt = 0.0d;
        double dOptInt2 = 0.0d;
        for (int i11 = 5; i11 < length; i11++) {
            if (i11 % 2 != 0) {
                dOptInt2 += jSONArray.optInt(i11);
            } else {
                dOptInt += jSONArray.optInt(i11);
                arrayList.add(CoordUtil.mc2ll(new GeoPoint(dOptInt, dOptInt2)));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private List<DrivingRouteLine.DrivingStep> m16691b(JSONArray jSONArray, List<DrivingRouteLine.DrivingStep> list) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) <= 0 || list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < length; i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt(C16774n.f59671j);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("s");
                for (int i12 = 0; i12 < iOptInt; i12++) {
                    int i13 = iOptInt2 + i12;
                    if (i13 < list.size()) {
                        arrayList.add(list.get(i13));
                    }
                }
            }
        }
        return arrayList;
    }
}
