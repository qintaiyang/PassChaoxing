package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.C34881y;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34534r<T, R> extends AbstractC34488a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends C34881y<R>> f130600b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.r$a */
    public static final class a<T, R> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f130601a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends C34881y<R>> f130602b;

        /* renamed from: c */
        public boolean f130603c;

        /* renamed from: d */
        public Subscription f130604d;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130604d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130603c) {
                return;
            }
            this.f130603c = true;
            this.f130601a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130603c) {
                C41128a.m166350Y(th2);
            } else {
                this.f130603c = true;
                this.f130601a.onError(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130603c) {
                if (t11 instanceof C34881y) {
                    C34881y c34881y = (C34881y) t11;
                    if (c34881y.m138804g()) {
                        C41128a.m166350Y(c34881y.m138801d());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                C34881y c34881y2 = (C34881y) C34394a.m138170g(this.f130602b.apply(t11), "The selector returned a null Notification");
                if (c34881y2.m138804g()) {
                    this.f130604d.cancel();
                    onError(c34881y2.m138801d());
                } else if (!c34881y2.m138803f()) {
                    this.f130601a.onNext((Object) c34881y2.m138802e());
                } else {
                    this.f130604d.cancel();
                    onComplete();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130604d.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130604d, subscription)) {
                this.f130604d = subscription;
                this.f130601a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130604d.request(j11);
        }

        public a(Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends C34881y<R>> interfaceC39440o) {
            this.f130601a = subscriber;
            this.f130602b = interfaceC39440o;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, this.f130600b));
    }

    public C34534r(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends C34881y<R>> interfaceC39440o) {
        super(abstractC34821j);
        this.f130600b = interfaceC39440o;
    }
}
