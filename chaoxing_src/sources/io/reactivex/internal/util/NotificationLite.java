package io.reactivex.internal.util;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.functions.C34394a;
import java.io.Serializable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum NotificationLite {
    COMPLETE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final InterfaceC34340b upstream;

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }

        public DisposableNotification(InterfaceC34340b interfaceC34340b) {
            this.upstream = interfaceC34340b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* renamed from: e */
        final Throwable f132030e;

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return C34394a.m138166c(this.f132030e, ((ErrorNotification) obj).f132030e);
            }
            return false;
        }

        public int hashCode() {
            return this.f132030e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f132030e + "]";
        }

        public ErrorNotification(Throwable th2) {
            this.f132030e = th2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final Subscription upstream;

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }

        public SubscriptionNotification(Subscription subscription) {
            this.upstream = subscription;
        }
    }

    public static <T> boolean accept(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            subscriber.onError(((ErrorNotification) obj).f132030e);
            return true;
        }
        subscriber.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            subscriber.onError(((ErrorNotification) obj).f132030e);
            return true;
        }
        if (obj instanceof SubscriptionNotification) {
            subscriber.onSubscribe(((SubscriptionNotification) obj).upstream);
            return false;
        }
        subscriber.onNext(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(InterfaceC34340b interfaceC34340b) {
        return new DisposableNotification(interfaceC34340b);
    }

    public static Object error(Throwable th2) {
        return new ErrorNotification(th2);
    }

    public static InterfaceC34340b getDisposable(Object obj) {
        return ((DisposableNotification) obj).upstream;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).f132030e;
    }

    public static Subscription getSubscription(Object obj) {
        return ((SubscriptionNotification) obj).upstream;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static Object subscription(Subscription subscription) {
        return new SubscriptionNotification(subscription);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, InterfaceC34352g0<? super T> interfaceC34352g0) {
        if (obj == COMPLETE) {
            interfaceC34352g0.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            interfaceC34352g0.onError(((ErrorNotification) obj).f132030e);
            return true;
        }
        interfaceC34352g0.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, InterfaceC34352g0<? super T> interfaceC34352g0) {
        if (obj == COMPLETE) {
            interfaceC34352g0.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            interfaceC34352g0.onError(((ErrorNotification) obj).f132030e);
            return true;
        }
        if (obj instanceof DisposableNotification) {
            interfaceC34352g0.onSubscribe(((DisposableNotification) obj).upstream);
            return false;
        }
        interfaceC34352g0.onNext(obj);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t11) {
        return t11;
    }
}
