package io.reactivex.processors;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34354h0;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38907c;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ReplayProcessor<T> extends AbstractC34858a<T> {

    /* renamed from: d */
    public static final Object[] f132121d = new Object[0];

    /* renamed from: e */
    public static final ReplaySubscription[] f132122e = new ReplaySubscription[0];

    /* renamed from: f */
    public static final ReplaySubscription[] f132123f = new ReplaySubscription[0];

    /* renamed from: a */
    public final InterfaceC34854a<T> f132124a;

    /* renamed from: b */
    public boolean f132125b;

    /* renamed from: c */
    public final AtomicReference<ReplaySubscription<T>[]> f132126c = new AtomicReference<>(f132122e);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplaySubscription<T> extends AtomicInteger implements Subscription {
        private static final long serialVersionUID = 466549804534799122L;
        volatile boolean cancelled;
        final Subscriber<? super T> downstream;
        long emitted;
        Object index;
        final AtomicLong requested = new AtomicLong();
        final ReplayProcessor<T> state;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.state.m138642x(this);
        }

        public ReplaySubscription(Subscriber<? super T> subscriber, ReplayProcessor<T> replayProcessor) {
            this.downstream = subscriber;
            this.state = replayProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                this.state.f132124a.mo138645a(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.processors.ReplayProcessor$a */
    public interface InterfaceC34854a<T> {
        /* renamed from: a */
        void mo138645a(ReplaySubscription<T> replaySubscription);

        void complete();

        void error(Throwable th2);

        Throwable getError();

        @InterfaceC38910f
        T getValue();

        T[] getValues(T[] tArr);

        boolean isDone();

        void next(T t11);

        int size();

        void trimHead();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.processors.ReplayProcessor$b */
    public static final class C34855b<T> implements InterfaceC34854a<T> {

        /* renamed from: a */
        public final int f132127a;

        /* renamed from: b */
        public final long f132128b;

        /* renamed from: c */
        public final TimeUnit f132129c;

        /* renamed from: d */
        public final AbstractC34354h0 f132130d;

        /* renamed from: e */
        public int f132131e;

        /* renamed from: f */
        public volatile TimedNode<T> f132132f;

        /* renamed from: g */
        public TimedNode<T> f132133g;

        /* renamed from: h */
        public Throwable f132134h;

        /* renamed from: i */
        public volatile boolean f132135i;

        /* renamed from: c */
        public int m138647c(TimedNode<T> timedNode) {
            int i11 = 0;
            while (i11 != Integer.MAX_VALUE && (timedNode = timedNode.get()) != null) {
                i11++;
            }
            return i11;
        }

        /* renamed from: b */
        public TimedNode<T> m138646b() {
            TimedNode<T> timedNode;
            TimedNode<T> timedNode2 = this.f132132f;
            long jMo137965e = this.f132130d.mo137965e(this.f132129c) - this.f132128b;
            TimedNode<T> timedNode3 = timedNode2.get();
            while (true) {
                TimedNode<T> timedNode4 = timedNode3;
                timedNode = timedNode2;
                timedNode2 = timedNode4;
                if (timedNode2 == null || timedNode2.time > jMo137965e) {
                    break;
                }
                timedNode3 = timedNode2.get();
            }
            return timedNode;
        }

        /* renamed from: d */
        public void m138648d() {
            int i11 = this.f132131e;
            if (i11 > this.f132127a) {
                this.f132131e = i11 - 1;
                this.f132132f = this.f132132f.get();
            }
            long jMo137965e = this.f132130d.mo137965e(this.f132129c) - this.f132128b;
            TimedNode<T> timedNode = this.f132132f;
            while (this.f132131e > 1) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.f132132f = timedNode;
                    return;
                } else if (timedNode2.time > jMo137965e) {
                    this.f132132f = timedNode;
                    return;
                } else {
                    this.f132131e--;
                    timedNode = timedNode2;
                }
            }
            this.f132132f = timedNode;
        }

        /* renamed from: e */
        public void m138649e() {
            long jMo137965e = this.f132130d.mo137965e(this.f132129c) - this.f132128b;
            TimedNode<T> timedNode = this.f132132f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    if (timedNode.value != null) {
                        this.f132132f = new TimedNode<>(null, 0L);
                        return;
                    } else {
                        this.f132132f = timedNode;
                        return;
                    }
                }
                if (timedNode2.time > jMo137965e) {
                    if (timedNode.value == null) {
                        this.f132132f = timedNode;
                        return;
                    }
                    TimedNode<T> timedNode3 = new TimedNode<>(null, 0L);
                    timedNode3.lazySet(timedNode.get());
                    this.f132132f = timedNode3;
                    return;
                }
                timedNode = timedNode2;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public Throwable getError() {
            return this.f132134h;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        @InterfaceC38910f
        public T getValue() {
            TimedNode<T> timedNode = this.f132132f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    break;
                }
                timedNode = timedNode2;
            }
            if (timedNode.time < this.f132130d.mo137965e(this.f132129c) - this.f132128b) {
                return null;
            }
            return timedNode.value;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public boolean isDone() {
            return this.f132135i;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void next(T t11) {
            TimedNode<T> timedNode = new TimedNode<>(t11, this.f132130d.mo137965e(this.f132129c));
            TimedNode<T> timedNode2 = this.f132133g;
            this.f132133g = timedNode;
            this.f132131e++;
            timedNode2.set(timedNode);
            m138648d();
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void trimHead() {
            if (this.f132132f.value != null) {
                TimedNode<T> timedNode = new TimedNode<>(null, 0L);
                timedNode.lazySet(this.f132132f.get());
                this.f132132f = timedNode;
            }
        }

        public C34855b(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.f132127a = C34394a.m138171h(i11, "maxSize");
            this.f132128b = C34394a.m138172i(j11, "maxAge");
            this.f132129c = (TimeUnit) C34394a.m138170g(timeUnit, "unit is null");
            this.f132130d = (AbstractC34354h0) C34394a.m138170g(abstractC34354h0, "scheduler is null");
            TimedNode<T> timedNode = new TimedNode<>(null, 0L);
            this.f132133g = timedNode;
            this.f132132f = timedNode;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        /* renamed from: a */
        public void mo138645a(ReplaySubscription<T> replaySubscription) {
            boolean z11;
            if (replaySubscription.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = replaySubscription.downstream;
                TimedNode<T> timedNodeM138646b = (TimedNode) replaySubscription.index;
                if (timedNodeM138646b == null) {
                    timedNodeM138646b = m138646b();
                }
                long j11 = replaySubscription.emitted;
                int iAddAndGet = 1;
                do {
                    long j12 = replaySubscription.requested.get();
                    while (j11 != j12) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z12 = this.f132135i;
                        TimedNode<T> timedNode = timedNodeM138646b.get();
                        if (timedNode == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z12 && z11) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th2 = this.f132134h;
                            if (th2 == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(th2);
                                return;
                            }
                        }
                        if (z11) {
                            break;
                        }
                        subscriber.onNext(timedNode.value);
                        j11++;
                        timedNodeM138646b = timedNode;
                    }
                    if (j11 == j12) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        if (this.f132135i && timedNodeM138646b.get() == null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th3 = this.f132134h;
                            if (th3 == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(th3);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = timedNodeM138646b;
                    replaySubscription.emitted = j11;
                    iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void complete() {
            m138649e();
            this.f132135i = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void error(Throwable th2) {
            m138649e();
            this.f132134h = th2;
            this.f132135i = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public T[] getValues(T[] tArr) {
            TimedNode<T> timedNodeM138646b = m138646b();
            int iM138647c = m138647c(timedNodeM138646b);
            if (iM138647c == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < iM138647c) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iM138647c));
            }
            for (int i11 = 0; i11 != iM138647c; i11++) {
                timedNodeM138646b = timedNodeM138646b.get();
                tArr[i11] = timedNodeM138646b.value;
            }
            if (tArr.length > iM138647c) {
                tArr[iM138647c] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public int size() {
            return m138647c(m138646b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.processors.ReplayProcessor$c */
    public static final class C34856c<T> implements InterfaceC34854a<T> {

        /* renamed from: a */
        public final int f132136a;

        /* renamed from: b */
        public int f132137b;

        /* renamed from: c */
        public volatile Node<T> f132138c;

        /* renamed from: d */
        public Node<T> f132139d;

        /* renamed from: e */
        public Throwable f132140e;

        /* renamed from: f */
        public volatile boolean f132141f;

        /* renamed from: b */
        public void m138650b() {
            int i11 = this.f132137b;
            if (i11 > this.f132136a) {
                this.f132137b = i11 - 1;
                this.f132138c = this.f132138c.get();
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void error(Throwable th2) {
            this.f132140e = th2;
            trimHead();
            this.f132141f = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public Throwable getError() {
            return this.f132140e;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public T getValue() {
            Node<T> node = this.f132138c;
            while (true) {
                Node<T> node2 = node.get();
                if (node2 == null) {
                    return node.value;
                }
                node = node2;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public T[] getValues(T[] tArr) {
            Node<T> node = this.f132138c;
            Node<T> node2 = node;
            int i11 = 0;
            while (true) {
                node2 = node2.get();
                if (node2 == null) {
                    break;
                }
                i11++;
            }
            if (tArr.length < i11) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i11));
            }
            for (int i12 = 0; i12 < i11; i12++) {
                node = node.get();
                tArr[i12] = node.value;
            }
            if (tArr.length > i11) {
                tArr[i11] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public boolean isDone() {
            return this.f132141f;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void next(T t11) {
            Node<T> node = new Node<>(t11);
            Node<T> node2 = this.f132139d;
            this.f132139d = node;
            this.f132137b++;
            node2.set(node);
            m138650b();
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public int size() {
            Node<T> node = this.f132138c;
            int i11 = 0;
            while (i11 != Integer.MAX_VALUE && (node = node.get()) != null) {
                i11++;
            }
            return i11;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void trimHead() {
            if (this.f132138c.value != null) {
                Node<T> node = new Node<>(null);
                node.lazySet(this.f132138c.get());
                this.f132138c = node;
            }
        }

        public C34856c(int i11) {
            this.f132136a = C34394a.m138171h(i11, "maxSize");
            Node<T> node = new Node<>(null);
            this.f132139d = node;
            this.f132138c = node;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        /* renamed from: a */
        public void mo138645a(ReplaySubscription<T> replaySubscription) {
            boolean z11;
            if (replaySubscription.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = replaySubscription.downstream;
                Node<T> node = (Node) replaySubscription.index;
                if (node == null) {
                    node = this.f132138c;
                }
                long j11 = replaySubscription.emitted;
                int iAddAndGet = 1;
                do {
                    long j12 = replaySubscription.requested.get();
                    while (j11 != j12) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z12 = this.f132141f;
                        Node<T> node2 = node.get();
                        if (node2 == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z12 && z11) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th2 = this.f132140e;
                            if (th2 == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(th2);
                                return;
                            }
                        }
                        if (z11) {
                            break;
                        }
                        subscriber.onNext(node2.value);
                        j11++;
                        node = node2;
                    }
                    if (j11 == j12) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        if (this.f132141f && node.get() == null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th3 = this.f132140e;
                            if (th3 == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(th3);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = node;
                    replaySubscription.emitted = j11;
                    iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void complete() {
            trimHead();
            this.f132141f = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.processors.ReplayProcessor$d */
    public static final class C34857d<T> implements InterfaceC34854a<T> {

        /* renamed from: a */
        public final List<T> f132142a;

        /* renamed from: b */
        public Throwable f132143b;

        /* renamed from: c */
        public volatile boolean f132144c;

        /* renamed from: d */
        public volatile int f132145d;

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void complete() {
            this.f132144c = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void error(Throwable th2) {
            this.f132143b = th2;
            this.f132144c = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public Throwable getError() {
            return this.f132143b;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        @InterfaceC38910f
        public T getValue() {
            int i11 = this.f132145d;
            if (i11 == 0) {
                return null;
            }
            return this.f132142a.get(i11 - 1);
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public T[] getValues(T[] tArr) {
            int i11 = this.f132145d;
            if (i11 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<T> list = this.f132142a;
            if (tArr.length < i11) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i11));
            }
            for (int i12 = 0; i12 < i11; i12++) {
                tArr[i12] = list.get(i12);
            }
            if (tArr.length > i11) {
                tArr[i11] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public boolean isDone() {
            return this.f132144c;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void next(T t11) {
            this.f132142a.add(t11);
            this.f132145d++;
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public int size() {
            return this.f132145d;
        }

        public C34857d(int i11) {
            this.f132142a = new ArrayList(C34394a.m138171h(i11, "capacityHint"));
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        /* renamed from: a */
        public void mo138645a(ReplaySubscription<T> replaySubscription) {
            int iIntValue;
            if (replaySubscription.getAndIncrement() == 0) {
                List<T> list = this.f132142a;
                Subscriber<? super T> subscriber = replaySubscription.downstream;
                Integer num = (Integer) replaySubscription.index;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                    replaySubscription.index = 0;
                }
                long j11 = replaySubscription.emitted;
                int iAddAndGet = 1;
                do {
                    long j12 = replaySubscription.requested.get();
                    while (j11 != j12) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z11 = this.f132144c;
                        int i11 = this.f132145d;
                        if (z11 && iIntValue == i11) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th2 = this.f132143b;
                            if (th2 == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(th2);
                                return;
                            }
                        }
                        if (iIntValue == i11) {
                            break;
                        }
                        subscriber.onNext(list.get(iIntValue));
                        iIntValue++;
                        j11++;
                    }
                    if (j11 == j12) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z12 = this.f132144c;
                        int i12 = this.f132145d;
                        if (z12 && iIntValue == i12) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            Throwable th3 = this.f132143b;
                            if (th3 == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(th3);
                                return;
                            }
                        }
                    }
                    replaySubscription.index = Integer.valueOf(iIntValue);
                    replaySubscription.emitted = j11;
                    iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.InterfaceC34854a
        public void trimHead() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        public Node(T t11) {
            this.value = t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final long time;
        final T value;

        public TimedNode(T t11, long j11) {
            this.value = t11;
            this.time = j11;
        }
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: n */
    public static <T> ReplayProcessor<T> m138630n() {
        return new ReplayProcessor<>(new C34857d(16));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: o */
    public static <T> ReplayProcessor<T> m138631o(int i11) {
        return new ReplayProcessor<>(new C34857d(i11));
    }

    /* renamed from: p */
    public static <T> ReplayProcessor<T> m138632p() {
        return new ReplayProcessor<>(new C34856c(Integer.MAX_VALUE));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: q */
    public static <T> ReplayProcessor<T> m138633q(int i11) {
        return new ReplayProcessor<>(new C34856c(i11));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: r */
    public static <T> ReplayProcessor<T> m138634r(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return new ReplayProcessor<>(new C34855b(Integer.MAX_VALUE, j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: s */
    public static <T> ReplayProcessor<T> m138635s(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
        return new ReplayProcessor<>(new C34855b(i11, j11, timeUnit, abstractC34354h0));
    }

    @Override // io.reactivex.processors.AbstractC34858a
    @InterfaceC38910f
    /* renamed from: g */
    public Throwable mo138594g() {
        InterfaceC34854a<T> interfaceC34854a = this.f132124a;
        if (interfaceC34854a.isDone()) {
            return interfaceC34854a.getError();
        }
        return null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: h */
    public boolean mo138595h() {
        InterfaceC34854a<T> interfaceC34854a = this.f132124a;
        return interfaceC34854a.isDone() && interfaceC34854a.getError() == null;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: i */
    public boolean mo138596i() {
        return this.f132126c.get().length != 0;
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: j */
    public boolean mo138597j() {
        InterfaceC34854a<T> interfaceC34854a = this.f132124a;
        return interfaceC34854a.isDone() && interfaceC34854a.getError() != null;
    }

    /* renamed from: l */
    public boolean m138636l(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.f132126c.get();
            if (replaySubscriptionArr == f132123f) {
                return false;
            }
            int length = replaySubscriptionArr.length;
            replaySubscriptionArr2 = new ReplaySubscription[length + 1];
            System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, length);
            replaySubscriptionArr2[length] = replaySubscription;
        } while (!C0959k.m1530a(this.f132126c, replaySubscriptionArr, replaySubscriptionArr2));
        return true;
    }

    /* renamed from: m */
    public void m138637m() {
        this.f132124a.trimHead();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f132125b) {
            return;
        }
        this.f132125b = true;
        InterfaceC34854a<T> interfaceC34854a = this.f132124a;
        interfaceC34854a.complete();
        for (ReplaySubscription<T> replaySubscription : this.f132126c.getAndSet(f132123f)) {
            interfaceC34854a.mo138645a(replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        C34394a.m138170g(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132125b) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132125b = true;
        InterfaceC34854a<T> interfaceC34854a = this.f132124a;
        interfaceC34854a.error(th2);
        for (ReplaySubscription<T> replaySubscription : this.f132126c.getAndSet(f132123f)) {
            interfaceC34854a.mo138645a(replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        C34394a.m138170g(t11, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f132125b) {
            return;
        }
        InterfaceC34854a<T> interfaceC34854a = this.f132124a;
        interfaceC34854a.next(t11);
        for (ReplaySubscription<T> replaySubscription : this.f132126c.get()) {
            interfaceC34854a.mo138645a(replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.f132125b) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        ReplaySubscription<T> replaySubscription = new ReplaySubscription<>(subscriber, this);
        subscriber.onSubscribe(replaySubscription);
        if (m138636l(replaySubscription) && replaySubscription.cancelled) {
            m138642x(replaySubscription);
        } else {
            this.f132124a.mo138645a(replaySubscription);
        }
    }

    /* renamed from: t */
    public T m138638t() {
        return this.f132124a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public Object[] m138639u() {
        Object[] objArr = f132121d;
        Object[] objArrM138640v = m138640v(objArr);
        return objArrM138640v == objArr ? new Object[0] : objArrM138640v;
    }

    /* renamed from: v */
    public T[] m138640v(T[] tArr) {
        return this.f132124a.getValues(tArr);
    }

    /* renamed from: w */
    public boolean m138641w() {
        return this.f132124a.size() != 0;
    }

    /* renamed from: x */
    public void m138642x(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.f132126c.get();
            if (replaySubscriptionArr == f132123f || replaySubscriptionArr == f132122e) {
                return;
            }
            int length = replaySubscriptionArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    i11 = -1;
                    break;
                } else if (replaySubscriptionArr[i11] == replaySubscription) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 < 0) {
                return;
            }
            if (length == 1) {
                replaySubscriptionArr2 = f132122e;
            } else {
                ReplaySubscription[] replaySubscriptionArr3 = new ReplaySubscription[length - 1];
                System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr3, 0, i11);
                System.arraycopy(replaySubscriptionArr, i11 + 1, replaySubscriptionArr3, i11, (length - i11) - 1);
                replaySubscriptionArr2 = replaySubscriptionArr3;
            }
        } while (!C0959k.m1530a(this.f132126c, replaySubscriptionArr, replaySubscriptionArr2));
    }

    /* renamed from: y */
    public int m138643y() {
        return this.f132124a.size();
    }

    /* renamed from: z */
    public int m138644z() {
        return this.f132126c.get().length;
    }

    public ReplayProcessor(InterfaceC34854a<T> interfaceC34854a) {
        this.f132124a = interfaceC34854a;
    }
}
