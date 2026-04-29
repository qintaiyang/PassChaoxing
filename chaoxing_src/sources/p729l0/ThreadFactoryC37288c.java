package p729l0;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.launcher.C3731a;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ThreadFactoryC37288c implements ThreadFactory {

    /* renamed from: d */
    public static final AtomicInteger f137618d = new AtomicInteger(1);

    /* renamed from: a */
    public final AtomicInteger f137619a = new AtomicInteger(1);

    /* renamed from: b */
    public final ThreadGroup f137620b;

    /* renamed from: c */
    public final String f137621c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l0.c$a */
    public class a implements Thread.UncaughtExceptionHandler {
        public a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th2) {
            C3731a.f7370e.info("ARouter::", "Running task appeared exception! Thread [" + thread.getName() + "], because [" + th2.getMessage() + "]");
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        String str = this.f137621c + this.f137619a.getAndIncrement();
        C3731a.f7370e.info("ARouter::", "Thread production, name is [" + str + "]");
        Thread thread = new Thread(this.f137620b, runnable, str, 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new a());
        return thread;
    }

    public ThreadFactoryC37288c() {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = Thread.currentThread().getThreadGroup();
        }
        this.f137620b = threadGroup;
        this.f137621c = "ARouter task pool No." + f137618d.getAndIncrement() + ", thread No.";
    }
}
