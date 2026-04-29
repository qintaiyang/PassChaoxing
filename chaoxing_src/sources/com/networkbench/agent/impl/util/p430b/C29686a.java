package com.networkbench.agent.impl.util.p430b;

import com.networkbench.agent.impl.util.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29686a {

    /* renamed from: a */
    private static final String f112171a = "NBSAgent.NBSSingleThreadExecutor";

    /* renamed from: b */
    private static C29686a f112172b = new C29686a();

    /* renamed from: c */
    private static C29686a f112173c = new C29686a();

    /* renamed from: d */
    private ExecutorService f112174d;

    /* renamed from: a */
    public static synchronized C29686a m119724a() {
        try {
            C29686a c29686a = f112172b;
            if (c29686a.f112174d == null) {
                c29686a.m119727e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f112172b;
    }

    /* renamed from: c */
    public synchronized void m119729c() {
        this.f112174d.shutdownNow();
    }

    /* renamed from: b */
    public static synchronized C29686a m119725b() {
        try {
            C29686a c29686a = f112173c;
            if (c29686a.f112174d == null) {
                c29686a.m119727e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f112173c;
    }

    /* renamed from: d */
    public static synchronized boolean m119726d() {
        return f112172b == null;
    }

    /* renamed from: e */
    private void m119727e() {
        this.f112174d = Executors.newFixedThreadPool(1, new ThreadFactoryC29689d("Tingyun-SingleThread"));
    }

    private C29686a() {
        try {
            m119727e();
        } catch (Throwable th2) {
            Logger.error(f112171a, "init NBSSingleThreadExecutor failed", th2);
        }
    }

    /* renamed from: a */
    public void m119728a(Runnable runnable) {
        try {
            ExecutorService executorService = this.f112174d;
            if (executorService != null) {
                if (executorService.isShutdown() || this.f112174d.isTerminated()) {
                    m119727e();
                }
                this.f112174d.execute(runnable);
            }
        } catch (Throwable unused) {
        }
    }
}
