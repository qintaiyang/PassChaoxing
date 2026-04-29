package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.verify.C3634v;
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
public class C3622k {

    /* renamed from: a */
    public static ExecutorService f6773a;

    /* renamed from: b */
    private static final ThreadFactory f6774b;

    @NBSInstrumented
    /* renamed from: cn.fly.verify.util.k$a */
    public static abstract class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        public abstract void mo8918a();

        /* renamed from: a */
        public void mo8919a(Throwable th2) {
        }

        /* renamed from: b */
        public String m9075b() {
            return "";
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (!TextUtils.isEmpty(m9075b())) {
                    Thread.currentThread().setName(m9075b());
                }
                mo8918a();
            } catch (Throwable th2) {
                try {
                    mo8919a(th2);
                } catch (Throwable unused) {
                }
                C3634v.m9148a(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: cn.fly.verify.util.k.1

            /* renamed from: a */
            private final AtomicInteger f6775a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "thread-#" + this.f6775a.getAndIncrement());
            }
        };
        f6774b = threadFactory;
        f6773a = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
    }
}
