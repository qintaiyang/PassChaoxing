package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import f90.C33015c;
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
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.producers.C39858a;
import p933rx.internal.util.C39917j;
import p933rx.internal.util.UtilityFunctions;
import p933rx.observables.C39934d;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorGroupBy<T, K, V> implements C39625e.b<C39934d<K, V>, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, ? extends K> f144215a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends V> f144216b;

    /* renamed from: c */
    public final int f144217c;

    /* renamed from: d */
    public final boolean f144218d;

    /* renamed from: e */
    public final InterfaceC39659o<InterfaceC39646b<K>, Map<K, Object>> f144219e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class State<T, K> extends AtomicInteger implements InterfaceC39671g, InterfaceC39924m, C39625e.a<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        final C39701c<?, K, T> parent;
        final Queue<Object> queue = new ConcurrentLinkedQueue();
        final AtomicBoolean cancelled = new AtomicBoolean();
        final AtomicReference<AbstractC39923l<? super T>> actual = new AtomicReference<>();
        final AtomicBoolean once = new AtomicBoolean();
        final AtomicLong requested = new AtomicLong();

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void call(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.once.compareAndSet(false, true)) {
                abstractC39923l.m162245l(this);
                abstractC39923l.setProducer(this);
                this.actual.lazySet(abstractC39923l);
                drain();
            } else {
                abstractC39923l.onError(new IllegalStateException("Only one Subscriber allowed!"));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public boolean checkTerminated(boolean z11, boolean z12, AbstractC39923l<? super T> abstractC39923l, boolean z13) {
            if (this.cancelled.get()) {
                this.queue.clear();
                this.parent.m161652K(this.key);
                return true;
            }
            if (!z11) {
                return false;
            }
            if (z13) {
                if (!z12) {
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    abstractC39923l.onError(th2);
                } else {
                    abstractC39923l.onCompleted();
                }
                return true;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                this.queue.clear();
                abstractC39923l.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            abstractC39923l.onCompleted();
            return true;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.cancelled.get();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        public void onNext(T t11) {
            if (t11 == null) {
                this.error = new NullPointerException();
                this.done = true;
            } else {
                this.queue.offer(NotificationLite.m161596j(t11));
            }
            drain();
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j11);
            }
            if (j11 != 0) {
                C39729a.m161739b(this.requested, j11);
                drain();
            }
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.parent.m161652K(this.key);
            }
        }

        public State(int i11, C39701c<?, K, T> c39701c, K k11, boolean z11) {
            this.parent = c39701c;
            this.key = k11;
            this.delayError = z11;
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                Queue<Object> queue = this.queue;
                boolean z12 = this.delayError;
                AbstractC39923l<? super T> abstractC39923l = this.actual.get();
                int iAddAndGet = 1;
                while (true) {
                    if (abstractC39923l != null) {
                        if (!checkTerminated(this.done, queue.isEmpty(), abstractC39923l, z12)) {
                            long j11 = this.requested.get();
                            long j12 = 0;
                            while (j12 != j11) {
                                boolean z13 = this.done;
                                Object objPoll = queue.poll();
                                if (objPoll == null) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (!checkTerminated(z13, z11, abstractC39923l, z12)) {
                                    if (z11) {
                                        break;
                                    }
                                    abstractC39923l.onNext((Object) NotificationLite.m161591e(objPoll));
                                    j12++;
                                } else {
                                    return;
                                }
                            }
                            if (j12 != 0) {
                                if (j11 != Long.MAX_VALUE) {
                                    C39729a.m161746i(this.requested, j12);
                                }
                                this.parent.f144234p.request(j12);
                            }
                        } else {
                            return;
                        }
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                    if (abstractC39923l == null) {
                        abstractC39923l = this.actual.get();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorGroupBy$a */
    public class C39699a implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ C39701c f144220a;

        public C39699a(C39701c c39701c) {
            this.f144220a = c39701c;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144220a.m161651J();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupBy$b */
    public static final class C39700b implements InterfaceC39671g {

        /* renamed from: a */
        public final C39701c<?, ?, ?> f144222a;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144222a.m161657V(j11);
        }

        public C39700b(C39701c<?, ?, ?> c39701c) {
            this.f144222a = c39701c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupBy$c */
    public static final class C39701c<T, K, V> extends AbstractC39923l<T> {

        /* renamed from: w */
        public static final Object f144223w = new Object();

        /* renamed from: f */
        public final AbstractC39923l<? super C39934d<K, V>> f144224f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends K> f144225g;

        /* renamed from: h */
        public final InterfaceC39659o<? super T, ? extends V> f144226h;

        /* renamed from: i */
        public final int f144227i;

        /* renamed from: j */
        public final boolean f144228j;

        /* renamed from: k */
        public final Map<Object, C39702d<K, V>> f144229k;

        /* renamed from: l */
        public final Map<Object, C39702d<K, V>> f144230l;

        /* renamed from: m */
        public final Queue<C39934d<K, V>> f144231m = new ConcurrentLinkedQueue();

        /* renamed from: n */
        public final C39700b f144232n;

        /* renamed from: o */
        public final Queue<K> f144233o;

        /* renamed from: p */
        public final C39858a f144234p;

        /* renamed from: q */
        public final AtomicBoolean f144235q;

        /* renamed from: r */
        public final AtomicLong f144236r;

        /* renamed from: s */
        public final AtomicInteger f144237s;

        /* renamed from: t */
        public Throwable f144238t;

        /* renamed from: u */
        public volatile boolean f144239u;

        /* renamed from: v */
        public final AtomicInteger f144240v;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorGroupBy$c$a */
        public static class a<K> implements InterfaceC39646b<K> {

            /* renamed from: a */
            public final Queue<K> f144241a;

            public a(Queue<K> queue) {
                this.f144241a = queue;
            }

            @Override // p933rx.functions.InterfaceC39646b
            public void call(K k11) {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.f144241a.offer(k11);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: J */
        public void m161651J() {
            if (this.f144235q.compareAndSet(false, true) && this.f144237s.decrementAndGet() == 0) {
                unsubscribe();
            }
        }

        /* renamed from: K */
        public void m161652K(K k11) {
            if (k11 == null) {
                k11 = (K) f144223w;
            }
            if (this.f144229k.remove(k11) != null && this.f144237s.decrementAndGet() == 0) {
                unsubscribe();
            }
            if (this.f144233o != null) {
                this.f144230l.remove(k11);
            }
        }

        /* renamed from: Q */
        public boolean m161653Q(boolean z11, boolean z12, AbstractC39923l<? super C39934d<K, V>> abstractC39923l, Queue<?> queue) {
            if (!z11) {
                return false;
            }
            Throwable th2 = this.f144238t;
            if (th2 != null) {
                m161656U(abstractC39923l, queue, th2);
                return true;
            }
            if (!z12) {
                return false;
            }
            this.f144224f.onCompleted();
            return true;
        }

        /* renamed from: T */
        public void m161655T() {
            if (this.f144240v.getAndIncrement() != 0) {
                return;
            }
            Queue<C39934d<K, V>> queue = this.f144231m;
            AbstractC39923l<? super C39934d<K, V>> abstractC39923l = this.f144224f;
            int iAddAndGet = 1;
            while (!m161653Q(this.f144239u, queue.isEmpty(), abstractC39923l, queue)) {
                long j11 = this.f144236r.get();
                long j12 = 0;
                while (j12 != j11) {
                    boolean z11 = this.f144239u;
                    C39934d<K, V> c39934dPoll = queue.poll();
                    boolean z12 = c39934dPoll == null;
                    if (m161653Q(z11, z12, abstractC39923l, queue)) {
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    abstractC39923l.onNext(c39934dPoll);
                    j12++;
                }
                if (j12 != 0) {
                    if (j11 != Long.MAX_VALUE) {
                        C39729a.m161746i(this.f144236r, j12);
                    }
                    this.f144234p.request(j12);
                }
                iAddAndGet = this.f144240v.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* renamed from: V */
        public void m161657V(long j11) {
            if (j11 >= 0) {
                C39729a.m161739b(this.f144236r, j11);
                m161655T();
            } else {
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144239u) {
                return;
            }
            Iterator<C39702d<K, V>> it = this.f144229k.values().iterator();
            while (it.hasNext()) {
                it.next().m161659y7();
            }
            this.f144229k.clear();
            if (this.f144233o != null) {
                this.f144230l.clear();
                this.f144233o.clear();
            }
            this.f144239u = true;
            this.f144237s.decrementAndGet();
            m161655T();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144239u) {
                C33015c.m134136I(th2);
                return;
            }
            this.f144238t = th2;
            this.f144239u = true;
            this.f144237s.decrementAndGet();
            m161655T();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            boolean z11;
            if (this.f144239u) {
                return;
            }
            Queue<?> queue = this.f144231m;
            AbstractC39923l<? super C39934d<K, V>> abstractC39923l = this.f144224f;
            try {
                K kCall = this.f144225g.call(t11);
                Object obj = kCall != null ? kCall : f144223w;
                C39702d<K, V> c39702dM161658x7 = this.f144229k.get(obj);
                if (c39702dM161658x7 != null) {
                    z11 = false;
                } else {
                    if (this.f144235q.get()) {
                        return;
                    }
                    c39702dM161658x7 = C39702d.m161658x7(kCall, this.f144227i, this, this.f144228j);
                    this.f144229k.put(obj, c39702dM161658x7);
                    if (this.f144233o != null) {
                        this.f144230l.put(obj, c39702dM161658x7);
                    }
                    this.f144237s.getAndIncrement();
                    z11 = true;
                }
                try {
                    c39702dM161658x7.onNext(this.f144226h.call(t11));
                    if (this.f144233o != null) {
                        while (true) {
                            K kPoll = this.f144233o.poll();
                            if (kPoll == null) {
                                break;
                            }
                            C39702d<K, V> c39702dRemove = this.f144230l.remove(kPoll);
                            if (c39702dRemove != null) {
                                c39702dRemove.m161659y7();
                            }
                        }
                    }
                    if (z11) {
                        queue.offer(c39702dM161658x7);
                        m161655T();
                    }
                } catch (Throwable th2) {
                    unsubscribe();
                    m161656U(abstractC39923l, queue, th2);
                }
            } catch (Throwable th3) {
                unsubscribe();
                m161656U(abstractC39923l, queue, th3);
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144234p.m162067c(interfaceC39671g);
        }

        public C39701c(AbstractC39923l<? super C39934d<K, V>> abstractC39923l, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, int i11, boolean z11, InterfaceC39659o<InterfaceC39646b<K>, Map<K, Object>> interfaceC39659o3) {
            this.f144224f = abstractC39923l;
            this.f144225g = interfaceC39659o;
            this.f144226h = interfaceC39659o2;
            this.f144227i = i11;
            this.f144228j = z11;
            C39858a c39858a = new C39858a();
            this.f144234p = c39858a;
            c39858a.request(i11);
            this.f144232n = new C39700b(this);
            this.f144235q = new AtomicBoolean();
            this.f144236r = new AtomicLong();
            this.f144237s = new AtomicInteger(1);
            this.f144240v = new AtomicInteger();
            if (interfaceC39659o3 == null) {
                this.f144229k = new ConcurrentHashMap();
                this.f144233o = null;
            } else {
                ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                this.f144233o = concurrentLinkedQueue;
                this.f144229k = m161654S(interfaceC39659o3, new a(concurrentLinkedQueue));
            }
            this.f144230l = new ConcurrentHashMap();
        }

        /* renamed from: S */
        public final Map<Object, C39702d<K, V>> m161654S(InterfaceC39659o<InterfaceC39646b<K>, Map<K, Object>> interfaceC39659o, InterfaceC39646b<K> interfaceC39646b) {
            return interfaceC39659o.call(interfaceC39646b);
        }

        /* renamed from: U */
        public void m161656U(AbstractC39923l<? super C39934d<K, V>> abstractC39923l, Queue<?> queue, Throwable th2) {
            queue.clear();
            ArrayList arrayList = new ArrayList(this.f144229k.values());
            this.f144229k.clear();
            if (this.f144233o != null) {
                this.f144230l.clear();
                this.f144233o.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C39702d) it.next()).onError(th2);
            }
            abstractC39923l.onError(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupBy$d */
    public static final class C39702d<K, T> extends C39934d<K, T> {

        /* renamed from: c */
        public final State<T, K> f144242c;

        /* renamed from: x7 */
        public static <T, K> C39702d<K, T> m161658x7(K k11, int i11, C39701c<?, K, T> c39701c, boolean z11) {
            return new C39702d<>(k11, new State(i11, c39701c, k11, z11));
        }

        public void onError(Throwable th2) {
            this.f144242c.onError(th2);
        }

        public void onNext(T t11) {
            this.f144242c.onNext(t11);
        }

        /* renamed from: y7 */
        public void m161659y7() {
            this.f144242c.onComplete();
        }

        public C39702d(K k11, State<T, K> state) {
            super(k11, state);
            this.f144242c = state;
        }
    }

    public OperatorGroupBy(InterfaceC39659o<? super T, ? extends K> interfaceC39659o) {
        this(interfaceC39659o, UtilityFunctions.m162118c(), C39917j.f145561d, false, null);
    }

    public OperatorGroupBy(InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2) {
        this(interfaceC39659o, interfaceC39659o2, C39917j.f145561d, false, null);
    }

    public OperatorGroupBy(InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, InterfaceC39659o<InterfaceC39646b<K>, Map<K, Object>> interfaceC39659o3) {
        this(interfaceC39659o, interfaceC39659o2, C39917j.f145561d, false, interfaceC39659o3);
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161650f = m161650f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161650f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161650f(AbstractC39923l<? super C39934d<K, V>> abstractC39923l) {
        AbstractC39923l<? super C39934d<K, V>> abstractC39923l2;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            abstractC39923l2 = abstractC39923l;
            try {
                C39701c c39701c = new C39701c(abstractC39923l2, this.f144215a, this.f144216b, this.f144217c, this.f144218d, this.f144219e);
                abstractC39923l2.m162245l(C39950e.m162410a(new C39699a(c39701c)));
                abstractC39923l2.setProducer(c39701c.f144232n);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c39701c;
            } catch (Throwable th2) {
                th = th2;
                C39630a.m161403f(th, abstractC39923l2);
                AbstractC39923l<? super T> abstractC39923lM133289d = C32792h.m133289d();
                abstractC39923lM133289d.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return abstractC39923lM133289d;
            }
        } catch (Throwable th3) {
            th = th3;
            abstractC39923l2 = abstractC39923l;
        }
    }

    public OperatorGroupBy(InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, int i11, boolean z11, InterfaceC39659o<InterfaceC39646b<K>, Map<K, Object>> interfaceC39659o3) {
        this.f144215a = interfaceC39659o;
        this.f144216b = interfaceC39659o2;
        this.f144217c = i11;
        this.f144218d = z11;
        this.f144219e = interfaceC39659o3;
    }
}
