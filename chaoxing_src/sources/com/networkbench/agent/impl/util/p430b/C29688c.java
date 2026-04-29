package com.networkbench.agent.impl.util.p430b;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29688c {

    /* renamed from: b */
    private static volatile C29688c f112175b;

    /* renamed from: a */
    private ExecutorService f112176a;

    /* renamed from: a */
    public static C29688c m119730a() {
        C29688c c29688c;
        C29688c c29688c2 = f112175b;
        if (c29688c2 != null) {
            return c29688c2;
        }
        synchronized (C29688c.class) {
            try {
                c29688c = f112175b;
                if (c29688c == null) {
                    c29688c = new C29688c();
                    f112175b = c29688c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c29688c;
    }

    /* renamed from: b */
    public synchronized void m119734b() {
        this.f112176a.shutdownNow();
        f112175b = null;
    }

    /* renamed from: c */
    public static synchronized boolean m119731c() {
        return f112175b == null;
    }

    private C29688c() {
        m119732d();
    }

    /* renamed from: d */
    private void m119732d() {
        int i11;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors <= 4) {
            i11 = 2;
        } else {
            i11 = iAvailableProcessors;
        }
        this.f112176a = new ThreadPoolExecutor(i11, i11, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC29689d("Tingyun-GeneralThread"));
    }

    /* renamed from: a */
    public void m119733a(Runnable runnable) {
        try {
            ExecutorService executorService = this.f112176a;
            if (executorService != null) {
                if (executorService.isShutdown() || this.f112176a.isTerminated()) {
                    m119732d();
                }
                this.f112176a.execute(runnable);
            }
        } catch (Throwable unused) {
        }
    }
}
