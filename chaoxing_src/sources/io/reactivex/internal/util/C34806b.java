package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicLong;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34806b {
    /* renamed from: c */
    public static long m138456c(long j11, long j12) {
        long j13 = j11 + j12;
        if (j13 < 0) {
            return Long.MAX_VALUE;
        }
        return j13;
    }

    /* renamed from: d */
    public static long m138457d(long j11, long j12) {
        long j13 = j11 * j12;
        if (((j11 | j12) >>> 31) == 0 || j13 / j11 == j12) {
            return j13;
        }
        return Long.MAX_VALUE;
    }

    public C34806b() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static long m138454a(AtomicLong atomicLong, long j11) {
        long j12;
        do {
            j12 = atomicLong.get();
            if (j12 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j12, m138456c(j12, j11)));
        return j12;
    }

    /* renamed from: b */
    public static long m138455b(AtomicLong atomicLong, long j11) {
        long j12;
        do {
            j12 = atomicLong.get();
            if (j12 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j12 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j12, m138456c(j12, j11)));
        return j12;
    }

    /* renamed from: e */
    public static long m138458e(AtomicLong atomicLong, long j11) {
        long j12;
        long j13;
        do {
            j12 = atomicLong.get();
            if (j12 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j13 = j12 - j11;
            if (j13 < 0) {
                C41128a.m166350Y(new IllegalStateException("More produced than requested: " + j13));
                j13 = 0L;
            }
        } while (!atomicLong.compareAndSet(j12, j13));
        return j13;
    }

    /* renamed from: f */
    public static long m138459f(AtomicLong atomicLong, long j11) {
        long j12;
        long j13;
        do {
            j12 = atomicLong.get();
            if (j12 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j12 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j13 = j12 - j11;
            if (j13 < 0) {
                C41128a.m166350Y(new IllegalStateException("More produced than requested: " + j13));
                j13 = 0L;
            }
        } while (!atomicLong.compareAndSet(j12, j13));
        return j13;
    }
}
