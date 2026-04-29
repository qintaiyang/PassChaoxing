package p622hc;

import com.chaoxing.core.util.InterfaceRunnableC6777f;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33620b {

    /* renamed from: a */
    public static ExecutorService f128443a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hc.b$a */
    public class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r11) {
            Thread thread = new Thread(new ThreadGroup("ssreader-thread-pool"), r11);
            if (!(r11 instanceof InterfaceRunnableC6777f)) {
                thread.setDaemon(true);
                thread.setPriority(5);
                return thread;
            }
            InterfaceRunnableC6777f interfaceRunnableC6777f = (InterfaceRunnableC6777f) r11;
            thread.setDaemon(interfaceRunnableC6777f.isDaemon());
            thread.setPriority(interfaceRunnableC6777f.getPriority());
            return thread;
        }
    }

    /* renamed from: a */
    public static Executor m135941a() {
        if (f128443a == null) {
            synchronized (C33620b.class) {
                try {
                    if (f128443a == null) {
                        f128443a = new ThreadPoolExecutor(0, 256, 300000L, TimeUnit.MILLISECONDS, new SynchronousQueue(), new a());
                    }
                } finally {
                }
            }
        }
        return f128443a;
    }

    /* renamed from: b */
    public static C33621c m135942b() {
        return new C33621c();
    }
}
