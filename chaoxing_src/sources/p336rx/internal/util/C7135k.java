package p336rx.internal.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.schedulers.C7083b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7135k<T> extends C6890i<T> {

    /* renamed from: b */
    public final T f22341b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$a */
    public class a implements C6890i.t<T> {

        /* renamed from: a */
        public final /* synthetic */ Object f22342a;

        public a(Object obj) {
            this.f22342a = obj;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23787f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23787f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC7139k.mo20180g((Object) this.f22342a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$b */
    public class b<R> implements C6890i.t<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f22343a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.util.k$b$a */
        public class a extends AbstractC7139k<R> {

            /* renamed from: b */
            public final /* synthetic */ AbstractC7139k f22345b;

            public a(AbstractC7139k abstractC7139k) {
                this.f22345b = abstractC7139k;
            }

            @Override // p336rx.AbstractC7139k
            /* renamed from: g */
            public void mo20180g(R r9) {
                this.f22345b.mo20180g(r9);
            }

            @Override // p336rx.AbstractC7139k
            public void onError(Throwable th) {
                this.f22345b.onError(th);
            }
        }

        public b(InterfaceC6876o interfaceC6876o) {
            this.f22343a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23788f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23788f(AbstractC7139k<? super R> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6890i c6890i = (C6890i) this.f22343a.call(C7135k.this.f22341b);
            if (c6890i instanceof C7135k) {
                abstractC7139k.mo20180g(((C7135k) c6890i).f22341b);
            } else {
                a aVar = new a(abstractC7139k);
                abstractC7139k.m23796f(aVar);
                c6890i.m23085j0(aVar);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$c */
    public static final class c<T> implements C6890i.t<T> {

        /* renamed from: a */
        public final C7083b f22347a;

        /* renamed from: b */
        public final T f22348b;

        public c(C7083b c7083b, T t9) {
            this.f22347a = c7083b;
            this.f22348b = t9;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23789f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23789f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC7139k.m23796f(this.f22347a.m23632d(new e(abstractC7139k, this.f22348b)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$d */
    public static final class d<T> implements C6890i.t<T> {

        /* renamed from: a */
        public final AbstractC6889h f22349a;

        /* renamed from: b */
        public final T f22350b;

        public d(AbstractC6889h abstractC6889h, T t9) {
            this.f22349a = abstractC6889h;
            this.f22350b = t9;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23790f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23790f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC6889h.a aVarMo19979a = this.f22349a.mo19979a();
            abstractC7139k.m23796f(aVarMo19979a);
            aVarMo19979a.schedule(new e(abstractC7139k, this.f22350b));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.k$e */
    public static final class e<T> implements InterfaceC6862a {

        /* renamed from: a */
        public final AbstractC7139k<? super T> f22351a;

        /* renamed from: b */
        public final T f22352b;

        public e(AbstractC7139k<? super T> abstractC7139k, T t9) {
            this.f22351a = abstractC7139k;
            this.f22352b = t9;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f22351a.mo20180g(this.f22352b);
            } catch (Throwable th) {
                this.f22351a.onError(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C7135k(T t9) {
        super(new a(t9));
        this.f22341b = t9;
    }

    /* renamed from: P0 */
    public static <T> C7135k<T> m23783P0(T t9) {
        return new C7135k<>(t9);
    }

    /* renamed from: Q0 */
    public T m23784Q0() {
        return this.f22341b;
    }

    /* renamed from: R0 */
    public <R> C6890i<R> m23785R0(InterfaceC6876o<? super T, ? extends C6890i<? extends R>> interfaceC6876o) {
        return C6890i.m23060n(new b(interfaceC6876o));
    }

    /* renamed from: S0 */
    public C6890i<T> m23786S0(AbstractC6889h abstractC6889h) {
        return abstractC6889h instanceof C7083b ? C6890i.m23060n(new c((C7083b) abstractC6889h, this.f22341b)) : C6890i.m23060n(new d(abstractC6889h, this.f22341b));
    }
}
