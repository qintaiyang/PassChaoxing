package com.baidu.platform.core.district;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.district.DistrictResult;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.platform.base.AbstractC5138b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.district.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5271b extends AbstractC5138b {

    /* renamed from: b */
    boolean f15329b = false;

    /* renamed from: c */
    String f15330c = null;

    /* renamed from: b */
    private boolean m16640b(String str, DistrictResult districtResult) {
        List<List<LatLng>> listDecodeLocationList2D;
        if (str != null && !str.equals("") && districtResult != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject.optInt("error") != 0) {
                    return false;
                }
                ArrayList arrayList = new ArrayList();
                if (this.f15330c != null) {
                    try {
                        listDecodeLocationList2D = CoordUtil.decodeLocationList2D(jSONObjectOptJSONObject2.optString(MapBundleKey.MapObjKey.OBJ_GEO));
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    listDecodeLocationList2D = null;
                }
                if (listDecodeLocationList2D != null) {
                    for (List<LatLng> list : listDecodeLocationList2D) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<LatLng> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(it.next());
                        }
                        arrayList.add(arrayList2);
                    }
                }
                if (arrayList.size() > 0) {
                    districtResult.setPolylines(arrayList);
                }
                districtResult.setCityName(this.f15330c);
                districtResult.error = SearchResult.ERRORNO.NO_ERROR;
                this.f15330c = null;
                return true;
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public SearchResult mo16018a(String str) {
        DistrictResult districtResult = new DistrictResult();
        if (str == null || str.equals("")) {
            districtResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return districtResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("SDK_InnerError")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                    districtResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                    return districtResult;
                }
                if (jSONObjectOptJSONObject.has("httpStateError")) {
                    String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                    if (strOptString.equals("NETWORK_ERROR")) {
                        districtResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                        return districtResult;
                    }
                    if (strOptString.equals("REQUEST_ERROR")) {
                        districtResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                        return districtResult;
                    }
                    districtResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                    return districtResult;
                }
            }
            if (!m16022a(str, districtResult, false)) {
                if (this.f15329b) {
                    m16640b(str, districtResult);
                } else if (!m16639a(str, districtResult)) {
                    districtResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                    return districtResult;
                }
            }
            return districtResult;
        } catch (Exception unused) {
            districtResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
            return districtResult;
        }
    }

    /* renamed from: a */
    public void m16641a(boolean z11) {
        this.f15329b = z11;
    }

    /* renamed from: a */
    private boolean m16639a(String str, DistrictResult districtResult) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        int length;
        if (str != null && !"".equals(str) && districtResult != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("result");
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("city_result");
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject3 != null) {
                    if (jSONObjectOptJSONObject2.optInt("error") != 0 || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("content")) == null) {
                        return false;
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("sgeo");
                    if (jSONObjectOptJSONObject4 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("geo_elements")) != null && jSONArrayOptJSONArray.length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray.optJSONObject(i11);
                            if (jSONObjectOptJSONObject5 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject5.optJSONArray("point")) != null && (length = jSONArrayOptJSONArray2.length()) > 0) {
                                ArrayList arrayList2 = new ArrayList();
                                int i12 = 0;
                                int i13 = 0;
                                for (int i14 = 0; i14 < length; i14++) {
                                    int iOptInt = jSONArrayOptJSONArray2.optInt(i14);
                                    if (i14 % 2 == 0) {
                                        i13 += iOptInt;
                                    } else {
                                        i12 += iOptInt;
                                        arrayList2.add(CoordUtil.mc2ll(new GeoPoint(i12, i13)));
                                    }
                                }
                                arrayList.add(arrayList2);
                            }
                        }
                        if (arrayList.size() > 0) {
                            districtResult.setPolylines(arrayList);
                            districtResult.setCenterPt(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO)));
                            districtResult.setCityCode(jSONObjectOptJSONObject.optInt("code"));
                            districtResult.setCityName(jSONObjectOptJSONObject.optString("cname"));
                            districtResult.error = SearchResult.ERRORNO.NO_ERROR;
                            return true;
                        }
                    }
                    districtResult.setCityName(jSONObjectOptJSONObject.optString("uid"));
                    this.f15330c = jSONObjectOptJSONObject.optString("cname");
                    districtResult.setCenterPt(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO)));
                    districtResult.setCityCode(jSONObjectOptJSONObject.optInt("code"));
                }
                return false;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC5138b
    /* renamed from: a */
    public void mo16020a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetDistricSearchResultListener)) {
            return;
        }
        ((OnGetDistricSearchResultListener) obj).onGetDistrictResult((DistrictResult) searchResult);
    }
}
