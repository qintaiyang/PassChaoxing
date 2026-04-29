package io.reactivex.internal.operators.parallel;

import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import r40.InterfaceC39442q;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34740i<T> extends AbstractC40645a<T> {

    /* renamed from: a */
    public final AbstractC40645a<T> f131723a;

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f131724b;

    /* renamed from: c */
    public final InterfaceC39432g<? super T> f131725c;

    /* renamed from: d */
    public final InterfaceC39432g<? super Throwable> f131726d;

    /* renamed from: e */
    public final InterfaceC39426a f131727e;

    /* renamed from: f */
    public final InterfaceC39426a f131728f;

    /* renamed from: g */
    public final InterfaceC39432g<? super Subscription> f131729g;

    /* renamed from: h */
    public final InterfaceC39442q f131730h;

    /* renamed from: i */
    public final InterfaceC39426a f131731i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.i$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f131732a;

        /* renamed from: b */
        public final C34740i<T> f131733b;

        /* renamed from: c */
        public Subscription f131734c;

        /* renamed from: d */
        public boolean f131735d;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            try {
                this.f131733b.f131731i.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
            this.f131734c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131735d) {
                return;
            }
            this.f131735d = true;
            try {
                this.f131733b.f131727e.run();
                this.f131732a.onComplete();
                try {
                    this.f131733b.f131728f.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                this.f131732a.onError(th3);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131735d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f131735d = true;
            try {
                this.f131733b.f131726d.accept(th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f131732a.onError(th2);
            try {
                this.f131733b.f131728f.run();
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                C41128a.m166350Y(th4);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f131735d) {
                return;
            }
            try {
                this.f131733b.f131724b.accept(t11);
                this.f131732a.onNext(t11);
                try {
                    this.f131733b.f131725c.accept(t11);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    onError(th2);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                onError(th3);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131734c, subscription)) {
                this.f131734c = subscription;
                try {
                    this.f131733b.f131729g.accept(subscription);
                    this.f131732a.onSubscribe(this);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    subscription.cancel();
                    this.f131732a.onSubscribe(EmptySubscription.INSTANCE);
                    onError(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            try {
                this.f131733b.f131730h.accept(j11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
            this.f131734c.request(j11);
        }

        public a(Subscriber<? super T> subscriber, C34740i<T> c34740i) {
            this.f131732a = subscriber;
            this.f131733b = c34740i;
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131723a.mo138371F();
    }

    public C34740i(AbstractC40645a<T> abstractC40645a, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super T> interfaceC39432g2, InterfaceC39432g<? super Throwable> interfaceC39432g3, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2, InterfaceC39432g<? super Subscription> interfaceC39432g4, InterfaceC39442q interfaceC39442q, InterfaceC39426a interfaceC39426a3) {
        this.f131723a = abstractC40645a;
        this.f131724b = (InterfaceC39432g) C34394a.m138170g(interfaceC39432g, "onNext is null");
        this.f131725c = (InterfaceC39432g) C34394a.m138170g(interfaceC39432g2, "onAfterNext is null");
        this.f131726d = (InterfaceC39432g) C34394a.m138170g(interfaceC39432g3, "onError is null");
        this.f131727e = (InterfaceC39426a) C34394a.m138170g(interfaceC39426a, "onComplete is null");
        this.f131728f = (InterfaceC39426a) C34394a.m138170g(interfaceC39426a2, "onAfterTerminated is null");
        this.f131729g = (InterfaceC39432g) C34394a.m138170g(interfaceC39432g4, "onSubscribe is null");
        this.f131730h = (InterfaceC39442q) C34394a.m138170g(interfaceC39442q, "onRequest is null");
        this.f131731i = (InterfaceC39426a) C34394a.m138170g(interfaceC39426a3, "onCancel is null");
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super T>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        int length = subscriberArr.length;
        Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
        for (int i11 = 0; i11 < length; i11++) {
            subscriberArr2[i11] = new a(subscriberArr[i11], this);
        }
        this.f131723a.mo138372Q(subscriberArr2);
    }
}
