package p336rx.internal.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.producers.SingleProducer;
import p336rx.internal.schedulers.C7083b;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ScalarSynchronousObservable<T> extends C6842e<T> {

    /* renamed from: c */
    public static final boolean f22260c = Boolean.valueOf(System.getProperty("rx.just.strong-mode", C7227a.f22671k)).booleanValue();

    /* renamed from: b */
    public final T f22261b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ScalarAsyncProducer<T> extends AtomicBoolean implements InterfaceC6888g, InterfaceC6862a {
        private static final long serialVersionUID = -2466317989629281651L;
        final AbstractC7140l<? super T> actual;
        final InterfaceC6876o<InterfaceC6862a, InterfaceC7141m> onSchedule;
        final T value;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
            if (j9 == 0 || !compareAndSet(false, true)) {
                return;
            }
            this.actual.m23799l(this.onSchedule.call(this));
        }

        @Override // java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "ScalarAsyncProducer[" + this.value + ", " + get() + "]";
        }

        public ScalarAsyncProducer(AbstractC7140l<? super T> abstractC7140l, T t9, InterfaceC6876o<InterfaceC6862a, InterfaceC7141m> interfaceC6876o) {
            this.actual = abstractC7140l;
            this.value = t9;
            this.onSchedule = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7140l<? super T> abstractC7140l = this.actual;
            if (abstractC7140l.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            T t9 = this.value;
            try {
                abstractC7140l.onNext(t9);
                if (abstractC7140l.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    abstractC7140l.onCompleted();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th) {
                C6847a.m22958g(th, abstractC7140l, t9);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$a */
    public class C7112a implements InterfaceC6876o<InterfaceC6862a, InterfaceC7141m> {

        /* renamed from: a */
        public final /* synthetic */ C7083b f22262a;

        public C7112a(C7083b c7083b) {
            this.f22262a = c7083b;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ InterfaceC7141m call(InterfaceC6862a interfaceC6862a) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7141m interfaceC7141mM23665f = m23665f(interfaceC6862a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC7141mM23665f;
        }

        /* renamed from: f */
        public InterfaceC7141m m23665f(InterfaceC6862a interfaceC6862a) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7141m interfaceC7141mM23632d = this.f22262a.m23632d(interfaceC6862a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC7141mM23632d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$b */
    public class C7113b implements InterfaceC6876o<InterfaceC6862a, InterfaceC7141m> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h f22264a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.util.ScalarSynchronousObservable$b$a */
        public class a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6862a f22266a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC6889h.a f22267b;

            public a(InterfaceC6862a interfaceC6862a, AbstractC6889h.a aVar) {
                this.f22266a = interfaceC6862a;
                this.f22267b = aVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    this.f22266a.call();
                } finally {
                    this.f22267b.unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C7113b(AbstractC6889h abstractC6889h) {
            this.f22264a = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ InterfaceC7141m call(InterfaceC6862a interfaceC6862a) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7141m interfaceC7141mM23666f = m23666f(interfaceC6862a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC7141mM23666f;
        }

        /* renamed from: f */
        public InterfaceC7141m m23666f(InterfaceC6862a interfaceC6862a) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC6889h.a aVarMo19979a = this.f22264a.mo19979a();
            aVarMo19979a.schedule(new a(interfaceC6862a, aVarMo19979a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVarMo19979a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$c */
    public class C7114c<R> implements C6842e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f22269a;

        public C7114c(InterfaceC6876o interfaceC6876o) {
            this.f22269a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23667f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23667f(AbstractC7140l<? super R> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e c6842e = (C6842e) this.f22269a.call(ScalarSynchronousObservable.this.f22261b);
            if (c6842e instanceof ScalarSynchronousObservable) {
                abstractC7140l.setProducer(ScalarSynchronousObservable.m23661v7(abstractC7140l, ((ScalarSynchronousObservable) c6842e).f22261b));
            } else {
                c6842e.m22711H6(C5821h.m19604f(abstractC7140l));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$f */
    public static final class C7117f<T> implements InterfaceC6888g {

        /* renamed from: a */
        public final AbstractC7140l<? super T> f22274a;

        /* renamed from: b */
        public final T f22275b;

        /* renamed from: c */
        public boolean f22276c;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (this.f22276c) {
                return;
            }
            if (j9 < 0) {
                throw new IllegalStateException("n >= required but it was " + j9);
            }
            if (j9 == 0) {
                return;
            }
            this.f22276c = true;
            AbstractC7140l<? super T> abstractC7140l = this.f22274a;
            if (abstractC7140l.isUnsubscribed()) {
                return;
            }
            T t9 = this.f22275b;
            try {
                abstractC7140l.onNext(t9);
                if (abstractC7140l.isUnsubscribed()) {
                    return;
                }
                abstractC7140l.onCompleted();
            } catch (Throwable th) {
                C6847a.m22958g(th, abstractC7140l, t9);
            }
        }

        public C7117f(AbstractC7140l<? super T> abstractC7140l, T t9) {
            this.f22274a = abstractC7140l;
            this.f22275b = t9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$d */
    public static final class C7115d<T> implements C6842e.a<T> {

        /* renamed from: a */
        public final T f22271a;

        public C7115d(T t9) {
            this.f22271a = t9;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23668f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23668f(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC7140l.setProducer(ScalarSynchronousObservable.m23661v7(abstractC7140l, this.f22271a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$e */
    public static final class C7116e<T> implements C6842e.a<T> {

        /* renamed from: a */
        public final T f22272a;

        /* renamed from: b */
        public final InterfaceC6876o<InterfaceC6862a, InterfaceC7141m> f22273b;

        public C7116e(T t9, InterfaceC6876o<InterfaceC6862a, InterfaceC7141m> interfaceC6876o) {
            this.f22272a = t9;
            this.f22273b = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23669f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23669f(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC7140l.setProducer(new ScalarAsyncProducer(abstractC7140l, this.f22272a, this.f22273b));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ScalarSynchronousObservable(T t9) {
        super(C5874c.m19753G(new C7115d(t9)));
        this.f22261b = t9;
    }

    /* renamed from: u7 */
    public static <T> ScalarSynchronousObservable<T> m23660u7(T t9) {
        return new ScalarSynchronousObservable<>(t9);
    }

    /* renamed from: v7 */
    public static <T> InterfaceC6888g m23661v7(AbstractC7140l<? super T> abstractC7140l, T t9) {
        return f22260c ? new SingleProducer(abstractC7140l, t9) : new C7117f(abstractC7140l, t9);
    }

    /* renamed from: w7 */
    public T m23662w7() {
        return this.f22261b;
    }

    /* renamed from: x7 */
    public <R> C6842e<R> m23663x7(InterfaceC6876o<? super T, ? extends C6842e<? extends R>> interfaceC6876o) {
        return C6842e.m22556G6(new C7114c(interfaceC6876o));
    }

    /* renamed from: y7 */
    public C6842e<T> m23664y7(AbstractC6889h abstractC6889h) {
        return C6842e.m22556G6(new C7116e(this.f22261b, abstractC6889h instanceof C7083b ? new C7112a((C7083b) abstractC6889h) : new C7113b(abstractC6889h)));
    }
}
