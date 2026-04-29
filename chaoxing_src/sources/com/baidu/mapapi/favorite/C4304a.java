package com.baidu.mapapi.favorite;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.favrite.FavSyncPoi;
import com.baidu.platform.comapi.basestruct.Point;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapapi.favorite.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4304a {
    /* renamed from: a */
    public static FavSyncPoi m10938a(FavoritePoiInfo favoritePoiInfo) {
        String str;
        if (favoritePoiInfo == null || favoritePoiInfo.f10619c == null || (str = favoritePoiInfo.f10618b) == null || str.equals("")) {
            return null;
        }
        FavSyncPoi favSyncPoi = new FavSyncPoi();
        favSyncPoi.f12239b = favoritePoiInfo.f10618b;
        LatLng latLng = favoritePoiInfo.f10619c;
        favSyncPoi.f12240c = new Point((int) (latLng.longitude * 1000000.0d), (int) (latLng.latitude * 1000000.0d));
        favSyncPoi.f12241d = favoritePoiInfo.f10620d;
        favSyncPoi.f12242e = favoritePoiInfo.f10621e;
        favSyncPoi.f12243f = favoritePoiInfo.f10622f;
        favSyncPoi.f12246i = false;
        return favSyncPoi;
    }

    /* renamed from: a */
    public static FavoritePoiInfo m10936a(FavSyncPoi favSyncPoi) {
        if (favSyncPoi == null || favSyncPoi.f12240c == null || favSyncPoi.f12239b.equals("")) {
            return null;
        }
        FavoritePoiInfo favoritePoiInfo = new FavoritePoiInfo();
        favoritePoiInfo.f10617a = favSyncPoi.f12238a;
        favoritePoiInfo.f10618b = favSyncPoi.f12239b;
        Point point = favSyncPoi.f12240c;
        favoritePoiInfo.f10619c = new LatLng(point.f12878y / 1000000.0d, point.f12877x / 1000000.0d);
        favoritePoiInfo.f10621e = favSyncPoi.f12242e;
        favoritePoiInfo.f10622f = favSyncPoi.f12243f;
        favoritePoiInfo.f10620d = favSyncPoi.f12241d;
        favoritePoiInfo.f10623g = Long.parseLong(favSyncPoi.f12245h);
        return favoritePoiInfo;
    }

    /* renamed from: a */
    public static FavoritePoiInfo m10937a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        FavoritePoiInfo favoritePoiInfo = new FavoritePoiInfo();
        if (jSONObject.optJSONObject("pt") != null) {
            favoritePoiInfo.f10619c = new LatLng(r1.optInt("y") / 1000000.0d, r1.optInt("x") / 1000000.0d);
        }
        favoritePoiInfo.f10618b = jSONObject.optString("uspoiname");
        favoritePoiInfo.f10623g = Long.parseLong(jSONObject.optString("addtimesec"));
        favoritePoiInfo.f10620d = jSONObject.optString("addr");
        favoritePoiInfo.f10622f = jSONObject.optString("uspoiuid");
        favoritePoiInfo.f10621e = jSONObject.optString("ncityid");
        favoritePoiInfo.f10617a = jSONObject.optString("key");
        return favoritePoiInfo;
    }
}
