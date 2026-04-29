package com.efs.sdk.memleaksdk.monitor.internal;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25673s {

    /* renamed from: a */
    static C25672r f98184a;

    /* renamed from: b */
    static long f98185b;

    /* renamed from: a */
    public static C25672r m105035a() {
        synchronized (C25673s.class) {
            try {
                C25672r c25672r = f98184a;
                if (c25672r == null) {
                    return new C25672r();
                }
                f98184a = c25672r.f98182f;
                c25672r.f98182f = null;
                f98185b -= 8192;
                return c25672r;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private C25673s() {
    }

    /* renamed from: a */
    public static void m105036a(C25672r c25672r) {
        if (c25672r.f98182f == null && c25672r.f98183g == null) {
            if (c25672r.f98180d) {
                return;
            }
            synchronized (C25673s.class) {
                try {
                    long j11 = f98185b;
                    if (j11 + 8192 > 65536) {
                        return;
                    }
                    f98185b = j11 + 8192;
                    c25672r.f98182f = f98184a;
                    c25672r.f98179c = 0;
                    c25672r.f98178b = 0;
                    f98184a = c25672r;
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
