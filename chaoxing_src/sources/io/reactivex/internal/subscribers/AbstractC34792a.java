package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;
import t40.InterfaceC40177a;
import t40.InterfaceC40188l;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.subscribers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34792a<T, R> implements InterfaceC40177a<T>, InterfaceC40188l<R> {

    /* renamed from: a */
    public final InterfaceC40177a<? super R> f131994a;

    /* renamed from: b */
    public Subscription f131995b;

    /* renamed from: c */
    public InterfaceC40188l<T> f131996c;

    /* renamed from: d */
    public boolean f131997d;

    /* renamed from: e */
    public int f131998e;

    /* renamed from: b */
    public boolean m138434b() {
        return true;
    }

    @Override // t40.InterfaceC40191o
    public final boolean offer(R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f131995b.cancel();
    }

    @Override // t40.InterfaceC40191o
    public void clear() {
        this.f131996c.clear();
    }

    /* renamed from: d */
    public final int m138436d(int i11) {
        InterfaceC40188l<T> interfaceC40188l = this.f131996c;
        if (interfaceC40188l == null || (i11 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = interfaceC40188l.requestFusion(i11);
        if (iRequestFusion != 0) {
            this.f131998e = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // t40.InterfaceC40191o
    public boolean isEmpty() {
        return this.f131996c.isEmpty();
    }

    @Override // t40.InterfaceC40191o
    public final boolean offer(R r11, R r12) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f131997d) {
            return;
        }
        this.f131997d = true;
        this.f131994a.onComplete();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        if (this.f131997d) {
            C41128a.m166350Y(th2);
        } else {
            this.f131997d = true;
            this.f131994a.onError(th2);
        }
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.f131995b, subscription)) {
            this.f131995b = subscription;
            if (subscription instanceof InterfaceC40188l) {
                this.f131996c = (InterfaceC40188l) subscription;
            }
            if (m138434b()) {
                this.f131994a.onSubscribe(this);
                m138433a();
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        this.f131995b.request(j11);
    }

    public AbstractC34792a(InterfaceC40177a<? super R> interfaceC40177a) {
        this.f131994a = interfaceC40177a;
    }

    /* renamed from: c */
    public final void m138435c(Throwable th2) {
        C34348a.m137958b(th2);
        this.f131995b.cancel();
        onError(th2);
    }

    /* renamed from: a */
    public void m138433a() {
    }
}
