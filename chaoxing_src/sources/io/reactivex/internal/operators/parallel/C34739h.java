package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import r40.InterfaceC39440o;
import t40.InterfaceC40177a;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34739h<T, R> extends AbstractC40645a<R> {

    /* renamed from: a */
    public final AbstractC40645a<T> f131709a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends R> f131710b;

    /* renamed from: c */
    public final InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> f131711c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.h$b */
    public static final class b<T, R> implements InterfaceC40177a<T>, Subscription {

        /* renamed from: a */
        public final InterfaceC40177a<? super R> f131713a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends R> f131714b;

        /* renamed from: c */
        public final InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> f131715c;

        /* renamed from: d */
        public Subscription f131716d;

        /* renamed from: e */
        public boolean f131717e;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f131716d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131717e) {
                return;
            }
            this.f131717e = true;
            this.f131713a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131717e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131717e = true;
                this.f131713a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131716d, subscription)) {
                this.f131716d = subscription;
                this.f131713a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f131716d.request(j11);
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            int i11;
            if (this.f131717e) {
                return false;
            }
            long j11 = 0;
            do {
                try {
                    return this.f131713a.tryOnNext(C34394a.m138170g(this.f131714b.apply(t11), "The mapper returned a null value"));
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    try {
                        j11++;
                        i11 = a.f131712a[((ParallelFailureHandling) C34394a.m138170g(this.f131715c.apply(Long.valueOf(j11), th2), "The errorHandler returned a null item")).ordinal()];
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        cancel();
                        onError(new CompositeException(th2, th3));
                        return false;
                    }
                }
            } while (i11 == 1);
            if (i11 != 2) {
                if (i11 != 3) {
                    cancel();
                    onError(th2);
                    return false;
                }
                cancel();
                onComplete();
            }
            return false;
        }

        public b(InterfaceC40177a<? super R> interfaceC40177a, InterfaceC39440o<? super T, ? extends R> interfaceC39440o, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
            this.f131713a = interfaceC40177a;
            this.f131714b = interfaceC39440o;
            this.f131715c = interfaceC39428c;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (!tryOnNext(t11) && !this.f131717e) {
                this.f131716d.request(1L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.h$c */
    public static final class c<T, R> implements InterfaceC40177a<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f131718a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends R> f131719b;

        /* renamed from: c */
        public final InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> f131720c;

        /* renamed from: d */
        public Subscription f131721d;

        /* renamed from: e */
        public boolean f131722e;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f131721d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131722e) {
                return;
            }
            this.f131722e = true;
            this.f131718a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131722e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131722e = true;
                this.f131718a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131721d, subscription)) {
                this.f131721d = subscription;
                this.f131718a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f131721d.request(j11);
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            int i11;
            if (this.f131722e) {
                return false;
            }
            long j11 = 0;
            do {
                try {
                    this.f131718a.onNext(C34394a.m138170g(this.f131719b.apply(t11), "The mapper returned a null value"));
                    return true;
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    try {
                        j11++;
                        i11 = a.f131712a[((ParallelFailureHandling) C34394a.m138170g(this.f131720c.apply(Long.valueOf(j11), th2), "The errorHandler returned a null item")).ordinal()];
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        cancel();
                        onError(new CompositeException(th2, th3));
                        return false;
                    }
                }
            } while (i11 == 1);
            if (i11 != 2) {
                if (i11 != 3) {
                    cancel();
                    onError(th2);
                    return false;
                }
                cancel();
                onComplete();
            }
            return false;
        }

        public c(Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends R> interfaceC39440o, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
            this.f131718a = subscriber;
            this.f131719b = interfaceC39440o;
            this.f131720c = interfaceC39428c;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (!tryOnNext(t11) && !this.f131722e) {
                this.f131721d.request(1L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f131712a;

        static {
            int[] iArr = new int[ParallelFailureHandling.values().length];
            f131712a = iArr;
            try {
                iArr[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131712a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f131712a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131709a.mo138371F();
    }

    public C34739h(AbstractC40645a<T> abstractC40645a, InterfaceC39440o<? super T, ? extends R> interfaceC39440o, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
        this.f131709a = abstractC40645a;
        this.f131710b = interfaceC39440o;
        this.f131711c = interfaceC39428c;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super R>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        int length = subscriberArr.length;
        Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
        for (int i11 = 0; i11 < length; i11++) {
            Subscriber<? super R> subscriber = subscriberArr[i11];
            if (subscriber instanceof InterfaceC40177a) {
                subscriberArr2[i11] = new b((InterfaceC40177a) subscriber, this.f131710b, this.f131711c);
            } else {
                subscriberArr2[i11] = new c(subscriber, this.f131710b, this.f131711c);
            }
        }
        this.f131709a.mo138372Q(subscriberArr2);
    }
}
