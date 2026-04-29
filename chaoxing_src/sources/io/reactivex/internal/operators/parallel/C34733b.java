package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import r40.InterfaceC39432g;
import t40.InterfaceC40177a;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34733b<T> extends AbstractC40645a<T> {

    /* renamed from: a */
    public final AbstractC40645a<T> f131662a;

    /* renamed from: b */
    public final InterfaceC39432g<? super T> f131663b;

    /* renamed from: c */
    public final InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> f131664c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.b$b */
    public static final class b<T> implements InterfaceC40177a<T>, Subscription {

        /* renamed from: a */
        public final InterfaceC40177a<? super T> f131666a;

        /* renamed from: b */
        public final InterfaceC39432g<? super T> f131667b;

        /* renamed from: c */
        public final InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> f131668c;

        /* renamed from: d */
        public Subscription f131669d;

        /* renamed from: e */
        public boolean f131670e;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f131669d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131670e) {
                return;
            }
            this.f131670e = true;
            this.f131666a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131670e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131670e = true;
                this.f131666a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131669d, subscription)) {
                this.f131669d = subscription;
                this.f131666a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f131669d.request(j11);
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            int i11;
            if (this.f131670e) {
                return false;
            }
            long j11 = 0;
            do {
                try {
                    this.f131667b.accept(t11);
                    return this.f131666a.tryOnNext(t11);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    try {
                        j11++;
                        i11 = a.f131665a[((ParallelFailureHandling) C34394a.m138170g(this.f131668c.apply(Long.valueOf(j11), th2), "The errorHandler returned a null item")).ordinal()];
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

        public b(InterfaceC40177a<? super T> interfaceC40177a, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
            this.f131666a = interfaceC40177a;
            this.f131667b = interfaceC39432g;
            this.f131668c = interfaceC39428c;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (!tryOnNext(t11) && !this.f131670e) {
                this.f131669d.request(1L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.b$c */
    public static final class c<T> implements InterfaceC40177a<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f131671a;

        /* renamed from: b */
        public final InterfaceC39432g<? super T> f131672b;

        /* renamed from: c */
        public final InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> f131673c;

        /* renamed from: d */
        public Subscription f131674d;

        /* renamed from: e */
        public boolean f131675e;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f131674d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131675e) {
                return;
            }
            this.f131675e = true;
            this.f131671a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131675e) {
                C41128a.m166350Y(th2);
            } else {
                this.f131675e = true;
                this.f131671a.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131674d, subscription)) {
                this.f131674d = subscription;
                this.f131671a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f131674d.request(j11);
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            int i11;
            if (this.f131675e) {
                return false;
            }
            long j11 = 0;
            do {
                try {
                    this.f131672b.accept(t11);
                    this.f131671a.onNext(t11);
                    return true;
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    try {
                        j11++;
                        i11 = a.f131665a[((ParallelFailureHandling) C34394a.m138170g(this.f131673c.apply(Long.valueOf(j11), th2), "The errorHandler returned a null item")).ordinal()];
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

        public c(Subscriber<? super T> subscriber, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
            this.f131671a = subscriber;
            this.f131672b = interfaceC39432g;
            this.f131673c = interfaceC39428c;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (!tryOnNext(t11)) {
                this.f131674d.request(1L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f131665a;

        static {
            int[] iArr = new int[ParallelFailureHandling.values().length];
            f131665a = iArr;
            try {
                iArr[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131665a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f131665a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131662a.mo138371F();
    }

    public C34733b(AbstractC40645a<T> abstractC40645a, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
        this.f131662a = abstractC40645a;
        this.f131663b = interfaceC39432g;
        this.f131664c = interfaceC39428c;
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
            Subscriber<? super T> subscriber = subscriberArr[i11];
            if (subscriber instanceof InterfaceC40177a) {
                subscriberArr2[i11] = new b((InterfaceC40177a) subscriber, this.f131663b, this.f131664c);
            } else {
                subscriberArr2[i11] = new c(subscriber, this.f131663b, this.f131664c);
            }
        }
        this.f131662a.mo138372Q(subscriberArr2);
    }
}
