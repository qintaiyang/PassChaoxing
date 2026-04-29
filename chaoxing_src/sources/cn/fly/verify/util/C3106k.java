package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.verify.C3118v;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.fly.verify.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3106k {

    /* renamed from: a */
    public static ExecutorService f5066a;

    /* renamed from: b */
    private static final ThreadFactory f5067b;

    @NBSInstrumented
    /* renamed from: cn.fly.verify.util.k$a */
    public static abstract class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        public abstract void mo5627a();

        /* renamed from: a */
        public void mo5628a(Throwable th) {
        }

        /* renamed from: b */
        public String m5784b() {
            return "";
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (!TextUtils.isEmpty(m5784b())) {
                    Thread.currentThread().setName(m5784b());
                }
                mo5627a();
            } catch (Throwable th) {
                try {
                    mo5628a(th);
                } catch (Throwable unused) {
                }
                C3118v.m5857a(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: cn.fly.verify.util.k.1

            /* renamed from: a */
            private final AtomicInteger f5068a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "thread-#" + this.f5068a.getAndIncrement());
            }
        };
        f5067b = threadFactory;
        f5066a = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
    }
}
