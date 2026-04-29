package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqual;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import r40.InterfaceC39429d;
import t40.InterfaceC40178b;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableSequenceEqualSingle<T> extends AbstractC34356i0<Boolean> implements InterfaceC40178b<Boolean> {

    /* renamed from: a */
    public final Publisher<? extends T> f130294a;

    /* renamed from: b */
    public final Publisher<? extends T> f130295b;

    /* renamed from: c */
    public final InterfaceC39429d<? super T, ? super T> f130296c;

    /* renamed from: d */
    public final int f130297d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EqualCoordinator<T> extends AtomicInteger implements InterfaceC34340b, FlowableSequenceEqual.InterfaceC34477a {
        private static final long serialVersionUID = -6178010334400373240L;
        final InterfaceC39429d<? super T, ? super T> comparer;
        final InterfaceC34826l0<? super Boolean> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final FlowableSequenceEqual.EqualSubscriber<T> first;
        final FlowableSequenceEqual.EqualSubscriber<T> second;

        /* renamed from: v1 */
        T f130298v1;

        /* renamed from: v2 */
        T f130299v2;

        public void cancelAndClear() {
            this.first.cancel();
            this.first.clear();
            this.second.cancel();
            this.second.clear();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.first.cancel();
            this.second.cancel();
            if (getAndIncrement() == 0) {
                this.first.clear();
                this.second.clear();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.InterfaceC34477a
        public void innerError(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                drain();
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.first.get() == SubscriptionHelper.CANCELLED;
        }

        public void subscribe(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
            publisher.subscribe(this.first);
            publisher2.subscribe(this.second);
        }

        public EqualCoordinator(InterfaceC34826l0<? super Boolean> interfaceC34826l0, int i11, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
            this.downstream = interfaceC34826l0;
            this.comparer = interfaceC39429d;
            this.first = new FlowableSequenceEqual.EqualSubscriber<>(this, i11);
            this.second = new FlowableSequenceEqual.EqualSubscriber<>(this, i11);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.InterfaceC34477a
        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    InterfaceC40191o<T> interfaceC40191o = this.first.queue;
                    InterfaceC40191o<T> interfaceC40191o2 = this.second.queue;
                    if (interfaceC40191o != null && interfaceC40191o2 != null) {
                        while (!isDisposed()) {
                            if (this.error.get() != null) {
                                cancelAndClear();
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                            boolean z12 = this.first.done;
                            T tPoll = this.f130298v1;
                            if (tPoll == null) {
                                try {
                                    tPoll = interfaceC40191o.poll();
                                    this.f130298v1 = tPoll;
                                } catch (Throwable th2) {
                                    C34348a.m137958b(th2);
                                    cancelAndClear();
                                    this.error.addThrowable(th2);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                            boolean z13 = false;
                            if (tPoll == null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            boolean z14 = this.second.done;
                            T tPoll2 = this.f130299v2;
                            if (tPoll2 == null) {
                                try {
                                    tPoll2 = interfaceC40191o2.poll();
                                    this.f130299v2 = tPoll2;
                                } catch (Throwable th3) {
                                    C34348a.m137958b(th3);
                                    cancelAndClear();
                                    this.error.addThrowable(th3);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                            if (tPoll2 == null) {
                                z13 = true;
                            }
                            if (z12 && z14 && z11 && z13) {
                                this.downstream.onSuccess(Boolean.TRUE);
                                return;
                            }
                            if (z12 && z14 && z11 != z13) {
                                cancelAndClear();
                                this.downstream.onSuccess(Boolean.FALSE);
                                return;
                            }
                            if (!z11 && !z13) {
                                try {
                                    if (!this.comparer.test(tPoll, tPoll2)) {
                                        cancelAndClear();
                                        this.downstream.onSuccess(Boolean.FALSE);
                                        return;
                                    } else {
                                        this.f130298v1 = null;
                                        this.f130299v2 = null;
                                        this.first.request();
                                        this.second.request();
                                    }
                                } catch (Throwable th4) {
                                    C34348a.m137958b(th4);
                                    cancelAndClear();
                                    this.error.addThrowable(th4);
                                    this.downstream.onError(this.error.terminate());
                                    return;
                                }
                            }
                        }
                        this.first.clear();
                        this.second.clear();
                        return;
                    }
                    if (isDisposed()) {
                        this.first.clear();
                        this.second.clear();
                        return;
                    } else if (this.error.get() != null) {
                        cancelAndClear();
                        this.downstream.onError(this.error.terminate());
                        return;
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(interfaceC34826l0, this.f130297d, this.f130296c);
        interfaceC34826l0.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe(this.f130294a, this.f130295b);
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<Boolean> mo138200c() {
        return C41128a.m166341P(new FlowableSequenceEqual(this.f130294a, this.f130295b, this.f130296c, this.f130297d));
    }

    public FlowableSequenceEqualSingle(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, InterfaceC39429d<? super T, ? super T> interfaceC39429d, int i11) {
        this.f130294a = publisher;
        this.f130295b = publisher2;
        this.f130296c = interfaceC39429d;
        this.f130297d = i11;
    }
}
