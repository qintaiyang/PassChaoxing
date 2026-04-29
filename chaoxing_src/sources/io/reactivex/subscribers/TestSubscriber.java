package io.reactivex.subscribers;

import androidx.camera.view.C0959k;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.BaseTestConsumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39432g;
import t40.InterfaceC40188l;
import yt.C41767e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements InterfaceC34831o<T>, Subscription, InterfaceC34340b {

    /* renamed from: k */
    public final Subscriber<? super T> f132246k;

    /* renamed from: l */
    public volatile boolean f132247l;

    /* renamed from: m */
    public final AtomicReference<Subscription> f132248m;

    /* renamed from: n */
    public final AtomicLong f132249n;

    /* renamed from: o */
    public InterfaceC40188l<T> f132250o;

    public TestSubscriber() {
        this(EmptySubscriber.INSTANCE, Long.MAX_VALUE);
    }

    public TestSubscriber(long j11) {
        this(EmptySubscriber.INSTANCE, j11);
    }

    /* renamed from: h0 */
    public static <T> TestSubscriber<T> m138768h0() {
        return new TestSubscriber<>();
    }

    /* renamed from: i0 */
    public static <T> TestSubscriber<T> m138769i0(long j11) {
        return new TestSubscriber<>(j11);
    }

    /* renamed from: j0 */
    public static <T> TestSubscriber<T> m138770j0(Subscriber<? super T> subscriber) {
        return new TestSubscriber<>(subscriber);
    }

    /* renamed from: k0 */
    public static String m138771k0(int i11) {
        if (i11 == 0) {
            return C41767e.f151484g;
        }
        if (i11 == 1) {
            return "SYNC";
        }
        if (i11 == 2) {
            return "ASYNC";
        }
        return "Unknown(" + i11 + ")";
    }

    /* renamed from: b0 */
    public final TestSubscriber<T> m138772b0() {
        if (this.f132250o != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    /* renamed from: c0 */
    public final TestSubscriber<T> m138773c0(int i11) {
        int i12 = this.f132059h;
        if (i12 == i11) {
            return this;
        }
        if (this.f132250o == null) {
            throw m138528S("Upstream is not fuseable");
        }
        throw new AssertionError("Fusion mode different. Expected: " + m138771k0(i11) + ", actual: " + m138771k0(i12));
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        if (this.f132247l) {
            return;
        }
        this.f132247l = true;
        SubscriptionHelper.cancel(this.f132248m);
    }

    /* renamed from: d0 */
    public final TestSubscriber<T> m138774d0() {
        if (this.f132250o == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    @Override // io.reactivex.observers.BaseTestConsumer
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final TestSubscriber<T> mo138551p() {
        if (this.f132248m.get() != null) {
            throw m138528S("Subscribed!");
        }
        if (this.f132054c.isEmpty()) {
            return this;
        }
        throw m138528S("Not subscribed but errors found");
    }

    @Override // io.reactivex.observers.BaseTestConsumer
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final TestSubscriber<T> mo138554s() {
        if (this.f132248m.get() != null) {
            return this;
        }
        throw m138528S("Not subscribed!");
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        return this.f132247l;
    }

    /* renamed from: l0 */
    public final boolean m138778l0() {
        return this.f132248m.get() != null;
    }

    /* renamed from: m0 */
    public final boolean m138779m0() {
        return this.f132247l;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (!this.f132057f) {
            this.f132057f = true;
            if (this.f132248m.get() == null) {
                this.f132054c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f132056e = Thread.currentThread();
            this.f132055d++;
            this.f132246k.onComplete();
        } finally {
            this.f132052a.countDown();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        if (!this.f132057f) {
            this.f132057f = true;
            if (this.f132248m.get() == null) {
                this.f132054c.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f132056e = Thread.currentThread();
            this.f132054c.add(th2);
            if (th2 == null) {
                this.f132054c.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.f132246k.onError(th2);
            this.f132052a.countDown();
        } catch (Throwable th3) {
            this.f132052a.countDown();
            throw th3;
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        if (!this.f132057f) {
            this.f132057f = true;
            if (this.f132248m.get() == null) {
                this.f132054c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f132056e = Thread.currentThread();
        if (this.f132059h != 2) {
            this.f132053b.add(t11);
            if (t11 == null) {
                this.f132054c.add(new NullPointerException("onNext received a null value"));
            }
            this.f132246k.onNext(t11);
            return;
        }
        while (true) {
            try {
                T tPoll = this.f132250o.poll();
                if (tPoll == null) {
                    return;
                } else {
                    this.f132053b.add(tPoll);
                }
            } catch (Throwable th2) {
                this.f132054c.add(th2);
                this.f132250o.cancel();
                return;
            }
        }
    }

    /* renamed from: p0 */
    public final TestSubscriber<T> m138782p0(int i11) {
        this.f132058g = i11;
        return this;
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j11) {
        SubscriptionHelper.deferredRequest(this.f132248m, this.f132249n, j11);
    }

    public TestSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, Long.MAX_VALUE);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        cancel();
    }

    /* renamed from: f0 */
    public final TestSubscriber<T> m138776f0(InterfaceC39432g<? super TestSubscriber<T>> interfaceC39432g) {
        try {
            interfaceC39432g.accept(this);
            return this;
        } catch (Throwable th2) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    /* renamed from: o0 */
    public final TestSubscriber<T> m138781o0(long j11) {
        request(j11);
        return this;
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        this.f132056e = Thread.currentThread();
        if (subscription == null) {
            this.f132054c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!C0959k.m1530a(this.f132248m, null, subscription)) {
            subscription.cancel();
            if (this.f132248m.get() != SubscriptionHelper.CANCELLED) {
                this.f132054c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + subscription));
                return;
            }
            return;
        }
        int i11 = this.f132058g;
        if (i11 != 0 && (subscription instanceof InterfaceC40188l)) {
            InterfaceC40188l<T> interfaceC40188l = (InterfaceC40188l) subscription;
            this.f132250o = interfaceC40188l;
            int iRequestFusion = interfaceC40188l.requestFusion(i11);
            this.f132059h = iRequestFusion;
            if (iRequestFusion == 1) {
                this.f132057f = true;
                this.f132056e = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.f132250o.poll();
                        if (tPoll != null) {
                            this.f132053b.add(tPoll);
                        } else {
                            this.f132055d++;
                            return;
                        }
                    } catch (Throwable th2) {
                        this.f132054c.add(th2);
                        return;
                    }
                }
            }
        }
        this.f132246k.onSubscribe(subscription);
        long andSet = this.f132249n.getAndSet(0L);
        if (andSet != 0) {
            subscription.request(andSet);
        }
        m138780n0();
    }

    public TestSubscriber(Subscriber<? super T> subscriber, long j11) {
        if (j11 >= 0) {
            this.f132246k = subscriber;
            this.f132248m = new AtomicReference<>();
            this.f132249n = new AtomicLong(j11);
            return;
        }
        throw new IllegalArgumentException("Negative initial request not allowed");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EmptySubscriber implements InterfaceC34831o<Object> {
        INSTANCE;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
        }
    }

    /* renamed from: n0 */
    public void m138780n0() {
    }
}
