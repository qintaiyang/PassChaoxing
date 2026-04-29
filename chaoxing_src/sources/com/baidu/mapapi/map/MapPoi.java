package com.baidu.mapapi.map;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MapPoi {

    /* renamed from: a */
    String f12762a;

    /* renamed from: b */
    LatLng f12763b;

    /* renamed from: c */
    String f12764c;

    /* renamed from: a */
    public void m14400a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
        this.f12762a = strOptString;
        if (strOptString != null && !strOptString.equals("")) {
            this.f12762a = this.f12762a.replaceAll("\\\\", "").replaceAll("/?[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
        }
        this.f12763b = CoordUtil.decodeNodeLocation(jSONObject.optString(MapBundleKey.MapObjKey.OBJ_GEO));
        this.f12764c = jSONObject.optString("ud");
    }

    public String getName() {
        return this.f12762a;
    }

    public LatLng getPosition() {
        return this.f12763b;
    }

    public String getUid() {
        return this.f12764c;
    }
}
