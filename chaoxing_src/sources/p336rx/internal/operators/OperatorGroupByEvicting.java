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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorGroupByEvicting<T, K, V> implements C6842e.b<C7151d<K, V>, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, ? extends K> f21019a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends V> f21020b;

    /* renamed from: c */
    public final int f21021c;

    /* renamed from: d */
    public final boolean f21022d;

    /* renamed from: e */
    public final InterfaceC6876o<InterfaceC6863b<Object>, Map<K, Object>> f21023e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class State<T, K> extends AtomicInteger implements InterfaceC6888g, InterfaceC7141m, C6842e.a<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        final C6923d<?, K, T> parent;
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
                this.parent.m23217K(this.key);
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

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            Queue<Object> queue = this.queue;
            boolean z9 = this.delayError;
            AbstractC7140l<? super T> abstractC7140l = this.actual.get();
            int iAddAndGet = 1;
            while (true) {
                if (abstractC7140l != null) {
                    if (checkTerminated(this.done, queue.isEmpty(), abstractC7140l, z9)) {
                        return;
                    }
                    long j9 = this.requested.get();
                    boolean z10 = j9 == Long.MAX_VALUE;
                    long j10 = 0;
                    while (j9 != 0) {
                        boolean z11 = this.done;
                        Object objPoll = queue.poll();
                        boolean z12 = objPoll == null;
                        if (checkTerminated(z11, z12, abstractC7140l, z9)) {
                            return;
                        }
                        if (z12) {
                            break;
                        }
                        abstractC7140l.onNext((Object) NotificationLite.m23145e(objPoll));
                        j9--;
                        j10--;
                    }
                    if (j10 != 0) {
                        if (!z10) {
                            this.requested.addAndGet(j10);
                        }
                        this.parent.f21038o.request(-j10);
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
                this.parent.m23217K(this.key);
            }
        }

        public State(int i9, C6923d<?, K, T> c6923d, K k9, boolean z9) {
            this.parent = c6923d;
            this.key = k9;
            this.delayError = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$a */
    public class C6920a implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ C6923d f21024a;

        public C6920a(C6923d c6923d) {
            this.f21024a = c6923d;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f21024a.m23216J();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$c */
    public static final class C6922c implements InterfaceC6888g {

        /* renamed from: a */
        public final C6923d<?, ?, ?> f21027a;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21027a.m23221U(j9);
        }

        public C6922c(C6923d<?, ?, ?> c6923d) {
            this.f21027a = c6923d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$d */
    public static final class C6923d<T, K, V> extends AbstractC7140l<T> {

        /* renamed from: v */
        public static final Object f21028v = new Object();

        /* renamed from: f */
        public final AbstractC7140l<? super C7151d<K, V>> f21029f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends K> f21030g;

        /* renamed from: h */
        public final InterfaceC6876o<? super T, ? extends V> f21031h;

        /* renamed from: i */
        public final int f21032i;

        /* renamed from: j */
        public final boolean f21033j;

        /* renamed from: k */
        public final Map<K, C6924e<K, V>> f21034k;

        /* renamed from: l */
        public final Queue<C6924e<K, V>> f21035l = new ConcurrentLinkedQueue();

        /* renamed from: m */
        public final C6922c f21036m;

        /* renamed from: n */
        public final Queue<C6924e<K, V>> f21037n;

        /* renamed from: o */
        public final C7075a f21038o;

        /* renamed from: p */
        public final AtomicBoolean f21039p;

        /* renamed from: q */
        public final AtomicLong f21040q;

        /* renamed from: r */
        public final AtomicInteger f21041r;

        /* renamed from: s */
        public Throwable f21042s;

        /* renamed from: t */
        public volatile boolean f21043t;

        /* renamed from: u */
        public final AtomicInteger f21044u;

        /* renamed from: J */
        public void m23216J() {
            if (this.f21039p.compareAndSet(false, true) && this.f21041r.decrementAndGet() == 0) {
                unsubscribe();
            }
        }

        /* renamed from: K */
        public void m23217K(K k9) {
            if (k9 == null) {
                k9 = (K) f21028v;
            }
            if (this.f21034k.remove(k9) == null || this.f21041r.decrementAndGet() != 0) {
                return;
            }
            unsubscribe();
        }

        /* renamed from: Q */
        public boolean m23218Q(boolean z9, boolean z10, AbstractC7140l<? super C7151d<K, V>> abstractC7140l, Queue<?> queue) {
            if (!z9) {
                return false;
            }
            Throwable th = this.f21042s;
            if (th != null) {
                m23220T(abstractC7140l, queue, th);
                return true;
            }
            if (!z10) {
                return false;
            }
            this.f21029f.onCompleted();
            return true;
        }

        /* renamed from: S */
        public void m23219S() {
            if (this.f21044u.getAndIncrement() != 0) {
                return;
            }
            Queue<C6924e<K, V>> queue = this.f21035l;
            AbstractC7140l<? super C7151d<K, V>> abstractC7140l = this.f21029f;
            int iAddAndGet = 1;
            while (!m23218Q(this.f21043t, queue.isEmpty(), abstractC7140l, queue)) {
                long j9 = this.f21040q.get();
                boolean z9 = j9 == Long.MAX_VALUE;
                long j10 = 0;
                while (j9 != 0) {
                    boolean z10 = this.f21043t;
                    C6924e<K, V> c6924ePoll = queue.poll();
                    boolean z11 = c6924ePoll == null;
                    if (m23218Q(z10, z11, abstractC7140l, queue)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    abstractC7140l.onNext(c6924ePoll);
                    j9--;
                    j10--;
                }
                if (j10 != 0) {
                    if (!z9) {
                        this.f21040q.addAndGet(j10);
                    }
                    this.f21038o.request(-j10);
                }
                iAddAndGet = this.f21044u.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* renamed from: U */
        public void m23221U(long j9) {
            if (j9 >= 0) {
                C6946a.m23293b(this.f21040q, j9);
                m23219S();
            } else {
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21043t) {
                return;
            }
            Iterator<C6924e<K, V>> it = this.f21034k.values().iterator();
            while (it.hasNext()) {
                it.next().m23223y7();
            }
            this.f21034k.clear();
            Queue<C6924e<K, V>> queue = this.f21037n;
            if (queue != null) {
                queue.clear();
            }
            this.f21043t = true;
            this.f21041r.decrementAndGet();
            m23219S();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21043t) {
                C5874c.m19755I(th);
                return;
            }
            this.f21042s = th;
            this.f21043t = true;
            this.f21041r.decrementAndGet();
            m23219S();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21043t) {
                return;
            }
            Queue<?> queue = this.f21035l;
            AbstractC7140l<? super C7151d<K, V>> abstractC7140l = this.f21029f;
            try {
                K kCall = this.f21030g.call(t9);
                Object obj = kCall != null ? kCall : f21028v;
                C6924e c6924eM23222x7 = this.f21034k.get(obj);
                if (c6924eM23222x7 == null) {
                    if (this.f21039p.get()) {
                        return;
                    }
                    c6924eM23222x7 = C6924e.m23222x7(kCall, this.f21032i, this, this.f21033j);
                    this.f21034k.put(obj, c6924eM23222x7);
                    this.f21041r.getAndIncrement();
                    queue.offer(c6924eM23222x7);
                    m23219S();
                }
                try {
                    c6924eM23222x7.onNext(this.f21031h.call(t9));
                    if (this.f21037n == null) {
                        return;
                    }
                    while (true) {
                        C6924e<K, V> c6924ePoll = this.f21037n.poll();
                        if (c6924ePoll == null) {
                            return;
                        } else {
                            c6924ePoll.m23223y7();
                        }
                    }
                } catch (Throwable th) {
                    unsubscribe();
                    m23220T(abstractC7140l, queue, th);
                }
            } catch (Throwable th2) {
                unsubscribe();
                m23220T(abstractC7140l, queue, th2);
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21038o.m23621c(interfaceC6888g);
        }

        public C6923d(AbstractC7140l<? super C7151d<K, V>> abstractC7140l, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, int i9, boolean z9, Map<K, C6924e<K, V>> map, Queue<C6924e<K, V>> queue) {
            this.f21029f = abstractC7140l;
            this.f21030g = interfaceC6876o;
            this.f21031h = interfaceC6876o2;
            this.f21032i = i9;
            this.f21033j = z9;
            C7075a c7075a = new C7075a();
            this.f21038o = c7075a;
            c7075a.request(i9);
            this.f21036m = new C6922c(this);
            this.f21039p = new AtomicBoolean();
            this.f21040q = new AtomicLong();
            this.f21041r = new AtomicInteger(1);
            this.f21044u = new AtomicInteger();
            this.f21034k = map;
            this.f21037n = queue;
        }

        /* renamed from: T */
        public void m23220T(AbstractC7140l<? super C7151d<K, V>> abstractC7140l, Queue<?> queue, Throwable th) {
            queue.clear();
            ArrayList arrayList = new ArrayList(this.f21034k.values());
            this.f21034k.clear();
            Queue<C6924e<K, V>> queue2 = this.f21037n;
            if (queue2 != null) {
                queue2.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C6924e) it.next()).onError(th);
            }
            abstractC7140l.onError(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$e */
    public static final class C6924e<K, T> extends C7151d<K, T> {

        /* renamed from: c */
        public final State<T, K> f21045c;

        /* renamed from: x7 */
        public static <T, K> C6924e<K, T> m23222x7(K k9, int i9, C6923d<?, K, T> c6923d, boolean z9) {
            return new C6924e<>(k9, new State(i9, c6923d, k9, z9));
        }

        public void onError(Throwable th) {
            this.f21045c.onError(th);
        }

        public void onNext(T t9) {
            this.f21045c.onNext(t9);
        }

        /* renamed from: y7 */
        public void m23223y7() {
            this.f21045c.onComplete();
        }

        public C6924e(K k9, State<T, K> state) {
            super(k9, state);
            this.f21045c = state;
        }
    }

    public OperatorGroupByEvicting(InterfaceC6876o<? super T, ? extends K> interfaceC6876o) {
        this(interfaceC6876o, UtilityFunctions.m23672c(), C7134j.f22337d, false, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorGroupByEvicting$b */
    public static class C6921b<K, V> implements InterfaceC6863b<C6924e<K, V>> {

        /* renamed from: a */
        public final Queue<C6924e<K, V>> f21026a;

        public C6921b(Queue<C6924e<K, V>> queue) {
            this.f21026a = queue;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23215f((C6924e) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23215f(C6924e<K, V> c6924e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f21026a.offer(c6924e);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public OperatorGroupByEvicting(InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2) {
        this(interfaceC6876o, interfaceC6876o2, C7134j.f22337d, false, null);
    }

    public OperatorGroupByEvicting(InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, int i9, boolean z9, InterfaceC6876o<InterfaceC6863b<Object>, Map<K, Object>> interfaceC6876o3) {
        this.f21019a = interfaceC6876o;
        this.f21020b = interfaceC6876o2;
        this.f21021c = i9;
        this.f21022d = z9;
        this.f21023e = interfaceC6876o3;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23214f = m23214f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23214f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23214f(AbstractC7140l<? super C7151d<K, V>> abstractC7140l) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> mapCall;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f21023e == null) {
            mapCall = new ConcurrentHashMap<>();
            concurrentLinkedQueue = null;
        } else {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            try {
                mapCall = this.f21023e.call(new C6921b(concurrentLinkedQueue));
            } catch (Throwable th) {
                C6847a.m22957f(th, abstractC7140l);
                AbstractC7140l<? super T> abstractC7140lM19602d = C5821h.m19602d();
                abstractC7140lM19602d.unsubscribe();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return abstractC7140lM19602d;
            }
        }
        C6923d c6923d = new C6923d(abstractC7140l, this.f21019a, this.f21020b, this.f21021c, this.f21022d, mapCall, concurrentLinkedQueue);
        abstractC7140l.m23799l(C7167e.m23964a(new C6920a(c6923d)));
        abstractC7140l.setProducer(c6923d.f21036m);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c6923d;
    }
}
