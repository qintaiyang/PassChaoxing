package p933rx.internal.operators;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.util.UtilityFunctions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39729a {

    /* renamed from: a */
    public static final long f144389a = Long.MIN_VALUE;

    /* renamed from: b */
    public static final long f144390b = Long.MAX_VALUE;

    /* renamed from: a */
    public static long m161738a(long j11, long j12) {
        long j13 = j11 + j12;
        if (j13 < 0) {
            return Long.MAX_VALUE;
        }
        return j13;
    }

    /* renamed from: c */
    public static long m161740c(long j11, long j12) {
        long j13 = j11 * j12;
        if (((j11 | j12) >>> 31) == 0 || j12 == 0 || j13 / j12 == j11) {
            return j13;
        }
        return Long.MAX_VALUE;
    }

    /* renamed from: h */
    public static <T, R> boolean m161745h(AtomicLong atomicLong, long j11, Queue<T> queue, AbstractC39923l<? super R> abstractC39923l, InterfaceC39659o<? super T, ? extends R> interfaceC39659o) {
        long j12;
        long j13;
        if (j11 < 0) {
            throw new IllegalArgumentException("n >= 0 required but it was " + j11);
        }
        if (j11 == 0) {
            return (atomicLong.get() & Long.MIN_VALUE) == 0;
        }
        do {
            j12 = atomicLong.get();
            j13 = j12 & Long.MIN_VALUE;
        } while (!atomicLong.compareAndSet(j12, m161738a(Long.MAX_VALUE & j12, j11) | j13));
        if (j12 != Long.MIN_VALUE) {
            return j13 == 0;
        }
        m161743f(atomicLong, queue, abstractC39923l, interfaceC39659o);
        return false;
    }

    /* renamed from: j */
    public static boolean m161747j(long j11) {
        if (j11 >= 0) {
            return j11 != 0;
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + j11);
    }

    public C39729a() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: b */
    public static long m161739b(AtomicLong atomicLong, long j11) {
        long j12;
        do {
            j12 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j12, m161738a(j12, j11)));
        return j12;
    }

    /* renamed from: d */
    public static <T> void m161741d(AtomicLong atomicLong, Queue<T> queue, AbstractC39923l<? super T> abstractC39923l) {
        m161742e(atomicLong, queue, abstractC39923l, UtilityFunctions.m162118c());
    }

    /* renamed from: e */
    public static <T, R> void m161742e(AtomicLong atomicLong, Queue<T> queue, AbstractC39923l<? super R> abstractC39923l, InterfaceC39659o<? super T, ? extends R> interfaceC39659o) {
        long j11;
        do {
            j11 = atomicLong.get();
            if ((j11 & Long.MIN_VALUE) != 0) {
                return;
            }
        } while (!atomicLong.compareAndSet(j11, Long.MIN_VALUE | j11));
        if (j11 != 0) {
            m161743f(atomicLong, queue, abstractC39923l, interfaceC39659o);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0064, code lost:
    
        r0 = r10.addAndGet(-(r6 & Long.MAX_VALUE));
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T, R> void m161743f(AtomicLong atomicLong, Queue<T> queue, AbstractC39923l<? super R> abstractC39923l, InterfaceC39659o<? super T, ? extends R> interfaceC39659o) {
        long jAddAndGet = atomicLong.get();
        if (jAddAndGet == Long.MAX_VALUE) {
            while (!abstractC39923l.isUnsubscribed()) {
                Object objPoll = queue.poll();
                if (objPoll == null) {
                    abstractC39923l.onCompleted();
                    return;
                }
                abstractC39923l.onNext(interfaceC39659o.call(objPoll));
            }
            return;
        }
        do {
            long j11 = Long.MIN_VALUE;
            while (true) {
                if (j11 != jAddAndGet) {
                    if (!abstractC39923l.isUnsubscribed()) {
                        Object objPoll2 = queue.poll();
                        if (objPoll2 == null) {
                            abstractC39923l.onCompleted();
                            return;
                        } else {
                            abstractC39923l.onNext(interfaceC39659o.call(objPoll2));
                            j11++;
                        }
                    } else {
                        return;
                    }
                } else {
                    if (j11 == jAddAndGet) {
                        if (!abstractC39923l.isUnsubscribed()) {
                            if (queue.isEmpty()) {
                                abstractC39923l.onCompleted();
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    jAddAndGet = atomicLong.get();
                    if (jAddAndGet == j11) {
                        break;
                    }
                }
            }
        } while (jAddAndGet != Long.MIN_VALUE);
    }

    /* renamed from: g */
    public static <T> boolean m161744g(AtomicLong atomicLong, long j11, Queue<T> queue, AbstractC39923l<? super T> abstractC39923l) {
        return m161745h(atomicLong, j11, queue, abstractC39923l, UtilityFunctions.m162118c());
    }

    /* renamed from: i */
    public static long m161746i(AtomicLong atomicLong, long j11) {
        long j12;
        long j13;
        do {
            j12 = atomicLong.get();
            if (j12 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j13 = j12 - j11;
            if (j13 < 0) {
                throw new IllegalStateException("More produced than requested: " + j13);
            }
        } while (!atomicLong.compareAndSet(j12, j13));
        return j13;
    }
}
