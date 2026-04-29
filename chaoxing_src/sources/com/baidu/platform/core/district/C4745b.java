package com.baidu.platform.core.district;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.district.DistrictResult;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.platform.base.AbstractC4612b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6276i;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.district.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4745b extends AbstractC4612b {

    /* renamed from: b */
    boolean f13602b = false;

    /* renamed from: c */
    String f13603c = null;

    /* renamed from: b */
    private boolean m13359b(String str, DistrictResult districtResult) {
        List<List<LatLng>> listDecodeLocationList2D;
        if (str != null && !str.equals("") && districtResult != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C6276i.f19320c);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR) != 0) {
                    return false;
                }
                ArrayList arrayList = new ArrayList();
                if (this.f13603c != null) {
                    try {
                        listDecodeLocationList2D = CoordUtil.decodeLocationList2D(jSONObjectOptJSONObject2.optString(MapBundleKey.MapObjKey.OBJ_GEO));
                    } catch (Exception e10) {
                        e10.printStackTrace();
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
                districtResult.setCityName(this.f13603c);
                districtResult.error = SearchResult.ERRORNO.NO_ERROR;
                this.f13603c = null;
                return true;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public SearchResult mo12737a(String str) {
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
            if (!m12741a(str, districtResult, false)) {
                if (this.f13602b) {
                    m13359b(str, districtResult);
                } else if (!m13358a(str, districtResult)) {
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
    public void m13360a(boolean z9) {
        this.f13602b = z9;
    }

    /* renamed from: a */
    private boolean m13358a(String str, DistrictResult districtResult) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        int length;
        if (str != null && !"".equals(str) && districtResult != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C6276i.f19320c);
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("city_result");
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject3 != null) {
                    if (jSONObjectOptJSONObject2.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR) != 0 || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("content")) == null) {
                        return false;
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("sgeo");
                    if (jSONObjectOptJSONObject4 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("geo_elements")) != null && jSONArrayOptJSONArray.length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray.optJSONObject(i9);
                            if (jSONObjectOptJSONObject5 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject5.optJSONArray("point")) != null && (length = jSONArrayOptJSONArray2.length()) > 0) {
                                ArrayList arrayList2 = new ArrayList();
                                int i10 = 0;
                                int i11 = 0;
                                for (int i12 = 0; i12 < length; i12++) {
                                    int iOptInt = jSONArrayOptJSONArray2.optInt(i12);
                                    if (i12 % 2 == 0) {
                                        i11 += iOptInt;
                                    } else {
                                        i10 += iOptInt;
                                        arrayList2.add(CoordUtil.mc2ll(new GeoPoint(i10, i11)));
                                    }
                                }
                                arrayList.add(arrayList2);
                            }
                        }
                        if (arrayList.size() > 0) {
                            districtResult.setPolylines(arrayList);
                            districtResult.setCenterPt(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO)));
                            districtResult.setCityCode(jSONObjectOptJSONObject.optInt(TombstoneParser.f24050v));
                            districtResult.setCityName(jSONObjectOptJSONObject.optString("cname"));
                            districtResult.error = SearchResult.ERRORNO.NO_ERROR;
                            return true;
                        }
                    }
                    districtResult.setCityName(jSONObjectOptJSONObject.optString("uid"));
                    this.f13603c = jSONObjectOptJSONObject.optString("cname");
                    districtResult.setCenterPt(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO)));
                    districtResult.setCityCode(jSONObjectOptJSONObject.optInt(TombstoneParser.f24050v));
                }
                return false;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC4612b
    /* renamed from: a */
    public void mo12739a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetDistricSearchResultListener)) {
            return;
        }
        ((OnGetDistricSearchResultListener) obj).onGetDistrictResult((DistrictResult) searchResult);
    }
}
