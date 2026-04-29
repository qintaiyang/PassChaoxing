package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.producers.C7075a;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7048u1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super Throwable, ? extends C6842e<? extends T>> f21880a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.u1$a */
    public static class a implements InterfaceC6876o<Throwable, C6842e<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f21881a;

        public a(InterfaceC6876o interfaceC6876o) {
            this.f21881a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<? extends T> c6842eM23537f = m23537f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23537f;
        }

        /* renamed from: f */
        public C6842e<? extends T> m23537f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<? extends T> c6842eM22563K2 = C6842e.m22563K2(this.f21881a.call(th));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM22563K2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.u1$b */
    public static class b implements InterfaceC6876o<Throwable, C6842e<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ C6842e f21882a;

        public b(C6842e c6842e) {
            this.f21882a = c6842e;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<? extends T> c6842eM23538f = m23538f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23538f;
        }

        /* renamed from: f */
        public C6842e<? extends T> m23538f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<? extends T> c6842e = this.f21882a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.u1$c */
    public static class c implements InterfaceC6876o<Throwable, C6842e<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ C6842e f21883a;

        public c(C6842e c6842e) {
            this.f21883a = c6842e;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<? extends T> c6842eM23539f = m23539f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23539f;
        }

        /* renamed from: f */
        public C6842e<? extends T> m23539f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (th instanceof Exception) {
                C6842e<? extends T> c6842e = this.f21883a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c6842e;
            }
            C6842e<? extends T> c6842eM22581R1 = C6842e.m22581R1(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM22581R1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u1$d */
    public class d extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f21884f;

        /* renamed from: g */
        public long f21885g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f21886h;

        /* renamed from: i */
        public final /* synthetic */ C7075a f21887i;

        /* renamed from: j */
        public final /* synthetic */ C7166d f21888j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.u1$d$a */
        public class a extends AbstractC7140l<T> {
            public a() {
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                d.this.f21886h.onCompleted();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                d.this.f21886h.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(T t9) {
                d.this.f21886h.onNext(t9);
            }

            @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
            public void setProducer(InterfaceC6888g interfaceC6888g) {
                d.this.f21887i.m23621c(interfaceC6888g);
            }
        }

        public d(AbstractC7140l abstractC7140l, C7075a c7075a, C7166d c7166d) {
            this.f21886h = abstractC7140l;
            this.f21887i = c7075a;
            this.f21888j = c7166d;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21884f) {
                return;
            }
            this.f21884f = true;
            this.f21886h.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21884f) {
                C6847a.m22956e(th);
                C5874c.m19755I(th);
                return;
            }
            this.f21884f = true;
            try {
                unsubscribe();
                a aVar = new a();
                this.f21888j.m23963b(aVar);
                long j9 = this.f21885g;
                if (j9 != 0) {
                    this.f21887i.m23620b(j9);
                }
                C7048u1.this.f21880a.call(th).m22711H6(aVar);
            } catch (Throwable th2) {
                C6847a.m22957f(th2, this.f21886h);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21884f) {
                return;
            }
            this.f21885g++;
            this.f21886h.onNext(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21887i.m23621c(interfaceC6888g);
        }
    }

    /* renamed from: g */
    public static <T> C7048u1<T> m23533g(C6842e<? extends T> c6842e) {
        return new C7048u1<>(new c(c6842e));
    }

    /* renamed from: k */
    public static <T> C7048u1<T> m23534k(C6842e<? extends T> c6842e) {
        return new C7048u1<>(new b(c6842e));
    }

    /* renamed from: l */
    public static <T> C7048u1<T> m23535l(InterfaceC6876o<? super Throwable, ? extends T> interfaceC6876o) {
        return new C7048u1<>(new a(interfaceC6876o));
    }

    public C7048u1(InterfaceC6876o<? super Throwable, ? extends C6842e<? extends T>> interfaceC6876o) {
        this.f21880a = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23536f = m23536f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23536f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23536f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7075a c7075a = new C7075a();
        C7166d c7166d = new C7166d();
        d dVar = new d(abstractC7140l, c7075a, c7166d);
        c7166d.m23963b(dVar);
        abstractC7140l.m23799l(c7166d);
        abstractC7140l.setProducer(c7075a);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return dVar;
    }
}
