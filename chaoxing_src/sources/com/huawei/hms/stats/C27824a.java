package com.huawei.hms.stats;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.stats.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27824a {

    /* renamed from: f */
    private static final C27824a f104994f = new C27824a();

    /* renamed from: a */
    private final Object f104995a = new Object();

    /* renamed from: b */
    private boolean f104996b = false;

    /* renamed from: c */
    private final List<Runnable> f104997c = new ArrayList();

    /* renamed from: d */
    private final Handler f104998d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private final Runnable f104999e = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.stats.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HMSLog.m112536i("AnalyticsCacheManager", "Timeout execCacheBi.");
            if (!HiAnalyticsUtils.getInstance().getInitFlag()) {
                C27824a.this.m112476a();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                C27824a.this.m112478b();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* renamed from: a */
    public void m112477a(Runnable runnable) {
        synchronized (this.f104995a) {
            try {
                if (runnable == null) {
                    return;
                }
                if (this.f104996b) {
                    return;
                }
                if (this.f104997c.size() >= 60) {
                    return;
                }
                this.f104997c.add(runnable);
                this.f104998d.removeCallbacks(this.f104999e);
                this.f104998d.postDelayed(this.f104999e, 10000L);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public static C27824a m112475c() {
        return f104994f;
    }

    /* renamed from: b */
    public void m112478b() {
        synchronized (this.f104995a) {
            HMSLog.m112536i("AnalyticsCacheManager", "execCacheBi: cache size: " + this.f104997c.size());
            this.f104996b = true;
            try {
                Iterator<Runnable> it = this.f104997c.iterator();
                while (it.hasNext()) {
                    it.next().run();
                    it.remove();
                }
            } catch (Throwable th2) {
                HMSLog.m112534e("AnalyticsCacheManager", "<execCacheBi> failed. " + th2.getMessage());
                m112476a();
            }
            this.f104996b = false;
        }
    }

    private C27824a() {
    }

    /* renamed from: a */
    public void m112476a() {
        synchronized (this.f104995a) {
            HMSLog.m112536i("AnalyticsCacheManager", "clear AnalyticsCache.");
            this.f104997c.clear();
        }
    }
}
