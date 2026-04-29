package p933rx.functions;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.exceptions.OnErrorNotImplementedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class Actions {

    /* renamed from: a */
    public static final C39644m f143975a = new C39644m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public enum NotImplemented implements InterfaceC39646b<Throwable> {
        INSTANCE;

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call2(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: call, reason: avoid collision after fix types in other method */
        public void call2(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            OnErrorNotImplementedException onErrorNotImplementedException = new OnErrorNotImplementedException(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw onErrorNotImplementedException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, T6, R, T7, T8, T9, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$a */
    public static class C39632a<R, T1, T2, T3, T4, T5, T6, T7, T8, T9> implements InterfaceC39667w<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39654j f143976a;

        /* renamed from: b */
        public final /* synthetic */ Object f143977b;

        public C39632a(InterfaceC39654j interfaceC39654j, Object obj) {
            this.f143976a = interfaceC39654j;
            this.f143977b = obj;
        }

        @Override // p933rx.functions.InterfaceC39667w
        /* renamed from: c */
        public R mo161432c(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72, T8 t82, T9 t92) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143976a.mo161441c(t12, t22, t32, t42, t52, t62, t72, t82, t92);
            R r11 = (R) this.f143977b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$b */
    public static class C39633b<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39656l f143978a;

        /* renamed from: b */
        public final /* synthetic */ Object f143979b;

        public C39633b(InterfaceC39656l interfaceC39656l, Object obj) {
            this.f143978a = interfaceC39656l;
            this.f143979b = obj;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143978a.call(objArr);
            R r11 = (R) this.f143979b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$c */
    public static class C39634c<R> implements InterfaceCallableC39658n<R> {
        final /* synthetic */ InterfaceC39645a val$action;
        final /* synthetic */ Object val$result;

        public C39634c(InterfaceC39645a interfaceC39645a, Object obj) {
            this.val$action = interfaceC39645a;
            this.val$result = obj;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public R call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$action.call();
            R r11 = (R) this.val$result;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T1] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$d */
    public static class C39635d<R, T1> implements InterfaceC39659o<T1, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f143980a;

        /* renamed from: b */
        public final /* synthetic */ Object f143981b;

        public C39635d(InterfaceC39646b interfaceC39646b, Object obj) {
            this.f143980a = interfaceC39646b;
            this.f143981b = obj;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public R call(T1 t12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143980a.call(t12);
            R r11 = (R) this.f143981b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T1, T2] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$e */
    public static class C39636e<R, T1, T2> implements InterfaceC39660p<T1, T2, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39647c f143982a;

        /* renamed from: b */
        public final /* synthetic */ Object f143983b;

        public C39636e(InterfaceC39647c interfaceC39647c, Object obj) {
            this.f143982a = interfaceC39647c;
            this.f143983b = obj;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public R mo134209j(T1 t12, T2 t22) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143982a.mo161446j(t12, t22);
            R r11 = (R) this.f143983b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$f */
    public static class C39637f<R, T1, T2, T3> implements InterfaceC39661q<T1, T2, T3, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39648d f143984a;

        /* renamed from: b */
        public final /* synthetic */ Object f143985b;

        public C39637f(InterfaceC39648d interfaceC39648d, Object obj) {
            this.f143984a = interfaceC39648d;
            this.f143985b = obj;
        }

        @Override // p933rx.functions.InterfaceC39661q
        /* renamed from: h */
        public R mo161433h(T1 t12, T2 t22, T3 t32) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143984a.mo161444h(t12, t22, t32);
            R r11 = (R) this.f143985b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, R, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$g */
    public static class C39638g<R, T1, T2, T3, T4> implements InterfaceC39662r<T1, T2, T3, T4, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39649e f143986a;

        /* renamed from: b */
        public final /* synthetic */ Object f143987b;

        public C39638g(InterfaceC39649e interfaceC39649e, Object obj) {
            this.f143986a = interfaceC39649e;
            this.f143987b = obj;
        }

        @Override // p933rx.functions.InterfaceC39662r
        /* renamed from: i */
        public R mo161434i(T1 t12, T2 t22, T3 t32, T4 t42) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143986a.mo161445i(t12, t22, t32, t42);
            R r11 = (R) this.f143987b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, R, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$h */
    public static class C39639h<R, T1, T2, T3, T4, T5> implements InterfaceC39663s<T1, T2, T3, T4, T5, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39650f f143988a;

        /* renamed from: b */
        public final /* synthetic */ Object f143989b;

        public C39639h(InterfaceC39650f interfaceC39650f, Object obj) {
            this.f143988a = interfaceC39650f;
            this.f143989b = obj;
        }

        @Override // p933rx.functions.InterfaceC39663s
        /* renamed from: a */
        public R mo161435a(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143988a.mo161439a(t12, t22, t32, t42, t52);
            R r11 = (R) this.f143989b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, T6, R, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$i */
    public static class C39640i<R, T1, T2, T3, T4, T5, T6> implements InterfaceC39664t<T1, T2, T3, T4, T5, T6, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39651g f143990a;

        /* renamed from: b */
        public final /* synthetic */ Object f143991b;

        public C39640i(InterfaceC39651g interfaceC39651g, Object obj) {
            this.f143990a = interfaceC39651g;
            this.f143991b = obj;
        }

        @Override // p933rx.functions.InterfaceC39664t
        /* renamed from: e */
        public R mo161436e(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143990a.mo161443e(t12, t22, t32, t42, t52, t62);
            R r11 = (R) this.f143991b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, T6, R, T7, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$j */
    public static class C39641j<R, T1, T2, T3, T4, T5, T6, T7> implements InterfaceC39665u<T1, T2, T3, T4, T5, T6, T7, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39652h f143992a;

        /* renamed from: b */
        public final /* synthetic */ Object f143993b;

        public C39641j(InterfaceC39652h interfaceC39652h, Object obj) {
            this.f143992a = interfaceC39652h;
            this.f143993b = obj;
        }

        @Override // p933rx.functions.InterfaceC39665u
        /* renamed from: d */
        public R mo161437d(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143992a.mo161442d(t12, t22, t32, t42, t52, t62, t72);
            R r11 = (R) this.f143993b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, T6, R, T7, T8, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$k */
    public static class C39642k<R, T1, T2, T3, T4, T5, T6, T7, T8> implements InterfaceC39666v<T1, T2, T3, T4, T5, T6, T7, T8, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39653i f143994a;

        /* renamed from: b */
        public final /* synthetic */ Object f143995b;

        public C39642k(InterfaceC39653i interfaceC39653i, Object obj) {
            this.f143994a = interfaceC39653i;
            this.f143995b = obj;
        }

        @Override // p933rx.functions.InterfaceC39666v
        /* renamed from: b */
        public R mo161438b(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72, T8 t82) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143994a.mo161440b(t12, t22, t32, t42, t52, t62, t72, t82);
            R r11 = (R) this.f143995b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$m */
    public static final class C39644m<T0, T1, T2, T3, T4, T5, T6, T7, T8> implements InterfaceC39645a, InterfaceC39646b<T0>, InterfaceC39647c<T0, T1>, InterfaceC39648d<T0, T1, T2>, InterfaceC39649e<T0, T1, T2, T3>, InterfaceC39650f<T0, T1, T2, T3, T4>, InterfaceC39651g<T0, T1, T2, T3, T4, T5>, InterfaceC39652h<T0, T1, T2, T3, T4, T5, T6>, InterfaceC39653i<T0, T1, T2, T3, T4, T5, T6, T7>, InterfaceC39654j<T0, T1, T2, T3, T4, T5, T6, T7, T8>, InterfaceC39656l {
        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39646b
        public void call(T0 t02) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39650f
        /* renamed from: a */
        public void mo161439a(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39653i
        /* renamed from: b */
        public void mo161440b(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39654j
        /* renamed from: c */
        public void mo161441c(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72, T8 t82) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39656l
        public void call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39652h
        /* renamed from: d */
        public void mo161442d(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39651g
        /* renamed from: e */
        public void mo161443e(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42, T5 t52) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39648d
        /* renamed from: h */
        public void mo161444h(T0 t02, T1 t12, T2 t22) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39649e
        /* renamed from: i */
        public void mo161445i(T0 t02, T1 t12, T2 t22, T3 t32) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.functions.InterfaceC39647c
        /* renamed from: j */
        public void mo161446j(T0 t02, T1 t12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public static InterfaceCallableC39658n<Void> m161410d(InterfaceC39645a interfaceC39645a) {
        return m161411e(interfaceC39645a, null);
    }

    /* renamed from: f */
    public static <T1> InterfaceC39659o<T1, Void> m161412f(InterfaceC39646b<T1> interfaceC39646b) {
        return m161413g(interfaceC39646b, null);
    }

    /* renamed from: h */
    public static <T1, T2> InterfaceC39660p<T1, T2, Void> m161414h(InterfaceC39647c<T1, T2> interfaceC39647c) {
        return m161415i(interfaceC39647c, null);
    }

    /* renamed from: j */
    public static <T1, T2, T3> InterfaceC39661q<T1, T2, T3, Void> m161416j(InterfaceC39648d<T1, T2, T3> interfaceC39648d) {
        return m161417k(interfaceC39648d, null);
    }

    /* renamed from: l */
    public static <T1, T2, T3, T4> InterfaceC39662r<T1, T2, T3, T4, Void> m161418l(InterfaceC39649e<T1, T2, T3, T4> interfaceC39649e) {
        return m161419m(interfaceC39649e, null);
    }

    /* renamed from: n */
    public static <T1, T2, T3, T4, T5> InterfaceC39663s<T1, T2, T3, T4, T5, Void> m161420n(InterfaceC39650f<T1, T2, T3, T4, T5> interfaceC39650f) {
        return m161421o(interfaceC39650f, null);
    }

    /* renamed from: p */
    public static <T1, T2, T3, T4, T5, T6> InterfaceC39664t<T1, T2, T3, T4, T5, T6, Void> m161422p(InterfaceC39651g<T1, T2, T3, T4, T5, T6> interfaceC39651g) {
        return m161423q(interfaceC39651g, null);
    }

    /* renamed from: r */
    public static <T1, T2, T3, T4, T5, T6, T7> InterfaceC39665u<T1, T2, T3, T4, T5, T6, T7, Void> m161424r(InterfaceC39652h<T1, T2, T3, T4, T5, T6, T7> interfaceC39652h) {
        return m161425s(interfaceC39652h, null);
    }

    /* renamed from: t */
    public static <T1, T2, T3, T4, T5, T6, T7, T8> InterfaceC39666v<T1, T2, T3, T4, T5, T6, T7, T8, Void> m161426t(InterfaceC39653i<T1, T2, T3, T4, T5, T6, T7, T8> interfaceC39653i) {
        return m161427u(interfaceC39653i, null);
    }

    /* renamed from: v */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9> InterfaceC39667w<T1, T2, T3, T4, T5, T6, T7, T8, T9, Void> m161428v(InterfaceC39654j<T1, T2, T3, T4, T5, T6, T7, T8, T9> interfaceC39654j) {
        return m161429w(interfaceC39654j, null);
    }

    /* renamed from: x */
    public static InterfaceC39668x<Void> m161430x(InterfaceC39656l interfaceC39656l) {
        return m161431y(interfaceC39656l, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$l */
    public static final class C39643l<T> implements InterfaceC39646b<T> {

        /* renamed from: a */
        public final InterfaceC39645a f143996a;

        public C39643l(InterfaceC39645a interfaceC39645a) {
            this.f143996a = interfaceC39645a;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public void call(T t11) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143996a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static <T0, T1, T2, T3, T4, T5, T6, T7, T8> C39644m<T0, T1, T2, T3, T4, T5, T6, T7, T8> m161407a() {
        return f143975a;
    }

    /* renamed from: b */
    public static InterfaceC39646b<Throwable> m161408b() {
        return NotImplemented.INSTANCE;
    }

    /* renamed from: c */
    public static <T> InterfaceC39646b<T> m161409c(InterfaceC39645a interfaceC39645a) {
        return new C39643l(interfaceC39645a);
    }

    /* renamed from: e */
    public static <R> InterfaceCallableC39658n<R> m161411e(InterfaceC39645a interfaceC39645a, R r11) {
        return new C39634c(interfaceC39645a, r11);
    }

    /* renamed from: g */
    public static <T1, R> InterfaceC39659o<T1, R> m161413g(InterfaceC39646b<T1> interfaceC39646b, R r11) {
        return new C39635d(interfaceC39646b, r11);
    }

    /* renamed from: i */
    public static <T1, T2, R> InterfaceC39660p<T1, T2, R> m161415i(InterfaceC39647c<T1, T2> interfaceC39647c, R r11) {
        return new C39636e(interfaceC39647c, r11);
    }

    /* renamed from: k */
    public static <T1, T2, T3, R> InterfaceC39661q<T1, T2, T3, R> m161417k(InterfaceC39648d<T1, T2, T3> interfaceC39648d, R r11) {
        return new C39637f(interfaceC39648d, r11);
    }

    /* renamed from: m */
    public static <T1, T2, T3, T4, R> InterfaceC39662r<T1, T2, T3, T4, R> m161419m(InterfaceC39649e<T1, T2, T3, T4> interfaceC39649e, R r11) {
        return new C39638g(interfaceC39649e, r11);
    }

    /* renamed from: o */
    public static <T1, T2, T3, T4, T5, R> InterfaceC39663s<T1, T2, T3, T4, T5, R> m161421o(InterfaceC39650f<T1, T2, T3, T4, T5> interfaceC39650f, R r11) {
        return new C39639h(interfaceC39650f, r11);
    }

    /* renamed from: q */
    public static <T1, T2, T3, T4, T5, T6, R> InterfaceC39664t<T1, T2, T3, T4, T5, T6, R> m161423q(InterfaceC39651g<T1, T2, T3, T4, T5, T6> interfaceC39651g, R r11) {
        return new C39640i(interfaceC39651g, r11);
    }

    /* renamed from: s */
    public static <T1, T2, T3, T4, T5, T6, T7, R> InterfaceC39665u<T1, T2, T3, T4, T5, T6, T7, R> m161425s(InterfaceC39652h<T1, T2, T3, T4, T5, T6, T7> interfaceC39652h, R r11) {
        return new C39641j(interfaceC39652h, r11);
    }

    /* renamed from: u */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> InterfaceC39666v<T1, T2, T3, T4, T5, T6, T7, T8, R> m161427u(InterfaceC39653i<T1, T2, T3, T4, T5, T6, T7, T8> interfaceC39653i, R r11) {
        return new C39642k(interfaceC39653i, r11);
    }

    /* renamed from: w */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> InterfaceC39667w<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> m161429w(InterfaceC39654j<T1, T2, T3, T4, T5, T6, T7, T8, T9> interfaceC39654j, R r11) {
        return new C39632a(interfaceC39654j, r11);
    }

    /* renamed from: y */
    public static <R> InterfaceC39668x<R> m161431y(InterfaceC39656l interfaceC39656l, R r11) {
        return new C39633b(interfaceC39656l, r11);
    }

    public Actions() {
        throw new IllegalStateException("No instances!");
    }
}
