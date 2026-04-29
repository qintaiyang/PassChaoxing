package p985ud;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ud.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40500e {

    /* renamed from: a */
    public static final ExecutorService f147846a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue(), a.f147847a);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ud.e$a */
    public static class a {

        /* renamed from: a */
        public static final ThreadFactory f147847a = new ThreadFactoryC42321a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ud.e$a$a, reason: collision with other inner class name */
        public class ThreadFactoryC42321a implements ThreadFactory {

            /* renamed from: a */
            public final AtomicInteger f147848a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable r11) {
                return new Thread(r11, "CommonExecutor#" + this.f147848a.getAndIncrement());
            }
        }
    }

    /* renamed from: a */
    public static ExecutorService m164888a() {
        return f147846a;
    }
}
