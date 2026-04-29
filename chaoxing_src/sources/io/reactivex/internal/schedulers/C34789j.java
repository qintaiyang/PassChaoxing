package io.reactivex.internal.schedulers;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p951t.C40111a;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.schedulers.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34789j {

    /* renamed from: a */
    public static final String f131970a = "rx2.purge-enabled";

    /* renamed from: b */
    public static final boolean f131971b;

    /* renamed from: c */
    public static final String f131972c = "rx2.purge-period-seconds";

    /* renamed from: d */
    public static final int f131973d;

    /* renamed from: e */
    public static final AtomicReference<ScheduledExecutorService> f131974e = new AtomicReference<>();

    /* renamed from: f */
    public static final Map<ScheduledThreadPoolExecutor, Object> f131975f = new ConcurrentHashMap();

    /* renamed from: a */
    public static ScheduledExecutorService m138421a(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m138426f(f131971b, scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.schedulers.j$a */
    public static final class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = new ArrayList(C34789j.f131975f.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    C34789j.f131975f.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.j$b */
    public static final class b implements InterfaceC39440o<String, String> {
        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(String str) throws Exception {
            return System.getProperty(str);
        }
    }

    static {
        b bVar = new b();
        boolean zM138422b = m138422b(true, f131970a, true, true, bVar);
        f131971b = zM138422b;
        f131973d = m138423c(zM138422b, f131972c, 1, 1, bVar);
        m138425e();
    }

    /* renamed from: b */
    public static boolean m138422b(boolean z11, String str, boolean z12, boolean z13, InterfaceC39440o<String, String> interfaceC39440o) {
        String strApply;
        if (!z11) {
            return z13;
        }
        try {
            strApply = interfaceC39440o.apply(str);
        } catch (Throwable unused) {
        }
        return strApply == null ? z12 : C40111a.f146200j.equals(strApply);
    }

    /* renamed from: c */
    public static int m138423c(boolean z11, String str, int i11, int i12, InterfaceC39440o<String, String> interfaceC39440o) {
        String strApply;
        if (!z11) {
            return i12;
        }
        try {
            strApply = interfaceC39440o.apply(str);
        } catch (Throwable unused) {
        }
        return strApply == null ? i11 : Integer.parseInt(strApply);
    }

    /* renamed from: d */
    public static void m138424d() {
        ScheduledExecutorService andSet = f131974e.getAndSet(null);
        if (andSet != null) {
            andSet.shutdownNow();
        }
        f131975f.clear();
    }

    /* renamed from: e */
    public static void m138425e() {
        m138427g(f131971b);
    }

    /* renamed from: f */
    public static void m138426f(boolean z11, ScheduledExecutorService scheduledExecutorService) {
        if (z11 && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f131975f.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    /* renamed from: g */
    public static void m138427g(boolean z11) {
        if (!z11) {
            return;
        }
        while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = f131974e;
            ScheduledExecutorService scheduledExecutorService = atomicReference.get();
            if (scheduledExecutorService != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
            if (C0959k.m1530a(atomicReference, scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                a aVar = new a();
                int i11 = f131973d;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(aVar, i11, i11, TimeUnit.SECONDS);
                return;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }

    public C34789j() {
        throw new IllegalStateException("No instances!");
    }
}
