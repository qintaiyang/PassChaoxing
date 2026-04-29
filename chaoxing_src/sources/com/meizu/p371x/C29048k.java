package com.meizu.p371x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C29048k {

    /* renamed from: a */
    private static C29047j f109392a;

    /* renamed from: b */
    private static long f109393b;

    /* renamed from: a */
    public static C29047j m116479a() {
        synchronized (C29048k.class) {
            try {
                C29047j c29047j = f109392a;
                if (c29047j == null) {
                    return new C29047j();
                }
                f109392a = c29047j.f109390f;
                c29047j.f109390f = null;
                f109393b -= 2048;
                return c29047j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m116480a(C29047j c29047j) {
        if (c29047j.f109390f != null || c29047j.f109391g != null) {
            throw new IllegalArgumentException();
        }
        if (c29047j.f109388d) {
            return;
        }
        synchronized (C29048k.class) {
            try {
                long j11 = f109393b + 2048;
                if (j11 <= 65536) {
                    f109393b = j11;
                    c29047j.f109390f = f109392a;
                    c29047j.f109387c = 0;
                    c29047j.f109386b = 0;
                    f109392a = c29047j;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private C29048k() {
    }
}
