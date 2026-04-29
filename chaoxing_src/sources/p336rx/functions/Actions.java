package p336rx.functions;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.exceptions.OnErrorNotImplementedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class Actions {

    /* renamed from: a */
    public static final C6861m f20751a = new C6861m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public enum NotImplemented implements InterfaceC6863b<Throwable> {
        INSTANCE;

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call2(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: call, reason: avoid collision after fix types in other method */
        public void call2(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            OnErrorNotImplementedException onErrorNotImplementedException = new OnErrorNotImplementedException(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw onErrorNotImplementedException;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, T6, R, T7, T8, T9, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$a */
    public static class C6849a<R, T1, T2, T3, T4, T5, T6, T7, T8, T9> implements InterfaceC6884w<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6871j f20752a;

        /* renamed from: b */
        public final /* synthetic */ Object f20753b;

        public C6849a(InterfaceC6871j interfaceC6871j, Object obj) {
            this.f20752a = interfaceC6871j;
            this.f20753b = obj;
        }

        @Override // p336rx.functions.InterfaceC6884w
        /* renamed from: c */
        public R mo22986c(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72, T8 t82, T9 t9) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20752a.mo22995c(t12, t22, t32, t42, t52, t62, t72, t82, t9);
            R r9 = (R) this.f20753b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$b */
    public static class C6850b<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6873l f20754a;

        /* renamed from: b */
        public final /* synthetic */ Object f20755b;

        public C6850b(InterfaceC6873l interfaceC6873l, Object obj) {
            this.f20754a = interfaceC6873l;
            this.f20755b = obj;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20754a.call(objArr);
            R r9 = (R) this.f20755b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$c */
    public static class C6851c<R> implements InterfaceCallableC6875n<R> {
        final /* synthetic */ InterfaceC6862a val$action;
        final /* synthetic */ Object val$result;

        public C6851c(InterfaceC6862a interfaceC6862a, Object obj) {
            this.val$action = interfaceC6862a;
            this.val$result = obj;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public R call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$action.call();
            R r9 = (R) this.val$result;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T1] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$d */
    public static class C6852d<R, T1> implements InterfaceC6876o<T1, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f20756a;

        /* renamed from: b */
        public final /* synthetic */ Object f20757b;

        public C6852d(InterfaceC6863b interfaceC6863b, Object obj) {
            this.f20756a = interfaceC6863b;
            this.f20757b = obj;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public R call(T1 t12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20756a.call(t12);
            R r9 = (R) this.f20757b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T1, T2] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$e */
    public static class C6853e<R, T1, T2> implements InterfaceC6877p<T1, T2, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6864c f20758a;

        /* renamed from: b */
        public final /* synthetic */ Object f20759b;

        public C6853e(InterfaceC6864c interfaceC6864c, Object obj) {
            this.f20758a = interfaceC6864c;
            this.f20759b = obj;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public R mo19828j(T1 t12, T2 t22) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20758a.mo23000j(t12, t22);
            R r9 = (R) this.f20759b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$f */
    public static class C6854f<R, T1, T2, T3> implements InterfaceC6878q<T1, T2, T3, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6865d f20760a;

        /* renamed from: b */
        public final /* synthetic */ Object f20761b;

        public C6854f(InterfaceC6865d interfaceC6865d, Object obj) {
            this.f20760a = interfaceC6865d;
            this.f20761b = obj;
        }

        @Override // p336rx.functions.InterfaceC6878q
        /* renamed from: h */
        public R mo22987h(T1 t12, T2 t22, T3 t32) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20760a.mo22998h(t12, t22, t32);
            R r9 = (R) this.f20761b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, R, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$g */
    public static class C6855g<R, T1, T2, T3, T4> implements InterfaceC6879r<T1, T2, T3, T4, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6866e f20762a;

        /* renamed from: b */
        public final /* synthetic */ Object f20763b;

        public C6855g(InterfaceC6866e interfaceC6866e, Object obj) {
            this.f20762a = interfaceC6866e;
            this.f20763b = obj;
        }

        @Override // p336rx.functions.InterfaceC6879r
        /* renamed from: i */
        public R mo22988i(T1 t12, T2 t22, T3 t32, T4 t42) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20762a.mo22999i(t12, t22, t32, t42);
            R r9 = (R) this.f20763b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, R, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$h */
    public static class C6856h<R, T1, T2, T3, T4, T5> implements InterfaceC6880s<T1, T2, T3, T4, T5, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6867f f20764a;

        /* renamed from: b */
        public final /* synthetic */ Object f20765b;

        public C6856h(InterfaceC6867f interfaceC6867f, Object obj) {
            this.f20764a = interfaceC6867f;
            this.f20765b = obj;
        }

        @Override // p336rx.functions.InterfaceC6880s
        /* renamed from: a */
        public R mo22989a(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20764a.mo22993a(t12, t22, t32, t42, t52);
            R r9 = (R) this.f20765b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, T6, R, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$i */
    public static class C6857i<R, T1, T2, T3, T4, T5, T6> implements InterfaceC6881t<T1, T2, T3, T4, T5, T6, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6868g f20766a;

        /* renamed from: b */
        public final /* synthetic */ Object f20767b;

        public C6857i(InterfaceC6868g interfaceC6868g, Object obj) {
            this.f20766a = interfaceC6868g;
            this.f20767b = obj;
        }

        @Override // p336rx.functions.InterfaceC6881t
        /* renamed from: e */
        public R mo22990e(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20766a.mo22997e(t12, t22, t32, t42, t52, t62);
            R r9 = (R) this.f20767b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, T6, R, T7, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$j */
    public static class C6858j<R, T1, T2, T3, T4, T5, T6, T7> implements InterfaceC6882u<T1, T2, T3, T4, T5, T6, T7, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6869h f20768a;

        /* renamed from: b */
        public final /* synthetic */ Object f20769b;

        public C6858j(InterfaceC6869h interfaceC6869h, Object obj) {
            this.f20768a = interfaceC6869h;
            this.f20769b = obj;
        }

        @Override // p336rx.functions.InterfaceC6882u
        /* renamed from: d */
        public R mo22991d(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20768a.mo22996d(t12, t22, t32, t42, t52, t62, t72);
            R r9 = (R) this.f20769b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T4, T5, T6, R, T7, T8, T1, T2, T3] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$k */
    public static class C6859k<R, T1, T2, T3, T4, T5, T6, T7, T8> implements InterfaceC6883v<T1, T2, T3, T4, T5, T6, T7, T8, R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6870i f20770a;

        /* renamed from: b */
        public final /* synthetic */ Object f20771b;

        public C6859k(InterfaceC6870i interfaceC6870i, Object obj) {
            this.f20770a = interfaceC6870i;
            this.f20771b = obj;
        }

        @Override // p336rx.functions.InterfaceC6883v
        /* renamed from: b */
        public R mo22992b(T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72, T8 t82) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20770a.mo22994b(t12, t22, t32, t42, t52, t62, t72, t82);
            R r9 = (R) this.f20771b;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$m */
    public static final class C6861m<T0, T1, T2, T3, T4, T5, T6, T7, T8> implements InterfaceC6862a, InterfaceC6863b<T0>, InterfaceC6864c<T0, T1>, InterfaceC6865d<T0, T1, T2>, InterfaceC6866e<T0, T1, T2, T3>, InterfaceC6867f<T0, T1, T2, T3, T4>, InterfaceC6868g<T0, T1, T2, T3, T4, T5>, InterfaceC6869h<T0, T1, T2, T3, T4, T5, T6>, InterfaceC6870i<T0, T1, T2, T3, T4, T5, T6, T7>, InterfaceC6871j<T0, T1, T2, T3, T4, T5, T6, T7, T8>, InterfaceC6873l {
        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6863b
        public void call(T0 t02) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6867f
        /* renamed from: a */
        public void mo22993a(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6870i
        /* renamed from: b */
        public void mo22994b(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6871j
        /* renamed from: c */
        public void mo22995c(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62, T7 t72, T8 t82) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6873l
        public void call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6869h
        /* renamed from: d */
        public void mo22996d(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42, T5 t52, T6 t62) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6868g
        /* renamed from: e */
        public void mo22997e(T0 t02, T1 t12, T2 t22, T3 t32, T4 t42, T5 t52) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6865d
        /* renamed from: h */
        public void mo22998h(T0 t02, T1 t12, T2 t22) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6866e
        /* renamed from: i */
        public void mo22999i(T0 t02, T1 t12, T2 t22, T3 t32) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.functions.InterfaceC6864c
        /* renamed from: j */
        public void mo23000j(T0 t02, T1 t12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public static InterfaceCallableC6875n<Void> m22964d(InterfaceC6862a interfaceC6862a) {
        return m22965e(interfaceC6862a, null);
    }

    /* renamed from: f */
    public static <T1> InterfaceC6876o<T1, Void> m22966f(InterfaceC6863b<T1> interfaceC6863b) {
        return m22967g(interfaceC6863b, null);
    }

    /* renamed from: h */
    public static <T1, T2> InterfaceC6877p<T1, T2, Void> m22968h(InterfaceC6864c<T1, T2> interfaceC6864c) {
        return m22969i(interfaceC6864c, null);
    }

    /* renamed from: j */
    public static <T1, T2, T3> InterfaceC6878q<T1, T2, T3, Void> m22970j(InterfaceC6865d<T1, T2, T3> interfaceC6865d) {
        return m22971k(interfaceC6865d, null);
    }

    /* renamed from: l */
    public static <T1, T2, T3, T4> InterfaceC6879r<T1, T2, T3, T4, Void> m22972l(InterfaceC6866e<T1, T2, T3, T4> interfaceC6866e) {
        return m22973m(interfaceC6866e, null);
    }

    /* renamed from: n */
    public static <T1, T2, T3, T4, T5> InterfaceC6880s<T1, T2, T3, T4, T5, Void> m22974n(InterfaceC6867f<T1, T2, T3, T4, T5> interfaceC6867f) {
        return m22975o(interfaceC6867f, null);
    }

    /* renamed from: p */
    public static <T1, T2, T3, T4, T5, T6> InterfaceC6881t<T1, T2, T3, T4, T5, T6, Void> m22976p(InterfaceC6868g<T1, T2, T3, T4, T5, T6> interfaceC6868g) {
        return m22977q(interfaceC6868g, null);
    }

    /* renamed from: r */
    public static <T1, T2, T3, T4, T5, T6, T7> InterfaceC6882u<T1, T2, T3, T4, T5, T6, T7, Void> m22978r(InterfaceC6869h<T1, T2, T3, T4, T5, T6, T7> interfaceC6869h) {
        return m22979s(interfaceC6869h, null);
    }

    /* renamed from: t */
    public static <T1, T2, T3, T4, T5, T6, T7, T8> InterfaceC6883v<T1, T2, T3, T4, T5, T6, T7, T8, Void> m22980t(InterfaceC6870i<T1, T2, T3, T4, T5, T6, T7, T8> interfaceC6870i) {
        return m22981u(interfaceC6870i, null);
    }

    /* renamed from: v */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9> InterfaceC6884w<T1, T2, T3, T4, T5, T6, T7, T8, T9, Void> m22982v(InterfaceC6871j<T1, T2, T3, T4, T5, T6, T7, T8, T9> interfaceC6871j) {
        return m22983w(interfaceC6871j, null);
    }

    /* renamed from: x */
    public static InterfaceC6885x<Void> m22984x(InterfaceC6873l interfaceC6873l) {
        return m22985y(interfaceC6873l, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.functions.Actions$l */
    public static final class C6860l<T> implements InterfaceC6863b<T> {

        /* renamed from: a */
        public final InterfaceC6862a f20772a;

        public C6860l(InterfaceC6862a interfaceC6862a) {
            this.f20772a = interfaceC6862a;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public void call(T t9) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20772a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static <T0, T1, T2, T3, T4, T5, T6, T7, T8> C6861m<T0, T1, T2, T3, T4, T5, T6, T7, T8> m22961a() {
        return f20751a;
    }

    /* renamed from: b */
    public static InterfaceC6863b<Throwable> m22962b() {
        return NotImplemented.INSTANCE;
    }

    /* renamed from: c */
    public static <T> InterfaceC6863b<T> m22963c(InterfaceC6862a interfaceC6862a) {
        return new C6860l(interfaceC6862a);
    }

    /* renamed from: e */
    public static <R> InterfaceCallableC6875n<R> m22965e(InterfaceC6862a interfaceC6862a, R r9) {
        return new C6851c(interfaceC6862a, r9);
    }

    /* renamed from: g */
    public static <T1, R> InterfaceC6876o<T1, R> m22967g(InterfaceC6863b<T1> interfaceC6863b, R r9) {
        return new C6852d(interfaceC6863b, r9);
    }

    /* renamed from: i */
    public static <T1, T2, R> InterfaceC6877p<T1, T2, R> m22969i(InterfaceC6864c<T1, T2> interfaceC6864c, R r9) {
        return new C6853e(interfaceC6864c, r9);
    }

    /* renamed from: k */
    public static <T1, T2, T3, R> InterfaceC6878q<T1, T2, T3, R> m22971k(InterfaceC6865d<T1, T2, T3> interfaceC6865d, R r9) {
        return new C6854f(interfaceC6865d, r9);
    }

    /* renamed from: m */
    public static <T1, T2, T3, T4, R> InterfaceC6879r<T1, T2, T3, T4, R> m22973m(InterfaceC6866e<T1, T2, T3, T4> interfaceC6866e, R r9) {
        return new C6855g(interfaceC6866e, r9);
    }

    /* renamed from: o */
    public static <T1, T2, T3, T4, T5, R> InterfaceC6880s<T1, T2, T3, T4, T5, R> m22975o(InterfaceC6867f<T1, T2, T3, T4, T5> interfaceC6867f, R r9) {
        return new C6856h(interfaceC6867f, r9);
    }

    /* renamed from: q */
    public static <T1, T2, T3, T4, T5, T6, R> InterfaceC6881t<T1, T2, T3, T4, T5, T6, R> m22977q(InterfaceC6868g<T1, T2, T3, T4, T5, T6> interfaceC6868g, R r9) {
        return new C6857i(interfaceC6868g, r9);
    }

    /* renamed from: s */
    public static <T1, T2, T3, T4, T5, T6, T7, R> InterfaceC6882u<T1, T2, T3, T4, T5, T6, T7, R> m22979s(InterfaceC6869h<T1, T2, T3, T4, T5, T6, T7> interfaceC6869h, R r9) {
        return new C6858j(interfaceC6869h, r9);
    }

    /* renamed from: u */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> InterfaceC6883v<T1, T2, T3, T4, T5, T6, T7, T8, R> m22981u(InterfaceC6870i<T1, T2, T3, T4, T5, T6, T7, T8> interfaceC6870i, R r9) {
        return new C6859k(interfaceC6870i, r9);
    }

    /* renamed from: w */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> InterfaceC6884w<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> m22983w(InterfaceC6871j<T1, T2, T3, T4, T5, T6, T7, T8, T9> interfaceC6871j, R r9) {
        return new C6849a(interfaceC6871j, r9);
    }

    /* renamed from: y */
    public static <R> InterfaceC6885x<R> m22985y(InterfaceC6873l interfaceC6873l, R r9) {
        return new C6850b(interfaceC6873l, r9);
    }

    public Actions() {
        throw new IllegalStateException("No instances!");
    }
}
