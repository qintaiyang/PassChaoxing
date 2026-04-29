package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C33325f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorThrowable;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.internal.util.C39915h;
import p933rx.observables.AbstractC39933c;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorReplay<T> extends AbstractC39933c<T> implements InterfaceC39924m {

    /* renamed from: e */
    public static final InterfaceCallableC39658n f144319e = new C39717a();

    /* renamed from: b */
    public final C39625e<? extends T> f144320b;

    /* renamed from: c */
    public final AtomicReference<C39725i<T>> f144321c;

    /* renamed from: d */
    public final InterfaceCallableC39658n<? extends InterfaceC39724h<T>> f144322d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements InterfaceC39724h<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        long index;
        int size;
        Node tail;

        @Override // p933rx.internal.operators.OperatorReplay.InterfaceC39724h
        public final void replay(InnerProducer<T> innerProducer) {
            AbstractC39923l<? super T> abstractC39923l;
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
                        if (innerProducer.isUnsubscribed() || (abstractC39923l = innerProducer.child) == null) {
                            return;
                        }
                        long j11 = innerProducer.get();
                        long j12 = 0;
                        while (j12 != j11 && (node = initialHead.get()) != null) {
                            Object objLeaveTransform = leaveTransform(node.value);
                            try {
                                if (NotificationLite.m161587a(abstractC39923l, objLeaveTransform)) {
                                    innerProducer.index = null;
                                    return;
                                }
                                j12++;
                                if (innerProducer.isUnsubscribed()) {
                                    return;
                                } else {
                                    initialHead = node;
                                }
                            } catch (Throwable th2) {
                                innerProducer.index = null;
                                C39630a.m161402e(th2);
                                innerProducer.unsubscribe();
                                if (NotificationLite.m161593g(objLeaveTransform) || NotificationLite.m161592f(objLeaveTransform)) {
                                    return;
                                }
                                abstractC39923l.onError(OnErrorThrowable.addValueAsLastCause(th2, NotificationLite.m161591e(objLeaveTransform)));
                                return;
                            }
                        }
                        if (j12 != 0) {
                            innerProducer.index = initialHead;
                            if (j11 != Long.MAX_VALUE) {
                                innerProducer.produced(j12);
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
            return obj != null && NotificationLite.m161592f(leaveTransform(obj));
        }

        public boolean hasError() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.m161593g(leaveTransform(obj));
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
                    if (!NotificationLite.m161592f(objLeaveTransform) && !NotificationLite.m161593g(objLeaveTransform)) {
                        collection.add((Object) NotificationLite.m161591e(objLeaveTransform));
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // p933rx.internal.operators.OperatorReplay.InterfaceC39724h
        public final void complete() {
            Object objEnterTransform = enterTransform(NotificationLite.m161588b());
            long j11 = this.index + 1;
            this.index = j11;
            addLast(new Node(objEnterTransform, j11));
            truncateFinal();
        }

        @Override // p933rx.internal.operators.OperatorReplay.InterfaceC39724h
        public final void error(Throwable th2) {
            Object objEnterTransform = enterTransform(NotificationLite.m161589c(th2));
            long j11 = this.index + 1;
            this.index = j11;
            addLast(new Node(objEnterTransform, j11));
            truncateFinal();
        }

        public Node getInitialHead() {
            return get();
        }

        @Override // p933rx.internal.operators.OperatorReplay.InterfaceC39724h
        public final void next(T t11) {
            Object objEnterTransform = enterTransform(NotificationLite.m161596j(t11));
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
    public static final class InnerProducer<T> extends AtomicLong implements InterfaceC39671g, InterfaceC39924m {
        static final long UNSUBSCRIBED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        AbstractC39923l<? super T> child;
        boolean emitting;
        Object index;
        boolean missed;
        final C39725i<T> parent;
        final AtomicLong totalRequested = new AtomicLong();

        public void addTotalRequested(long j11) {
            long j12;
            long j13;
            do {
                j12 = this.totalRequested.get();
                j13 = j12 + j11;
                if (j13 < 0) {
                    j13 = Long.MAX_VALUE;
                }
            } while (!this.totalRequested.compareAndSet(j12, j13));
        }

        public <U> U index() {
            return (U) this.index;
        }

        public long produced(long j11) {
            long j12;
            long j13;
            if (j11 <= 0) {
                throw new IllegalArgumentException("Cant produce zero or less");
            }
            do {
                j12 = get();
                if (j12 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j13 = j12 - j11;
                if (j13 < 0) {
                    throw new IllegalStateException("More produced (" + j11 + ") than requested (" + j12 + ")");
                }
            } while (!compareAndSet(j12, j13));
            return j13;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            long j12;
            long j13;
            if (j11 < 0) {
                return;
            }
            do {
                j12 = get();
                if (j12 == Long.MIN_VALUE) {
                    return;
                }
                if (j12 >= 0 && j11 == 0) {
                    return;
                }
                j13 = j12 + j11;
                if (j13 < 0) {
                    j13 = Long.MAX_VALUE;
                }
            } while (!compareAndSet(j12, j13));
            addTotalRequested(j11);
            this.parent.m161720T(this);
            this.parent.f144335f.replay(this);
        }

        public InnerProducer(C39725i<T> c39725i, AbstractC39923l<? super T> abstractC39923l) {
            this.parent = c39725i;
            this.child = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m161721U(this);
                this.parent.m161720T(this);
                this.child = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        final int limit;
        final long maxAgeInMillis;
        final AbstractC39672h scheduler;

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Object enterTransform(Object obj) {
            return new C33325f(this.scheduler.mo135088b(), obj);
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Node getInitialHead() {
            Node node;
            long jMo135088b = this.scheduler.mo135088b() - this.maxAgeInMillis;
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
                if (NotificationLite.m161592f(objLeaveTransform) || NotificationLite.m161593g(objLeaveTransform) || ((C33325f) obj).m135098a() > jMo135088b) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Object leaveTransform(Object obj) {
            return ((C33325f) obj).m135099b();
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncate() {
            Node node;
            long jMo135088b = this.scheduler.mo135088b() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            int i11 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 != null) {
                    int i12 = this.size;
                    if (i12 <= this.limit) {
                        if (((C33325f) node2.value).m135098a() > jMo135088b) {
                            break;
                        }
                        i11++;
                        this.size--;
                        node3 = node2.get();
                    } else {
                        i11++;
                        this.size = i12 - 1;
                        node3 = node2.get();
                    }
                } else {
                    break;
                }
            }
            if (i11 != 0) {
                setFirst(node);
            }
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncateFinal() {
            Node node;
            long jMo135088b = this.scheduler.mo135088b() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            int i11 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null || this.size <= 1 || ((C33325f) node2.value).m135098a() > jMo135088b) {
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

        public SizeAndTimeBoundReplayBuffer(int i11, long j11, AbstractC39672h abstractC39672h) {
            this.scheduler = abstractC39672h;
            this.limit = i11;
            this.maxAgeInMillis = j11;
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

        public SizeBoundReplayBuffer(int i11) {
            this.limit = i11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$b */
    public static class C39718b<R> implements C39625e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC39658n f144323a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39659o f144324b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorReplay$b$a */
        public class a implements InterfaceC39646b<InterfaceC39924m> {

            /* renamed from: a */
            public final /* synthetic */ AbstractC39923l f144325a;

            public a(AbstractC39923l abstractC39923l) {
                this.f144325a = abstractC39923l;
            }

            @Override // p933rx.functions.InterfaceC39646b
            public /* bridge */ /* synthetic */ void call(InterfaceC39924m interfaceC39924m) {
                NBSRunnableInstrumentation.preRunMethod(this);
                m161713f(interfaceC39924m);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            /* renamed from: f */
            public void m161713f(InterfaceC39924m interfaceC39924m) {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.f144325a.m162245l(interfaceC39924m);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C39718b(InterfaceCallableC39658n interfaceCallableC39658n, InterfaceC39659o interfaceC39659o) {
            this.f144323a = interfaceCallableC39658n;
            this.f144324b = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161712f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161712f(AbstractC39923l<? super R> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AbstractC39933c abstractC39933c = (AbstractC39933c) this.f144323a.call();
                ((C39625e) this.f144324b.call(abstractC39933c)).m161348p5(abstractC39923l);
                abstractC39933c.mo161697y7(new a(abstractC39923l));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                C39630a.m161403f(th2, abstractC39923l);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$c */
    public static class C39719c implements C39625e.a<T> {

        /* renamed from: a */
        public final /* synthetic */ C39625e f144327a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorReplay$c$a */
        public class a extends AbstractC39923l<T> {

            /* renamed from: f */
            public final /* synthetic */ AbstractC39923l f144328f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
                super(abstractC39923l);
                this.f144328f = abstractC39923l2;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                this.f144328f.onCompleted();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                this.f144328f.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(T t11) {
                this.f144328f.onNext(t11);
            }
        }

        public C39719c(C39625e c39625e) {
            this.f144327a = c39625e;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161714f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161714f(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144327a.m161157H6(new a(abstractC39923l, abstractC39923l));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorReplay$d */
    public static class C39720d extends AbstractC39933c<T> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC39933c f144330b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C39720d(C39625e.a aVar, AbstractC39933c abstractC39933c) {
            super(aVar);
            this.f144330b = abstractC39933c;
        }

        @Override // p933rx.observables.AbstractC39933c
        /* renamed from: y7 */
        public void mo161697y7(InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b) {
            this.f144330b.mo161697y7(interfaceC39646b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$e */
    public static class C39721e implements InterfaceCallableC39658n<InterfaceC39724h<T>> {
        final /* synthetic */ int val$bufferSize;

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC39724h<T> interfaceC39724hCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC39724hCall;
        }

        public C39721e(int i11) {
            this.val$bufferSize = i11;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public InterfaceC39724h<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SizeBoundReplayBuffer sizeBoundReplayBuffer = new SizeBoundReplayBuffer(this.val$bufferSize);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sizeBoundReplayBuffer;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$f */
    public static class C39722f implements InterfaceCallableC39658n<InterfaceC39724h<T>> {
        final /* synthetic */ int val$bufferSize;
        final /* synthetic */ long val$maxAgeInMillis;
        final /* synthetic */ AbstractC39672h val$scheduler;

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC39724h<T> interfaceC39724hCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC39724hCall;
        }

        public C39722f(int i11, long j11, AbstractC39672h abstractC39672h) {
            this.val$bufferSize = i11;
            this.val$maxAgeInMillis = j11;
            this.val$scheduler = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public InterfaceC39724h<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SizeAndTimeBoundReplayBuffer sizeAndTimeBoundReplayBuffer = new SizeAndTimeBoundReplayBuffer(this.val$bufferSize, this.val$maxAgeInMillis, this.val$scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return sizeAndTimeBoundReplayBuffer;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$g */
    public static class C39723g implements C39625e.a<T> {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f144331a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceCallableC39658n f144332b;

        public C39723g(AtomicReference atomicReference, InterfaceCallableC39658n interfaceCallableC39658n) {
            this.f144331a = atomicReference;
            this.f144332b = interfaceCallableC39658n;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161715f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161715f(AbstractC39923l<? super T> abstractC39923l) {
            C39725i c39725i;
            NBSRunnableInstrumentation.preRunMethod(this);
            while (true) {
                c39725i = (C39725i) this.f144331a.get();
                if (c39725i != null) {
                    break;
                }
                C39725i c39725i2 = new C39725i((InterfaceC39724h) this.f144332b.call());
                c39725i2.m161718Q();
                if (C0959k.m1530a(this.f144331a, c39725i, c39725i2)) {
                    c39725i = c39725i2;
                    break;
                }
            }
            InnerProducer<T> innerProducer = new InnerProducer<>(c39725i, abstractC39923l);
            c39725i.m161716J(innerProducer);
            abstractC39923l.m162245l(innerProducer);
            c39725i.f144335f.replay(innerProducer);
            abstractC39923l.setProducer(innerProducer);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorReplay$h */
    public interface InterfaceC39724h<T> {
        void complete();

        void error(Throwable th2);

        void next(T t11);

        void replay(InnerProducer<T> innerProducer);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorReplay$i */
    public static final class C39725i<T> extends AbstractC39923l<T> implements InterfaceC39924m {

        /* renamed from: u */
        public static final InnerProducer[] f144333u = new InnerProducer[0];

        /* renamed from: v */
        public static final InnerProducer[] f144334v = new InnerProducer[0];

        /* renamed from: f */
        public final InterfaceC39724h<T> f144335f;

        /* renamed from: g */
        public boolean f144336g;

        /* renamed from: h */
        public volatile boolean f144337h;

        /* renamed from: k */
        public volatile long f144340k;

        /* renamed from: l */
        public long f144341l;

        /* renamed from: n */
        public boolean f144343n;

        /* renamed from: o */
        public boolean f144344o;

        /* renamed from: p */
        public long f144345p;

        /* renamed from: q */
        public long f144346q;

        /* renamed from: r */
        public volatile InterfaceC39671g f144347r;

        /* renamed from: s */
        public List<InnerProducer<T>> f144348s;

        /* renamed from: t */
        public boolean f144349t;

        /* renamed from: i */
        public final C39915h<InnerProducer<T>> f144338i = new C39915h<>();

        /* renamed from: j */
        public InnerProducer<T>[] f144339j = f144333u;

        /* renamed from: m */
        public final AtomicBoolean f144342m = new AtomicBoolean();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorReplay$i$a */
        public class a implements InterfaceC39645a {
            public a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C39725i.this.f144337h) {
                    synchronized (C39725i.this.f144338i) {
                        try {
                            if (!C39725i.this.f144337h) {
                                C39725i.this.f144338i.m162207h();
                                C39725i.this.f144340k++;
                                C39725i.this.f144337h = true;
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: K */
        public InnerProducer<T>[] m161717K() {
            InnerProducer<T>[] innerProducerArr;
            synchronized (this.f144338i) {
                InnerProducer<T>[] innerProducerArrM162208i = this.f144338i.m162208i();
                int length = innerProducerArrM162208i.length;
                innerProducerArr = new InnerProducer[length];
                System.arraycopy(innerProducerArrM162208i, 0, innerProducerArr, 0, length);
            }
            return innerProducerArr;
        }

        /* renamed from: Q */
        public void m161718Q() {
            m162245l(C39950e.m162410a(new a()));
        }

        /* renamed from: S */
        public void m161719S(long j11, long j12) {
            long j13 = this.f144346q;
            InterfaceC39671g interfaceC39671g = this.f144347r;
            long j14 = j11 - j12;
            if (j14 == 0) {
                if (j13 == 0 || interfaceC39671g == null) {
                    return;
                }
                this.f144346q = 0L;
                interfaceC39671g.request(j13);
                return;
            }
            this.f144345p = j11;
            if (interfaceC39671g == null) {
                long j15 = j13 + j14;
                if (j15 < 0) {
                    j15 = Long.MAX_VALUE;
                }
                this.f144346q = j15;
                return;
            }
            if (j13 == 0) {
                interfaceC39671g.request(j14);
            } else {
                this.f144346q = 0L;
                interfaceC39671g.request(j13 + j14);
            }
        }

        /* renamed from: U */
        public void m161721U(InnerProducer<T> innerProducer) {
            if (this.f144337h) {
                return;
            }
            synchronized (this.f144338i) {
                try {
                    if (this.f144337h) {
                        return;
                    }
                    this.f144338i.m162205f(innerProducer);
                    if (this.f144338i.m162203c()) {
                        this.f144339j = f144333u;
                    }
                    this.f144340k++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: V */
        public void m161722V() {
            InnerProducer<T>[] innerProducerArr = this.f144339j;
            if (this.f144341l != this.f144340k) {
                synchronized (this.f144338i) {
                    try {
                        innerProducerArr = this.f144339j;
                        InnerProducer<T>[] innerProducerArrM162208i = this.f144338i.m162208i();
                        int length = innerProducerArrM162208i.length;
                        if (innerProducerArr.length != length) {
                            innerProducerArr = new InnerProducer[length];
                            this.f144339j = innerProducerArr;
                        }
                        System.arraycopy(innerProducerArrM162208i, 0, innerProducerArr, 0, length);
                        this.f144341l = this.f144340k;
                    } finally {
                    }
                }
            }
            InterfaceC39724h<T> interfaceC39724h = this.f144335f;
            for (InnerProducer<T> innerProducer : innerProducerArr) {
                if (innerProducer != null) {
                    interfaceC39724h.replay(innerProducer);
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144336g) {
                return;
            }
            this.f144336g = true;
            try {
                this.f144335f.complete();
                m161722V();
            } finally {
                unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144336g) {
                return;
            }
            this.f144336g = true;
            try {
                this.f144335f.error(th2);
                m161722V();
            } finally {
                unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144336g) {
                return;
            }
            this.f144335f.next(t11);
            m161722V();
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            if (this.f144347r != null) {
                throw new IllegalStateException("Only a single producer can be set on a Subscriber.");
            }
            this.f144347r = interfaceC39671g;
            m161720T(null);
            m161722V();
        }

        public C39725i(InterfaceC39724h<T> interfaceC39724h) {
            this.f144335f = interfaceC39724h;
            m162244E(0L);
        }

        /* renamed from: J */
        public boolean m161716J(InnerProducer<T> innerProducer) {
            innerProducer.getClass();
            if (this.f144337h) {
                return false;
            }
            synchronized (this.f144338i) {
                try {
                    if (this.f144337h) {
                        return false;
                    }
                    this.f144338i.m162201a(innerProducer);
                    this.f144340k++;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: T */
        public void m161720T(InnerProducer<T> innerProducer) {
            long jMax;
            List<InnerProducer<T>> list;
            boolean z11;
            long jMax2;
            if (!isUnsubscribed()) {
                synchronized (this) {
                    try {
                        if (this.f144343n) {
                            if (innerProducer != null) {
                                List arrayList = this.f144348s;
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    this.f144348s = arrayList;
                                }
                                arrayList.add(innerProducer);
                            } else {
                                this.f144349t = true;
                            }
                            this.f144344o = true;
                            return;
                        }
                        this.f144343n = true;
                        long j11 = this.f144345p;
                        if (innerProducer != null) {
                            jMax = Math.max(j11, innerProducer.totalRequested.get());
                        } else {
                            long jMax3 = j11;
                            for (InnerProducer<T> innerProducer2 : m161717K()) {
                                if (innerProducer2 != null) {
                                    jMax3 = Math.max(jMax3, innerProducer2.totalRequested.get());
                                }
                            }
                            jMax = jMax3;
                        }
                        m161719S(jMax, j11);
                        while (!isUnsubscribed()) {
                            synchronized (this) {
                                try {
                                    if (!this.f144344o) {
                                        this.f144343n = false;
                                        return;
                                    }
                                    this.f144344o = false;
                                    list = this.f144348s;
                                    this.f144348s = null;
                                    z11 = this.f144349t;
                                    this.f144349t = false;
                                } finally {
                                }
                            }
                            long j12 = this.f144345p;
                            if (list != null) {
                                Iterator<InnerProducer<T>> it = list.iterator();
                                jMax2 = j12;
                                while (it.hasNext()) {
                                    jMax2 = Math.max(jMax2, it.next().totalRequested.get());
                                }
                            } else {
                                jMax2 = j12;
                            }
                            if (z11) {
                                for (InnerProducer<T> innerProducer3 : m161717K()) {
                                    if (innerProducer3 != null) {
                                        jMax2 = Math.max(jMax2, innerProducer3.totalRequested.get());
                                    }
                                }
                            }
                            m161719S(jMax2, j12);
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

        public Node(Object obj, long j11) {
            this.value = obj;
            this.index = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements InterfaceC39724h<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        @Override // p933rx.internal.operators.OperatorReplay.InterfaceC39724h
        public void replay(InnerProducer<T> innerProducer) {
            synchronized (innerProducer) {
                try {
                    if (innerProducer.emitting) {
                        innerProducer.missed = true;
                        return;
                    }
                    innerProducer.emitting = true;
                    while (!innerProducer.isUnsubscribed()) {
                        int i11 = this.size;
                        Integer num = (Integer) innerProducer.index();
                        int iIntValue = num != null ? num.intValue() : 0;
                        AbstractC39923l<? super T> abstractC39923l = innerProducer.child;
                        if (abstractC39923l == null) {
                            return;
                        }
                        long j11 = innerProducer.get();
                        long j12 = 0;
                        while (j12 != j11 && iIntValue < i11) {
                            Object obj = get(iIntValue);
                            try {
                                if (NotificationLite.m161587a(abstractC39923l, obj) || innerProducer.isUnsubscribed()) {
                                    return;
                                }
                                iIntValue++;
                                j12++;
                            } catch (Throwable th2) {
                                C39630a.m161402e(th2);
                                innerProducer.unsubscribe();
                                if (NotificationLite.m161593g(obj) || NotificationLite.m161592f(obj)) {
                                    return;
                                }
                                abstractC39923l.onError(OnErrorThrowable.addValueAsLastCause(th2, NotificationLite.m161591e(obj)));
                                return;
                            }
                        }
                        if (j12 != 0) {
                            innerProducer.index = Integer.valueOf(iIntValue);
                            if (j11 != Long.MAX_VALUE) {
                                innerProducer.produced(j12);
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

        public UnboundedReplayBuffer(int i11) {
            super(i11);
        }

        @Override // p933rx.internal.operators.OperatorReplay.InterfaceC39724h
        public void complete() {
            add(NotificationLite.m161588b());
            this.size++;
        }

        @Override // p933rx.internal.operators.OperatorReplay.InterfaceC39724h
        public void error(Throwable th2) {
            add(NotificationLite.m161589c(th2));
            this.size++;
        }

        @Override // p933rx.internal.operators.OperatorReplay.InterfaceC39724h
        public void next(T t11) {
            add(NotificationLite.m161596j(t11));
            this.size++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorReplay$a */
    public static class C39717a implements InterfaceCallableC39658n {
        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UnboundedReplayBuffer unboundedReplayBuffer = new UnboundedReplayBuffer(16);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return unboundedReplayBuffer;
        }
    }

    /* renamed from: A7 */
    public static <T> AbstractC39933c<T> m161705A7(C39625e<? extends T> c39625e) {
        return m161709E7(c39625e, f144319e);
    }

    /* renamed from: E7 */
    public static <T> AbstractC39933c<T> m161709E7(C39625e<? extends T> c39625e, InterfaceCallableC39658n<? extends InterfaceC39724h<T>> interfaceCallableC39658n) {
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorReplay(new C39723g(atomicReference, interfaceCallableC39658n), c39625e, atomicReference, interfaceCallableC39658n);
    }

    /* renamed from: F7 */
    public static <T, U, R> C39625e<R> m161710F7(InterfaceCallableC39658n<? extends AbstractC39933c<U>> interfaceCallableC39658n, InterfaceC39659o<? super C39625e<U>, ? extends C39625e<R>> interfaceC39659o) {
        return C39625e.m161002G6(new C39718b(interfaceCallableC39658n, interfaceC39659o));
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        C39725i<T> c39725i = this.f144321c.get();
        return c39725i == null || c39725i.isUnsubscribed();
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        this.f144321c.lazySet(null);
    }

    @Override // p933rx.observables.AbstractC39933c
    /* renamed from: y7 */
    public void mo161697y7(InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b) {
        C39725i<T> c39725i;
        while (true) {
            c39725i = this.f144321c.get();
            if (c39725i != null && !c39725i.isUnsubscribed()) {
                break;
            }
            C39725i<T> c39725i2 = new C39725i<>(this.f144322d.call());
            c39725i2.m161718Q();
            if (C0959k.m1530a(this.f144321c, c39725i, c39725i2)) {
                c39725i = c39725i2;
                break;
            }
        }
        boolean z11 = false;
        if (!c39725i.f144342m.get() && c39725i.f144342m.compareAndSet(false, true)) {
            z11 = true;
        }
        interfaceC39646b.call(c39725i);
        if (z11) {
            this.f144320b.m161157H6(c39725i);
        }
    }

    public OperatorReplay(C39625e.a<T> aVar, C39625e<? extends T> c39625e, AtomicReference<C39725i<T>> atomicReference, InterfaceCallableC39658n<? extends InterfaceC39724h<T>> interfaceCallableC39658n) {
        super(aVar);
        this.f144320b = c39625e;
        this.f144321c = atomicReference;
        this.f144322d = interfaceCallableC39658n;
    }

    /* renamed from: B7 */
    public static <T> AbstractC39933c<T> m161706B7(C39625e<? extends T> c39625e, int i11) {
        if (i11 == Integer.MAX_VALUE) {
            return m161705A7(c39625e);
        }
        return m161709E7(c39625e, new C39721e(i11));
    }

    /* renamed from: C7 */
    public static <T> AbstractC39933c<T> m161707C7(C39625e<? extends T> c39625e, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        return m161708D7(c39625e, j11, timeUnit, abstractC39672h, Integer.MAX_VALUE);
    }

    /* renamed from: D7 */
    public static <T> AbstractC39933c<T> m161708D7(C39625e<? extends T> c39625e, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h, int i11) {
        return m161709E7(c39625e, new C39722f(i11, timeUnit.toMillis(j11), abstractC39672h));
    }

    /* renamed from: G7 */
    public static <T> AbstractC39933c<T> m161711G7(AbstractC39933c<T> abstractC39933c, AbstractC39672h abstractC39672h) {
        return new C39720d(new C39719c(abstractC39933c.m161150G3(abstractC39672h)), abstractC39933c);
    }
}
