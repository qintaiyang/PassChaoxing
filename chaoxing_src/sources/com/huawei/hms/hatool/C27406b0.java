package com.huawei.hms.hatool;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27406b0 {

    /* renamed from: b */
    private static C27406b0 f103188b;

    /* renamed from: c */
    private static C27406b0 f103189c;

    /* renamed from: d */
    private static C27406b0 f103190d;

    /* renamed from: a */
    private ThreadPoolExecutor f103191a = new ThreadPoolExecutor(0, 1, 60000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5000), new b());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.hatool.b0$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private Runnable f103192a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Runnable runnable) {
            this.f103192a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Runnable runnable = this.f103192a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    C27460v.m110478e("hmsSdk", "InnerTask : Exception has happened,From internal operations!");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hatool.b0$b */
    public static class b implements ThreadFactory {

        /* renamed from: d */
        private static final AtomicInteger f103193d = new AtomicInteger(1);

        /* renamed from: a */
        private final ThreadGroup f103194a;

        /* renamed from: b */
        private final AtomicInteger f103195b = new AtomicInteger(1);

        /* renamed from: c */
        private final String f103196c;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(this.f103194a, runnable, this.f103196c + this.f103195b.getAndIncrement(), 0L);
        }

        public b() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.f103194a = threadGroup;
            this.f103196c = "FormalHASDK-base-" + f103193d.getAndIncrement();
        }
    }

    /* renamed from: a */
    public static C27406b0 m110129a() {
        return f103190d;
    }

    static {
        new C27406b0();
        new C27406b0();
        f103188b = new C27406b0();
        f103189c = new C27406b0();
        f103190d = new C27406b0();
    }

    /* renamed from: b */
    public static C27406b0 m110130b() {
        return f103189c;
    }

    /* renamed from: c */
    public static C27406b0 m110131c() {
        return f103188b;
    }

    /* renamed from: a */
    public void m110132a(InterfaceRunnableC27420g interfaceRunnableC27420g) {
        try {
            this.f103191a.execute(new a(interfaceRunnableC27420g));
        } catch (RejectedExecutionException unused) {
            C27460v.m110478e("hmsSdk", "addToQueue() Exception has happened!Form rejected execution");
        }
    }

    private C27406b0() {
    }
}
