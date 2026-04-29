package p776n4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37872e {

    /* renamed from: a */
    public static final ExecutorService f139841a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue(), a.f139842a);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n4.e$a */
    public static class a {

        /* renamed from: a */
        public static final ThreadFactory f139842a = new ThreadFactoryC42275a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: n4.e$a$a, reason: collision with other inner class name */
        public class ThreadFactoryC42275a implements ThreadFactory {

            /* renamed from: a */
            public final AtomicInteger f139843a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable r11) {
                return new Thread(r11, "AiJobExecutors#" + this.f139843a.getAndIncrement());
            }
        }
    }

    /* renamed from: a */
    public static ExecutorService m155845a() {
        return f139841a;
    }
}
