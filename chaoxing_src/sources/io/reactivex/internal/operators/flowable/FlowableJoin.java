package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.C34339a;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p001a0.AbstractC0000a;
import r40.InterfaceC39428c;
import r40.InterfaceC39440o;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC34488a<TLeft, R> {

    /* renamed from: b */
    public final Publisher<? extends TRight> f130188b;

    /* renamed from: c */
    public final InterfaceC39440o<? super TLeft, ? extends Publisher<TLeftEnd>> f130189c;

    /* renamed from: d */
    public final InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> f130190d;

    /* renamed from: e */
    public final InterfaceC39428c<? super TLeft, ? super TRight, ? extends R> f130191e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, FlowableGroupJoin.InterfaceC34449a {
        private static final long serialVersionUID = -6071216598687999801L;
        volatile boolean cancelled;
        final Subscriber<? super R> downstream;
        final InterfaceC39440o<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
        int leftIndex;
        final InterfaceC39428c<? super TLeft, ? super TRight, ? extends R> resultSelector;
        final InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
        int rightIndex;
        static final Integer LEFT_VALUE = 1;
        static final Integer RIGHT_VALUE = 2;
        static final Integer LEFT_CLOSE = 3;
        static final Integer RIGHT_CLOSE = 4;
        final AtomicLong requested = new AtomicLong();
        final C34339a disposables = new C34339a();
        final C34772a<Object> queue = new C34772a<>(AbstractC34821j.bufferSize());
        final Map<Integer, TLeft> lefts = new LinkedHashMap();
        final Map<Integer, TRight> rights = new LinkedHashMap();
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final AtomicInteger active = new AtomicInteger(2);

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.InterfaceC34449a
        public void innerClose(boolean z11, FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                try {
                    this.queue.offer(z11 ? LEFT_CLOSE : RIGHT_CLOSE, leftRightEndSubscriber);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.InterfaceC34449a
        public void innerValue(boolean z11, Object obj) {
            synchronized (this) {
                try {
                    this.queue.offer(z11 ? LEFT_VALUE : RIGHT_VALUE, obj);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelAll();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void cancelAll() {
            this.disposables.dispose();
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            C34772a<Object> c34772a = this.queue;
            Subscriber<? super R> subscriber = this.downstream;
            boolean z11 = true;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (this.error.get() != null) {
                    c34772a.clear();
                    cancelAll();
                    errorAll(subscriber);
                    return;
                }
                boolean z12 = this.active.get() == 0;
                Integer num = (Integer) c34772a.poll();
                boolean z13 = num == null;
                if (z12 && z13) {
                    this.lefts.clear();
                    this.rights.clear();
                    this.disposables.dispose();
                    subscriber.onComplete();
                    return;
                }
                if (z13) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = c34772a.poll();
                    if (num == LEFT_VALUE) {
                        int i11 = this.leftIndex;
                        this.leftIndex = i11 + 1;
                        this.lefts.put(Integer.valueOf(i11), objPoll);
                        try {
                            Publisher publisher = (Publisher) C34394a.m138170g(this.leftEnd.apply(objPoll), "The leftEnd returned a null Publisher");
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber = new FlowableGroupJoin.LeftRightEndSubscriber(this, z11, i11);
                            this.disposables.mo137940c(leftRightEndSubscriber);
                            publisher.subscribe(leftRightEndSubscriber);
                            if (this.error.get() != null) {
                                c34772a.clear();
                                cancelAll();
                                errorAll(subscriber);
                                return;
                            }
                            long j11 = this.requested.get();
                            Iterator<TRight> it = this.rights.values().iterator();
                            long j12 = 0;
                            while (it.hasNext()) {
                                try {
                                    AbstractC0000a.b bVar = (Object) C34394a.m138170g(this.resultSelector.apply(objPoll, it.next()), "The resultSelector returned a null value");
                                    if (j12 == j11) {
                                        ExceptionHelper.m138442a(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        c34772a.clear();
                                        cancelAll();
                                        errorAll(subscriber);
                                        return;
                                    }
                                    subscriber.onNext(bVar);
                                    j12++;
                                } catch (Throwable th2) {
                                    fail(th2, subscriber, c34772a);
                                    return;
                                }
                            }
                            if (j12 != 0) {
                                C34806b.m138458e(this.requested, j12);
                            }
                        } catch (Throwable th3) {
                            fail(th3, subscriber, c34772a);
                            return;
                        }
                    } else if (num == RIGHT_VALUE) {
                        int i12 = this.rightIndex;
                        this.rightIndex = i12 + 1;
                        this.rights.put(Integer.valueOf(i12), objPoll);
                        try {
                            Publisher publisher2 = (Publisher) C34394a.m138170g(this.rightEnd.apply(objPoll), "The rightEnd returned a null Publisher");
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber2 = new FlowableGroupJoin.LeftRightEndSubscriber(this, false, i12);
                            this.disposables.mo137940c(leftRightEndSubscriber2);
                            publisher2.subscribe(leftRightEndSubscriber2);
                            if (this.error.get() != null) {
                                c34772a.clear();
                                cancelAll();
                                errorAll(subscriber);
                                return;
                            }
                            long j13 = this.requested.get();
                            Iterator<TLeft> it2 = this.lefts.values().iterator();
                            long j14 = 0;
                            while (it2.hasNext()) {
                                try {
                                    AbstractC0000a.b bVar2 = (Object) C34394a.m138170g(this.resultSelector.apply(it2.next(), objPoll), "The resultSelector returned a null value");
                                    if (j14 == j13) {
                                        ExceptionHelper.m138442a(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        c34772a.clear();
                                        cancelAll();
                                        errorAll(subscriber);
                                        return;
                                    }
                                    subscriber.onNext(bVar2);
                                    j14++;
                                } catch (Throwable th4) {
                                    fail(th4, subscriber, c34772a);
                                    return;
                                }
                            }
                            if (j14 != 0) {
                                C34806b.m138458e(this.requested, j14);
                            }
                        } catch (Throwable th5) {
                            fail(th5, subscriber, c34772a);
                            return;
                        }
                    } else if (num == LEFT_CLOSE) {
                        FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber3 = (FlowableGroupJoin.LeftRightEndSubscriber) objPoll;
                        this.lefts.remove(Integer.valueOf(leftRightEndSubscriber3.index));
                        this.disposables.mo137938a(leftRightEndSubscriber3);
                    } else if (num == RIGHT_CLOSE) {
                        FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber4 = (FlowableGroupJoin.LeftRightEndSubscriber) objPoll;
                        this.rights.remove(Integer.valueOf(leftRightEndSubscriber4.index));
                        this.disposables.mo137938a(leftRightEndSubscriber4);
                    }
                    z11 = true;
                }
            }
            c34772a.clear();
        }

        public void errorAll(Subscriber<?> subscriber) {
            Throwable thM138444c = ExceptionHelper.m138444c(this.error);
            this.lefts.clear();
            this.rights.clear();
            subscriber.onError(thM138444c);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.InterfaceC34449a
        public void innerCloseError(Throwable th2) {
            if (ExceptionHelper.m138442a(this.error, th2)) {
                drain();
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.InterfaceC34449a
        public void innerComplete(FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber) {
            this.disposables.mo137939b(leftRightSubscriber);
            this.active.decrementAndGet();
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.InterfaceC34449a
        public void innerError(Throwable th2) {
            if (!ExceptionHelper.m138442a(this.error, th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.active.decrementAndGet();
                drain();
            }
        }

        public JoinSubscription(Subscriber<? super R> subscriber, InterfaceC39440o<? super TLeft, ? extends Publisher<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super TLeft, ? super TRight, ? extends R> interfaceC39428c) {
            this.downstream = subscriber;
            this.leftEnd = interfaceC39440o;
            this.rightEnd = interfaceC39440o2;
            this.resultSelector = interfaceC39428c;
        }

        public void fail(Throwable th2, Subscriber<?> subscriber, InterfaceC40191o<?> interfaceC40191o) {
            C34348a.m137958b(th2);
            ExceptionHelper.m138442a(this.error, th2);
            interfaceC40191o.clear();
            cancelAll();
            errorAll(subscriber);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        JoinSubscription joinSubscription = new JoinSubscription(subscriber, this.f130189c, this.f130190d, this.f130191e);
        subscriber.onSubscribe(joinSubscription);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, true);
        joinSubscription.disposables.mo137940c(leftRightSubscriber);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber2 = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, false);
        joinSubscription.disposables.mo137940c(leftRightSubscriber2);
        this.f130373a.subscribe((InterfaceC34831o) leftRightSubscriber);
        this.f130188b.subscribe(leftRightSubscriber2);
    }

    public FlowableJoin(AbstractC34821j<TLeft> abstractC34821j, Publisher<? extends TRight> publisher, InterfaceC39440o<? super TLeft, ? extends Publisher<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super TLeft, ? super TRight, ? extends R> interfaceC39428c) {
        super(abstractC34821j);
        this.f130188b = publisher;
        this.f130189c = interfaceC39440o;
        this.f130190d = interfaceC39440o2;
        this.f130191e = interfaceC39428c;
    }
}
