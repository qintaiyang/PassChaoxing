package io.reactivex.internal.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.InterfaceC34845f;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BoundedSubscriber<T> extends AtomicReference<Subscription> implements InterfaceC34831o<T>, Subscription, InterfaceC34340b, InterfaceC34845f {
    private static final long serialVersionUID = -7251123623727029452L;
    final int bufferSize;
    int consumed;
    final int limit;
    final InterfaceC39426a onComplete;
    final InterfaceC39432g<? super Throwable> onError;
    final InterfaceC39432g<? super T> onNext;
    final InterfaceC39432g<? super Subscription> onSubscribe;

    @Override // io.reactivex.observers.InterfaceC34845f
    public boolean hasCustomOnError() {
        return this.onError != Functions.f129860f;
    }

    public BoundedSubscriber(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39432g<? super Subscription> interfaceC39432g3, int i11) {
        this.onNext = interfaceC39432g;
        this.onError = interfaceC39432g2;
        this.onComplete = interfaceC39426a;
        this.onSubscribe = interfaceC39432g3;
        this.bufferSize = i11;
        this.limit = i11 - (i11 >> 2);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        cancel();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        if (get() == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        Subscription subscription = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (subscription != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onComplete.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        Subscription subscription = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (subscription != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onError.accept(th2);
                return;
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                C41128a.m166350Y(new CompositeException(th2, th3));
                return;
            }
        }
        C41128a.m166350Y(th2);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t11);
                int i11 = this.consumed + 1;
                if (i11 == this.limit) {
                    this.consumed = 0;
                    get().request(this.limit);
                } else {
                    this.consumed = i11;
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                get().cancel();
                onError(th2);
            }
        }
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.setOnce(this, subscription)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                subscription.cancel();
                onError(th2);
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        get().request(j11);
    }
}
