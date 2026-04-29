package com.baidu.platform.core.route;

import com.arthenica.ffmpegkit.C4023g;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.VehicleInfo;
import com.baidu.mapapi.search.route.TransitRouteLine;
import com.baidu.mapapi.search.route.TransitRouteResult;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4773k extends C4772j {
    /* renamed from: c */
    private RouteNode m13437c(JSONObject jSONObject, String str) {
        if (jSONObject == null || str == null || "".equals(str)) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(jSONObjectOptJSONObject.optString("wd"));
        routeNode.setUid(jSONObjectOptJSONObject.optString("uid"));
        routeNode.setLocation(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString("pt")));
        return routeNode;
    }

    /* renamed from: b */
    public void m13440b(String str, TransitRouteResult transitRouteResult) {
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
            if (m12741a(str, transitRouteResult, false) || m13435a(str, transitRouteResult)) {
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
    private boolean m13435a(String str, TransitRouteResult transitRouteResult) {
        JSONArray jSONArray;
        RouteNode routeNode;
        JSONArray jSONArray2;
        RouteNode routeNode2;
        int i9 = 0;
        if (str == null || str.length() <= 0) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C6276i.f19320c);
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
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
                transitRouteResult.setTaxiInfo(m13436b(jSONObjectOptJSONObject3));
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("option");
            if (jSONObjectOptJSONObject4 == null) {
                return false;
            }
            RouteNode routeNodeM13437c = m13437c(jSONObjectOptJSONObject4, C4023g.f8162d);
            RouteNode routeNodeM13437c2 = m13437c(jSONObjectOptJSONObject4, C4023g.f8164f);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("routes");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject2 = (JSONObject) ((JSONObject) jSONArrayOptJSONArray.opt(i10)).optJSONArray("legs").opt(i9);
                if (jSONObject2 == null) {
                    jSONArray = jSONArrayOptJSONArray;
                    routeNode = routeNodeM13437c2;
                } else {
                    TransitRouteLine transitRouteLine = new TransitRouteLine();
                    transitRouteLine.setDistance(jSONObject2.optInt("distance"));
                    transitRouteLine.setDuration(jSONObject2.optInt("duration"));
                    transitRouteLine.setStarting(routeNodeM13437c);
                    transitRouteLine.setTerminal(routeNodeM13437c2);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("steps");
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        int i11 = 0;
                        while (i11 < jSONArrayOptJSONArray2.length()) {
                            JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONObject(i11).optJSONArray("step");
                            if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
                                jSONArray2 = jSONArrayOptJSONArray;
                                routeNode2 = routeNodeM13437c2;
                            } else {
                                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i9);
                                TransitRouteLine.TransitStep transitStep = new TransitRouteLine.TransitStep();
                                transitStep.setEntrace(RouteNode.location(CoordUtil.decodeLocation(jSONObjectOptJSONObject5.optString("start_location"))));
                                transitStep.setExit(RouteNode.location(CoordUtil.decodeLocation(jSONObjectOptJSONObject5.optString("end_location"))));
                                jSONArray2 = jSONArrayOptJSONArray;
                                routeNode2 = routeNodeM13437c2;
                                if (jSONObjectOptJSONObject5.optInt("type") == 5) {
                                    transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.WAKLING);
                                } else {
                                    transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.BUSLINE);
                                }
                                transitStep.setInstructions(m13439d(jSONObjectOptJSONObject5.optString("instructions")));
                                transitStep.setDistance(jSONObjectOptJSONObject5.optInt("distance"));
                                transitStep.setDuration(jSONObjectOptJSONObject5.optInt("duration"));
                                transitStep.setPathString(jSONObjectOptJSONObject5.optString("path"));
                                if (jSONObjectOptJSONObject5.has("vehicle")) {
                                    transitStep.setVehicleInfo(m13438c(jSONObjectOptJSONObject5.optString("vehicle")));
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
                            i11++;
                            jSONArrayOptJSONArray = jSONArray2;
                            routeNodeM13437c2 = routeNode2;
                            i9 = 0;
                        }
                        jSONArray = jSONArrayOptJSONArray;
                        routeNode = routeNodeM13437c2;
                        transitRouteLine.setSteps(arrayList2);
                        arrayList.add(transitRouteLine);
                    }
                }
                i10++;
                jSONArrayOptJSONArray = jSONArray;
                routeNodeM13437c2 = routeNode;
                i9 = 0;
            }
            transitRouteResult.setRoutelines(arrayList);
            return true;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    private String m13439d(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z9 = false;
        for (char c10 : str.toCharArray()) {
            if (c10 == '<') {
                z9 = true;
            } else if (c10 == '>') {
                z9 = false;
            } else if (!z9) {
                sb.append(c10);
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    private VehicleInfo m13438c(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.printStackTrace();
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
    private TaxiInfo m13436b(JSONObject jSONObject) {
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
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                fOptDouble = 0.0f;
                fOptDouble2 = 0.0f;
                fOptDouble3 = 0.0f;
                break;
            }
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(i9);
            if (jSONObject2 != null && jSONObject2.optString("desc").contains("白天")) {
                fOptDouble = (float) jSONObject2.optDouble("km_price");
                fOptDouble2 = (float) jSONObject2.optDouble("start_price");
                fOptDouble3 = (float) jSONObject2.optDouble("total_price");
                break;
            }
            i9++;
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
