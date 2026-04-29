package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.common.Constants;
import com.umeng.ccg.C30869a;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.umcrash.custommapping.UAPMCustomMapping;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ao */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30745ao {

    /* renamed from: a */
    private static JSONObject f117773a;

    /* renamed from: a */
    public static JSONObject m125169a(Context context, JSONArray jSONArray, String str) {
        JSONObject jSONObject = f117773a;
        if (jSONObject != null && jSONObject.length() > 0) {
            return f117773a;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("os", "Android");
            jSONObject2.put("dm", Build.MODEL);
            jSONObject2.put(C37307a.f137775t, DeviceConfig.getAppVersionName(context));
            jSONObject2.put("umid", UMUtils.getUMId(context));
            jSONObject2.put("ov", Build.VERSION.RELEASE);
            jSONObject2.put("chn", UMUtils.getChannel(context));
            jSONObject2.put(C30777bt.f117988al, UMUtils.getZid(context));
            jSONObject2.put(C37307a.f137772q, "9.8.0");
            jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, UMUtils.getAppkey(context));
            String idfa = DeviceConfig.getIdfa(context);
            if (!TextUtils.isEmpty(idfa)) {
                jSONObject2.put("tk_idfa", idfa);
            }
            jSONObject2.put("db", Build.BRAND);
            jSONObject2.put("tk_aid", DeviceConfig.getAndroidId(context));
            String oaid = DeviceConfig.getOaid(context);
            if (!TextUtils.isEmpty(oaid)) {
                jSONObject2.put("tk_oaid", oaid);
            }
            String imeiNew = DeviceConfig.getImeiNew(context);
            if (!TextUtils.isEmpty(imeiNew)) {
                jSONObject2.put("tk_imei", imeiNew);
            }
            jSONObject2.put("boa", Build.BOARD);
            jSONObject2.put("mant", Build.TIME);
            String[] localeInfo = DeviceConfig.getLocaleInfo(context);
            jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, localeInfo[0]);
            jSONObject2.put("lang", localeInfo[1]);
            jSONObject2.put("tz", DeviceConfig.getTimeZone(context));
            jSONObject2.put("pkg", DeviceConfig.getPackageName(context));
            jSONObject2.put("disn", DeviceConfig.getAppName(context));
            String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                jSONObject2.put("ac", "wifi");
            } else if ("2G/3G".equals(networkAccessMode[0])) {
                jSONObject2.put("ac", "2G/3G");
            } else {
                jSONObject2.put("ac", "unknown");
            }
            if (!"".equals(networkAccessMode[1])) {
                jSONObject2.put("ast", networkAccessMode[1]);
            }
            jSONObject2.put("nt", DeviceConfig.getNetworkType(context));
            String deviceToken = UMUtils.getDeviceToken(context);
            if (!TextUtils.isEmpty(deviceToken)) {
                jSONObject2.put(C30777bt.f117950a, deviceToken);
            }
            int[] resolutionArray = DeviceConfig.getResolutionArray(context);
            if (resolutionArray != null) {
                jSONObject2.put("rl", resolutionArray[1] + "*" + resolutionArray[0]);
            }
            jSONObject2.put("car", DeviceConfig.getNetworkOperatorName(context));
            jSONObject2.put(C30777bt.f118003b, "9.8.0");
            if (DeviceConfig.isHarmony(context)) {
                jSONObject2.put("oos", "harmony");
            } else {
                jSONObject2.put("oos", "Android");
            }
            jSONObject2.put(C30869a.f118767r, str);
            jSONObject2.put(C30869a.f118770u, jSONArray);
            f117773a = jSONObject2;
        } catch (Throwable unused) {
        }
        return f117773a;
    }

    /* renamed from: a */
    public static JSONObject m125170a(Context context, JSONObject jSONObject) {
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ekv", jSONArray);
                return jSONObject2;
            } catch (Throwable unused) {
                return jSONObject2;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m125171a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("header", jSONObject);
            jSONObject3.put("analytics", jSONObject2);
        } catch (Throwable unused) {
        }
        return jSONObject3;
    }

    /* renamed from: a */
    public static JSONObject m125168a(Context context, String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            C30744an c30744an = new C30744an();
            String uMId = UMUtils.getUMId(context);
            if (TextUtils.isEmpty(uMId)) {
                return null;
            }
            c30744an.m125143a(uMId);
            String appkey = UMUtils.getAppkey(context);
            if (TextUtils.isEmpty(appkey)) {
                return null;
            }
            c30744an.m125146b(appkey);
            c30744an.m125148c(UMUtils.getAppVersionName(context));
            c30744an.m125150d("9.8.0");
            c30744an.m125152e(UMUtils.getChannel(context));
            c30744an.m125154f(Build.VERSION.SDK_INT + "");
            c30744an.m125156g(Build.BRAND);
            c30744an.m125158h(Build.MODEL);
            String[] localeInfo = DeviceConfig.getLocaleInfo(context);
            c30744an.m125160i(localeInfo[1]);
            c30744an.m125162j(localeInfo[0]);
            int[] resolutionArray = DeviceConfig.getResolutionArray(context);
            c30744an.m125145b(Integer.valueOf(resolutionArray[1]));
            c30744an.m125142a(Integer.valueOf(resolutionArray[0]));
            c30744an.m125164k(C30749as.m125178a(context, "install_datetime", ""));
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e11) {
                e = e11;
            }
            try {
                jSONObject.put(C30744an.f117745a, c30744an.m125141a());
                jSONObject.put(C30744an.f117747c, c30744an.m125147c());
                jSONObject.put(C30744an.f117746b, c30744an.m125144b());
                jSONObject.put(C30744an.f117748d, c30744an.m125149d());
                jSONObject.put(C30744an.f117749e, c30744an.m125151e());
                jSONObject.put(C30744an.f117750f, c30744an.m125153f());
                jSONObject.put(C30744an.f117751g, c30744an.m125155g());
                jSONObject.put(C30744an.f117752h, c30744an.m125157h());
                jSONObject.put(C30744an.f117755k, c30744an.m125163k());
                jSONObject.put(C30744an.f117754j, c30744an.m125161j());
                jSONObject.put(C30744an.f117756l, c30744an.m125165l());
                jSONObject.put(C30744an.f117753i, c30744an.m125159i());
                jSONObject.put(C30744an.f117757m, c30744an.m125166m());
                jSONObject.put(C30777bt.f117988al, UMUtils.getZid(context));
                jSONObject.put("platform", "android");
                jSONObject.put("optional", new JSONObject((Map) C30749as.m125179a()));
                String[] strArrSplit = str.split("@");
                if (strArrSplit.length == 4) {
                    try {
                        long j11 = Long.parseLong(strArrSplit[0]);
                        String str2 = strArrSplit[1];
                        jSONObject.put(UAPMCustomMapping.STRING_PARAM_1, j11);
                        jSONObject.put(UAPMCustomMapping.STRING_PARAM_2, str2);
                    } catch (Throwable unused) {
                    }
                }
                try {
                    String str3 = Build.BRAND;
                    String strM125183a = C30750at.m125183a(str3);
                    String strM125185b = C30750at.m125185b(str3);
                    if (!TextUtils.isEmpty(strM125183a) && !TextUtils.isEmpty(strM125185b)) {
                        jSONObject.put(C30744an.f117758n, strM125183a);
                        jSONObject.put(C30744an.f117759o, strM125185b);
                    } else {
                        jSONObject.put(C30744an.f117758n, "Android");
                        jSONObject.put(C30744an.f117759o, Build.VERSION.RELEASE);
                    }
                } catch (Throwable unused2) {
                }
                return jSONObject;
            } catch (JSONException e12) {
                e = e12;
                jSONObject2 = jSONObject;
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "[getCloudConfigParam] error " + e.getMessage());
                return jSONObject2;
            } catch (Throwable th2) {
                th = th2;
                jSONObject2 = jSONObject;
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "[getCloudConfigParam] error " + th.getMessage());
                return jSONObject2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static JSONObject m125167a(Context context, int i11, JSONArray jSONArray, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                String zid = UMUtils.getZid(context);
                if (!TextUtils.isEmpty(zid)) {
                    jSONObject.put("atoken", zid);
                    String deviceToken = UMUtils.getDeviceToken(context);
                    if (!TextUtils.isEmpty(deviceToken)) {
                        jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, deviceToken);
                    }
                    jSONObject.put(Constants.KEY_MODEL, Build.MODEL);
                    jSONObject.put("os", "android");
                    jSONObject.put("os_version", Build.VERSION.RELEASE);
                    jSONObject.put(C30869a.f118767r, str);
                    jSONObject.put(C30869a.f118770u, jSONArray);
                    jSONObject.put("e", i11);
                }
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}
