package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.processors.UnicastProcessor;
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
public final class FlowableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC34488a<TLeft, R> {

    /* renamed from: b */
    public final Publisher<? extends TRight> f130160b;

    /* renamed from: c */
    public final InterfaceC39440o<? super TLeft, ? extends Publisher<TLeftEnd>> f130161c;

    /* renamed from: d */
    public final InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> f130162d;

    /* renamed from: e */
    public final InterfaceC39428c<? super TLeft, ? super AbstractC34821j<TRight>, ? extends R> f130163e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, InterfaceC34449a {
        private static final long serialVersionUID = -6071216598687999801L;
        volatile boolean cancelled;
        final Subscriber<? super R> downstream;
        final InterfaceC39440o<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
        int leftIndex;
        final InterfaceC39428c<? super TLeft, ? super AbstractC34821j<TRight>, ? extends R> resultSelector;
        final InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
        int rightIndex;
        static final Integer LEFT_VALUE = 1;
        static final Integer RIGHT_VALUE = 2;
        static final Integer LEFT_CLOSE = 3;
        static final Integer RIGHT_CLOSE = 4;
        final AtomicLong requested = new AtomicLong();
        final C34339a disposables = new C34339a();
        final C34772a<Object> queue = new C34772a<>(AbstractC34821j.bufferSize());
        final Map<Integer, UnicastProcessor<TRight>> lefts = new LinkedHashMap();
        final Map<Integer, TRight> rights = new LinkedHashMap();
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final AtomicInteger active = new AtomicInteger(2);

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.InterfaceC34449a
        public void innerClose(boolean z11, LeftRightEndSubscriber leftRightEndSubscriber) {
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

        public void errorAll(Subscriber<?> subscriber) {
            Throwable thM138444c = ExceptionHelper.m138444c(this.error);
            Iterator<UnicastProcessor<TRight>> it = this.lefts.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thM138444c);
            }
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
        public void innerComplete(LeftRightSubscriber leftRightSubscriber) {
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

        public GroupJoinSubscription(Subscriber<? super R> subscriber, InterfaceC39440o<? super TLeft, ? extends Publisher<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super TLeft, ? super AbstractC34821j<TRight>, ? extends R> interfaceC39428c) {
            this.downstream = subscriber;
            this.leftEnd = interfaceC39440o;
            this.rightEnd = interfaceC39440o2;
            this.resultSelector = interfaceC39428c;
        }

        public void drain() {
            boolean z11;
            boolean z12;
            if (getAndIncrement() == 0) {
                C34772a<Object> c34772a = this.queue;
                Subscriber<? super R> subscriber = this.downstream;
                int iAddAndGet = 1;
                while (!this.cancelled) {
                    if (this.error.get() != null) {
                        c34772a.clear();
                        cancelAll();
                        errorAll(subscriber);
                        return;
                    }
                    if (this.active.get() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    Integer num = (Integer) c34772a.poll();
                    if (num == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z11 && z12) {
                        Iterator<UnicastProcessor<TRight>> it = this.lefts.values().iterator();
                        while (it.hasNext()) {
                            it.next().onComplete();
                        }
                        this.lefts.clear();
                        this.rights.clear();
                        this.disposables.dispose();
                        subscriber.onComplete();
                        return;
                    }
                    if (z12) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        Object objPoll = c34772a.poll();
                        if (num == LEFT_VALUE) {
                            UnicastProcessor unicastProcessorM138651m = UnicastProcessor.m138651m();
                            int i11 = this.leftIndex;
                            this.leftIndex = i11 + 1;
                            this.lefts.put(Integer.valueOf(i11), unicastProcessorM138651m);
                            try {
                                Publisher publisher = (Publisher) C34394a.m138170g(this.leftEnd.apply(objPoll), "The leftEnd returned a null Publisher");
                                LeftRightEndSubscriber leftRightEndSubscriber = new LeftRightEndSubscriber(this, true, i11);
                                this.disposables.mo137940c(leftRightEndSubscriber);
                                publisher.subscribe(leftRightEndSubscriber);
                                if (this.error.get() != null) {
                                    c34772a.clear();
                                    cancelAll();
                                    errorAll(subscriber);
                                    return;
                                }
                                try {
                                    AbstractC0000a.b bVar = (Object) C34394a.m138170g(this.resultSelector.apply(objPoll, unicastProcessorM138651m), "The resultSelector returned a null value");
                                    if (this.requested.get() != 0) {
                                        subscriber.onNext(bVar);
                                        C34806b.m138458e(this.requested, 1L);
                                        Iterator<TRight> it2 = this.rights.values().iterator();
                                        while (it2.hasNext()) {
                                            unicastProcessorM138651m.onNext(it2.next());
                                        }
                                    } else {
                                        fail(new MissingBackpressureException("Could not emit value due to lack of requests"), subscriber, c34772a);
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    fail(th2, subscriber, c34772a);
                                    return;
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
                                LeftRightEndSubscriber leftRightEndSubscriber2 = new LeftRightEndSubscriber(this, false, i12);
                                this.disposables.mo137940c(leftRightEndSubscriber2);
                                publisher2.subscribe(leftRightEndSubscriber2);
                                if (this.error.get() != null) {
                                    c34772a.clear();
                                    cancelAll();
                                    errorAll(subscriber);
                                    return;
                                } else {
                                    Iterator<UnicastProcessor<TRight>> it3 = this.lefts.values().iterator();
                                    while (it3.hasNext()) {
                                        it3.next().onNext(objPoll);
                                    }
                                }
                            } catch (Throwable th4) {
                                fail(th4, subscriber, c34772a);
                                return;
                            }
                        } else if (num == LEFT_CLOSE) {
                            LeftRightEndSubscriber leftRightEndSubscriber3 = (LeftRightEndSubscriber) objPoll;
                            UnicastProcessor<TRight> unicastProcessorRemove = this.lefts.remove(Integer.valueOf(leftRightEndSubscriber3.index));
                            this.disposables.mo137938a(leftRightEndSubscriber3);
                            if (unicastProcessorRemove != null) {
                                unicastProcessorRemove.onComplete();
                            }
                        } else if (num == RIGHT_CLOSE) {
                            LeftRightEndSubscriber leftRightEndSubscriber4 = (LeftRightEndSubscriber) objPoll;
                            this.rights.remove(Integer.valueOf(leftRightEndSubscriber4.index));
                            this.disposables.mo137938a(leftRightEndSubscriber4);
                        }
                    }
                }
                c34772a.clear();
            }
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LeftRightEndSubscriber extends AtomicReference<Subscription> implements InterfaceC34831o<Object>, InterfaceC34340b {
        private static final long serialVersionUID = 1883890389173668373L;
        final int index;
        final boolean isLeft;
        final InterfaceC34449a parent;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.parent.innerCloseError(th2);
        }

        public LeftRightEndSubscriber(InterfaceC34449a interfaceC34449a, boolean z11, int i11) {
            this.parent = interfaceC34449a;
            this.isLeft = z11;
            this.index = i11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == SubscriptionHelper.CANCELLED) {
                return true;
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (SubscriptionHelper.cancel(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LeftRightSubscriber extends AtomicReference<Subscription> implements InterfaceC34831o<Object>, InterfaceC34340b {
        private static final long serialVersionUID = 1883890389173668373L;
        final boolean isLeft;
        final InterfaceC34449a parent;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.innerComplete(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.parent.innerError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.parent.innerValue(this.isLeft, obj);
        }

        public LeftRightSubscriber(InterfaceC34449a interfaceC34449a, boolean z11) {
            this.parent = interfaceC34449a;
            this.isLeft = z11;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == SubscriptionHelper.CANCELLED) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupJoin$a */
    public interface InterfaceC34449a {
        void innerClose(boolean z11, LeftRightEndSubscriber leftRightEndSubscriber);

        void innerCloseError(Throwable th2);

        void innerComplete(LeftRightSubscriber leftRightSubscriber);

        void innerError(Throwable th2);

        void innerValue(boolean z11, Object obj);
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        GroupJoinSubscription groupJoinSubscription = new GroupJoinSubscription(subscriber, this.f130161c, this.f130162d, this.f130163e);
        subscriber.onSubscribe(groupJoinSubscription);
        LeftRightSubscriber leftRightSubscriber = new LeftRightSubscriber(groupJoinSubscription, true);
        groupJoinSubscription.disposables.mo137940c(leftRightSubscriber);
        LeftRightSubscriber leftRightSubscriber2 = new LeftRightSubscriber(groupJoinSubscription, false);
        groupJoinSubscription.disposables.mo137940c(leftRightSubscriber2);
        this.f130373a.subscribe((InterfaceC34831o) leftRightSubscriber);
        this.f130160b.subscribe(leftRightSubscriber2);
    }

    public FlowableGroupJoin(AbstractC34821j<TLeft> abstractC34821j, Publisher<? extends TRight> publisher, InterfaceC39440o<? super TLeft, ? extends Publisher<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super TLeft, ? super AbstractC34821j<TRight>, ? extends R> interfaceC39428c) {
        super(abstractC34821j);
        this.f130160b = publisher;
        this.f130161c = interfaceC39440o;
        this.f130162d = interfaceC39440o2;
        this.f130163e = interfaceC39428c;
    }
}
