package io.reactivex.internal.util;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.queue.SpscArrayQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39430e;
import t40.InterfaceC40190n;
import t40.InterfaceC40191o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34818n {

    /* renamed from: a */
    public static final long f132049a = Long.MIN_VALUE;

    /* renamed from: b */
    public static final long f132050b = Long.MAX_VALUE;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        r1 = r8.leave(-r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r1 != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T, U> void m138492d(InterfaceC40190n<T> interfaceC40190n, InterfaceC34352g0<? super U> interfaceC34352g0, boolean z11, InterfaceC34340b interfaceC34340b, InterfaceC34814j<T, U> interfaceC34814j) {
        int iLeave = 1;
        while (true) {
            InterfaceC40190n<T> interfaceC40190n2 = interfaceC40190n;
            InterfaceC34352g0<? super U> interfaceC34352g02 = interfaceC34352g0;
            boolean z12 = z11;
            InterfaceC34340b interfaceC34340b2 = interfaceC34340b;
            InterfaceC34814j<T, U> interfaceC34814j2 = interfaceC34814j;
            if (m138489a(interfaceC34814j.done(), interfaceC40190n.isEmpty(), interfaceC34352g02, z12, interfaceC40190n2, interfaceC34340b2, interfaceC34814j2)) {
                return;
            }
            while (true) {
                boolean zDone = interfaceC34814j2.done();
                T tPoll = interfaceC40190n2.poll();
                boolean z13 = tPoll == null;
                boolean z14 = z13;
                if (m138489a(zDone, z13, interfaceC34352g02, z12, interfaceC40190n2, interfaceC34340b2, interfaceC34814j2)) {
                    return;
                }
                if (z14) {
                    break;
                } else {
                    interfaceC34814j2.accept(interfaceC34352g02, tPoll);
                }
            }
            interfaceC34352g0 = interfaceC34352g02;
            z11 = z12;
            interfaceC40190n = interfaceC40190n2;
            interfaceC34340b = interfaceC34340b2;
            interfaceC34814j = interfaceC34814j2;
        }
    }

    /* renamed from: e */
    public static <T, U> void m138493e(InterfaceC40190n<T> interfaceC40190n, Subscriber<? super U> subscriber, boolean z11, InterfaceC34340b interfaceC34340b, InterfaceC34817m<T, U> interfaceC34817m) {
        int iLeave = 1;
        while (true) {
            boolean zDone = interfaceC34817m.done();
            T tPoll = interfaceC40190n.poll();
            boolean z12 = tPoll == null;
            InterfaceC40190n<T> interfaceC40190n2 = interfaceC40190n;
            Subscriber<? super U> subscriber2 = subscriber;
            boolean z13 = z11;
            InterfaceC34817m<T, U> interfaceC34817m2 = interfaceC34817m;
            if (m138490b(zDone, z12, subscriber2, z13, interfaceC40190n2, interfaceC34817m2)) {
                if (interfaceC34340b != null) {
                    interfaceC34340b.dispose();
                    return;
                }
                return;
            }
            if (z12) {
                iLeave = interfaceC34817m2.leave(-iLeave);
                if (iLeave == 0) {
                    return;
                }
            } else {
                long jRequested = interfaceC34817m2.requested();
                if (jRequested == 0) {
                    interfaceC40190n2.clear();
                    if (interfaceC34340b != null) {
                        interfaceC34340b.dispose();
                    }
                    subscriber2.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
                    return;
                }
                if (interfaceC34817m2.accept(subscriber2, tPoll) && jRequested != Long.MAX_VALUE) {
                    interfaceC34817m2.produced(1L);
                }
            }
            subscriber = subscriber2;
            z11 = z13;
            interfaceC40190n = interfaceC40190n2;
            interfaceC34817m = interfaceC34817m2;
        }
    }

    /* renamed from: c */
    public static <T> InterfaceC40191o<T> m138491c(int i11) {
        return i11 < 0 ? new C34772a(-i11) : new SpscArrayQueue(i11);
    }

    /* renamed from: h */
    public static <T> boolean m138496h(long j11, Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, InterfaceC39430e interfaceC39430e) {
        long j12 = j11 & Long.MIN_VALUE;
        while (true) {
            if (j12 != j11) {
                if (m138494f(interfaceC39430e)) {
                    return true;
                }
                T tPoll = queue.poll();
                if (tPoll == null) {
                    subscriber.onComplete();
                    return true;
                }
                subscriber.onNext(tPoll);
                j12++;
            } else {
                if (m138494f(interfaceC39430e)) {
                    return true;
                }
                if (queue.isEmpty()) {
                    subscriber.onComplete();
                    return true;
                }
                j11 = atomicLong.get();
                if (j11 == j12) {
                    long jAddAndGet = atomicLong.addAndGet(-(j12 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & jAddAndGet) == 0) {
                        return false;
                    }
                    j12 = jAddAndGet & Long.MIN_VALUE;
                    j11 = jAddAndGet;
                } else {
                    continue;
                }
            }
        }
    }

    /* renamed from: j */
    public static void m138498j(Subscription subscription, int i11) {
        subscription.request(i11 < 0 ? Long.MAX_VALUE : i11);
    }

    public C34818n() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T, U> boolean m138489a(boolean z11, boolean z12, InterfaceC34352g0<?> interfaceC34352g0, boolean z13, InterfaceC40191o<?> interfaceC40191o, InterfaceC34340b interfaceC34340b, InterfaceC34814j<T, U> interfaceC34814j) {
        if (interfaceC34814j.cancelled()) {
            interfaceC40191o.clear();
            interfaceC34340b.dispose();
            return true;
        }
        if (z11) {
            if (z13) {
                if (z12) {
                    if (interfaceC34340b != null) {
                        interfaceC34340b.dispose();
                    }
                    Throwable thError = interfaceC34814j.error();
                    if (thError != null) {
                        interfaceC34352g0.onError(thError);
                    } else {
                        interfaceC34352g0.onComplete();
                    }
                    return true;
                }
                return false;
            }
            Throwable thError2 = interfaceC34814j.error();
            if (thError2 != null) {
                interfaceC40191o.clear();
                if (interfaceC34340b != null) {
                    interfaceC34340b.dispose();
                }
                interfaceC34352g0.onError(thError2);
                return true;
            }
            if (z12) {
                if (interfaceC34340b != null) {
                    interfaceC34340b.dispose();
                }
                interfaceC34352g0.onComplete();
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: b */
    public static <T, U> boolean m138490b(boolean z11, boolean z12, Subscriber<?> subscriber, boolean z13, InterfaceC40191o<?> interfaceC40191o, InterfaceC34817m<T, U> interfaceC34817m) {
        if (interfaceC34817m.cancelled()) {
            interfaceC40191o.clear();
            return true;
        }
        if (z11) {
            if (z13) {
                if (z12) {
                    Throwable thError = interfaceC34817m.error();
                    if (thError != null) {
                        subscriber.onError(thError);
                    } else {
                        subscriber.onComplete();
                    }
                    return true;
                }
                return false;
            }
            Throwable thError2 = interfaceC34817m.error();
            if (thError2 != null) {
                interfaceC40191o.clear();
                subscriber.onError(thError2);
                return true;
            }
            if (z12) {
                subscriber.onComplete();
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m138494f(InterfaceC39430e interfaceC39430e) {
        try {
            return interfaceC39430e.getAsBoolean();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            return true;
        }
    }

    /* renamed from: g */
    public static <T> void m138495g(Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, InterfaceC39430e interfaceC39430e) {
        long j11;
        long j12;
        if (queue.isEmpty()) {
            subscriber.onComplete();
            return;
        }
        if (!m138496h(atomicLong.get(), subscriber, queue, atomicLong, interfaceC39430e)) {
            do {
                j11 = atomicLong.get();
                if ((j11 & Long.MIN_VALUE) == 0) {
                    j12 = j11 | Long.MIN_VALUE;
                } else {
                    return;
                }
            } while (!atomicLong.compareAndSet(j11, j12));
            if (j11 != 0) {
                m138496h(j12, subscriber, queue, atomicLong, interfaceC39430e);
            }
        }
    }

    /* renamed from: i */
    public static <T> boolean m138497i(long j11, Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, InterfaceC39430e interfaceC39430e) {
        long j12;
        do {
            j12 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j12, C34806b.m138456c(Long.MAX_VALUE & j12, j11) | (j12 & Long.MIN_VALUE)));
        if (j12 == Long.MIN_VALUE) {
            m138496h(j11 | Long.MIN_VALUE, subscriber, queue, atomicLong, interfaceC39430e);
            return true;
        }
        return false;
    }
}
