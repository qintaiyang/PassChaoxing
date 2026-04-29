package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeFlatMapIterableFlowable<T, R> extends AbstractC34821j<R> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130726a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> f130727b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements InterfaceC34876t<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        volatile boolean cancelled;
        final Subscriber<? super R> downstream;

        /* renamed from: it */
        volatile Iterator<? extends R> f130728it;
        final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> mapper;
        boolean outputFused;
        final AtomicLong requested = new AtomicLong();
        InterfaceC34340b upstream;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.f130728it = null;
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        public void fastPath(Subscriber<? super R> subscriber, Iterator<? extends R> it) {
            while (!this.cancelled) {
                try {
                    subscriber.onNext(it.next());
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            subscriber.onComplete();
                            return;
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        subscriber.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    subscriber.onError(th3);
                    return;
                }
            }
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.f130728it == null;
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            try {
                Iterator<? extends R> it = this.mapper.apply(t11).iterator();
                if (!it.hasNext()) {
                    this.downstream.onComplete();
                } else {
                    this.f130728it = it;
                    drain();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.downstream.onError(th2);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f130728it;
            if (it == null) {
                return null;
            }
            R r11 = (R) C34394a.m138170g(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f130728it = null;
            }
            return r11;
        }

        public FlatMapIterableObserver(Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o) {
            this.downstream = subscriber;
            this.mapper = interfaceC39440o;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.downstream;
                Iterator<? extends R> it = this.f130728it;
                if (this.outputFused && it != null) {
                    subscriber.onNext(null);
                    subscriber.onComplete();
                    return;
                }
                int iAddAndGet = 1;
                while (true) {
                    if (it != null) {
                        long j11 = this.requested.get();
                        if (j11 == Long.MAX_VALUE) {
                            fastPath(subscriber, it);
                            return;
                        }
                        long j12 = 0;
                        while (j12 != j11) {
                            if (!this.cancelled) {
                                try {
                                    subscriber.onNext((Object) C34394a.m138170g(it.next(), "The iterator returned a null value"));
                                    if (!this.cancelled) {
                                        j12++;
                                        try {
                                            if (!it.hasNext()) {
                                                subscriber.onComplete();
                                                return;
                                            }
                                        } catch (Throwable th2) {
                                            C34348a.m137958b(th2);
                                            subscriber.onError(th2);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    C34348a.m137958b(th3);
                                    subscriber.onError(th3);
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (j12 != 0) {
                            C34806b.m138458e(this.requested, j12);
                        }
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                    if (it == null) {
                        it = this.f130728it;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                drain();
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        this.f130726a.subscribe(new FlatMapIterableObserver(subscriber, this.f130727b));
    }

    public MaybeFlatMapIterableFlowable(InterfaceC34879w<T> interfaceC34879w, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o) {
        this.f130726a = interfaceC34879w;
        this.f130727b = interfaceC39440o;
    }
}
