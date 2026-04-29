package com.baidu.mapapi.favorite;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.favrite.FavSyncPoi;
import com.baidu.platform.comapi.basestruct.Point;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapapi.favorite.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4830a {
    /* renamed from: a */
    public static FavSyncPoi m14219a(FavoritePoiInfo favoritePoiInfo) {
        String str;
        if (favoritePoiInfo == null || favoritePoiInfo.f12346c == null || (str = favoritePoiInfo.f12345b) == null || str.equals("")) {
            return null;
        }
        FavSyncPoi favSyncPoi = new FavSyncPoi();
        favSyncPoi.f13966b = favoritePoiInfo.f12345b;
        LatLng latLng = favoritePoiInfo.f12346c;
        favSyncPoi.f13967c = new Point((int) (latLng.longitude * 1000000.0d), (int) (latLng.latitude * 1000000.0d));
        favSyncPoi.f13968d = favoritePoiInfo.f12347d;
        favSyncPoi.f13969e = favoritePoiInfo.f12348e;
        favSyncPoi.f13970f = favoritePoiInfo.f12349f;
        favSyncPoi.f13973i = false;
        return favSyncPoi;
    }

    /* renamed from: a */
    public static FavoritePoiInfo m14217a(FavSyncPoi favSyncPoi) {
        if (favSyncPoi == null || favSyncPoi.f13967c == null || favSyncPoi.f13966b.equals("")) {
            return null;
        }
        FavoritePoiInfo favoritePoiInfo = new FavoritePoiInfo();
        favoritePoiInfo.f12344a = favSyncPoi.f13965a;
        favoritePoiInfo.f12345b = favSyncPoi.f13966b;
        Point point = favSyncPoi.f13967c;
        favoritePoiInfo.f12346c = new LatLng(point.f14605y / 1000000.0d, point.f14604x / 1000000.0d);
        favoritePoiInfo.f12348e = favSyncPoi.f13969e;
        favoritePoiInfo.f12349f = favSyncPoi.f13970f;
        favoritePoiInfo.f12347d = favSyncPoi.f13968d;
        favoritePoiInfo.f12350g = Long.parseLong(favSyncPoi.f13972h);
        return favoritePoiInfo;
    }

    /* renamed from: a */
    public static FavoritePoiInfo m14218a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        FavoritePoiInfo favoritePoiInfo = new FavoritePoiInfo();
        if (jSONObject.optJSONObject(AdvertisementOption.PRIORITY_VALID_TIME) != null) {
            favoritePoiInfo.f12346c = new LatLng(r1.optInt("y") / 1000000.0d, r1.optInt("x") / 1000000.0d);
        }
        favoritePoiInfo.f12345b = jSONObject.optString("uspoiname");
        favoritePoiInfo.f12350g = Long.parseLong(jSONObject.optString("addtimesec"));
        favoritePoiInfo.f12347d = jSONObject.optString("addr");
        favoritePoiInfo.f12349f = jSONObject.optString("uspoiuid");
        favoritePoiInfo.f12348e = jSONObject.optString("ncityid");
        favoritePoiInfo.f12344a = jSONObject.optString("key");
        return favoritePoiInfo;
    }
}
