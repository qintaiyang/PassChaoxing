package com.meizu.p343g;

import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ExecutorC28931a implements Executor {

    /* renamed from: a */
    private final ThreadPoolExecutor f108869a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.g.a$b */
    public static class b {

        /* renamed from: a */
        private static ExecutorC28931a f108870a = new ExecutorC28931a();
    }

    private ExecutorC28931a() {
        this.f108869a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new C28934d().m115679a("io-pool-%d").m115680a());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f108869a.execute(runnable);
    }

    /* renamed from: a */
    public static ExecutorC28931a m115671a() {
        return b.f108870a;
    }
}
