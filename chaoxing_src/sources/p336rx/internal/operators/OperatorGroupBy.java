package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import f90.C5874c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.producers.C7075a;
import p336rx.internal.util.C7134j;
import p336rx.internal.util.UtilityFunctions;
import p336rx.observables.C7151d;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorGroupBy<T, K, V> implements C6842e.b<C7151d<K, V>, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, ? extends K> f20991a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends V> f20992b;

    /* renamed from: c */
    public final int f20993c;

    /* renamed from: d */
    public final boolean f20994d;

    /* renamed from: e */
    public final InterfaceC6876o<InterfaceC6863b<K>, Map<K, Object>> f20995e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class State<T, K> extends AtomicInteger implements InterfaceC6888g, InterfaceC7141m, C6842e.a<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        final C6918c<?, K, T> parent;
        final Queue<Object> queue = new ConcurrentLinkedQueue();
        final AtomicBoolean cancelled = new AtomicBoolean();
        final AtomicReference<AbstractC7140l<? super T>> actual = new AtomicReference<>();
        final AtomicBoolean once = new AtomicBoolean();
        final AtomicLong requested = new AtomicLong();

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void call(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.once.compareAndSet(false, true)) {
                abstractC7140l.m23799l(this);
                abstractC7140l.setProducer(this);
                this.actual.lazySet(abstractC7140l);
                drain();
            } else {
                abstractC7140l.onError(new IllegalStateException("Only one Subscriber allowed!"));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public boolean checkTerminated(boolean z9, boolean z10, AbstractC7140l<? super T> abstractC7140l, boolean z11) {
            if (this.cancelled.get()) {
                this.queue.clear();
                this.parent.m23206K(this.key);
                return true;
            }
            if (!z9) {
                return false;
            }
            if (z11) {
                if (!z10) {
                    return false;
                }
                Throwable th = this.error;
                if (th != null) {
                    abstractC7140l.onError(th);
                } else {
                    abstractC7140l.onCompleted();
                }
                return true;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                this.queue.clear();
                abstractC7140l.onError(th2);
                return true;
            }
            if (!z10) {
                return false;
            }
            abstractC7140l.onCompleted();
            return true;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.cancelled.get();
        }

        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        public void onNext(T t9) {
            if (t9 == null) {
                this.error = new NullPointerException();
                this.done = true;
            } else {
                this.queue.offer(NotificationLite.m23150j(t9));
            }
            drain();
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j9);
            }
            if (j9 != 0) {
                C6946a.m23293b(this.requested, j9);
                drain();
            }
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.parent.m23206K(this.key);
            }
        }

        public State(int i9, C6918c<?, K, T> c6918c, K k9, boolean z9) {
            this.parent = c6918c;
            this.key = k9;
            this.delayError = z9;
        }

        public void drain() {
            boolean z9;
            if (getAndIncrement() == 0) {
                Queue<Object> queue = this.queue;
                boolean z10 = this.delayError;
                AbstractC7140l<? super T> abstractC7140l = this.actual.get();
                int iAddAndGet = 1;
                while (true) {
                    if (abstractC7140l != null) {
                        if (!checkTerminated(this.done, queue.isEmpty(), abstractC7140l, z10)) {
                            long j9 = this.requested.get();
                            long j10 = 0;
                            while (j10 != j9) {
                                boolean z11 = this.done;
                                Object objPoll = queue.poll();
                                if (objPoll == null) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (!checkTerminated(z11, z9, abstractC7140l, z10)) {
                                    if (z9) {
                                        break;
                                    }
                                    abstractC7140l.onNext((Object) NotificationLite.m23145e(objPoll));
                                    j10++;
                                } else {
                                    return;
                                }
                            }
                            if (j10 != 0) {
                                if (j9 != Long.MAX_VALUE) {
                                    C6946a.m23300i(this.requested, j10);
                                }
                                this.parent.f21010p.request(j10);
                            }
                        } else {
                            return;
                        }
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                    if (abstractC7140l == null) {
                        abstractC7140l = this.actual.get();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorGroupBy$a */
    public class C6916a implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ C6918c f20996a;

        public C6916a(C6918c c6918c) {
            this.f20996a = c6918c;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20996a.m23205J();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupBy$b */
    public static final class C6917b implements InterfaceC6888g {

        /* renamed from: a */
        public final C6918c<?, ?, ?> f20998a;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f20998a.m23211V(j9);
        }

        public C6917b(C6918c<?, ?, ?> c6918c) {
            this.f20998a = c6918c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupBy$c */
    public static final class C6918c<T, K, V> extends AbstractC7140l<T> {

        /* renamed from: w */
        public static final Object f20999w = new Object();

        /* renamed from: f */
        public final AbstractC7140l<? super C7151d<K, V>> f21000f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends K> f21001g;

        /* renamed from: h */
        public final InterfaceC6876o<? super T, ? extends V> f21002h;

        /* renamed from: i */
        public final int f21003i;

        /* renamed from: j */
        public final boolean f21004j;

        /* renamed from: k */
        public final Map<Object, C6919d<K, V>> f21005k;

        /* renamed from: l */
        public final Map<Object, C6919d<K, V>> f21006l;

        /* renamed from: m */
        public final Queue<C7151d<K, V>> f21007m = new ConcurrentLinkedQueue();

        /* renamed from: n */
        public final C6917b f21008n;

        /* renamed from: o */
        public final Queue<K> f21009o;

        /* renamed from: p */
        public final C7075a f21010p;

        /* renamed from: q */
        public final AtomicBoolean f21011q;

        /* renamed from: r */
        public final AtomicLong f21012r;

        /* renamed from: s */
        public final AtomicInteger f21013s;

        /* renamed from: t */
        public Throwable f21014t;

        /* renamed from: u */
        public volatile boolean f21015u;

        /* renamed from: v */
        public final AtomicInteger f21016v;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorGroupBy$c$a */
        public static class a<K> implements InterfaceC6863b<K> {

            /* renamed from: a */
            public final Queue<K> f21017a;

            public a(Queue<K> queue) {
                this.f21017a = queue;
            }

            @Override // p336rx.functions.InterfaceC6863b
            public void call(K k9) {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.f21017a.offer(k9);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: J */
        public void m23205J() {
            if (this.f21011q.compareAndSet(false, true) && this.f21013s.decrementAndGet() == 0) {
                unsubscribe();
            }
        }

        /* renamed from: K */
        public void m23206K(K k9) {
            if (k9 == null) {
                k9 = (K) f20999w;
            }
            if (this.f21005k.remove(k9) != null && this.f21013s.decrementAndGet() == 0) {
                unsubscribe();
            }
            if (this.f21009o != null) {
                this.f21006l.remove(k9);
            }
        }

        /* renamed from: Q */
        public boolean m23207Q(boolean z9, boolean z10, AbstractC7140l<? super C7151d<K, V>> abstractC7140l, Queue<?> queue) {
            if (!z9) {
                return false;
            }
            Throwable th = this.f21014t;
            if (th != null) {
                m23210U(abstractC7140l, queue, th);
                return true;
            }
            if (!z10) {
                return false;
            }
            this.f21000f.onCompleted();
            return true;
        }

        /* renamed from: T */
        public void m23209T() {
            if (this.f21016v.getAndIncrement() != 0) {
                return;
            }
            Queue<C7151d<K, V>> queue = this.f21007m;
            AbstractC7140l<? super C7151d<K, V>> abstractC7140l = this.f21000f;
            int iAddAndGet = 1;
            while (!m23207Q(this.f21015u, queue.isEmpty(), abstractC7140l, queue)) {
                long j9 = this.f21012r.get();
                long j10 = 0;
                while (j10 != j9) {
                    boolean z9 = this.f21015u;
                    C7151d<K, V> c7151dPoll = queue.poll();
                    boolean z10 = c7151dPoll == null;
                    if (m23207Q(z9, z10, abstractC7140l, queue)) {
                        return;
                    }
                    if (z10) {
                        break;
                    }
                    abstractC7140l.onNext(c7151dPoll);
                    j10++;
                }
                if (j10 != 0) {
                    if (j9 != Long.MAX_VALUE) {
                        C6946a.m23300i(this.f21012r, j10);
                    }
                    this.f21010p.request(j10);
                }
                iAddAndGet = this.f21016v.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* renamed from: V */
        public void m23211V(long j9) {
            if (j9 >= 0) {
                C6946a.m23293b(this.f21012r, j9);
                m23209T();
            } else {
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21015u) {
                return;
            }
            Iterator<C6919d<K, V>> it = this.f21005k.values().iterator();
            while (it.hasNext()) {
                it.next().m23213y7();
            }
            this.f21005k.clear();
            if (this.f21009o != null) {
                this.f21006l.clear();
                this.f21009o.clear();
            }
            this.f21015u = true;
            this.f21013s.decrementAndGet();
            m23209T();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21015u) {
                C5874c.m19755I(th);
                return;
            }
            this.f21014t = th;
            this.f21015u = true;
            this.f21013s.decrementAndGet();
            m23209T();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            boolean z9;
            if (this.f21015u) {
                return;
            }
            Queue<?> queue = this.f21007m;
            AbstractC7140l<? super C7151d<K, V>> abstractC7140l = this.f21000f;
            try {
                K kCall = this.f21001g.call(t9);
                Object obj = kCall != null ? kCall : f20999w;
                C6919d<K, V> c6919dM23212x7 = this.f21005k.get(obj);
                if (c6919dM23212x7 != null) {
                    z9 = false;
                } else {
                    if (this.f21011q.get()) {
                        return;
                    }
                    c6919dM23212x7 = C6919d.m23212x7(kCall, this.f21003i, this, this.f21004j);
                    this.f21005k.put(obj, c6919dM23212x7);
                    if (this.f21009o != null) {
                        this.f21006l.put(obj, c6919dM23212x7);
                    }
                    this.f21013s.getAndIncrement();
                    z9 = true;
                }
                try {
                    c6919dM23212x7.onNext(this.f21002h.call(t9));
                    if (this.f21009o != null) {
                        while (true) {
                            K kPoll = this.f21009o.poll();
                            if (kPoll == null) {
                                break;
                            }
                            C6919d<K, V> c6919dRemove = this.f21006l.remove(kPoll);
                            if (c6919dRemove != null) {
                                c6919dRemove.m23213y7();
                            }
                        }
                    }
                    if (z9) {
                        queue.offer(c6919dM23212x7);
                        m23209T();
                    }
                } catch (Throwable th) {
                    unsubscribe();
                    m23210U(abstractC7140l, queue, th);
                }
            } catch (Throwable th2) {
                unsubscribe();
                m23210U(abstractC7140l, queue, th2);
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21010p.m23621c(interfaceC6888g);
        }

        public C6918c(AbstractC7140l<? super C7151d<K, V>> abstractC7140l, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, int i9, boolean z9, InterfaceC6876o<InterfaceC6863b<K>, Map<K, Object>> interfaceC6876o3) {
            this.f21000f = abstractC7140l;
            this.f21001g = interfaceC6876o;
            this.f21002h = interfaceC6876o2;
            this.f21003i = i9;
            this.f21004j = z9;
            C7075a c7075a = new C7075a();
            this.f21010p = c7075a;
            c7075a.request(i9);
            this.f21008n = new C6917b(this);
            this.f21011q = new AtomicBoolean();
            this.f21012r = new AtomicLong();
            this.f21013s = new AtomicInteger(1);
            this.f21016v = new AtomicInteger();
            if (interfaceC6876o3 == null) {
                this.f21005k = new ConcurrentHashMap();
                this.f21009o = null;
            } else {
                ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                this.f21009o = concurrentLinkedQueue;
                this.f21005k = m23208S(interfaceC6876o3, new a(concurrentLinkedQueue));
            }
            this.f21006l = new ConcurrentHashMap();
        }

        /* renamed from: S */
        public final Map<Object, C6919d<K, V>> m23208S(InterfaceC6876o<InterfaceC6863b<K>, Map<K, Object>> interfaceC6876o, InterfaceC6863b<K> interfaceC6863b) {
            return interfaceC6876o.call(interfaceC6863b);
        }

        /* renamed from: U */
        public void m23210U(AbstractC7140l<? super C7151d<K, V>> abstractC7140l, Queue<?> queue, Throwable th) {
            queue.clear();
            ArrayList arrayList = new ArrayList(this.f21005k.values());
            this.f21005k.clear();
            if (this.f21009o != null) {
                this.f21006l.clear();
                this.f21009o.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C6919d) it.next()).onError(th);
            }
            abstractC7140l.onError(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupBy$d */
    public static final class C6919d<K, T> extends C7151d<K, T> {

        /* renamed from: c */
        public final State<T, K> f21018c;

        /* renamed from: x7 */
        public static <T, K> C6919d<K, T> m23212x7(K k9, int i9, C6918c<?, K, T> c6918c, boolean z9) {
            return new C6919d<>(k9, new State(i9, c6918c, k9, z9));
        }

        public void onError(Throwable th) {
            this.f21018c.onError(th);
        }

        public void onNext(T t9) {
            this.f21018c.onNext(t9);
        }

        /* renamed from: y7 */
        public void m23213y7() {
            this.f21018c.onComplete();
        }

        public C6919d(K k9, State<T, K> state) {
            super(k9, state);
            this.f21018c = state;
        }
    }

    public OperatorGroupBy(InterfaceC6876o<? super T, ? extends K> interfaceC6876o) {
        this(interfaceC6876o, UtilityFunctions.m23672c(), C7134j.f22337d, false, null);
    }

    public OperatorGroupBy(InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2) {
        this(interfaceC6876o, interfaceC6876o2, C7134j.f22337d, false, null);
    }

    public OperatorGroupBy(InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, InterfaceC6876o<InterfaceC6863b<K>, Map<K, Object>> interfaceC6876o3) {
        this(interfaceC6876o, interfaceC6876o2, C7134j.f22337d, false, interfaceC6876o3);
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23204f = m23204f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23204f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23204f(AbstractC7140l<? super C7151d<K, V>> abstractC7140l) {
        AbstractC7140l<? super C7151d<K, V>> abstractC7140l2;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            abstractC7140l2 = abstractC7140l;
            try {
                C6918c c6918c = new C6918c(abstractC7140l2, this.f20991a, this.f20992b, this.f20993c, this.f20994d, this.f20995e);
                abstractC7140l2.m23799l(C7167e.m23964a(new C6916a(c6918c)));
                abstractC7140l2.setProducer(c6918c.f21008n);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c6918c;
            } catch (Throwable th) {
                th = th;
                C6847a.m22957f(th, abstractC7140l2);
                AbstractC7140l<? super T> abstractC7140lM19602d = C5821h.m19602d();
                abstractC7140lM19602d.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return abstractC7140lM19602d;
            }
        } catch (Throwable th2) {
            th = th2;
            abstractC7140l2 = abstractC7140l;
        }
    }

    public OperatorGroupBy(InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, int i9, boolean z9, InterfaceC6876o<InterfaceC6863b<K>, Map<K, Object>> interfaceC6876o3) {
        this.f20991a = interfaceC6876o;
        this.f20992b = interfaceC6876o2;
        this.f20993c = i9;
        this.f20994d = z9;
        this.f20995e = interfaceC6876o3;
    }
}
