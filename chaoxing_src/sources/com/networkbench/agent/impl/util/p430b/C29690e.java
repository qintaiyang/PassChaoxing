package com.networkbench.agent.impl.util.p430b;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29690e {

    /* renamed from: c */
    private int f112182c;

    /* renamed from: d */
    private ScheduledFuture<?> f112183d;

    /* renamed from: e */
    private Runnable f112184e;

    /* renamed from: a */
    private final InterfaceC29242e f112180a = C29243f.m117462a();

    /* renamed from: b */
    private ScheduledExecutorService f112181b = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC29689d("Tingyun-Plugin"));

    /* renamed from: f */
    private boolean f112185f = true;

    /* renamed from: a */
    public void m119737a(Runnable runnable, int i11, int i12) {
        if (m119740c()) {
            this.f112180a.mo117454a("scheduler is running, so start return");
            return;
        }
        this.f112182c = i11;
        this.f112184e = runnable;
        ScheduledExecutorService scheduledExecutorService = this.f112181b;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            m119735d();
        }
        this.f112183d = this.f112181b.scheduleAtFixedRate(runnable, i12 * 1000, i11 * 1000, TimeUnit.MILLISECONDS);
        this.f112185f = true;
    }

    /* renamed from: d */
    private void m119735d() {
        this.f112181b = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC29689d("Tingyun-Plugin"));
    }

    /* renamed from: b */
    public void m119739b() {
        ScheduledFuture<?> scheduledFuture = this.f112183d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f112183d = null;
        }
        ScheduledExecutorService scheduledExecutorService = this.f112181b;
        if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
            this.f112181b.shutdown();
        }
        this.f112185f = false;
    }

    /* renamed from: c */
    public boolean m119740c() {
        return this.f112183d != null;
    }

    /* renamed from: a */
    public synchronized boolean m119738a() {
        return this.f112185f;
    }

    /* renamed from: a */
    public void m119736a(Runnable runnable) {
        try {
            ScheduledExecutorService scheduledExecutorService = this.f112181b;
            if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
                return;
            }
            this.f112181b.schedule(runnable, 0L, TimeUnit.SECONDS);
        } catch (Throwable th2) {
            this.f112180a.mo117455a("tickNow error: ", th2);
        }
    }
}
