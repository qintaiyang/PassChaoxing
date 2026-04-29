package com.baidu.mapapi.utils.route;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.navi.IllegalNaviArgumentException;
import com.baidu.mapapi.utils.C4959a;
import com.baidu.mapapi.utils.OpenClientUtil;
import com.baidu.mapapi.utils.poi.IllegalPoiSearchArgumentException;
import com.baidu.mapapi.utils.route.RouteParaOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BaiduMapRoutePlan {

    /* renamed from: a */
    private static boolean f13819a = true;

    /* renamed from: a */
    private static void m14775a(RouteParaOption routeParaOption, Context context, int i11) {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://api.map.baidu.com/direction?");
        sb2.append("origin=");
        LatLng latLngGcjToBaidu = routeParaOption.f13820a;
        CoordType coordType = SDKInitializer.getCoordType();
        CoordType coordType2 = CoordType.GCJ02;
        if (coordType == coordType2 && latLngGcjToBaidu != null) {
            latLngGcjToBaidu = CoordTrans.gcjToBaidu(latLngGcjToBaidu);
        }
        if (routeParaOption.f13820a != null && (str2 = routeParaOption.f13822c) != null && !str2.equals("") && latLngGcjToBaidu != null) {
            sb2.append("latlng:");
            sb2.append(latLngGcjToBaidu.latitude);
            sb2.append(",");
            sb2.append(latLngGcjToBaidu.longitude);
            sb2.append("|");
            sb2.append("name:");
            sb2.append(routeParaOption.f13822c);
        } else if (routeParaOption.f13820a == null || latLngGcjToBaidu == null) {
            sb2.append(routeParaOption.f13822c);
        } else {
            sb2.append(latLngGcjToBaidu.latitude);
            sb2.append(",");
            sb2.append(latLngGcjToBaidu.longitude);
        }
        if (!TextUtils.isEmpty(routeParaOption.getStartPoiId())) {
            sb2.append("&origin_uid=");
            sb2.append(routeParaOption.getStartPoiId());
        }
        LatLng latLngGcjToBaidu2 = routeParaOption.f13821b;
        if (SDKInitializer.getCoordType() == coordType2 && latLngGcjToBaidu2 != null) {
            latLngGcjToBaidu2 = CoordTrans.gcjToBaidu(latLngGcjToBaidu2);
        }
        sb2.append("&destination=");
        if (routeParaOption.f13821b != null && (str = routeParaOption.f13823d) != null && !str.equals("") && latLngGcjToBaidu2 != null) {
            sb2.append("latlng:");
            sb2.append(latLngGcjToBaidu2.latitude);
            sb2.append(",");
            sb2.append(latLngGcjToBaidu2.longitude);
            sb2.append("|");
            sb2.append("name:");
            sb2.append(routeParaOption.f13823d);
        } else if (routeParaOption.f13821b == null || latLngGcjToBaidu2 == null) {
            sb2.append(routeParaOption.f13823d);
        } else {
            sb2.append(latLngGcjToBaidu2.latitude);
            sb2.append(",");
            sb2.append(latLngGcjToBaidu2.longitude);
        }
        if (!TextUtils.isEmpty(routeParaOption.getEndPoiId())) {
            sb2.append("&destination_uid=");
            sb2.append(routeParaOption.getEndPoiId());
        }
        String str3 = i11 != 0 ? i11 != 1 ? i11 != 2 ? "" : "walking" : "transit" : "driving";
        sb2.append("&mode=");
        sb2.append(str3);
        sb2.append("&region=");
        if (routeParaOption.getCityName() == null || routeParaOption.getCityName().equals("")) {
            sb2.append("全国");
        } else {
            sb2.append(routeParaOption.getCityName());
        }
        sb2.append("&output=html");
        sb2.append("&src=");
        sb2.append(context.getPackageName());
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

    public static boolean openBaiduMapDrivingRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f13822c;
        if (str == null && routeParaOption.f13820a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f13823d == null && routeParaOption.f13821b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f13820a == null) || (TextUtils.isEmpty(routeParaOption.f13823d) && routeParaOption.f13821b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f13827h == null) {
            routeParaOption.f13827h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f13819a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m14775a(routeParaOption, context, 0);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C4959a.m14738a(routeParaOption, context, 0);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f13819a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m14775a(routeParaOption, context, 0);
        return true;
    }

    public static boolean openBaiduMapNewEnergyRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f13822c;
        if (str == null && routeParaOption.f13820a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f13823d == null && routeParaOption.f13821b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f13820a == null) || (TextUtils.isEmpty(routeParaOption.f13823d) && routeParaOption.f13821b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f13827h == null) {
            routeParaOption.f13827h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f13819a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m14775a(routeParaOption, context, 101);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C4959a.m14738a(routeParaOption, context, 101);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f13819a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m14775a(routeParaOption, context, 101);
        return true;
    }

    public static boolean openBaiduMapTransitRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f13822c;
        if (str == null && routeParaOption.f13820a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f13823d == null && routeParaOption.f13821b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f13820a == null) || (TextUtils.isEmpty(routeParaOption.f13823d) && routeParaOption.f13821b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f13827h == null) {
            routeParaOption.f13827h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f13819a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m14775a(routeParaOption, context, 1);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C4959a.m14738a(routeParaOption, context, 1);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f13819a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m14775a(routeParaOption, context, 1);
        return true;
    }

    public static boolean openBaiduMapTruckRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f13822c;
        if (str == null && routeParaOption.f13820a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f13823d == null && routeParaOption.f13821b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f13820a == null) || (TextUtils.isEmpty(routeParaOption.f13823d) && routeParaOption.f13821b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f13827h == null) {
            routeParaOption.f13827h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f13819a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m14775a(routeParaOption, context, 7);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C4959a.m14738a(routeParaOption, context, 102);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f13819a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m14775a(routeParaOption, context, 7);
        return true;
    }

    public static boolean openBaiduMapWalkingRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f13822c;
        if (str == null && routeParaOption.f13820a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f13823d == null && routeParaOption.f13821b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f13820a == null) || (TextUtils.isEmpty(routeParaOption.f13823d) && routeParaOption.f13821b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f13827h == null) {
            routeParaOption.f13827h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f13819a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m14775a(routeParaOption, context, 2);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C4959a.m14738a(routeParaOption, context, 2);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f13819a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m14775a(routeParaOption, context, 2);
        return true;
    }

    public static void setSupportWebRoute(boolean z11) {
        f13819a = z11;
    }
}
