package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31873ae {

    /* renamed from: a */
    private static volatile C31873ae f121901a;

    /* renamed from: a */
    private SharedPreferences f121902a;

    /* renamed from: a */
    private ScheduledThreadPoolExecutor f121905a = new ScheduledThreadPoolExecutor(1);

    /* renamed from: a */
    private Map<String, ScheduledFuture> f121904a = new HashMap();

    /* renamed from: a */
    private Object f121903a = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.ae$a */
    public static abstract class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        public abstract String mo128271a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.ae$b */
    public static class b implements Runnable {

        /* renamed from: a */
        a f121910a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(a aVar) {
            this.f121910a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            mo128592a();
            this.f121910a.run();
            mo128593b();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: a */
        public void mo128592a() {
        }

        /* renamed from: b */
        public void mo128593b() {
        }
    }

    /* renamed from: b */
    public boolean m128591b(a aVar, int i11) {
        if (aVar == null || m128583a(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> scheduledFutureSchedule = this.f121905a.schedule(new b(aVar) { // from class: com.xiaomi.push.ae.2
            @Override // com.xiaomi.push.C31873ae.b
            /* renamed from: b */
            public void mo128593b() {
                synchronized (C31873ae.this.f121903a) {
                    C31873ae.this.f121904a.remove(super.f121910a.mo128271a());
                }
            }
        }, i11, TimeUnit.SECONDS);
        synchronized (this.f121903a) {
            this.f121904a.put(aVar.mo128271a(), scheduledFutureSchedule);
        }
        return true;
    }

    private C31873ae(Context context) {
        this.f121902a = context.getSharedPreferences("mipush_extra", 0);
    }

    /* renamed from: a */
    public static C31873ae m128579a(Context context) {
        if (f121901a == null) {
            synchronized (C31873ae.class) {
                try {
                    if (f121901a == null) {
                        f121901a = new C31873ae(context);
                    }
                } finally {
                }
            }
        }
        return f121901a;
    }

    /* renamed from: a */
    public boolean m128587a(a aVar, int i11) {
        return m128588a(aVar, i11, 0);
    }

    /* renamed from: a */
    public boolean m128588a(a aVar, int i11, int i12) {
        return m128589a(aVar, i11, i12, false);
    }

    /* renamed from: a */
    public boolean m128589a(a aVar, int i11, int i12, final boolean z11) {
        if (aVar == null || m128583a(aVar) != null) {
            return false;
        }
        final String strM128581a = m128581a(aVar.mo128271a());
        b bVar = new b(aVar) { // from class: com.xiaomi.push.ae.1
            @Override // com.xiaomi.push.C31873ae.b
            /* renamed from: b */
            public void mo128593b() {
                if (z11) {
                    return;
                }
                C31873ae.this.f121902a.edit().putLong(strM128581a, System.currentTimeMillis()).commit();
            }

            @Override // com.xiaomi.push.C31873ae.b
            /* renamed from: a */
            public void mo128592a() {
                super.mo128592a();
            }
        };
        if (!z11) {
            long jAbs = Math.abs(System.currentTimeMillis() - this.f121902a.getLong(strM128581a, 0L)) / 1000;
            if (jAbs < i11 - i12) {
                i12 = (int) (i11 - jAbs);
            }
        }
        try {
            ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.f121905a.scheduleAtFixedRate(bVar, i12, i11, TimeUnit.SECONDS);
            synchronized (this.f121903a) {
                this.f121904a.put(aVar.mo128271a(), scheduledFutureScheduleAtFixedRate);
            }
            return true;
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return true;
        }
    }

    /* renamed from: a */
    public void m128584a(Runnable runnable) {
        m128585a(runnable, 0);
    }

    /* renamed from: a */
    public void m128585a(Runnable runnable, int i11) {
        this.f121905a.schedule(runnable, i11, TimeUnit.SECONDS);
    }

    /* renamed from: a */
    public boolean m128586a(a aVar) {
        return m128591b(aVar, 0);
    }

    /* renamed from: a */
    private ScheduledFuture m128583a(a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f121903a) {
            scheduledFuture = this.f121904a.get(aVar.mo128271a());
        }
        return scheduledFuture;
    }

    /* renamed from: a */
    public boolean m128590a(String str) {
        synchronized (this.f121903a) {
            try {
                ScheduledFuture scheduledFuture = this.f121904a.get(str);
                if (scheduledFuture == null) {
                    return false;
                }
                this.f121904a.remove(str);
                return scheduledFuture.cancel(false);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private static String m128581a(String str) {
        return "last_job_time" + str;
    }
}
