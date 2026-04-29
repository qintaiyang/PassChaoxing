package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C5933f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorThrowable;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.internal.util.C7132h;
import p336rx.observables.AbstractC7150c;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorReplay<T> extends AbstractC7150c<T> implements InterfaceC7141m {

    /* renamed from: e */
    public static final InterfaceCallableC6875n f21095e = new C6934a();

    /* renamed from: b */
    public final C6842e<? extends T> f21096b;

    /* renamed from: c */
    public final AtomicReference<C6942i<T>> f21097c;

    /* renamed from: d */
    public final InterfaceCallableC6875n<? extends InterfaceC6941h<T>> f21098d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements InterfaceC6941h<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        long index;
        int size;
        Node tail;

        @Override // p336rx.internal.operators.OperatorReplay.InterfaceC6941h
        public final void replay(InnerProducer<T> innerProducer) {
            AbstractC7140l<? super T> abstractC7140l;
            Node node;
            synchronized (innerProducer) {
                try {
                    if (innerProducer.emitting) {
                        innerProducer.missed = true;
                        return;
                    }
                    innerProducer.emitting = true;
                    while (!innerProducer.isUnsubscribed()) {
                        Node initialHead = (Node) innerProducer.index();
                        if (initialHead == null) {
                            initialHead = getInitialHead();
                            innerProducer.index = initialHead;
                            innerProducer.addTotalRequested(initialHead.index);
                        }
                        if (innerProducer.isUnsubscribed() || (abstractC7140l = innerProducer.child) == null) {
                            return;
                        }
                        long j9 = innerProducer.get();
                        long j10 = 0;
                        while (j10 != j9 && (node = initialHead.get()) != null) {
                            Object objLeaveTransform = leaveTransform(node.value);
                            try {
                                if (NotificationLite.m23141a(abstractC7140l, objLeaveTransform)) {
                                    innerProducer.index = null;
                                    return;
                                }
                                j10++;
                                if (innerProducer.isUnsubscribed()) {
                                    return;
                                } else {
                                    initialHead = node;
                                }
                            } catch (Throwable th) {
                                innerProducer.index = null;
                                C6847a.m22956e(th);
                                innerProducer.unsubscribe();
                                if (NotificationLite.m23147g(objLeaveTransform) || NotificationLite.m23146f(objLeaveTransform)) {
                                    return;
                                }
                                abstractC7140l.onError(OnErrorThrowable.addValueAsLastCause(th, NotificationLite.m23145e(objLeaveTransform)));
                                return;
                            }
                        }
                        if (j10 != 0) {
                            innerProducer.index = initialHead;
                            if (j9 != Long.MAX_VALUE) {
                                innerProducer.produced(j10);
                            }
                        }
                        synchronized (innerProducer) {
                            try {
                                if (!innerProducer.missed) {
                                    innerProducer.emitting = false;
                                    return;
                                }
                                innerProducer.missed = false;
                            } finally {
                            }
                        }
                    }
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
            return obj != null && NotificationLite.m23146f(leaveTransform(obj));
        }

        public boolean hasError() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.m23147g(leaveTransform(obj));
        }

        public BoundedReplayBuffer() {
            Node node = new Node(null, 0L);
            this.tail = node;
            set(node);
        }

        public final void collect(Collection<? super T> collection) {
            Node initialHead = getInitialHead();
            while (true) {
                initialHead = initialHead.get();
                if (initialHead != null) {
                    Object objLeaveTransform = leaveTransform(initialHead.value);
                    if (!NotificationLite.m23146f(objLeaveTransform) && !NotificationLite.m23147g(objLeaveTransform)) {
                        collection.add((Object) NotificationLite.m23145e(objLeaveTransform));
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // p336rx.internal.operators.OperatorReplay.InterfaceC6941h
        public final void complete() {
            Object objEnterTransform = enterTransform(NotificationLite.m23142b());
            long j9 = this.index + 1;
            this.index = j9;
            addLast(new Node(objEnterTransform, j9));
            truncateFinal();
        }

        @Override // p336rx.internal.operators.OperatorReplay.InterfaceC6941h
        public final void error(Throwable th) {
            Object objEnterTransform = enterTransform(NotificationLite.m23143c(th));
            long j9 = this.index + 1;
            this.index = j9;
            addLast(new Node(objEnterTransform, j9));
            truncateFinal();
        }

        public Node getInitialHead() {
            return get();
        }

        @Override // p336rx.internal.operators.OperatorReplay.InterfaceC6941h
        public final void next(T t9) {
            Object objEnterTransform = enterTransform(NotificationLite.m23150j(t9));
            long j9 = this.index + 1;
            this.index = j9;
            addLast(new Node(objEnterTransform, j9));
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

        public final void removeSome(int i9) {
            Node node = get();
            while (i9 > 0) {
                node = node.get();
                i9--;
                this.size--;
            }
            setFirst(node);
        }

        public final void setFirst(Node node) {
            set(node);
        }

        public Object enterTransform(Object obj) {
            return obj;
        }

        public Object leaveTransform(Object obj) {
            return obj;
        }

        public void truncate() {
        }

        public void truncateFinal() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerProducer<T> extends AtomicLong implements InterfaceC6888g, InterfaceC7141m {
        static final long UNSUBSCRIBED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        AbstractC7140l<? super T> child;
        boolean emitting;
        Object index;
        boolean missed;
        final C6942i<T> parent;
        final AtomicLong totalRequested = new AtomicLong();

        public void addTotalRequested(long j9) {
            long j10;
            long j11;
            do {
                j10 = this.totalRequested.get();
                j11 = j10 + j9;
                if (j11 < 0) {
                    j11 = Long.MAX_VALUE;
                }
            } while (!this.totalRequested.compareAndSet(j10, j11));
        }

        public <U> U index() {
            return (U) this.index;
        }

        public long produced(long j9) {
            long j10;
            long j11;
            if (j9 <= 0) {
                throw new IllegalArgumentException("Cant produce zero or less");
            }
            do {
                j10 = get();
                if (j10 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j11 = j10 - j9;
                if (j11 < 0) {
                    throw new IllegalStateException("More produced (" + j9 + ") than requested (" + j10 + ")");
                }
            } while (!compareAndSet(j10, j11));
            return j11;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            long j10;
            long j11;
            if (j9 < 0) {
                return;
            }
            do {
                j10 = get();
                if (j10 == Long.MIN_VALUE) {
                    return;
                }
                if (j10 >= 0 && j9 == 0) {
                    return;
                }
                j11 = j10 + j9;
                if (j11 < 0) {
                    j11 = Long.MAX_VALUE;
                }
            } while (!compareAndSet(j10, j11));
            addTotalRequested(j9);
            this.parent.m23274T(this);
            this.parent.f21111f.replay(this);
        }

        public InnerProducer(C6942i<T> c6942i, AbstractC7140l<? super T> abstractC7140l) {
            this.parent = c6942i;
            this.child = abstractC7140l;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m23275U(this);
                this.parent.m23274T(this);
                this.child = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        final int limit;
        final long maxAgeInMillis;
        final AbstractC6889h scheduler;

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Object enterTransform(Object obj) {
            return new C5933f(this.scheduler.mo19993b(), obj);
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Node getInitialHead() {
            Node node;
            long jMo19993b = this.scheduler.mo19993b() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                Object obj = node2.value;
                Object objLeaveTransform = leaveTransform(obj);
                if (NotificationLite.m23146f(objLeaveTransform) || NotificationLite.m23147g(objLeaveTransform) || ((C5933f) obj).m20003a() > jMo19993b) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Object leaveTransform(Object obj) {
            return ((C5933f) obj).m20004b();
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncate() {
            Node node;
            long jMo19993b = this.scheduler.mo19993b() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            int i9 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 != null) {
                    int i10 = this.size;
                    if (i10 <= this.limit) {
                        if (((C5933f) node2.value).m20003a() > jMo19993b) {
                            break;
                        }
                        i9++;
                        this.size--;
                        node3 = node2.get();
                    } else {
                        i9++;
                        this.size = i10 - 1;
                        node3 = node2.get();
                    }
                } else {
                    break;
                }
            }
            if (i9 != 0) {
                setFirst(node);
            }
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncateFinal() {
            Node node;
            long jMo19993b = this.scheduler.mo19993b() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            int i9 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null || this.size <= 1 || ((C5933f) node2.value).m20003a() > jMo19993b) {
                    break;
                }
                i9++;
                this.size--;
                node3 = node2.get();
            }
            if (i9 != 0) {
                setFirst(node);
            }
        }

        public SizeAndTimeBoundReplayBuffer(int i9, long j9, AbstractC6889h abstractC6889h) {
            this.scheduler = abstractC6889h;
            this.limit = i9;
            this.maxAgeInMillis = j9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }

        public SizeBoundReplayBuffer(int i9) {
            this.limit = i9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$b */
    public static class C6935b<R> implements C6842e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC6875n f21099a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6876o f21100b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorReplay$b$a */
        public class a implements InterfaceC6863b<InterfaceC7141m> {

            /* renamed from: a */
            public final /* synthetic */ AbstractC7140l f21101a;

            public a(AbstractC7140l abstractC7140l) {
                this.f21101a = abstractC7140l;
            }

            @Override // p336rx.functions.InterfaceC6863b
            public /* bridge */ /* synthetic */ void call(InterfaceC7141m interfaceC7141m) {
                NBSRunnableInstrumentation.preRunMethod(this);
                m23267f(interfaceC7141m);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            /* renamed from: f */
            public void m23267f(InterfaceC7141m interfaceC7141m) {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.f21101a.m23799l(interfaceC7141m);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C6935b(InterfaceCallableC6875n interfaceCallableC6875n, InterfaceC6876o interfaceC6876o) {
            this.f21099a = interfaceCallableC6875n;
            this.f21100b = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23266f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23266f(AbstractC7140l<? super R> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AbstractC7150c abstractC7150c = (AbstractC7150c) this.f21099a.call();
                ((C6842e) this.f21100b.call(abstractC7150c)).m22902p5(abstractC7140l);
                abstractC7150c.mo23251y7(new a(abstractC7140l));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th) {
                C6847a.m22957f(th, abstractC7140l);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$c */
    public static class C6936c implements C6842e.a<T> {

        /* renamed from: a */
        public final /* synthetic */ C6842e f21103a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorReplay$c$a */
        public class a extends AbstractC7140l<T> {

            /* renamed from: f */
            public final /* synthetic */ AbstractC7140l f21104f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
                super(abstractC7140l);
                this.f21104f = abstractC7140l2;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                this.f21104f.onCompleted();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                this.f21104f.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(T t9) {
                this.f21104f.onNext(t9);
            }
        }

        public C6936c(C6842e c6842e) {
            this.f21103a = c6842e;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23268f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23268f(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f21103a.m22711H6(new a(abstractC7140l, abstractC7140l));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorReplay$d */
    public static class C6937d extends AbstractC7150c<T> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC7150c f21106b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6937d(C6842e.a aVar, AbstractC7150c abstractC7150c) {
            super(aVar);
            this.f21106b = abstractC7150c;
        }

        @Override // p336rx.observables.AbstractC7150c
        /* renamed from: y7 */
        public void mo23251y7(InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b) {
            this.f21106b.mo23251y7(interfaceC6863b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$e */
    public static class C6938e implements InterfaceCallableC6875n<InterfaceC6941h<T>> {
        final /* synthetic */ int val$bufferSize;

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC6941h<T> interfaceC6941hCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC6941hCall;
        }

        public C6938e(int i9) {
            this.val$bufferSize = i9;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public InterfaceC6941h<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SizeBoundReplayBuffer sizeBoundReplayBuffer = new SizeBoundReplayBuffer(this.val$bufferSize);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sizeBoundReplayBuffer;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$f */
    public static class C6939f implements InterfaceCallableC6875n<InterfaceC6941h<T>> {
        final /* synthetic */ int val$bufferSize;
        final /* synthetic */ long val$maxAgeInMillis;
        final /* synthetic */ AbstractC6889h val$scheduler;

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC6941h<T> interfaceC6941hCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC6941hCall;
        }

        public C6939f(int i9, long j9, AbstractC6889h abstractC6889h) {
            this.val$bufferSize = i9;
            this.val$maxAgeInMillis = j9;
            this.val$scheduler = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public InterfaceC6941h<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SizeAndTimeBoundReplayBuffer sizeAndTimeBoundReplayBuffer = new SizeAndTimeBoundReplayBuffer(this.val$bufferSize, this.val$maxAgeInMillis, this.val$scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sizeAndTimeBoundReplayBuffer;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$g */
    public static class C6940g implements C6842e.a<T> {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f21107a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceCallableC6875n f21108b;

        public C6940g(AtomicReference atomicReference, InterfaceCallableC6875n interfaceCallableC6875n) {
            this.f21107a = atomicReference;
            this.f21108b = interfaceCallableC6875n;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23269f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23269f(AbstractC7140l<? super T> abstractC7140l) {
            C6942i c6942i;
            NBSRunnableInstrumentation.preRunMethod(this);
            while (true) {
                c6942i = (C6942i) this.f21107a.get();
                if (c6942i != null) {
                    break;
                }
                C6942i c6942i2 = new C6942i((InterfaceC6941h) this.f21108b.call());
                c6942i2.m23272Q();
                if (C0764k.m594a(this.f21107a, c6942i, c6942i2)) {
                    c6942i = c6942i2;
                    break;
                }
            }
            InnerProducer<T> innerProducer = new InnerProducer<>(c6942i, abstractC7140l);
            c6942i.m23270J(innerProducer);
            abstractC7140l.m23799l(innerProducer);
            c6942i.f21111f.replay(innerProducer);
            abstractC7140l.setProducer(innerProducer);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorReplay$h */
    public interface InterfaceC6941h<T> {
        void complete();

        void error(Throwable th);

        void next(T t9);

        void replay(InnerProducer<T> innerProducer);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorReplay$i */
    public static final class C6942i<T> extends AbstractC7140l<T> implements InterfaceC7141m {

        /* renamed from: u */
        public static final InnerProducer[] f21109u = new InnerProducer[0];

        /* renamed from: v */
        public static final InnerProducer[] f21110v = new InnerProducer[0];

        /* renamed from: f */
        public final InterfaceC6941h<T> f21111f;

        /* renamed from: g */
        public boolean f21112g;

        /* renamed from: h */
        public volatile boolean f21113h;

        /* renamed from: k */
        public volatile long f21116k;

        /* renamed from: l */
        public long f21117l;

        /* renamed from: n */
        public boolean f21119n;

        /* renamed from: o */
        public boolean f21120o;

        /* renamed from: p */
        public long f21121p;

        /* renamed from: q */
        public long f21122q;

        /* renamed from: r */
        public volatile InterfaceC6888g f21123r;

        /* renamed from: s */
        public List<InnerProducer<T>> f21124s;

        /* renamed from: t */
        public boolean f21125t;

        /* renamed from: i */
        public final C7132h<InnerProducer<T>> f21114i = new C7132h<>();

        /* renamed from: j */
        public InnerProducer<T>[] f21115j = f21109u;

        /* renamed from: m */
        public final AtomicBoolean f21118m = new AtomicBoolean();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorReplay$i$a */
        public class a implements InterfaceC6862a {
            public a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C6942i.this.f21113h) {
                    synchronized (C6942i.this.f21114i) {
                        try {
                            if (!C6942i.this.f21113h) {
                                C6942i.this.f21114i.m23761h();
                                C6942i.this.f21116k++;
                                C6942i.this.f21113h = true;
                            }
                        } catch (Throwable th) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th;
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: K */
        public InnerProducer<T>[] m23271K() {
            InnerProducer<T>[] innerProducerArr;
            synchronized (this.f21114i) {
                InnerProducer<T>[] innerProducerArrM23762i = this.f21114i.m23762i();
                int length = innerProducerArrM23762i.length;
                innerProducerArr = new InnerProducer[length];
                System.arraycopy(innerProducerArrM23762i, 0, innerProducerArr, 0, length);
            }
            return innerProducerArr;
        }

        /* renamed from: Q */
        public void m23272Q() {
            m23799l(C7167e.m23964a(new a()));
        }

        /* renamed from: S */
        public void m23273S(long j9, long j10) {
            long j11 = this.f21122q;
            InterfaceC6888g interfaceC6888g = this.f21123r;
            long j12 = j9 - j10;
            if (j12 == 0) {
                if (j11 == 0 || interfaceC6888g == null) {
                    return;
                }
                this.f21122q = 0L;
                interfaceC6888g.request(j11);
                return;
            }
            this.f21121p = j9;
            if (interfaceC6888g == null) {
                long j13 = j11 + j12;
                if (j13 < 0) {
                    j13 = Long.MAX_VALUE;
                }
                this.f21122q = j13;
                return;
            }
            if (j11 == 0) {
                interfaceC6888g.request(j12);
            } else {
                this.f21122q = 0L;
                interfaceC6888g.request(j11 + j12);
            }
        }

        /* renamed from: U */
        public void m23275U(InnerProducer<T> innerProducer) {
            if (this.f21113h) {
                return;
            }
            synchronized (this.f21114i) {
                try {
                    if (this.f21113h) {
                        return;
                    }
                    this.f21114i.m23759f(innerProducer);
                    if (this.f21114i.m23757c()) {
                        this.f21115j = f21109u;
                    }
                    this.f21116k++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: V */
        public void m23276V() {
            InnerProducer<T>[] innerProducerArr = this.f21115j;
            if (this.f21117l != this.f21116k) {
                synchronized (this.f21114i) {
                    try {
                        innerProducerArr = this.f21115j;
                        InnerProducer<T>[] innerProducerArrM23762i = this.f21114i.m23762i();
                        int length = innerProducerArrM23762i.length;
                        if (innerProducerArr.length != length) {
                            innerProducerArr = new InnerProducer[length];
                            this.f21115j = innerProducerArr;
                        }
                        System.arraycopy(innerProducerArrM23762i, 0, innerProducerArr, 0, length);
                        this.f21117l = this.f21116k;
                    } finally {
                    }
                }
            }
            InterfaceC6941h<T> interfaceC6941h = this.f21111f;
            for (InnerProducer<T> innerProducer : innerProducerArr) {
                if (innerProducer != null) {
                    interfaceC6941h.replay(innerProducer);
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21112g) {
                return;
            }
            this.f21112g = true;
            try {
                this.f21111f.complete();
                m23276V();
            } finally {
                unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21112g) {
                return;
            }
            this.f21112g = true;
            try {
                this.f21111f.error(th);
                m23276V();
            } finally {
                unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21112g) {
                return;
            }
            this.f21111f.next(t9);
            m23276V();
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            if (this.f21123r != null) {
                throw new IllegalStateException("Only a single producer can be set on a Subscriber.");
            }
            this.f21123r = interfaceC6888g;
            m23274T(null);
            m23276V();
        }

        public C6942i(InterfaceC6941h<T> interfaceC6941h) {
            this.f21111f = interfaceC6941h;
            m23798E(0L);
        }

        /* renamed from: J */
        public boolean m23270J(InnerProducer<T> innerProducer) {
            innerProducer.getClass();
            if (this.f21113h) {
                return false;
            }
            synchronized (this.f21114i) {
                try {
                    if (this.f21113h) {
                        return false;
                    }
                    this.f21114i.m23755a(innerProducer);
                    this.f21116k++;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: T */
        public void m23274T(InnerProducer<T> innerProducer) {
            long jMax;
            List<InnerProducer<T>> list;
            boolean z9;
            long jMax2;
            if (!isUnsubscribed()) {
                synchronized (this) {
                    try {
                        if (this.f21119n) {
                            if (innerProducer != null) {
                                List arrayList = this.f21124s;
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    this.f21124s = arrayList;
                                }
                                arrayList.add(innerProducer);
                            } else {
                                this.f21125t = true;
                            }
                            this.f21120o = true;
                            return;
                        }
                        this.f21119n = true;
                        long j9 = this.f21121p;
                        if (innerProducer != null) {
                            jMax = Math.max(j9, innerProducer.totalRequested.get());
                        } else {
                            long jMax3 = j9;
                            for (InnerProducer<T> innerProducer2 : m23271K()) {
                                if (innerProducer2 != null) {
                                    jMax3 = Math.max(jMax3, innerProducer2.totalRequested.get());
                                }
                            }
                            jMax = jMax3;
                        }
                        m23273S(jMax, j9);
                        while (!isUnsubscribed()) {
                            synchronized (this) {
                                try {
                                    if (!this.f21120o) {
                                        this.f21119n = false;
                                        return;
                                    }
                                    this.f21120o = false;
                                    list = this.f21124s;
                                    this.f21124s = null;
                                    z9 = this.f21125t;
                                    this.f21125t = false;
                                } finally {
                                }
                            }
                            long j10 = this.f21121p;
                            if (list != null) {
                                Iterator<InnerProducer<T>> it = list.iterator();
                                jMax2 = j10;
                                while (it.hasNext()) {
                                    jMax2 = Math.max(jMax2, it.next().totalRequested.get());
                                }
                            } else {
                                jMax2 = j10;
                            }
                            if (z9) {
                                for (InnerProducer<T> innerProducer3 : m23271K()) {
                                    if (innerProducer3 != null) {
                                        jMax2 = Math.max(jMax2, innerProducer3.totalRequested.get());
                                    }
                                }
                            }
                            m23273S(jMax2, j10);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final long index;
        final Object value;

        public Node(Object obj, long j9) {
            this.value = obj;
            this.index = j9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements InterfaceC6941h<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        @Override // p336rx.internal.operators.OperatorReplay.InterfaceC6941h
        public void replay(InnerProducer<T> innerProducer) {
            synchronized (innerProducer) {
                try {
                    if (innerProducer.emitting) {
                        innerProducer.missed = true;
                        return;
                    }
                    innerProducer.emitting = true;
                    while (!innerProducer.isUnsubscribed()) {
                        int i9 = this.size;
                        Integer num = (Integer) innerProducer.index();
                        int iIntValue = num != null ? num.intValue() : 0;
                        AbstractC7140l<? super T> abstractC7140l = innerProducer.child;
                        if (abstractC7140l == null) {
                            return;
                        }
                        long j9 = innerProducer.get();
                        long j10 = 0;
                        while (j10 != j9 && iIntValue < i9) {
                            Object obj = get(iIntValue);
                            try {
                                if (NotificationLite.m23141a(abstractC7140l, obj) || innerProducer.isUnsubscribed()) {
                                    return;
                                }
                                iIntValue++;
                                j10++;
                            } catch (Throwable th) {
                                C6847a.m22956e(th);
                                innerProducer.unsubscribe();
                                if (NotificationLite.m23147g(obj) || NotificationLite.m23146f(obj)) {
                                    return;
                                }
                                abstractC7140l.onError(OnErrorThrowable.addValueAsLastCause(th, NotificationLite.m23145e(obj)));
                                return;
                            }
                        }
                        if (j10 != 0) {
                            innerProducer.index = Integer.valueOf(iIntValue);
                            if (j9 != Long.MAX_VALUE) {
                                innerProducer.produced(j10);
                            }
                        }
                        synchronized (innerProducer) {
                            try {
                                if (!innerProducer.missed) {
                                    innerProducer.emitting = false;
                                    return;
                                }
                                innerProducer.missed = false;
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        public UnboundedReplayBuffer(int i9) {
            super(i9);
        }

        @Override // p336rx.internal.operators.OperatorReplay.InterfaceC6941h
        public void complete() {
            add(NotificationLite.m23142b());
            this.size++;
        }

        @Override // p336rx.internal.operators.OperatorReplay.InterfaceC6941h
        public void error(Throwable th) {
            add(NotificationLite.m23143c(th));
            this.size++;
        }

        @Override // p336rx.internal.operators.OperatorReplay.InterfaceC6941h
        public void next(T t9) {
            add(NotificationLite.m23150j(t9));
            this.size++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$a */
    public static class C6934a implements InterfaceCallableC6875n {
        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UnboundedReplayBuffer unboundedReplayBuffer = new UnboundedReplayBuffer(16);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return unboundedReplayBuffer;
        }
    }

    /* renamed from: A7 */
    public static <T> AbstractC7150c<T> m23259A7(C6842e<? extends T> c6842e) {
        return m23263E7(c6842e, f21095e);
    }

    /* renamed from: E7 */
    public static <T> AbstractC7150c<T> m23263E7(C6842e<? extends T> c6842e, InterfaceCallableC6875n<? extends InterfaceC6941h<T>> interfaceCallableC6875n) {
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorReplay(new C6940g(atomicReference, interfaceCallableC6875n), c6842e, atomicReference, interfaceCallableC6875n);
    }

    /* renamed from: F7 */
    public static <T, U, R> C6842e<R> m23264F7(InterfaceCallableC6875n<? extends AbstractC7150c<U>> interfaceCallableC6875n, InterfaceC6876o<? super C6842e<U>, ? extends C6842e<R>> interfaceC6876o) {
        return C6842e.m22556G6(new C6935b(interfaceCallableC6875n, interfaceC6876o));
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        C6942i<T> c6942i = this.f21097c.get();
        return c6942i == null || c6942i.isUnsubscribed();
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        this.f21097c.lazySet(null);
    }

    @Override // p336rx.observables.AbstractC7150c
    /* renamed from: y7 */
    public void mo23251y7(InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b) {
        C6942i<T> c6942i;
        while (true) {
            c6942i = this.f21097c.get();
            if (c6942i != null && !c6942i.isUnsubscribed()) {
                break;
            }
            C6942i<T> c6942i2 = new C6942i<>(this.f21098d.call());
            c6942i2.m23272Q();
            if (C0764k.m594a(this.f21097c, c6942i, c6942i2)) {
                c6942i = c6942i2;
                break;
            }
        }
        boolean z9 = false;
        if (!c6942i.f21118m.get() && c6942i.f21118m.compareAndSet(false, true)) {
            z9 = true;
        }
        interfaceC6863b.call(c6942i);
        if (z9) {
            this.f21096b.m22711H6(c6942i);
        }
    }

    public OperatorReplay(C6842e.a<T> aVar, C6842e<? extends T> c6842e, AtomicReference<C6942i<T>> atomicReference, InterfaceCallableC6875n<? extends InterfaceC6941h<T>> interfaceCallableC6875n) {
        super(aVar);
        this.f21096b = c6842e;
        this.f21097c = atomicReference;
        this.f21098d = interfaceCallableC6875n;
    }

    /* renamed from: B7 */
    public static <T> AbstractC7150c<T> m23260B7(C6842e<? extends T> c6842e, int i9) {
        if (i9 == Integer.MAX_VALUE) {
            return m23259A7(c6842e);
        }
        return m23263E7(c6842e, new C6938e(i9));
    }

    /* renamed from: C7 */
    public static <T> AbstractC7150c<T> m23261C7(C6842e<? extends T> c6842e, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        return m23262D7(c6842e, j9, timeUnit, abstractC6889h, Integer.MAX_VALUE);
    }

    /* renamed from: D7 */
    public static <T> AbstractC7150c<T> m23262D7(C6842e<? extends T> c6842e, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h, int i9) {
        return m23263E7(c6842e, new C6939f(i9, timeUnit.toMillis(j9), abstractC6889h));
    }

    /* renamed from: G7 */
    public static <T> AbstractC7150c<T> m23265G7(AbstractC7150c<T> abstractC7150c, AbstractC6889h abstractC6889h) {
        return new C6937d(new C6936c(abstractC7150c.m22704G3(abstractC6889h)), abstractC7150c);
    }
}
