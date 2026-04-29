package com.baidu.mapapi.navi;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.C4959a;
import com.baidu.mapapi.utils.OpenClientUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BaiduMapNavigation {

    /* renamed from: a */
    private static boolean f13374a = true;

    /* renamed from: a */
    private static void m14574a(NaviParaOption naviParaOption, Context context) throws IllegalNaviArgumentException {
        if (naviParaOption == null || context == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: para or context can not be null.");
        }
        LatLng latLng = naviParaOption.f13375a;
        if (latLng == null || naviParaOption.f13378d == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: you must set start and end point.");
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(naviParaOption.f13378d);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://app.navi.baidu.com/mobile/#navi/naving/");
        sb2.append("&sy=0");
        sb2.append("&endp=");
        sb2.append("&start=");
        sb2.append("&startwd=");
        sb2.append("&endwd=");
        sb2.append("&fromprod=map_sdk");
        sb2.append("&app_version=");
        sb2.append(VersionInfo.VERSION_INFO);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", "1");
            String str = naviParaOption.f13376b;
            if (str == null || str.equals("")) {
                jSONObject.put("keyword", "");
            } else {
                jSONObject.put("keyword", naviParaOption.f13376b);
            }
            jSONObject.put("xy", String.valueOf(geoPointLl2mc.getLongitudeE6()) + "," + String.valueOf(geoPointLl2mc.getLatitudeE6()));
            jSONArray.put(jSONObject);
            jSONObject2.put("type", "1");
            String str2 = naviParaOption.f13379e;
            if (str2 == null || str2.equals("")) {
                jSONObject.put("keyword", "");
            } else {
                jSONObject.put("keyword", naviParaOption.f13379e);
            }
            jSONObject2.put("xy", String.valueOf(geoPointLl2mc2.getLongitudeE6()) + "," + String.valueOf(geoPointLl2mc2.getLatitudeE6()));
            jSONArray.put(jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (jSONArray.length() > 0) {
            sb2.append("&positions=");
            sb2.append(jSONArray.toString());
        }
        sb2.append("&ctrl_type=");
        sb2.append("&mrsl=");
        sb2.append("/vt=map&state=entry");
        Uri uri = Uri.parse(sb2.toString());
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setData(uri);
        context.startActivity(intent);
    }

    public static void finish(Context context) {
        if (context != null) {
            C4959a.m14763j(context);
        }
    }

    public static boolean openBaiduMapBikeNavi(NaviParaOption naviParaOption, Context context) {
        if (naviParaOption == null || context == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: para or context can not be null.");
        }
        if (naviParaOption.f13378d == null || naviParaOption.f13375a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: start point or end point can not be null.");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            return false;
        }
        if (baiduMapVersion >= 869) {
            return C4959a.m14736a(naviParaOption, context, 8);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.6.6");
        return false;
    }

    public static boolean openBaiduMapNavi(NaviParaOption naviParaOption, Context context) throws IllegalNaviArgumentException {
        if (naviParaOption == null || context == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: para or context can not be null.");
        }
        if (naviParaOption.f13378d == null || naviParaOption.f13375a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: start point or end point can not be null.");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f13374a) {
                throw new BaiduMapAppNotSupportNaviException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m14574a(naviParaOption, context);
            return true;
        }
        if (baiduMapVersion >= 830) {
            return C4959a.m14736a(naviParaOption, context, 5);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.2");
        if (!f13374a) {
            throw new BaiduMapAppNotSupportNaviException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.2");
        }
        m14574a(naviParaOption, context);
        return true;
    }

    public static boolean openBaiduMapWalkNavi(NaviParaOption naviParaOption, Context context) {
        if (naviParaOption == null || context == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: para or context can not be null.");
        }
        if (naviParaOption.f13378d == null || naviParaOption.f13375a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: start point or end point can not be null.");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            return false;
        }
        if (baiduMapVersion >= 869) {
            return C4959a.m14736a(naviParaOption, context, 7);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.6.6");
        return false;
    }

    public static boolean openBaiduMapWalkNaviAR(NaviParaOption naviParaOption, Context context) {
        if (naviParaOption == null || context == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: para or context can not be null.");
        }
        if (naviParaOption.f13378d == null || naviParaOption.f13375a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: start point or end point can not be null.");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            return false;
        }
        if (baiduMapVersion >= 869) {
            return C4959a.m14736a(naviParaOption, context, 9);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.6.6");
        return false;
    }

    @Deprecated
    public static void openWebBaiduMapNavi(NaviParaOption naviParaOption, Context context) throws IllegalNaviArgumentException {
        String str;
        if (naviParaOption == null || context == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: para or context can not be null.");
        }
        LatLng latLng = naviParaOption.f13375a;
        if (latLng == null || naviParaOption.f13378d == null) {
            String str2 = naviParaOption.f13376b;
            if (str2 == null || str2.equals("") || (str = naviParaOption.f13379e) == null || str.equals("")) {
                throw new IllegalNaviArgumentException("BDMapSDKException: you must set start and end point or set the start and end name.");
            }
            Uri uri = Uri.parse("https://daohang.map.baidu.com/mobile/#search/search/qt=nav&sn=2$$$$$$" + naviParaOption.f13376b + "$$$$$$&en=2$$$$$$" + naviParaOption.f13379e + "$$$$$$&fromprod=" + m14573a(context));
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            context.startActivity(intent);
            return;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(naviParaOption.f13378d);
        Uri uri2 = Uri.parse("https://daohang.map.baidu.com/mobile/#navi/naving/start=" + geoPointLl2mc.getLongitudeE6() + "," + geoPointLl2mc.getLatitudeE6() + "&endp=" + geoPointLl2mc2.getLongitudeE6() + "," + geoPointLl2mc2.getLatitudeE6() + "&fromprod=" + m14573a(context) + "/vt=map&state=entry");
        Intent intent2 = new Intent();
        intent2.setAction("android.intent.action.VIEW");
        intent2.setFlags(268435456);
        intent2.setData(uri2);
        context.startActivity(intent2);
    }

    public static void setSupportWebNavi(boolean z11) {
        f13374a = z11;
    }

    /* renamed from: a */
    private static String m14573a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = context.getApplicationContext().getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return (String) packageManager.getApplicationLabel(applicationInfo);
    }
}
