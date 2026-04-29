package p336rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import g90.C5930c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.internal.operators.C6946a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ReplaySubject<T> extends AbstractC7160d<T, T> {

    /* renamed from: c */
    public static final Object[] f22434c = new Object[0];

    /* renamed from: b */
    public final ReplayState<T> f22435b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplayProducer<T> extends AtomicInteger implements InterfaceC6888g, InterfaceC7141m {
        private static final long serialVersionUID = -5006209596735204567L;
        final AbstractC7140l<? super T> actual;
        int index;
        Object node;
        final AtomicLong requested = new AtomicLong();
        final ReplayState<T> state;
        int tailIndex;

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.actual.isUnsubscribed();
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 > 0) {
                C6946a.m23293b(this.requested, j9);
                this.state.buffer.mo23900a(this);
            } else {
                if (j9 >= 0) {
                    return;
                }
                throw new IllegalArgumentException("n >= required but it was " + j9);
            }
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            this.state.remove(this);
        }

        public ReplayProducer(AbstractC7140l<? super T> abstractC7140l, ReplayState<T> replayState) {
            this.actual = abstractC7140l;
            this.state = replayState;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplaySizeAndTimeBoundBuffer<T> implements InterfaceC7152a<T> {

        /* renamed from: a */
        public final int f22436a;

        /* renamed from: b */
        public final long f22437b;

        /* renamed from: c */
        public final AbstractC6889h f22438c;

        /* renamed from: d */
        public volatile TimedNode<T> f22439d;

        /* renamed from: e */
        public TimedNode<T> f22440e;

        /* renamed from: f */
        public int f22441f;

        /* renamed from: g */
        public volatile boolean f22442g;

        /* renamed from: h */
        public Throwable f22443h;

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void error(Throwable th) {
            m23901b();
            this.f22443h = th;
            this.f22442g = true;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
            private static final long serialVersionUID = 3713592843205853725L;
            final long timestamp;
            final T value;

            public TimedNode(T t9, long j9) {
                this.value = t9;
                this.timestamp = j9;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
        
            if (r10 != r5) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
        
            if (r2.isUnsubscribed() == false) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
        
            r18.node = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
        
            r3 = r17.f22442g;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0072, code lost:
        
            if (r7.get() != null) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
        
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
        
            if (r3 == false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
        
            if (r12 == false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
        
            r18.node = null;
            r1 = r17.f22443h;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x007d, code lost:
        
            if (r1 == null) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x007f, code lost:
        
            r2.onError(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0082, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
        
            r2.onCompleted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0086, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
        
            if (r10 == 0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0092, code lost:
        
            if (r5 == Long.MAX_VALUE) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0094, code lost:
        
            p336rx.internal.operators.C6946a.m23300i(r18.requested, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0099, code lost:
        
            r18.node = r7;
            r4 = r18.addAndGet(-r4);
         */
        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo23900a(ReplayProducer<T> replayProducer) {
            if (replayProducer.getAndIncrement() != 0) {
                return;
            }
            AbstractC7140l<? super T> abstractC7140l = replayProducer.actual;
            int iAddAndGet = 1;
            do {
                long j9 = replayProducer.requested.get();
                TimedNode<T> timedNodeM23902c = (TimedNode) replayProducer.node;
                if (timedNodeM23902c == null) {
                    timedNodeM23902c = m23902c();
                }
                long j10 = 0;
                while (true) {
                    boolean z9 = false;
                    if (j10 == j9) {
                        break;
                    }
                    if (abstractC7140l.isUnsubscribed()) {
                        replayProducer.node = null;
                        return;
                    }
                    boolean z10 = this.f22442g;
                    TimedNode<T> timedNode = timedNodeM23902c.get();
                    boolean z11 = timedNode == null;
                    if (z10 && z11) {
                        replayProducer.node = null;
                        Throwable th = this.f22443h;
                        if (th != null) {
                            abstractC7140l.onError(th);
                            return;
                        } else {
                            abstractC7140l.onCompleted();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    abstractC7140l.onNext(timedNode.value);
                    j10++;
                    timedNodeM23902c = timedNode;
                }
            } while (iAddAndGet != 0);
        }

        /* renamed from: b */
        public void m23901b() {
            long jMo19993b = this.f22438c.mo19993b() - this.f22437b;
            TimedNode<T> timedNode = this.f22439d;
            TimedNode<T> timedNode2 = timedNode;
            while (true) {
                TimedNode<T> timedNode3 = timedNode2.get();
                if (timedNode3 == null || timedNode3.timestamp > jMo19993b) {
                    break;
                } else {
                    timedNode2 = timedNode3;
                }
            }
            if (timedNode != timedNode2) {
                this.f22439d = timedNode2;
            }
        }

        /* renamed from: c */
        public TimedNode<T> m23902c() {
            long jMo19993b = this.f22438c.mo19993b() - this.f22437b;
            TimedNode<T> timedNode = this.f22439d;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null || timedNode2.timestamp > jMo19993b) {
                    break;
                }
                timedNode = timedNode2;
            }
            return timedNode;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public boolean isComplete() {
            return this.f22442g;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void next(T t9) {
            TimedNode<T> timedNode;
            long jMo19993b = this.f22438c.mo19993b();
            TimedNode<T> timedNode2 = new TimedNode<>(t9, jMo19993b);
            this.f22440e.set(timedNode2);
            this.f22440e = timedNode2;
            long j9 = jMo19993b - this.f22437b;
            int i9 = this.f22441f;
            TimedNode<T> timedNode3 = this.f22439d;
            if (i9 == this.f22436a) {
                timedNode = timedNode3.get();
            } else {
                i9++;
                timedNode = timedNode3;
            }
            while (true) {
                TimedNode<T> timedNode4 = timedNode.get();
                if (timedNode4 == null || timedNode4.timestamp > j9) {
                    break;
                }
                i9--;
                timedNode = timedNode4;
            }
            this.f22441f = i9;
            if (timedNode != timedNode3) {
                this.f22439d = timedNode;
            }
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList();
            for (TimedNode<T> timedNode = m23902c().get(); timedNode != null; timedNode = timedNode.get()) {
                arrayList.add(timedNode.value);
            }
            return (T[]) arrayList.toArray(tArr);
        }

        public ReplaySizeAndTimeBoundBuffer(int i9, long j9, AbstractC6889h abstractC6889h) {
            this.f22436a = i9;
            TimedNode<T> timedNode = new TimedNode<>(null, 0L);
            this.f22440e = timedNode;
            this.f22439d = timedNode;
            this.f22437b = j9;
            this.f22438c = abstractC6889h;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void complete() {
            m23901b();
            this.f22442g = true;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public boolean isEmpty() {
            if (m23902c().get() == null) {
                return true;
            }
            return false;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public T last() {
            TimedNode<T> timedNodeM23902c = m23902c();
            while (true) {
                TimedNode<T> timedNode = timedNodeM23902c.get();
                if (timedNode != null) {
                    timedNodeM23902c = timedNode;
                } else {
                    return timedNodeM23902c.value;
                }
            }
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public int size() {
            TimedNode<T> timedNode = m23902c().get();
            int i9 = 0;
            while (timedNode != null && i9 != Integer.MAX_VALUE) {
                timedNode = timedNode.get();
                i9++;
            }
            return i9;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public Throwable error() {
            return this.f22443h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplaySizeBoundBuffer<T> implements InterfaceC7152a<T> {

        /* renamed from: a */
        public final int f22444a;

        /* renamed from: b */
        public volatile Node<T> f22445b;

        /* renamed from: c */
        public Node<T> f22446c;

        /* renamed from: d */
        public int f22447d;

        /* renamed from: e */
        public volatile boolean f22448e;

        /* renamed from: f */
        public Throwable f22449f;

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void complete() {
            this.f22448e = true;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void error(Throwable th) {
            this.f22449f = th;
            this.f22448e = true;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Node<T> extends AtomicReference<Node<T>> {
            private static final long serialVersionUID = 3713592843205853725L;
            final T value;

            public Node(T t9) {
                this.value = t9;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
        
            if (r10 != r5) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
        
            if (r2.isUnsubscribed() == false) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
        
            r18.node = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
        
            r3 = r17.f22448e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
        
            if (r7.get() != null) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0072, code lost:
        
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
        
            if (r3 == false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
        
            if (r12 == false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
        
            r18.node = null;
            r1 = r17.f22449f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
        
            if (r1 == null) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x007d, code lost:
        
            r2.onError(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0080, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
        
            r2.onCompleted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0084, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0087, code lost:
        
            if (r10 == 0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0090, code lost:
        
            if (r5 == Long.MAX_VALUE) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0092, code lost:
        
            p336rx.internal.operators.C6946a.m23300i(r18.requested, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0097, code lost:
        
            r18.node = r7;
            r4 = r18.addAndGet(-r4);
         */
        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo23900a(ReplayProducer<T> replayProducer) {
            if (replayProducer.getAndIncrement() != 0) {
                return;
            }
            AbstractC7140l<? super T> abstractC7140l = replayProducer.actual;
            int iAddAndGet = 1;
            do {
                long j9 = replayProducer.requested.get();
                Node<T> node = (Node) replayProducer.node;
                if (node == null) {
                    node = this.f22445b;
                }
                long j10 = 0;
                while (true) {
                    boolean z9 = false;
                    if (j10 == j9) {
                        break;
                    }
                    if (abstractC7140l.isUnsubscribed()) {
                        replayProducer.node = null;
                        return;
                    }
                    boolean z10 = this.f22448e;
                    Node<T> node2 = node.get();
                    boolean z11 = node2 == null;
                    if (z10 && z11) {
                        replayProducer.node = null;
                        Throwable th = this.f22449f;
                        if (th != null) {
                            abstractC7140l.onError(th);
                            return;
                        } else {
                            abstractC7140l.onCompleted();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    abstractC7140l.onNext(node2.value);
                    j10++;
                    node = node2;
                }
            } while (iAddAndGet != 0);
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public boolean isComplete() {
            return this.f22448e;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public boolean isEmpty() {
            return this.f22445b.get() == null;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public T last() {
            Node<T> node = this.f22445b;
            while (true) {
                Node<T> node2 = node.get();
                if (node2 == null) {
                    return node.value;
                }
                node = node2;
            }
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void next(T t9) {
            Node<T> node = new Node<>(t9);
            this.f22446c.set(node);
            this.f22446c = node;
            int i9 = this.f22447d;
            if (i9 == this.f22444a) {
                this.f22445b = this.f22445b.get();
            } else {
                this.f22447d = i9 + 1;
            }
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public int size() {
            Node<T> node = this.f22445b.get();
            int i9 = 0;
            while (node != null && i9 != Integer.MAX_VALUE) {
                node = node.get();
                i9++;
            }
            return i9;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList();
            for (Node<T> node = this.f22445b.get(); node != null; node = node.get()) {
                arrayList.add(node.value);
            }
            return (T[]) arrayList.toArray(tArr);
        }

        public ReplaySizeBoundBuffer(int i9) {
            this.f22444a = i9;
            Node<T> node = new Node<>(null);
            this.f22446c = node;
            this.f22445b = node;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public Throwable error() {
            return this.f22449f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ReplayState<T> extends AtomicReference<ReplayProducer<T>[]> implements C6842e.a<T>, InterfaceC6848f<T> {
        static final ReplayProducer[] EMPTY = new ReplayProducer[0];
        static final ReplayProducer[] TERMINATED = new ReplayProducer[0];
        private static final long serialVersionUID = 5952362471246910544L;
        final InterfaceC7152a<T> buffer;

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void call(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ReplayProducer<T> replayProducer = new ReplayProducer<>(abstractC7140l, this);
            abstractC7140l.m23799l(replayProducer);
            abstractC7140l.setProducer(replayProducer);
            if (add(replayProducer) && replayProducer.isUnsubscribed()) {
                remove(replayProducer);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                this.buffer.mo23900a(replayProducer);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            InterfaceC7152a<T> interfaceC7152a = this.buffer;
            interfaceC7152a.complete();
            for (ReplayProducer<T> replayProducer : getAndSet(TERMINATED)) {
                interfaceC7152a.mo23900a(replayProducer);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            InterfaceC7152a<T> interfaceC7152a = this.buffer;
            interfaceC7152a.error(th);
            ArrayList arrayList = null;
            for (ReplayProducer<T> replayProducer : getAndSet(TERMINATED)) {
                try {
                    interfaceC7152a.mo23900a(replayProducer);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
            C6847a.m22955d(arrayList);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            InterfaceC7152a<T> interfaceC7152a = this.buffer;
            interfaceC7152a.next(t9);
            for (ReplayProducer<T> replayProducer : get()) {
                interfaceC7152a.mo23900a(replayProducer);
            }
        }

        public ReplayState(InterfaceC7152a<T> interfaceC7152a) {
            this.buffer = interfaceC7152a;
            lazySet(EMPTY);
        }

        public boolean add(ReplayProducer<T> replayProducer) {
            ReplayProducer<T>[] replayProducerArr;
            ReplayProducer[] replayProducerArr2;
            do {
                replayProducerArr = get();
                if (replayProducerArr == TERMINATED) {
                    return false;
                }
                int length = replayProducerArr.length;
                replayProducerArr2 = new ReplayProducer[length + 1];
                System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, length);
                replayProducerArr2[length] = replayProducer;
            } while (!compareAndSet(replayProducerArr, replayProducerArr2));
            return true;
        }

        public boolean isTerminated() {
            if (get() == TERMINATED) {
                return true;
            }
            return false;
        }

        public void remove(ReplayProducer<T> replayProducer) {
            ReplayProducer<T>[] replayProducerArr;
            ReplayProducer[] replayProducerArr2;
            do {
                replayProducerArr = get();
                if (replayProducerArr != TERMINATED && replayProducerArr != EMPTY) {
                    int length = replayProducerArr.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length) {
                            if (replayProducerArr[i9] == replayProducer) {
                                break;
                            } else {
                                i9++;
                            }
                        } else {
                            i9 = -1;
                            break;
                        }
                    }
                    if (i9 >= 0) {
                        if (length == 1) {
                            replayProducerArr2 = EMPTY;
                        } else {
                            ReplayProducer[] replayProducerArr3 = new ReplayProducer[length - 1];
                            System.arraycopy(replayProducerArr, 0, replayProducerArr3, 0, i9);
                            System.arraycopy(replayProducerArr, i9 + 1, replayProducerArr3, i9, (length - i9) - 1);
                            replayProducerArr2 = replayProducerArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(replayProducerArr, replayProducerArr2));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subjects.ReplaySubject$a */
    public interface InterfaceC7152a<T> {
        /* renamed from: a */
        void mo23900a(ReplayProducer<T> replayProducer);

        void complete();

        Throwable error();

        void error(Throwable th);

        boolean isComplete();

        boolean isEmpty();

        T last();

        void next(T t9);

        int size();

        T[] toArray(T[] tArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subjects.ReplaySubject$b */
    public static final class C7153b<T> implements InterfaceC7152a<T> {

        /* renamed from: a */
        public final int f22450a;

        /* renamed from: b */
        public volatile int f22451b;

        /* renamed from: c */
        public final Object[] f22452c;

        /* renamed from: d */
        public Object[] f22453d;

        /* renamed from: e */
        public int f22454e;

        /* renamed from: f */
        public volatile boolean f22455f;

        /* renamed from: g */
        public Throwable f22456g;

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void complete() {
            this.f22455f = true;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void error(Throwable th) {
            if (this.f22455f) {
                C5874c.m19755I(th);
            } else {
                this.f22456g = th;
                this.f22455f = true;
            }
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        /* renamed from: a */
        public void mo23900a(ReplayProducer<T> replayProducer) {
            long j9;
            if (replayProducer.getAndIncrement() != 0) {
                return;
            }
            AbstractC7140l<? super T> abstractC7140l = replayProducer.actual;
            int i9 = this.f22450a;
            int iAddAndGet = 1;
            do {
                long j10 = replayProducer.requested.get();
                Object[] objArr = (Object[]) replayProducer.node;
                if (objArr == null) {
                    objArr = this.f22452c;
                }
                int i10 = replayProducer.tailIndex;
                int i11 = replayProducer.index;
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j9 = 0;
                        break;
                    }
                    if (abstractC7140l.isUnsubscribed()) {
                        replayProducer.node = null;
                        return;
                    }
                    j9 = 0;
                    boolean z9 = this.f22455f;
                    boolean z10 = i11 == this.f22451b;
                    if (z9 && z10) {
                        replayProducer.node = null;
                        Throwable th = this.f22456g;
                        if (th != null) {
                            abstractC7140l.onError(th);
                            return;
                        } else {
                            abstractC7140l.onCompleted();
                            return;
                        }
                    }
                    if (z10) {
                        break;
                    }
                    if (i10 == i9) {
                        objArr = (Object[]) objArr[i10];
                        i10 = 0;
                    }
                    abstractC7140l.onNext(objArr[i10]);
                    j11++;
                    i10++;
                    i11++;
                }
                if (j11 == j10) {
                    if (abstractC7140l.isUnsubscribed()) {
                        replayProducer.node = null;
                        return;
                    }
                    boolean z11 = this.f22455f;
                    boolean z12 = i11 == this.f22451b;
                    if (z11 && z12) {
                        replayProducer.node = null;
                        Throwable th2 = this.f22456g;
                        if (th2 != null) {
                            abstractC7140l.onError(th2);
                            return;
                        } else {
                            abstractC7140l.onCompleted();
                            return;
                        }
                    }
                }
                if (j11 != j9 && j10 != Long.MAX_VALUE) {
                    C6946a.m23300i(replayProducer.requested, j11);
                }
                replayProducer.index = i11;
                replayProducer.tailIndex = i10;
                replayProducer.node = objArr;
                iAddAndGet = replayProducer.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public boolean isComplete() {
            return this.f22455f;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public boolean isEmpty() {
            return this.f22451b == 0;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public T last() {
            int i9 = this.f22451b;
            if (i9 == 0) {
                return null;
            }
            Object[] objArr = this.f22452c;
            int i10 = this.f22450a;
            while (i9 >= i10) {
                objArr = (Object[]) objArr[i10];
                i9 -= i10;
            }
            return (T) objArr[i9 - 1];
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public void next(T t9) {
            if (this.f22455f) {
                return;
            }
            int i9 = this.f22454e;
            Object[] objArr = this.f22453d;
            if (i9 == objArr.length - 1) {
                Object[] objArr2 = new Object[objArr.length];
                objArr2[0] = t9;
                this.f22454e = 1;
                objArr[i9] = objArr2;
                this.f22453d = objArr2;
            } else {
                objArr[i9] = t9;
                this.f22454e = i9 + 1;
            }
            this.f22451b++;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public int size() {
            return this.f22451b;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public T[] toArray(T[] tArr) {
            int i9 = this.f22451b;
            if (tArr.length < i9) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i9));
            }
            Object[] objArr = this.f22452c;
            int i10 = this.f22450a;
            int i11 = 0;
            while (true) {
                int i12 = i11 + i10;
                if (i12 >= i9) {
                    break;
                }
                System.arraycopy(objArr, 0, tArr, i11, i10);
                objArr = objArr[i10];
                i11 = i12;
            }
            System.arraycopy(objArr, 0, tArr, i11, i9 - i11);
            if (tArr.length > i9) {
                tArr[i9] = null;
            }
            return tArr;
        }

        public C7153b(int i9) {
            this.f22450a = i9;
            Object[] objArr = new Object[i9 + 1];
            this.f22452c = objArr;
            this.f22453d = objArr;
        }

        @Override // p336rx.subjects.ReplaySubject.InterfaceC7152a
        public Throwable error() {
            return this.f22456g;
        }
    }

    /* renamed from: A7 */
    public static <T> ReplaySubject<T> m23883A7(int i9) {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeBoundBuffer(i9)));
    }

    /* renamed from: C7 */
    public static <T> ReplaySubject<T> m23885C7(long j9, TimeUnit timeUnit, int i9, AbstractC6889h abstractC6889h) {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeAndTimeBoundBuffer(i9, timeUnit.toMillis(j9), abstractC6889h)));
    }

    /* renamed from: w7 */
    public static <T> ReplaySubject<T> m23886w7() {
        return m23887x7(16);
    }

    /* renamed from: x7 */
    public static <T> ReplaySubject<T> m23887x7(int i9) {
        if (i9 > 0) {
            return new ReplaySubject<>(new ReplayState(new C7153b(i9)));
        }
        throw new IllegalArgumentException("capacity > 0 required but it was " + i9);
    }

    /* renamed from: y7 */
    public static <T> ReplaySubject<T> m23888y7() {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeBoundBuffer(Integer.MAX_VALUE)));
    }

    /* renamed from: z7 */
    public static <T> ReplaySubject<T> m23889z7() {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeAndTimeBoundBuffer(Integer.MAX_VALUE, Long.MAX_VALUE, C5930c.m19983d())));
    }

    /* renamed from: D7 */
    public Throwable m23890D7() {
        if (this.f22435b.isTerminated()) {
            return this.f22435b.buffer.error();
        }
        return null;
    }

    /* renamed from: E7 */
    public T m23891E7() {
        return this.f22435b.buffer.last();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F7 */
    public Object[] m23892F7() {
        Object[] objArr = f22434c;
        Object[] objArrM23893G7 = m23893G7(objArr);
        return objArrM23893G7 == objArr ? new Object[0] : objArrM23893G7;
    }

    /* renamed from: G7 */
    public T[] m23893G7(T[] tArr) {
        return this.f22435b.buffer.toArray(tArr);
    }

    /* renamed from: H7 */
    public boolean m23894H7() {
        return !this.f22435b.buffer.isEmpty();
    }

    /* renamed from: I7 */
    public boolean m23895I7() {
        return this.f22435b.isTerminated() && this.f22435b.buffer.error() == null;
    }

    /* renamed from: J7 */
    public boolean m23896J7() {
        return this.f22435b.isTerminated() && this.f22435b.buffer.error() != null;
    }

    /* renamed from: L7 */
    public int m23898L7() {
        return this.f22435b.buffer.size();
    }

    /* renamed from: M7 */
    public int m23899M7() {
        return this.f22435b.get().length;
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f22435b.onCompleted();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f22435b.onError(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22435b.onNext(t9);
    }

    @Override // p336rx.subjects.AbstractC7160d
    /* renamed from: u7 */
    public boolean mo23122u7() {
        return this.f22435b.get().length != 0;
    }

    public ReplaySubject(ReplayState<T> replayState) {
        super(replayState);
        this.f22435b = replayState;
    }

    /* renamed from: B7 */
    public static <T> ReplaySubject<T> m23884B7(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        return m23885C7(j9, timeUnit, Integer.MAX_VALUE, abstractC6889h);
    }

    /* renamed from: K7 */
    public boolean m23897K7() {
        return m23894H7();
    }
}
