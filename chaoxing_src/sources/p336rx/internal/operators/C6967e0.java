package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import g90.C5930c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.Notification;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;
import p336rx.internal.producers.C7075a;
import p336rx.subjects.AbstractC7160d;
import p336rx.subjects.C7158b;
import p336rx.subjects.C7159c;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6967e0<T> implements C6842e.a<T> {

    /* renamed from: f */
    public static final InterfaceC6876o<C6842e<? extends Notification<?>>, C6842e<?>> f21311f = new a();

    /* renamed from: a */
    public final C6842e<T> f21312a;

    /* renamed from: b */
    public final InterfaceC6876o<? super C6842e<? extends Notification<?>>, ? extends C6842e<?>> f21313b;

    /* renamed from: c */
    public final boolean f21314c;

    /* renamed from: d */
    public final boolean f21315d;

    /* renamed from: e */
    public final AbstractC6889h f21316e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$b */
    public class b implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7140l f21318a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7160d f21319b;

        /* renamed from: c */
        public final /* synthetic */ C7075a f21320c;

        /* renamed from: d */
        public final /* synthetic */ AtomicLong f21321d;

        /* renamed from: e */
        public final /* synthetic */ C7166d f21322e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.e0$b$a */
        public class a extends AbstractC7140l<T> {

            /* renamed from: f */
            public boolean f21324f;

            public a() {
            }

            /* renamed from: J */
            public final void m23353J() {
                long j9;
                do {
                    j9 = b.this.f21321d.get();
                    if (j9 == Long.MAX_VALUE) {
                        return;
                    }
                } while (!b.this.f21321d.compareAndSet(j9, j9 - 1));
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                if (this.f21324f) {
                    return;
                }
                this.f21324f = true;
                unsubscribe();
                b.this.f21319b.onNext(Notification.m22410b());
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                if (this.f21324f) {
                    return;
                }
                this.f21324f = true;
                unsubscribe();
                b.this.f21319b.onNext(Notification.m22412d(th));
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(T t9) {
                if (this.f21324f) {
                    return;
                }
                b.this.f21318a.onNext(t9);
                m23353J();
                b.this.f21320c.m23620b(1L);
            }

            @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
            public void setProducer(InterfaceC6888g interfaceC6888g) {
                b.this.f21320c.m23621c(interfaceC6888g);
            }
        }

        public b(AbstractC7140l abstractC7140l, AbstractC7160d abstractC7160d, C7075a c7075a, AtomicLong atomicLong, C7166d c7166d) {
            this.f21318a = abstractC7140l;
            this.f21319b = abstractC7160d;
            this.f21320c = c7075a;
            this.f21321d = atomicLong;
            this.f21322e = c7166d;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f21318a.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            a aVar = new a();
            this.f21322e.m23963b(aVar);
            C6967e0.this.f21312a.m22711H6(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$c */
    public class c implements C6842e.b<Notification<?>, Notification<?>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.e0$c$a */
        public class a extends AbstractC7140l<Notification<?>> {

            /* renamed from: f */
            public final /* synthetic */ AbstractC7140l f21327f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
                super(abstractC7140l);
                this.f21327f = abstractC7140l2;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                this.f21327f.onCompleted();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                this.f21327f.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            /* renamed from: J, reason: merged with bridge method [inline-methods] */
            public void onNext(Notification<?> notification) {
                if (notification.m22420k() && C6967e0.this.f21314c) {
                    this.f21327f.onCompleted();
                } else if (notification.m22421l() && C6967e0.this.f21315d) {
                    this.f21327f.onError(notification.m22416g());
                } else {
                    this.f21327f.onNext(notification);
                }
            }

            @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
            public void setProducer(InterfaceC6888g interfaceC6888g) {
                interfaceC6888g.request(Long.MAX_VALUE);
            }
        }

        public c() {
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7140l<? super Notification<?>> abstractC7140lM23354f = m23354f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7140lM23354f;
        }

        /* renamed from: f */
        public AbstractC7140l<? super Notification<?>> m23354f(AbstractC7140l<? super Notification<?>> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            a aVar = new a(abstractC7140l, abstractC7140l);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$d */
    public class d implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ C6842e f21329a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7140l f21330b;

        /* renamed from: c */
        public final /* synthetic */ AtomicLong f21331c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC6889h.a f21332d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC6862a f21333e;

        /* renamed from: f */
        public final /* synthetic */ AtomicBoolean f21334f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.e0$d$a */
        public class a extends AbstractC7140l<Object> {
            public a(AbstractC7140l abstractC7140l) {
                super(abstractC7140l);
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                d.this.f21330b.onCompleted();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                d.this.f21330b.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(Object obj) {
                if (d.this.f21330b.isUnsubscribed()) {
                    return;
                }
                if (d.this.f21331c.get() <= 0) {
                    d.this.f21334f.compareAndSet(false, true);
                } else {
                    d dVar = d.this;
                    dVar.f21332d.schedule(dVar.f21333e);
                }
            }

            @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
            public void setProducer(InterfaceC6888g interfaceC6888g) {
                interfaceC6888g.request(Long.MAX_VALUE);
            }
        }

        public d(C6842e c6842e, AbstractC7140l abstractC7140l, AtomicLong atomicLong, AbstractC6889h.a aVar, InterfaceC6862a interfaceC6862a, AtomicBoolean atomicBoolean) {
            this.f21329a = c6842e;
            this.f21330b = abstractC7140l;
            this.f21331c = atomicLong;
            this.f21332d = aVar;
            this.f21333e = interfaceC6862a;
            this.f21334f = atomicBoolean;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f21329a.m22711H6(new a(this.f21330b));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e0$e */
    public class e implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ AtomicLong f21337a;

        /* renamed from: b */
        public final /* synthetic */ C7075a f21338b;

        /* renamed from: c */
        public final /* synthetic */ AtomicBoolean f21339c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC6889h.a f21340d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC6862a f21341e;

        public e(AtomicLong atomicLong, C7075a c7075a, AtomicBoolean atomicBoolean, AbstractC6889h.a aVar, InterfaceC6862a interfaceC6862a) {
            this.f21337a = atomicLong;
            this.f21338b = c7075a;
            this.f21339c = atomicBoolean;
            this.f21340d = aVar;
            this.f21341e = interfaceC6862a;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 > 0) {
                C6946a.m23293b(this.f21337a, j9);
                this.f21338b.request(j9);
                if (this.f21339c.compareAndSet(true, false)) {
                    this.f21340d.schedule(this.f21341e);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$a */
    public static class a implements InterfaceC6876o<C6842e<? extends Notification<?>>, C6842e<?>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.e0$a$a, reason: collision with other inner class name */
        public class C8007a implements InterfaceC6876o<Notification<?>, Notification<?>> {
            public C8007a() {
            }

            @Override // p336rx.functions.InterfaceC6876o
            public /* bridge */ /* synthetic */ Notification<?> call(Notification<?> notification) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Notification<?> notificationM23352f = m23352f(notification);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notificationM23352f;
            }

            /* renamed from: f */
            public Notification<?> m23352f(Notification<?> notification) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Notification<?> notificationM22413e = Notification.m22413e(null);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notificationM22413e;
            }
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ C6842e<?> call(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?> c6842eM23351f = m23351f(c6842e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23351f;
        }

        /* renamed from: f */
        public C6842e<?> m23351f(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e c6842eM22821a3 = c6842e.m22821a3(new C8007a());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM22821a3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$f */
    public static final class f implements InterfaceC6876o<C6842e<? extends Notification<?>>, C6842e<?>> {

        /* renamed from: a */
        public final long f21343a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.e0$f$a */
        public class a implements InterfaceC6876o<Notification<?>, Notification<?>> {

            /* renamed from: a */
            public int f21344a;

            public a() {
            }

            @Override // p336rx.functions.InterfaceC6876o
            public /* bridge */ /* synthetic */ Notification<?> call(Notification<?> notification) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Notification<?> notificationM23357f = m23357f(notification);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notificationM23357f;
            }

            /* renamed from: f */
            public Notification<?> m23357f(Notification<?> notification) {
                NBSRunnableInstrumentation.preRunMethod(this);
                long j9 = f.this.f21343a;
                if (j9 == 0) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return notification;
                }
                int i9 = this.f21344a + 1;
                this.f21344a = i9;
                if (i9 <= j9) {
                    Notification<?> notificationM22413e = Notification.m22413e(Integer.valueOf(i9));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return notificationM22413e;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notification;
            }
        }

        public f(long j9) {
            this.f21343a = j9;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ C6842e<?> call(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?> c6842eM23356f = m23356f(c6842e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23356f;
        }

        /* renamed from: f */
        public C6842e<?> m23356f(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?> c6842eM22940y1 = c6842e.m22821a3(new a()).m22940y1();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM22940y1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$g */
    public static final class g implements InterfaceC6876o<C6842e<? extends Notification<?>>, C6842e<? extends Notification<?>>> {

        /* renamed from: a */
        public final InterfaceC6877p<Integer, Throwable, Boolean> f21346a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.e0$g$a */
        public class a implements InterfaceC6877p<Notification<Integer>, Notification<?>, Notification<Integer>> {
            public a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: f */
            public Notification<Integer> m23359f(Notification<Integer> notification, Notification<?> notification2) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Integer numM22417h = notification.m22417h();
                int iIntValue = numM22417h.intValue();
                if (g.this.f21346a.mo19828j(numM22417h, notification2.m22416g()).booleanValue()) {
                    Notification<Integer> notificationM22413e = Notification.m22413e(Integer.valueOf(iIntValue + 1));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return notificationM22413e;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notification2;
            }

            @Override // p336rx.functions.InterfaceC6877p
            /* renamed from: j */
            public /* bridge */ /* synthetic */ Notification<Integer> mo19828j(Notification<Integer> notification, Notification<?> notification2) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Notification<Integer> notificationM23359f = m23359f(notification, notification2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notificationM23359f;
            }
        }

        public g(InterfaceC6877p<Integer, Throwable, Boolean> interfaceC6877p) {
            this.f21346a = interfaceC6877p;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ C6842e<? extends Notification<?>> call(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<? extends Notification<?>> c6842eM23358f = m23358f(c6842e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23358f;
        }

        /* renamed from: f */
        public C6842e<? extends Notification<?>> m23358f(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e c6842eM22715I4 = c6842e.m22715I4(Notification.m22413e(0), new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM22715I4;
        }
    }

    /* renamed from: g */
    public static <T> C6842e<T> m23339g(C6842e<T> c6842e, InterfaceC6876o<? super C6842e<? extends Notification<?>>, ? extends C6842e<?>> interfaceC6876o, AbstractC6889h abstractC6889h) {
        return C6842e.m22556G6(new C6967e0(c6842e, interfaceC6876o, false, false, abstractC6889h));
    }

    /* renamed from: m */
    public static <T> C6842e<T> m23342m(C6842e<T> c6842e, long j9, AbstractC6889h abstractC6889h) {
        if (j9 == 0) {
            return C6842e.m22578Q1();
        }
        if (j9 >= 0) {
            return m23345p(c6842e, new f(j9 - 1), abstractC6889h);
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    /* renamed from: n */
    public static <T> C6842e<T> m23343n(C6842e<T> c6842e, AbstractC6889h abstractC6889h) {
        return m23345p(c6842e, f21311f, abstractC6889h);
    }

    /* renamed from: o */
    public static <T> C6842e<T> m23344o(C6842e<T> c6842e, InterfaceC6876o<? super C6842e<? extends Notification<?>>, ? extends C6842e<?>> interfaceC6876o) {
        return C6842e.m22556G6(new C6967e0(c6842e, interfaceC6876o, false, true, C5930c.m19990m()));
    }

    /* renamed from: p */
    public static <T> C6842e<T> m23345p(C6842e<T> c6842e, InterfaceC6876o<? super C6842e<? extends Notification<?>>, ? extends C6842e<?>> interfaceC6876o, AbstractC6889h abstractC6889h) {
        return C6842e.m22556G6(new C6967e0(c6842e, interfaceC6876o, false, true, abstractC6889h));
    }

    /* renamed from: q */
    public static <T> C6842e<T> m23346q(C6842e<T> c6842e) {
        return m23348s(c6842e, f21311f);
    }

    /* renamed from: r */
    public static <T> C6842e<T> m23347r(C6842e<T> c6842e, long j9) {
        if (j9 >= 0) {
            return j9 == 0 ? c6842e : m23348s(c6842e, new f(j9));
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    /* renamed from: s */
    public static <T> C6842e<T> m23348s(C6842e<T> c6842e, InterfaceC6876o<? super C6842e<? extends Notification<?>>, ? extends C6842e<?>> interfaceC6876o) {
        return C6842e.m22556G6(new C6967e0(c6842e, interfaceC6876o, true, false, C5930c.m19990m()));
    }

    /* renamed from: t */
    public static <T> C6842e<T> m23349t(C6842e<T> c6842e, InterfaceC6876o<? super C6842e<? extends Notification<?>>, ? extends C6842e<?>> interfaceC6876o, AbstractC6889h abstractC6889h) {
        return C6842e.m22556G6(new C6967e0(c6842e, interfaceC6876o, true, false, abstractC6889h));
    }

    public C6967e0(C6842e<T> c6842e, InterfaceC6876o<? super C6842e<? extends Notification<?>>, ? extends C6842e<?>> interfaceC6876o, boolean z9, boolean z10, AbstractC6889h abstractC6889h) {
        this.f21312a = c6842e;
        this.f21313b = interfaceC6876o;
        this.f21314c = z9;
        this.f21315d = z10;
        this.f21316e = abstractC6889h;
    }

    /* renamed from: k */
    public static <T> C6842e<T> m23340k(C6842e<T> c6842e) {
        return m23343n(c6842e, C5930c.m19990m());
    }

    /* renamed from: l */
    public static <T> C6842e<T> m23341l(C6842e<T> c6842e, long j9) {
        return m23342m(c6842e, j9, C5930c.m19990m());
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23350f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23350f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        AtomicLong atomicLong = new AtomicLong();
        AbstractC6889h.a aVarMo19979a = this.f21316e.mo19979a();
        abstractC7140l.m23799l(aVarMo19979a);
        C7166d c7166d = new C7166d();
        abstractC7140l.m23799l(c7166d);
        C7159c<T, T> c7159cM23937v7 = C7158b.m23924w7().m23937v7();
        c7159cM23937v7.m22902p5(C5821h.m19602d());
        C7075a c7075a = new C7075a();
        b bVar = new b(abstractC7140l, c7159cM23937v7, c7075a, atomicLong, c7166d);
        aVarMo19979a.schedule(new d(this.f21313b.call(c7159cM23937v7.m22805Y2(new c())), abstractC7140l, atomicLong, aVarMo19979a, bVar, atomicBoolean));
        abstractC7140l.setProducer(new e(atomicLong, c7075a, atomicBoolean, aVarMo19979a, bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
