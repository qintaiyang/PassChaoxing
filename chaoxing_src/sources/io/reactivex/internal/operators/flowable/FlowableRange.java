package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import t40.InterfaceC40177a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableRange extends AbstractC34821j<Integer> {

    /* renamed from: a */
    public final int f130243a;

    /* renamed from: b */
    public final int f130244b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BaseRangeSubscription extends BasicQueueSubscription<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;
        final int end;
        int index;

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
        }

        public abstract void fastPath();

        public abstract void slowPath(long j11);

        @Override // t40.InterfaceC40191o
        public final void clear() {
            this.index = this.end;
        }

        @Override // t40.InterfaceC40191o
        public final boolean isEmpty() {
            return this.index == this.end;
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public final Integer poll() {
            int i11 = this.index;
            if (i11 == this.end) {
                return null;
            }
            this.index = i11 + 1;
            return Integer.valueOf(i11);
        }

        @Override // t40.InterfaceC40187k
        public final int requestFusion(int i11) {
            return i11 & 1;
        }

        public BaseRangeSubscription(int i11, int i12) {
            this.index = i11;
            this.end = i12;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j11) {
            if (SubscriptionHelper.validate(j11) && C34806b.m138454a(this, j11) == 0) {
                if (j11 == Long.MAX_VALUE) {
                    fastPath();
                } else {
                    slowPath(j11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RangeConditionalSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final InterfaceC40177a<? super Integer> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        public void fastPath() {
            int i11 = this.end;
            InterfaceC40177a<? super Integer> interfaceC40177a = this.downstream;
            for (int i12 = this.index; i12 != i11; i12++) {
                if (this.cancelled) {
                    return;
                }
                interfaceC40177a.tryOnNext(Integer.valueOf(i12));
            }
            if (this.cancelled) {
                return;
            }
            interfaceC40177a.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
        
            r9.index = r1;
            r10 = addAndGet(-r5);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            int i11 = this.end;
            int i12 = this.index;
            InterfaceC40177a<? super Integer> interfaceC40177a = this.downstream;
            do {
                long j12 = 0;
                while (true) {
                    if (j12 == j11 || i12 == i11) {
                        if (i12 == i11) {
                            if (this.cancelled) {
                                return;
                            }
                            interfaceC40177a.onComplete();
                            return;
                        } else {
                            j11 = get();
                            if (j12 == j11) {
                                break;
                            }
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        if (interfaceC40177a.tryOnNext(Integer.valueOf(i12))) {
                            j12++;
                        }
                        i12++;
                    }
                }
            } while (j11 != 0);
        }

        public RangeConditionalSubscription(InterfaceC40177a<? super Integer> interfaceC40177a, int i11, int i12) {
            super(i11, i12);
            this.downstream = interfaceC40177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RangeSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final Subscriber<? super Integer> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        public void fastPath() {
            int i11 = this.end;
            Subscriber<? super Integer> subscriber = this.downstream;
            for (int i12 = this.index; i12 != i11; i12++) {
                if (this.cancelled) {
                    return;
                }
                subscriber.onNext(Integer.valueOf(i12));
            }
            if (this.cancelled) {
                return;
            }
            subscriber.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
        
            r9.index = r1;
            r10 = addAndGet(-r5);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            int i11 = this.end;
            int i12 = this.index;
            Subscriber<? super Integer> subscriber = this.downstream;
            do {
                long j12 = 0;
                while (true) {
                    if (j12 == j11 || i12 == i11) {
                        if (i12 == i11) {
                            if (this.cancelled) {
                                return;
                            }
                            subscriber.onComplete();
                            return;
                        } else {
                            j11 = get();
                            if (j12 == j11) {
                                break;
                            }
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        subscriber.onNext(Integer.valueOf(i12));
                        j12++;
                        i12++;
                    }
                }
            } while (j11 != 0);
        }

        public RangeSubscription(Subscriber<? super Integer> subscriber, int i11, int i12) {
            super(i11, i12);
            this.downstream = subscriber;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super Integer> subscriber) {
        if (subscriber instanceof InterfaceC40177a) {
            subscriber.onSubscribe(new RangeConditionalSubscription((InterfaceC40177a) subscriber, this.f130243a, this.f130244b));
        } else {
            subscriber.onSubscribe(new RangeSubscription(subscriber, this.f130243a, this.f130244b));
        }
    }

    public FlowableRange(int i11, int i12) {
        this.f130243a = i11;
        this.f130244b = i11 + i12;
    }
}
