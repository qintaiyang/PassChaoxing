package com.baidu.platform.core.route;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.VehicleInfo;
import com.baidu.mapapi.search.route.TransitRouteLine;
import com.baidu.mapapi.search.route.TransitRouteResult;
import com.meizu.cloud.pushsdk.notification.model.ActVideoSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5299k extends C5298j {
    /* renamed from: c */
    private RouteNode m16718c(JSONObject jSONObject, String str) {
        if (jSONObject == null || str == null || "".equals(str)) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(jSONObjectOptJSONObject.optString(ActVideoSetting.WIFI_DISPLAY));
        routeNode.setUid(jSONObjectOptJSONObject.optString("uid"));
        routeNode.setLocation(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString(AdvertisementOption.PRIORITY_VALID_TIME)));
        return routeNode;
    }

    /* renamed from: b */
    public void m16721b(String str, TransitRouteResult transitRouteResult) {
        if (str == null || str.equals("")) {
            transitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    transitRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return;
                }
                if (jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    if (strOptString.equals("NETWORK_ERROR")) {
                        transitRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return;
                    } else if (strOptString.equals("REQUEST_ERROR")) {
                        transitRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return;
                    } else {
                        transitRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                        return;
                    }
                }
            }
            if (m16022a(str, transitRouteResult, false) || m16716a(str, transitRouteResult)) {
                return;
            }
            transitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        } catch (Exception unused) {
            transitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m16716a(String str, TransitRouteResult transitRouteResult) {
        JSONArray jSONArray;
        RouteNode routeNode;
        JSONArray jSONArray2;
        RouteNode routeNode2;
        int i11 = 0;
        if (str == null || str.length() <= 0) {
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
                if (iOptInt == 1) {
                    transitRouteResult.error = SearchResult.ERRORNO.ST_EN_TOO_NEAR;
                    return true;
                }
                if (iOptInt != 200) {
                    return false;
                }
                transitRouteResult.error = SearchResult.ERRORNO.NOT_SUPPORT_BUS_2CITY;
                return true;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bus");
            if (jSONObjectOptJSONObject2 == null) {
                return false;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("taxi");
            if (jSONObjectOptJSONObject3 != null) {
                transitRouteResult.setTaxiInfo(m16717b(jSONObjectOptJSONObject3));
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("option");
            if (jSONObjectOptJSONObject4 == null) {
                return false;
            }
            RouteNode routeNodeM16718c = m16718c(jSONObjectOptJSONObject4, "start");
            RouteNode routeNodeM16718c2 = m16718c(jSONObjectOptJSONObject4, "end");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("routes");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            int i12 = 0;
            while (i12 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject2 = (JSONObject) ((JSONObject) jSONArrayOptJSONArray.opt(i12)).optJSONArray("legs").opt(i11);
                if (jSONObject2 == null) {
                    jSONArray = jSONArrayOptJSONArray;
                    routeNode = routeNodeM16718c2;
                } else {
                    TransitRouteLine transitRouteLine = new TransitRouteLine();
                    transitRouteLine.setDistance(jSONObject2.optInt("distance"));
                    transitRouteLine.setDuration(jSONObject2.optInt("duration"));
                    transitRouteLine.setStarting(routeNodeM16718c);
                    transitRouteLine.setTerminal(routeNodeM16718c2);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("steps");
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        int i13 = 0;
                        while (i13 < jSONArrayOptJSONArray2.length()) {
                            JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONObject(i13).optJSONArray("step");
                            if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
                                jSONArray2 = jSONArrayOptJSONArray;
                                routeNode2 = routeNodeM16718c2;
                            } else {
                                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i11);
                                TransitRouteLine.TransitStep transitStep = new TransitRouteLine.TransitStep();
                                transitStep.setEntrace(RouteNode.location(CoordUtil.decodeLocation(jSONObjectOptJSONObject5.optString("start_location"))));
                                transitStep.setExit(RouteNode.location(CoordUtil.decodeLocation(jSONObjectOptJSONObject5.optString("end_location"))));
                                jSONArray2 = jSONArrayOptJSONArray;
                                routeNode2 = routeNodeM16718c2;
                                if (jSONObjectOptJSONObject5.optInt("type") == 5) {
                                    transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.WAKLING);
                                } else {
                                    transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.BUSLINE);
                                }
                                transitStep.setInstructions(m16720d(jSONObjectOptJSONObject5.optString("instructions")));
                                transitStep.setDistance(jSONObjectOptJSONObject5.optInt("distance"));
                                transitStep.setDuration(jSONObjectOptJSONObject5.optInt("duration"));
                                transitStep.setPathString(jSONObjectOptJSONObject5.optString("path"));
                                if (jSONObjectOptJSONObject5.has("vehicle")) {
                                    transitStep.setVehicleInfo(m16719c(jSONObjectOptJSONObject5.optString("vehicle")));
                                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("vehicle");
                                    transitStep.getEntrance().setUid(jSONObjectOptJSONObject6.optString("start_uid"));
                                    transitStep.getEntrance().setTitle(jSONObjectOptJSONObject6.optString("start_name"));
                                    transitStep.getExit().setUid(jSONObjectOptJSONObject6.optString("end_uid"));
                                    transitStep.getExit().setTitle(jSONObjectOptJSONObject6.optString("end_name"));
                                    if (jSONObjectOptJSONObject6.optInt("type") == 1) {
                                        transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.SUBWAY);
                                    } else {
                                        transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.BUSLINE);
                                    }
                                }
                                arrayList2.add(transitStep);
                            }
                            i13++;
                            jSONArrayOptJSONArray = jSONArray2;
                            routeNodeM16718c2 = routeNode2;
                            i11 = 0;
                        }
                        jSONArray = jSONArrayOptJSONArray;
                        routeNode = routeNodeM16718c2;
                        transitRouteLine.setSteps(arrayList2);
                        arrayList.add(transitRouteLine);
                    }
                }
                i12++;
                jSONArrayOptJSONArray = jSONArray;
                routeNodeM16718c2 = routeNode;
                i11 = 0;
            }
            transitRouteResult.setRoutelines(arrayList);
            return true;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    private String m16720d(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = false;
        for (char c11 : str.toCharArray()) {
            if (c11 == '<') {
                z11 = true;
            } else if (c11 == '>') {
                z11 = false;
            } else if (!z11) {
                sb2.append(c11);
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    private VehicleInfo m16719c(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e11) {
            e11.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        VehicleInfo vehicleInfo = new VehicleInfo();
        vehicleInfo.setZonePrice(jSONObject.optInt("zone_price"));
        vehicleInfo.setTotalPrice(jSONObject.optInt("total_price"));
        vehicleInfo.setTitle(jSONObject.optString("name"));
        vehicleInfo.setPassStationNum(jSONObject.optInt("stop_num"));
        vehicleInfo.setUid(jSONObject.optString("uid"));
        return vehicleInfo;
    }

    /* renamed from: b */
    private TaxiInfo m16717b(JSONObject jSONObject) {
        float fOptDouble;
        float fOptDouble2;
        float fOptDouble3;
        if (jSONObject == null) {
            return null;
        }
        TaxiInfo taxiInfo = new TaxiInfo();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("detail");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                fOptDouble = 0.0f;
                fOptDouble2 = 0.0f;
                fOptDouble3 = 0.0f;
                break;
            }
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(i11);
            if (jSONObject2 != null && jSONObject2.optString(SocialConstants.PARAM_APP_DESC).contains("白天")) {
                fOptDouble = (float) jSONObject2.optDouble("km_price");
                fOptDouble2 = (float) jSONObject2.optDouble("start_price");
                fOptDouble3 = (float) jSONObject2.optDouble("total_price");
                break;
            }
            i11++;
        }
        taxiInfo.setDesc(jSONObject.optString("remark"));
        taxiInfo.setDistance(jSONObject.optInt("distance"));
        taxiInfo.setDuration(jSONObject.optInt("duration"));
        taxiInfo.setTotalPrice(fOptDouble3);
        taxiInfo.setStartPrice(fOptDouble2);
        taxiInfo.setPerKMPrice(fOptDouble);
        return taxiInfo;
    }
}
