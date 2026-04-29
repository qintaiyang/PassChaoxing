package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import r40.InterfaceC39443r;
import t40.InterfaceC40177a;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34735d<T> extends AbstractC40645a<T> {

    /* renamed from: a */
    public final AbstractC40645a<T> f131683a;

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f131684b;

    /* renamed from: c */
    public final InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> f131685c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.d$b */
    public static abstract class b<T> implements InterfaceC40177a<T>, Subscription {

        /* renamed from: a */
        public final InterfaceC39443r<? super T> f131687a;

        /* renamed from: b */
        public final InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> f131688b;

        /* renamed from: c */
        public Subscription f131689c;

        /* renamed from: d */
        public boolean f131690d;

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f131689c.cancel();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j11) {
            this.f131689c.request(j11);
        }

        public b(InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
            this.f131687a = interfaceC39443r;
            this.f131688b = interfaceC39428c;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t11) {
            if (!tryOnNext(t11) && !this.f131690d) {
                this.f131689c.request(1L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.d$c */
    public static final class c<T> extends b<T> {

        /* renamed from: e */
        public final InterfaceC40177a<? super T> f131691e;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131690d) {
                return;
            }
            this.f131690d = true;
            this.f131691e.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131690d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131690d = true;
                this.f131691e.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131689c, subscription)) {
                this.f131689c = subscription;
                this.f131691e.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            int i11;
            if (!this.f131690d) {
                long j11 = 0;
                do {
                    try {
                        return this.f131687a.test(t11) && this.f131691e.tryOnNext(t11);
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        try {
                            j11++;
                            i11 = a.f131686a[((ParallelFailureHandling) C34394a.m138170g(this.f131688b.apply(Long.valueOf(j11), th2), "The errorHandler returned a null item")).ordinal()];
                        } catch (Throwable th3) {
                            C34348a.m137958b(th3);
                            cancel();
                            onError(new CompositeException(th2, th3));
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
            return false;
        }

        public c(InterfaceC40177a<? super T> interfaceC40177a, InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
            super(interfaceC39443r, interfaceC39428c);
            this.f131691e = interfaceC40177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.d$d */
    public static final class d<T> extends b<T> {

        /* renamed from: e */
        public final Subscriber<? super T> f131692e;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131690d) {
                return;
            }
            this.f131690d = true;
            this.f131692e.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131690d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131690d = true;
                this.f131692e.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131689c, subscription)) {
                this.f131689c = subscription;
                this.f131692e.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            int i11;
            if (!this.f131690d) {
                long j11 = 0;
                do {
                    try {
                        if (!this.f131687a.test(t11)) {
                            return false;
                        }
                        this.f131692e.onNext(t11);
                        return true;
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        try {
                            j11++;
                            i11 = a.f131686a[((ParallelFailureHandling) C34394a.m138170g(this.f131688b.apply(Long.valueOf(j11), th2), "The errorHandler returned a null item")).ordinal()];
                        } catch (Throwable th3) {
                            C34348a.m137958b(th3);
                            cancel();
                            onError(new CompositeException(th2, th3));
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
            return false;
        }

        public d(Subscriber<? super T> subscriber, InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
            super(interfaceC39443r, interfaceC39428c);
            this.f131692e = subscriber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f131686a;

        static {
            int[] iArr = new int[ParallelFailureHandling.values().length];
            f131686a = iArr;
            try {
                iArr[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f131686a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f131686a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131683a.mo138371F();
    }

    public C34735d(AbstractC40645a<T> abstractC40645a, InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39428c<? super Long, ? super Throwable, ParallelFailureHandling> interfaceC39428c) {
        this.f131683a = abstractC40645a;
        this.f131684b = interfaceC39443r;
        this.f131685c = interfaceC39428c;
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
                subscriberArr2[i11] = new c((InterfaceC40177a) subscriber, this.f131684b, this.f131685c);
            } else {
                subscriberArr2[i11] = new d(subscriber, this.f131684b, this.f131685c);
            }
        }
        this.f131683a.mo138372Q(subscriberArr2);
    }
}
