package com.baidu.mapapi.favorite;

import android.util.Log;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapsdkplatform.comapi.favrite.C4983a;
import com.baidu.mapsdkplatform.comapi.favrite.FavSyncPoi;
import com.baidu.mapsdkplatform.comapi.map.C4988e;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FavoriteManager {

    /* renamed from: a */
    private static FavoriteManager f12342a;

    /* renamed from: b */
    private static C4983a f12343b;

    public static FavoriteManager getInstance() {
        if (f12342a == null) {
            f12342a = new FavoriteManager();
        }
        return f12342a;
    }

    public int add(FavoritePoiInfo favoritePoiInfo) {
        if (f12343b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return 0;
        }
        if (favoritePoiInfo == null || favoritePoiInfo.f12346c == null) {
            Log.e("baidumapsdk", "object or pt can not be null!");
            return 0;
        }
        String str = favoritePoiInfo.f12345b;
        if (str == null || str.equals("")) {
            Log.e("baidumapsdk", "poiName can not be null or empty!");
            return -1;
        }
        FavSyncPoi favSyncPoiM14219a = C4830a.m14219a(favoritePoiInfo);
        int iM14881a = f12343b.m14881a(favSyncPoiM14219a.f13966b, favSyncPoiM14219a);
        if (iM14881a == 1) {
            favoritePoiInfo.f12344a = favSyncPoiM14219a.f13965a;
            favoritePoiInfo.f12350g = Long.parseLong(favSyncPoiM14219a.f13972h);
        }
        return iM14881a;
    }

    public boolean clearAllFavPois() {
        C4983a c4983a = f12343b;
        if (c4983a != null) {
            return c4983a.m14882a();
        }
        Log.e("baidumapsdk", "you may have not call init method!");
        return false;
    }

    public boolean deleteFavPoi(String str) {
        if (f12343b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return false;
        }
        if (str == null || str.equals("")) {
            return false;
        }
        return f12343b.m14883a(str);
    }

    public void destroy() {
        C4983a c4983a = f12343b;
        if (c4983a != null) {
            c4983a.m14885b();
            f12343b = null;
            BMapManager.destroy();
            C4988e.m15067a();
        }
    }

    public List<FavoritePoiInfo> getAllFavPois() {
        JSONArray jSONArrayOptJSONArray;
        C4983a c4983a = f12343b;
        if (c4983a == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return null;
        }
        String strM14887c = c4983a.m14887c();
        if (strM14887c != null && !strM14887c.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(strM14887c);
                if (jSONObject.optInt("favpoinum") != 0 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("favcontents")) != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                        if (jSONObject2 != null) {
                            arrayList.add(C4830a.m14218a(jSONObject2));
                        }
                    }
                    return arrayList;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    public FavoritePoiInfo getFavPoi(String str) {
        FavSyncPoi favSyncPoiM14884b;
        if (f12343b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return null;
        }
        if (str == null || str.equals("") || (favSyncPoiM14884b = f12343b.m14884b(str)) == null) {
            return null;
        }
        return C4830a.m14217a(favSyncPoiM14884b);
    }

    public void init() {
        if (f12343b == null) {
            C4988e.m15069c();
            BMapManager.init();
            f12343b = C4983a.m14876f();
        }
    }

    public boolean updateFavPoi(String str, FavoritePoiInfo favoritePoiInfo) {
        if (f12343b == null) {
            Log.e("baidumapsdk", "you may have not call init method!");
            return false;
        }
        if (str != null && !str.equals("") && favoritePoiInfo != null) {
            if (favoritePoiInfo.f12346c == null) {
                Log.e("baidumapsdk", "object or pt can not be null!");
                return false;
            }
            String str2 = favoritePoiInfo.f12345b;
            if (str2 != null && !str2.equals("")) {
                favoritePoiInfo.f12344a = str;
                return f12343b.m14886b(str, C4830a.m14219a(favoritePoiInfo));
            }
            Log.e("baidumapsdk", "poiName can not be null or empty!");
        }
        return false;
    }

    private FavoriteManager() {
    }
}
