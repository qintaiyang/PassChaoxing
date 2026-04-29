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
public final class FlowableRangeLong extends AbstractC34821j<Long> {

    /* renamed from: a */
    public final long f130245a;

    /* renamed from: b */
    public final long f130246b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BaseRangeSubscription extends BasicQueueSubscription<Long> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;
        final long end;
        long index;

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
        public final Long poll() {
            long j11 = this.index;
            if (j11 == this.end) {
                return null;
            }
            this.index = 1 + j11;
            return Long.valueOf(j11);
        }

        @Override // t40.InterfaceC40187k
        public final int requestFusion(int i11) {
            return i11 & 1;
        }

        public BaseRangeSubscription(long j11, long j12) {
            this.index = j11;
            this.end = j12;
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
        final InterfaceC40177a<? super Long> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        public void fastPath() {
            long j11 = this.end;
            InterfaceC40177a<? super Long> interfaceC40177a = this.downstream;
            for (long j12 = this.index; j12 != j11; j12++) {
                if (this.cancelled) {
                    return;
                }
                interfaceC40177a.tryOnNext(Long.valueOf(j12));
            }
            if (this.cancelled) {
                return;
            }
            interfaceC40177a.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
        
            r12.index = r2;
            r13 = addAndGet(-r7);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            long j12 = this.end;
            long j13 = this.index;
            InterfaceC40177a<? super Long> interfaceC40177a = this.downstream;
            do {
                long j14 = 0;
                while (true) {
                    if (j14 == j11 || j13 == j12) {
                        if (j13 == j12) {
                            if (this.cancelled) {
                                return;
                            }
                            interfaceC40177a.onComplete();
                            return;
                        } else {
                            j11 = get();
                            if (j14 == j11) {
                                break;
                            }
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        if (interfaceC40177a.tryOnNext(Long.valueOf(j13))) {
                            j14++;
                        }
                        j13++;
                    }
                }
            } while (j11 != 0);
        }

        public RangeConditionalSubscription(InterfaceC40177a<? super Long> interfaceC40177a, long j11, long j12) {
            super(j11, j12);
            this.downstream = interfaceC40177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RangeSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final Subscriber<? super Long> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        public void fastPath() {
            long j11 = this.end;
            Subscriber<? super Long> subscriber = this.downstream;
            for (long j12 = this.index; j12 != j11; j12++) {
                if (this.cancelled) {
                    return;
                }
                subscriber.onNext(Long.valueOf(j12));
            }
            if (this.cancelled) {
                return;
            }
            subscriber.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        
            r11.index = r2;
            r12 = addAndGet(-r7);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            long j12 = this.end;
            long j13 = this.index;
            Subscriber<? super Long> subscriber = this.downstream;
            do {
                long j14 = 0;
                while (true) {
                    if (j14 == j11 || j13 == j12) {
                        if (j13 == j12) {
                            if (this.cancelled) {
                                return;
                            }
                            subscriber.onComplete();
                            return;
                        } else {
                            j11 = get();
                            if (j14 == j11) {
                                break;
                            }
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        subscriber.onNext(Long.valueOf(j13));
                        j14++;
                        j13++;
                    }
                }
            } while (j11 != 0);
        }

        public RangeSubscription(Subscriber<? super Long> subscriber, long j11, long j12) {
            super(j11, j12);
            this.downstream = subscriber;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super Long> subscriber) {
        if (subscriber instanceof InterfaceC40177a) {
            subscriber.onSubscribe(new RangeConditionalSubscription((InterfaceC40177a) subscriber, this.f130245a, this.f130246b));
        } else {
            subscriber.onSubscribe(new RangeSubscription(subscriber, this.f130245a, this.f130246b));
        }
    }

    public FlowableRangeLong(long j11, long j12) {
        this.f130245a = j11;
        this.f130246b = j11 + j12;
    }
}
