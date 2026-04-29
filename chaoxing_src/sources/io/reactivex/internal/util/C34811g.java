package io.reactivex.internal.util;

import io.reactivex.InterfaceC34352g0;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34811g {
    public C34811g() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static void m138470a(InterfaceC34352g0<?> interfaceC34352g0, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate != null) {
                interfaceC34352g0.onError(thTerminate);
            } else {
                interfaceC34352g0.onComplete();
            }
        }
    }

    /* renamed from: b */
    public static void m138471b(Subscriber<?> subscriber, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate != null) {
                subscriber.onError(thTerminate);
            } else {
                subscriber.onComplete();
            }
        }
    }

    /* renamed from: c */
    public static void m138472c(InterfaceC34352g0<?> interfaceC34352g0, Throwable th2, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicThrowable.addThrowable(th2)) {
            if (atomicInteger.getAndIncrement() == 0) {
                interfaceC34352g0.onError(atomicThrowable.terminate());
                return;
            }
            return;
        }
        C41128a.m166350Y(th2);
    }

    /* renamed from: d */
    public static void m138473d(Subscriber<?> subscriber, Throwable th2, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicThrowable.addThrowable(th2)) {
            if (atomicInteger.getAndIncrement() == 0) {
                subscriber.onError(atomicThrowable.terminate());
                return;
            }
            return;
        }
        C41128a.m166350Y(th2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static <T> void m138474e(InterfaceC34352g0<? super T> interfaceC34352g0, T t11, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            interfaceC34352g0.onNext(t11);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    interfaceC34352g0.onError(thTerminate);
                } else {
                    interfaceC34352g0.onComplete();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static <T> void m138475f(Subscriber<? super T> subscriber, T t11, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            subscriber.onNext(t11);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    subscriber.onError(thTerminate);
                } else {
                    subscriber.onComplete();
                }
            }
        }
    }
}
