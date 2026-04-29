package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C30724b;
import com.umeng.analytics.C30725c;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBHelper;
import com.umeng.common.C30874b;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.C30927b;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.utils.C30964c;
import com.umeng.commonsdk.utils.C30965d;
import com.umeng.commonsdk.utils.JSONArraySortUtil;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrashUtils;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import l30.C37317b;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30847q {

    /* renamed from: a */
    private static Context f118592a = null;

    /* renamed from: l */
    private static final String f118593l = "first_activate_time";

    /* renamed from: m */
    private static final String f118594m = "ana_is_f";

    /* renamed from: n */
    private static final String f118595n = "thtstart";

    /* renamed from: o */
    private static final String f118596o = "dstk_last_time";

    /* renamed from: p */
    private static final String f118597p = "dstk_cnt";

    /* renamed from: q */
    private static final String f118598q = "gkvc";

    /* renamed from: r */
    private static final String f118599r = "ekvc";

    /* renamed from: t */
    private static final String f118600t = "-1";

    /* renamed from: x */
    private static final String f118601x = "com.umeng.umcrash.UMCrashUtils";

    /* renamed from: y */
    private static Class<?> f118602y;

    /* renamed from: z */
    private static Method f118603z;

    /* renamed from: b */
    private c f118604b;

    /* renamed from: c */
    private SharedPreferences f118605c;

    /* renamed from: d */
    private String f118606d;

    /* renamed from: e */
    private String f118607e;

    /* renamed from: f */
    private int f118608f;

    /* renamed from: g */
    private JSONArray f118609g;

    /* renamed from: h */
    private final int f118610h;

    /* renamed from: i */
    private int f118611i;

    /* renamed from: j */
    private int f118612j;

    /* renamed from: k */
    private long f118613k;

    /* renamed from: s */
    private final long f118614s;

    /* renamed from: u */
    private boolean f118615u;

    /* renamed from: v */
    private boolean f118616v;

    /* renamed from: w */
    private Object f118617w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.q$a */
    public static class a {

        /* renamed from: A */
        public static final int f118618A = 8209;

        /* renamed from: B */
        public static final int f118619B = 8210;

        /* renamed from: C */
        public static final int f118620C = 8211;

        /* renamed from: D */
        public static final int f118621D = 8212;

        /* renamed from: E */
        public static final int f118622E = 8213;

        /* renamed from: F */
        public static final int f118623F = 8214;

        /* renamed from: G */
        public static final int f118624G = 8215;

        /* renamed from: a */
        public static final int f118625a = 4097;

        /* renamed from: b */
        public static final int f118626b = 4098;

        /* renamed from: c */
        public static final int f118627c = 4099;

        /* renamed from: d */
        public static final int f118628d = 4100;

        /* renamed from: e */
        public static final int f118629e = 4101;

        /* renamed from: f */
        public static final int f118630f = 4102;

        /* renamed from: g */
        public static final int f118631g = 4103;

        /* renamed from: h */
        public static final int f118632h = 4104;

        /* renamed from: i */
        public static final int f118633i = 4105;

        /* renamed from: j */
        public static final int f118634j = 4106;

        /* renamed from: k */
        public static final int f118635k = 4352;

        /* renamed from: l */
        public static final int f118636l = 4353;

        /* renamed from: m */
        public static final int f118637m = 4354;

        /* renamed from: n */
        public static final int f118638n = 4355;

        /* renamed from: o */
        public static final int f118639o = 4356;

        /* renamed from: p */
        public static final int f118640p = 4357;

        /* renamed from: q */
        public static final int f118641q = 4358;

        /* renamed from: r */
        public static final int f118642r = 8193;

        /* renamed from: s */
        public static final int f118643s = 8194;

        /* renamed from: t */
        public static final int f118644t = 8195;

        /* renamed from: u */
        public static final int f118645u = 8196;

        /* renamed from: v */
        public static final int f118646v = 8197;

        /* renamed from: w */
        public static final int f118647w = 8199;

        /* renamed from: x */
        public static final int f118648x = 8200;

        /* renamed from: y */
        public static final int f118649y = 8201;

        /* renamed from: z */
        public static final int f118650z = 8208;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.q$b */
    public static class b {

        /* renamed from: a */
        private static final C30847q f118651a = new C30847q();

        private b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.q$d */
    public static class d {

        /* renamed from: a */
        private Map<String, Object> f118658a;

        /* renamed from: b */
        private String f118659b;

        /* renamed from: c */
        private String f118660c;

        /* renamed from: d */
        private long f118661d;

        private d() {
            this.f118658a = null;
            this.f118659b = null;
            this.f118660c = null;
            this.f118661d = 0L;
        }

        /* renamed from: a */
        public Map<String, Object> m125770a() {
            return this.f118658a;
        }

        /* renamed from: b */
        public String m125771b() {
            return this.f118660c;
        }

        /* renamed from: c */
        public String m125772c() {
            return this.f118659b;
        }

        /* renamed from: d */
        public long m125773d() {
            return this.f118661d;
        }

        public d(String str, Map<String, Object> map, String str2, long j11) {
            this.f118658a = map;
            this.f118659b = str;
            this.f118661d = j11;
            this.f118660c = str2;
        }
    }

    /* renamed from: a */
    public static C30847q m125714a(Context context) {
        if (f118592a == null && context != null) {
            f118592a = context.getApplicationContext();
        }
        return b.f118651a;
    }

    /* renamed from: e */
    private void m125726e(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (2050 == jSONObject.getInt("__t")) {
                if (!m125717a(this.f118613k, this.f118611i)) {
                    return;
                } else {
                    this.f118611i++;
                }
            } else if (2049 == jSONObject.getInt("__t")) {
                if (!m125717a(this.f118613k, this.f118612j)) {
                    return;
                } else {
                    this.f118612j++;
                }
            }
            if (AnalyticsConfig.isRealTimeDebugMode()) {
                if (this.f118609g == null) {
                    this.f118609g = new JSONArray();
                }
                this.f118609g.put(jSONObject);
                C30841k.m125646a(f118592a).m125661a(this.f118609g);
                this.f118609g = new JSONArray();
                return;
            }
            if (this.f118609g.length() >= this.f118608f) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** 超过10个事件，事件落库。");
                C30841k.m125646a(f118592a).m125661a(this.f118609g);
                this.f118609g = new JSONArray();
            }
            if (this.f118613k == 0) {
                this.f118613k = System.currentTimeMillis();
            }
            this.f118609g.put(jSONObject);
        } catch (Throwable th2) {
            MLog.m126146e(th2);
        }
    }

    /* renamed from: f */
    private void m125729f(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        try {
            if (!jSONObject.getJSONObject(C30927b.m126121a("header")).has(C30836f.f118342aH)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C30927b.m126121a("analytics")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(C30927b.m126121a("analytics"))) != null && jSONObjectOptJSONObject.length() > 0 && jSONObjectOptJSONObject.has(C30836f.f118387n)) {
                    C30841k.m125646a(f118592a).m125663a(true, false);
                }
                C30841k.m125646a(f118592a).m125667b();
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(C30927b.m126121a("analytics"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C30927b.m126121a("analytics"));
                if (jSONObject2.has(C30836f.f118387n) && (jSONObjectOptJSONObject2 = jSONObject2.getJSONArray(C30836f.f118387n).optJSONObject(0)) != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("id");
                    if (!TextUtils.isEmpty(strOptString)) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: really delete instant session data");
                        C30841k.m125646a(f118592a).m125668b(strOptString);
                    }
                }
            }
            C30841k.m125646a(f118592a).m125667b();
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
            Context context = f118592a;
            UMWorkDispatch.sendEvent(context, a.f118636l, CoreProtocol.getInstance(context), null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private static void m125733h() {
        try {
            f118602y = UMCrashUtils.class;
            Method declaredMethod = UMCrashUtils.class.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
            if (declaredMethod != null) {
                f118603z = declaredMethod;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: o */
    private void m125741o() {
        try {
            this.f118611i = 0;
            this.f118612j = 0;
            this.f118613k = System.currentTimeMillis();
            PreferenceWrapper.getDefault(f118592a).edit().putLong(f118596o, System.currentTimeMillis()).putInt(f118597p, 0).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m125754b() {
    }

    /* renamed from: c */
    public void m125757c() {
        m125755b(f118592a);
        m125759d();
        m125751a(true);
    }

    /* renamed from: d */
    public void m125759d() {
        try {
            if (this.f118609g.length() > 0) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** flushMemoryData: 事件落库。");
                C30841k.m125646a(f118592a).m125661a(this.f118609g);
                this.f118609g = new JSONArray();
            }
            PreferenceWrapper.getDefault(f118592a).edit().putLong(f118595n, this.f118613k).putInt(f118598q, this.f118611i).putInt(f118599r, this.f118612j).commit();
        } catch (Throwable unused) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.q$c */
    public static class c {

        /* renamed from: a */
        private ReportPolicy.ReportStrategy f118652a = null;

        /* renamed from: b */
        private int f118653b = -1;

        /* renamed from: c */
        private int f118654c = -1;

        /* renamed from: d */
        private int f118655d = -1;

        /* renamed from: e */
        private int f118656e = -1;

        /* renamed from: f */
        private ABTest f118657f;

        /* renamed from: a */
        public void m125766a() {
            try {
                int[] iArrM125767a = m125767a(-1, -1);
                this.f118653b = iArrM125767a[0];
                this.f118654c = iArrM125767a[1];
            } catch (Throwable unused) {
            }
        }

        /* renamed from: b */
        public void m125768b() {
            Defcon service = Defcon.getService(C30847q.f118592a);
            if (service.isOpen()) {
                ReportPolicy.ReportStrategy reportStrategy = this.f118652a;
                this.f118652a = ((reportStrategy instanceof ReportPolicy.DefconPolicy) && reportStrategy.isValid()) ? this.f118652a : new ReportPolicy.DefconPolicy(StatTracer.getInstance(C30847q.f118592a), service);
            } else {
                int iM125765a = 0;
                boolean z11 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C30847q.f118592a, "integrated_test", "-1")).intValue() == 1;
                if (UMConfigure.isDebugLog() && z11 && !MLog.DEBUG) {
                    UMLog.mutlInfo(C30842l.f118505K, 3, "\\|", null, null);
                }
                if (MLog.DEBUG && z11) {
                    this.f118652a = new ReportPolicy.DebugPolicy(StatTracer.getInstance(C30847q.f118592a));
                } else if (this.f118657f.isInTest() && "RPT".equals(this.f118657f.getTestName())) {
                    if (this.f118657f.getTestPolicy() == 6) {
                        if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(C30847q.f118592a, "test_report_interval", "-1")).intValue() != -1) {
                            iM125765a = m125765a(90000);
                        } else {
                            iM125765a = this.f118654c;
                            if (iM125765a <= 0) {
                                iM125765a = this.f118656e;
                            }
                        }
                    }
                    this.f118652a = m125764b(this.f118657f.getTestPolicy(), iM125765a);
                } else {
                    int i11 = this.f118655d;
                    int i12 = this.f118656e;
                    int i13 = this.f118653b;
                    if (i13 != -1) {
                        i12 = this.f118654c;
                        i11 = i13;
                    }
                    this.f118652a = m125764b(i11, i12);
                }
            }
            if (UMConfigure.isDebugLog()) {
                try {
                    ReportPolicy.ReportStrategy reportStrategy2 = this.f118652a;
                    if (reportStrategy2 instanceof ReportPolicy.ReportAtLaunch) {
                        UMLog.mutlInfo(C30842l.f118503I, 3, "", null, null);
                        return;
                    }
                    if (reportStrategy2 instanceof ReportPolicy.ReportByInterval) {
                        UMLog.mutlInfo(C30842l.f118504J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) reportStrategy2).getReportInterval() / 1000)});
                    } else if (reportStrategy2 instanceof ReportPolicy.DebugPolicy) {
                        UMLog.mutlInfo(C30842l.f118506L, 3, "", null, null);
                    } else if (reportStrategy2 instanceof ReportPolicy.ReportQuasiRealtime) {
                        String[] strArr = {String.valueOf(((ReportPolicy.ReportQuasiRealtime) reportStrategy2).getReportInterval() / 1000)};
                        UMLog uMLog = UMConfigure.umDebugLog;
                        UMLog.mutlInfo(C30842l.f118507M, 3, "", new String[]{"@"}, strArr);
                    }
                } catch (Throwable unused) {
                }
            }
        }

        public c() {
            this.f118657f = null;
            this.f118657f = ABTest.getService(C30847q.f118592a);
        }

        /* renamed from: c */
        public ReportPolicy.ReportStrategy m125769c() {
            m125768b();
            return this.f118652a;
        }

        /* renamed from: a */
        public int[] m125767a(int i11, int i12) {
            int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C30847q.f118592a, "report_policy", "-1")).intValue();
            int iIntValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C30847q.f118592a, "report_interval", "-1")).intValue();
            if (iIntValue == -1 || !ReportPolicy.isValid(iIntValue)) {
                return new int[]{i11, i12};
            }
            if (6 == iIntValue) {
                if (iIntValue2 == -1 || iIntValue2 < 90 || iIntValue2 > 86400) {
                    iIntValue2 = 90;
                }
                return new int[]{iIntValue, iIntValue2 * 1000};
            }
            if (11 == iIntValue) {
                if (iIntValue2 == -1 || iIntValue2 < 15 || iIntValue2 > 3600) {
                    iIntValue2 = 15;
                }
                return new int[]{iIntValue, iIntValue2 * 1000};
            }
            return new int[]{i11, i12};
        }

        /* renamed from: a */
        public int m125765a(int i11) {
            int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C30847q.f118592a, "test_report_interval", "-1")).intValue();
            return (iIntValue == -1 || iIntValue < 90 || iIntValue > 86400) ? i11 : iIntValue * 1000;
        }

        /* renamed from: b */
        private ReportPolicy.ReportStrategy m125764b(int i11, int i12) {
            if (i11 == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f118652a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            }
            if (i11 == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f118652a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            }
            if (i11 == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f118652a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.getInstance(C30847q.f118592a));
            }
            if (i11 == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f118652a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(C30847q.f118592a);
            }
            if (i11 == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f118652a;
                if (reportStrategy5 instanceof ReportPolicy.ReportByInterval) {
                    ((ReportPolicy.ReportByInterval) reportStrategy5).setReportInterval(i12);
                    return reportStrategy5;
                }
                return new ReportPolicy.ReportByInterval(StatTracer.getInstance(C30847q.f118592a), i12);
            }
            if (i11 == 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f118652a;
                return reportStrategy6 instanceof ReportPolicy.SmartPolicy ? reportStrategy6 : new ReportPolicy.SmartPolicy(StatTracer.getInstance(C30847q.f118592a));
            }
            if (i11 != 11) {
                ReportPolicy.ReportStrategy reportStrategy7 = this.f118652a;
                return reportStrategy7 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy7 : new ReportPolicy.ReportAtLaunch();
            }
            ReportPolicy.ReportStrategy reportStrategy8 = this.f118652a;
            if (reportStrategy8 instanceof ReportPolicy.ReportQuasiRealtime) {
                ((ReportPolicy.ReportQuasiRealtime) reportStrategy8).setReportInterval(i12);
                return reportStrategy8;
            }
            ReportPolicy.ReportQuasiRealtime reportQuasiRealtime = new ReportPolicy.ReportQuasiRealtime();
            reportQuasiRealtime.setReportInterval(i12);
            return reportQuasiRealtime;
        }
    }

    private C30847q() {
        this.f118604b = null;
        this.f118605c = null;
        this.f118606d = null;
        this.f118607e = null;
        this.f118608f = 10;
        this.f118609g = new JSONArray();
        this.f118610h = 5000;
        this.f118611i = 0;
        this.f118612j = 0;
        this.f118613k = 0L;
        this.f118614s = 28800000L;
        this.f118615u = false;
        this.f118616v = false;
        this.f118617w = new Object();
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118592a);
            this.f118613k = sharedPreferences.getLong(f118595n, 0L);
            this.f118611i = sharedPreferences.getInt(f118598q, 0);
            this.f118612j = sharedPreferences.getInt(f118599r, 0);
            this.f118604b = new c();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private void m125721b(JSONObject jSONObject) {
        JSONObject jSONObjectM125675f;
        if (C30841k.m125646a(UMGlobalContext.getAppContext(f118592a)).m125671c() || (jSONObjectM125675f = C30841k.m125646a(UMGlobalContext.getAppContext(f118592a)).m125675f()) == null) {
            return;
        }
        String strOptString = jSONObjectM125675f.optString("__av");
        String strOptString2 = jSONObjectM125675f.optString("__vc");
        try {
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject.put(C30927b.m126121a("app_version"), UMUtils.getAppVersionName(f118592a));
            } else {
                jSONObject.put(C30927b.m126121a("app_version"), strOptString);
            }
            if (TextUtils.isEmpty(strOptString2)) {
                jSONObject.put(C30927b.m126121a("version_code"), UMUtils.getAppVersionCode(f118592a));
            } else {
                jSONObject.put(C30927b.m126121a("version_code"), strOptString2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    private void m125732g(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (jSONObject.getJSONObject(C30927b.m126121a("header")).has(C30836f.f118342aH)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C30927b.m126121a("analytics"))) {
                    if (!jSONObject.getJSONObject(C30927b.m126121a("analytics")).has(C30836f.f118387n)) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> Error, Should not go to this branch.");
                        return;
                    }
                    C30841k.m125646a(f118592a).m125678i();
                    C30841k.m125646a(f118592a).m125677h();
                    C30841k.m125646a(f118592a).m125669b(true, false);
                    C30841k.m125646a(f118592a).m125660a();
                    return;
                }
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(C30927b.m126121a("analytics")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(C30927b.m126121a("analytics"))) != null && jSONObjectOptJSONObject.length() > 0) {
                if (jSONObjectOptJSONObject.has(C30836f.f118387n)) {
                    C30841k.m125646a(f118592a).m125669b(true, false);
                }
                if (jSONObjectOptJSONObject.has("ekv") || jSONObjectOptJSONObject.has(C30836f.f118333Z)) {
                    C30841k.m125646a(f118592a).m125677h();
                }
                if (jSONObjectOptJSONObject.has("error")) {
                    C30841k.m125646a(f118592a).m125678i();
                }
            }
            C30841k.m125646a(f118592a).m125660a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: i */
    private void m125735i() {
        JSONObject jSONObjectM125752b = m125752b(UMEnvelopeBuild.maxDataSpace(f118592a));
        if (jSONObjectM125752b == null || jSONObjectM125752b.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) jSONObjectM125752b.opt("header");
        JSONObject jSONObject2 = (JSONObject) jSONObjectM125752b.opt("content");
        if (f118592a == null || jSONObject == null || jSONObject2 == null) {
            return;
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> constructInstantMessage: request build envelope.");
        JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(f118592a, jSONObject, jSONObject2);
        if (jSONObjectBuildEnvelopeWithExtHeader != null) {
            try {
                if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
                }
            } catch (Throwable unused) {
            }
            if (UMConfigure.isDebugLog()) {
                m125727e(jSONObjectBuildEnvelopeWithExtHeader);
            }
            m125756b((Object) jSONObjectBuildEnvelopeWithExtHeader);
        }
    }

    /* renamed from: j */
    private void m125736j() {
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        JSONObject jSONObjectM125746a = m125746a(UMEnvelopeBuild.maxDataSpace(f118592a));
        if (jSONObjectM125746a == null || jSONObjectM125746a.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) jSONObjectM125746a.opt("header");
        JSONObject jSONObject2 = (JSONObject) jSONObjectM125746a.opt("content");
        Context context = f118592a;
        if (context == null || jSONObject == null || jSONObject2 == null || (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2)) == null) {
            return;
        }
        try {
            if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            m125724d(jSONObjectBuildEnvelopeWithExtHeader);
        }
        m125748a((Object) jSONObjectBuildEnvelopeWithExtHeader);
    }

    /* renamed from: m */
    private String m125739m() {
        String string = "0";
        String strImprintProperty = null;
        try {
            strImprintProperty = UMEnvelopeBuild.imprintProperty(f118592a, "pr_ve", null);
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(strImprintProperty)) {
            string = strImprintProperty;
        } else {
            if (!TextUtils.isEmpty(this.f118606d)) {
                return this.f118606d;
            }
            if (this.f118605c == null) {
                this.f118605c = PreferenceWrapper.getDefault(f118592a);
            }
            String string2 = this.f118605c.getString("pre_version", "");
            String appVersionName = DeviceConfig.getAppVersionName(f118592a);
            if (TextUtils.isEmpty(string2)) {
                this.f118605c.edit().putString("pre_version", "0").putString("cur_version", appVersionName).commit();
            } else {
                string = this.f118605c.getString("cur_version", "");
                if (appVersionName.equals(string)) {
                    string = string2;
                } else {
                    this.f118605c.edit().putString("pre_version", string).putString("cur_version", appVersionName).commit();
                }
            }
        }
        this.f118606d = string;
        return string;
    }

    /* renamed from: n */
    private String m125740n() {
        String strImprintProperty = null;
        try {
            strImprintProperty = UMEnvelopeBuild.imprintProperty(f118592a, "ud_da", null);
            if (TextUtils.isEmpty(strImprintProperty)) {
                if (!TextUtils.isEmpty(this.f118607e)) {
                    return this.f118607e;
                }
                if (this.f118605c == null) {
                    this.f118605c = PreferenceWrapper.getDefault(f118592a);
                }
                String string = this.f118605c.getString("pre_date", "");
                if (TextUtils.isEmpty(string)) {
                    string = new SimpleDateFormat(C37317b.f137893b, Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    this.f118605c.edit().putString("pre_date", string).commit();
                } else {
                    String str = new SimpleDateFormat(C37317b.f137893b, Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (!string.equals(str)) {
                        this.f118605c.edit().putString("pre_date", str).commit();
                        strImprintProperty = str;
                    }
                }
                strImprintProperty = string;
            }
        } catch (Throwable unused) {
        }
        this.f118607e = strImprintProperty;
        return strImprintProperty;
    }

    /* renamed from: q */
    private void m125743q() {
        if (this.f118609g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i11 = 0; i11 < this.f118609g.length(); i11++) {
                try {
                    JSONObject jSONObject = this.f118609g.getJSONObject(i11);
                    if (jSONObject == null || jSONObject.length() <= 0) {
                        jSONArray.put(jSONObject);
                    } else {
                        String strOptString = jSONObject.optString("__i");
                        String str = "-1";
                        if (TextUtils.isEmpty(strOptString) || "-1".equals(strOptString)) {
                            String strM125813b = C30853w.m125803a().m125813b();
                            if (!TextUtils.isEmpty(strM125813b)) {
                                str = strM125813b;
                            }
                            jSONObject.put("__i", str);
                        }
                        jSONArray.put(jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
            this.f118609g = jSONArray;
        }
    }

    /* renamed from: r */
    private void m125744r() {
        Context context;
        SharedPreferences sharedPreferences;
        try {
            if (!m125745s() || (context = f118592a) == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f118593l, 0L) != 0) {
                return;
            }
            sharedPreferences.edit().putLong(f118593l, System.currentTimeMillis()).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: s */
    private boolean m125745s() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f118592a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return false;
            }
            return sharedPreferences.getLong(f118594m, -1L) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    static {
        m125733h();
    }

    /* renamed from: k */
    private JSONObject m125737k() {
        JSONObject jSONObjectM125738l = m125738l();
        if (jSONObjectM125738l != null) {
            try {
                jSONObjectM125738l.put("st", "1");
            } catch (Throwable unused) {
            }
        }
        return jSONObjectM125738l;
    }

    /* renamed from: l */
    private JSONObject m125738l() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
                jSONObject.put(C30927b.m126121a("wrapper_version"), AnalyticsConfig.mWrapperVersion);
                jSONObject.put(C30927b.m126121a("wrapper_type"), AnalyticsConfig.mWrapperType);
            }
            int verticalType = AnalyticsConfig.getVerticalType(f118592a);
            jSONObject.put(C30927b.m126121a(C30836f.f118382i), verticalType);
            String str = "9.8.0";
            if (verticalType == 1) {
                String gameSdkVersion = AnalyticsConfig.getGameSdkVersion(f118592a);
                if (!TextUtils.isEmpty(gameSdkVersion)) {
                    str = gameSdkVersion;
                }
                jSONObject.put(C30927b.m126121a("sdk_version"), str);
            } else {
                jSONObject.put(C30927b.m126121a("sdk_version"), "9.8.0");
            }
            String strMD5 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(f118592a));
            if (!TextUtils.isEmpty(strMD5)) {
                jSONObject.put(C30927b.m126121a("secret"), strMD5);
            }
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(f118592a, "pr_ve", null);
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118592a);
            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(f118592a, C30836f.f118368at, "");
            if (!TextUtils.isEmpty(strImprintProperty2)) {
                if (AnalyticsConfig.CLEAR_EKV_BL) {
                    jSONObject.put(C30927b.m126121a(C30836f.f118370av), "");
                } else {
                    jSONObject.put(C30927b.m126121a(C30836f.f118370av), strImprintProperty2);
                }
            }
            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(f118592a, C30836f.f118369au, "");
            if (!TextUtils.isEmpty(strImprintProperty3)) {
                if (AnalyticsConfig.CLEAR_EKV_WL) {
                    jSONObject.put(C30927b.m126121a(C30836f.f118371aw), "");
                } else {
                    jSONObject.put(C30927b.m126121a(C30836f.f118371aw), strImprintProperty3);
                }
            }
            jSONObject.put(C30927b.m126121a(C30836f.f118362an), "1.0.0");
            if (m125745s()) {
                jSONObject.put(C30927b.m126121a(C30836f.f118364ap), "1");
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong(f118594m, 0L).commit();
                }
            }
            jSONObject.put(C30927b.m126121a(C30836f.f118385l), m125739m());
            jSONObject.put(C30927b.m126121a(C30836f.f118386m), m125740n());
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String str2 = new SimpleDateFormat(C37317b.f137893b, Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(strImprintProperty)) {
                        jSONObject.put(C30927b.m126121a(C30836f.f118385l), sharedPreferences.getString("vers_pre_version", "0"));
                        jSONObject.put(C30927b.m126121a(C30836f.f118386m), sharedPreferences.getString("vers_date", str2));
                    }
                    sharedPreferences.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.getAppVersionName(f118592a)).putString("pre_date", str2).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
            return jSONObject;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: p */
    private boolean m125742p() {
        try {
            if (!TextUtils.isEmpty(C30853w.m125803a().m125813b())) {
                m125755b(f118592a);
            }
            if (this.f118609g.length() <= 0) {
                return false;
            }
            for (int i11 = 0; i11 < this.f118609g.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = this.f118609g.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                    String strOptString = jSONObjectOptJSONObject.optString("__i");
                    if (TextUtils.isEmpty(strOptString) || "-1".equals(strOptString)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: c */
    private void m125722c(JSONObject jSONObject) {
        try {
            if (!C30841k.m125646a(f118592a).m125674e()) {
                JSONObject jSONObjectM125676g = C30841k.m125646a(f118592a).m125676g();
                if (jSONObjectM125676g != null) {
                    String strOptString = jSONObjectM125676g.optString("__av");
                    String strOptString2 = jSONObjectM125676g.optString("__vc");
                    if (TextUtils.isEmpty(strOptString)) {
                        jSONObject.put(C30927b.m126121a("app_version"), UMUtils.getAppVersionName(f118592a));
                    } else {
                        jSONObject.put(C30927b.m126121a("app_version"), strOptString);
                    }
                    if (TextUtils.isEmpty(strOptString2)) {
                        jSONObject.put(C30927b.m126121a("version_code"), UMUtils.getAppVersionCode(f118592a));
                        return;
                    } else {
                        jSONObject.put(C30927b.m126121a("version_code"), strOptString2);
                        return;
                    }
                }
                return;
            }
            jSONObject.put(C30927b.m126121a("app_version"), UMUtils.getAppVersionName(f118592a));
            jSONObject.put(C30927b.m126121a("version_code"), UMUtils.getAppVersionCode(f118592a));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m125747a() {
        if (f118592a != null) {
            synchronized (this.f118617w) {
                try {
                    if (this.f118615u) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> network is now available, rebuild instant session data packet.");
                        Context context = f118592a;
                        UMWorkDispatch.sendEvent(context, a.f118636l, CoreProtocol.getInstance(context), null);
                    }
                } finally {
                }
            }
            synchronized (this.f118617w) {
                try {
                    if (this.f118616v) {
                        Context context2 = f118592a;
                        UMWorkDispatch.sendEvent(context2, a.f118637m, CoreProtocol.getInstance(context2), null);
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: h */
    private void m125734h(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("__ii")) {
                return;
            }
            String strOptString = jSONObject.optString("__ii");
            jSONObject.remove("__ii");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            C30841k.m125646a(f118592a).m125664a(strOptString, obj.toString(), 2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private void m125724d(JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C30927b.m126121a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C30927b.m126121a("analytics"));
                if (jSONObject4.has("ekv")) {
                    str = "channel";
                    jSONObject3.put("ekv", jSONObject4.getJSONArray("ekv"));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m126136d("[埋点验证模式]事件:" + jSONObject3.toString());
                        } else {
                            MLog.m126136d("事件:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                } else {
                    str = "channel";
                }
                if (jSONObject4.has(C30836f.f118333Z)) {
                    jSONObject3.put(C30836f.f118333Z, jSONObject4.getJSONArray(C30836f.f118333Z));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m126136d("[埋点验证模式]游戏事件:" + jSONObject3.toString());
                        } else {
                            MLog.m126136d("游戏事件:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has("error")) {
                    jSONObject3.put("error", jSONObject4.getJSONArray("error"));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m126136d("[埋点验证模式]错误:" + jSONObject3.toString());
                        } else {
                            MLog.m126136d("错误:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C30836f.f118387n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C30836f.f118387n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i11);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            if (jSONObject5.has(C30836f.f118394u)) {
                                jSONObject5.remove(C30836f.f118394u);
                            }
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C30836f.f118387n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m126136d("[埋点验证模式]会话:" + jSONObject3.toString());
                        } else {
                            MLog.m126136d("会话:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C30836f.f118316I)) {
                    jSONObject3.put(C30836f.f118316I, jSONObject4.getJSONObject(C30836f.f118316I));
                }
                if (jSONObject4.has(C30836f.f118319L)) {
                    jSONObject3.put(C30836f.f118319L, jSONObject4.getJSONObject(C30836f.f118319L));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m126136d("[埋点验证模式]账号:" + jSONObject3.toString());
                        } else {
                            MLog.m126136d("账号:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
            } else {
                str = "channel";
            }
            if (jSONObject.has("dplus")) {
                jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
            }
            if (jSONObject.has(C30927b.m126121a("header")) && (jSONObject2 = jSONObject.getJSONObject(C30927b.m126121a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C30927b.m126121a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C30927b.m126121a("sdk_version")));
                }
                if (jSONObject2.has(C30927b.m126121a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C30927b.m126121a("device_id")));
                }
                if (jSONObject2.has(C30927b.m126121a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C30927b.m126121a("device_model")));
                }
                if (jSONObject2.has(C30927b.m126121a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C30927b.m126121a("version_code")));
                }
                if (jSONObject2.has(C30927b.m126121a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C30927b.m126121a("appkey")));
                }
                if (jSONObject2.has(C30927b.m126121a(str))) {
                    jSONObject3.put(str, jSONObject2.getString(C30927b.m126121a(str)));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m126136d("基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th2) {
            MLog.m126146e(th2);
        }
    }

    /* renamed from: b */
    public JSONObject m125752b(long j11) {
        if (TextUtils.isEmpty(C30731aa.m125089a().m125104d(UMGlobalContext.getAppContext(f118592a)))) {
            return null;
        }
        JSONObject jSONObjectM125666b = C30841k.m125646a(UMGlobalContext.getAppContext(f118592a)).m125666b(false);
        String[] strArrM125068a = C30725c.m125068a(f118592a);
        if (strArrM125068a != null && !TextUtils.isEmpty(strArrM125068a[0]) && !TextUtils.isEmpty(strArrM125068a[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(C30836f.f118320M, strArrM125068a[0]);
                jSONObject.put("puid", strArrM125068a[1]);
                if (jSONObject.length() > 0) {
                    jSONObjectM125666b.put(C30836f.f118319L, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int iM125783a = C30850t.m125779a().m125783a(f118592a);
        if (jSONObjectM125666b.length() == 1 && jSONObjectM125666b.optJSONObject(C30836f.f118319L) != null && iM125783a != 3) {
            return null;
        }
        C30850t.m125779a().m125785b(jSONObjectM125666b, f118592a);
        if (jSONObjectM125666b.length() <= 0 && iM125783a != 3) {
            return null;
        }
        JSONObject jSONObjectM125737k = m125737k();
        if (jSONObjectM125737k != null) {
            m125721b(jSONObjectM125737k);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (iM125783a == 3) {
                jSONObject3.put("analytics", new JSONObject());
            } else if (jSONObjectM125666b.length() > 0) {
                jSONObject3.put("analytics", jSONObjectM125666b);
            }
            if (jSONObjectM125737k != null && jSONObjectM125737k.length() > 0) {
                jSONObject2.put("header", jSONObjectM125737k);
            }
            if (jSONObject3.length() > 0) {
                jSONObject2.put("content", jSONObject3);
            }
            return m125720b(jSONObject2, j11);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    /* renamed from: c */
    private boolean m125723c(boolean z11) {
        if (m125745s() || AnalyticsConfig.isRealTimeDebugMode()) {
            return true;
        }
        if (this.f118604b == null) {
            this.f118604b = new c();
        }
        this.f118604b.m125766a();
        ReportPolicy.ReportStrategy reportStrategyM125769c = this.f118604b.m125769c();
        boolean zShouldSendMessage = reportStrategyM125769c.shouldSendMessage(z11);
        if (zShouldSendMessage) {
            if (((reportStrategyM125769c instanceof ReportPolicy.ReportByInterval) || (reportStrategyM125769c instanceof ReportPolicy.DebugPolicy) || (reportStrategyM125769c instanceof ReportPolicy.ReportQuasiRealtime)) && m125742p()) {
                m125759d();
            }
            if ((reportStrategyM125769c instanceof ReportPolicy.DefconPolicy) && m125742p()) {
                m125759d();
            }
            if (UMConfigure.isDebugLog()) {
                MLog.m126136d("数据发送策略 : " + reportStrategyM125769c.getClass().getSimpleName());
            }
        }
        return zShouldSendMessage;
    }

    /* renamed from: a */
    private void m125716a(String str, String str2) {
        Method method;
        Class<?> cls = f118602y;
        if (cls == null || (method = f118603z) == null) {
            return;
        }
        try {
            method.invoke(cls, str, str2);
        } catch (Throwable unused) {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> reflect call setPuidAndProvider method of crash lib failed.");
        }
    }

    /* renamed from: e */
    private void m125727e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C30927b.m126121a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C30927b.m126121a("analytics"));
                if (jSONObject4.has(C30836f.f118387n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C30836f.f118387n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i11);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C30836f.f118387n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.m126136d("本次启动会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C30836f.f118319L)) {
                    jSONObject3.put(C30836f.f118319L, jSONObject4.getJSONObject(C30836f.f118319L));
                    if (jSONObject3.length() > 0) {
                        MLog.m126136d("本次启动账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has(C30927b.m126121a("header")) && jSONObject.has(C30927b.m126121a("header")) && (jSONObject2 = jSONObject.getJSONObject(C30927b.m126121a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C30927b.m126121a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C30927b.m126121a("sdk_version")));
                }
                if (jSONObject2.has(C30927b.m126121a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C30927b.m126121a("device_id")));
                }
                if (jSONObject2.has(C30927b.m126121a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C30927b.m126121a("device_model")));
                }
                if (jSONObject2.has(C30927b.m126121a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C30927b.m126121a("version_code")));
                }
                if (jSONObject2.has(C30927b.m126121a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C30927b.m126121a("appkey")));
                }
                if (jSONObject2.has(C30927b.m126121a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C30927b.m126121a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m126136d("本次启动基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th2) {
            MLog.m126146e(th2);
        }
    }

    /* renamed from: a */
    public void m125749a(Object obj, int i11) {
        if (C30964c.m126499a()) {
            if (i11 != 4357) {
                return;
            }
            try {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> clean db in silent mode.");
                C30840j.m125638a(f118592a);
                C30964c.m126502c(f118592a);
            } catch (Throwable unused) {
            }
        }
        if (AnalyticsConfig.enable) {
            try {
                if (i11 != 4358) {
                    switch (i11) {
                        case 4097:
                            if (UMUtils.isMainProgress(f118592a)) {
                                if (obj != null) {
                                    m125726e(obj);
                                }
                                if ("-1".equals(((JSONObject) obj).optString("__i"))) {
                                    return;
                                }
                                m125751a(false);
                                return;
                            }
                            UMProcessDBHelper.getInstance(f118592a).insertEventsInSubProcess(UMFrUtils.getSubProcessName(f118592a), new JSONArray().put(obj));
                            return;
                        case 4098:
                            if (obj != null) {
                                m125726e(obj);
                            }
                            if ("-1".equals(((JSONObject) obj).optString("__i"))) {
                                return;
                            }
                            m125751a(false);
                            return;
                        case 4099:
                            C30854x.m125821a(f118592a);
                            return;
                        case 4100:
                            C30844n.m125693c(f118592a);
                            return;
                        case 4101:
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNIN");
                            m125750a((Object) null, true);
                            m125731g(obj);
                            return;
                        case 4102:
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNOFF");
                            m125750a((Object) null, true);
                            m125728f(obj);
                            return;
                        case 4103:
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> START_SESSION");
                            C30853w.m125803a().m125812a(f118592a, obj);
                            synchronized (this.f118617w) {
                                this.f118616v = true;
                            }
                            return;
                        case 4104:
                            C30853w.m125803a().m125819c(f118592a, obj);
                            return;
                        case 4105:
                            m125759d();
                            return;
                        case 4106:
                            m125734h(obj);
                            return;
                        default:
                            switch (i11) {
                                case 4352:
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> INSTANT_SESSION_START");
                                    C30853w.m125803a().m125815b(f118592a, obj);
                                    synchronized (this.f118617w) {
                                        this.f118615u = true;
                                    }
                                    return;
                                case a.f118636l /* 4353 */:
                                    m125750a(obj, true);
                                    return;
                                case a.f118637m /* 4354 */:
                                    m125757c();
                                    return;
                                case a.f118638n /* 4355 */:
                                    if (!UMUtils.isMainProgress(f118592a)) {
                                        UMProcessDBHelper.getInstance(f118592a).insertEventsInSubProcess(UMFrUtils.getSubProcessName(f118592a), new JSONArray().put(obj));
                                        return;
                                    } else {
                                        if (obj != null) {
                                            m125726e(obj);
                                            m125759d();
                                            return;
                                        }
                                        return;
                                    }
                                case a.f118639o /* 4356 */:
                                    if (obj == null || f118602y == null || f118603z == null) {
                                        return;
                                    }
                                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_CHANGE_NOTIFY");
                                    String string = "";
                                    String string2 = "";
                                    if (obj instanceof JSONObject) {
                                        JSONObject jSONObject = (JSONObject) obj;
                                        if (jSONObject.has("uid") && jSONObject.has(C30836f.f118320M)) {
                                            string = jSONObject.getString(C30836f.f118320M);
                                            string2 = jSONObject.getString("uid");
                                        }
                                        m125716a(string2, string);
                                        return;
                                    }
                                    return;
                                default:
                                    switch (i11) {
                                        case 8195:
                                            C30724b.m125003a().m125026a(obj);
                                            return;
                                        case a.f118645u /* 8196 */:
                                            C30724b.m125003a().m125060m();
                                            return;
                                        case 8197:
                                            C30724b.m125003a().m125058k();
                                            return;
                                        default:
                                            switch (i11) {
                                                case a.f118647w /* 8199 */:
                                                case 8200:
                                                    C30724b.m125003a().m125036b(obj);
                                                    return;
                                                case a.f118649y /* 8201 */:
                                                    C30724b.m125003a().m125036b((Object) null);
                                                    return;
                                                default:
                                                    switch (i11) {
                                                        case a.f118650z /* 8208 */:
                                                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> receive DELAY_BUILD_ENVELOPE event.");
                                                            Context context = f118592a;
                                                            UMWorkDispatch.sendEvent(context, a.f118618A, CoreProtocol.getInstance(context), null);
                                                            Context context2 = f118592a;
                                                            UMWorkDispatch.sendEvent(context2, a.f118637m, CoreProtocol.getInstance(context2), null);
                                                            return;
                                                        case a.f118618A /* 8209 */:
                                                            m125750a(obj, false);
                                                            return;
                                                        case a.f118619B /* 8210 */:
                                                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> recv BUILD_ENVELOPE_IMMEDIATELY.");
                                                            if (UMUtils.isMainProgress(f118592a) && !(this.f118604b.m125769c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                                                                m125751a(true);
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            switch (i11) {
                                                                case a.f118622E /* 8213 */:
                                                                    if (FieldManager.allow(C30965d.f119405E)) {
                                                                        if (DeviceConfig.getGlobleActivity(f118592a) != null) {
                                                                            C30853w.m125806b(f118592a);
                                                                        }
                                                                        Context context3 = f118592a;
                                                                        UMWorkDispatch.sendEventEx(context3, a.f118622E, CoreProtocol.getInstance(context3), null, 5000L);
                                                                        return;
                                                                    }
                                                                    return;
                                                                case a.f118623F /* 8214 */:
                                                                    if (obj != null && (obj instanceof JSONObject)) {
                                                                        String strOptString = ((JSONObject) obj).optString(AnalyticsConfig.RTD_START_TIME);
                                                                        String strOptString2 = ((JSONObject) obj).optString("period");
                                                                        String strOptString3 = ((JSONObject) obj).optString("debugkey");
                                                                        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                                                                            return;
                                                                        }
                                                                        Context context4 = f118592a;
                                                                        String str = AnalyticsConfig.RTD_SP_FILE;
                                                                        C30874b.m125903a(context4, str, AnalyticsConfig.RTD_START_TIME, strOptString);
                                                                        C30874b.m125903a(f118592a, str, "period", strOptString2);
                                                                        C30874b.m125903a(f118592a, str, "debugkey", strOptString3);
                                                                        return;
                                                                    }
                                                                    return;
                                                                case a.f118624G /* 8215 */:
                                                                    C30874b.m125902a(f118592a, AnalyticsConfig.RTD_SP_FILE);
                                                                    return;
                                                                default:
                                                                    return;
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
                }
                if (obj != null && (obj instanceof JSONObject)) {
                    String strOptString4 = ((JSONObject) obj).optString("pk");
                    Object objOpt = ((JSONObject) obj).opt("pv");
                    if (TextUtils.isEmpty(strOptString4)) {
                        return;
                    }
                    String[] strArrM125068a = C30725c.m125068a(f118592a);
                    if (strArrM125068a != null && !TextUtils.isEmpty(strArrM125068a[0]) && !TextUtils.isEmpty(strArrM125068a[1])) {
                        if (C30836f.f118322O.equals(strOptString4)) {
                            C30725c.m125066a((String) objOpt);
                            return;
                        } else if (C30836f.f118323P.equals(strOptString4)) {
                            C30725c.m125071b((String) objOpt);
                            return;
                        } else {
                            C30725c.m125067a(strOptString4, objOpt);
                            return;
                        }
                    }
                    MLog.m126142e("Please call MobclickAgent.onProfileSignIn() function before set user profile property.");
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: g */
    private void m125731g(Object obj) {
        try {
            m125755b(f118592a);
            m125759d();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString(C30836f.f118320M);
                String string2 = jSONObject.getString("uid");
                long j11 = jSONObject.getLong("ts");
                String[] strArrM125068a = C30725c.m125068a(f118592a);
                if (strArrM125068a != null && string.equals(strArrM125068a[0]) && string2.equals(strArrM125068a[1])) {
                    return;
                }
                C30853w.m125803a().m125811a(f118592a, j11);
                String strM125103c = C30731aa.m125089a().m125103c(f118592a);
                boolean zM125816b = C30853w.m125803a().m125816b(f118592a, j11, false);
                C30725c.m125064a(f118592a, string, string2);
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + strM125103c);
                C30853w.m125803a().m125810a(f118592a, j11, true);
                if (zM125816b) {
                    C30853w.m125803a().m125814b(f118592a, j11);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public long m125762f() {
        SharedPreferences sharedPreferences;
        long jCurrentTimeMillis = 0;
        try {
            Context context = f118592a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return 0L;
            }
            long j11 = sharedPreferences.getLong(f118593l, 0L);
            if (j11 != 0) {
                return j11;
            }
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                sharedPreferences.edit().putLong(f118593l, jCurrentTimeMillis).commit();
                return jCurrentTimeMillis;
            } catch (Throwable unused) {
                return j11;
            }
        } catch (Throwable unused2) {
            return jCurrentTimeMillis;
        }
    }

    /* renamed from: c */
    public void m125758c(Object obj) {
        m125755b(f118592a);
        m125759d();
        if (m125725d(false)) {
            m125736j();
        }
    }

    /* renamed from: f */
    private void m125728f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j11 = jSONObject.getLong("ts");
                m125755b(f118592a);
                m125759d();
                String[] strArrM125068a = C30725c.m125068a(f118592a);
                if (strArrM125068a == null || TextUtils.isEmpty(strArrM125068a[0]) || TextUtils.isEmpty(strArrM125068a[1])) {
                    return;
                }
                C30853w.m125803a().m125811a(f118592a, j11);
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + C30731aa.m125089a().m125103c(f118592a));
                boolean zM125816b = C30853w.m125803a().m125816b(f118592a, j11, false);
                C30725c.m125070b(f118592a);
                C30853w.m125803a().m125810a(f118592a, j11, true);
                if (zM125816b) {
                    C30853w.m125803a().m125814b(f118592a, j11);
                }
            }
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126144e(" Excepthon  in  onProfileSignOff", th2);
            }
        }
    }

    /* renamed from: b */
    private JSONObject m125720b(JSONObject jSONObject, long j11) {
        try {
            if (C30849s.m125777a(jSONObject) <= j11) {
                return jSONObject;
            }
            jSONObject = null;
            C30841k.m125646a(f118592a).m125663a(true, false);
            C30841k.m125646a(f118592a).m125667b();
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: b */
    public JSONObject m125753b(boolean z11) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObjectM125659a = null;
        try {
            jSONObjectM125659a = C30841k.m125646a(f118592a).m125659a(z11);
            if (jSONObjectM125659a == null) {
                jSONObjectM125659a = new JSONObject();
            } else {
                try {
                    boolean zHas = jSONObjectM125659a.has(C30836f.f118387n);
                    jSONObjectM125659a = jSONObjectM125659a;
                    if (zHas) {
                        JSONArray jSONArray3 = jSONObjectM125659a.getJSONArray(C30836f.f118387n);
                        JSONArray jSONArray4 = new JSONArray();
                        int i11 = 0;
                        while (i11 < jSONArray3.length()) {
                            JSONObject jSONObject = (JSONObject) jSONArray3.get(i11);
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C30836f.f118393t);
                            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(C30836f.f118394u);
                            if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 != null) {
                                jSONObject.put(C30836f.f118393t, jSONArrayOptJSONArray2);
                                jSONObject.remove(C30836f.f118394u);
                            }
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                                    arrayList.add((JSONObject) jSONArrayOptJSONArray.get(i12));
                                }
                                for (int i13 = 0; i13 < jSONArrayOptJSONArray2.length(); i13++) {
                                    arrayList.add((JSONObject) jSONArrayOptJSONArray2.get(i13));
                                }
                                JSONArraySortUtil jSONArraySortUtil = new JSONArraySortUtil();
                                jSONArraySortUtil.setCompareKey(C30836f.f118397x);
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray5 = new JSONArray();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    jSONArray5.put((JSONObject) it.next());
                                }
                                jSONObject.put(C30836f.f118393t, jSONArray5);
                                jSONObject.remove(C30836f.f118394u);
                            }
                            if (jSONObject.has(C30836f.f118393t)) {
                                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(C30836f.f118393t);
                                int i14 = 0;
                                while (i14 < jSONArrayOptJSONArray3.length()) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i14);
                                    if (jSONObject2.has(C30836f.f118397x)) {
                                        jSONArray2 = jSONArray3;
                                        jSONObject2.put("ts", jSONObject2.getLong(C30836f.f118397x));
                                        jSONObject2.remove(C30836f.f118397x);
                                    } else {
                                        jSONArray2 = jSONArray3;
                                    }
                                    i14++;
                                    jSONArray3 = jSONArray2;
                                }
                                jSONArray = jSONArray3;
                                jSONObject.put(C30836f.f118393t, jSONArrayOptJSONArray3);
                                jSONObject.put(C30836f.f118399z, jSONArrayOptJSONArray3.length());
                            } else {
                                jSONArray = jSONArray3;
                                jSONObject.put(C30836f.f118399z, 0);
                            }
                            jSONArray4.put(jSONObject);
                            i11++;
                            jSONArray3 = jSONArray;
                        }
                        jSONObjectM125659a.put(C30836f.f118387n, jSONArray4);
                        jSONObjectM125659a = jSONObjectM125659a;
                    }
                } catch (Exception e11) {
                    MLog.m126142e("merge pages error");
                    e11.printStackTrace();
                    jSONObjectM125659a = jSONObjectM125659a;
                }
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f118592a);
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObjectM125659a.put("userlevel", string);
                }
            }
            String[] strArrM125068a = C30725c.m125068a(f118592a);
            if (strArrM125068a != null && !TextUtils.isEmpty(strArrM125068a[0]) && !TextUtils.isEmpty(strArrM125068a[1])) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C30836f.f118320M, strArrM125068a[0]);
                jSONObject3.put("puid", strArrM125068a[1]);
                if (jSONObject3.length() > 0) {
                    JSONObject jSONObject4 = new JSONObject();
                    String strM125063a = C30725c.m125063a();
                    if (strM125063a != null) {
                        jSONObject4.put(C30836f.f118322O, strM125063a);
                    }
                    String strM125069b = C30725c.m125069b();
                    if (strM125069b != null) {
                        jSONObject4.put(C30836f.f118323P, strM125069b);
                    }
                    Map<String, Object> mapM125072c = C30725c.m125072c(f118592a);
                    if (mapM125072c != null && mapM125072c.size() > 0) {
                        for (String str : mapM125072c.keySet()) {
                            jSONObject4.put(str, mapM125072c.get(str));
                        }
                    }
                    if (jSONObject4.length() > 0) {
                        jSONObject3.put("up", jSONObject4);
                    }
                    jSONObjectM125659a.put(C30836f.f118319L, jSONObject3);
                }
            }
            if (ABTest.getService(f118592a).isInTest()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(ABTest.getService(f118592a).getTestName(), ABTest.getService(f118592a).getGroupInfo());
                jSONObjectM125659a.put(C30836f.f118318K, jSONObject5);
            }
            C30850t.m125779a().m125784a(jSONObjectM125659a, f118592a);
        } catch (Throwable unused) {
        }
        return jSONObjectM125659a;
    }

    /* renamed from: e */
    public void m125761e() {
        if (m125725d(false)) {
            m125736j();
        }
    }

    /* renamed from: d */
    public void m125760d(Object obj) {
        m125744r();
        m125739m();
        m125740n();
        m125751a(true);
    }

    /* renamed from: d */
    private boolean m125725d(boolean z11) {
        if (this.f118604b == null) {
            this.f118604b = new c();
        }
        ReportPolicy.ReportStrategy reportStrategyM125769c = this.f118604b.m125769c();
        if (!(reportStrategyM125769c instanceof ReportPolicy.DefconPolicy)) {
            return true;
        }
        if (z11) {
            return ((ReportPolicy.DefconPolicy) reportStrategyM125769c).shouldSendMessageByInstant();
        }
        return reportStrategyM125769c.shouldSendMessage(false);
    }

    /* renamed from: b */
    public void m125756b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (jSONObject.has("exception")) {
                        if (101 == jSONObject.getInt("exception")) {
                            return;
                        }
                        m125729f(jSONObject);
                        return;
                    }
                    m125729f(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public void m125755b(Context context) {
        try {
            C30841k.m125646a(context).m125673d();
            m125743q();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m125751a(boolean z11) {
        if (m125723c(z11)) {
            if (!(this.f118604b.m125769c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                if (UMEnvelopeBuild.isReadyBuild(f118592a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> constructMessage()");
                    m125736j();
                    return;
                }
                return;
            }
            if (z11) {
                if (UMEnvelopeBuild.isOnline(f118592a)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> send session start in policy ReportQuasiRealtime.");
                    m125736j();
                    return;
                }
                return;
            }
            if (UMEnvelopeBuild.isReadyBuild(f118592a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> send normal data in policy ReportQuasiRealtime.");
                m125736j();
            }
        }
    }

    /* renamed from: a */
    private boolean m125718a(JSONArray jSONArray) {
        int length = jSONArray.length();
        List listAsList = Arrays.asList("$$_onUMengEnterForeground", "$$_onUMengEnterBackground", "$$_onUMengEnterForegroundInitError");
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i12);
                if (jSONObjectOptJSONObject != null && listAsList.contains(jSONObjectOptJSONObject.optString("id"))) {
                    i11++;
                }
            } catch (Throwable unused) {
            }
        }
        return i11 >= length;
    }

    /* renamed from: a */
    private boolean m125719a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ekv");
        int length = jSONArrayOptJSONArray.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                Iterator itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray((String) itKeys.next());
                    if (jSONArrayOptJSONArray2 != null && m125718a(jSONArrayOptJSONArray2)) {
                        i11++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return i11 >= length;
    }

    /* renamed from: a */
    public JSONObject m125746a(long j11) {
        if (TextUtils.isEmpty(C30731aa.m125089a().m125104d(f118592a))) {
            return null;
        }
        JSONObject jSONObjectM125753b = m125753b(false);
        int iM125783a = C30850t.m125779a().m125783a(f118592a);
        if (jSONObjectM125753b.length() > 0) {
            if (jSONObjectM125753b.length() == 1) {
                if (jSONObjectM125753b.optJSONObject(C30836f.f118319L) != null && iM125783a != 3) {
                    return null;
                }
                if (!TextUtils.isEmpty(jSONObjectM125753b.optString("userlevel")) && iM125783a != 3) {
                    return null;
                }
            } else if (jSONObjectM125753b.length() == 2 && jSONObjectM125753b.optJSONObject(C30836f.f118319L) != null && !TextUtils.isEmpty(jSONObjectM125753b.optString("userlevel")) && iM125783a != 3) {
                return null;
            }
            String strOptString = jSONObjectM125753b.optString(C30836f.f118387n);
            String strOptString2 = jSONObjectM125753b.optString(C30836f.f118333Z);
            String strOptString3 = jSONObjectM125753b.optString("ekv");
            if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && m125719a(jSONObjectM125753b)) {
                return null;
            }
        } else if (iM125783a != 3) {
            return null;
        }
        JSONObject jSONObjectM125738l = m125738l();
        if (jSONObjectM125738l != null) {
            m125722c(jSONObjectM125738l);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (iM125783a == 3) {
                jSONObject2.put("analytics", new JSONObject());
            } else if (jSONObjectM125753b.length() > 0) {
                jSONObject2.put("analytics", jSONObjectM125753b);
            }
            if (jSONObjectM125738l != null && jSONObjectM125738l.length() > 0) {
                jSONObject.put("header", jSONObjectM125738l);
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("content", jSONObject2);
            }
            return m125715a(jSONObject, j11);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    private JSONObject m125715a(JSONObject jSONObject, long j11) {
        try {
            if (C30849s.m125777a(jSONObject) <= j11) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("header");
            jSONObject2.put(C30836f.f118342aH, C30849s.m125777a(jSONObject));
            jSONObject.put("header", jSONObject2);
            return C30849s.m125778a(f118592a, j11, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    private boolean m125717a(long j11, int i11) {
        if (j11 == 0) {
            return true;
        }
        if (System.currentTimeMillis() - j11 <= 28800000) {
            return i11 < 5000;
        }
        m125741o();
        return true;
    }

    /* renamed from: a */
    public void m125748a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (jSONObject.has("exception")) {
                        if (101 == jSONObject.getInt("exception")) {
                            return;
                        }
                        m125732g(jSONObject);
                        return;
                    }
                    m125732g(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m125750a(Object obj, boolean z11) {
        if (z11) {
            if (m125725d(true)) {
                m125735i();
            }
        } else if (UMEnvelopeBuild.isOnline(f118592a) && m125725d(true)) {
            m125735i();
        }
    }
}
