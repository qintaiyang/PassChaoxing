package p933rx.internal.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.schedulers.C39866b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39918k<T> extends C39673i<T> {

    /* renamed from: b */
    public final T f145565b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$a */
    public class a implements C39673i.t<T> {

        /* renamed from: a */
        public final /* synthetic */ Object f145566a;

        public a(Object obj) {
            this.f145566a = obj;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162233f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162233f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC39922k.mo135905g((Object) this.f145566a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$b */
    public class b<R> implements C39673i.t<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f145567a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.util.k$b$a */
        public class a extends AbstractC39922k<R> {

            /* renamed from: b */
            public final /* synthetic */ AbstractC39922k f145569b;

            public a(AbstractC39922k abstractC39922k) {
                this.f145569b = abstractC39922k;
            }

            @Override // p933rx.AbstractC39922k
            /* renamed from: g */
            public void mo135905g(R r11) {
                this.f145569b.mo135905g(r11);
            }

            @Override // p933rx.AbstractC39922k
            public void onError(Throwable th2) {
                this.f145569b.onError(th2);
            }
        }

        public b(InterfaceC39659o interfaceC39659o) {
            this.f145567a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162234f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162234f(AbstractC39922k<? super R> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39673i c39673i = (C39673i) this.f145567a.call(C39918k.this.f145565b);
            if (c39673i instanceof C39918k) {
                abstractC39922k.mo135905g(((C39918k) c39673i).f145565b);
            } else {
                a aVar = new a(abstractC39922k);
                abstractC39922k.m162242f(aVar);
                c39673i.m161531j0(aVar);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$c */
    public static final class c<T> implements C39673i.t<T> {

        /* renamed from: a */
        public final C39866b f145571a;

        /* renamed from: b */
        public final T f145572b;

        public c(C39866b c39866b, T t11) {
            this.f145571a = c39866b;
            this.f145572b = t11;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162235f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162235f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC39922k.m162242f(this.f145571a.m162078d(new e(abstractC39922k, this.f145572b)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$d */
    public static final class d<T> implements C39673i.t<T> {

        /* renamed from: a */
        public final AbstractC39672h f145573a;

        /* renamed from: b */
        public final T f145574b;

        public d(AbstractC39672h abstractC39672h, T t11) {
            this.f145573a = abstractC39672h;
            this.f145574b = t11;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162236f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162236f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39672h.a aVarMo135074a = this.f145573a.mo135074a();
            abstractC39922k.m162242f(aVarMo135074a);
            aVarMo135074a.schedule(new e(abstractC39922k, this.f145574b));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$e */
    public static final class e<T> implements InterfaceC39645a {

        /* renamed from: a */
        public final AbstractC39922k<? super T> f145575a;

        /* renamed from: b */
        public final T f145576b;

        public e(AbstractC39922k<? super T> abstractC39922k, T t11) {
            this.f145575a = abstractC39922k;
            this.f145576b = t11;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f145575a.mo135905g(this.f145576b);
            } catch (Throwable th2) {
                this.f145575a.onError(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39918k(T t11) {
        super(new a(t11));
        this.f145565b = t11;
    }

    /* renamed from: P0 */
    public static <T> C39918k<T> m162229P0(T t11) {
        return new C39918k<>(t11);
    }

    /* renamed from: Q0 */
    public T m162230Q0() {
        return this.f145565b;
    }

    /* renamed from: R0 */
    public <R> C39673i<R> m162231R0(InterfaceC39659o<? super T, ? extends C39673i<? extends R>> interfaceC39659o) {
        return C39673i.m161506n(new b(interfaceC39659o));
    }

    /* renamed from: S0 */
    public C39673i<T> m162232S0(AbstractC39672h abstractC39672h) {
        return abstractC39672h instanceof C39866b ? C39673i.m161506n(new c((C39866b) abstractC39672h, this.f145565b)) : C39673i.m161506n(new d(abstractC39672h, this.f145565b));
    }
}
