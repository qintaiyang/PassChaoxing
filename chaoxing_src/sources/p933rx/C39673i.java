package p933rx;

import b90.InterfaceC2932b;
import c90.C3167a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32789e;
import e90.InterfaceC32785a;
import f90.C33015c;
import g90.C33322c;
import h90.C33612a;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p933rx.AbstractC39672h;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.Actions;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;
import p933rx.functions.InterfaceC39661q;
import p933rx.functions.InterfaceC39662r;
import p933rx.functions.InterfaceC39663s;
import p933rx.functions.InterfaceC39664t;
import p933rx.functions.InterfaceC39665u;
import p933rx.functions.InterfaceC39666v;
import p933rx.functions.InterfaceC39667w;
import p933rx.functions.InterfaceC39668x;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.internal.operators.C39748d3;
import p933rx.internal.operators.C39753e3;
import p933rx.internal.operators.C39758f3;
import p933rx.internal.operators.C39759g;
import p933rx.internal.operators.C39763g3;
import p933rx.internal.operators.C39768h3;
import p933rx.internal.operators.C39773i3;
import p933rx.internal.operators.C39778j3;
import p933rx.internal.operators.C39783k3;
import p933rx.internal.operators.C39788l3;
import p933rx.internal.operators.C39793m3;
import p933rx.internal.operators.C39798n3;
import p933rx.internal.operators.C39803o3;
import p933rx.internal.operators.C39808p3;
import p933rx.internal.operators.C39813q3;
import p933rx.internal.operators.C39818r3;
import p933rx.internal.operators.C39823s3;
import p933rx.internal.operators.C39828t3;
import p933rx.internal.operators.C39833u3;
import p933rx.internal.operators.C39838v3;
import p933rx.internal.operators.C39843w3;
import p933rx.internal.operators.C39848x3;
import p933rx.internal.operators.C39853y3;
import p933rx.internal.operators.SingleFromEmitter;
import p933rx.internal.util.C39918k;
import p933rx.internal.util.UtilityFunctions;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39673i<T> {

    /* renamed from: a */
    public final t<T> f144011a;

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$a */
    public static class a<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39667w f144012a;

        public a(InterfaceC39667w interfaceC39667w) {
            this.f144012a = interfaceC39667w;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.f144012a.mo161432c(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.i$b */
    public class b extends AbstractC39922k<T> {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39646b f144013b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39646b f144014c;

        public b(InterfaceC39646b interfaceC39646b, InterfaceC39646b interfaceC39646b2) {
            this.f144013b = interfaceC39646b;
            this.f144014c = interfaceC39646b2;
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public final void mo135905g(T t11) {
            try {
                this.f144014c.call(t11);
            } finally {
                unsubscribe();
            }
        }

        @Override // p933rx.AbstractC39922k
        public final void onError(Throwable th2) {
            try {
                this.f144013b.call(th2);
            } finally {
                unsubscribe();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.i$c */
    public class c extends AbstractC39922k<T> {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39631f f144016b;

        public c(InterfaceC39631f interfaceC39631f) {
            this.f144016b = interfaceC39631f;
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            this.f144016b.onNext(t11);
            this.f144016b.onCompleted();
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            this.f144016b.onError(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$d */
    public class d implements t<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h f144018a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.i$d$a */
        public class a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ AbstractC39922k f144020a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC39672h.a f144021b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.i$d$a$a, reason: collision with other inner class name */
            public class C42291a extends AbstractC39922k<T> {
                public C42291a() {
                }

                @Override // p933rx.AbstractC39922k
                /* renamed from: g */
                public void mo135905g(T t11) {
                    try {
                        a.this.f144020a.mo135905g(t11);
                    } finally {
                        a.this.f144021b.unsubscribe();
                    }
                }

                @Override // p933rx.AbstractC39922k
                public void onError(Throwable th2) {
                    try {
                        a.this.f144020a.onError(th2);
                    } finally {
                        a.this.f144021b.unsubscribe();
                    }
                }
            }

            public a(AbstractC39922k abstractC39922k, AbstractC39672h.a aVar) {
                this.f144020a = abstractC39922k;
                this.f144021b = aVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C42291a c42291a = new C42291a();
                this.f144020a.m162242f(c42291a);
                C39673i.this.m161531j0(c42291a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(AbstractC39672h abstractC39672h) {
            this.f144018a = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161559f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161559f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39672h.a aVarMo135074a = this.f144018a.mo135074a();
            abstractC39922k.m162242f(aVarMo135074a);
            aVarMo135074a.schedule(new a(abstractC39922k, aVarMo135074a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$e */
    public class e implements InterfaceCallableC39658n<C39673i<T>> {
        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39673i<T> c39673iCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39673iCall;
        }

        public e() {
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public C39673i<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39673i<T> c39673iM161508y = C39673i.m161508y(new TimeoutException());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39673iM161508y;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$f */
    public class f implements InterfaceC39646b<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f144024a;

        public f(InterfaceC39646b interfaceC39646b) {
            this.f144024a = interfaceC39646b;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161560f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161560f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144024a.call(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$g */
    public class g implements InterfaceC39646b<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f144026a;

        public g(InterfaceC39646b interfaceC39646b) {
            this.f144026a = interfaceC39646b;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public void call(T t11) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144026a.call(Notification.m160859e(t11));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$h */
    public class h implements InterfaceC39646b<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f144028a;

        public h(InterfaceC39646b interfaceC39646b) {
            this.f144028a = interfaceC39646b;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161561f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161561f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144028a.call(Notification.m160858d(th2));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$i */
    public static class i implements t<T> {

        /* renamed from: a */
        public final /* synthetic */ Callable f144030a;

        public i(Callable callable) {
            this.f144030a = callable;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161562f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161562f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ((C39673i) this.f144030a.call()).m161531j0(abstractC39922k);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                abstractC39922k.onError(th2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$j */
    public class j implements t<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h f144031a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.i$j$a */
        public class a extends AbstractC39922k<T> {

            /* renamed from: b */
            public final /* synthetic */ AbstractC39922k f144033b;

            public a(AbstractC39922k abstractC39922k) {
                this.f144033b = abstractC39922k;
            }

            @Override // p933rx.AbstractC39922k
            /* renamed from: g */
            public void mo135905g(T t11) {
                this.f144033b.mo135905g(t11);
            }

            @Override // p933rx.AbstractC39922k
            public void onError(Throwable th2) {
                this.f144033b.onError(th2);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.i$j$b */
        public class b implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ AbstractC39922k f144035a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.i$j$b$a */
            public class a implements InterfaceC39645a {

                /* renamed from: a */
                public final /* synthetic */ AbstractC39672h.a f144037a;

                public a(AbstractC39672h.a aVar) {
                    this.f144037a = aVar;
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        b.this.f144035a.unsubscribe();
                    } finally {
                        this.f144037a.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            public b(AbstractC39922k abstractC39922k) {
                this.f144035a = abstractC39922k;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                AbstractC39672h.a aVarMo135074a = j.this.f144031a.mo135074a();
                aVarMo135074a.schedule(new a(aVarMo135074a));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public j(AbstractC39672h abstractC39672h) {
            this.f144031a = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161563f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161563f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            a aVar = new a(abstractC39922k);
            abstractC39922k.m162242f(C39950e.m162410a(new b(aVar)));
            C39673i.this.m161531j0(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$k */
    public static class k implements t<T> {

        /* renamed from: a */
        public final /* synthetic */ Throwable f144039a;

        public k(Throwable th2) {
            this.f144039a = th2;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161564f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161564f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC39922k.onError(this.f144039a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$l */
    public static class l implements t<T> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.i$l$a */
        public class a extends AbstractC39922k<C39673i<? extends T>> {

            /* renamed from: b */
            public final /* synthetic */ AbstractC39922k f144041b;

            public a(AbstractC39922k abstractC39922k) {
                this.f144041b = abstractC39922k;
            }

            @Override // p933rx.AbstractC39922k
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo135905g(C39673i<? extends T> c39673i) {
                c39673i.m161531j0(this.f144041b);
            }

            @Override // p933rx.AbstractC39922k
            public void onError(Throwable th2) {
                this.f144041b.onError(th2);
            }
        }

        public l() {
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161565f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161565f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            a aVar = new a(abstractC39922k);
            abstractC39922k.m162242f(aVar);
            C39673i.this.m161531j0(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$m */
    public static class m<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39660p f144043a;

        public m(InterfaceC39660p interfaceC39660p) {
            this.f144043a = interfaceC39660p;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.f144043a.mo134209j(objArr[0], objArr[1]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$n */
    public static class n<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39661q f144044a;

        public n(InterfaceC39661q interfaceC39661q) {
            this.f144044a = interfaceC39661q;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.f144044a.mo161433h(objArr[0], objArr[1], objArr[2]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$o */
    public static class o<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39662r f144045a;

        public o(InterfaceC39662r interfaceC39662r) {
            this.f144045a = interfaceC39662r;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.f144045a.mo161434i(objArr[0], objArr[1], objArr[2], objArr[3]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$p */
    public static class p<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39663s f144046a;

        public p(InterfaceC39663s interfaceC39663s) {
            this.f144046a = interfaceC39663s;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.f144046a.mo161435a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$q */
    public static class q<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39664t f144047a;

        public q(InterfaceC39664t interfaceC39664t) {
            this.f144047a = interfaceC39664t;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.f144047a.mo161436e(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$r */
    public static class r<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39665u f144048a;

        public r(InterfaceC39665u interfaceC39665u) {
            this.f144048a = interfaceC39665u;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.f144048a.mo161437d(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.i$s */
    public static class s<R> implements InterfaceC39668x<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39666v f144049a;

        public s(InterfaceC39666v interfaceC39666v) {
            this.f144049a = interfaceC39666v;
        }

        @Override // p933rx.functions.InterfaceC39668x
        public R call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r11 = (R) this.f144049a.mo161438b(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.i$t */
    public interface t<T> extends InterfaceC39646b<AbstractC39922k<? super T>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.i$u */
    public interface u<T, R> extends InterfaceC39659o<C39673i<T>, C39673i<R>> {
    }

    public C39673i(t<T> tVar) {
        this.f144011a = C33015c.m134135H(tVar);
    }

    /* renamed from: D0 */
    public static <T, Resource> C39673i<T> m161468D0(InterfaceCallableC39658n<Resource> interfaceCallableC39658n, InterfaceC39659o<? super Resource, ? extends C39673i<? extends T>> interfaceC39659o, InterfaceC39646b<? super Resource> interfaceC39646b) {
        return m161470E0(interfaceCallableC39658n, interfaceC39659o, interfaceC39646b, false);
    }

    /* renamed from: I0 */
    public static <T1, T2, T3, T4, T5, T6, T7, R> C39673i<R> m161478I0(C39673i<? extends T1> c39673i, C39673i<? extends T2> c39673i2, C39673i<? extends T3> c39673i3, C39673i<? extends T4> c39673i4, C39673i<? extends T5> c39673i5, C39673i<? extends T6> c39673i6, C39673i<? extends T7> c39673i7, InterfaceC39665u<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC39665u) {
        return C39828t3.m161975a(new C39673i[]{c39673i, c39673i2, c39673i3, c39673i4, c39673i5, c39673i6, c39673i7}, new r(interfaceC39665u));
    }

    /* renamed from: J0 */
    public static <T1, T2, T3, T4, T5, T6, R> C39673i<R> m161479J0(C39673i<? extends T1> c39673i, C39673i<? extends T2> c39673i2, C39673i<? extends T3> c39673i3, C39673i<? extends T4> c39673i4, C39673i<? extends T5> c39673i5, C39673i<? extends T6> c39673i6, InterfaceC39664t<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC39664t) {
        return C39828t3.m161975a(new C39673i[]{c39673i, c39673i2, c39673i3, c39673i4, c39673i5, c39673i6}, new q(interfaceC39664t));
    }

    /* renamed from: K0 */
    public static <T1, T2, T3, T4, T5, R> C39673i<R> m161480K0(C39673i<? extends T1> c39673i, C39673i<? extends T2> c39673i2, C39673i<? extends T3> c39673i3, C39673i<? extends T4> c39673i4, C39673i<? extends T5> c39673i5, InterfaceC39663s<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC39663s) {
        return C39828t3.m161975a(new C39673i[]{c39673i, c39673i2, c39673i3, c39673i4, c39673i5}, new p(interfaceC39663s));
    }

    /* renamed from: L0 */
    public static <T1, T2, T3, T4, R> C39673i<R> m161482L0(C39673i<? extends T1> c39673i, C39673i<? extends T2> c39673i2, C39673i<? extends T3> c39673i3, C39673i<? extends T4> c39673i4, InterfaceC39662r<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC39662r) {
        return C39828t3.m161975a(new C39673i[]{c39673i, c39673i2, c39673i3, c39673i4}, new o(interfaceC39662r));
    }

    /* renamed from: M0 */
    public static <T1, T2, T3, R> C39673i<R> m161484M0(C39673i<? extends T1> c39673i, C39673i<? extends T2> c39673i2, C39673i<? extends T3> c39673i3, InterfaceC39661q<? super T1, ? super T2, ? super T3, ? extends R> interfaceC39661q) {
        return C39828t3.m161975a(new C39673i[]{c39673i, c39673i2, c39673i3}, new n(interfaceC39661q));
    }

    /* renamed from: N0 */
    public static <T1, T2, R> C39673i<R> m161486N0(C39673i<? extends T1> c39673i, C39673i<? extends T2> c39673i2, InterfaceC39660p<? super T1, ? super T2, ? extends R> interfaceC39660p) {
        return C39828t3.m161975a(new C39673i[]{c39673i, c39673i2}, new m(interfaceC39660p));
    }

    /* renamed from: A0 */
    public final InterfaceC39924m m161510A0(AbstractC39923l<? super T> abstractC39923l) {
        return m161512B0(abstractC39923l, true);
    }

    /* renamed from: s0 */
    public final C39673i<T> m161545s0(long j11, TimeUnit timeUnit) {
        return m161551v0(j11, timeUnit, null, C33322c.m135075a());
    }

    /* renamed from: t0 */
    public final C39673i<T> m161547t0(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        return m161551v0(j11, timeUnit, null, abstractC39672h);
    }

    /* renamed from: C */
    public static <T> C39673i<T> m161466C(Future<? extends T> future) {
        return m161506n(new C39778j3(future, 0L, null));
    }

    /* renamed from: D */
    public static <T> C39673i<T> m161467D(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        if (timeUnit != null) {
            return m161506n(new C39778j3(future, j11, timeUnit));
        }
        throw new NullPointerException("unit is null");
    }

    /* renamed from: E0 */
    public static <T, Resource> C39673i<T> m161470E0(InterfaceCallableC39658n<Resource> interfaceCallableC39658n, InterfaceC39659o<? super Resource, ? extends C39673i<? extends T>> interfaceC39659o, InterfaceC39646b<? super Resource> interfaceC39646b, boolean z11) {
        if (interfaceCallableC39658n == null) {
            throw new NullPointerException("resourceFactory is null");
        }
        if (interfaceC39659o == null) {
            throw new NullPointerException("singleFactory is null");
        }
        if (interfaceC39646b != null) {
            return m161506n(new C39813q3(interfaceCallableC39658n, interfaceC39659o, interfaceC39646b, z11));
        }
        throw new NullPointerException("disposeAction is null");
    }

    /* renamed from: F */
    public static <T> C39673i<T> m161471F(Callable<? extends T> callable) {
        return m161506n(new C39773i3(callable));
    }

    /* renamed from: G */
    public static <T> C39673i<T> m161473G(InterfaceC39646b<InterfaceC39921j<T>> interfaceC39646b) {
        if (interfaceC39646b != null) {
            return m161506n(new SingleFromEmitter(interfaceC39646b));
        }
        throw new NullPointerException("producer is null");
    }

    /* renamed from: G0 */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> C39673i<R> m161474G0(C39673i<? extends T1> c39673i, C39673i<? extends T2> c39673i2, C39673i<? extends T3> c39673i3, C39673i<? extends T4> c39673i4, C39673i<? extends T5> c39673i5, C39673i<? extends T6> c39673i6, C39673i<? extends T7> c39673i7, C39673i<? extends T8> c39673i8, C39673i<? extends T9> c39673i9, InterfaceC39667w<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC39667w) {
        return C39828t3.m161975a(new C39673i[]{c39673i, c39673i2, c39673i3, c39673i4, c39673i5, c39673i6, c39673i7, c39673i8, c39673i9}, new a(interfaceC39667w));
    }

    /* renamed from: H */
    public static <T> C39673i<? extends T>[] m161475H(Iterable<? extends C39673i<? extends T>> iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return (C39673i[]) collection.toArray(new C39673i[collection.size()]);
        }
        C39673i<? extends T>[] c39673iArr = new C39673i[8];
        int i11 = 0;
        for (C39673i<? extends T> c39673i : iterable) {
            if (i11 == c39673iArr.length) {
                C39673i<? extends T>[] c39673iArr2 = new C39673i[(i11 >> 2) + i11];
                System.arraycopy(c39673iArr, 0, c39673iArr2, 0, i11);
                c39673iArr = c39673iArr2;
            }
            c39673iArr[i11] = c39673i;
            i11++;
        }
        if (c39673iArr.length == i11) {
            return c39673iArr;
        }
        C39673i<? extends T>[] c39673iArr3 = new C39673i[i11];
        System.arraycopy(c39673iArr, 0, c39673iArr3, 0, i11);
        return c39673iArr3;
    }

    /* renamed from: H0 */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> C39673i<R> m161476H0(C39673i<? extends T1> c39673i, C39673i<? extends T2> c39673i2, C39673i<? extends T3> c39673i3, C39673i<? extends T4> c39673i4, C39673i<? extends T5> c39673i5, C39673i<? extends T6> c39673i6, C39673i<? extends T7> c39673i7, C39673i<? extends T8> c39673i8, InterfaceC39666v<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC39666v) {
        return C39828t3.m161975a(new C39673i[]{c39673i, c39673i2, c39673i3, c39673i4, c39673i5, c39673i6, c39673i7, c39673i8}, new s(interfaceC39666v));
    }

    /* renamed from: V */
    public static <T> C39673i<T> m161494V(C39673i<? extends C39673i<? extends T>> c39673i) {
        return c39673i instanceof C39918k ? ((C39918k) c39673i).m162231R0(UtilityFunctions.m162118c()) : m161506n(new l());
    }

    /* renamed from: a */
    public static <T> C39625e<T> m161497a(C39673i<T> c39673i) {
        return C39625e.m161002G6(new C39853y3(c39673i.f144011a));
    }

    /* renamed from: n */
    public static <T> C39673i<T> m161506n(t<T> tVar) {
        return new C39673i<>(tVar);
    }

    /* renamed from: o */
    public static <T> C39673i<T> m161507o(Callable<C39673i<T>> callable) {
        return m161506n(new i(callable));
    }

    /* renamed from: y */
    public static <T> C39673i<T> m161508y(Throwable th2) {
        return m161506n(new k(th2));
    }

    /* renamed from: A */
    public final C39622b m161509A(InterfaceC39659o<? super T, ? extends C39622b> interfaceC39659o) {
        return C39622b.m160900p(new C39759g(this, interfaceC39659o));
    }

    /* renamed from: B0 */
    public final InterfaceC39924m m161512B0(AbstractC39923l<? super T> abstractC39923l, boolean z11) {
        if (z11) {
            try {
                abstractC39923l.onStart();
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                try {
                    abstractC39923l.onError(C33015c.m134144Q(th2));
                    return C39950e.m162414e();
                } catch (Throwable th3) {
                    C39630a.m161402e(th3);
                    RuntimeException runtimeException = new RuntimeException("Error occurred attempting to subscribe [" + th2.getMessage() + "] and then again while trying to pass to onError.", th3);
                    C33015c.m134144Q(runtimeException);
                    throw runtimeException;
                }
            }
        }
        C33015c.m134147T(this, this.f144011a).call(C39788l3.m161891g(abstractC39923l));
        return C33015c.m134146S(abstractC39923l);
    }

    @InterfaceC2932b
    /* renamed from: C0 */
    public final C39673i<T> m161513C0(AbstractC39672h abstractC39672h) {
        return m161506n(new j(abstractC39672h));
    }

    /* renamed from: J */
    public final <R> C39673i<R> m161514J(C39625e.b<? extends R, ? super T> bVar) {
        return m161506n(new C39788l3(this.f144011a, bVar));
    }

    /* renamed from: K */
    public final <R> C39673i<R> m161515K(InterfaceC39659o<? super T, ? extends R> interfaceC39659o) {
        return m161506n(new C39808p3(this, interfaceC39659o));
    }

    /* renamed from: Z */
    public final C39673i<T> m161518Z(AbstractC39672h abstractC39672h) {
        if (this instanceof C39918k) {
            return ((C39918k) this).m162232S0(abstractC39672h);
        }
        if (abstractC39672h != null) {
            return m161506n(new C39793m3(this.f144011a, abstractC39672h));
        }
        throw new NullPointerException("scheduler is null");
    }

    /* renamed from: a0 */
    public final C39673i<T> m161519a0(C39673i<? extends T> c39673i) {
        return new C39673i<>(C39823s3.m161964k(this, c39673i));
    }

    /* renamed from: b0 */
    public final C39673i<T> m161521b0(InterfaceC39659o<Throwable, ? extends C39673i<? extends T>> interfaceC39659o) {
        return new C39673i<>(C39823s3.m161963g(this, interfaceC39659o));
    }

    @InterfaceC2932b
    /* renamed from: c */
    public final <R> C39673i<R> m161522c(Class<R> cls) {
        return m161515K(new C39818r3(cls));
    }

    /* renamed from: c0 */
    public final C39673i<T> m161523c0(InterfaceC39659o<Throwable, ? extends T> interfaceC39659o) {
        return m161506n(new C39798n3(this.f144011a, interfaceC39659o));
    }

    /* renamed from: i0 */
    public final InterfaceC39924m m161530i0(InterfaceC39631f<? super T> interfaceC39631f) {
        if (interfaceC39631f != null) {
            return m161531j0(new c(interfaceC39631f));
        }
        throw new NullPointerException("observer is null");
    }

    /* renamed from: j0 */
    public final InterfaceC39924m m161531j0(AbstractC39922k<? super T> abstractC39922k) {
        if (abstractC39922k == null) {
            throw new IllegalArgumentException("te is null");
        }
        try {
            C33015c.m134147T(this, this.f144011a).call(abstractC39922k);
            return C33015c.m134146S(abstractC39922k);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            try {
                abstractC39922k.onError(C33015c.m134144Q(th2));
                return C39950e.m162411b();
            } catch (Throwable th3) {
                C39630a.m161402e(th3);
                RuntimeException runtimeException = new RuntimeException("Error occurred attempting to subscribe [" + th2.getMessage() + "] and then again while trying to pass to onError.", th3);
                C33015c.m134144Q(runtimeException);
                throw runtimeException;
            }
        }
    }

    /* renamed from: k0 */
    public final InterfaceC39924m m161532k0(AbstractC39923l<? super T> abstractC39923l) {
        if (abstractC39923l == null) {
            throw new IllegalArgumentException("observer can not be null");
        }
        abstractC39923l.onStart();
        return !(abstractC39923l instanceof C32789e) ? m161512B0(new C32789e(abstractC39923l), false) : m161512B0(abstractC39923l, true);
    }

    /* renamed from: m0 */
    public final InterfaceC39924m m161535m0(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<Throwable> interfaceC39646b2) {
        if (interfaceC39646b == null) {
            throw new IllegalArgumentException("onSuccess can not be null");
        }
        if (interfaceC39646b2 != null) {
            return m161531j0(new b(interfaceC39646b2, interfaceC39646b));
        }
        throw new IllegalArgumentException("onError can not be null");
    }

    /* renamed from: n0 */
    public final C39673i<T> m161536n0(AbstractC39672h abstractC39672h) {
        return this instanceof C39918k ? ((C39918k) this).m162232S0(abstractC39672h) : m161506n(new d(abstractC39672h));
    }

    /* renamed from: o0 */
    public final C39673i<T> m161537o0(C39622b c39622b) {
        return m161506n(new C39833u3(this.f144011a, c39622b));
    }

    /* renamed from: p0 */
    public final <E> C39673i<T> m161539p0(C39625e<? extends E> c39625e) {
        return m161506n(new C39838v3(this.f144011a, c39625e));
    }

    /* renamed from: q */
    public final C39673i<T> m161540q(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        return m161506n(new C39748d3(this.f144011a, j11, timeUnit, abstractC39672h));
    }

    /* renamed from: q0 */
    public final <E> C39673i<T> m161541q0(C39673i<? extends E> c39673i) {
        return m161506n(new C39843w3(this.f144011a, c39673i));
    }

    /* renamed from: s */
    public final C39673i<T> m161544s(InterfaceC39645a interfaceC39645a) {
        return m161506n(new C39753e3(this, interfaceC39645a));
    }

    /* renamed from: t */
    public final C39673i<T> m161546t(InterfaceC39646b<Notification<? extends T>> interfaceC39646b) {
        if (interfaceC39646b != null) {
            return m161506n(new C39758f3(this, new g(interfaceC39646b), new h(interfaceC39646b)));
        }
        throw new IllegalArgumentException("onNotification is null");
    }

    /* renamed from: u */
    public final C39673i<T> m161548u(InterfaceC39646b<Throwable> interfaceC39646b) {
        if (interfaceC39646b != null) {
            return m161506n(new C39758f3(this, Actions.m161407a(), new f(interfaceC39646b)));
        }
        throw new IllegalArgumentException("onError is null");
    }

    /* renamed from: v */
    public final C39673i<T> m161550v(InterfaceC39645a interfaceC39645a) {
        return m161506n(new C39763g3(this.f144011a, interfaceC39645a));
    }

    /* renamed from: v0 */
    public final C39673i<T> m161551v0(long j11, TimeUnit timeUnit, C39673i<? extends T> c39673i, AbstractC39672h abstractC39672h) {
        if (c39673i == null) {
            c39673i = m161507o(new e());
        }
        return m161506n(new C39848x3(this.f144011a, j11, timeUnit, abstractC39672h, c39673i.f144011a));
    }

    /* renamed from: w */
    public final C39673i<T> m161552w(InterfaceC39646b<? super T> interfaceC39646b) {
        if (interfaceC39646b != null) {
            return m161506n(new C39758f3(this, interfaceC39646b, Actions.m161407a()));
        }
        throw new IllegalArgumentException("onSuccess is null");
    }

    /* renamed from: x */
    public final C39673i<T> m161554x(InterfaceC39645a interfaceC39645a) {
        return m161506n(new C39768h3(this.f144011a, interfaceC39645a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public final <R> C39673i<R> m161557z(InterfaceC39659o<? super T, ? extends C39673i<? extends R>> interfaceC39659o) {
        return this instanceof C39918k ? ((C39918k) this).m162231R0(interfaceC39659o) : m161494V(m161515K(interfaceC39659o));
    }

    @Deprecated
    public C39673i(C39625e.a<T> aVar) {
        this.f144011a = C33015c.m134135H(new C39783k3(aVar));
    }

    /* renamed from: E */
    public static <T> C39673i<T> m161469E(Future<? extends T> future, AbstractC39672h abstractC39672h) {
        return m161466C(future).m161536n0(abstractC39672h);
    }

    /* renamed from: F0 */
    public static <R> C39673i<R> m161472F0(Iterable<? extends C39673i<?>> iterable, InterfaceC39668x<? extends R> interfaceC39668x) {
        return C39828t3.m161975a(m161475H(iterable), interfaceC39668x);
    }

    /* renamed from: I */
    public static <T> C39673i<T> m161477I(T t11) {
        return C39918k.m162229P0(t11);
    }

    /* renamed from: L */
    public static <T> C39625e<T> m161481L(C39625e<? extends C39673i<? extends T>> c39625e) {
        return m161483M(c39625e, Integer.MAX_VALUE);
    }

    /* renamed from: M */
    public static <T> C39625e<T> m161483M(C39625e<? extends C39673i<? extends T>> c39625e, int i11) {
        return (C39625e<T>) c39625e.m161342o2(UtilityFunctions.m162118c(), false, i11);
    }

    /* renamed from: N */
    public static <T> C39625e<T> m161485N(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2) {
        return C39625e.m161053h3(m161497a(c39673i), m161497a(c39673i2));
    }

    /* renamed from: O */
    public static <T> C39625e<T> m161487O(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3) {
        return C39625e.m161058i3(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3));
    }

    /* renamed from: P */
    public static <T> C39625e<T> m161488P(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4) {
        return C39625e.m161063j3(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4));
    }

    /* renamed from: Q */
    public static <T> C39625e<T> m161489Q(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5) {
        return C39625e.m161067k3(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5));
    }

    /* renamed from: R */
    public static <T> C39625e<T> m161490R(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5, C39673i<? extends T> c39673i6) {
        return C39625e.m161071l3(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5), m161497a(c39673i6));
    }

    /* renamed from: S */
    public static <T> C39625e<T> m161491S(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5, C39673i<? extends T> c39673i6, C39673i<? extends T> c39673i7) {
        return C39625e.m161075m3(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5), m161497a(c39673i6), m161497a(c39673i7));
    }

    /* renamed from: T */
    public static <T> C39625e<T> m161492T(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5, C39673i<? extends T> c39673i6, C39673i<? extends T> c39673i7, C39673i<? extends T> c39673i8) {
        return C39625e.m161079n3(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5), m161497a(c39673i6), m161497a(c39673i7), m161497a(c39673i8));
    }

    /* renamed from: U */
    public static <T> C39625e<T> m161493U(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5, C39673i<? extends T> c39673i6, C39673i<? extends T> c39673i7, C39673i<? extends T> c39673i8, C39673i<? extends T> c39673i9) {
        return C39625e.m161083o3(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5), m161497a(c39673i6), m161497a(c39673i7), m161497a(c39673i8), m161497a(c39673i9));
    }

    /* renamed from: W */
    public static <T> C39625e<T> m161495W(C39625e<? extends C39673i<? extends T>> c39625e) {
        return m161483M(c39625e, Integer.MAX_VALUE);
    }

    /* renamed from: X */
    public static <T> C39625e<T> m161496X(C39625e<? extends C39673i<? extends T>> c39625e, int i11) {
        return (C39625e<T>) c39625e.m161342o2(UtilityFunctions.m162118c(), true, i11);
    }

    /* renamed from: e */
    public static <T> C39625e<T> m161498e(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2) {
        return C39625e.m161098t0(m161497a(c39673i), m161497a(c39673i2));
    }

    /* renamed from: f */
    public static <T> C39625e<T> m161499f(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3) {
        return C39625e.m161101u0(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3));
    }

    /* renamed from: g */
    public static <T> C39625e<T> m161500g(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4) {
        return C39625e.m161104v0(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4));
    }

    /* renamed from: h */
    public static <T> C39625e<T> m161501h(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5) {
        return C39625e.m161107w0(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5));
    }

    /* renamed from: i */
    public static <T> C39625e<T> m161502i(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5, C39673i<? extends T> c39673i6) {
        return C39625e.m161110x0(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5), m161497a(c39673i6));
    }

    /* renamed from: j */
    public static <T> C39625e<T> m161503j(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5, C39673i<? extends T> c39673i6, C39673i<? extends T> c39673i7) {
        return C39625e.m161113y0(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5), m161497a(c39673i6), m161497a(c39673i7));
    }

    /* renamed from: k */
    public static <T> C39625e<T> m161504k(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5, C39673i<? extends T> c39673i6, C39673i<? extends T> c39673i7, C39673i<? extends T> c39673i8) {
        return C39625e.m161115z0(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5), m161497a(c39673i6), m161497a(c39673i7), m161497a(c39673i8));
    }

    /* renamed from: l */
    public static <T> C39625e<T> m161505l(C39673i<? extends T> c39673i, C39673i<? extends T> c39673i2, C39673i<? extends T> c39673i3, C39673i<? extends T> c39673i4, C39673i<? extends T> c39673i5, C39673i<? extends T> c39673i6, C39673i<? extends T> c39673i7, C39673i<? extends T> c39673i8, C39673i<? extends T> c39673i9) {
        return C39625e.m160987A0(m161497a(c39673i), m161497a(c39673i2), m161497a(c39673i3), m161497a(c39673i4), m161497a(c39673i5), m161497a(c39673i6), m161497a(c39673i7), m161497a(c39673i8), m161497a(c39673i9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public final <R> C39625e<R> m161511B(InterfaceC39659o<? super T, ? extends C39625e<? extends R>> interfaceC39659o) {
        return C39625e.m161046f3(m161497a(m161515K(interfaceC39659o)));
    }

    /* renamed from: O0 */
    public final <T2, R> C39673i<R> m161516O0(C39673i<? extends T2> c39673i, InterfaceC39660p<? super T, ? super T2, ? extends R> interfaceC39660p) {
        return m161486N0(this, c39673i, interfaceC39660p);
    }

    /* renamed from: Y */
    public final C39625e<T> m161517Y(C39673i<? extends T> c39673i) {
        return m161485N(this, c39673i);
    }

    /* renamed from: b */
    public final C39673i<T> m161520b() {
        return m161558z0().m161279c0(1).m161126B6();
    }

    /* renamed from: d */
    public <R> C39673i<R> m161524d(u<? super T, ? extends R> uVar) {
        return (C39673i) uVar.call(this);
    }

    /* renamed from: d0 */
    public final C39673i<T> m161525d0() {
        return m161558z0().m161120A4().m161126B6();
    }

    /* renamed from: e0 */
    public final C39673i<T> m161526e0(long j11) {
        return m161558z0().m161124B4(j11).m161126B6();
    }

    /* renamed from: f0 */
    public final C39673i<T> m161527f0(InterfaceC39660p<Integer, Throwable, Boolean> interfaceC39660p) {
        return m161558z0().m161129C4(interfaceC39660p).m161126B6();
    }

    /* renamed from: g0 */
    public final C39673i<T> m161528g0(InterfaceC39659o<C39625e<? extends Throwable>, ? extends C39625e<?>> interfaceC39659o) {
        return m161558z0().m161136D4(interfaceC39659o).m161126B6();
    }

    /* renamed from: h0 */
    public final InterfaceC39924m m161529h0() {
        return m161535m0(Actions.m161407a(), Actions.m161408b());
    }

    /* renamed from: l0 */
    public final InterfaceC39924m m161533l0(InterfaceC39646b<? super T> interfaceC39646b) {
        return m161535m0(interfaceC39646b, Actions.m161408b());
    }

    /* renamed from: m */
    public final C39625e<T> m161534m(C39673i<? extends T> c39673i) {
        return m161498e(this, c39673i);
    }

    /* renamed from: p */
    public final C39673i<T> m161538p(long j11, TimeUnit timeUnit) {
        return m161540q(j11, timeUnit, C33322c.m135075a());
    }

    /* renamed from: r */
    public final C39673i<T> m161542r(C39625e<?> c39625e) {
        c39625e.getClass();
        return m161506n(new C39803o3(this, c39625e));
    }

    /* renamed from: u0 */
    public final C39673i<T> m161549u0(long j11, TimeUnit timeUnit, C39673i<? extends T> c39673i) {
        return m161551v0(j11, timeUnit, c39673i, C33322c.m135075a());
    }

    /* renamed from: w0 */
    public final <R> R m161553w0(InterfaceC39659o<? super C39673i<T>, R> interfaceC39659o) {
        return interfaceC39659o.call(this);
    }

    /* renamed from: x0 */
    public final C33612a<T> m161555x0() {
        return C33612a.m135902a(this);
    }

    /* renamed from: y0 */
    public final C39622b m161556y0() {
        return C39622b.m160879K(this);
    }

    /* renamed from: z0 */
    public final C39625e<T> m161558z0() {
        return m161497a(this);
    }

    /* renamed from: r0 */
    public final InterfaceC32785a<T> m161543r0() {
        C3167a c3167aM5353J = C3167a.m5353J(Long.MAX_VALUE);
        m161532k0(c3167aM5353J);
        return c3167aM5353J;
    }
}
