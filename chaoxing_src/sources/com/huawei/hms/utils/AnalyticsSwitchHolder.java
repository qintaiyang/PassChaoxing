package com.huawei.hms.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.AndroidException;
import com.huawei.hms.stats.C27824a;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.sql.Timestamp;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AnalyticsSwitchHolder {
    public static final int ANALYTICS_DISABLED = 2;
    public static final int ANALYTICS_ENABLED = 1;

    /* renamed from: a */
    private static volatile int f105099a;

    /* renamed from: b */
    private static final Object f105100b = new Object();

    /* renamed from: c */
    private static volatile Long f105101c = 0L;

    /* renamed from: d */
    private static volatile boolean f105102d = false;

    /* renamed from: e */
    private static volatile boolean f105103e = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.utils.AnalyticsSwitchHolder$a */
    public class RunnableC27854a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f105104a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27854a(Context context) {
            this.f105104a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AnalyticsSwitchHolder.m112553f(this.f105104a);
            HMSLog.m112536i("AnalyticsSwitchHolder", "getStateForHmsAnalyticsProvider");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.utils.AnalyticsSwitchHolder$b */
    public class RunnableC27855b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f105105a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27855b(Context context) {
            this.f105105a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HMSLog.m112536i("AnalyticsSwitchHolder", "enter setAnalyticsStateAndTimestamp");
            AnalyticsSwitchHolder.m112553f(this.f105105a);
            HMSLog.m112536i("AnalyticsSwitchHolder", "quit setAnalyticsStateAndTimestamp");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    private static boolean m112549b(Context context) {
        Bundle bundle;
        if (context == null) {
            HMSLog.m112534e("AnalyticsSwitchHolder", "In getBiIsReportSetting, context is null.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                    return bundle.getBoolean("com.huawei.hms.client.bireport.setting");
                }
            } catch (AndroidException unused) {
                HMSLog.m112534e("AnalyticsSwitchHolder", "In getBiIsReportSetting, Failed to read meta data bi report setting.");
            } catch (RuntimeException e11) {
                HMSLog.m112535e("AnalyticsSwitchHolder", "In getBiIsReportSetting, Failed to read meta data bi report setting.", e11);
            }
        }
        HMSLog.m112536i("AnalyticsSwitchHolder", "In getBiIsReportSetting, configuration not found for bi report setting.");
        return false;
    }

    /* renamed from: c */
    private static void m112550c(Context context) {
        f105101c = Long.valueOf(new Timestamp(System.currentTimeMillis()).getTime());
        new Thread(new RunnableC27854a(context), "Thread-getStateForHmsAnalyticsProvider").start();
    }

    /* renamed from: e */
    private static void m112552e(Context context) {
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        if (timestamp.getTime() - f105101c.longValue() < 86400000 || f105101c.longValue() <= 0) {
            return;
        }
        f105101c = Long.valueOf(timestamp.getTime());
        new Thread(new RunnableC27855b(context), "Thread-refreshOobeAnalyticsState").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m112553f(Context context) {
        if (context == null) {
            HMSLog.m112534e("AnalyticsSwitchHolder", "In setAnalyticsState、, context is null.");
            return;
        }
        if (HiAnalyticsUtils.getInstance().getOobeAnalyticsState(context) != 1) {
            synchronized (f105100b) {
                f105099a = 2;
            }
            C27824a.m112475c().m112476a();
            return;
        }
        synchronized (f105100b) {
            f105099a = 1;
        }
        if (HiAnalyticsUtils.getInstance().getInitFlag() || f105102d) {
            return;
        }
        HMSBIInitializer.getInstance(context).initHaSDK();
        f105102d = true;
    }

    public static int getAndRefreshAnalyticsState(Context context) {
        int i11;
        synchronized (f105100b) {
            isAnalyticsDisabled(context);
            i11 = f105099a;
        }
        return i11;
    }

    public static boolean getBiSetting(Context context) {
        Bundle bundle;
        if (context == null) {
            HMSLog.m112534e("AnalyticsSwitchHolder", "In getBiSetting, context is null.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                    return bundle.getBoolean("com.huawei.hms.client.bi.setting");
                }
            } catch (AndroidException unused) {
                HMSLog.m112534e("AnalyticsSwitchHolder", "In getBiSetting, Failed to read meta data bisetting.");
            } catch (RuntimeException e11) {
                HMSLog.m112535e("AnalyticsSwitchHolder", "In getBiSetting, Failed to read meta data bisetting.", e11);
            }
        }
        HMSLog.m112536i("AnalyticsSwitchHolder", "In getBiSetting, configuration not found for bisetting.");
        return false;
    }

    public static boolean isAnalyticsDisabled(Context context) {
        synchronized (f105100b) {
            try {
                if (f105099a == 0) {
                    if (context == null) {
                        return true;
                    }
                    if (m112549b(context)) {
                        HMSLog.m112536i("AnalyticsSwitchHolder", "Builder->biReportSetting :true");
                        f105099a = 1;
                    } else if (getBiSetting(context)) {
                        HMSLog.m112536i("AnalyticsSwitchHolder", "Builder->biSetting :true");
                        f105099a = 2;
                    } else if (m112551d(context)) {
                        f105099a = 1;
                    } else {
                        HMSLog.m112536i("AnalyticsSwitchHolder", "not ChinaROM");
                        f105099a = 3;
                        f105103e = true;
                        m112550c(context);
                    }
                } else if (f105103e) {
                    m112552e(context);
                }
                return f105099a != 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    private static boolean m112551d(Context context) {
        return RegionUtils.isChinaROM(context);
    }
}
