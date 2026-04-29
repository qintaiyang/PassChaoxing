package p336rx.internal.operators;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.util.UtilityFunctions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6946a {

    /* renamed from: a */
    public static final long f21165a = Long.MIN_VALUE;

    /* renamed from: b */
    public static final long f21166b = Long.MAX_VALUE;

    /* renamed from: a */
    public static long m23292a(long j9, long j10) {
        long j11 = j9 + j10;
        if (j11 < 0) {
            return Long.MAX_VALUE;
        }
        return j11;
    }

    /* renamed from: c */
    public static long m23294c(long j9, long j10) {
        long j11 = j9 * j10;
        if (((j9 | j10) >>> 31) == 0 || j10 == 0 || j11 / j10 == j9) {
            return j11;
        }
        return Long.MAX_VALUE;
    }

    /* renamed from: h */
    public static <T, R> boolean m23299h(AtomicLong atomicLong, long j9, Queue<T> queue, AbstractC7140l<? super R> abstractC7140l, InterfaceC6876o<? super T, ? extends R> interfaceC6876o) {
        long j10;
        long j11;
        if (j9 < 0) {
            throw new IllegalArgumentException("n >= 0 required but it was " + j9);
        }
        if (j9 == 0) {
            return (atomicLong.get() & Long.MIN_VALUE) == 0;
        }
        do {
            j10 = atomicLong.get();
            j11 = j10 & Long.MIN_VALUE;
        } while (!atomicLong.compareAndSet(j10, m23292a(Long.MAX_VALUE & j10, j9) | j11));
        if (j10 != Long.MIN_VALUE) {
            return j11 == 0;
        }
        m23297f(atomicLong, queue, abstractC7140l, interfaceC6876o);
        return false;
    }

    /* renamed from: j */
    public static boolean m23301j(long j9) {
        if (j9 >= 0) {
            return j9 != 0;
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + j9);
    }

    public C6946a() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: b */
    public static long m23293b(AtomicLong atomicLong, long j9) {
        long j10;
        do {
            j10 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j10, m23292a(j10, j9)));
        return j10;
    }

    /* renamed from: d */
    public static <T> void m23295d(AtomicLong atomicLong, Queue<T> queue, AbstractC7140l<? super T> abstractC7140l) {
        m23296e(atomicLong, queue, abstractC7140l, UtilityFunctions.m23672c());
    }

    /* renamed from: e */
    public static <T, R> void m23296e(AtomicLong atomicLong, Queue<T> queue, AbstractC7140l<? super R> abstractC7140l, InterfaceC6876o<? super T, ? extends R> interfaceC6876o) {
        long j9;
        do {
            j9 = atomicLong.get();
            if ((j9 & Long.MIN_VALUE) != 0) {
                return;
            }
        } while (!atomicLong.compareAndSet(j9, Long.MIN_VALUE | j9));
        if (j9 != 0) {
            m23297f(atomicLong, queue, abstractC7140l, interfaceC6876o);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0064, code lost:
    
        r0 = r10.addAndGet(-(r6 & Long.MAX_VALUE));
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T, R> void m23297f(AtomicLong atomicLong, Queue<T> queue, AbstractC7140l<? super R> abstractC7140l, InterfaceC6876o<? super T, ? extends R> interfaceC6876o) {
        long jAddAndGet = atomicLong.get();
        if (jAddAndGet == Long.MAX_VALUE) {
            while (!abstractC7140l.isUnsubscribed()) {
                Object objPoll = queue.poll();
                if (objPoll == null) {
                    abstractC7140l.onCompleted();
                    return;
                }
                abstractC7140l.onNext(interfaceC6876o.call(objPoll));
            }
            return;
        }
        do {
            long j9 = Long.MIN_VALUE;
            while (true) {
                if (j9 != jAddAndGet) {
                    if (!abstractC7140l.isUnsubscribed()) {
                        Object objPoll2 = queue.poll();
                        if (objPoll2 == null) {
                            abstractC7140l.onCompleted();
                            return;
                        } else {
                            abstractC7140l.onNext(interfaceC6876o.call(objPoll2));
                            j9++;
                        }
                    } else {
                        return;
                    }
                } else {
                    if (j9 == jAddAndGet) {
                        if (!abstractC7140l.isUnsubscribed()) {
                            if (queue.isEmpty()) {
                                abstractC7140l.onCompleted();
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    jAddAndGet = atomicLong.get();
                    if (jAddAndGet == j9) {
                        break;
                    }
                }
            }
        } while (jAddAndGet != Long.MIN_VALUE);
    }

    /* renamed from: g */
    public static <T> boolean m23298g(AtomicLong atomicLong, long j9, Queue<T> queue, AbstractC7140l<? super T> abstractC7140l) {
        return m23299h(atomicLong, j9, queue, abstractC7140l, UtilityFunctions.m23672c());
    }

    /* renamed from: i */
    public static long m23300i(AtomicLong atomicLong, long j9) {
        long j10;
        long j11;
        do {
            j10 = atomicLong.get();
            if (j10 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j11 = j10 - j9;
            if (j11 < 0) {
                throw new IllegalStateException("More produced than requested: " + j11);
            }
        } while (!atomicLong.compareAndSet(j10, j11));
        return j11;
    }
}
