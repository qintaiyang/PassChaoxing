package com.umeng.socialize.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.socialize.tracker.utils.C31466b;
import com.umeng.socialize.tracker.utils.C31467c;
import com.umeng.socialize.tracker.utils.EnumC31465a;
import com.umeng.socialize.tracker.utils.HttpRequestListener;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.tracker.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31464b {

    /* renamed from: a */
    private static final String f120848a = "TrackerManagerImpl";

    /* renamed from: b */
    private static final int f120849b = 3000;

    /* renamed from: c */
    private static final String f120850c = "_$";

    /* renamed from: d */
    private static final int f120851d = 16;

    /* renamed from: e */
    private static final int f120852e = 64;

    /* renamed from: f */
    private static final String f120853f = "自定义属性名长度不能超过16个字符。";

    /* renamed from: g */
    private static final String f120854g = "自定义属性值长度不能超过64个字符。";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.socialize.tracker.b$a */
    public static class a {

        /* renamed from: a */
        private static final C31464b f120860a = new C31464b();

        private a() {
        }
    }

    private C31464b() {
    }

    /* renamed from: a */
    public static C31464b m127170a() {
        return a.f120860a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m127174d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return "错误详情 [" + (jSONObject.has("code") ? jSONObject.optInt("code") : 0) + "]: " + (jSONObject.has("msg") ? jSONObject.optString("msg") : "");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static String m127175e(String str) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("data") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && jSONObjectOptJSONObject.has(C31463a.f120846l)) {
                return jSONObjectOptJSONObject.optString(C31463a.f120846l);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static boolean m127176f(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (Throwable unused) {
        }
        return (jSONObject.has("code") ? jSONObject.getInt("code") : 0) == 200;
    }

    /* renamed from: a */
    public void m127177a(Context context, String str, String str2, String str3, String str4, Map<String, String> map, final int i11, final TrackerResultHandler trackerResultHandler) {
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            for (String str5 : map.keySet()) {
                String str6 = map.get(str5);
                if (!TextUtils.isEmpty(str5)) {
                    if (str5.length() > 16) {
                        Log.e("UMLog", f120853f);
                    } else if (TextUtils.isEmpty(str6)) {
                        Log.e("UMLog", "自定义属性[" + str5 + "]值为null或者空字符串。");
                    } else if (str6.length() > 64) {
                        Log.e("UMLog", f120854g);
                    } else {
                        map2.put(str5, str6);
                    }
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            for (String str7 : map2.keySet()) {
                if (!TextUtils.isEmpty(str7)) {
                    jSONObject3.put(str7, map2.get(str7));
                }
            }
            jSONObject2.put(C31463a.f120838d, str);
            jSONObject2.put(C31463a.f120839e, str2);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject2.put(C31463a.f120841g, str4);
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObject2.put(C31463a.f120840f, str3);
            } else {
                jSONObject2.put(C31463a.f120840f, (Object) null);
            }
            jSONObject.put(C31463a.f120837c, jSONObject2);
            jSONObject.put(C31463a.f120842h, jSONObject3);
            final String string = jSONObject.toString();
            context.getApplicationContext();
            C31467c.m127185a(new Runnable() { // from class: com.umeng.socialize.tracker.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    int i12;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    String str8 = string;
                    HashMap map3 = new HashMap();
                    map3.put("Content-Type", "application/json");
                    C31466b c31466b = new C31466b(C31463a.f120835a, C31466b.a.POST, map3, new HttpRequestListener() { // from class: com.umeng.socialize.tracker.b.1.1
                        @Override // com.umeng.socialize.tracker.utils.HttpRequestListener
                        /* renamed from: a */
                        public void mo127178a() {
                        }

                        @Override // com.umeng.socialize.tracker.utils.HttpRequestListener
                        /* renamed from: a */
                        public void mo127179a(String str9) {
                            if (TextUtils.isEmpty(str9)) {
                                trackerResultHandler.codeGenerateFailed(new Throwable(EnumC31465a.EmptyResponse.m127183a()));
                                return;
                            }
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> utc:onRequestSuccess: " + str9);
                            if (C31464b.m127176f(str9)) {
                                String strM127175e = C31464b.m127175e(str9);
                                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> utc:success:rootTrackCode: " + strM127175e);
                                trackerResultHandler.codeGenerateSuccess(strM127175e);
                                return;
                            }
                            String strM127174d = C31464b.m127174d(str9);
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> utc:failed:error: " + strM127174d);
                            trackerResultHandler.codeGenerateFailed(new Throwable(strM127174d));
                        }

                        @Override // com.umeng.socialize.tracker.utils.HttpRequestListener
                        /* renamed from: a */
                        public void mo127180a(Throwable th2) {
                            trackerResultHandler.codeGenerateFailed(th2);
                        }
                    });
                    int i13 = i11;
                    if (i13 > 0 && i13 <= 10) {
                        i12 = i13 * 1000;
                    } else {
                        i12 = 3000;
                    }
                    c31466b.m127184a(i12, str8);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } catch (Throwable unused) {
            trackerResultHandler.codeGenerateFailed(new Throwable(EnumC31465a.ErrorMakeRequestBody.m127183a()));
        }
    }
}
