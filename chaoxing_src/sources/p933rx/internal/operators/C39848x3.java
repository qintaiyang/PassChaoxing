package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39848x3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i.t<T> f145240a;

    /* renamed from: b */
    public final long f145241b;

    /* renamed from: c */
    public final TimeUnit f145242c;

    /* renamed from: d */
    public final AbstractC39672h f145243d;

    /* renamed from: e */
    public final C39673i.t<? extends T> f145244e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.x3$a */
    public static final class a<T> extends AbstractC39922k<T> implements InterfaceC39645a {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f145245b;

        /* renamed from: c */
        public final AtomicBoolean f145246c = new AtomicBoolean();

        /* renamed from: d */
        public final C39673i.t<? extends T> f145247d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.x3$a$a, reason: collision with other inner class name */
        public static final class C42309a<T> extends AbstractC39922k<T> {

            /* renamed from: b */
            public final AbstractC39922k<? super T> f145248b;

            @Override // p933rx.AbstractC39922k
            /* renamed from: g */
            public void mo135905g(T t11) {
                this.f145248b.mo135905g(t11);
            }

            @Override // p933rx.AbstractC39922k
            public void onError(Throwable th2) {
                this.f145248b.onError(th2);
            }

            public C42309a(AbstractC39922k<? super T> abstractC39922k) {
                this.f145248b = abstractC39922k;
            }
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            if (this.f145246c.compareAndSet(false, true)) {
                try {
                    this.f145245b.mo135905g(t11);
                } finally {
                    unsubscribe();
                }
            }
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            if (!this.f145246c.compareAndSet(false, true)) {
                C33015c.m134136I(th2);
                return;
            }
            try {
                this.f145245b.onError(th2);
            } finally {
                unsubscribe();
            }
        }

        public a(AbstractC39922k<? super T> abstractC39922k, C39673i.t<? extends T> tVar) {
            this.f145245b = abstractC39922k;
            this.f145247d = tVar;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f145246c.compareAndSet(false, true)) {
                try {
                    C39673i.t<? extends T> tVar = this.f145247d;
                    if (tVar == null) {
                        this.f145245b.onError(new TimeoutException());
                    } else {
                        C42309a c42309a = new C42309a(this.f145245b);
                        this.f145245b.m162242f(c42309a);
                        tVar.call(c42309a);
                    }
                    unsubscribe();
                } catch (Throwable th2) {
                    unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39848x3(C39673i.t<T> tVar, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h, C39673i.t<? extends T> tVar2) {
        this.f145240a = tVar;
        this.f145241b = j11;
        this.f145242c = timeUnit;
        this.f145243d = abstractC39672h;
        this.f145244e = tVar2;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m162025f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m162025f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k, this.f145244e);
        AbstractC39672h.a aVarMo135074a = this.f145243d.mo135074a();
        aVar.m162242f(aVarMo135074a);
        abstractC39922k.m162242f(aVar);
        aVarMo135074a.schedule(aVar, this.f145241b, this.f145242c);
        this.f145240a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
