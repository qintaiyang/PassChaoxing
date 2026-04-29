package anetwork.channel.entity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2561e {

    /* renamed from: a */
    public static final ExecutorService[] f1888a = new ExecutorService[2];

    /* renamed from: b */
    public static AtomicInteger f1889b = new AtomicInteger(0);

    static {
        for (int i2 = 0; i2 < 2; i2++) {
            f1888a[i2] = Executors.newSingleThreadExecutor(new ThreadFactoryC2562f());
        }
    }

    /* renamed from: b */
    public static void m1860b(int i2, Runnable runnable) {
        f1888a[Math.abs(i2 % 2)].submit(runnable);
    }
}
