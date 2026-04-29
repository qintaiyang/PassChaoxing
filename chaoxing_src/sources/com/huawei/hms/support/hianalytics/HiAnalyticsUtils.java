package com.huawei.hms.support.hianalytics;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hianalytics.util.HiAnalyticTools;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.hms.stats.C27824a;
import com.huawei.hms.stats.HiAnalyticsOfCpUtils;
import com.huawei.hms.stats.HianalyticsExist;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.AnalyticsSwitchHolder;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HiAnalyticsUtils {

    /* renamed from: c */
    private static final Object f105039c = new Object();

    /* renamed from: d */
    private static final Object f105040d = new Object();

    /* renamed from: e */
    private static HiAnalyticsUtils f105041e;

    /* renamed from: a */
    private int f105042a = 0;

    /* renamed from: b */
    private final boolean f105043b = HianalyticsExist.isHianalyticsExist();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.hianalytics.HiAnalyticsUtils$a */
    public class RunnableC27841a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f105044a;

        /* renamed from: b */
        final /* synthetic */ String f105045b;

        /* renamed from: c */
        final /* synthetic */ Map f105046c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27841a(Context context, String str, Map map) {
            this.f105044a = context;
            this.f105045b = str;
            this.f105046c = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HiAnalyticsUtils.getInstance().onEvent(this.f105044a, this.f105045b, this.f105046c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.hianalytics.HiAnalyticsUtils$b */
    public class RunnableC27842b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f105048a;

        /* renamed from: b */
        final /* synthetic */ String f105049b;

        /* renamed from: c */
        final /* synthetic */ String f105050c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27842b(Context context, String str, String str2) {
            this.f105048a = context;
            this.f105049b = str;
            this.f105050c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HiAnalyticsUtils.getInstance().onEvent2(this.f105048a, this.f105049b, this.f105050c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.hianalytics.HiAnalyticsUtils$c */
    public class RunnableC27843c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f105052a;

        /* renamed from: b */
        final /* synthetic */ String f105053b;

        /* renamed from: c */
        final /* synthetic */ Map f105054c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27843c(Context context, String str, Map map) {
            this.f105052a = context;
            this.f105053b = str;
            this.f105054c = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HiAnalyticsUtils.getInstance().onNewEvent(this.f105052a, this.f105053b, this.f105054c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.hianalytics.HiAnalyticsUtils$d */
    public class RunnableC27844d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f105056a;

        /* renamed from: b */
        final /* synthetic */ String f105057b;

        /* renamed from: c */
        final /* synthetic */ Map f105058c;

        /* renamed from: d */
        final /* synthetic */ int f105059d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27844d(Context context, String str, Map map, int i11) {
            this.f105056a = context;
            this.f105057b = str;
            this.f105058c = map;
            this.f105059d = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HiAnalyticsUtils.getInstance().onNewEvent(this.f105056a, this.f105057b, this.f105058c, this.f105059d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.hianalytics.HiAnalyticsUtils$e */
    public class RunnableC27845e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f105061a;

        /* renamed from: b */
        final /* synthetic */ String f105062b;

        /* renamed from: c */
        final /* synthetic */ Map f105063c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27845e(Context context, String str, Map map) {
            this.f105061a = context;
            this.f105062b = str;
            this.f105063c = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HiAnalyticsUtils.getInstance().onReport(this.f105061a, this.f105062b, this.f105063c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.support.hianalytics.HiAnalyticsUtils$f */
    public class RunnableC27846f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f105065a;

        /* renamed from: b */
        final /* synthetic */ String f105066b;

        /* renamed from: c */
        final /* synthetic */ Map f105067c;

        /* renamed from: d */
        final /* synthetic */ int f105068d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27846f(Context context, String str, Map map, int i11) {
            this.f105065a = context;
            this.f105066b = str;
            this.f105067c = map;
            this.f105068d = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HiAnalyticsUtils.getInstance().onReport(this.f105065a, this.f105066b, this.f105067c, this.f105068d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    private static LinkedHashMap<String, String> m112515a(Map<String, String> map) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* renamed from: b */
    private void m112521b(Context context) {
        synchronized (f105040d) {
            try {
                int i11 = this.f105042a;
                if (i11 < 60) {
                    this.f105042a = i11 + 1;
                } else {
                    this.f105042a = 0;
                    if (this.f105043b) {
                        HiAnalyticsOfCpUtils.onReport(context, 0);
                        HiAnalyticsOfCpUtils.onReport(context, 1);
                    } else {
                        HmsHiAnalyticsUtils.onReport();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void enableLog(Context context) {
        HMSLog.m112536i("HiAnalyticsUtils", "Enable Log");
        if (this.f105043b) {
            HiAnalyticTools.enableLog(context);
        } else {
            HmsHiAnalyticsUtils.enableLog();
        }
    }

    public void onNewEvent(Context context, String str, Map map) {
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map == null || map.isEmpty() || context == null) {
            HMSLog.m112534e("HiAnalyticsUtils", "<onNewEvent> map or context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (m112520a(initFlag, andRefreshAnalyticsState != 2, (Map<?, ?>) map)) {
            m112522b(context, str, map);
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (this.f105043b) {
                HiAnalyticsOfCpUtils.onEvent(context, 0, str, m112515a((Map<String, String>) map));
                HiAnalyticsOfCpUtils.onEvent(context, 1, str, m112515a((Map<String, String>) map));
            } else {
                HmsHiAnalyticsUtils.onEvent(0, str, m112515a((Map<String, String>) map));
                HmsHiAnalyticsUtils.onEvent(1, str, m112515a((Map<String, String>) map));
            }
            m112521b(context);
        }
    }

    public void onReport(Context context, String str, Map map) {
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map == null || map.isEmpty() || context == null) {
            HMSLog.m112534e("HiAnalyticsUtils", "<onReport> map or context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (m112520a(initFlag, andRefreshAnalyticsState != 2, (Map<?, ?>) map)) {
            m112525c(context, str, map);
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (this.f105043b) {
                HiAnalyticsOfCpUtils.onStreamEvent(context, 0, str, m112515a((Map<String, String>) map));
                HiAnalyticsOfCpUtils.onStreamEvent(context, 1, str, m112515a((Map<String, String>) map));
            } else {
                HmsHiAnalyticsUtils.onStreamEvent(0, str, m112515a((Map<String, String>) map));
                HmsHiAnalyticsUtils.onStreamEvent(1, str, m112515a((Map<String, String>) map));
            }
        }
    }

    public static HiAnalyticsUtils getInstance() {
        HiAnalyticsUtils hiAnalyticsUtils;
        synchronized (f105039c) {
            try {
                if (f105041e == null) {
                    f105041e = new HiAnalyticsUtils();
                }
                hiAnalyticsUtils = f105041e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hiAnalyticsUtils;
    }

    public static String versionCodeToName(String str) throws NumberFormatException {
        if (!TextUtils.isEmpty(str) && (str.length() == 8 || str.length() == 9)) {
            try {
                Integer.parseInt(str);
                return Integer.parseInt(str.substring(0, str.length() - 7)) + C3734b.f7400h + Integer.parseInt(str.substring(str.length() - 7, str.length() - 5)) + C3734b.f7400h + Integer.parseInt(str.substring(str.length() - 5, str.length() - 3)) + C3734b.f7400h + Integer.parseInt(str.substring(str.length() - 3));
            } catch (NumberFormatException unused) {
            }
        }
        return "";
    }

    public boolean getInitFlag() {
        return !this.f105043b ? HmsHiAnalyticsUtils.getInitFlag() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }

    public int getOobeAnalyticsState(Context context) throws Settings.SettingNotFoundException {
        if (context == null) {
            return 0;
        }
        int iM112514a = m112514a(context);
        if (iM112514a == 1) {
            return iM112514a;
        }
        Bundle bundle = new Bundle();
        bundle.putString("hms_cp_bundle_key", "content://com.huawei.hms.contentprovider/com.huawei.hms.privacy.HmsAnalyticsStateProvider");
        try {
            Bundle bundleCall = context.getApplicationContext().getContentResolver().call(Uri.parse("content://com.huawei.hms.contentprovider"), "getAnalyticsState", (String) null, bundle);
            if (bundleCall == null) {
                return iM112514a;
            }
            iM112514a = bundleCall.getInt("SWITCH_IS_CHECKED");
            HMSLog.m112536i("HiAnalyticsUtils", "get hms analyticsOobe state " + iM112514a);
            return iM112514a;
        } catch (IllegalArgumentException unused) {
            HMSLog.m112536i("HiAnalyticsUtils", "getOobeAnalyticsState IllegalArgumentException ");
            return iM112514a;
        } catch (SecurityException unused2) {
            HMSLog.m112536i("HiAnalyticsUtils", "getOobeAnalyticsState SecurityException ");
            return iM112514a;
        } catch (Exception unused3) {
            HMSLog.m112536i("HiAnalyticsUtils", "getOobeAnalyticsState Exception ");
            return iM112514a;
        }
    }

    private HiAnalyticsUtils() {
    }

    /* renamed from: c */
    private void m112525c(Context context, String str, Map map) {
        try {
            C27824a.m112475c().m112477a(new RunnableC27845e(context.getApplicationContext(), str, map));
        } catch (Throwable th2) {
            HMSLog.m112534e("HiAnalyticsUtils", "<addOnReportToCache> failed. " + th2.getMessage());
        }
    }

    public boolean hasError(Context context) {
        return AnalyticsSwitchHolder.isAnalyticsDisabled(context);
    }

    public void onBuoyEvent(Context context, String str, String str2) {
        onEvent2(context, str, str2);
    }

    public void onEvent(Context context, String str, Map<String, String> map) {
        boolean z11;
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map != null && !map.isEmpty() && context != null) {
            boolean initFlag = getInitFlag();
            if (andRefreshAnalyticsState != 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (m112520a(initFlag, z11, map)) {
                m112517a(context, str, map);
            }
            if (andRefreshAnalyticsState == 1 && initFlag) {
                if (!this.f105043b) {
                    HmsHiAnalyticsUtils.onEvent(0, str, m112515a(map));
                    HmsHiAnalyticsUtils.onEvent(1, str, m112515a(map));
                } else {
                    HiAnalyticsOfCpUtils.onEvent(context, 0, str, m112515a(map));
                    HiAnalyticsOfCpUtils.onEvent(context, 1, str, m112515a(map));
                }
                m112521b(context);
                return;
            }
            return;
        }
        HMSLog.m112534e("HiAnalyticsUtils", "<onEvent> map or context is null, state: " + andRefreshAnalyticsState);
    }

    public void onEvent2(Context context, String str, String str2) {
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (context == null) {
            HMSLog.m112534e("HiAnalyticsUtils", "<onEvent2> context is null, state: " + andRefreshAnalyticsState);
            return;
        }
        boolean initFlag = getInitFlag();
        if (!initFlag && andRefreshAnalyticsState != 2 && m112519a(str2)) {
            m112516a(context, str, str2);
        }
        if (andRefreshAnalyticsState == 1 && initFlag) {
            if (!this.f105043b) {
                HmsHiAnalyticsUtils.onEvent(context, str, str2);
            } else {
                HiAnalyticsOfCpUtils.onEvent(context, str, str2);
            }
        }
    }

    public void enableLog() {
        HMSLog.m112536i("HiAnalyticsUtils", "Enable Log");
        if (!this.f105043b) {
            HmsHiAnalyticsUtils.enableLog();
        } else {
            HMSLog.m112536i("HiAnalyticsUtils", "cp needs to pass in the context, this method is not supported");
        }
    }

    /* renamed from: a */
    private int m112514a(Context context) throws Settings.SettingNotFoundException {
        int i11 = 0;
        try {
            i11 = Settings.Secure.getInt(context.getContentResolver(), "hw_app_analytics_state");
            HMSLog.m112536i("HiAnalyticsUtils", "getOobeStateForSettings value is " + i11);
            return i11;
        } catch (Settings.SettingNotFoundException e11) {
            HMSLog.m112536i("HiAnalyticsUtils", "Settings.SettingNotFoundException " + e11.getMessage());
            return i11;
        }
    }

    /* renamed from: a */
    private boolean m112520a(boolean z11, boolean z12, Map<?, ?> map) {
        return !z11 && z12 && m112524b(map);
    }

    /* renamed from: b */
    private boolean m112524b(Map<?, ?> map) {
        try {
            Iterator<?> it = map.values().iterator();
            long length = 0;
            while (it.hasNext()) {
                if (it.next() instanceof String) {
                    length += ((String) r3).getBytes(Charset.forName("UTF-8")).length;
                }
            }
            return length <= 512;
        } catch (Throwable th2) {
            HMSLog.m112534e("HiAnalyticsUtils", "<isValidSize map> Exception: " + th2.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    private boolean m112519a(String str) {
        if (str == null) {
            return false;
        }
        try {
            return str.getBytes(Charset.forName("UTF-8")).length <= 512;
        } catch (Throwable th2) {
            HMSLog.m112534e("HiAnalyticsUtils", "<isValidSize String> Exception: " + th2.getMessage());
            return false;
        }
    }

    public void onReport(Context context, String str, Map map, int i11) {
        if (i11 != 0 && i11 != 1) {
            HMSLog.m112534e("HiAnalyticsUtils", "<onReport with type> Data reporting type is not supported");
            return;
        }
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map != null && !map.isEmpty() && context != null) {
            boolean initFlag = getInitFlag();
            if (m112520a(initFlag, andRefreshAnalyticsState != 2, (Map<?, ?>) map)) {
                m112523b(context, str, map, i11);
            }
            if (andRefreshAnalyticsState == 1 && initFlag) {
                if (!this.f105043b) {
                    HmsHiAnalyticsUtils.onStreamEvent(i11, str, m112515a((Map<String, String>) map));
                    return;
                } else {
                    HiAnalyticsOfCpUtils.onStreamEvent(context, i11, str, m112515a((Map<String, String>) map));
                    return;
                }
            }
            return;
        }
        HMSLog.m112534e("HiAnalyticsUtils", "<onReport with type> map or context is null, state: " + andRefreshAnalyticsState);
    }

    /* renamed from: a */
    private void m112517a(Context context, String str, Map<String, String> map) {
        try {
            C27824a.m112475c().m112477a(new RunnableC27841a(context.getApplicationContext(), str, map));
        } catch (Throwable th2) {
            HMSLog.m112534e("HiAnalyticsUtils", "<addOnEventToCache> failed. " + th2.getMessage());
        }
    }

    public void onNewEvent(Context context, String str, Map map, int i11) {
        if (i11 != 0 && i11 != 1) {
            HMSLog.m112534e("HiAnalyticsUtils", "<onNewEvent with type> Data reporting type is not supported");
            return;
        }
        int andRefreshAnalyticsState = AnalyticsSwitchHolder.getAndRefreshAnalyticsState(context);
        if (map != null && !map.isEmpty() && context != null) {
            boolean initFlag = getInitFlag();
            if (m112520a(initFlag, andRefreshAnalyticsState != 2, (Map<?, ?>) map)) {
                m112518a(context, str, map, i11);
            }
            if (andRefreshAnalyticsState == 1 && initFlag) {
                if (!this.f105043b) {
                    HmsHiAnalyticsUtils.onEvent(i11, str, m112515a((Map<String, String>) map));
                } else {
                    HiAnalyticsOfCpUtils.onEvent(context, i11, str, m112515a((Map<String, String>) map));
                }
                m112521b(context);
                return;
            }
            return;
        }
        HMSLog.m112534e("HiAnalyticsUtils", "<onNewEvent with type> map or context is null, state: " + andRefreshAnalyticsState);
    }

    /* renamed from: b */
    private void m112522b(Context context, String str, Map map) {
        try {
            C27824a.m112475c().m112477a(new RunnableC27843c(context.getApplicationContext(), str, map));
        } catch (Throwable th2) {
            HMSLog.m112534e("HiAnalyticsUtils", "<addOnNewEventToCache> failed. " + th2.getMessage());
        }
    }

    /* renamed from: a */
    private void m112516a(Context context, String str, String str2) {
        try {
            C27824a.m112475c().m112477a(new RunnableC27842b(context.getApplicationContext(), str, str2));
        } catch (Throwable th2) {
            HMSLog.m112534e("HiAnalyticsUtils", "<addOnEvent2ToCache> Failed. " + th2.getMessage());
        }
    }

    /* renamed from: b */
    private void m112523b(Context context, String str, Map map, int i11) {
        try {
            C27824a.m112475c().m112477a(new RunnableC27846f(context.getApplicationContext(), str, map, i11));
        } catch (Throwable th2) {
            HMSLog.m112534e("HiAnalyticsUtils", "<addOnReportToCache with type> failed. " + th2.getMessage());
        }
    }

    /* renamed from: a */
    private void m112518a(Context context, String str, Map map, int i11) {
        try {
            C27824a.m112475c().m112477a(new RunnableC27844d(context.getApplicationContext(), str, map, i11));
        } catch (Throwable th2) {
            HMSLog.m112534e("HiAnalyticsUtils", "<addOnNewEventToCache with type> failed. " + th2.getMessage());
        }
    }
}
