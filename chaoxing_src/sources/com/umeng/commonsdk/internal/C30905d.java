package com.umeng.commonsdk.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.fanzhou.document.SpeechInfo;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C30908a;
import com.umeng.commonsdk.internal.utils.C30911d;
import com.umeng.commonsdk.internal.utils.C30917j;
import com.umeng.commonsdk.internal.utils.C30918k;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C30965d;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.internal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30905d {
    /* renamed from: a */
    public static void m126008a(Context context) {
        Context context2;
        JSONObject jSONObject;
        try {
            ULog.m126181i("walle", "[internal] workEvent send envelope");
            jSONObject = new JSONObject();
            jSONObject.put(C30777bt.f117970aT, C30901a.f119036e);
            context2 = context;
        } catch (Exception e11) {
            e = e11;
            context2 = context;
        }
        try {
            JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context2, jSONObject, m126015d(context), UMServerURL.PATH_ANALYTICS, "i", C30901a.f119036e);
            if (jSONObjectBuildEnvelopeWithExtHeader == null || jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                return;
            }
            ULog.m126181i("walle", "[internal] workEvent send envelope back, result is ok");
        } catch (Exception e12) {
            e = e12;
            UMCrashManager.reportCrash(context2, e);
        }
    }

    /* renamed from: b */
    public static void m126012b(Context context) {
        ULog.m126181i("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            m126020i(context);
        }
    }

    /* renamed from: c */
    public static void m126014c(Context context) {
        ULog.m126181i("walle", "[internal] begin by stateful--->>>");
        if (context == null || !UMEnvelopeBuild.getTransmissionSendFlag()) {
            return;
        }
        m126020i(context);
    }

    /* renamed from: j */
    private static JSONArray m126021j(Context context) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        JSONArray jSONArray = null;
        if (context == null) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
            if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null || runningServices.isEmpty()) {
                return null;
            }
            for (int i11 = 0; i11 < runningServices.size(); i11++) {
                if (runningServices.get(i11) != null && runningServices.get(i11).service != null && runningServices.get(i11).service.getClassName() != null && runningServices.get(i11).service.getPackageName() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("sn", runningServices.get(i11).service.getClassName().toString());
                        jSONObject.put("pn", runningServices.get(i11).service.getPackageName().toString());
                        if (jSONArray == null) {
                            jSONArray = new JSONArray();
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
            }
            if (jSONArray == null) {
                return jSONArray;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject2.put(SpeechInfo.IS_LAST_SENTENCE, jSONArray);
            } catch (JSONException unused2) {
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("sers", jSONObject2);
            } catch (JSONException unused3) {
            }
            JSONArray jSONArray2 = new JSONArray();
            try {
                jSONArray2.put(jSONObject3);
                return jSONArray2;
            } catch (Throwable th2) {
                th = th2;
                jSONArray = jSONArray2;
                UMCrashManager.reportCrash(context, th);
                return jSONArray;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: d */
    public static JSONObject m126015d(Context context) {
        JSONObject jSONObjectM126011b;
        JSONArray jSONArrayM126018g;
        JSONObject jSONObjectM126007a;
        JSONArray jSONArrayM126022k;
        JSONArray jSONArrayM126021j;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                if (FieldManager.allow(C30965d.f119412L) && (jSONArrayM126021j = m126021j(applicationContext)) != null && jSONArrayM126021j.length() > 0) {
                    jSONObject2.put("rs", jSONArrayM126021j);
                }
            } catch (Exception e11) {
                UMCrashManager.reportCrash(applicationContext, e11);
            }
            try {
                if (FieldManager.allow(C30965d.f119444aq) && (jSONArrayM126022k = m126022k(applicationContext)) != null && jSONArrayM126022k.length() > 0) {
                    jSONObject2.put("by", jSONArrayM126022k);
                }
            } catch (Exception e12) {
                UMCrashManager.reportCrash(applicationContext, e12);
            }
            try {
                m126009a(applicationContext, jSONObject2);
            } catch (Exception e13) {
                UMCrashManager.reportCrash(applicationContext, e13);
            }
            try {
                m126013b(applicationContext, jSONObject2);
            } catch (Exception e14) {
                UMCrashManager.reportCrash(applicationContext, e14);
            }
            try {
                if (FieldManager.allow(C30965d.f119445ar) && (jSONObjectM126007a = m126007a()) != null && jSONObjectM126007a.length() > 0) {
                    jSONObject2.put("build", jSONObjectM126007a);
                }
            } catch (Exception e15) {
                UMCrashManager.reportCrash(applicationContext, e15);
            }
            try {
                JSONObject jSONObjectM126016e = m126016e(applicationContext);
                if (jSONObjectM126016e != null && jSONObjectM126016e.length() > 0) {
                    jSONObject2.put("scr", jSONObjectM126016e);
                }
            } catch (Exception e16) {
                UMCrashManager.reportCrash(applicationContext, e16);
            }
            try {
                JSONObject jSONObjectM126017f = m126017f(applicationContext);
                if (jSONObjectM126017f != null && jSONObjectM126017f.length() > 0) {
                    jSONObject2.put("sinfo", jSONObjectM126017f);
                }
            } catch (Exception e17) {
                UMCrashManager.reportCrash(applicationContext, e17);
            }
            try {
                if (UMConfigure.shouldCollectApl()) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "shouldCollectApl switch is on.");
                    if (FieldManager.allow(C30965d.f119436ai) && (jSONArrayM126018g = m126018g(applicationContext)) != null && jSONArrayM126018g.length() > 0) {
                        jSONObject2.put("appls", jSONArrayM126018g);
                    }
                } else {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "shouldCollectApl switch is off.");
                }
            } catch (Exception e18) {
                UMCrashManager.reportCrash(applicationContext, e18);
            }
            try {
                JSONObject jSONObjectM126019h = m126019h(applicationContext);
                if (jSONObjectM126019h != null && jSONObjectM126019h.length() > 0) {
                    jSONObject2.put("mem", jSONObjectM126019h);
                }
            } catch (Exception e19) {
                UMCrashManager.reportCrash(applicationContext, e19);
            }
            try {
                if (FieldManager.allow(C30965d.f119446as) && (jSONObjectM126011b = m126011b()) != null && jSONObjectM126011b.length() > 0) {
                    jSONObject2.put(C30777bt.f118049w, jSONObjectM126011b);
                }
            } catch (Exception unused) {
            }
            try {
                jSONObject.put(C30777bt.f117951aA, jSONObject2);
            } catch (JSONException e21) {
                UMCrashManager.reportCrash(applicationContext, e21);
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    public static JSONObject m126016e(Context context) {
        DisplayMetrics displayMetrics;
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            try {
                jSONObject.put("a_st_h", C30908a.m126031c(context));
                jSONObject.put("a_nav_h", C30908a.m126034d(context));
                if (context.getResources() != null && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
                    jSONObject.put("a_den", displayMetrics.density);
                    jSONObject.put("a_dpi", displayMetrics.densityDpi);
                    return jSONObject;
                }
            } catch (Exception e11) {
                UMCrashManager.reportCrash(context, e11);
            }
        }
        return jSONObject;
    }

    /* renamed from: f */
    public static JSONObject m126017f(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            try {
                jSONObject.put("a_fit", C30908a.m126026a(applicationContext, packageName));
                jSONObject.put("a_alut", C30908a.m126028b(applicationContext, packageName));
                jSONObject.put("a_c", C30908a.m126033c(applicationContext, packageName));
                jSONObject.put("a_uid", C30908a.m126035d(applicationContext, packageName));
                if (C30908a.m126027a()) {
                    jSONObject.put("a_root", 1);
                } else {
                    jSONObject.put("a_root", 0);
                }
                jSONObject.put("tf", C30908a.m126029b());
                jSONObject.put("s_fs", C30908a.m126025a(applicationContext));
                jSONObject.put("a_meid", DeviceConfig.getMeid(applicationContext));
                jSONObject.put("a_imsi", DeviceConfig.getImsi(applicationContext));
                jSONObject.put("st", C30908a.m126032c());
                String simICCID = DeviceConfig.getSimICCID(applicationContext);
                if (!TextUtils.isEmpty(simICCID)) {
                    try {
                        jSONObject.put("a_iccid", simICCID);
                    } catch (Exception unused) {
                    }
                }
                String secondSimIMEi = DeviceConfig.getSecondSimIMEi(applicationContext);
                if (!TextUtils.isEmpty(secondSimIMEi)) {
                    try {
                        jSONObject.put("a_simei", secondSimIMEi);
                    } catch (Exception unused2) {
                    }
                }
                jSONObject.put(AdvanceSetting.HEAD_UP_NOTIFICATION, C30908a.m126036d());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e11) {
                UMCrashManager.reportCrash(applicationContext, e11);
            }
        }
        return jSONObject;
    }

    /* renamed from: g */
    public static JSONArray m126018g(Context context) {
        Context applicationContext;
        List<C30908a.a> listM126039f;
        JSONArray jSONArray = new JSONArray();
        if (context != null && (listM126039f = C30908a.m126039f((applicationContext = context.getApplicationContext()))) != null && !listM126039f.isEmpty()) {
            for (C30908a.a aVar : listM126039f) {
                if (aVar != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_pn", aVar.f119082a);
                        jSONObject.put("a_la", aVar.f119083b);
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception e11) {
                        UMCrashManager.reportCrash(applicationContext, e11);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: h */
    public static JSONObject m126019h(Context context) {
        Context applicationContext;
        ActivityManager.MemoryInfo memoryInfoM126040g;
        JSONObject jSONObject = new JSONObject();
        if (context != null && (memoryInfoM126040g = C30908a.m126040g((applicationContext = context.getApplicationContext()))) != null) {
            try {
                jSONObject.put("t", memoryInfoM126040g.totalMem);
                jSONObject.put(C39598f.f143720f, memoryInfoM126040g.availMem);
                jSONObject.put("ts", System.currentTimeMillis());
                return jSONObject;
            } catch (Exception e11) {
                UMCrashManager.reportCrash(applicationContext, e11);
            }
        }
        return jSONObject;
    }

    /* renamed from: i */
    private static void m126020i(Context context) {
        Context context2;
        try {
            if (UMEnvelopeBuild.isReadyBuild(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                context2 = context;
                try {
                    UMWorkDispatch.sendEvent(context2, 32769, C30902b.m125986a(context).m125987a(), null, 5000L);
                } catch (Throwable th2) {
                    th = th2;
                    UMCrashManager.reportCrash(context2, th);
                }
            } else {
                context2 = context;
            }
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 冷启动：5秒后触发2号数据仓遗留信封检查动作。");
            Context context3 = context2;
            try {
                UMWorkDispatch.sendEvent(context3, 32787, C30902b.m125986a(context2).m125987a(), null, 5000L);
            } catch (Throwable th3) {
                th = th3;
                context2 = context3;
                UMCrashManager.reportCrash(context2, th);
            }
        } catch (Throwable th4) {
            th = th4;
            context2 = context;
        }
    }

    /* renamed from: k */
    private static JSONArray m126022k(Context context) {
        JSONArray jSONArray = new JSONArray();
        String strM126061a = C30917j.m126061a(context);
        if (!TextUtils.isEmpty(strM126061a)) {
            try {
                jSONArray.put(new JSONObject(strM126061a));
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }

    /* renamed from: b */
    private static JSONObject m126011b() throws Throwable {
        try {
            C30911d.a aVarM126049a = C30911d.m126049a();
            if (aVarM126049a == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pro", aVarM126049a.f119096a);
                jSONObject.put("pla", aVarM126049a.f119097b);
                jSONObject.put("cpus", aVarM126049a.f119098c);
                jSONObject.put("fea", aVarM126049a.f119099d);
                jSONObject.put(C30761bd.f117864c, aVarM126049a.f119100e);
                jSONObject.put("arc", aVarM126049a.f119101f);
                jSONObject.put("var", aVarM126049a.f119102g);
                jSONObject.put("par", aVarM126049a.f119103h);
                jSONObject.put("rev", aVarM126049a.f119104i);
                jSONObject.put("har", aVarM126049a.f119105j);
                jSONObject.put("rev", aVarM126049a.f119106k);
                jSONObject.put("ser", aVarM126049a.f119107l);
                jSONObject.put("cur_cpu", C30911d.m126052d());
                jSONObject.put("max_cpu", C30911d.m126050b());
                jSONObject.put("min_cpu", C30911d.m126051c());
                jSONObject.put("ts", System.currentTimeMillis());
                return jSONObject;
            } catch (Exception unused) {
                return jSONObject;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m126009a(Context context, JSONObject jSONObject) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getApplicationContext().getPackageManager()) == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        m126010a(jSONObject, "gp", packageManager.hasSystemFeature("android.hardware.location.gps"));
        m126010a(jSONObject, "to", packageManager.hasSystemFeature("android.hardware.touchscreen"));
        m126010a(jSONObject, "mo", packageManager.hasSystemFeature("android.hardware.telephony"));
        m126010a(jSONObject, "ca", packageManager.hasSystemFeature("android.hardware.camera"));
        m126010a(jSONObject, "fl", packageManager.hasSystemFeature("android.hardware.camera.flash"));
    }

    /* renamed from: a */
    private static void m126010a(JSONObject jSONObject, String str, boolean z11) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (z11) {
                jSONObject.put(str, 1);
            } else {
                jSONObject.put(str, 0);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static JSONObject m126007a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("a_pr", Build.PRODUCT);
            jSONObject.put("a_bl", Build.BOOTLOADER);
            jSONObject.put("a_rv", Build.getRadioVersion());
            jSONObject.put("a_fp", Build.FINGERPRINT);
            jSONObject.put("a_hw", Build.HARDWARE);
            jSONObject.put("a_host", Build.HOST);
            JSONArray jSONArray = new JSONArray();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                if (i12 >= strArr.length) {
                    break;
                }
                jSONArray.put(strArr[i12]);
                i12++;
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("a_s32", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            int i13 = 0;
            while (true) {
                String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
                if (i13 >= strArr2.length) {
                    break;
                }
                jSONArray2.put(strArr2[i13]);
                i13++;
            }
            if (jSONArray2.length() > 0) {
                jSONObject.put("a_s64", jSONArray2);
            }
            JSONArray jSONArray3 = new JSONArray();
            while (true) {
                String[] strArr3 = Build.SUPPORTED_ABIS;
                if (i11 >= strArr3.length) {
                    break;
                }
                jSONArray3.put(strArr3[i11]);
                i11++;
            }
            if (jSONArray3.length() > 0) {
                jSONObject.put("a_sa", jSONArray3);
            }
            jSONObject.put("a_ta", Build.TAGS);
            jSONObject.put("a_uk", "unknown");
            jSONObject.put("a_user", Build.USER);
            jSONObject.put("a_cpu1", Build.CPU_ABI);
            jSONObject.put("a_cpu2", Build.CPU_ABI2);
            jSONObject.put("a_ra", Build.RADIO);
            if (Build.VERSION.SDK_INT >= 23) {
                jSONObject.put("a_bos", Build.VERSION.BASE_OS);
                jSONObject.put("a_pre", Build.VERSION.PREVIEW_SDK_INT);
                jSONObject.put("a_sp", Build.VERSION.SECURITY_PATCH);
            }
            jSONObject.put("a_cn", Build.VERSION.CODENAME);
            jSONObject.put("a_intl", Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    private static void m126013b(Context context, JSONObject jSONObject) {
        if (context != null) {
            String strM126065a = C30918k.m126065a(context);
            if (TextUtils.isEmpty(strM126065a)) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strM126065a);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                if (jSONObject2.has(C30918k.f119119d)) {
                    jSONObject.put(C30918k.f119119d, jSONObject2.opt(C30918k.f119119d));
                }
                if (jSONObject2.has(C30918k.f119118c)) {
                    jSONObject.put(C30918k.f119118c, jSONObject2.opt(C30918k.f119118c));
                }
                if (jSONObject2.has(C30918k.f119117b)) {
                    jSONObject.put(C30918k.f119117b, jSONObject2.opt(C30918k.f119117b));
                }
            } catch (Exception unused) {
            }
        }
    }
}
