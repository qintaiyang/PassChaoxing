package com.baidu.platform.core.route;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BusInfo;
import com.baidu.mapapi.search.core.CoachInfo;
import com.baidu.mapapi.search.core.PlaneInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.PriceInfo;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.TrainInfo;
import com.baidu.mapapi.search.core.TransitResultNode;
import com.baidu.mapapi.search.route.MassTransitRouteLine;
import com.baidu.mapapi.search.route.MassTransitRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.SuggestAddrInfo;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC5138b;
import com.meizu.cloud.pushsdk.notification.model.ActVideoSetting;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5295g extends AbstractC5138b {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private MassTransitRouteLine.TransitStep m16704b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        MassTransitRouteLine.TransitStep transitStep = new MassTransitRouteLine.TransitStep();
        transitStep.setDistance((int) jSONObject.optDouble("distance"));
        transitStep.setDuration((int) jSONObject.optDouble("duration"));
        transitStep.setInstructions(jSONObject.optString("instructions"));
        transitStep.setPathString(jSONObject.optString("path"));
        transitStep.setTrafficConditions(m16706c(jSONObject.optJSONArray("traffic_condition")));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("start_location");
        if (jSONObjectOptJSONObject != null) {
            LatLng latLng = new LatLng(jSONObjectOptJSONObject.optDouble("lat"), jSONObjectOptJSONObject.optDouble("lng"));
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.baiduToGcj(latLng);
            }
            transitStep.setStartLocation(latLng);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("end_location");
        if (jSONObjectOptJSONObject2 != null) {
            LatLng latLng2 = new LatLng(jSONObjectOptJSONObject2.optDouble("lat"), jSONObjectOptJSONObject2.optDouble("lng"));
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.baiduToGcj(latLng2);
            }
            transitStep.setEndLocation(latLng2);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("vehicle_info");
        if (jSONObjectOptJSONObject3 != null) {
            int iOptInt = jSONObjectOptJSONObject3.optInt("type");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("detail");
            switch (iOptInt) {
                case 1:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_TRAIN);
                    if (jSONObjectOptJSONObject4 != null) {
                        TrainInfo trainInfo = new TrainInfo();
                        trainInfo.setName(jSONObjectOptJSONObject4.optString("name"));
                        trainInfo.setPrice(jSONObjectOptJSONObject4.optDouble("price"));
                        trainInfo.setBooking(jSONObjectOptJSONObject4.optString("booking"));
                        trainInfo.setDepartureStation(jSONObjectOptJSONObject4.optString("departure_station"));
                        trainInfo.setArriveStation(jSONObjectOptJSONObject4.optString("arrive_station"));
                        trainInfo.setDepartureTime(jSONObjectOptJSONObject4.optString("departure_time"));
                        trainInfo.setArriveTime(jSONObjectOptJSONObject4.optString("arrive_time"));
                        transitStep.setTrainInfo(trainInfo);
                        break;
                    }
                    break;
                case 2:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_PLANE);
                    if (jSONObjectOptJSONObject4 != null) {
                        PlaneInfo planeInfo = new PlaneInfo();
                        planeInfo.setName(jSONObjectOptJSONObject4.optString("name"));
                        planeInfo.setPrice(jSONObjectOptJSONObject4.optDouble("price"));
                        planeInfo.setDiscount(jSONObjectOptJSONObject4.optDouble("discount"));
                        planeInfo.setAirlines(jSONObjectOptJSONObject4.optString("airlines"));
                        planeInfo.setBooking(jSONObjectOptJSONObject4.optString("booking"));
                        planeInfo.setDepartureStation(jSONObjectOptJSONObject4.optString("departure_station"));
                        planeInfo.setArriveStation(jSONObjectOptJSONObject4.optString("arrive_station"));
                        planeInfo.setDepartureTime(jSONObjectOptJSONObject4.optString("departure_time"));
                        planeInfo.setArriveTime(jSONObjectOptJSONObject4.optString("arrive_time"));
                        transitStep.setPlaneInfo(planeInfo);
                        return transitStep;
                    }
                    break;
                case 3:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_BUS);
                    if (jSONObjectOptJSONObject4 != null) {
                        BusInfo busInfo = new BusInfo();
                        busInfo.setName(jSONObjectOptJSONObject4.optString("name"));
                        busInfo.setType(jSONObjectOptJSONObject4.optInt("type"));
                        busInfo.setStopNum(jSONObjectOptJSONObject4.optInt("stop_num"));
                        busInfo.setDepartureStation(jSONObjectOptJSONObject4.optString("on_station"));
                        busInfo.setArriveStation(jSONObjectOptJSONObject4.optString("off_station"));
                        busInfo.setDepartureTime(jSONObjectOptJSONObject4.optString("first_time"));
                        busInfo.setArriveTime(jSONObjectOptJSONObject4.optString("last_time"));
                        transitStep.setBusInfo(busInfo);
                        return transitStep;
                    }
                    break;
                case 4:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_DRIVING);
                    return transitStep;
                case 5:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_WALK);
                    return transitStep;
                case 6:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_COACH);
                    if (jSONObjectOptJSONObject4 != null) {
                        CoachInfo coachInfo = new CoachInfo();
                        coachInfo.setName(jSONObjectOptJSONObject4.optString("name"));
                        coachInfo.setPrice(jSONObjectOptJSONObject4.optDouble("price"));
                        coachInfo.setBooking(jSONObjectOptJSONObject4.optString("booking"));
                        coachInfo.setProviderName(jSONObjectOptJSONObject4.optString("provider_name"));
                        coachInfo.setProviderUrl(jSONObjectOptJSONObject4.optString("provider_url"));
                        coachInfo.setDepartureStation(jSONObjectOptJSONObject4.optString("departure_station"));
                        coachInfo.setArriveStation(jSONObjectOptJSONObject4.optString("arrive_station"));
                        coachInfo.setDepartureTime(jSONObjectOptJSONObject4.optString("departure_time"));
                        coachInfo.setArriveTime(jSONObjectOptJSONObject4.optString("arrive_time"));
                        transitStep.setCoachInfo(coachInfo);
                        return transitStep;
                    }
                    break;
            }
        }
        return transitStep;
    }

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public SearchResult mo16018a(String str) {
        MassTransitRouteResult massTransitRouteResult = new MassTransitRouteResult();
        if (str == null || str.equals("")) {
            massTransitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return massTransitRouteResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    massTransitRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return massTransitRouteResult;
                }
                if (jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    if (strOptString.equals("NETWORK_ERROR")) {
                        massTransitRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return massTransitRouteResult;
                    }
                    if (strOptString.equals("REQUEST_ERROR")) {
                        massTransitRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return massTransitRouteResult;
                    }
                    massTransitRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    return massTransitRouteResult;
                }
            }
            if (!m16022a(str, massTransitRouteResult, false) && !m16708a(str, massTransitRouteResult)) {
                massTransitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            }
            return massTransitRouteResult;
        } catch (Exception unused) {
            massTransitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return massTransitRouteResult;
        }
    }

    /* renamed from: c */
    private List<MassTransitRouteLine.TransitStep.TrafficCondition> m16706c(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
            if (jSONObjectOptJSONObject != null) {
                MassTransitRouteLine.TransitStep.TrafficCondition trafficCondition = new MassTransitRouteLine.TransitStep.TrafficCondition();
                trafficCondition.setTrafficStatus(jSONObjectOptJSONObject.optInt("status"));
                trafficCondition.setTrafficGeoCnt(jSONObjectOptJSONObject.optInt("geo_cnt"));
                arrayList.add(trafficCondition);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    private List<List<MassTransitRouteLine.TransitStep>> m16707d(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null || jSONArray.length() < 0) {
            return null;
        }
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i11);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList2.add(m16704b(jSONObjectOptJSONObject));
                    }
                }
                arrayList.add(arrayList2);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public boolean m16708a(String str, MassTransitRouteResult massTransitRouteResult) {
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("status_sdk");
                if (iOptInt != 0) {
                    if (iOptInt == 1) {
                        massTransitRouteResult.error = SearchResult.ERRORNO.MASS_TRANSIT_SERVER_ERROR;
                        return true;
                    }
                    if (iOptInt == 2) {
                        massTransitRouteResult.error = SearchResult.ERRORNO.MASS_TRANSIT_OPTION_ERROR;
                        return true;
                    }
                    if (iOptInt != 1002) {
                        return false;
                    }
                    massTransitRouteResult.error = SearchResult.ERRORNO.MASS_TRANSIT_NO_POI_ERROR;
                    return true;
                }
                int iOptInt2 = jSONObject.optInt("type");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject == null) {
                    return false;
                }
                if (iOptInt2 == 1) {
                    massTransitRouteResult.setOrigin(m16700a(iOptInt2, jSONObjectOptJSONObject.optJSONObject("origin_info")));
                    massTransitRouteResult.setDestination(m16700a(iOptInt2, jSONObjectOptJSONObject.optJSONObject("destination_info")));
                    massTransitRouteResult.setSuggestAddrInfo(m16701a(jSONObjectOptJSONObject));
                    massTransitRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
                } else if (iOptInt2 == 2) {
                    TransitResultNode transitResultNodeM16700a = m16700a(iOptInt2, jSONObjectOptJSONObject.optJSONObject("origin"));
                    massTransitRouteResult.setOrigin(transitResultNodeM16700a);
                    TransitResultNode transitResultNodeM16700a2 = m16700a(iOptInt2, jSONObjectOptJSONObject.optJSONObject(C41761b.f151458f));
                    massTransitRouteResult.setDestination(transitResultNodeM16700a2);
                    massTransitRouteResult.setTotal(jSONObjectOptJSONObject.optInt("total"));
                    massTransitRouteResult.setTaxiInfo(m16703b(jSONObjectOptJSONObject.optString("taxi")));
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("routes");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        return false;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject2 != null) {
                            MassTransitRouteLine massTransitRouteLine = new MassTransitRouteLine();
                            massTransitRouteLine.setDistance(jSONObjectOptJSONObject2.optInt("distance"));
                            massTransitRouteLine.setDuration(jSONObjectOptJSONObject2.optInt("duration"));
                            massTransitRouteLine.setArriveTime(jSONObjectOptJSONObject2.optString("arrive_time"));
                            massTransitRouteLine.setPrice(jSONObjectOptJSONObject2.optDouble("price"));
                            massTransitRouteLine.setPriceInfo(m16702a(jSONObjectOptJSONObject2.optJSONArray("price_detail")));
                            if (transitResultNodeM16700a != null) {
                                RouteNode routeNode = new RouteNode();
                                routeNode.setLocation(transitResultNodeM16700a.getLocation());
                                massTransitRouteLine.setStarting(routeNode);
                            }
                            if (transitResultNodeM16700a2 != null) {
                                RouteNode routeNode2 = new RouteNode();
                                routeNode2.setLocation(transitResultNodeM16700a2.getLocation());
                                massTransitRouteLine.setTerminal(routeNode2);
                            }
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("steps");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                massTransitRouteLine.setNewSteps(m16707d(jSONArrayOptJSONArray2));
                                arrayList.add(massTransitRouteLine);
                            }
                        }
                    }
                    massTransitRouteResult.setRoutelines(arrayList);
                    massTransitRouteResult.error = SearchResult.ERRORNO.NO_ERROR;
                }
                return true;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: a */
    private List<PriceInfo> m16702a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            PriceInfo priceInfo = new PriceInfo();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
            if (jSONObjectOptJSONObject != null) {
                priceInfo.setTicketType(jSONObjectOptJSONObject.optInt("ticket_type"));
                priceInfo.setTicketPrice(jSONObjectOptJSONObject.optDouble("ticket_price"));
            }
            arrayList.add(priceInfo);
        }
        return arrayList;
    }

    /* renamed from: b */
    private List<PoiInfo> m16705b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i11);
            if (jSONObject != null) {
                PoiInfo poiInfo = new PoiInfo();
                poiInfo.address = jSONObject.optString("address");
                poiInfo.uid = jSONObject.optString("uid");
                poiInfo.name = jSONObject.optString("name");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("location");
                if (jSONObjectOptJSONObject != null) {
                    poiInfo.location = new LatLng(jSONObjectOptJSONObject.optDouble("lat"), jSONObjectOptJSONObject.optDouble("lng"));
                    if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                        poiInfo.location = CoordTrans.baiduToGcj(poiInfo.location);
                    }
                }
                arrayList.add(poiInfo);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: a */
    private TransitResultNode m16700a(int i11, JSONObject jSONObject) {
        int iOptInt;
        LatLng latLng = null;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString(ActVideoSetting.WIFI_DISPLAY);
        String strOptString2 = jSONObject.optString("city_name");
        if (i11 == 1) {
            iOptInt = jSONObject.optInt("city_code");
        } else {
            iOptInt = jSONObject.optInt("city_id");
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("location");
        if (jSONObjectOptJSONObject != null) {
            latLng = new LatLng(jSONObjectOptJSONObject.optDouble("lat"), jSONObjectOptJSONObject.optDouble("lng"));
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.baiduToGcj(latLng);
            }
        }
        return new TransitResultNode(iOptInt, strOptString2, latLng, strOptString);
    }

    /* renamed from: b */
    private TaxiInfo m16703b(String str) {
        JSONObject jSONObject;
        if (str == null || str.length() == 0 || "null".equals(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e11) {
            e11.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        TaxiInfo taxiInfo = new TaxiInfo();
        taxiInfo.setDesc(jSONObject.optString("remark"));
        taxiInfo.setDistance(jSONObject.optInt("distance"));
        taxiInfo.setDuration(jSONObject.optInt("duration"));
        taxiInfo.setTotalPrice((float) jSONObject.optDouble("total_price"));
        taxiInfo.setStartPrice((float) jSONObject.optDouble("start_price"));
        taxiInfo.setPerKMPrice((float) jSONObject.optDouble("km_price"));
        return taxiInfo;
    }

    /* renamed from: a */
    private SuggestAddrInfo m16701a(JSONObject jSONObject) {
        SuggestAddrInfo suggestAddrInfo = new SuggestAddrInfo();
        suggestAddrInfo.setSuggestStartNode(m16705b(jSONObject.optJSONArray("origin_list")));
        suggestAddrInfo.setSuggestEndNode(m16705b(jSONObject.optJSONArray("destination_list")));
        return suggestAddrInfo;
    }

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public void mo16020a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetRoutePlanResultListener)) {
            return;
        }
        ((OnGetRoutePlanResultListener) obj).onGetMassTransitRouteResult((MassTransitRouteResult) searchResult);
    }
}
