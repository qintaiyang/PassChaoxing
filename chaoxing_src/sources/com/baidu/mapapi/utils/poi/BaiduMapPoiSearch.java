package com.baidu.mapapi.utils.poi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.C4959a;
import com.baidu.mapapi.utils.OpenClientUtil;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.pano.C5227a;
import com.baidu.platform.comapi.pano.C5228b;
import com.baidu.platform.comapi.pano.PanoStateError;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BaiduMapPoiSearch {

    /* renamed from: a */
    private static boolean f13810a = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.utils.poi.BaiduMapPoiSearch$a */
    public static class C4960a implements C5227a.b<C5228b> {

        /* renamed from: a */
        final /* synthetic */ Context f13811a;

        public C4960a(Context context) {
            this.f13811a = context;
        }

        @Override // com.baidu.platform.comapi.pano.C5227a.b
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo14774a(C5228b c5228b) {
            if (c5228b == null) {
                Log.d("baidumapsdk", "pano info is null");
                return;
            }
            int i11 = C4961b.f13812a[c5228b.m16523a().ordinal()];
            if (i11 == 1) {
                Log.d("baidumapsdk", "pano uid is error, please check param poi uid");
                return;
            }
            if (i11 == 2) {
                Log.d("baidumapsdk", "pano id not found for this poi point");
                return;
            }
            if (i11 == 3) {
                Log.d("baidumapsdk", "please check ak for permission");
                return;
            }
            if (i11 != 4) {
                return;
            }
            if (c5228b.m16526b() != 1) {
                Log.d("baidumapsdk", "this point do not support for pano show");
                return;
            }
            try {
                BaiduMapPoiSearch.m14772b(c5228b.m16527c(), this.f13811a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.baidu.platform.comapi.pano.C5227a.b
        /* renamed from: a */
        public void mo14773a(HttpClient.HttpStateError httpStateError) {
            int i11 = C4961b.f13813b[httpStateError.ordinal()];
            if (i11 == 1) {
                Log.d("baidumapsdk", "current network is not available");
            } else {
                if (i11 != 2) {
                    return;
                }
                Log.d("baidumapsdk", "network inner error, please check network");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m14772b(String str, Context context) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: pano id can not be null.");
        }
        if (context == null) {
            throw new RuntimeException("BDMapSDKException: context cannot be null.");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("baidumap://map/streetscape?");
        sb2.append("panoid=");
        sb2.append(str);
        sb2.append("&pid=");
        sb2.append(str);
        sb2.append("&panotype=");
        sb2.append("street");
        sb2.append("&src=");
        sb2.append("sdk_[" + context.getPackageName() + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            throw new RuntimeException("BDMapSDKException: BaiduMap app is not installed.");
        }
        context.startActivity(intent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.utils.poi.BaiduMapPoiSearch$b */
    public static /* synthetic */ class C4961b {

        /* renamed from: a */
        static final /* synthetic */ int[] f13812a;

        /* renamed from: b */
        static final /* synthetic */ int[] f13813b;

        static {
            int[] iArr = new int[HttpClient.HttpStateError.values().length];
            f13813b = iArr;
            try {
                iArr[HttpClient.HttpStateError.NETWORK_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13813b[HttpClient.HttpStateError.INNER_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PanoStateError.values().length];
            f13812a = iArr2;
            try {
                iArr2[PanoStateError.PANO_UID_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13812a[PanoStateError.PANO_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13812a[PanoStateError.PANO_NO_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13812a[PanoStateError.PANO_NO_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: a */
    private static void m14769a(PoiParaOption poiParaOption, Context context) {
        Uri uri = Uri.parse("https://api.map.baidu.com/place/detail?uid=" + poiParaOption.f13815a + "&output=html&src=" + context.getPackageName());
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

    public static void openBaiduMapPanoShow(String str, Context context) {
        new C5227a().m16522a(str, new C4960a(context));
    }

    public static boolean openBaiduMapPoiDetialsPage(PoiParaOption poiParaOption, Context context) {
        if (poiParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = poiParaOption.f13815a;
        if (str == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi uid can not be null.");
        }
        if (str.equals("")) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi uid can not be empty string.");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f13810a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m14769a(poiParaOption, context);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C4959a.m14737a(poiParaOption, context, 3);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f13810a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m14769a(poiParaOption, context);
        return true;
    }

    public static boolean openBaiduMapPoiNearbySearch(PoiParaOption poiParaOption, Context context) {
        if (poiParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = poiParaOption.f13816b;
        if (str == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search key can not be null.");
        }
        LatLng latLng = poiParaOption.f13817c;
        if (latLng == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search center can not be null.");
        }
        if (latLng.longitude == 0.0d || latLng.latitude == 0.0d) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search center longitude or latitude can not be 0.");
        }
        if (poiParaOption.f13818d == 0) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search radius larger than 0.");
        }
        if (str.equals("")) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi key can not be empty string");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f13810a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m14771b(poiParaOption, context);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C4959a.m14737a(poiParaOption, context, 4);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f13810a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m14771b(poiParaOption, context);
        return true;
    }

    public static void setSupportWebPoi(boolean z11) {
        f13810a = z11;
    }

    public static boolean dispatchPoiToBaiduMap(List<DispathcPoiData> list, Context context) throws Exception {
        if (!list.isEmpty() && list.size() > 0) {
            int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
            if (baiduMapVersion != 0) {
                if (baiduMapVersion >= 840) {
                    return C4959a.m14739a(list, context, 6);
                }
                Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.4");
                return false;
            }
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            return false;
        }
        throw new NullPointerException("BDMapSDKException: dispatch poidata is null");
    }

    /* renamed from: b */
    private static void m14771b(PoiParaOption poiParaOption, Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://api.map.baidu.com/place/search?");
        sb2.append("query=");
        sb2.append(poiParaOption.f13816b);
        sb2.append("&location=");
        LatLng latLngGcjToBaidu = poiParaOption.f13817c;
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            latLngGcjToBaidu = CoordTrans.gcjToBaidu(latLngGcjToBaidu);
        }
        sb2.append(latLngGcjToBaidu.latitude);
        sb2.append(",");
        sb2.append(latLngGcjToBaidu.longitude);
        sb2.append("&radius=");
        sb2.append(poiParaOption.f13818d);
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
}
