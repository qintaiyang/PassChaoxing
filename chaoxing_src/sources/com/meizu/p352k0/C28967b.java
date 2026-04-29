package com.meizu.p352k0;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.k0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28967b {

    /* renamed from: a */
    private static ExecutorService f108988a = null;

    /* renamed from: b */
    private static int f108989b = 2;

    /* renamed from: a */
    public static ExecutorService m115880a() {
        synchronized (C28967b.class) {
            try {
                if (f108988a == null) {
                    f108988a = Executors.newScheduledThreadPool(f108989b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f108988a;
    }

    /* renamed from: a */
    public static Future m115881a(Callable callable) {
        return m115880a().submit(callable);
    }

    /* renamed from: a */
    public static void m115882a(int i11) {
        f108989b = i11;
    }

    /* renamed from: a */
    public static void m115883a(Runnable runnable) {
        m115880a().execute(runnable);
    }
}
