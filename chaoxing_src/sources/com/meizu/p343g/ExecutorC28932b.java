package com.meizu.p343g;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ExecutorC28932b implements Executor {

    /* renamed from: a */
    private final ThreadPoolExecutor f108871a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.g.b$b */
    public static class b {

        /* renamed from: a */
        private static ExecutorC28932b f108872a = new ExecutorC28932b();
    }

    private ExecutorC28932b() {
        this.f108871a = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new C28934d().m115678a((Integer) 10).m115679a("message-pool-%d").m115680a());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f108871a.execute(runnable);
    }

    /* renamed from: a */
    public static ExecutorC28932b m115673a() {
        return b.f108872a;
    }
}
