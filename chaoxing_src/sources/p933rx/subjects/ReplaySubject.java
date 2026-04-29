package p933rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import g90.C33322c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.internal.operators.C39729a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ReplaySubject<T> extends AbstractC39943d<T, T> {

    /* renamed from: c */
    public static final Object[] f145658c = new Object[0];

    /* renamed from: b */
    public final ReplayState<T> f145659b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplayProducer<T> extends AtomicInteger implements InterfaceC39671g, InterfaceC39924m {
        private static final long serialVersionUID = -5006209596735204567L;
        final AbstractC39923l<? super T> actual;
        int index;
        Object node;
        final AtomicLong requested = new AtomicLong();
        final ReplayState<T> state;
        int tailIndex;

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.actual.isUnsubscribed();
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 > 0) {
                C39729a.m161739b(this.requested, j11);
                this.state.buffer.mo162346a(this);
            } else {
                if (j11 >= 0) {
                    return;
                }
                throw new IllegalArgumentException("n >= required but it was " + j11);
            }
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.state.remove(this);
        }

        public ReplayProducer(AbstractC39923l<? super T> abstractC39923l, ReplayState<T> replayState) {
            this.actual = abstractC39923l;
            this.state = replayState;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplaySizeAndTimeBoundBuffer<T> implements InterfaceC39935a<T> {

        /* renamed from: a */
        public final int f145660a;

        /* renamed from: b */
        public final long f145661b;

        /* renamed from: c */
        public final AbstractC39672h f145662c;

        /* renamed from: d */
        public volatile TimedNode<T> f145663d;

        /* renamed from: e */
        public TimedNode<T> f145664e;

        /* renamed from: f */
        public int f145665f;

        /* renamed from: g */
        public volatile boolean f145666g;

        /* renamed from: h */
        public Throwable f145667h;

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void error(Throwable th2) {
            m162347b();
            this.f145667h = th2;
            this.f145666g = true;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
            private static final long serialVersionUID = 3713592843205853725L;
            final long timestamp;
            final T value;

            public TimedNode(T t11, long j11) {
                this.value = t11;
                this.timestamp = j11;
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
        
            r3 = r17.f145666g;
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
            r1 = r17.f145667h;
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
        
            p933rx.internal.operators.C39729a.m161746i(r18.requested, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0099, code lost:
        
            r18.node = r7;
            r4 = r18.addAndGet(-r4);
         */
        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo162346a(ReplayProducer<T> replayProducer) {
            if (replayProducer.getAndIncrement() != 0) {
                return;
            }
            AbstractC39923l<? super T> abstractC39923l = replayProducer.actual;
            int iAddAndGet = 1;
            do {
                long j11 = replayProducer.requested.get();
                TimedNode<T> timedNodeM162348c = (TimedNode) replayProducer.node;
                if (timedNodeM162348c == null) {
                    timedNodeM162348c = m162348c();
                }
                long j12 = 0;
                while (true) {
                    boolean z11 = false;
                    if (j12 == j11) {
                        break;
                    }
                    if (abstractC39923l.isUnsubscribed()) {
                        replayProducer.node = null;
                        return;
                    }
                    boolean z12 = this.f145666g;
                    TimedNode<T> timedNode = timedNodeM162348c.get();
                    boolean z13 = timedNode == null;
                    if (z12 && z13) {
                        replayProducer.node = null;
                        Throwable th2 = this.f145667h;
                        if (th2 != null) {
                            abstractC39923l.onError(th2);
                            return;
                        } else {
                            abstractC39923l.onCompleted();
                            return;
                        }
                    }
                    if (z13) {
                        break;
                    }
                    abstractC39923l.onNext(timedNode.value);
                    j12++;
                    timedNodeM162348c = timedNode;
                }
            } while (iAddAndGet != 0);
        }

        /* renamed from: b */
        public void m162347b() {
            long jMo135088b = this.f145662c.mo135088b() - this.f145661b;
            TimedNode<T> timedNode = this.f145663d;
            TimedNode<T> timedNode2 = timedNode;
            while (true) {
                TimedNode<T> timedNode3 = timedNode2.get();
                if (timedNode3 == null || timedNode3.timestamp > jMo135088b) {
                    break;
                } else {
                    timedNode2 = timedNode3;
                }
            }
            if (timedNode != timedNode2) {
                this.f145663d = timedNode2;
            }
        }

        /* renamed from: c */
        public TimedNode<T> m162348c() {
            long jMo135088b = this.f145662c.mo135088b() - this.f145661b;
            TimedNode<T> timedNode = this.f145663d;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null || timedNode2.timestamp > jMo135088b) {
                    break;
                }
                timedNode = timedNode2;
            }
            return timedNode;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public boolean isComplete() {
            return this.f145666g;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void next(T t11) {
            TimedNode<T> timedNode;
            long jMo135088b = this.f145662c.mo135088b();
            TimedNode<T> timedNode2 = new TimedNode<>(t11, jMo135088b);
            this.f145664e.set(timedNode2);
            this.f145664e = timedNode2;
            long j11 = jMo135088b - this.f145661b;
            int i11 = this.f145665f;
            TimedNode<T> timedNode3 = this.f145663d;
            if (i11 == this.f145660a) {
                timedNode = timedNode3.get();
            } else {
                i11++;
                timedNode = timedNode3;
            }
            while (true) {
                TimedNode<T> timedNode4 = timedNode.get();
                if (timedNode4 == null || timedNode4.timestamp > j11) {
                    break;
                }
                i11--;
                timedNode = timedNode4;
            }
            this.f145665f = i11;
            if (timedNode != timedNode3) {
                this.f145663d = timedNode;
            }
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList();
            for (TimedNode<T> timedNode = m162348c().get(); timedNode != null; timedNode = timedNode.get()) {
                arrayList.add(timedNode.value);
            }
            return (T[]) arrayList.toArray(tArr);
        }

        public ReplaySizeAndTimeBoundBuffer(int i11, long j11, AbstractC39672h abstractC39672h) {
            this.f145660a = i11;
            TimedNode<T> timedNode = new TimedNode<>(null, 0L);
            this.f145664e = timedNode;
            this.f145663d = timedNode;
            this.f145661b = j11;
            this.f145662c = abstractC39672h;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void complete() {
            m162347b();
            this.f145666g = true;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public boolean isEmpty() {
            if (m162348c().get() == null) {
                return true;
            }
            return false;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public T last() {
            TimedNode<T> timedNodeM162348c = m162348c();
            while (true) {
                TimedNode<T> timedNode = timedNodeM162348c.get();
                if (timedNode != null) {
                    timedNodeM162348c = timedNode;
                } else {
                    return timedNodeM162348c.value;
                }
            }
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public int size() {
            TimedNode<T> timedNode = m162348c().get();
            int i11 = 0;
            while (timedNode != null && i11 != Integer.MAX_VALUE) {
                timedNode = timedNode.get();
                i11++;
            }
            return i11;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public Throwable error() {
            return this.f145667h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplaySizeBoundBuffer<T> implements InterfaceC39935a<T> {

        /* renamed from: a */
        public final int f145668a;

        /* renamed from: b */
        public volatile Node<T> f145669b;

        /* renamed from: c */
        public Node<T> f145670c;

        /* renamed from: d */
        public int f145671d;

        /* renamed from: e */
        public volatile boolean f145672e;

        /* renamed from: f */
        public Throwable f145673f;

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void complete() {
            this.f145672e = true;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void error(Throwable th2) {
            this.f145673f = th2;
            this.f145672e = true;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Node<T> extends AtomicReference<Node<T>> {
            private static final long serialVersionUID = 3713592843205853725L;
            final T value;

            public Node(T t11) {
                this.value = t11;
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
        
            r3 = r17.f145672e;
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
            r1 = r17.f145673f;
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
        
            p933rx.internal.operators.C39729a.m161746i(r18.requested, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0097, code lost:
        
            r18.node = r7;
            r4 = r18.addAndGet(-r4);
         */
        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo162346a(ReplayProducer<T> replayProducer) {
            if (replayProducer.getAndIncrement() != 0) {
                return;
            }
            AbstractC39923l<? super T> abstractC39923l = replayProducer.actual;
            int iAddAndGet = 1;
            do {
                long j11 = replayProducer.requested.get();
                Node<T> node = (Node) replayProducer.node;
                if (node == null) {
                    node = this.f145669b;
                }
                long j12 = 0;
                while (true) {
                    boolean z11 = false;
                    if (j12 == j11) {
                        break;
                    }
                    if (abstractC39923l.isUnsubscribed()) {
                        replayProducer.node = null;
                        return;
                    }
                    boolean z12 = this.f145672e;
                    Node<T> node2 = node.get();
                    boolean z13 = node2 == null;
                    if (z12 && z13) {
                        replayProducer.node = null;
                        Throwable th2 = this.f145673f;
                        if (th2 != null) {
                            abstractC39923l.onError(th2);
                            return;
                        } else {
                            abstractC39923l.onCompleted();
                            return;
                        }
                    }
                    if (z13) {
                        break;
                    }
                    abstractC39923l.onNext(node2.value);
                    j12++;
                    node = node2;
                }
            } while (iAddAndGet != 0);
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public boolean isComplete() {
            return this.f145672e;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public boolean isEmpty() {
            return this.f145669b.get() == null;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public T last() {
            Node<T> node = this.f145669b;
            while (true) {
                Node<T> node2 = node.get();
                if (node2 == null) {
                    return node.value;
                }
                node = node2;
            }
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void next(T t11) {
            Node<T> node = new Node<>(t11);
            this.f145670c.set(node);
            this.f145670c = node;
            int i11 = this.f145671d;
            if (i11 == this.f145668a) {
                this.f145669b = this.f145669b.get();
            } else {
                this.f145671d = i11 + 1;
            }
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public int size() {
            Node<T> node = this.f145669b.get();
            int i11 = 0;
            while (node != null && i11 != Integer.MAX_VALUE) {
                node = node.get();
                i11++;
            }
            return i11;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList();
            for (Node<T> node = this.f145669b.get(); node != null; node = node.get()) {
                arrayList.add(node.value);
            }
            return (T[]) arrayList.toArray(tArr);
        }

        public ReplaySizeBoundBuffer(int i11) {
            this.f145668a = i11;
            Node<T> node = new Node<>(null);
            this.f145670c = node;
            this.f145669b = node;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public Throwable error() {
            return this.f145673f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ReplayState<T> extends AtomicReference<ReplayProducer<T>[]> implements C39625e.a<T>, InterfaceC39631f<T> {
        static final ReplayProducer[] EMPTY = new ReplayProducer[0];
        static final ReplayProducer[] TERMINATED = new ReplayProducer[0];
        private static final long serialVersionUID = 5952362471246910544L;
        final InterfaceC39935a<T> buffer;

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void call(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ReplayProducer<T> replayProducer = new ReplayProducer<>(abstractC39923l, this);
            abstractC39923l.m162245l(replayProducer);
            abstractC39923l.setProducer(replayProducer);
            if (add(replayProducer) && replayProducer.isUnsubscribed()) {
                remove(replayProducer);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                this.buffer.mo162346a(replayProducer);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            InterfaceC39935a<T> interfaceC39935a = this.buffer;
            interfaceC39935a.complete();
            for (ReplayProducer<T> replayProducer : getAndSet(TERMINATED)) {
                interfaceC39935a.mo162346a(replayProducer);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            InterfaceC39935a<T> interfaceC39935a = this.buffer;
            interfaceC39935a.error(th2);
            ArrayList arrayList = null;
            for (ReplayProducer<T> replayProducer : getAndSet(TERMINATED)) {
                try {
                    interfaceC39935a.mo162346a(replayProducer);
                } catch (Throwable th3) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th3);
                }
            }
            C39630a.m161401d(arrayList);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            InterfaceC39935a<T> interfaceC39935a = this.buffer;
            interfaceC39935a.next(t11);
            for (ReplayProducer<T> replayProducer : get()) {
                interfaceC39935a.mo162346a(replayProducer);
            }
        }

        public ReplayState(InterfaceC39935a<T> interfaceC39935a) {
            this.buffer = interfaceC39935a;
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
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            if (replayProducerArr[i11] == replayProducer) {
                                break;
                            } else {
                                i11++;
                            }
                        } else {
                            i11 = -1;
                            break;
                        }
                    }
                    if (i11 >= 0) {
                        if (length == 1) {
                            replayProducerArr2 = EMPTY;
                        } else {
                            ReplayProducer[] replayProducerArr3 = new ReplayProducer[length - 1];
                            System.arraycopy(replayProducerArr, 0, replayProducerArr3, 0, i11);
                            System.arraycopy(replayProducerArr, i11 + 1, replayProducerArr3, i11, (length - i11) - 1);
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
    public interface InterfaceC39935a<T> {
        /* renamed from: a */
        void mo162346a(ReplayProducer<T> replayProducer);

        void complete();

        Throwable error();

        void error(Throwable th2);

        boolean isComplete();

        boolean isEmpty();

        T last();

        void next(T t11);

        int size();

        T[] toArray(T[] tArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subjects.ReplaySubject$b */
    public static final class C39936b<T> implements InterfaceC39935a<T> {

        /* renamed from: a */
        public final int f145674a;

        /* renamed from: b */
        public volatile int f145675b;

        /* renamed from: c */
        public final Object[] f145676c;

        /* renamed from: d */
        public Object[] f145677d;

        /* renamed from: e */
        public int f145678e;

        /* renamed from: f */
        public volatile boolean f145679f;

        /* renamed from: g */
        public Throwable f145680g;

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void complete() {
            this.f145679f = true;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void error(Throwable th2) {
            if (this.f145679f) {
                C33015c.m134136I(th2);
            } else {
                this.f145680g = th2;
                this.f145679f = true;
            }
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        /* renamed from: a */
        public void mo162346a(ReplayProducer<T> replayProducer) {
            long j11;
            if (replayProducer.getAndIncrement() != 0) {
                return;
            }
            AbstractC39923l<? super T> abstractC39923l = replayProducer.actual;
            int i11 = this.f145674a;
            int iAddAndGet = 1;
            do {
                long j12 = replayProducer.requested.get();
                Object[] objArr = (Object[]) replayProducer.node;
                if (objArr == null) {
                    objArr = this.f145676c;
                }
                int i12 = replayProducer.tailIndex;
                int i13 = replayProducer.index;
                long j13 = 0;
                while (true) {
                    if (j13 == j12) {
                        j11 = 0;
                        break;
                    }
                    if (abstractC39923l.isUnsubscribed()) {
                        replayProducer.node = null;
                        return;
                    }
                    j11 = 0;
                    boolean z11 = this.f145679f;
                    boolean z12 = i13 == this.f145675b;
                    if (z11 && z12) {
                        replayProducer.node = null;
                        Throwable th2 = this.f145680g;
                        if (th2 != null) {
                            abstractC39923l.onError(th2);
                            return;
                        } else {
                            abstractC39923l.onCompleted();
                            return;
                        }
                    }
                    if (z12) {
                        break;
                    }
                    if (i12 == i11) {
                        objArr = (Object[]) objArr[i12];
                        i12 = 0;
                    }
                    abstractC39923l.onNext(objArr[i12]);
                    j13++;
                    i12++;
                    i13++;
                }
                if (j13 == j12) {
                    if (abstractC39923l.isUnsubscribed()) {
                        replayProducer.node = null;
                        return;
                    }
                    boolean z13 = this.f145679f;
                    boolean z14 = i13 == this.f145675b;
                    if (z13 && z14) {
                        replayProducer.node = null;
                        Throwable th3 = this.f145680g;
                        if (th3 != null) {
                            abstractC39923l.onError(th3);
                            return;
                        } else {
                            abstractC39923l.onCompleted();
                            return;
                        }
                    }
                }
                if (j13 != j11 && j12 != Long.MAX_VALUE) {
                    C39729a.m161746i(replayProducer.requested, j13);
                }
                replayProducer.index = i13;
                replayProducer.tailIndex = i12;
                replayProducer.node = objArr;
                iAddAndGet = replayProducer.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public boolean isComplete() {
            return this.f145679f;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public boolean isEmpty() {
            return this.f145675b == 0;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public T last() {
            int i11 = this.f145675b;
            if (i11 == 0) {
                return null;
            }
            Object[] objArr = this.f145676c;
            int i12 = this.f145674a;
            while (i11 >= i12) {
                objArr = (Object[]) objArr[i12];
                i11 -= i12;
            }
            return (T) objArr[i11 - 1];
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public void next(T t11) {
            if (this.f145679f) {
                return;
            }
            int i11 = this.f145678e;
            Object[] objArr = this.f145677d;
            if (i11 == objArr.length - 1) {
                Object[] objArr2 = new Object[objArr.length];
                objArr2[0] = t11;
                this.f145678e = 1;
                objArr[i11] = objArr2;
                this.f145677d = objArr2;
            } else {
                objArr[i11] = t11;
                this.f145678e = i11 + 1;
            }
            this.f145675b++;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public int size() {
            return this.f145675b;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public T[] toArray(T[] tArr) {
            int i11 = this.f145675b;
            if (tArr.length < i11) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i11));
            }
            Object[] objArr = this.f145676c;
            int i12 = this.f145674a;
            int i13 = 0;
            while (true) {
                int i14 = i13 + i12;
                if (i14 >= i11) {
                    break;
                }
                System.arraycopy(objArr, 0, tArr, i13, i12);
                objArr = objArr[i12];
                i13 = i14;
            }
            System.arraycopy(objArr, 0, tArr, i13, i11 - i13);
            if (tArr.length > i11) {
                tArr[i11] = null;
            }
            return tArr;
        }

        public C39936b(int i11) {
            this.f145674a = i11;
            Object[] objArr = new Object[i11 + 1];
            this.f145676c = objArr;
            this.f145677d = objArr;
        }

        @Override // p933rx.subjects.ReplaySubject.InterfaceC39935a
        public Throwable error() {
            return this.f145680g;
        }
    }

    /* renamed from: A7 */
    public static <T> ReplaySubject<T> m162329A7(int i11) {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeBoundBuffer(i11)));
    }

    /* renamed from: C7 */
    public static <T> ReplaySubject<T> m162331C7(long j11, TimeUnit timeUnit, int i11, AbstractC39672h abstractC39672h) {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeAndTimeBoundBuffer(i11, timeUnit.toMillis(j11), abstractC39672h)));
    }

    /* renamed from: w7 */
    public static <T> ReplaySubject<T> m162332w7() {
        return m162333x7(16);
    }

    /* renamed from: x7 */
    public static <T> ReplaySubject<T> m162333x7(int i11) {
        if (i11 > 0) {
            return new ReplaySubject<>(new ReplayState(new C39936b(i11)));
        }
        throw new IllegalArgumentException("capacity > 0 required but it was " + i11);
    }

    /* renamed from: y7 */
    public static <T> ReplaySubject<T> m162334y7() {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeBoundBuffer(Integer.MAX_VALUE)));
    }

    /* renamed from: z7 */
    public static <T> ReplaySubject<T> m162335z7() {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeAndTimeBoundBuffer(Integer.MAX_VALUE, Long.MAX_VALUE, C33322c.m135078d())));
    }

    /* renamed from: D7 */
    public Throwable m162336D7() {
        if (this.f145659b.isTerminated()) {
            return this.f145659b.buffer.error();
        }
        return null;
    }

    /* renamed from: E7 */
    public T m162337E7() {
        return this.f145659b.buffer.last();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F7 */
    public Object[] m162338F7() {
        Object[] objArr = f145658c;
        Object[] objArrM162339G7 = m162339G7(objArr);
        return objArrM162339G7 == objArr ? new Object[0] : objArrM162339G7;
    }

    /* renamed from: G7 */
    public T[] m162339G7(T[] tArr) {
        return this.f145659b.buffer.toArray(tArr);
    }

    /* renamed from: H7 */
    public boolean m162340H7() {
        return !this.f145659b.buffer.isEmpty();
    }

    /* renamed from: I7 */
    public boolean m162341I7() {
        return this.f145659b.isTerminated() && this.f145659b.buffer.error() == null;
    }

    /* renamed from: J7 */
    public boolean m162342J7() {
        return this.f145659b.isTerminated() && this.f145659b.buffer.error() != null;
    }

    /* renamed from: L7 */
    public int m162344L7() {
        return this.f145659b.buffer.size();
    }

    /* renamed from: M7 */
    public int m162345M7() {
        return this.f145659b.get().length;
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f145659b.onCompleted();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f145659b.onError(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145659b.onNext(t11);
    }

    @Override // p933rx.subjects.AbstractC39943d
    /* renamed from: u7 */
    public boolean mo161568u7() {
        return this.f145659b.get().length != 0;
    }

    public ReplaySubject(ReplayState<T> replayState) {
        super(replayState);
        this.f145659b = replayState;
    }

    /* renamed from: B7 */
    public static <T> ReplaySubject<T> m162330B7(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        return m162331C7(j11, timeUnit, Integer.MAX_VALUE, abstractC39672h);
    }

    /* renamed from: K7 */
    public boolean m162343K7() {
        return m162340H7();
    }
}
