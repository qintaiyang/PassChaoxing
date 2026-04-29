package com.umeng.socialize.net.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.p447mm.opensdk.constants.ConstantsAPI;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.base.SocializeClient;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.umeng.socialize.net.dplus.DplusApi;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.net.verify.VerifyReqeust;
import com.umeng.socialize.net.verify.VerifyResponse;
import com.umeng.socialize.uploadlog.UMLog;
import com.umeng.socialize.utils.DeviceConfig;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.SocializeSpUtils;
import com.umeng.socialize.utils.SocializeUtils;
import com.umeng.socialize.utils.UmengText;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import me.C37737b;
import org.json.JSONObject;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class SocialAnalytics {

    /* renamed from: a */
    private static SocializeClient f120775a = new SocializeClient();

    /* renamed from: b */
    private static ExecutorService f120776b = Executors.newCachedThreadPool();

    /* renamed from: a */
    private static void m127139a(Context context, String str, Map<String, String> map) {
        if ("weixin".equals(str) || "sina".equals(str) || "qq".equals(str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                String appkey = SocializeUtils.getAppkey(context);
                if (!TextUtils.isEmpty(appkey)) {
                    jSONObject.put("appkey", appkey);
                }
                String upperCase = Build.MODEL.replaceAll("\\s", Constants.ACCEPT_TIME_SEPARATOR_SERVER).toUpperCase();
                if (!TextUtils.isEmpty(upperCase)) {
                    jSONObject.put("device_model", upperCase);
                }
                jSONObject.put("os", "android");
                String osVersion = DeviceConfig.getOsVersion();
                if (!TextUtils.isEmpty(osVersion)) {
                    jSONObject.put("os_version", osVersion);
                }
                jSONObject.put("sdk_version", "7.3.7");
                String uMId = UMUtils.getUMId(context);
                if (!TextUtils.isEmpty(uMId)) {
                    jSONObject.put("umid", uMId);
                }
                String str2 = DeviceConfig.getNetworkAccessMode(context)[0];
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put(C30777bt.f117940Q, str2);
                }
                String str3 = DeviceConfig.getNetworkAccessMode(context)[1];
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject.put(C30777bt.f117941R, str3);
                }
                jSONObject.put("carrier", "");
                String deviceId = DeviceConfig.getDeviceId(context);
                if (!TextUtils.isEmpty(deviceId)) {
                    jSONObject.put("device_id_type", "0");
                    jSONObject.put("device_id", deviceId);
                } else if (TextUtils.isEmpty("")) {
                    String androidID = DeviceConfig.getAndroidID(context);
                    if (!TextUtils.isEmpty(androidID)) {
                        jSONObject.put("device_id_type", "2");
                        jSONObject.put("device_id", androidID);
                    }
                } else {
                    jSONObject.put("device_id_type", "1");
                    jSONObject.put("device_id", "");
                }
                if ("weixin".equals(str)) {
                    jSONObject.put("source", ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE);
                } else if ("sina".equals(str)) {
                    jSONObject.put("source", "weibo");
                } else {
                    jSONObject.put("source", str);
                }
                HashMap map2 = new HashMap();
                String str4 = map.get("aid");
                if (!TextUtils.isEmpty(str4)) {
                    map2.put(C37737b.f139172f, str4);
                }
                String str5 = map.get("openid");
                if (TextUtils.isEmpty(str5)) {
                    str5 = map.get("uid");
                }
                if (!TextUtils.isEmpty(str5)) {
                    map2.put("openId", str5);
                }
                String str6 = map.get("unionid");
                if (!TextUtils.isEmpty(str6)) {
                    str5 = str6;
                }
                if (!TextUtils.isEmpty(str5)) {
                    map2.put("unionId", str5);
                }
                jSONObject.put(C39569b.a.f143600m, new JSONObject(map2.toString()));
                jSONObject.put("timestamp", String.valueOf(System.currentTimeMillis()));
                Set<String> stringSet = context.getSharedPreferences("umeng_verify", 0).getStringSet("verify_log", null);
                HashSet hashSet = new HashSet();
                if (stringSet != null && !stringSet.isEmpty()) {
                    Iterator<String> it = stringSet.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next());
                    }
                }
                hashSet.add(jSONObject.toString());
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("umeng_verify", 0).edit();
                editorEdit.putStringSet("verify_log", hashSet);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public static void log(final Context context, final String str, final String str2, final UMediaObject uMediaObject) {
        m127140a(new Runnable() { // from class: com.umeng.socialize.net.analytics.SocialAnalytics.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                AnalyticsReqeust analyticsReqeust = new AnalyticsReqeust(context, str, str2);
                analyticsReqeust.setMedia(uMediaObject);
                analyticsReqeust.setReqType(1);
                AnalyticsResponse analyticsResponse = (AnalyticsResponse) SocialAnalytics.f120775a.execute(analyticsReqeust);
                if (analyticsResponse != null && analyticsResponse.isOk()) {
                    SLog.debug(UmengText.NET.SHARESELFOK);
                } else {
                    SLog.debug(UmengText.NET.SHARESELFFAIL);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public static void authendt(Context context, SHARE_MEDIA share_media, String str, boolean z11, String str2, String str3, Map<String, String> map) {
        DplusApi.uploadAuthend(context, share_media, str3, str, str2);
        if (map != null) {
            DplusApi.uploadAuth(context, map, z11, share_media, str3);
        }
        if (map != null) {
            m127139a(context, share_media.toString().toLowerCase(), map);
        }
        verifyStats(context);
    }

    public static void authstart(Context context, SHARE_MEDIA share_media, String str, boolean z11, String str2) {
        DplusApi.uploadAuthStart(context, z11, share_media, str2);
    }

    public static void dauStats(Context context, boolean z11) {
        int i11;
        int i12;
        int i13;
        int i14;
        Bundle shareAndAuth = UMLog.getShareAndAuth();
        if (shareAndAuth.getBoolean("share")) {
            i11 = 536870912;
        } else {
            i11 = 0;
        }
        if (shareAndAuth.getBoolean("auth")) {
            i12 = 268435456;
        } else {
            i12 = 0;
        }
        if (UMLog.isOpenShareEdit()) {
            i13 = 16777216;
        } else {
            i13 = 0;
        }
        if (shareAndAuth.getBoolean("isjump")) {
            i14 = 33554432;
        } else {
            i14 = 0;
        }
        int i15 = i14 | i11 | i12 | i13;
        String shareBoardConfig = SocializeSpUtils.getShareBoardConfig(context);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(shareBoardConfig)) {
            String[] strArrSplit = shareBoardConfig.split(";");
            if (strArrSplit.length == 2) {
                String str = strArrSplit[0];
                String str2 = strArrSplit[1];
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    map.put("position", strArrSplit[1]);
                    map.put(CommonNetImpl.MENUBG, strArrSplit[0]);
                    DplusApi.uploadStatsDAU(context, map, i15);
                    return;
                }
                return;
            }
            return;
        }
        DplusApi.uploadStatsDAU(context, null, i15);
    }

    public static void getInfoendt(Context context, SHARE_MEDIA share_media, String str, String str2, String str3, Map<String, String> map) {
        DplusApi.uploadInfoend(context, share_media, str3, str, str2);
        if (map != null) {
            DplusApi.uploadUserInfo(context, map, share_media, str3);
        }
        if (map != null) {
            m127139a(context, share_media.toString().toLowerCase(), map);
        }
        verifyStats(context);
    }

    public static void getInfostart(Context context, SHARE_MEDIA share_media, String str) {
        DplusApi.uploadInfoStart(context, share_media, str);
    }

    public static void shareend(Context context, SHARE_MEDIA share_media, String str, String str2, String str3) {
        DplusApi.uploadStatsShareEnd(context, share_media, str3, str, str2);
    }

    public static void verifyStats(final Context context) {
        Set<String> stringSet = context.getSharedPreferences("umeng_verify", 0).getStringSet("verify_log", null);
        if (stringSet != null && !stringSet.isEmpty()) {
            m127140a(new Runnable() { // from class: com.umeng.socialize.net.analytics.SocialAnalytics.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VerifyResponse verifyResponse = (VerifyResponse) SocialAnalytics.f120775a.execute(new VerifyReqeust(context, "https://ai.login.umeng.com/api/umed/event", VerifyResponse.class, URequest.RequestMethod.POST));
                    if (verifyResponse != null && verifyResponse.isOk()) {
                        SLog.debug("VerifyReqeust Success");
                        SharedPreferences.Editor editorEdit = context.getSharedPreferences("umeng_verify", 0).edit();
                        editorEdit.remove("verify_log");
                        editorEdit.commit();
                    } else {
                        SLog.debug("VerifyReqeust Fail");
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    /* renamed from: a */
    private static void m127140a(Runnable runnable) {
        ExecutorService executorService = f120776b;
        if (executorService == null || runnable == null) {
            return;
        }
        executorService.execute(runnable);
    }
}
