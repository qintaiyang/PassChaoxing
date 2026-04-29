package p262l0;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.launcher.C3206a;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ThreadFactoryC6118c implements ThreadFactory {

    /* renamed from: d */
    public static final AtomicInteger f18887d = new AtomicInteger(1);

    /* renamed from: a */
    public final AtomicInteger f18888a = new AtomicInteger(1);

    /* renamed from: b */
    public final ThreadGroup f18889b;

    /* renamed from: c */
    public final String f18890c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l0.c$a */
    public class a implements Thread.UncaughtExceptionHandler {
        public a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            C3206a.f5643e.info("ARouter::", "Running task appeared exception! Thread [" + thread.getName() + "], because [" + th.getMessage() + "]");
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        String str = this.f18890c + this.f18888a.getAndIncrement();
        C3206a.f5643e.info("ARouter::", "Thread production, name is [" + str + "]");
        Thread thread = new Thread(this.f18889b, runnable, str, 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new a());
        return thread;
    }

    public ThreadFactoryC6118c() {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = Thread.currentThread().getThreadGroup();
        }
        this.f18889b = threadGroup;
        this.f18890c = "ARouter task pool No." + f18887d.getAndIncrement() + ", thread No.";
    }
}
