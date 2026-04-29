package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import g90.C33322c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.Notification;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;
import p933rx.internal.producers.C39858a;
import p933rx.subjects.AbstractC39943d;
import p933rx.subjects.C39941b;
import p933rx.subjects.C39942c;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39750e0<T> implements C39625e.a<T> {

    /* renamed from: f */
    public static final InterfaceC39659o<C39625e<? extends Notification<?>>, C39625e<?>> f144535f = new a();

    /* renamed from: a */
    public final C39625e<T> f144536a;

    /* renamed from: b */
    public final InterfaceC39659o<? super C39625e<? extends Notification<?>>, ? extends C39625e<?>> f144537b;

    /* renamed from: c */
    public final boolean f144538c;

    /* renamed from: d */
    public final boolean f144539d;

    /* renamed from: e */
    public final AbstractC39672h f144540e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$b */
    public class b implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39923l f144542a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC39943d f144543b;

        /* renamed from: c */
        public final /* synthetic */ C39858a f144544c;

        /* renamed from: d */
        public final /* synthetic */ AtomicLong f144545d;

        /* renamed from: e */
        public final /* synthetic */ C39949d f144546e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.e0$b$a */
        public class a extends AbstractC39923l<T> {

            /* renamed from: f */
            public boolean f144548f;

            public a() {
            }

            /* renamed from: J */
            public final void m161799J() {
                long j11;
                do {
                    j11 = b.this.f144545d.get();
                    if (j11 == Long.MAX_VALUE) {
                        return;
                    }
                } while (!b.this.f144545d.compareAndSet(j11, j11 - 1));
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                if (this.f144548f) {
                    return;
                }
                this.f144548f = true;
                unsubscribe();
                b.this.f144543b.onNext(Notification.m160856b());
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                if (this.f144548f) {
                    return;
                }
                this.f144548f = true;
                unsubscribe();
                b.this.f144543b.onNext(Notification.m160858d(th2));
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(T t11) {
                if (this.f144548f) {
                    return;
                }
                b.this.f144542a.onNext(t11);
                m161799J();
                b.this.f144544c.m162066b(1L);
            }

            @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
            public void setProducer(InterfaceC39671g interfaceC39671g) {
                b.this.f144544c.m162067c(interfaceC39671g);
            }
        }

        public b(AbstractC39923l abstractC39923l, AbstractC39943d abstractC39943d, C39858a c39858a, AtomicLong atomicLong, C39949d c39949d) {
            this.f144542a = abstractC39923l;
            this.f144543b = abstractC39943d;
            this.f144544c = c39858a;
            this.f144545d = atomicLong;
            this.f144546e = c39949d;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f144542a.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            a aVar = new a();
            this.f144546e.m162409b(aVar);
            C39750e0.this.f144536a.m161157H6(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$c */
    public class c implements C39625e.b<Notification<?>, Notification<?>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.e0$c$a */
        public class a extends AbstractC39923l<Notification<?>> {

            /* renamed from: f */
            public final /* synthetic */ AbstractC39923l f144551f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
                super(abstractC39923l);
                this.f144551f = abstractC39923l2;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                this.f144551f.onCompleted();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                this.f144551f.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            /* renamed from: J, reason: merged with bridge method [inline-methods] */
            public void onNext(Notification<?> notification) {
                if (notification.m160866k() && C39750e0.this.f144538c) {
                    this.f144551f.onCompleted();
                } else if (notification.m160867l() && C39750e0.this.f144539d) {
                    this.f144551f.onError(notification.m160862g());
                } else {
                    this.f144551f.onNext(notification);
                }
            }

            @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
            public void setProducer(InterfaceC39671g interfaceC39671g) {
                interfaceC39671g.request(Long.MAX_VALUE);
            }
        }

        public c() {
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39923l<? super Notification<?>> abstractC39923lM161800f = m161800f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39923lM161800f;
        }

        /* renamed from: f */
        public AbstractC39923l<? super Notification<?>> m161800f(AbstractC39923l<? super Notification<?>> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            a aVar = new a(abstractC39923l, abstractC39923l);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$d */
    public class d implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ C39625e f144553a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC39923l f144554b;

        /* renamed from: c */
        public final /* synthetic */ AtomicLong f144555c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC39672h.a f144556d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC39645a f144557e;

        /* renamed from: f */
        public final /* synthetic */ AtomicBoolean f144558f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.e0$d$a */
        public class a extends AbstractC39923l<Object> {
            public a(AbstractC39923l abstractC39923l) {
                super(abstractC39923l);
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                d.this.f144554b.onCompleted();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                d.this.f144554b.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(Object obj) {
                if (d.this.f144554b.isUnsubscribed()) {
                    return;
                }
                if (d.this.f144555c.get() <= 0) {
                    d.this.f144558f.compareAndSet(false, true);
                } else {
                    d dVar = d.this;
                    dVar.f144556d.schedule(dVar.f144557e);
                }
            }

            @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
            public void setProducer(InterfaceC39671g interfaceC39671g) {
                interfaceC39671g.request(Long.MAX_VALUE);
            }
        }

        public d(C39625e c39625e, AbstractC39923l abstractC39923l, AtomicLong atomicLong, AbstractC39672h.a aVar, InterfaceC39645a interfaceC39645a, AtomicBoolean atomicBoolean) {
            this.f144553a = c39625e;
            this.f144554b = abstractC39923l;
            this.f144555c = atomicLong;
            this.f144556d = aVar;
            this.f144557e = interfaceC39645a;
            this.f144558f = atomicBoolean;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144553a.m161157H6(new a(this.f144554b));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e0$e */
    public class e implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ AtomicLong f144561a;

        /* renamed from: b */
        public final /* synthetic */ C39858a f144562b;

        /* renamed from: c */
        public final /* synthetic */ AtomicBoolean f144563c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC39672h.a f144564d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC39645a f144565e;

        public e(AtomicLong atomicLong, C39858a c39858a, AtomicBoolean atomicBoolean, AbstractC39672h.a aVar, InterfaceC39645a interfaceC39645a) {
            this.f144561a = atomicLong;
            this.f144562b = c39858a;
            this.f144563c = atomicBoolean;
            this.f144564d = aVar;
            this.f144565e = interfaceC39645a;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 > 0) {
                C39729a.m161739b(this.f144561a, j11);
                this.f144562b.request(j11);
                if (this.f144563c.compareAndSet(true, false)) {
                    this.f144564d.schedule(this.f144565e);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$a */
    public static class a implements InterfaceC39659o<C39625e<? extends Notification<?>>, C39625e<?>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.e0$a$a, reason: collision with other inner class name */
        public class C42295a implements InterfaceC39659o<Notification<?>, Notification<?>> {
            public C42295a() {
            }

            @Override // p933rx.functions.InterfaceC39659o
            public /* bridge */ /* synthetic */ Notification<?> call(Notification<?> notification) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Notification<?> notificationM161798f = m161798f(notification);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notificationM161798f;
            }

            /* renamed from: f */
            public Notification<?> m161798f(Notification<?> notification) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Notification<?> notificationM160859e = Notification.m160859e(null);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notificationM160859e;
            }
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ C39625e<?> call(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?> c39625eM161797f = m161797f(c39625e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161797f;
        }

        /* renamed from: f */
        public C39625e<?> m161797f(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e c39625eM161267a3 = c39625e.m161267a3(new C42295a());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161267a3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$f */
    public static final class f implements InterfaceC39659o<C39625e<? extends Notification<?>>, C39625e<?>> {

        /* renamed from: a */
        public final long f144567a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.e0$f$a */
        public class a implements InterfaceC39659o<Notification<?>, Notification<?>> {

            /* renamed from: a */
            public int f144568a;

            public a() {
            }

            @Override // p933rx.functions.InterfaceC39659o
            public /* bridge */ /* synthetic */ Notification<?> call(Notification<?> notification) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Notification<?> notificationM161803f = m161803f(notification);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notificationM161803f;
            }

            /* renamed from: f */
            public Notification<?> m161803f(Notification<?> notification) {
                NBSRunnableInstrumentation.preRunMethod(this);
                long j11 = f.this.f144567a;
                if (j11 == 0) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return notification;
                }
                int i11 = this.f144568a + 1;
                this.f144568a = i11;
                if (i11 <= j11) {
                    Notification<?> notificationM160859e = Notification.m160859e(Integer.valueOf(i11));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return notificationM160859e;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notification;
            }
        }

        public f(long j11) {
            this.f144567a = j11;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ C39625e<?> call(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?> c39625eM161802f = m161802f(c39625e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161802f;
        }

        /* renamed from: f */
        public C39625e<?> m161802f(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?> c39625eM161386y1 = c39625e.m161267a3(new a()).m161386y1();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161386y1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.e0$g */
    public static final class g implements InterfaceC39659o<C39625e<? extends Notification<?>>, C39625e<? extends Notification<?>>> {

        /* renamed from: a */
        public final InterfaceC39660p<Integer, Throwable, Boolean> f144570a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.e0$g$a */
        public class a implements InterfaceC39660p<Notification<Integer>, Notification<?>, Notification<Integer>> {
            public a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: f */
            public Notification<Integer> m161805f(Notification<Integer> notification, Notification<?> notification2) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Integer numM160863h = notification.m160863h();
                int iIntValue = numM160863h.intValue();
                if (g.this.f144570a.mo134209j(numM160863h, notification2.m160862g()).booleanValue()) {
                    Notification<Integer> notificationM160859e = Notification.m160859e(Integer.valueOf(iIntValue + 1));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return notificationM160859e;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notification2;
            }

            @Override // p933rx.functions.InterfaceC39660p
            /* renamed from: j */
            public /* bridge */ /* synthetic */ Notification<Integer> mo134209j(Notification<Integer> notification, Notification<?> notification2) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Notification<Integer> notificationM161805f = m161805f(notification, notification2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return notificationM161805f;
            }
        }

        public g(InterfaceC39660p<Integer, Throwable, Boolean> interfaceC39660p) {
            this.f144570a = interfaceC39660p;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ C39625e<? extends Notification<?>> call(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<? extends Notification<?>> c39625eM161804f = m161804f(c39625e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161804f;
        }

        /* renamed from: f */
        public C39625e<? extends Notification<?>> m161804f(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e c39625eM161161I4 = c39625e.m161161I4(Notification.m160859e(0), new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161161I4;
        }
    }

    /* renamed from: g */
    public static <T> C39625e<T> m161785g(C39625e<T> c39625e, InterfaceC39659o<? super C39625e<? extends Notification<?>>, ? extends C39625e<?>> interfaceC39659o, AbstractC39672h abstractC39672h) {
        return C39625e.m161002G6(new C39750e0(c39625e, interfaceC39659o, false, false, abstractC39672h));
    }

    /* renamed from: m */
    public static <T> C39625e<T> m161788m(C39625e<T> c39625e, long j11, AbstractC39672h abstractC39672h) {
        if (j11 == 0) {
            return C39625e.m161024Q1();
        }
        if (j11 >= 0) {
            return m161791p(c39625e, new f(j11 - 1), abstractC39672h);
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    /* renamed from: n */
    public static <T> C39625e<T> m161789n(C39625e<T> c39625e, AbstractC39672h abstractC39672h) {
        return m161791p(c39625e, f144535f, abstractC39672h);
    }

    /* renamed from: o */
    public static <T> C39625e<T> m161790o(C39625e<T> c39625e, InterfaceC39659o<? super C39625e<? extends Notification<?>>, ? extends C39625e<?>> interfaceC39659o) {
        return C39625e.m161002G6(new C39750e0(c39625e, interfaceC39659o, false, true, C33322c.m135085m()));
    }

    /* renamed from: p */
    public static <T> C39625e<T> m161791p(C39625e<T> c39625e, InterfaceC39659o<? super C39625e<? extends Notification<?>>, ? extends C39625e<?>> interfaceC39659o, AbstractC39672h abstractC39672h) {
        return C39625e.m161002G6(new C39750e0(c39625e, interfaceC39659o, false, true, abstractC39672h));
    }

    /* renamed from: q */
    public static <T> C39625e<T> m161792q(C39625e<T> c39625e) {
        return m161794s(c39625e, f144535f);
    }

    /* renamed from: r */
    public static <T> C39625e<T> m161793r(C39625e<T> c39625e, long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? c39625e : m161794s(c39625e, new f(j11));
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    /* renamed from: s */
    public static <T> C39625e<T> m161794s(C39625e<T> c39625e, InterfaceC39659o<? super C39625e<? extends Notification<?>>, ? extends C39625e<?>> interfaceC39659o) {
        return C39625e.m161002G6(new C39750e0(c39625e, interfaceC39659o, true, false, C33322c.m135085m()));
    }

    /* renamed from: t */
    public static <T> C39625e<T> m161795t(C39625e<T> c39625e, InterfaceC39659o<? super C39625e<? extends Notification<?>>, ? extends C39625e<?>> interfaceC39659o, AbstractC39672h abstractC39672h) {
        return C39625e.m161002G6(new C39750e0(c39625e, interfaceC39659o, true, false, abstractC39672h));
    }

    public C39750e0(C39625e<T> c39625e, InterfaceC39659o<? super C39625e<? extends Notification<?>>, ? extends C39625e<?>> interfaceC39659o, boolean z11, boolean z12, AbstractC39672h abstractC39672h) {
        this.f144536a = c39625e;
        this.f144537b = interfaceC39659o;
        this.f144538c = z11;
        this.f144539d = z12;
        this.f144540e = abstractC39672h;
    }

    /* renamed from: k */
    public static <T> C39625e<T> m161786k(C39625e<T> c39625e) {
        return m161789n(c39625e, C33322c.m135085m());
    }

    /* renamed from: l */
    public static <T> C39625e<T> m161787l(C39625e<T> c39625e, long j11) {
        return m161788m(c39625e, j11, C33322c.m135085m());
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161796f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161796f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        AtomicLong atomicLong = new AtomicLong();
        AbstractC39672h.a aVarMo135074a = this.f144540e.mo135074a();
        abstractC39923l.m162245l(aVarMo135074a);
        C39949d c39949d = new C39949d();
        abstractC39923l.m162245l(c39949d);
        C39942c<T, T> c39942cM162383v7 = C39941b.m162370w7().m162383v7();
        c39942cM162383v7.m161348p5(C32792h.m133289d());
        C39858a c39858a = new C39858a();
        b bVar = new b(abstractC39923l, c39942cM162383v7, c39858a, atomicLong, c39949d);
        aVarMo135074a.schedule(new d(this.f144537b.call(c39942cM162383v7.m161251Y2(new c())), abstractC39923l, atomicLong, aVarMo135074a, bVar, atomicBoolean));
        abstractC39923l.setProducer(new e(atomicLong, c39858a, atomicBoolean, aVarMo135074a, bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
