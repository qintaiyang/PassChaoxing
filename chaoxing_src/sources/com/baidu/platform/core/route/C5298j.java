package com.baidu.platform.core.route;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.core.CityInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.DrivingRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.SuggestAddrInfo;
import com.baidu.mapapi.search.route.TransitRouteResult;
import com.baidu.mapapi.search.route.WalkingRouteResult;
import com.baidu.platform.base.AbstractC5138b;
import com.baidu.platform.base.SearchType;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5298j extends AbstractC5138b {

    /* renamed from: b */
    SuggestAddrInfo f15345b = null;

    /* renamed from: c */
    protected boolean f15346c;

    /* renamed from: b */
    private boolean m16715b(String str) throws NumberFormatException {
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optInt("type") != 23 || jSONObjectOptJSONObject.optInt("error") != 0) {
                    return false;
                }
                SuggestAddrInfo suggestAddrInfoM16710a = m16710a(jSONObject);
                this.f15345b = suggestAddrInfoM16710a;
                return suggestAddrInfoM16710a != null;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public SearchResult mo16018a(String str) {
        SearchType searchTypeM16019a = m16019a();
        if (m16715b(str)) {
            this.f15346c = true;
        } else {
            this.f15346c = false;
        }
        int i11 = a.f15347a[searchTypeM16019a.ordinal()];
        if (i11 == 1) {
            TransitRouteResult transitRouteResult = new TransitRouteResult();
            if (!this.f15346c) {
                ((C5299k) this).m16721b(str, transitRouteResult);
                return transitRouteResult;
            }
            transitRouteResult.setSuggestAddrInfo(this.f15345b);
            transitRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
            return transitRouteResult;
        }
        if (i11 == 2) {
            DrivingRouteResult drivingRouteResult = new DrivingRouteResult();
            if (!this.f15346c) {
                ((C5291c) this).m16695a(str, drivingRouteResult);
                return drivingRouteResult;
            }
            drivingRouteResult.setSuggestAddrInfo(this.f15345b);
            drivingRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
            return drivingRouteResult;
        }
        if (i11 != 3) {
            return null;
        }
        WalkingRouteResult walkingRouteResult = new WalkingRouteResult();
        if (!this.f15346c) {
            ((C5301m) this).m16728b(str, walkingRouteResult);
            return walkingRouteResult;
        }
        walkingRouteResult.setSuggestAddrInfo(this.f15345b);
        walkingRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
        return walkingRouteResult;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.core.route.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f15347a;

        static {
            int[] iArr = new int[SearchType.values().length];
            f15347a = iArr;
            try {
                iArr[SearchType.TRANSIT_ROUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15347a[SearchType.DRIVE_ROUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15347a[SearchType.WALK_ROUTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: b */
    private List<List<CityInfo>> m16714b(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return null;
        }
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            List<CityInfo> listM16711a = m16711a((JSONArray) jSONArrayOptJSONArray.opt(i11));
            if (listM16711a != null) {
                arrayList.add(listM16711a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private SuggestAddrInfo m16710a(JSONObject jSONObject) throws NumberFormatException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("traffic_pois")) == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("option");
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("content");
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject3 != null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("start_city");
            String strOptString = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("cname") : null;
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("end_city");
            String strOptString2 = (jSONArrayOptJSONArray == null || (jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(0)) == null) ? null : jSONObject2.optString("cname");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("city_list");
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("prio_flag");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray3 != null) {
                int length = jSONArrayOptJSONArray2.length();
                boolean[] zArr = new boolean[length];
                boolean[] zArr2 = new boolean[length];
                for (int i11 = 0; i11 < length; i11++) {
                    int i12 = Integer.parseInt(jSONArrayOptJSONArray2.optString(i11));
                    int i13 = Integer.parseInt(jSONArrayOptJSONArray3.optString(i11));
                    boolean z11 = true;
                    zArr[i11] = i12 == 1;
                    if (i13 != 1) {
                        z11 = false;
                    }
                    zArr2[i11] = z11;
                }
                SuggestAddrInfo suggestAddrInfo = new SuggestAddrInfo();
                for (int i14 = 0; i14 < length; i14++) {
                    if (!zArr2[i14]) {
                        if (zArr[i14]) {
                            if (i14 == 0) {
                                suggestAddrInfo.setSuggestStartCity(m16711a(jSONObjectOptJSONObject3.optJSONArray("start")));
                            } else if (i14 == length - 1 && i14 > 0) {
                                suggestAddrInfo.setSuggestEndCity(m16711a(jSONObjectOptJSONObject3.optJSONArray("end")));
                            } else {
                                suggestAddrInfo.setSuggestWpCity(m16714b(jSONObjectOptJSONObject3, "multi_waypoints"));
                            }
                        } else if (i14 == 0) {
                            suggestAddrInfo.setSuggestStartNode(m16712a(jSONObjectOptJSONObject3.optJSONArray("start"), strOptString));
                        } else if (i14 == length - 1 && i14 > 0) {
                            suggestAddrInfo.setSuggestEndNode(m16712a(jSONObjectOptJSONObject3.optJSONArray("end"), strOptString2));
                        } else {
                            suggestAddrInfo.setSuggestWpNode(m16713a(jSONObjectOptJSONObject3, "multi_waypoints"));
                        }
                    }
                }
                return suggestAddrInfo;
            }
        }
        return null;
    }

    /* renamed from: a */
    private List<CityInfo> m16711a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i11);
            if (jSONObject != null) {
                CityInfo cityInfo = new CityInfo();
                cityInfo.num = jSONObject.optInt("num");
                cityInfo.city = jSONObject.optString("name");
                arrayList.add(cityInfo);
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* renamed from: a */
    private List<PoiInfo> m16712a(JSONArray jSONArray, String str) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i11);
            if (jSONObject != null) {
                PoiInfo poiInfo = new PoiInfo();
                poiInfo.address = jSONObject.optString("addr");
                poiInfo.uid = jSONObject.optString("uid");
                poiInfo.name = jSONObject.optString("name");
                poiInfo.location = CoordUtil.decodeLocation(jSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO));
                poiInfo.city = str;
                arrayList.add(poiInfo);
            }
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    /* renamed from: a */
    private List<List<PoiInfo>> m16713a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return null;
        }
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            List<PoiInfo> listM16712a = m16712a(((JSONObject) jSONArrayOptJSONArray.opt(i11)).optJSONArray("way_ponits"), "");
            if (listM16712a != null) {
                arrayList.add(listM16712a);
            }
        }
        return arrayList;
    }

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public void mo16020a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetRoutePlanResultListener)) {
            return;
        }
        OnGetRoutePlanResultListener onGetRoutePlanResultListener = (OnGetRoutePlanResultListener) obj;
        int i11 = a.f15347a[m16019a().ordinal()];
        if (i11 == 1) {
            onGetRoutePlanResultListener.onGetTransitRouteResult((TransitRouteResult) searchResult);
        } else if (i11 == 2) {
            onGetRoutePlanResultListener.onGetDrivingRouteResult((DrivingRouteResult) searchResult);
        } else {
            if (i11 != 3) {
                return;
            }
            onGetRoutePlanResultListener.onGetWalkingRouteResult((WalkingRouteResult) searchResult);
        }
    }
}
