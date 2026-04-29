package com.huawei.hmf.tasks.p304a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.huawei.hmf.tasks.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27227a {

    /* renamed from: a */
    private static final C27227a f102462a = new C27227a();

    /* renamed from: c */
    private static final int f102463c;

    /* renamed from: d */
    private static final int f102464d;

    /* renamed from: e */
    private static final int f102465e;

    /* renamed from: b */
    private final Executor f102466b = new a(0);

    /* renamed from: com.huawei.hmf.tasks.a.a$a */
    public static class a implements Executor {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f102463c = iAvailableProcessors;
        f102464d = iAvailableProcessors + 1;
        f102465e = (iAvailableProcessors * 2) + 1;
    }

    /* renamed from: a */
    public static ExecutorService m109377a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f102464d, f102465e, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: b */
    public static Executor m109378b() {
        return f102462a.f102466b;
    }
}
