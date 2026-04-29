package p336rx;

import b90.InterfaceC2632b;
import c90.C2689a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5818e;
import e90.InterfaceC5814a;
import f90.C5874c;
import g90.C5930c;
import h90.C5995a;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p336rx.AbstractC6889h;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.Actions;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;
import p336rx.functions.InterfaceC6878q;
import p336rx.functions.InterfaceC6879r;
import p336rx.functions.InterfaceC6880s;
import p336rx.functions.InterfaceC6881t;
import p336rx.functions.InterfaceC6882u;
import p336rx.functions.InterfaceC6883v;
import p336rx.functions.InterfaceC6884w;
import p336rx.functions.InterfaceC6885x;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.internal.operators.C6965d3;
import p336rx.internal.operators.C6970e3;
import p336rx.internal.operators.C6975f3;
import p336rx.internal.operators.C6976g;
import p336rx.internal.operators.C6980g3;
import p336rx.internal.operators.C6985h3;
import p336rx.internal.operators.C6990i3;
import p336rx.internal.operators.C6995j3;
import p336rx.internal.operators.C7000k3;
import p336rx.internal.operators.C7005l3;
import p336rx.internal.operators.C7010m3;
import p336rx.internal.operators.C7015n3;
import p336rx.internal.operators.C7020o3;
import p336rx.internal.operators.C7025p3;
import p336rx.internal.operators.C7030q3;
import p336rx.internal.operators.C7035r3;
import p336rx.internal.operators.C7040s3;
import p336rx.internal.operators.C7045t3;
import p336rx.internal.operators.C7050u3;
import p336rx.internal.operators.C7055v3;
import p336rx.internal.operators.C7060w3;
import p336rx.internal.operators.C7065x3;
import p336rx.internal.operators.C7070y3;
import p336rx.internal.operators.SingleFromEmitter;
import p336rx.internal.util.C7135k;
import p336rx.internal.util.UtilityFunctions;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6890i<T> {

    /* renamed from: a */
    public final t<T> f20787a;

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$a */
    public static class a<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6884w f20788a;

        public a(InterfaceC6884w interfaceC6884w) {
            this.f20788a = interfaceC6884w;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.f20788a.mo22986c(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.i$b */
    public class b extends AbstractC7139k<T> {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6863b f20789b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6863b f20790c;

        public b(InterfaceC6863b interfaceC6863b, InterfaceC6863b interfaceC6863b2) {
            this.f20789b = interfaceC6863b;
            this.f20790c = interfaceC6863b2;
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public final void mo20180g(T t9) {
            try {
                this.f20790c.call(t9);
            } finally {
                unsubscribe();
            }
        }

        @Override // p336rx.AbstractC7139k
        public final void onError(Throwable th) {
            try {
                this.f20789b.call(th);
            } finally {
                unsubscribe();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.i$c */
    public class c extends AbstractC7139k<T> {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6848f f20792b;

        public c(InterfaceC6848f interfaceC6848f) {
            this.f20792b = interfaceC6848f;
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f20792b.onNext(t9);
            this.f20792b.onCompleted();
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            this.f20792b.onError(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$d */
    public class d implements t<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h f20794a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.i$d$a */
        public class a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ AbstractC7139k f20796a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC6889h.a f20797b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.i$d$a$a, reason: collision with other inner class name */
            public class C8003a extends AbstractC7139k<T> {
                public C8003a() {
                }

                @Override // p336rx.AbstractC7139k
                /* renamed from: g */
                public void mo20180g(T t9) {
                    try {
                        a.this.f20796a.mo20180g(t9);
                    } finally {
                        a.this.f20797b.unsubscribe();
                    }
                }

                @Override // p336rx.AbstractC7139k
                public void onError(Throwable th) {
                    try {
                        a.this.f20796a.onError(th);
                    } finally {
                        a.this.f20797b.unsubscribe();
                    }
                }
            }

            public a(AbstractC7139k abstractC7139k, AbstractC6889h.a aVar) {
                this.f20796a = abstractC7139k;
                this.f20797b = aVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8003a c8003a = new C8003a();
                this.f20796a.m23796f(c8003a);
                C6890i.this.m23085j0(c8003a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(AbstractC6889h abstractC6889h) {
            this.f20794a = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23113f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23113f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC6889h.a aVarMo19979a = this.f20794a.mo19979a();
            abstractC7139k.m23796f(aVarMo19979a);
            aVarMo19979a.schedule(new a(abstractC7139k, aVarMo19979a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$e */
    public class e implements InterfaceCallableC6875n<C6890i<T>> {
        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6890i<T> c6890iCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6890iCall;
        }

        public e() {
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public C6890i<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6890i<T> c6890iM23062y = C6890i.m23062y(new TimeoutException());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6890iM23062y;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$f */
    public class f implements InterfaceC6863b<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f20800a;

        public f(InterfaceC6863b interfaceC6863b) {
            this.f20800a = interfaceC6863b;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23114f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23114f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20800a.call(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$g */
    public class g implements InterfaceC6863b<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f20802a;

        public g(InterfaceC6863b interfaceC6863b) {
            this.f20802a = interfaceC6863b;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public void call(T t9) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20802a.call(Notification.m22413e(t9));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$h */
    public class h implements InterfaceC6863b<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f20804a;

        public h(InterfaceC6863b interfaceC6863b) {
            this.f20804a = interfaceC6863b;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23115f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23115f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20804a.call(Notification.m22412d(th));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$i */
    public static class i implements t<T> {

        /* renamed from: a */
        public final /* synthetic */ Callable f20806a;

        public i(Callable callable) {
            this.f20806a = callable;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23116f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23116f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ((C6890i) this.f20806a.call()).m23085j0(abstractC7139k);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                abstractC7139k.onError(th);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$j */
    public class j implements t<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h f20807a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.i$j$a */
        public class a extends AbstractC7139k<T> {

            /* renamed from: b */
            public final /* synthetic */ AbstractC7139k f20809b;

            public a(AbstractC7139k abstractC7139k) {
                this.f20809b = abstractC7139k;
            }

            @Override // p336rx.AbstractC7139k
            /* renamed from: g */
            public void mo20180g(T t9) {
                this.f20809b.mo20180g(t9);
            }

            @Override // p336rx.AbstractC7139k
            public void onError(Throwable th) {
                this.f20809b.onError(th);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.i$j$b */
        public class b implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ AbstractC7139k f20811a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.i$j$b$a */
            public class a implements InterfaceC6862a {

                /* renamed from: a */
                public final /* synthetic */ AbstractC6889h.a f20813a;

                public a(AbstractC6889h.a aVar) {
                    this.f20813a = aVar;
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        b.this.f20811a.unsubscribe();
                    } finally {
                        this.f20813a.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            public b(AbstractC7139k abstractC7139k) {
                this.f20811a = abstractC7139k;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                AbstractC6889h.a aVarMo19979a = j.this.f20807a.mo19979a();
                aVarMo19979a.schedule(new a(aVarMo19979a));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public j(AbstractC6889h abstractC6889h) {
            this.f20807a = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23117f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23117f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            a aVar = new a(abstractC7139k);
            abstractC7139k.m23796f(C7167e.m23964a(new b(aVar)));
            C6890i.this.m23085j0(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$k */
    public static class k implements t<T> {

        /* renamed from: a */
        public final /* synthetic */ Throwable f20815a;

        public k(Throwable th) {
            this.f20815a = th;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23118f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23118f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC7139k.onError(this.f20815a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$l */
    public static class l implements t<T> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.i$l$a */
        public class a extends AbstractC7139k<C6890i<? extends T>> {

            /* renamed from: b */
            public final /* synthetic */ AbstractC7139k f20817b;

            public a(AbstractC7139k abstractC7139k) {
                this.f20817b = abstractC7139k;
            }

            @Override // p336rx.AbstractC7139k
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo20180g(C6890i<? extends T> c6890i) {
                c6890i.m23085j0(this.f20817b);
            }

            @Override // p336rx.AbstractC7139k
            public void onError(Throwable th) {
                this.f20817b.onError(th);
            }
        }

        public l() {
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23119f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23119f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            a aVar = new a(abstractC7139k);
            abstractC7139k.m23796f(aVar);
            C6890i.this.m23085j0(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$m */
    public static class m<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6877p f20819a;

        public m(InterfaceC6877p interfaceC6877p) {
            this.f20819a = interfaceC6877p;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.f20819a.mo19828j(objArr[0], objArr[1]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$n */
    public static class n<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6878q f20820a;

        public n(InterfaceC6878q interfaceC6878q) {
            this.f20820a = interfaceC6878q;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.f20820a.mo22987h(objArr[0], objArr[1], objArr[2]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$o */
    public static class o<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6879r f20821a;

        public o(InterfaceC6879r interfaceC6879r) {
            this.f20821a = interfaceC6879r;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.f20821a.mo22988i(objArr[0], objArr[1], objArr[2], objArr[3]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$p */
    public static class p<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6880s f20822a;

        public p(InterfaceC6880s interfaceC6880s) {
            this.f20822a = interfaceC6880s;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.f20822a.mo22989a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$q */
    public static class q<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6881t f20823a;

        public q(InterfaceC6881t interfaceC6881t) {
            this.f20823a = interfaceC6881t;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.f20823a.mo22990e(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$r */
    public static class r<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6882u f20824a;

        public r(InterfaceC6882u interfaceC6882u) {
            this.f20824a = interfaceC6882u;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.f20824a.mo22991d(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$s */
    public static class s<R> implements InterfaceC6885x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6883v f20825a;

        public s(InterfaceC6883v interfaceC6883v) {
            this.f20825a = interfaceC6883v;
        }

        @Override // p336rx.functions.InterfaceC6885x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.f20825a.mo22992b(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.i$t */
    public interface t<T> extends InterfaceC6863b<AbstractC7139k<? super T>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.i$u */
    public interface u<T, R> extends InterfaceC6876o<C6890i<T>, C6890i<R>> {
    }

    public C6890i(t<T> tVar) {
        this.f20787a = C5874c.m19754H(tVar);
    }

    /* renamed from: D0 */
    public static <T, Resource> C6890i<T> m23022D0(InterfaceCallableC6875n<Resource> interfaceCallableC6875n, InterfaceC6876o<? super Resource, ? extends C6890i<? extends T>> interfaceC6876o, InterfaceC6863b<? super Resource> interfaceC6863b) {
        return m23024E0(interfaceCallableC6875n, interfaceC6876o, interfaceC6863b, false);
    }

    /* renamed from: I0 */
    public static <T1, T2, T3, T4, T5, T6, T7, R> C6890i<R> m23032I0(C6890i<? extends T1> c6890i, C6890i<? extends T2> c6890i2, C6890i<? extends T3> c6890i3, C6890i<? extends T4> c6890i4, C6890i<? extends T5> c6890i5, C6890i<? extends T6> c6890i6, C6890i<? extends T7> c6890i7, InterfaceC6882u<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC6882u) {
        return C7045t3.m23529a(new C6890i[]{c6890i, c6890i2, c6890i3, c6890i4, c6890i5, c6890i6, c6890i7}, new r(interfaceC6882u));
    }

    /* renamed from: J0 */
    public static <T1, T2, T3, T4, T5, T6, R> C6890i<R> m23033J0(C6890i<? extends T1> c6890i, C6890i<? extends T2> c6890i2, C6890i<? extends T3> c6890i3, C6890i<? extends T4> c6890i4, C6890i<? extends T5> c6890i5, C6890i<? extends T6> c6890i6, InterfaceC6881t<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC6881t) {
        return C7045t3.m23529a(new C6890i[]{c6890i, c6890i2, c6890i3, c6890i4, c6890i5, c6890i6}, new q(interfaceC6881t));
    }

    /* renamed from: K0 */
    public static <T1, T2, T3, T4, T5, R> C6890i<R> m23034K0(C6890i<? extends T1> c6890i, C6890i<? extends T2> c6890i2, C6890i<? extends T3> c6890i3, C6890i<? extends T4> c6890i4, C6890i<? extends T5> c6890i5, InterfaceC6880s<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC6880s) {
        return C7045t3.m23529a(new C6890i[]{c6890i, c6890i2, c6890i3, c6890i4, c6890i5}, new p(interfaceC6880s));
    }

    /* renamed from: L0 */
    public static <T1, T2, T3, T4, R> C6890i<R> m23036L0(C6890i<? extends T1> c6890i, C6890i<? extends T2> c6890i2, C6890i<? extends T3> c6890i3, C6890i<? extends T4> c6890i4, InterfaceC6879r<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC6879r) {
        return C7045t3.m23529a(new C6890i[]{c6890i, c6890i2, c6890i3, c6890i4}, new o(interfaceC6879r));
    }

    /* renamed from: M0 */
    public static <T1, T2, T3, R> C6890i<R> m23038M0(C6890i<? extends T1> c6890i, C6890i<? extends T2> c6890i2, C6890i<? extends T3> c6890i3, InterfaceC6878q<? super T1, ? super T2, ? super T3, ? extends R> interfaceC6878q) {
        return C7045t3.m23529a(new C6890i[]{c6890i, c6890i2, c6890i3}, new n(interfaceC6878q));
    }

    /* renamed from: N0 */
    public static <T1, T2, R> C6890i<R> m23040N0(C6890i<? extends T1> c6890i, C6890i<? extends T2> c6890i2, InterfaceC6877p<? super T1, ? super T2, ? extends R> interfaceC6877p) {
        return C7045t3.m23529a(new C6890i[]{c6890i, c6890i2}, new m(interfaceC6877p));
    }

    /* renamed from: A0 */
    public final InterfaceC7141m m23064A0(AbstractC7140l<? super T> abstractC7140l) {
        return m23066B0(abstractC7140l, true);
    }

    /* renamed from: s0 */
    public final C6890i<T> m23099s0(long j9, TimeUnit timeUnit) {
        return m23105v0(j9, timeUnit, null, C5930c.m19980a());
    }

    /* renamed from: t0 */
    public final C6890i<T> m23101t0(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        return m23105v0(j9, timeUnit, null, abstractC6889h);
    }

    /* renamed from: C */
    public static <T> C6890i<T> m23020C(Future<? extends T> future) {
        return m23060n(new C6995j3(future, 0L, null));
    }

    /* renamed from: D */
    public static <T> C6890i<T> m23021D(Future<? extends T> future, long j9, TimeUnit timeUnit) {
        if (timeUnit != null) {
            return m23060n(new C6995j3(future, j9, timeUnit));
        }
        throw new NullPointerException("unit is null");
    }

    /* renamed from: E0 */
    public static <T, Resource> C6890i<T> m23024E0(InterfaceCallableC6875n<Resource> interfaceCallableC6875n, InterfaceC6876o<? super Resource, ? extends C6890i<? extends T>> interfaceC6876o, InterfaceC6863b<? super Resource> interfaceC6863b, boolean z9) {
        if (interfaceCallableC6875n == null) {
            throw new NullPointerException("resourceFactory is null");
        }
        if (interfaceC6876o == null) {
            throw new NullPointerException("singleFactory is null");
        }
        if (interfaceC6863b != null) {
            return m23060n(new C7030q3(interfaceCallableC6875n, interfaceC6876o, interfaceC6863b, z9));
        }
        throw new NullPointerException("disposeAction is null");
    }

    /* renamed from: F */
    public static <T> C6890i<T> m23025F(Callable<? extends T> callable) {
        return m23060n(new C6990i3(callable));
    }

    /* renamed from: G */
    public static <T> C6890i<T> m23027G(InterfaceC6863b<InterfaceC7138j<T>> interfaceC6863b) {
        if (interfaceC6863b != null) {
            return m23060n(new SingleFromEmitter(interfaceC6863b));
        }
        throw new NullPointerException("producer is null");
    }

    /* renamed from: G0 */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> C6890i<R> m23028G0(C6890i<? extends T1> c6890i, C6890i<? extends T2> c6890i2, C6890i<? extends T3> c6890i3, C6890i<? extends T4> c6890i4, C6890i<? extends T5> c6890i5, C6890i<? extends T6> c6890i6, C6890i<? extends T7> c6890i7, C6890i<? extends T8> c6890i8, C6890i<? extends T9> c6890i9, InterfaceC6884w<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC6884w) {
        return C7045t3.m23529a(new C6890i[]{c6890i, c6890i2, c6890i3, c6890i4, c6890i5, c6890i6, c6890i7, c6890i8, c6890i9}, new a(interfaceC6884w));
    }

    /* renamed from: H */
    public static <T> C6890i<? extends T>[] m23029H(Iterable<? extends C6890i<? extends T>> iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return (C6890i[]) collection.toArray(new C6890i[collection.size()]);
        }
        C6890i<? extends T>[] c6890iArr = new C6890i[8];
        int i9 = 0;
        for (C6890i<? extends T> c6890i : iterable) {
            if (i9 == c6890iArr.length) {
                C6890i<? extends T>[] c6890iArr2 = new C6890i[(i9 >> 2) + i9];
                System.arraycopy(c6890iArr, 0, c6890iArr2, 0, i9);
                c6890iArr = c6890iArr2;
            }
            c6890iArr[i9] = c6890i;
            i9++;
        }
        if (c6890iArr.length == i9) {
            return c6890iArr;
        }
        C6890i<? extends T>[] c6890iArr3 = new C6890i[i9];
        System.arraycopy(c6890iArr, 0, c6890iArr3, 0, i9);
        return c6890iArr3;
    }

    /* renamed from: H0 */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> C6890i<R> m23030H0(C6890i<? extends T1> c6890i, C6890i<? extends T2> c6890i2, C6890i<? extends T3> c6890i3, C6890i<? extends T4> c6890i4, C6890i<? extends T5> c6890i5, C6890i<? extends T6> c6890i6, C6890i<? extends T7> c6890i7, C6890i<? extends T8> c6890i8, InterfaceC6883v<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC6883v) {
        return C7045t3.m23529a(new C6890i[]{c6890i, c6890i2, c6890i3, c6890i4, c6890i5, c6890i6, c6890i7, c6890i8}, new s(interfaceC6883v));
    }

    /* renamed from: V */
    public static <T> C6890i<T> m23048V(C6890i<? extends C6890i<? extends T>> c6890i) {
        return c6890i instanceof C7135k ? ((C7135k) c6890i).m23785R0(UtilityFunctions.m23672c()) : m23060n(new l());
    }

    /* renamed from: a */
    public static <T> C6842e<T> m23051a(C6890i<T> c6890i) {
        return C6842e.m22556G6(new C7070y3(c6890i.f20787a));
    }

    /* renamed from: n */
    public static <T> C6890i<T> m23060n(t<T> tVar) {
        return new C6890i<>(tVar);
    }

    /* renamed from: o */
    public static <T> C6890i<T> m23061o(Callable<C6890i<T>> callable) {
        return m23060n(new i(callable));
    }

    /* renamed from: y */
    public static <T> C6890i<T> m23062y(Throwable th) {
        return m23060n(new k(th));
    }

    /* renamed from: A */
    public final C6839b m23063A(InterfaceC6876o<? super T, ? extends C6839b> interfaceC6876o) {
        return C6839b.m22454p(new C6976g(this, interfaceC6876o));
    }

    /* renamed from: B0 */
    public final InterfaceC7141m m23066B0(AbstractC7140l<? super T> abstractC7140l, boolean z9) {
        if (z9) {
            try {
                abstractC7140l.onStart();
            } catch (Throwable th) {
                C6847a.m22956e(th);
                try {
                    abstractC7140l.onError(C5874c.m19763Q(th));
                    return C7167e.m23968e();
                } catch (Throwable th2) {
                    C6847a.m22956e(th2);
                    RuntimeException runtimeException = new RuntimeException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                    C5874c.m19763Q(runtimeException);
                    throw runtimeException;
                }
            }
        }
        C5874c.m19766T(this, this.f20787a).call(C7005l3.m23445g(abstractC7140l));
        return C5874c.m19765S(abstractC7140l);
    }

    @InterfaceC2632b
    /* renamed from: C0 */
    public final C6890i<T> m23067C0(AbstractC6889h abstractC6889h) {
        return m23060n(new j(abstractC6889h));
    }

    /* renamed from: J */
    public final <R> C6890i<R> m23068J(C6842e.b<? extends R, ? super T> bVar) {
        return m23060n(new C7005l3(this.f20787a, bVar));
    }

    /* renamed from: K */
    public final <R> C6890i<R> m23069K(InterfaceC6876o<? super T, ? extends R> interfaceC6876o) {
        return m23060n(new C7025p3(this, interfaceC6876o));
    }

    /* renamed from: Z */
    public final C6890i<T> m23072Z(AbstractC6889h abstractC6889h) {
        if (this instanceof C7135k) {
            return ((C7135k) this).m23786S0(abstractC6889h);
        }
        if (abstractC6889h != null) {
            return m23060n(new C7010m3(this.f20787a, abstractC6889h));
        }
        throw new NullPointerException("scheduler is null");
    }

    /* renamed from: a0 */
    public final C6890i<T> m23073a0(C6890i<? extends T> c6890i) {
        return new C6890i<>(C7040s3.m23518k(this, c6890i));
    }

    /* renamed from: b0 */
    public final C6890i<T> m23075b0(InterfaceC6876o<Throwable, ? extends C6890i<? extends T>> interfaceC6876o) {
        return new C6890i<>(C7040s3.m23517g(this, interfaceC6876o));
    }

    @InterfaceC2632b
    /* renamed from: c */
    public final <R> C6890i<R> m23076c(Class<R> cls) {
        return m23069K(new C7035r3(cls));
    }

    /* renamed from: c0 */
    public final C6890i<T> m23077c0(InterfaceC6876o<Throwable, ? extends T> interfaceC6876o) {
        return m23060n(new C7015n3(this.f20787a, interfaceC6876o));
    }

    /* renamed from: i0 */
    public final InterfaceC7141m m23084i0(InterfaceC6848f<? super T> interfaceC6848f) {
        if (interfaceC6848f != null) {
            return m23085j0(new c(interfaceC6848f));
        }
        throw new NullPointerException("observer is null");
    }

    /* renamed from: j0 */
    public final InterfaceC7141m m23085j0(AbstractC7139k<? super T> abstractC7139k) {
        if (abstractC7139k == null) {
            throw new IllegalArgumentException("te is null");
        }
        try {
            C5874c.m19766T(this, this.f20787a).call(abstractC7139k);
            return C5874c.m19765S(abstractC7139k);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            try {
                abstractC7139k.onError(C5874c.m19763Q(th));
                return C7167e.m23965b();
            } catch (Throwable th2) {
                C6847a.m22956e(th2);
                RuntimeException runtimeException = new RuntimeException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                C5874c.m19763Q(runtimeException);
                throw runtimeException;
            }
        }
    }

    /* renamed from: k0 */
    public final InterfaceC7141m m23086k0(AbstractC7140l<? super T> abstractC7140l) {
        if (abstractC7140l == null) {
            throw new IllegalArgumentException("observer can not be null");
        }
        abstractC7140l.onStart();
        return !(abstractC7140l instanceof C5818e) ? m23066B0(new C5818e(abstractC7140l), false) : m23066B0(abstractC7140l, true);
    }

    /* renamed from: m0 */
    public final InterfaceC7141m m23089m0(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<Throwable> interfaceC6863b2) {
        if (interfaceC6863b == null) {
            throw new IllegalArgumentException("onSuccess can not be null");
        }
        if (interfaceC6863b2 != null) {
            return m23085j0(new b(interfaceC6863b2, interfaceC6863b));
        }
        throw new IllegalArgumentException("onError can not be null");
    }

    /* renamed from: n0 */
    public final C6890i<T> m23090n0(AbstractC6889h abstractC6889h) {
        return this instanceof C7135k ? ((C7135k) this).m23786S0(abstractC6889h) : m23060n(new d(abstractC6889h));
    }

    /* renamed from: o0 */
    public final C6890i<T> m23091o0(C6839b c6839b) {
        return m23060n(new C7050u3(this.f20787a, c6839b));
    }

    /* renamed from: p0 */
    public final <E> C6890i<T> m23093p0(C6842e<? extends E> c6842e) {
        return m23060n(new C7055v3(this.f20787a, c6842e));
    }

    /* renamed from: q */
    public final C6890i<T> m23094q(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        return m23060n(new C6965d3(this.f20787a, j9, timeUnit, abstractC6889h));
    }

    /* renamed from: q0 */
    public final <E> C6890i<T> m23095q0(C6890i<? extends E> c6890i) {
        return m23060n(new C7060w3(this.f20787a, c6890i));
    }

    /* renamed from: s */
    public final C6890i<T> m23098s(InterfaceC6862a interfaceC6862a) {
        return m23060n(new C6970e3(this, interfaceC6862a));
    }

    /* renamed from: t */
    public final C6890i<T> m23100t(InterfaceC6863b<Notification<? extends T>> interfaceC6863b) {
        if (interfaceC6863b != null) {
            return m23060n(new C6975f3(this, new g(interfaceC6863b), new h(interfaceC6863b)));
        }
        throw new IllegalArgumentException("onNotification is null");
    }

    /* renamed from: u */
    public final C6890i<T> m23102u(InterfaceC6863b<Throwable> interfaceC6863b) {
        if (interfaceC6863b != null) {
            return m23060n(new C6975f3(this, Actions.m22961a(), new f(interfaceC6863b)));
        }
        throw new IllegalArgumentException("onError is null");
    }

    /* renamed from: v */
    public final C6890i<T> m23104v(InterfaceC6862a interfaceC6862a) {
        return m23060n(new C6980g3(this.f20787a, interfaceC6862a));
    }

    /* renamed from: v0 */
    public final C6890i<T> m23105v0(long j9, TimeUnit timeUnit, C6890i<? extends T> c6890i, AbstractC6889h abstractC6889h) {
        if (c6890i == null) {
            c6890i = m23061o(new e());
        }
        return m23060n(new C7065x3(this.f20787a, j9, timeUnit, abstractC6889h, c6890i.f20787a));
    }

    /* renamed from: w */
    public final C6890i<T> m23106w(InterfaceC6863b<? super T> interfaceC6863b) {
        if (interfaceC6863b != null) {
            return m23060n(new C6975f3(this, interfaceC6863b, Actions.m22961a()));
        }
        throw new IllegalArgumentException("onSuccess is null");
    }

    /* renamed from: x */
    public final C6890i<T> m23108x(InterfaceC6862a interfaceC6862a) {
        return m23060n(new C6985h3(this.f20787a, interfaceC6862a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public final <R> C6890i<R> m23111z(InterfaceC6876o<? super T, ? extends C6890i<? extends R>> interfaceC6876o) {
        return this instanceof C7135k ? ((C7135k) this).m23785R0(interfaceC6876o) : m23048V(m23069K(interfaceC6876o));
    }

    @Deprecated
    public C6890i(C6842e.a<T> aVar) {
        this.f20787a = C5874c.m19754H(new C7000k3(aVar));
    }

    /* renamed from: E */
    public static <T> C6890i<T> m23023E(Future<? extends T> future, AbstractC6889h abstractC6889h) {
        return m23020C(future).m23090n0(abstractC6889h);
    }

    /* renamed from: F0 */
    public static <R> C6890i<R> m23026F0(Iterable<? extends C6890i<?>> iterable, InterfaceC6885x<? extends R> interfaceC6885x) {
        return C7045t3.m23529a(m23029H(iterable), interfaceC6885x);
    }

    /* renamed from: I */
    public static <T> C6890i<T> m23031I(T t9) {
        return C7135k.m23783P0(t9);
    }

    /* renamed from: L */
    public static <T> C6842e<T> m23035L(C6842e<? extends C6890i<? extends T>> c6842e) {
        return m23037M(c6842e, Integer.MAX_VALUE);
    }

    /* renamed from: M */
    public static <T> C6842e<T> m23037M(C6842e<? extends C6890i<? extends T>> c6842e, int i9) {
        return (C6842e<T>) c6842e.m22896o2(UtilityFunctions.m23672c(), false, i9);
    }

    /* renamed from: N */
    public static <T> C6842e<T> m23039N(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2) {
        return C6842e.m22607h3(m23051a(c6890i), m23051a(c6890i2));
    }

    /* renamed from: O */
    public static <T> C6842e<T> m23041O(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3) {
        return C6842e.m22612i3(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3));
    }

    /* renamed from: P */
    public static <T> C6842e<T> m23042P(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4) {
        return C6842e.m22617j3(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4));
    }

    /* renamed from: Q */
    public static <T> C6842e<T> m23043Q(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5) {
        return C6842e.m22621k3(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5));
    }

    /* renamed from: R */
    public static <T> C6842e<T> m23044R(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5, C6890i<? extends T> c6890i6) {
        return C6842e.m22625l3(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5), m23051a(c6890i6));
    }

    /* renamed from: S */
    public static <T> C6842e<T> m23045S(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5, C6890i<? extends T> c6890i6, C6890i<? extends T> c6890i7) {
        return C6842e.m22629m3(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5), m23051a(c6890i6), m23051a(c6890i7));
    }

    /* renamed from: T */
    public static <T> C6842e<T> m23046T(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5, C6890i<? extends T> c6890i6, C6890i<? extends T> c6890i7, C6890i<? extends T> c6890i8) {
        return C6842e.m22633n3(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5), m23051a(c6890i6), m23051a(c6890i7), m23051a(c6890i8));
    }

    /* renamed from: U */
    public static <T> C6842e<T> m23047U(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5, C6890i<? extends T> c6890i6, C6890i<? extends T> c6890i7, C6890i<? extends T> c6890i8, C6890i<? extends T> c6890i9) {
        return C6842e.m22637o3(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5), m23051a(c6890i6), m23051a(c6890i7), m23051a(c6890i8), m23051a(c6890i9));
    }

    /* renamed from: W */
    public static <T> C6842e<T> m23049W(C6842e<? extends C6890i<? extends T>> c6842e) {
        return m23037M(c6842e, Integer.MAX_VALUE);
    }

    /* renamed from: X */
    public static <T> C6842e<T> m23050X(C6842e<? extends C6890i<? extends T>> c6842e, int i9) {
        return (C6842e<T>) c6842e.m22896o2(UtilityFunctions.m23672c(), true, i9);
    }

    /* renamed from: e */
    public static <T> C6842e<T> m23052e(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2) {
        return C6842e.m22652t0(m23051a(c6890i), m23051a(c6890i2));
    }

    /* renamed from: f */
    public static <T> C6842e<T> m23053f(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3) {
        return C6842e.m22655u0(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3));
    }

    /* renamed from: g */
    public static <T> C6842e<T> m23054g(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4) {
        return C6842e.m22658v0(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4));
    }

    /* renamed from: h */
    public static <T> C6842e<T> m23055h(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5) {
        return C6842e.m22661w0(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5));
    }

    /* renamed from: i */
    public static <T> C6842e<T> m23056i(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5, C6890i<? extends T> c6890i6) {
        return C6842e.m22664x0(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5), m23051a(c6890i6));
    }

    /* renamed from: j */
    public static <T> C6842e<T> m23057j(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5, C6890i<? extends T> c6890i6, C6890i<? extends T> c6890i7) {
        return C6842e.m22667y0(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5), m23051a(c6890i6), m23051a(c6890i7));
    }

    /* renamed from: k */
    public static <T> C6842e<T> m23058k(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5, C6890i<? extends T> c6890i6, C6890i<? extends T> c6890i7, C6890i<? extends T> c6890i8) {
        return C6842e.m22669z0(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5), m23051a(c6890i6), m23051a(c6890i7), m23051a(c6890i8));
    }

    /* renamed from: l */
    public static <T> C6842e<T> m23059l(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2, C6890i<? extends T> c6890i3, C6890i<? extends T> c6890i4, C6890i<? extends T> c6890i5, C6890i<? extends T> c6890i6, C6890i<? extends T> c6890i7, C6890i<? extends T> c6890i8, C6890i<? extends T> c6890i9) {
        return C6842e.m22541A0(m23051a(c6890i), m23051a(c6890i2), m23051a(c6890i3), m23051a(c6890i4), m23051a(c6890i5), m23051a(c6890i6), m23051a(c6890i7), m23051a(c6890i8), m23051a(c6890i9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public final <R> C6842e<R> m23065B(InterfaceC6876o<? super T, ? extends C6842e<? extends R>> interfaceC6876o) {
        return C6842e.m22600f3(m23051a(m23069K(interfaceC6876o)));
    }

    /* renamed from: O0 */
    public final <T2, R> C6890i<R> m23070O0(C6890i<? extends T2> c6890i, InterfaceC6877p<? super T, ? super T2, ? extends R> interfaceC6877p) {
        return m23040N0(this, c6890i, interfaceC6877p);
    }

    /* renamed from: Y */
    public final C6842e<T> m23071Y(C6890i<? extends T> c6890i) {
        return m23039N(this, c6890i);
    }

    /* renamed from: b */
    public final C6890i<T> m23074b() {
        return m23112z0().m22833c0(1).m22680B6();
    }

    /* renamed from: d */
    public <R> C6890i<R> m23078d(u<? super T, ? extends R> uVar) {
        return (C6890i) uVar.call(this);
    }

    /* renamed from: d0 */
    public final C6890i<T> m23079d0() {
        return m23112z0().m22674A4().m22680B6();
    }

    /* renamed from: e0 */
    public final C6890i<T> m23080e0(long j9) {
        return m23112z0().m22678B4(j9).m22680B6();
    }

    /* renamed from: f0 */
    public final C6890i<T> m23081f0(InterfaceC6877p<Integer, Throwable, Boolean> interfaceC6877p) {
        return m23112z0().m22683C4(interfaceC6877p).m22680B6();
    }

    /* renamed from: g0 */
    public final C6890i<T> m23082g0(InterfaceC6876o<C6842e<? extends Throwable>, ? extends C6842e<?>> interfaceC6876o) {
        return m23112z0().m22690D4(interfaceC6876o).m22680B6();
    }

    /* renamed from: h0 */
    public final InterfaceC7141m m23083h0() {
        return m23089m0(Actions.m22961a(), Actions.m22962b());
    }

    /* renamed from: l0 */
    public final InterfaceC7141m m23087l0(InterfaceC6863b<? super T> interfaceC6863b) {
        return m23089m0(interfaceC6863b, Actions.m22962b());
    }

    /* renamed from: m */
    public final C6842e<T> m23088m(C6890i<? extends T> c6890i) {
        return m23052e(this, c6890i);
    }

    /* renamed from: p */
    public final C6890i<T> m23092p(long j9, TimeUnit timeUnit) {
        return m23094q(j9, timeUnit, C5930c.m19980a());
    }

    /* renamed from: r */
    public final C6890i<T> m23096r(C6842e<?> c6842e) {
        c6842e.getClass();
        return m23060n(new C7020o3(this, c6842e));
    }

    /* renamed from: u0 */
    public final C6890i<T> m23103u0(long j9, TimeUnit timeUnit, C6890i<? extends T> c6890i) {
        return m23105v0(j9, timeUnit, c6890i, C5930c.m19980a());
    }

    /* renamed from: w0 */
    public final <R> R m23107w0(InterfaceC6876o<? super C6890i<T>, R> interfaceC6876o) {
        return interfaceC6876o.call(this);
    }

    /* renamed from: x0 */
    public final C5995a<T> m23109x0() {
        return C5995a.m20177a(this);
    }

    /* renamed from: y0 */
    public final C6839b m23110y0() {
        return C6839b.m22433K(this);
    }

    /* renamed from: z0 */
    public final C6842e<T> m23112z0() {
        return m23051a(this);
    }

    /* renamed from: r0 */
    public final InterfaceC5814a<T> m23097r0() {
        C2689a c2689aM2234J = C2689a.m2234J(Long.MAX_VALUE);
        m23086k0(c2689aM2234J);
        return c2689aM2234J;
    }
}
