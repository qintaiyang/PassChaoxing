package com.efs.sdk.launch;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.umcrash.UMCrash;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.efs.sdk.launch.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25561b {

    /* renamed from: a */
    private static long f97332a;

    /* renamed from: b */
    private static long f97333b;

    /* renamed from: c */
    private static long f97334c;

    /* renamed from: d */
    private static long f97335d;

    /* renamed from: e */
    private static long f97336e;

    /* renamed from: f */
    private static boolean f97337f;

    /* renamed from: g */
    private static boolean f97338g;

    /* renamed from: h */
    private static boolean f97339h;

    /* renamed from: i */
    private static long f97340i;

    /* renamed from: j */
    private static long f97341j;

    /* renamed from: k */
    private static int f97342k;

    /* renamed from: l */
    private static List<EfsJSONLog> f97343l = new ArrayList();

    /* renamed from: m */
    private static Map<String, Long[]> f97344m = new HashMap();

    /* renamed from: a */
    public static void m104426a(Activity activity, String str, boolean z11) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        long jCurrentTimeMillis;
        Context applicationContext;
        String name;
        long jCurrentTimeMillis2;
        Map<String, Long[]> map;
        int i11;
        if (TextUtils.equals(str, LaunchManager.PAGE_ON_CREATE)) {
            if (z11) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "onCreate");
                }
                f97335d = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (TextUtils.equals(str, LaunchManager.PAGE_ON_RE_START)) {
            if (z11 && f97342k == 0) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "onRestart");
                }
                f97336e = System.currentTimeMillis();
                f97338g = true;
                return;
            }
            return;
        }
        if (TextUtils.equals(str, LaunchManager.PAGE_ON_START)) {
            if (z11) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "onStart");
                }
                f97342k++;
                f97339h = true;
                return;
            }
            return;
        }
        if (!TextUtils.equals(str, LaunchManager.PAGE_ON_RESUME)) {
            if (TextUtils.equals(str, LaunchManager.PAGE_ON_STOP) && z11) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "onStop");
                }
                f97342k--;
                return;
            }
            return;
        }
        if (z11) {
            return;
        }
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "onResume");
        }
        if (f97337f) {
            f97337f = false;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            long j11 = jCurrentTimeMillis3 - f97334c;
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "loadTime is ".concat(String.valueOf(j11)));
            }
            long j12 = jCurrentTimeMillis3 - f97332a;
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "======>>>>>> coldTime is ".concat(String.valueOf(j12)));
            }
            int i12 = !C25562c.m104437d(activity.getApplicationContext()) ? 1 : 0;
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "type is ".concat(String.valueOf(i12)));
            }
            m104427a(activity.getApplicationContext(), i12, activity.getClass().getName(), j12, f97332a, f97333b, f97340i, f97334c, f97341j, jCurrentTimeMillis3, j11, 0L, 0L, f97344m);
        } else if (f97342k == 1) {
            if (f97338g) {
                f97338g = false;
                jCurrentTimeMillis2 = System.currentTimeMillis() - f97336e;
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "======>>>>>> hotTime is ".concat(String.valueOf(jCurrentTimeMillis2)));
                }
                applicationContext = activity.getApplicationContext();
                name = activity.getClass().getName();
                jCurrentTimeMillis = 0;
                map = f97344m;
                i11 = 2;
            } else if (f97339h) {
                jCurrentTimeMillis = System.currentTimeMillis() - f97335d;
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "======>>>>>> warmTime is ".concat(String.valueOf(jCurrentTimeMillis)));
                }
                applicationContext = activity.getApplicationContext();
                name = activity.getClass().getName();
                jCurrentTimeMillis2 = 0;
                map = f97344m;
                i11 = 3;
            }
            m104427a(applicationContext, i11, name, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jCurrentTimeMillis2, jCurrentTimeMillis, map);
        }
        f97339h = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m104427a(Context context, int i11, String str, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, Map<String, Long[]> map) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str2;
        String str3;
        int i12;
        List<EfsJSONLog> list;
        String str4;
        Long lValueOf;
        if (LaunchManager.isInit()) {
            LaunchConfigManager launchConfigManager = LaunchManager.getLaunchConfigManager();
            if ((launchConfigManager == null || !launchConfigManager.enableTracer()) && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "launch --->>> config no init or enable is false");
                    return;
                }
                return;
            }
            EfsJSONLog efsJSONLog = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
            efsJSONLog.put("w_type", Integer.valueOf(i11));
            efsJSONLog.put("w_url", str);
            efsJSONLog.put("l_version", "0.0.7.umeng");
            if (i11 == 0 || i11 == 1) {
                efsJSONLog.put("wl_avgv", Long.valueOf(j11));
                efsJSONLog.put("wd_init", Long.valueOf(j12));
                efsJSONLog.put("wd_inittm", Long.valueOf(j13));
                efsJSONLog.put("wl_init", Long.valueOf(j14));
                efsJSONLog.put("wd_build", Long.valueOf(j13));
                efsJSONLog.put("wd_buildtm", Long.valueOf(j15));
                efsJSONLog.put("wl_build", Long.valueOf(j16));
                efsJSONLog.put("wd_page", Long.valueOf(j15));
                efsJSONLog.put("wd_pagetm", Long.valueOf(j17));
                efsJSONLog.put("wl_page", Long.valueOf(j18));
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, Long[]> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Long[] value = entry.getValue();
                        if (key != null && value != null) {
                            try {
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(value[0]);
                                jSONArray.put(value[1]);
                                jSONObject.put(key, jSONArray);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    efsJSONLog.put("userExtra", jSONObject);
                }
            } else {
                if (i11 == 2) {
                    lValueOf = Long.valueOf(j19);
                } else if (i11 == 3) {
                    lValueOf = Long.valueOf(j21);
                }
                efsJSONLog.put("wl_avgv", lValueOf);
            }
            String strM104433a = C25562c.m104433a(context);
            if (LaunchManager.isDebug) {
                str4 = "LaunchTrace";
                Log.i(str4, "umid is ".concat(String.valueOf(strM104433a)));
            } else {
                str4 = "LaunchTrace";
            }
            if (strM104433a != null && !TextUtils.isEmpty(strM104433a)) {
                if (LaunchManager.isDebug) {
                    Log.i(str4, "send current launch report --->>> " + efsJSONLog.generateString());
                }
                EfsReporter reporter = LaunchManager.getReporter();
                if (reporter != null) {
                    reporter.send(efsJSONLog);
                    return;
                }
                return;
            }
            List<EfsJSONLog> list2 = f97343l;
            if (list2 == null || list2.size() >= 3) {
                if (LaunchManager.isDebug) {
                    Log.i(str4, "cache launch size over!");
                    return;
                }
                return;
            } else {
                f97343l.add(efsJSONLog);
                if (LaunchManager.isDebug) {
                    Log.i(str4, "cache launch report --->>> " + efsJSONLog.generateString());
                    return;
                }
                return;
            }
        }
        if (i11 == 0) {
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "no init, local cache cold launch, type is 0 !");
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("w_type", i11);
                jSONObject2.put("w_url", str);
                jSONObject2.put("l_version", "0.0.7.umeng");
                jSONObject2.put("wl_avgv", j11);
                jSONObject2.put("wd_init", j12);
                jSONObject2.put("wd_inittm", j13);
                jSONObject2.put("wl_init", j14);
                jSONObject2.put("wd_build", j13);
                jSONObject2.put("wd_buildtm", j15);
                jSONObject2.put("wl_build", j16);
                jSONObject2.put("wd_page", j15);
                jSONObject2.put("wd_pagetm", j17);
                jSONObject2.put("wl_page", j18);
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, Long[]> entry2 : map.entrySet()) {
                        String key2 = entry2.getKey();
                        Long[] value2 = entry2.getValue();
                        if (key2 != null && value2 != null) {
                            try {
                                JSONArray jSONArray2 = new JSONArray();
                                jSONArray2.put(value2[0]);
                                jSONArray2.put(value2[1]);
                                jSONObject3.put(key2, jSONArray2);
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    jSONObject2.put("userExtra", jSONObject3);
                }
                C25562c.m104434a(context, jSONObject2.toString());
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "no init, cache first launch, content is " + jSONObject2.toString());
                    return;
                }
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        if (LaunchManager.isDebug) {
            str2 = "wd_pagetm";
            str3 = "wd_page";
            Log.i("LaunchTrace", "no init, cache launch, type is ".concat(String.valueOf(i11)));
        } else {
            str2 = "wd_pagetm";
            str3 = "wd_page";
        }
        EfsJSONLog efsJSONLog2 = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
        efsJSONLog2.put("w_type", Integer.valueOf(i11));
        efsJSONLog2.put("w_url", str);
        efsJSONLog2.put("l_version", "0.0.7.umeng");
        if (i11 == 1) {
            efsJSONLog2.put("wl_avgv", Long.valueOf(j11));
            efsJSONLog2.put("wd_init", Long.valueOf(j12));
            efsJSONLog2.put("wd_inittm", Long.valueOf(j13));
            efsJSONLog2.put("wl_init", Long.valueOf(j14));
            efsJSONLog2.put("wd_build", Long.valueOf(j13));
            efsJSONLog2.put("wd_buildtm", Long.valueOf(j15));
            efsJSONLog2.put("wl_build", Long.valueOf(j16));
            efsJSONLog2.put(str3, Long.valueOf(j15));
            efsJSONLog2.put(str2, Long.valueOf(j17));
            efsJSONLog2.put("wl_page", Long.valueOf(j18));
            if (map != null && !map.isEmpty()) {
                JSONObject jSONObject4 = new JSONObject();
                for (Map.Entry<String, Long[]> entry3 : map.entrySet()) {
                    String key3 = entry3.getKey();
                    Long[] value3 = entry3.getValue();
                    if (key3 != null && value3 != null) {
                        try {
                            JSONArray jSONArray3 = new JSONArray();
                            jSONArray3.put(value3[0]);
                            try {
                                jSONArray3.put(value3[1]);
                                jSONObject4.put(key3, jSONArray3);
                            } catch (Throwable unused3) {
                            }
                        } catch (Throwable unused4) {
                        }
                    }
                }
                efsJSONLog2.put("userExtra", jSONObject4);
            }
        } else {
            if (i11 != 2) {
                i12 = 3;
                if (i11 == 3) {
                    efsJSONLog2.put("wl_avgv", Long.valueOf(j21));
                }
                list = f97343l;
                if (list != null || list.size() >= i12) {
                    if (LaunchManager.isDebug) {
                        return;
                    }
                    Log.i("LaunchTrace", "cache launch size over!");
                    return;
                } else {
                    f97343l.add(efsJSONLog2);
                    if (LaunchManager.isDebug) {
                        Log.i("LaunchTrace", "cache launch report --->>> " + efsJSONLog2.generateString());
                        return;
                    }
                    return;
                }
            }
            efsJSONLog2.put("wl_avgv", Long.valueOf(j19));
        }
        i12 = 3;
        list = f97343l;
        if (list != null) {
        }
        if (LaunchManager.isDebug) {
        }
    }

    /* renamed from: b */
    public static void m104432b(String str, long j11) {
        Map<String, Long[]> map = f97344m;
        if (map == null || !map.containsKey(str)) {
            if (LaunchManager.isDebug) {
                Log.e("LaunchTrace", "--->>> method name non-existent or over quantity !");
            }
        } else {
            Long[] lArr = f97344m.get(str);
            lArr[1] = Long.valueOf(j11);
            f97344m.put(str, lArr);
        }
    }

    /* renamed from: a */
    public static void m104428a(Context context, String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "begin sendLaunchCache");
        }
        if (str == null || TextUtils.isEmpty(str)) {
            str = C25562c.m104433a(context);
        }
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap(1);
        map.put(UMCrash.KEY_HEADER_UMID, str);
        if (LaunchManager.getReporter() != null) {
            LaunchManager.getReporter().addPublicParams(map);
        }
        String strM104435b = C25562c.m104435b(context);
        if (strM104435b != null && !TextUtils.isEmpty(strM104435b)) {
            try {
                JSONObject jSONObject = new JSONObject(strM104435b);
                jSONObject.put(UMCrash.KEY_HEADER_UMID, str);
                if (m104431a(jSONObject)) {
                    C25562c.m104436c(context);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        List<EfsJSONLog> list = f97343l;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (EfsJSONLog efsJSONLog : f97343l) {
            if (efsJSONLog != null) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "send cache launch report --->>> " + efsJSONLog.generateString());
                }
                EfsReporter reporter = LaunchManager.getReporter();
                if (reporter != null) {
                    reporter.send(efsJSONLog);
                }
            }
        }
        f97343l.clear();
        f97343l = null;
    }

    /* renamed from: a */
    public static void m104429a(String str, long j11) {
        Map<String, Long[]> map = f97344m;
        if (map == null || map.containsKey(str) || f97344m.size() >= 10) {
            if (LaunchManager.isDebug) {
                Log.e("LaunchTrace", "--->>> method name already exists or over quantity !");
            }
        } else {
            Long[] lArr = new Long[2];
            lArr[0] = Long.valueOf(j11);
            f97344m.put(str, lArr);
        }
    }

    /* renamed from: a */
    public static void m104430a(String str, boolean z11) {
        if (TextUtils.equals(str, LaunchManager.APP_CONSTRUCT)) {
            return;
        }
        if (!TextUtils.equals(str, LaunchManager.APP_ATTACH_BASE_CONTEXT)) {
            if (!TextUtils.equals(str, LaunchManager.APP_ON_CREATE) || z11) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f97334c = jCurrentTimeMillis;
            f97341j = jCurrentTimeMillis - f97333b;
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "buildTime is " + f97341j);
                return;
            }
            return;
        }
        if (z11) {
            f97332a = System.currentTimeMillis();
            f97337f = true;
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        f97333b = jCurrentTimeMillis2;
        f97340i = jCurrentTimeMillis2 - f97332a;
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "initTime is " + f97340i);
        }
    }

    /* renamed from: a */
    private static boolean m104431a(JSONObject jSONObject) {
        try {
            EfsJSONLog efsJSONLog = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
            efsJSONLog.put("w_type", jSONObject.opt("w_type"));
            efsJSONLog.put("w_url", jSONObject.opt("w_url"));
            efsJSONLog.put("l_version", jSONObject.opt("l_version"));
            efsJSONLog.put("wl_avgv", jSONObject.opt("wl_avgv"));
            efsJSONLog.put("wd_init", jSONObject.opt("wd_init"));
            efsJSONLog.put("wd_inittm", jSONObject.opt("wd_inittm"));
            efsJSONLog.put("wl_init", jSONObject.opt("wl_init"));
            efsJSONLog.put("wd_build", jSONObject.opt("wd_build"));
            efsJSONLog.put("wd_buildtm", jSONObject.opt("wd_buildtm"));
            efsJSONLog.put("wl_build", jSONObject.opt("wl_build"));
            efsJSONLog.put("wd_page", jSONObject.opt("wd_page"));
            efsJSONLog.put("wd_pagetm", jSONObject.opt("wd_pagetm"));
            efsJSONLog.put("wl_page", jSONObject.opt("wl_page"));
            efsJSONLog.put("userExtra", jSONObject.opt("userExtra"));
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "send cache cold launch report --->>> " + efsJSONLog.generateString());
            }
            EfsReporter reporter = LaunchManager.getReporter();
            if (reporter == null) {
                return false;
            }
            reporter.send(efsJSONLog);
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }
}
