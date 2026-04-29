package p933rx.functions;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.functions.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39670z {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$a */
    public static class a<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39667w f143997a;

        public a(InterfaceC39667w interfaceC39667w) {
            this.f143997a = interfaceC39667w;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 9) {
                R r11 = (R) this.f143997a.mo161432c(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func9 expecting 9 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.z$b */
    public static class b implements InterfaceC39668x<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39645a f143998a;

        public b(InterfaceC39645a interfaceC39645a) {
            this.f143998a = interfaceC39645a;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public /* bridge */ /* synthetic */ Void call(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM161461f = m161461f(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM161461f;
        }

        /* renamed from: f */
        public Void m161461f(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 0) {
                this.f143998a.call();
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
    public static class c implements InterfaceC39668x<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f143999a;

        public c(InterfaceC39646b interfaceC39646b) {
            this.f143999a = interfaceC39646b;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public /* bridge */ /* synthetic */ Void call(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM161462f = m161462f(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM161462f;
        }

        /* renamed from: f */
        public Void m161462f(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 1) {
                this.f143999a.call(objArr[0]);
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
    public static class d implements InterfaceC39668x<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39647c f144000a;

        public d(InterfaceC39647c interfaceC39647c) {
            this.f144000a = interfaceC39647c;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public /* bridge */ /* synthetic */ Void call(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM161463f = m161463f(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM161463f;
        }

        /* renamed from: f */
        public Void m161463f(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 2) {
                this.f144000a.mo161446j(objArr[0], objArr[1]);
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
    public static class e implements InterfaceC39668x<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39648d f144001a;

        public e(InterfaceC39648d interfaceC39648d) {
            this.f144001a = interfaceC39648d;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public /* bridge */ /* synthetic */ Void call(Object[] objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM161464f = m161464f(objArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM161464f;
        }

        /* renamed from: f */
        public Void m161464f(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 3) {
                this.f144001a.mo161444h(objArr[0], objArr[1], objArr[2]);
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
    public static class f<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC39658n f144002a;

        public f(InterfaceCallableC39658n interfaceCallableC39658n) {
            this.f144002a = interfaceCallableC39658n;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 0) {
                R r11 = (R) this.f144002a.call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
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
    public static class g<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f144003a;

        public g(InterfaceC39659o interfaceC39659o) {
            this.f144003a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 1) {
                R r11 = (R) this.f144003a.call(objArr[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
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
    public static class h<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39660p f144004a;

        public h(InterfaceC39660p interfaceC39660p) {
            this.f144004a = interfaceC39660p;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 2) {
                R r11 = (R) this.f144004a.mo134209j(objArr[0], objArr[1]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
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
    public static class i<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39661q f144005a;

        public i(InterfaceC39661q interfaceC39661q) {
            this.f144005a = interfaceC39661q;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 3) {
                R r11 = (R) this.f144005a.mo161433h(objArr[0], objArr[1], objArr[2]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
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
    public static class j<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39662r f144006a;

        public j(InterfaceC39662r interfaceC39662r) {
            this.f144006a = interfaceC39662r;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 4) {
                R r11 = (R) this.f144006a.mo161434i(objArr[0], objArr[1], objArr[2], objArr[3]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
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
    public static class k<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39663s f144007a;

        public k(InterfaceC39663s interfaceC39663s) {
            this.f144007a = interfaceC39663s;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 5) {
                R r11 = (R) this.f144007a.mo161435a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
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
    public static class l<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39664t f144008a;

        public l(InterfaceC39664t interfaceC39664t) {
            this.f144008a = interfaceC39664t;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 6) {
                R r11 = (R) this.f144008a.mo161436e(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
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
    public static class m<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39665u f144009a;

        public m(InterfaceC39665u interfaceC39665u) {
            this.f144009a = interfaceC39665u;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 7) {
                R r11 = (R) this.f144009a.mo161437d(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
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
    public static class n<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39666v f144010a;

        public n(InterfaceC39666v interfaceC39666v) {
            this.f144010a = interfaceC39666v;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (objArr.length == 8) {
                R r11 = (R) this.f144010a.mo161438b(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return r11;
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Func8 expecting 8 arguments.");
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw illegalArgumentException;
        }
    }

    /* renamed from: a */
    public static InterfaceC39668x<Void> m161447a(InterfaceC39645a interfaceC39645a) {
        return new b(interfaceC39645a);
    }

    /* renamed from: b */
    public static <T0> InterfaceC39668x<Void> m161448b(InterfaceC39646b<? super T0> interfaceC39646b) {
        return new c(interfaceC39646b);
    }

    /* renamed from: c */
    public static <T0, T1> InterfaceC39668x<Void> m161449c(InterfaceC39647c<? super T0, ? super T1> interfaceC39647c) {
        return new d(interfaceC39647c);
    }

    /* renamed from: d */
    public static <T0, T1, T2> InterfaceC39668x<Void> m161450d(InterfaceC39648d<? super T0, ? super T1, ? super T2> interfaceC39648d) {
        return new e(interfaceC39648d);
    }

    /* renamed from: e */
    public static <R> InterfaceC39668x<R> m161451e(InterfaceCallableC39658n<? extends R> interfaceCallableC39658n) {
        return new f(interfaceCallableC39658n);
    }

    /* renamed from: f */
    public static <T0, R> InterfaceC39668x<R> m161452f(InterfaceC39659o<? super T0, ? extends R> interfaceC39659o) {
        return new g(interfaceC39659o);
    }

    /* renamed from: g */
    public static <T0, T1, R> InterfaceC39668x<R> m161453g(InterfaceC39660p<? super T0, ? super T1, ? extends R> interfaceC39660p) {
        return new h(interfaceC39660p);
    }

    /* renamed from: h */
    public static <T0, T1, T2, R> InterfaceC39668x<R> m161454h(InterfaceC39661q<? super T0, ? super T1, ? super T2, ? extends R> interfaceC39661q) {
        return new i(interfaceC39661q);
    }

    /* renamed from: i */
    public static <T0, T1, T2, T3, R> InterfaceC39668x<R> m161455i(InterfaceC39662r<? super T0, ? super T1, ? super T2, ? super T3, ? extends R> interfaceC39662r) {
        return new j(interfaceC39662r);
    }

    /* renamed from: j */
    public static <T0, T1, T2, T3, T4, R> InterfaceC39668x<R> m161456j(InterfaceC39663s<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC39663s) {
        return new k(interfaceC39663s);
    }

    /* renamed from: k */
    public static <T0, T1, T2, T3, T4, T5, R> InterfaceC39668x<R> m161457k(InterfaceC39664t<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC39664t) {
        return new l(interfaceC39664t);
    }

    /* renamed from: l */
    public static <T0, T1, T2, T3, T4, T5, T6, R> InterfaceC39668x<R> m161458l(InterfaceC39665u<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC39665u) {
        return new m(interfaceC39665u);
    }

    /* renamed from: m */
    public static <T0, T1, T2, T3, T4, T5, T6, T7, R> InterfaceC39668x<R> m161459m(InterfaceC39666v<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC39666v) {
        return new n(interfaceC39666v);
    }

    /* renamed from: n */
    public static <T0, T1, T2, T3, T4, T5, T6, T7, T8, R> InterfaceC39668x<R> m161460n(InterfaceC39667w<? super T0, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC39667w) {
        return new a(interfaceC39667w);
    }

    public C39670z() {
        throw new IllegalStateException("No instances!");
    }
}
