package com.umeng.pagesdk;

import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.pagesdk.C31321b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.pagesdk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31323d {

    /* renamed from: a */
    private static Map<String, Map> f120444a = new HashMap();

    /* renamed from: b */
    private static C31322c f120445b;

    /* renamed from: a */
    private static void m126937a(String str) {
        Map map;
        if (TextUtils.isEmpty(str) || (map = f120444a.get(str)) == null || (r0 = map.entrySet().iterator()) == null) {
            return;
        }
        JSONArray jSONArray = null;
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null) {
                String str2 = (String) entry.getKey();
                Long[] lArr = (Long[]) entry.getValue();
                if (!TextUtils.isEmpty(str2) && lArr != null && lArr.length >= 2) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("mN", str2);
                        jSONObject.put("mBT", lArr[0]);
                        jSONObject.put("mET", lArr[1]);
                        if (jSONArray == null) {
                            jSONArray = new JSONArray();
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        if (jSONArray != null) {
            final JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("pN", str);
                jSONObject2.put("pL", jSONArray);
                C31321b.m126926a(PageManger.getApplicationContext()).m126930a(new C31321b.b() { // from class: com.umeng.pagesdk.d.1
                    @Override // com.umeng.pagesdk.C31321b.b
                    /* renamed from: a */
                    public final void mo126932a(C31320a c31320a) {
                        try {
                            jSONObject2.put("te", c31320a.f120421c);
                            jSONObject2.put("le", c31320a.f120419a);
                            EfsJSONLog efsJSONLog = new EfsJSONLog("pageperf");
                            efsJSONLog.put("page", jSONObject2);
                            EfsReporter reporter = PageManger.getReporter();
                            if (reporter != null) {
                                reporter.send(efsJSONLog);
                            }
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                });
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m126938a(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageBegin. parameter null!");
                return;
            }
            return;
        }
        if (!PageManger.isInit()) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageBegin. not init!");
                return;
            }
            return;
        }
        PageConfigManger pageConfigManger = PageManger.getPageConfigManger();
        if (pageConfigManger == null || !pageConfigManger.enableTracer()) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageBegin. not rate!");
                return;
            }
            return;
        }
        if (z11) {
            str2 = "UM_".concat(String.valueOf(str2));
        }
        if (!f120444a.containsKey(str)) {
            if (str2.equals("UM_onCreate")) {
                if (PageManger.isDebug) {
                    Log.i("PageManger-PageTrace", "tracePageBegin. begin add onCreate. " + str2 + " - " + str);
                }
                Long[] lArr = new Long[2];
                lArr[0] = Long.valueOf(System.currentTimeMillis());
                HashMap map = new HashMap();
                map.put(str2, lArr);
                f120444a.put(str, map);
                C31322c c31322c = f120445b;
                if (c31322c != null) {
                    c31322c.m126936b();
                    C31322c c31322c2 = f120445b;
                    c31322c2.f120440j = str;
                    c31322c2.m126935a();
                    return;
                }
                C31322c c31322c3 = new C31322c(PageManger.getApplicationContext());
                f120445b = c31322c3;
                c31322c3.f120440j = str;
                c31322c3.m126935a();
                return;
            }
            return;
        }
        Map map2 = f120444a.get(str);
        if (map2 == null) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageBegin. methodMap null!");
                return;
            }
            return;
        }
        if (map2.containsKey(str2)) {
            return;
        }
        if (PageManger.isDebug) {
            Log.i("PageManger-PageTrace", "tracePageBegin. begin add method. " + str2 + " - " + str);
        }
        if (z11 || map2.size() <= 6) {
            Long[] lArr2 = new Long[2];
            lArr2[0] = Long.valueOf(System.currentTimeMillis());
            map2.put(str2, lArr2);
        } else if (PageManger.isDebug) {
            Log.e("PageManger-PageTrace", "tracePageBegin. user trace number of transfinite. " + str2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str);
        }
    }

    /* renamed from: b */
    public static void m126939b(String str, String str2, boolean z11) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (PageManger.isInit()) {
                PageConfigManger pageConfigManger = PageManger.getPageConfigManger();
                if (pageConfigManger != null && pageConfigManger.enableTracer()) {
                    if (z11) {
                        str2 = "UM_".concat(String.valueOf(str2));
                    }
                    if (!f120444a.containsKey(str)) {
                        if (str2.equals("UM_onPause")) {
                            if (PageManger.isDebug) {
                                Log.i("PageManger-PageTrace", "tracePageEnd. onPause stop fps. ".concat(String.valueOf(str)));
                            }
                            C31322c c31322c = f120445b;
                            if (c31322c != null) {
                                c31322c.m126936b();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Map map = f120444a.get(str);
                    if (map != null) {
                        if (!map.containsKey(str2)) {
                            if (PageManger.isDebug) {
                                Log.e("PageManger-PageTrace", "tracePageEnd. " + str2 + " non-exist in " + str + " map!");
                                return;
                            }
                            return;
                        }
                        Long[] lArr = (Long[]) map.get(str2);
                        if (lArr.length >= 2) {
                            lArr[1] = Long.valueOf(System.currentTimeMillis());
                        }
                        if (str2.equals("UM_onResume")) {
                            if (PageManger.isDebug) {
                                Log.i("PageManger-PageTrace", "tracePageEnd. onResume save data. ".concat(String.valueOf(str)));
                            }
                            m126937a(str);
                            if (!TextUtils.isEmpty(str) && f120444a.containsKey(str)) {
                                f120444a.remove(str);
                                return;
                            }
                            return;
                        }
                        if (str2.equals("UM_onPause")) {
                            if (PageManger.isDebug) {
                                Log.i("PageManger-PageTrace", "tracePageEnd. onPause stop fps. ".concat(String.valueOf(str)));
                            }
                            C31322c c31322c2 = f120445b;
                            if (c31322c2 != null) {
                                c31322c2.m126936b();
                                f120445b = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (PageManger.isDebug) {
                        Log.e("PageManger-PageTrace", "tracePageEnd. " + str + " is null in pageMap!");
                        return;
                    }
                    return;
                }
                if (PageManger.isDebug) {
                    Log.e("PageManger-PageTrace", "tracePageEnd. not rate!");
                    return;
                }
                return;
            }
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageEnd. not init!");
                return;
            }
            return;
        }
        if (PageManger.isDebug) {
            Log.e("PageManger-PageTrace", "tracePageEnd. parameter null!");
        }
    }
}
