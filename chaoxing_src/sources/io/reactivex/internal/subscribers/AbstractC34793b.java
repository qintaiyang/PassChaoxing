package io.reactivex.internal.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import t40.InterfaceC40188l;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.subscribers.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34793b<T, R> implements InterfaceC34831o<T>, InterfaceC40188l<R> {

    /* renamed from: a */
    public final Subscriber<? super R> f131999a;

    /* renamed from: b */
    public Subscription f132000b;

    /* renamed from: c */
    public InterfaceC40188l<T> f132001c;

    /* renamed from: d */
    public boolean f132002d;

    /* renamed from: e */
    public int f132003e;

    /* renamed from: b */
    public boolean m138438b() {
        return true;
    }

    @Override // t40.InterfaceC40191o
    public final boolean offer(R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f132000b.cancel();
    }

    public void clear() {
        this.f132001c.clear();
    }

    /* renamed from: d */
    public final int m138440d(int i11) {
        InterfaceC40188l<T> interfaceC40188l = this.f132001c;
        if (interfaceC40188l == null || (i11 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = interfaceC40188l.requestFusion(i11);
        if (iRequestFusion != 0) {
            this.f132003e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // t40.InterfaceC40191o
    public boolean isEmpty() {
        return this.f132001c.isEmpty();
    }

    @Override // t40.InterfaceC40191o
    public final boolean offer(R r11, R r12) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f132002d) {
            return;
        }
        this.f132002d = true;
        this.f131999a.onComplete();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        if (this.f132002d) {
            C41128a.m166350Y(th2);
        } else {
            this.f132002d = true;
            this.f131999a.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.f132000b, subscription)) {
            this.f132000b = subscription;
            if (subscription instanceof InterfaceC40188l) {
                this.f132001c = (InterfaceC40188l) subscription;
            }
            if (m138438b()) {
                this.f131999a.onSubscribe(this);
                m138437a();
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        this.f132000b.request(j11);
    }

    public AbstractC34793b(Subscriber<? super R> subscriber) {
        this.f131999a = subscriber;
    }

    /* renamed from: c */
    public final void m138439c(Throwable th2) {
        C34348a.m137958b(th2);
        this.f132000b.cancel();
        onError(th2);
    }

    /* renamed from: a */
    public void m138437a() {
    }
}
