package com.xiaomi.push;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31898bc<T> {

    /* renamed from: a */
    private final long f122027a;

    /* renamed from: b */
    private long f122028b;

    /* renamed from: c */
    private long f122029c;

    /* renamed from: d */
    private long f122030d;

    /* renamed from: e */
    private long f122031e;

    /* renamed from: f */
    private long f122032f;

    /* renamed from: g */
    private long f122033g;

    /* renamed from: h */
    private long f122034h;

    /* renamed from: i */
    private final long f122035i;

    /* renamed from: a */
    public long m128771a() {
        return this.f122029c;
    }

    /* renamed from: a */
    public T m128772a(Callable<T> callable) throws Exception {
        T tCall;
        long j11 = this.f122028b;
        long j12 = this.f122035i;
        if (j11 > j12) {
            long j13 = (j11 / j12) * this.f122027a;
            this.f122028b = 0L;
            if (j13 > 0) {
                try {
                    Thread.sleep(j13);
                } catch (Exception unused) {
                }
            }
        }
        long jNanoTime = System.nanoTime();
        if (this.f122033g <= 0) {
            this.f122033g = jNanoTime;
        }
        try {
            tCall = callable.call();
        } catch (Exception e11) {
            e11.printStackTrace();
            tCall = null;
        }
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        this.f122034h = System.nanoTime();
        this.f122031e++;
        if (this.f122029c < jNanoTime2) {
            this.f122029c = jNanoTime2;
        }
        if (jNanoTime2 > 0) {
            this.f122032f += jNanoTime2;
            long j14 = this.f122030d;
            if (j14 == 0 || j14 > jNanoTime2) {
                this.f122030d = jNanoTime2;
            }
        }
        this.f122028b += Math.max(jNanoTime2, 0L);
        return tCall;
    }

    /* renamed from: b */
    public long m128773b() {
        return this.f122030d;
    }

    /* renamed from: c */
    public long m128774c() {
        long j11 = this.f122032f;
        if (j11 > 0) {
            long j12 = this.f122031e;
            if (j12 > 0) {
                return j11 / j12;
            }
        }
        return 0L;
    }

    /* renamed from: d */
    public long m128775d() {
        long j11 = this.f122034h;
        long j12 = this.f122033g;
        if (j11 > j12) {
            return j11 - j12;
        }
        return 0L;
    }

    public C31898bc(long j11, long j12) {
        this.f122035i = j11 * 1000000;
        this.f122027a = j12;
    }
}
