package p336rx.functions;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.functions.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6887z {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$a */
    public static class a<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6884w f20773a;

        public a(InterfaceC6884w interfaceC6884w) {
            this.f20773a = interfaceC6884w;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 9) {
                R r9 = (R) this.f20773a.mo22986c(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func9 expecting 9 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$b */
    public static class b implements InterfaceC6885x<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6862a f20774a;

        public b(InterfaceC6862a interfaceC6862a) {
            this.f20774a = interfaceC6862a;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public /* bridge */ /* synthetic */ Void call(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23015f = m23015f(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23015f;
        }

        /* renamed from: f */
        public Void m23015f(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 0) {
                this.f20774a.call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Action0 expecting 0 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$c */
    public static class c implements InterfaceC6885x<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f20775a;

        public c(InterfaceC6863b interfaceC6863b) {
            this.f20775a = interfaceC6863b;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public /* bridge */ /* synthetic */ Void call(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23016f = m23016f(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23016f;
        }

        /* renamed from: f */
        public Void m23016f(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 1) {
                this.f20775a.call(objArr[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Action1 expecting 1 argument.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$d */
    public static class d implements InterfaceC6885x<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6864c f20776a;

        public d(InterfaceC6864c interfaceC6864c) {
            this.f20776a = interfaceC6864c;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public /* bridge */ /* synthetic */ Void call(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23017f = m23017f(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23017f;
        }

        /* renamed from: f */
        public Void m23017f(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 2) {
                this.f20776a.mo23000j(objArr[0], objArr[1]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Action3 expecting 2 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$e */
    public static class e implements InterfaceC6885x<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6865d f20777a;

        public e(InterfaceC6865d interfaceC6865d) {
            this.f20777a = interfaceC6865d;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public /* bridge */ /* synthetic */ Void call(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23018f = m23018f(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23018f;
        }

        /* renamed from: f */
        public Void m23018f(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 3) {
                this.f20777a.mo22998h(objArr[0], objArr[1], objArr[2]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Action3 expecting 3 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$f */
    public static class f<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC6875n f20778a;

        public f(InterfaceCallableC6875n interfaceCallableC6875n) {
            this.f20778a = interfaceCallableC6875n;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 0) {
                R r9 = (R) this.f20778a.call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func0 expecting 0 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$g */
    public static class g<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f20779a;

        public g(InterfaceC6876o interfaceC6876o) {
            this.f20779a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 1) {
                R r9 = (R) this.f20779a.call(objArr[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func1 expecting 1 argument.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$h */
    public static class h<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6877p f20780a;

        public h(InterfaceC6877p interfaceC6877p) {
            this.f20780a = interfaceC6877p;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 2) {
                R r9 = (R) this.f20780a.mo19828j(objArr[0], objArr[1]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func2 expecting 2 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$i */
    public static class i<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6878q f20781a;

        public i(InterfaceC6878q interfaceC6878q) {
            this.f20781a = interfaceC6878q;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 3) {
                R r9 = (R) this.f20781a.mo22987h(objArr[0], objArr[1], objArr[2]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func3 expecting 3 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$j */
    public static class j<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6879r f20782a;

        public j(InterfaceC6879r interfaceC6879r) {
            this.f20782a = interfaceC6879r;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 4) {
                R r9 = (R) this.f20782a.mo22988i(objArr[0], objArr[1], objArr[2], objArr[3]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func4 expecting 4 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$k */
    public static class k<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6880s f20783a;

        public k(InterfaceC6880s interfaceC6880s) {
            this.f20783a = interfaceC6880s;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 5) {
                R r9 = (R) this.f20783a.mo22989a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func5 expecting 5 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$l */
    public static class l<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6881t f20784a;

        public l(InterfaceC6881t interfaceC6881t) {
            this.f20784a = interfaceC6881t;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 6) {
                R r9 = (R) this.f20784a.mo22990e(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func6 expecting 6 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$m */
    public static class m<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6882u f20785a;

        public m(InterfaceC6882u interfaceC6882u) {
            this.f20785a = interfaceC6882u;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 7) {
                R r9 = (R) this.f20785a.mo22991d(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func7 expecting 7 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$n */
    public static class n<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6883v f20786a;

        public n(InterfaceC6883v interfaceC6883v) {
            this.f20786a = interfaceC6883v;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 8) {
                R r9 = (R) this.f20786a.mo22992b(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r9;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func8 expecting 8 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* renamed from: a */
    public static InterfaceC6885x<Void> m23001a(InterfaceC6862a interfaceC6862a) {
        return new b(interfaceC6862a);
    }

    /* renamed from: b */
    public static <T0> InterfaceC6885x<Void> m23002b(InterfaceC6863b<? super T0> interfaceC6863b) {
        return new c(interfaceC6863b);
    }

    /* renamed from: c */
    public static <T0, T1> InterfaceC6885x<Void> m23003c(InterfaceC6864c<? super T0, ? super T1> interfaceC6864c) {
        return new d(interfaceC6864c);
    }

    /* renamed from: d */
    public static <T0, T1, T2> InterfaceC6885x<Void> m23004d(InterfaceC6865d<? super T0, ? super T1, ? super T2> interfaceC6865d) {
        return new e(interfaceC6865d);
    }

    /* renamed from: e */
    public static <R> InterfaceC6885x<R> m23005e(InterfaceCallableC6875n<? extends R> interfaceCallableC6875n) {
        return new f(interfaceCallableC6875n);
    }

    /* renamed from: f */
    public static <T0, R> InterfaceC6885x<R> m23006f(InterfaceC6876o<? super T0, ? extends R> interfaceC6876o) {
        return new g(interfaceC6876o);
    }

    /* renamed from: g */
    public static <T0, T1, R> InterfaceC6885x<R> m23007g(InterfaceC6877p<? super T0, ? super T1, ? extends R> interfaceC6877p) {
        return new h(interfaceC6877p);
    }

    /* renamed from: h */
    public static <T0, T1, T2, R> InterfaceC6885x<R> m23008h(InterfaceC6878q<? super T0, ? super T1, ? super T2, ? extends R> interfaceC6878q) {
        return new i(interfaceC6878q);
    }

    /* renamed from: i */
    public static <T0, T1, T2, T3, R> InterfaceC6885x<R> m23009i(InterfaceC6879r<? super T0, ? super T1, ? super T2, ? super T3, ? extends R> interfaceC6879r) {
        return new j(interfaceC6879r);
    }

    /* renamed from: j */
    public static <T0, T1, T2, T3, T4, R> InterfaceC6885x<R> m23010j(InterfaceC6880s<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC6880s) {
        return new k(interfaceC6880s);
    }

    /* renamed from: k */
    public static <T0, T1, T2, T3, T4, T5, R> InterfaceC6885x<R> m23011k(InterfaceC6881t<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC6881t) {
        return new l(interfaceC6881t);
    }

    /* renamed from: l */
    public static <T0, T1, T2, T3, T4, T5, T6, R> InterfaceC6885x<R> m23012l(InterfaceC6882u<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC6882u) {
        return new m(interfaceC6882u);
    }

    /* renamed from: m */
    public static <T0, T1, T2, T3, T4, T5, T6, T7, R> InterfaceC6885x<R> m23013m(InterfaceC6883v<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC6883v) {
        return new n(interfaceC6883v);
    }

    /* renamed from: n */
    public static <T0, T1, T2, T3, T4, T5, T6, T7, T8, R> InterfaceC6885x<R> m23014n(InterfaceC6884w<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC6884w) {
        return new a(interfaceC6884w);
    }

    public C6887z() {
        throw new IllegalStateException("No instances!");
    }
}
