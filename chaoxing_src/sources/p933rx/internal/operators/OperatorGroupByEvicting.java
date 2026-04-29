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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorGroupByEvicting<T, K, V> implements C39625e.b<C39934d<K, V>, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, ? extends K> f144243a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends V> f144244b;

    /* renamed from: c */
    public final int f144245c;

    /* renamed from: d */
    public final boolean f144246d;

    /* renamed from: e */
    public final InterfaceC39659o<InterfaceC39646b<Object>, Map<K, Object>> f144247e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class State<T, K> extends AtomicInteger implements InterfaceC39671g, InterfaceC39924m, C39625e.a<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        final C39706d<?, K, T> parent;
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
                this.parent.m161663K(this.key);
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

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            Queue<Object> queue = this.queue;
            boolean z11 = this.delayError;
            AbstractC39923l<? super T> abstractC39923l = this.actual.get();
            int iAddAndGet = 1;
            while (true) {
                if (abstractC39923l != null) {
                    if (checkTerminated(this.done, queue.isEmpty(), abstractC39923l, z11)) {
                        return;
                    }
                    long j11 = this.requested.get();
                    boolean z12 = j11 == Long.MAX_VALUE;
                    long j12 = 0;
                    while (j11 != 0) {
                        boolean z13 = this.done;
                        Object objPoll = queue.poll();
                        boolean z14 = objPoll == null;
                        if (checkTerminated(z13, z14, abstractC39923l, z11)) {
                            return;
                        }
                        if (z14) {
                            break;
                        }
                        abstractC39923l.onNext((Object) NotificationLite.m161591e(objPoll));
                        j11--;
                        j12--;
                    }
                    if (j12 != 0) {
                        if (!z12) {
                            this.requested.addAndGet(j12);
                        }
                        this.parent.f144262o.request(-j12);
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
                this.parent.m161663K(this.key);
            }
        }

        public State(int i11, C39706d<?, K, T> c39706d, K k11, boolean z11) {
            this.parent = c39706d;
            this.key = k11;
            this.delayError = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$a */
    public class C39703a implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ C39706d f144248a;

        public C39703a(C39706d c39706d) {
            this.f144248a = c39706d;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144248a.m161662J();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$c */
    public static final class C39705c implements InterfaceC39671g {

        /* renamed from: a */
        public final C39706d<?, ?, ?> f144251a;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144251a.m161667U(j11);
        }

        public C39705c(C39706d<?, ?, ?> c39706d) {
            this.f144251a = c39706d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$d */
    public static final class C39706d<T, K, V> extends AbstractC39923l<T> {

        /* renamed from: v */
        public static final Object f144252v = new Object();

        /* renamed from: f */
        public final AbstractC39923l<? super C39934d<K, V>> f144253f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends K> f144254g;

        /* renamed from: h */
        public final InterfaceC39659o<? super T, ? extends V> f144255h;

        /* renamed from: i */
        public final int f144256i;

        /* renamed from: j */
        public final boolean f144257j;

        /* renamed from: k */
        public final Map<K, C39707e<K, V>> f144258k;

        /* renamed from: l */
        public final Queue<C39707e<K, V>> f144259l = new ConcurrentLinkedQueue();

        /* renamed from: m */
        public final C39705c f144260m;

        /* renamed from: n */
        public final Queue<C39707e<K, V>> f144261n;

        /* renamed from: o */
        public final C39858a f144262o;

        /* renamed from: p */
        public final AtomicBoolean f144263p;

        /* renamed from: q */
        public final AtomicLong f144264q;

        /* renamed from: r */
        public final AtomicInteger f144265r;

        /* renamed from: s */
        public Throwable f144266s;

        /* renamed from: t */
        public volatile boolean f144267t;

        /* renamed from: u */
        public final AtomicInteger f144268u;

        /* renamed from: J */
        public void m161662J() {
            if (this.f144263p.compareAndSet(false, true) && this.f144265r.decrementAndGet() == 0) {
                unsubscribe();
            }
        }

        /* renamed from: K */
        public void m161663K(K k11) {
            if (k11 == null) {
                k11 = (K) f144252v;
            }
            if (this.f144258k.remove(k11) == null || this.f144265r.decrementAndGet() != 0) {
                return;
            }
            unsubscribe();
        }

        /* renamed from: Q */
        public boolean m161664Q(boolean z11, boolean z12, AbstractC39923l<? super C39934d<K, V>> abstractC39923l, Queue<?> queue) {
            if (!z11) {
                return false;
            }
            Throwable th2 = this.f144266s;
            if (th2 != null) {
                m161666T(abstractC39923l, queue, th2);
                return true;
            }
            if (!z12) {
                return false;
            }
            this.f144253f.onCompleted();
            return true;
        }

        /* renamed from: S */
        public void m161665S() {
            if (this.f144268u.getAndIncrement() != 0) {
                return;
            }
            Queue<C39707e<K, V>> queue = this.f144259l;
            AbstractC39923l<? super C39934d<K, V>> abstractC39923l = this.f144253f;
            int iAddAndGet = 1;
            while (!m161664Q(this.f144267t, queue.isEmpty(), abstractC39923l, queue)) {
                long j11 = this.f144264q.get();
                boolean z11 = j11 == Long.MAX_VALUE;
                long j12 = 0;
                while (j11 != 0) {
                    boolean z12 = this.f144267t;
                    C39707e<K, V> c39707ePoll = queue.poll();
                    boolean z13 = c39707ePoll == null;
                    if (m161664Q(z12, z13, abstractC39923l, queue)) {
                        return;
                    }
                    if (z13) {
                        break;
                    }
                    abstractC39923l.onNext(c39707ePoll);
                    j11--;
                    j12--;
                }
                if (j12 != 0) {
                    if (!z11) {
                        this.f144264q.addAndGet(j12);
                    }
                    this.f144262o.request(-j12);
                }
                iAddAndGet = this.f144268u.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* renamed from: U */
        public void m161667U(long j11) {
            if (j11 >= 0) {
                C39729a.m161739b(this.f144264q, j11);
                m161665S();
            } else {
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144267t) {
                return;
            }
            Iterator<C39707e<K, V>> it = this.f144258k.values().iterator();
            while (it.hasNext()) {
                it.next().m161669y7();
            }
            this.f144258k.clear();
            Queue<C39707e<K, V>> queue = this.f144261n;
            if (queue != null) {
                queue.clear();
            }
            this.f144267t = true;
            this.f144265r.decrementAndGet();
            m161665S();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144267t) {
                C33015c.m134136I(th2);
                return;
            }
            this.f144266s = th2;
            this.f144267t = true;
            this.f144265r.decrementAndGet();
            m161665S();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144267t) {
                return;
            }
            Queue<?> queue = this.f144259l;
            AbstractC39923l<? super C39934d<K, V>> abstractC39923l = this.f144253f;
            try {
                K kCall = this.f144254g.call(t11);
                Object obj = kCall != null ? kCall : f144252v;
                C39707e c39707eM161668x7 = this.f144258k.get(obj);
                if (c39707eM161668x7 == null) {
                    if (this.f144263p.get()) {
                        return;
                    }
                    c39707eM161668x7 = C39707e.m161668x7(kCall, this.f144256i, this, this.f144257j);
                    this.f144258k.put(obj, c39707eM161668x7);
                    this.f144265r.getAndIncrement();
                    queue.offer(c39707eM161668x7);
                    m161665S();
                }
                try {
                    c39707eM161668x7.onNext(this.f144255h.call(t11));
                    if (this.f144261n == null) {
                        return;
                    }
                    while (true) {
                        C39707e<K, V> c39707ePoll = this.f144261n.poll();
                        if (c39707ePoll == null) {
                            return;
                        } else {
                            c39707ePoll.m161669y7();
                        }
                    }
                } catch (Throwable th2) {
                    unsubscribe();
                    m161666T(abstractC39923l, queue, th2);
                }
            } catch (Throwable th3) {
                unsubscribe();
                m161666T(abstractC39923l, queue, th3);
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144262o.m162067c(interfaceC39671g);
        }

        public C39706d(AbstractC39923l<? super C39934d<K, V>> abstractC39923l, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, int i11, boolean z11, Map<K, C39707e<K, V>> map, Queue<C39707e<K, V>> queue) {
            this.f144253f = abstractC39923l;
            this.f144254g = interfaceC39659o;
            this.f144255h = interfaceC39659o2;
            this.f144256i = i11;
            this.f144257j = z11;
            C39858a c39858a = new C39858a();
            this.f144262o = c39858a;
            c39858a.request(i11);
            this.f144260m = new C39705c(this);
            this.f144263p = new AtomicBoolean();
            this.f144264q = new AtomicLong();
            this.f144265r = new AtomicInteger(1);
            this.f144268u = new AtomicInteger();
            this.f144258k = map;
            this.f144261n = queue;
        }

        /* renamed from: T */
        public void m161666T(AbstractC39923l<? super C39934d<K, V>> abstractC39923l, Queue<?> queue, Throwable th2) {
            queue.clear();
            ArrayList arrayList = new ArrayList(this.f144258k.values());
            this.f144258k.clear();
            Queue<C39707e<K, V>> queue2 = this.f144261n;
            if (queue2 != null) {
                queue2.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C39707e) it.next()).onError(th2);
            }
            abstractC39923l.onError(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$e */
    public static final class C39707e<K, T> extends C39934d<K, T> {

        /* renamed from: c */
        public final State<T, K> f144269c;

        /* renamed from: x7 */
        public static <T, K> C39707e<K, T> m161668x7(K k11, int i11, C39706d<?, K, T> c39706d, boolean z11) {
            return new C39707e<>(k11, new State(i11, c39706d, k11, z11));
        }

        public void onError(Throwable th2) {
            this.f144269c.onError(th2);
        }

        public void onNext(T t11) {
            this.f144269c.onNext(t11);
        }

        /* renamed from: y7 */
        public void m161669y7() {
            this.f144269c.onComplete();
        }

        public C39707e(K k11, State<T, K> state) {
            super(k11, state);
            this.f144269c = state;
        }
    }

    public OperatorGroupByEvicting(InterfaceC39659o<? super T, ? extends K> interfaceC39659o) {
        this(interfaceC39659o, UtilityFunctions.m162118c(), C39917j.f145561d, false, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$b */
    public static class C39704b<K, V> implements InterfaceC39646b<C39707e<K, V>> {

        /* renamed from: a */
        public final Queue<C39707e<K, V>> f144250a;

        public C39704b(Queue<C39707e<K, V>> queue) {
            this.f144250a = queue;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161661f((C39707e) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161661f(C39707e<K, V> c39707e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144250a.offer(c39707e);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public OperatorGroupByEvicting(InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2) {
        this(interfaceC39659o, interfaceC39659o2, C39917j.f145561d, false, null);
    }

    public OperatorGroupByEvicting(InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, int i11, boolean z11, InterfaceC39659o<InterfaceC39646b<Object>, Map<K, Object>> interfaceC39659o3) {
        this.f144243a = interfaceC39659o;
        this.f144244b = interfaceC39659o2;
        this.f144245c = i11;
        this.f144246d = z11;
        this.f144247e = interfaceC39659o3;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161660f = m161660f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161660f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161660f(AbstractC39923l<? super C39934d<K, V>> abstractC39923l) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> mapCall;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f144247e == null) {
            mapCall = new ConcurrentHashMap<>();
            concurrentLinkedQueue = null;
        } else {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            try {
                mapCall = this.f144247e.call(new C39704b(concurrentLinkedQueue));
            } catch (Throwable th2) {
                C39630a.m161403f(th2, abstractC39923l);
                AbstractC39923l<? super T> abstractC39923lM133289d = C32792h.m133289d();
                abstractC39923lM133289d.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return abstractC39923lM133289d;
            }
        }
        C39706d c39706d = new C39706d(abstractC39923l, this.f144243a, this.f144244b, this.f144245c, this.f144246d, mapCall, concurrentLinkedQueue);
        abstractC39923l.m162245l(C39950e.m162410a(new C39703a(c39706d)));
        abstractC39923l.setProducer(c39706d.f144260m);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c39706d;
    }
}
