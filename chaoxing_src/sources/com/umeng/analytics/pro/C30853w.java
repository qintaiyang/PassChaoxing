package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C30724b;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C30731aa;
import com.umeng.analytics.pro.C30837g;
import com.umeng.analytics.pro.C30841k;
import com.umeng.analytics.pro.C30847q;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C30965d;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30853w implements C30731aa.a {

    /* renamed from: a */
    public static final String f118679a = "session_start_time";

    /* renamed from: b */
    public static final String f118680b = "session_end_time";

    /* renamed from: c */
    public static final String f118681c = "session_id";

    /* renamed from: d */
    public static final String f118682d = "pre_session_id";

    /* renamed from: e */
    public static final String f118683e = "a_start_time";

    /* renamed from: f */
    public static final String f118684f = "a_end_time";

    /* renamed from: g */
    public static final String f118685g = "fg_count";

    /* renamed from: h */
    private static String f118686h = null;

    /* renamed from: i */
    private static Context f118687i = null;

    /* renamed from: j */
    private static boolean f118688j = false;

    /* renamed from: k */
    private static long f118689k = 0;

    /* renamed from: l */
    private static boolean f118690l = true;

    /* renamed from: m */
    private static long f118691m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.w$a */
    public static class a {

        /* renamed from: a */
        private static final C30853w f118692a = new C30853w();

        private a() {
        }
    }

    /* renamed from: a */
    public static C30853w m125803a() {
        return a.f118692a;
    }

    /* renamed from: b */
    public static void m125806b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118687i);
        if (sharedPreferences != null) {
            long j11 = sharedPreferences.getLong(f118685g, 0L);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.putLong(f118685g, j11 + 1);
                editorEdit.commit();
            }
        }
    }

    /* renamed from: c */
    public void m125819c(Context context, Object obj) {
        try {
            if (f118687i == null && context != null) {
                f118687i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            if (sharedPreferences.getLong(f118683e, 0L) == 0) {
                MLog.m126142e("onPause called before onResume");
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + jLongValue);
            editorEdit.putLong(f118684f, jLongValue);
            editorEdit.putLong(f118680b, jLongValue);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private C30853w() {
        C30731aa.m125089a().m125099a(this);
    }

    /* renamed from: a */
    public static long m125802a(Context context) {
        try {
            return PreferenceWrapper.getDefault(context).getLong(f118685g, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: e */
    private String m125808e(Context context) {
        if (f118687i == null && context != null) {
            f118687i = context.getApplicationContext();
        }
        String strM125104d = C30731aa.m125089a().m125104d(f118687i);
        try {
            m125809f(context);
            C30847q.m125714a(f118687i).m125760d((Object) null);
        } catch (Throwable unused) {
        }
        return strM125104d;
    }

    /* renamed from: d */
    private void m125807d(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putLong(f118685g, 0L);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    private void m125809f(Context context) {
        C30847q.m125714a(context).m125755b(context);
        C30847q.m125714a(context).m125759d();
    }

    /* renamed from: a */
    public void m125811a(Context context, long j11) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118687i);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putLong(f118679a, j11);
        editorEdit.commit();
    }

    /* renamed from: b */
    public void m125815b(Context context, Object obj) {
        long jLongValue;
        try {
            if (f118687i == null) {
                f118687i = UMGlobalContext.getAppContext(context);
            }
            if (obj == null) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = ((Long) obj).longValue();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118687i);
            if (sharedPreferences == null) {
                return;
            }
            f118689k = sharedPreferences.getLong(f118684f, 0L);
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime: " + f118689k);
            String string = sharedPreferences.getString(C30836f.f118340aF, "");
            String appVersionName = UMUtils.getAppVersionName(f118687i);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit == null) {
                return;
            }
            if (!TextUtils.isEmpty(string) && !string.equals(appVersionName)) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
                editorEdit.putLong(f118679a, jLongValue);
                editorEdit.commit();
                C30847q.m125714a(f118687i).m125750a((Object) null, true);
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + C30731aa.m125089a().m125103c(f118687i));
                f118688j = true;
                m125810a(f118687i, jLongValue, true);
                return;
            }
            if (C30731aa.m125089a().m125105e(f118687i)) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                f118688j = true;
                editorEdit.putLong(f118679a, jLongValue);
                editorEdit.commit();
                m125810a(f118687i, jLongValue, false);
                return;
            }
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
            f118688j = false;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m125812a(Context context, Object obj) {
        SharedPreferences.Editor editorEdit;
        try {
            if (f118687i == null && context != null) {
                f118687i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118687i);
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                String string = sharedPreferences.getString(C30836f.f118340aF, "");
                String appVersionName = UMUtils.getAppVersionName(f118687i);
                if (TextUtils.isEmpty(string)) {
                    editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                    editorEdit.putString(C30836f.f118340aF, appVersionName);
                    editorEdit.commit();
                } else if (!string.equals(appVersionName)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onStartSessionInternal: upgrade version: " + string + "-> " + appVersionName);
                    int i11 = sharedPreferences.getInt("versioncode", 0);
                    String string2 = sharedPreferences.getString("pre_date", "");
                    String string3 = sharedPreferences.getString("pre_version", "");
                    String string4 = sharedPreferences.getString(C30836f.f118340aF, "");
                    editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                    editorEdit.putString(C30836f.f118340aF, appVersionName);
                    editorEdit.putString("vers_date", string2);
                    editorEdit.putString("vers_pre_version", string3);
                    editorEdit.putString("cur_version", string4);
                    editorEdit.putInt("vers_code", i11);
                    editorEdit.putString("vers_name", string);
                    editorEdit.commit();
                    if (f118690l) {
                        f118690l = false;
                    }
                    if (f118688j) {
                        f118688j = false;
                        m125816b(f118687i, jLongValue, true);
                        m125814b(f118687i, jLongValue);
                        return;
                    }
                    return;
                }
                if (f118688j) {
                    f118688j = false;
                    if (f118690l) {
                        f118690l = false;
                    }
                    f118686h = m125808e(context);
                    MLog.m126136d("创建新会话: " + f118686h);
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "mSessionChanged flag has been set, Start new session: " + f118686h);
                    return;
                }
                f118686h = sharedPreferences.getString("session_id", null);
                editorEdit.putLong(f118683e, jLongValue);
                editorEdit.putLong(f118684f, 0L);
                editorEdit.commit();
                MLog.m126136d("延续上一个会话: " + f118686h);
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Extend current session: " + f118686h);
                if (f118690l) {
                    f118690l = false;
                    if (FieldManager.allow(C30965d.f119405E)) {
                        Context context2 = f118687i;
                        UMWorkDispatch.sendEventEx(context2, C30847q.a.f118622E, CoreProtocol.getInstance(context2), null, 0L);
                    }
                }
                m125809f(context);
                C30847q.m125714a(f118687i).m125751a(false);
            }
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    /* renamed from: c */
    public String m125818c(Context context) {
        try {
            if (f118686h == null) {
                return PreferenceWrapper.getDefault(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f118686h;
    }

    @Deprecated
    /* renamed from: c */
    public String m125817c() {
        return m125818c(f118687i);
    }

    /* renamed from: b */
    public boolean m125816b(Context context, long j11, boolean z11) {
        String strM125096a;
        long j12;
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences != null && (strM125096a = C30731aa.m125089a().m125096a(f118687i)) != null) {
                long j13 = sharedPreferences.getLong(f118683e, 0L);
                long j14 = sharedPreferences.getLong(f118684f, 0L);
                if (j13 <= 0 || j14 != 0) {
                    return false;
                }
                try {
                    if (z11) {
                        j12 = f118689k;
                        if (j12 == 0) {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = " + j11);
                            j12 = j11;
                        } else {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = " + f118689k);
                        }
                        m125819c(f118687i, Long.valueOf(j12));
                    } else {
                        m125819c(f118687i, Long.valueOf(j11));
                        j12 = j11;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (z11) {
                        jSONObject.put(C30837g.d.a.f118449g, j12);
                    } else {
                        jSONObject.put(C30837g.d.a.f118449g, j11);
                    }
                    JSONObject jSONObjectM125033b = C30724b.m125003a().m125033b();
                    if (jSONObjectM125033b != null && jSONObjectM125033b.length() > 0) {
                        jSONObject.put("__sp", jSONObjectM125033b);
                    }
                    JSONObject jSONObjectM125038c = C30724b.m125003a().m125038c();
                    if (jSONObjectM125038c != null && jSONObjectM125038c.length() > 0) {
                        jSONObject.put("__pp", jSONObjectM125038c);
                    }
                    if (FieldManager.allow(C30965d.f119405E)) {
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>*** foregroundCount = " + f118691m);
                        jSONObject.put(C30837g.d.a.f118450h, f118691m);
                        f118691m = 0L;
                    } else {
                        jSONObject.put(C30837g.d.a.f118450h, 0L);
                    }
                    C30841k.m125646a(context).m125665a(strM125096a, jSONObject, C30841k.a.END);
                    C30847q.m125714a(f118687i).m125761e();
                } catch (Throwable unused) {
                }
                return true;
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* renamed from: a */
    public String m125810a(Context context, long j11, boolean z11) {
        String strM125101b = C30731aa.m125089a().m125101b(context);
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + strM125101b);
        if (TextUtils.isEmpty(strM125101b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j11);
            JSONObject jSONObjectM125033b = C30724b.m125003a().m125033b();
            if (jSONObjectM125033b != null && jSONObjectM125033b.length() > 0) {
                jSONObject.put("__sp", jSONObjectM125033b);
            }
            JSONObject jSONObjectM125038c = C30724b.m125003a().m125038c();
            if (jSONObjectM125038c != null && jSONObjectM125038c.length() > 0) {
                jSONObject.put("__pp", jSONObjectM125038c);
            }
            C30841k.m125646a(context).m125665a(strM125101b, jSONObject, C30841k.a.INSTANTSESSIONBEGIN);
            C30847q.m125714a(context).m125750a(jSONObject, z11);
        } catch (Throwable unused) {
        }
        return strM125101b;
    }

    /* renamed from: b */
    public void m125814b(Context context, long j11) {
        if (PreferenceWrapper.getDefault(context) == null) {
            return;
        }
        try {
            C30847q.m125714a(f118687i).m125758c((Object) null);
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    /* renamed from: b */
    public String m125813b() {
        return f118686h;
    }

    @Override // com.umeng.analytics.pro.C30731aa.a
    /* renamed from: a */
    public void mo125107a(String str, String str2, long j11, long j12, long j13) {
        m125804a(f118687i, str2, j11, j12, j13);
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            Context context = f118687i;
            UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.umeng.analytics.pro.C30731aa.a
    /* renamed from: a */
    public void mo125106a(String str, long j11, long j12, long j13) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m125805a(str, j11);
    }

    /* renamed from: a */
    private void m125804a(Context context, String str, long j11, long j12, long j13) {
        if (TextUtils.isEmpty(f118686h)) {
            f118686h = C30731aa.m125089a().m125096a(f118687i);
        }
        if (TextUtils.isEmpty(str) || str.equals(f118686h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C30837g.d.a.f118449g, j12);
            jSONObject.put(C30837g.d.a.f118450h, j13);
            JSONObject jSONObjectM125033b = C30724b.m125003a().m125033b();
            if (jSONObjectM125033b != null && jSONObjectM125033b.length() > 0) {
                jSONObject.put("__sp", jSONObjectM125033b);
            }
            JSONObject jSONObjectM125038c = C30724b.m125003a().m125038c();
            if (jSONObjectM125038c != null && jSONObjectM125038c.length() > 0) {
                jSONObject.put("__pp", jSONObjectM125038c);
            }
            C30841k.m125646a(context).m125665a(f118686h, jSONObject, C30841k.a.END);
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__e", j11);
            C30841k.m125646a(context).m125665a(str, jSONObject2, C30841k.a.BEGIN);
            if (FieldManager.allow(C30965d.f119405E)) {
                f118691m = j13;
                m125807d(context);
                Context context2 = f118687i;
                UMWorkDispatch.sendEventEx(context2, C30847q.a.f118622E, CoreProtocol.getInstance(context2), null, 0L);
            }
        } catch (Exception unused2) {
        }
        f118686h = str;
    }

    /* renamed from: a */
    private void m125805a(String str, long j11) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118687i);
        if (sharedPreferences == null) {
            return;
        }
        long j12 = sharedPreferences.getLong(f118680b, 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j11);
            jSONObject.put(C30837g.d.a.f118449g, j12);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("lat", location[0]);
                jSONObject2.put("lng", location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put(C30837g.d.a.f118447e, jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getUidRxBytes", cls2);
            Method method2 = cls.getMethod("getUidTxBytes", cls2);
            int i11 = f118687i.getApplicationInfo().uid;
            if (i11 == -1) {
                return;
            }
            long jLongValue = ((Long) method.invoke(null, Integer.valueOf(i11))).longValue();
            long jLongValue2 = ((Long) method2.invoke(null, Integer.valueOf(i11))).longValue();
            if (jLongValue > 0 && jLongValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C30836f.f118315H, jLongValue);
                jSONObject3.put(C30836f.f118314G, jLongValue2);
                jSONObject.put(C30837g.d.a.f118446d, jSONObject3);
            }
            C30841k.m125646a(f118687i).m125665a(str, jSONObject, C30841k.a.NEWSESSION);
            C30854x.m125821a(f118687i);
            C30844n.m125693c(f118687i);
        } catch (Throwable unused) {
        }
    }
}
