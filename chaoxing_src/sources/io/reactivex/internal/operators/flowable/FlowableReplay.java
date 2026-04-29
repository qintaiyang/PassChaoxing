package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.schedulers.C34866d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import q40.AbstractC39196a;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import s40.InterfaceC39990c;
import t40.InterfaceC40184h;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableReplay<T> extends AbstractC39196a<T> implements InterfaceC40184h<T>, InterfaceC39990c {

    /* renamed from: e */
    public static final Callable f130259e = new CallableC34470b();

    /* renamed from: a */
    public final AbstractC34821j<T> f130260a;

    /* renamed from: b */
    public final AtomicReference<ReplaySubscriber<T>> f130261b;

    /* renamed from: c */
    public final Callable<? extends InterfaceC34472d<T>> f130262c;

    /* renamed from: d */
    public final Publisher<T> f130263d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements InterfaceC34472d<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        long index;
        int size;
        Node tail;

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.InterfaceC34472d
        public final void replay(InnerSubscription<T> innerSubscription) {
            Node node;
            synchronized (innerSubscription) {
                try {
                    if (innerSubscription.emitting) {
                        innerSubscription.missed = true;
                        return;
                    }
                    innerSubscription.emitting = true;
                    while (!innerSubscription.isDisposed()) {
                        long j11 = innerSubscription.get();
                        boolean z11 = j11 == Long.MAX_VALUE;
                        Node head = (Node) innerSubscription.index();
                        if (head == null) {
                            head = getHead();
                            innerSubscription.index = head;
                            C34806b.m138454a(innerSubscription.totalRequested, head.index);
                        }
                        long j12 = 0;
                        while (j11 != 0 && (node = head.get()) != null) {
                            Object objLeaveTransform = leaveTransform(node.value);
                            try {
                                if (NotificationLite.accept(objLeaveTransform, innerSubscription.child)) {
                                    innerSubscription.index = null;
                                    return;
                                }
                                j12++;
                                j11--;
                                if (innerSubscription.isDisposed()) {
                                    innerSubscription.index = null;
                                    return;
                                }
                                head = node;
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                innerSubscription.index = null;
                                innerSubscription.dispose();
                                if (NotificationLite.isError(objLeaveTransform) || NotificationLite.isComplete(objLeaveTransform)) {
                                    return;
                                }
                                innerSubscription.child.onError(th2);
                                return;
                            }
                        }
                        if (j12 != 0) {
                            innerSubscription.index = head;
                            if (!z11) {
                                innerSubscription.produced(j12);
                            }
                        }
                        synchronized (innerSubscription) {
                            try {
                                if (!innerSubscription.missed) {
                                    innerSubscription.emitting = false;
                                    return;
                                }
                                innerSubscription.missed = false;
                            } finally {
                            }
                        }
                    }
                    innerSubscription.index = null;
                } finally {
                }
            }
        }

        public final void addLast(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        public boolean hasCompleted() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.isComplete(leaveTransform(obj));
        }

        public boolean hasError() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.isError(leaveTransform(obj));
        }

        public BoundedReplayBuffer() {
            Node node = new Node(null, 0L);
            this.tail = node;
            set(node);
        }

        public final void collect(Collection<? super T> collection) {
            Node head = getHead();
            while (true) {
                head = head.get();
                if (head != null) {
                    Object objLeaveTransform = leaveTransform(head.value);
                    if (!NotificationLite.isComplete(objLeaveTransform) && !NotificationLite.isError(objLeaveTransform)) {
                        collection.add((Object) NotificationLite.getValue(objLeaveTransform));
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.InterfaceC34472d
        public final void complete() {
            Object objEnterTransform = enterTransform(NotificationLite.complete());
            long j11 = this.index + 1;
            this.index = j11;
            addLast(new Node(objEnterTransform, j11));
            truncateFinal();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.InterfaceC34472d
        public final void error(Throwable th2) {
            Object objEnterTransform = enterTransform(NotificationLite.error(th2));
            long j11 = this.index + 1;
            this.index = j11;
            addLast(new Node(objEnterTransform, j11));
            truncateFinal();
        }

        public Node getHead() {
            return get();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.InterfaceC34472d
        public final void next(T t11) {
            Object objEnterTransform = enterTransform(NotificationLite.next(t11));
            long j11 = this.index + 1;
            this.index = j11;
            addLast(new Node(objEnterTransform, j11));
            truncate();
        }

        public final void removeFirst() {
            Node node = get().get();
            if (node != null) {
                this.size--;
                setFirst(node);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }

        public final void removeSome(int i11) {
            Node node = get();
            while (i11 > 0) {
                node = node.get();
                i11--;
                this.size--;
            }
            setFirst(node);
            Node node2 = get();
            if (node2.get() == null) {
                this.tail = node2;
            }
        }

        public final void setFirst(Node node) {
            set(node);
        }

        public final void trimHead() {
            Node node = get();
            if (node.value != null) {
                Node node2 = new Node(null, 0L);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        public void truncateFinal() {
            trimHead();
        }

        public void truncate() {
        }

        public Object enterTransform(Object obj) {
            return obj;
        }

        public Object leaveTransform(Object obj) {
            return obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerSubscription<T> extends AtomicLong implements Subscription, InterfaceC34340b {
        static final long CANCELLED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        final Subscriber<? super T> child;
        boolean emitting;
        Object index;
        boolean missed;
        final ReplaySubscriber<T> parent;
        final AtomicLong totalRequested = new AtomicLong();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                this.parent.manageRequests();
                this.index = null;
            }
        }

        public <U> U index() {
            return (U) this.index;
        }

        public InnerSubscription(ReplaySubscriber<T> replaySubscriber, Subscriber<? super T> subscriber) {
            this.parent = replaySubscriber;
            this.child = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        public long produced(long j11) {
            return C34806b.m138459f(this, j11);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11) && C34806b.m138455b(this, j11) != Long.MIN_VALUE) {
                C34806b.m138454a(this.totalRequested, j11);
                this.parent.manageRequests();
                this.parent.buffer.replay(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplaySubscriber<T> extends AtomicReference<Subscription> implements InterfaceC34831o<T>, InterfaceC34340b {
        static final InnerSubscription[] EMPTY = new InnerSubscription[0];
        static final InnerSubscription[] TERMINATED = new InnerSubscription[0];
        private static final long serialVersionUID = 7224554242710036740L;
        final InterfaceC34472d<T> buffer;
        boolean done;
        long maxChildRequested;
        long maxUpstreamRequested;
        final AtomicInteger management = new AtomicInteger();
        final AtomicReference<InnerSubscription<T>[]> subscribers = new AtomicReference<>(EMPTY);
        final AtomicBoolean shouldConnect = new AtomicBoolean();

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.subscribers.set(TERMINATED);
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.subscribers.get() == TERMINATED;
        }

        public void manageRequests() {
            if (this.management.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (!isDisposed()) {
                InnerSubscription<T>[] innerSubscriptionArr = this.subscribers.get();
                long j11 = this.maxChildRequested;
                long jMax = j11;
                for (InnerSubscription<T> innerSubscription : innerSubscriptionArr) {
                    jMax = Math.max(jMax, innerSubscription.totalRequested.get());
                }
                long j12 = this.maxUpstreamRequested;
                Subscription subscription = get();
                long j13 = jMax - j11;
                if (j13 != 0) {
                    this.maxChildRequested = jMax;
                    if (subscription == null) {
                        long j14 = j12 + j13;
                        if (j14 < 0) {
                            j14 = Long.MAX_VALUE;
                        }
                        this.maxUpstreamRequested = j14;
                    } else if (j12 != 0) {
                        this.maxUpstreamRequested = 0L;
                        subscription.request(j12 + j13);
                    } else {
                        subscription.request(j13);
                    }
                } else if (j12 != 0 && subscription != null) {
                    this.maxUpstreamRequested = 0L;
                    subscription.request(j12);
                }
                iAddAndGet = this.management.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.buffer.complete();
            for (InnerSubscription<T> innerSubscription : this.subscribers.getAndSet(TERMINATED)) {
                this.buffer.replay(innerSubscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.done = true;
            this.buffer.error(th2);
            for (InnerSubscription<T> innerSubscription : this.subscribers.getAndSet(TERMINATED)) {
                this.buffer.replay(innerSubscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            this.buffer.next(t11);
            for (InnerSubscription<T> innerSubscription : this.subscribers.get()) {
                this.buffer.replay(innerSubscription);
            }
        }

        public void remove(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = this.subscribers.get();
                int length = innerSubscriptionArr.length;
                if (length == 0) {
                    return;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (innerSubscriptionArr[i11].equals(innerSubscription)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriptionArr2 = EMPTY;
                } else {
                    InnerSubscription[] innerSubscriptionArr3 = new InnerSubscription[length - 1];
                    System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr3, 0, i11);
                    System.arraycopy(innerSubscriptionArr, i11 + 1, innerSubscriptionArr3, i11, (length - i11) - 1);
                    innerSubscriptionArr2 = innerSubscriptionArr3;
                }
            } while (!C0959k.m1530a(this.subscribers, innerSubscriptionArr, innerSubscriptionArr2));
        }

        public ReplaySubscriber(InterfaceC34472d<T> interfaceC34472d) {
            this.buffer = interfaceC34472d;
        }

        public boolean add(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            innerSubscription.getClass();
            do {
                innerSubscriptionArr = this.subscribers.get();
                if (innerSubscriptionArr == TERMINATED) {
                    return false;
                }
                int length = innerSubscriptionArr.length;
                innerSubscriptionArr2 = new InnerSubscription[length + 1];
                System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr2, 0, length);
                innerSubscriptionArr2[length] = innerSubscription;
            } while (!C0959k.m1530a(this.subscribers, innerSubscriptionArr, innerSubscriptionArr2));
            return true;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this, subscription)) {
                manageRequests();
                for (InnerSubscription<T> innerSubscription : this.subscribers.get()) {
                    this.buffer.replay(innerSubscription);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        final int limit;
        final long maxAge;
        final AbstractC34354h0 scheduler;
        final TimeUnit unit;

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        public Object enterTransform(Object obj) {
            return new C34866d(obj, this.scheduler.mo137965e(this.unit), this.unit);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        public Node getHead() {
            Node node;
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                C34866d c34866d = (C34866d) node2.value;
                if (NotificationLite.isComplete(c34866d.m138683d()) || NotificationLite.isError(c34866d.m138683d()) || c34866d.m138680a() > jMo137965e) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        public Object leaveTransform(Object obj) {
            return ((C34866d) obj).m138683d();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        public void truncate() {
            Node node;
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            int i11 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                int i12 = this.size;
                if (i12 > this.limit && i12 > 1) {
                    i11++;
                    this.size = i12 - 1;
                    node3 = node2.get();
                } else {
                    if (((C34866d) node2.value).m138680a() > jMo137965e) {
                        break;
                    }
                    i11++;
                    this.size--;
                    node3 = node2.get();
                }
            }
            if (i11 != 0) {
                setFirst(node);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        public void truncateFinal() {
            Node node;
            long jMo137965e = this.scheduler.mo137965e(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            int i11 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null || this.size <= 1 || ((C34866d) node2.value).m138680a() > jMo137965e) {
                    break;
                }
                i11++;
                this.size--;
                node3 = node2.get();
            }
            if (i11 != 0) {
                setFirst(node);
            }
        }

        public SizeAndTimeBoundReplayBuffer(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.scheduler = abstractC34354h0;
            this.limit = i11;
            this.maxAge = j11;
            this.unit = timeUnit;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        public void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }

        public SizeBoundReplayBuffer(int i11) {
            this.limit = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$a */
    public static final class C34469a<T> extends AbstractC39196a<T> {

        /* renamed from: a */
        public final AbstractC39196a<T> f130264a;

        /* renamed from: b */
        public final AbstractC34821j<T> f130265b;

        @Override // q40.AbstractC39196a
        /* renamed from: k */
        public void mo138229k(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
            this.f130264a.mo138229k(interfaceC39432g);
        }

        @Override // io.reactivex.AbstractC34821j
        public void subscribeActual(Subscriber<? super T> subscriber) {
            this.f130265b.subscribe(subscriber);
        }

        public C34469a(AbstractC39196a<T> abstractC39196a, AbstractC34821j<T> abstractC34821j) {
            this.f130264a = abstractC39196a;
            this.f130265b = abstractC34821j;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$c */
    public static final class C34471c<R, U> extends AbstractC34821j<R> {

        /* renamed from: a */
        public final Callable<? extends AbstractC39196a<U>> f130266a;

        /* renamed from: b */
        public final InterfaceC39440o<? super AbstractC34821j<U>, ? extends Publisher<R>> f130267b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$c$a */
        public final class a implements InterfaceC39432g<InterfaceC34340b> {

            /* renamed from: a */
            public final SubscriberResourceWrapper<R> f130268a;

            public a(SubscriberResourceWrapper<R> subscriberResourceWrapper) {
                this.f130268a = subscriberResourceWrapper;
            }

            @Override // r40.InterfaceC39432g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC34340b interfaceC34340b) {
                this.f130268a.setResource(interfaceC34340b);
            }
        }

        @Override // io.reactivex.AbstractC34821j
        public void subscribeActual(Subscriber<? super R> subscriber) {
            try {
                AbstractC39196a abstractC39196a = (AbstractC39196a) C34394a.m138170g(this.f130266a.call(), "The connectableFactory returned null");
                try {
                    Publisher publisher = (Publisher) C34394a.m138170g(this.f130267b.apply(abstractC39196a), "The selector returned a null Publisher");
                    SubscriberResourceWrapper subscriberResourceWrapper = new SubscriberResourceWrapper(subscriber);
                    publisher.subscribe(subscriberResourceWrapper);
                    abstractC39196a.mo138229k(new a(subscriberResourceWrapper));
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    EmptySubscription.error(th2, subscriber);
                }
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                EmptySubscription.error(th3, subscriber);
            }
        }

        public C34471c(Callable<? extends AbstractC39196a<U>> callable, InterfaceC39440o<? super AbstractC34821j<U>, ? extends Publisher<R>> interfaceC39440o) {
            this.f130266a = callable;
            this.f130267b = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$d */
    public interface InterfaceC34472d<T> {
        void complete();

        void error(Throwable th2);

        void next(T t11);

        void replay(InnerSubscription<T> innerSubscription);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$e */
    public static final class CallableC34473e<T> implements Callable<InterfaceC34472d<T>> {
        private final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC34472d<T> interfaceC34472dCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC34472dCall;
        }

        public CallableC34473e(int i11) {
            this.bufferSize = i11;
        }

        @Override // java.util.concurrent.Callable
        public InterfaceC34472d<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SizeBoundReplayBuffer sizeBoundReplayBuffer = new SizeBoundReplayBuffer(this.bufferSize);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sizeBoundReplayBuffer;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$f */
    public static final class C34474f<T> implements Publisher<T> {

        /* renamed from: a */
        public final AtomicReference<ReplaySubscriber<T>> f130270a;

        /* renamed from: b */
        public final Callable<? extends InterfaceC34472d<T>> f130271b;

        @Override // org.reactivestreams.Publisher
        public void subscribe(Subscriber<? super T> subscriber) {
            ReplaySubscriber<T> replaySubscriber;
            while (true) {
                replaySubscriber = this.f130270a.get();
                if (replaySubscriber != null) {
                    break;
                }
                try {
                    ReplaySubscriber<T> replaySubscriber2 = new ReplaySubscriber<>(this.f130271b.call());
                    if (C0959k.m1530a(this.f130270a, null, replaySubscriber2)) {
                        replaySubscriber = replaySubscriber2;
                        break;
                    }
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    EmptySubscription.error(th2, subscriber);
                    return;
                }
            }
            InnerSubscription<T> innerSubscription = new InnerSubscription<>(replaySubscriber, subscriber);
            subscriber.onSubscribe(innerSubscription);
            replaySubscriber.add(innerSubscription);
            if (innerSubscription.isDisposed()) {
                replaySubscriber.remove(innerSubscription);
            } else {
                replaySubscriber.manageRequests();
                replaySubscriber.buffer.replay(innerSubscription);
            }
        }

        public C34474f(AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends InterfaceC34472d<T>> callable) {
            this.f130270a = atomicReference;
            this.f130271b = callable;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$g */
    public static final class CallableC34475g<T> implements Callable<InterfaceC34472d<T>> {
        private final int bufferSize;
        private final long maxAge;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34354h0 scheduler;
        private final TimeUnit unit;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC34472d<T> interfaceC34472dCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC34472dCall;
        }

        public CallableC34475g(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.bufferSize = i11;
            this.maxAge = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        @Override // java.util.concurrent.Callable
        public InterfaceC34472d<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SizeAndTimeBoundReplayBuffer sizeAndTimeBoundReplayBuffer = new SizeAndTimeBoundReplayBuffer(this.bufferSize, this.maxAge, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sizeAndTimeBoundReplayBuffer;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final long index;
        final Object value;

        public Node(Object obj, long j11) {
            this.value = obj;
            this.index = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements InterfaceC34472d<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.InterfaceC34472d
        public void replay(InnerSubscription<T> innerSubscription) {
            synchronized (innerSubscription) {
                try {
                    if (innerSubscription.emitting) {
                        innerSubscription.missed = true;
                        return;
                    }
                    innerSubscription.emitting = true;
                    Subscriber<? super T> subscriber = innerSubscription.child;
                    while (!innerSubscription.isDisposed()) {
                        int i11 = this.size;
                        Integer num = (Integer) innerSubscription.index();
                        int iIntValue = num != null ? num.intValue() : 0;
                        long j11 = innerSubscription.get();
                        long j12 = j11;
                        long j13 = 0;
                        while (j12 != 0 && iIntValue < i11) {
                            Object obj = get(iIntValue);
                            try {
                                if (NotificationLite.accept(obj, subscriber) || innerSubscription.isDisposed()) {
                                    return;
                                }
                                iIntValue++;
                                j12--;
                                j13++;
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                innerSubscription.dispose();
                                if (NotificationLite.isError(obj) || NotificationLite.isComplete(obj)) {
                                    return;
                                }
                                subscriber.onError(th2);
                                return;
                            }
                        }
                        if (j13 != 0) {
                            innerSubscription.index = Integer.valueOf(iIntValue);
                            if (j11 != Long.MAX_VALUE) {
                                innerSubscription.produced(j13);
                            }
                        }
                        synchronized (innerSubscription) {
                            try {
                                if (!innerSubscription.missed) {
                                    innerSubscription.emitting = false;
                                    return;
                                }
                                innerSubscription.missed = false;
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        public UnboundedReplayBuffer(int i11) {
            super(i11);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.InterfaceC34472d
        public void complete() {
            add(NotificationLite.complete());
            this.size++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.InterfaceC34472d
        public void error(Throwable th2) {
            add(NotificationLite.error(th2));
            this.size++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.InterfaceC34472d
        public void next(T t11) {
            add(NotificationLite.next(t11));
            this.size++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$b */
    public static final class CallableC34470b implements Callable<Object> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UnboundedReplayBuffer unboundedReplayBuffer = new UnboundedReplayBuffer(16);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return unboundedReplayBuffer;
        }
    }

    /* renamed from: u */
    public static <T> AbstractC39196a<T> m138244u(AbstractC34821j<T> abstractC34821j, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
        return m138245v(abstractC34821j, new CallableC34475g(i11, j11, timeUnit, abstractC34354h0));
    }

    /* renamed from: v */
    public static <T> AbstractC39196a<T> m138245v(AbstractC34821j<T> abstractC34821j, Callable<? extends InterfaceC34472d<T>> callable) {
        AtomicReference atomicReference = new AtomicReference();
        return C41128a.m166345T(new FlowableReplay(new C34474f(atomicReference, callable), abstractC34821j, atomicReference, callable));
    }

    /* renamed from: w */
    public static <T> AbstractC39196a<T> m138246w(AbstractC34821j<? extends T> abstractC34821j) {
        return m138245v(abstractC34821j, f130259e);
    }

    /* renamed from: x */
    public static <U, R> AbstractC34821j<R> m138247x(Callable<? extends AbstractC39196a<U>> callable, InterfaceC39440o<? super AbstractC34821j<U>, ? extends Publisher<R>> interfaceC39440o) {
        return new C34471c(callable, interfaceC39440o);
    }

    @Override // s40.InterfaceC39990c
    /* renamed from: b */
    public void mo138230b(InterfaceC34340b interfaceC34340b) {
        C0959k.m1530a(this.f130261b, (ReplaySubscriber) interfaceC34340b, null);
    }

    @Override // q40.AbstractC39196a
    /* renamed from: k */
    public void mo138229k(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        ReplaySubscriber<T> replaySubscriber;
        while (true) {
            replaySubscriber = this.f130261b.get();
            if (replaySubscriber != null && !replaySubscriber.isDisposed()) {
                break;
            }
            try {
                ReplaySubscriber<T> replaySubscriber2 = new ReplaySubscriber<>(this.f130262c.call());
                if (C0959k.m1530a(this.f130261b, replaySubscriber, replaySubscriber2)) {
                    replaySubscriber = replaySubscriber2;
                    break;
                }
            } finally {
                C34348a.m137958b(th);
                RuntimeException runtimeExceptionM138447f = ExceptionHelper.m138447f(th);
            }
        }
        boolean z11 = !replaySubscriber.shouldConnect.get() && replaySubscriber.shouldConnect.compareAndSet(false, true);
        try {
            interfaceC39432g.accept(replaySubscriber);
            if (z11) {
                this.f130260a.subscribe((InterfaceC34831o) replaySubscriber);
            }
        } catch (Throwable th2) {
            if (z11) {
                replaySubscriber.shouldConnect.compareAndSet(true, false);
            }
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @Override // t40.InterfaceC40184h
    public Publisher<T> source() {
        return this.f130260a;
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130263d.subscribe(subscriber);
    }

    public FlowableReplay(Publisher<T> publisher, AbstractC34821j<T> abstractC34821j, AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends InterfaceC34472d<T>> callable) {
        this.f130263d = publisher;
        this.f130260a = abstractC34821j;
        this.f130261b = atomicReference;
        this.f130262c = callable;
    }

    /* renamed from: s */
    public static <T> AbstractC39196a<T> m138242s(AbstractC34821j<T> abstractC34821j, int i11) {
        if (i11 == Integer.MAX_VALUE) {
            return m138246w(abstractC34821j);
        }
        return m138245v(abstractC34821j, new CallableC34473e(i11));
    }

    /* renamed from: t */
    public static <T> AbstractC39196a<T> m138243t(AbstractC34821j<T> abstractC34821j, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m138244u(abstractC34821j, j11, timeUnit, abstractC34354h0, Integer.MAX_VALUE);
    }

    /* renamed from: y */
    public static <T> AbstractC39196a<T> m138248y(AbstractC39196a<T> abstractC39196a, AbstractC34354h0 abstractC34354h0) {
        return C41128a.m166345T(new C34469a(abstractC39196a, abstractC39196a.observeOn(abstractC34354h0)));
    }
}
