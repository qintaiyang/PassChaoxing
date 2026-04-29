package com.baidu.platform.core.route;

import com.arthenica.ffmpegkit.C4023g;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.core.CityInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.DrivingRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.SuggestAddrInfo;
import com.baidu.mapapi.search.route.TransitRouteResult;
import com.baidu.mapapi.search.route.WalkingRouteResult;
import com.baidu.platform.base.AbstractC4612b;
import com.baidu.platform.base.SearchType;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4772j extends AbstractC4612b {

    /* renamed from: b */
    SuggestAddrInfo f13618b = null;

    /* renamed from: c */
    protected boolean f13619c;

    /* renamed from: b */
    private boolean m13434b(String str) throws NumberFormatException {
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C6276i.f19320c);
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optInt("type") != 23 || jSONObjectOptJSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR) != 0) {
                    return false;
                }
                SuggestAddrInfo suggestAddrInfoM13429a = m13429a(jSONObject);
                this.f13618b = suggestAddrInfoM13429a;
                return suggestAddrInfoM13429a != null;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public SearchResult mo12737a(String str) {
        SearchType searchTypeM12738a = m12738a();
        if (m13434b(str)) {
            this.f13619c = true;
        } else {
            this.f13619c = false;
        }
        int i9 = a.f13620a[searchTypeM12738a.ordinal()];
        if (i9 == 1) {
            TransitRouteResult transitRouteResult = new TransitRouteResult();
            if (!this.f13619c) {
                ((C4773k) this).m13440b(str, transitRouteResult);
                return transitRouteResult;
            }
            transitRouteResult.setSuggestAddrInfo(this.f13618b);
            transitRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
            return transitRouteResult;
        }
        if (i9 == 2) {
            DrivingRouteResult drivingRouteResult = new DrivingRouteResult();
            if (!this.f13619c) {
                ((C4765c) this).m13414a(str, drivingRouteResult);
                return drivingRouteResult;
            }
            drivingRouteResult.setSuggestAddrInfo(this.f13618b);
            drivingRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
            return drivingRouteResult;
        }
        if (i9 != 3) {
            return null;
        }
        WalkingRouteResult walkingRouteResult = new WalkingRouteResult();
        if (!this.f13619c) {
            ((C4775m) this).m13447b(str, walkingRouteResult);
            return walkingRouteResult;
        }
        walkingRouteResult.setSuggestAddrInfo(this.f13618b);
        walkingRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
        return walkingRouteResult;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.core.route.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13620a;

        static {
            int[] iArr = new int[SearchType.values().length];
            f13620a = iArr;
            try {
                iArr[SearchType.TRANSIT_ROUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13620a[SearchType.DRIVE_ROUTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13620a[SearchType.WALK_ROUTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: b */
    private List<List<CityInfo>> m13433b(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return null;
        }
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            List<CityInfo> listM13430a = m13430a((JSONArray) jSONArrayOptJSONArray.opt(i9));
            if (listM13430a != null) {
                arrayList.add(listM13430a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private SuggestAddrInfo m13429a(JSONObject jSONObject) throws NumberFormatException {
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
                for (int i9 = 0; i9 < length; i9++) {
                    int i10 = Integer.parseInt(jSONArrayOptJSONArray2.optString(i9));
                    int i11 = Integer.parseInt(jSONArrayOptJSONArray3.optString(i9));
                    boolean z9 = true;
                    zArr[i9] = i10 == 1;
                    if (i11 != 1) {
                        z9 = false;
                    }
                    zArr2[i9] = z9;
                }
                SuggestAddrInfo suggestAddrInfo = new SuggestAddrInfo();
                for (int i12 = 0; i12 < length; i12++) {
                    if (!zArr2[i12]) {
                        if (zArr[i12]) {
                            if (i12 == 0) {
                                suggestAddrInfo.setSuggestStartCity(m13430a(jSONObjectOptJSONObject3.optJSONArray(C4023g.f8162d)));
                            } else if (i12 == length - 1 && i12 > 0) {
                                suggestAddrInfo.setSuggestEndCity(m13430a(jSONObjectOptJSONObject3.optJSONArray(C4023g.f8164f)));
                            } else {
                                suggestAddrInfo.setSuggestWpCity(m13433b(jSONObjectOptJSONObject3, "multi_waypoints"));
                            }
                        } else if (i12 == 0) {
                            suggestAddrInfo.setSuggestStartNode(m13431a(jSONObjectOptJSONObject3.optJSONArray(C4023g.f8162d), strOptString));
                        } else if (i12 == length - 1 && i12 > 0) {
                            suggestAddrInfo.setSuggestEndNode(m13431a(jSONObjectOptJSONObject3.optJSONArray(C4023g.f8164f), strOptString2));
                        } else {
                            suggestAddrInfo.setSuggestWpNode(m13432a(jSONObjectOptJSONObject3, "multi_waypoints"));
                        }
                    }
                }
                return suggestAddrInfo;
            }
        }
        return null;
    }

    /* renamed from: a */
    private List<CityInfo> m13430a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i9);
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
    private List<PoiInfo> m13431a(JSONArray jSONArray, String str) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i9);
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
    private List<List<PoiInfo>> m13432a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return null;
        }
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            List<PoiInfo> listM13431a = m13431a(((JSONObject) jSONArrayOptJSONArray.opt(i9)).optJSONArray("way_ponits"), "");
            if (listM13431a != null) {
                arrayList.add(listM13431a);
            }
        }
        return arrayList;
    }

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public void mo12739a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetRoutePlanResultListener)) {
            return;
        }
        OnGetRoutePlanResultListener onGetRoutePlanResultListener = (OnGetRoutePlanResultListener) obj;
        int i9 = a.f13620a[m12738a().ordinal()];
        if (i9 == 1) {
            onGetRoutePlanResultListener.onGetTransitRouteResult((TransitRouteResult) searchResult);
        } else if (i9 == 2) {
            onGetRoutePlanResultListener.onGetDrivingRouteResult((DrivingRouteResult) searchResult);
        } else {
            if (i9 != 3) {
                return;
            }
            onGetRoutePlanResultListener.onGetWalkingRouteResult((WalkingRouteResult) searchResult);
        }
    }
}
