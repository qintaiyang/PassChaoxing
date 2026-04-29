package anetwork.channel.entity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2757e {

    /* renamed from: a */
    public static final ExecutorService[] f2618a = new ExecutorService[2];

    /* renamed from: b */
    public static AtomicInteger f2619b = new AtomicInteger(0);

    static {
        for (int i11 = 0; i11 < 2; i11++) {
            f2618a[i11] = Executors.newSingleThreadExecutor(new ThreadFactoryC2758f());
        }
    }

    /* renamed from: b */
    public static void m2796b(int i11, Runnable runnable) {
        f2618a[Math.abs(i11 % 2)].submit(runnable);
    }
}
