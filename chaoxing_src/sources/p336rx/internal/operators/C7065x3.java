package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7065x3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f22016a;

    /* renamed from: b */
    public final long f22017b;

    /* renamed from: c */
    public final TimeUnit f22018c;

    /* renamed from: d */
    public final AbstractC6889h f22019d;

    /* renamed from: e */
    public final C6890i.t<? extends T> f22020e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.x3$a */
    public static final class a<T> extends AbstractC7139k<T> implements InterfaceC6862a {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f22021b;

        /* renamed from: c */
        public final AtomicBoolean f22022c = new AtomicBoolean();

        /* renamed from: d */
        public final C6890i.t<? extends T> f22023d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.x3$a$a, reason: collision with other inner class name */
        public static final class C8021a<T> extends AbstractC7139k<T> {

            /* renamed from: b */
            public final AbstractC7139k<? super T> f22024b;

            @Override // p336rx.AbstractC7139k
            /* renamed from: g */
            public void mo20180g(T t9) {
                this.f22024b.mo20180g(t9);
            }

            @Override // p336rx.AbstractC7139k
            public void onError(Throwable th) {
                this.f22024b.onError(th);
            }

            public C8021a(AbstractC7139k<? super T> abstractC7139k) {
                this.f22024b = abstractC7139k;
            }
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            if (this.f22022c.compareAndSet(false, true)) {
                try {
                    this.f22021b.mo20180g(t9);
                } finally {
                    unsubscribe();
                }
            }
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            if (!this.f22022c.compareAndSet(false, true)) {
                C5874c.m19755I(th);
                return;
            }
            try {
                this.f22021b.onError(th);
            } finally {
                unsubscribe();
            }
        }

        public a(AbstractC7139k<? super T> abstractC7139k, C6890i.t<? extends T> tVar) {
            this.f22021b = abstractC7139k;
            this.f22023d = tVar;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f22022c.compareAndSet(false, true)) {
                try {
                    C6890i.t<? extends T> tVar = this.f22023d;
                    if (tVar == null) {
                        this.f22021b.onError(new TimeoutException());
                    } else {
                        C8021a c8021a = new C8021a(this.f22021b);
                        this.f22021b.m23796f(c8021a);
                        tVar.call(c8021a);
                    }
                    unsubscribe();
                } catch (Throwable th) {
                    unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C7065x3(C6890i.t<T> tVar, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h, C6890i.t<? extends T> tVar2) {
        this.f22016a = tVar;
        this.f22017b = j9;
        this.f22018c = timeUnit;
        this.f22019d = abstractC6889h;
        this.f22020e = tVar2;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23579f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23579f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k, this.f22020e);
        AbstractC6889h.a aVarMo19979a = this.f22019d.mo19979a();
        aVar.m23796f(aVarMo19979a);
        abstractC7139k.m23796f(aVar);
        aVarMo19979a.schedule(aVar, this.f22017b, this.f22018c);
        this.f22016a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
