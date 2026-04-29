package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39922k;
import p933rx.C39673i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.w3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39843w3<T, U> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i.t<T> f145191a;

    /* renamed from: b */
    public final C39673i<? extends U> f145192b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w3$a */
    public static final class a<T, U> extends AbstractC39922k<T> {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f145193b;

        /* renamed from: c */
        public final AtomicBoolean f145194c = new AtomicBoolean();

        /* renamed from: d */
        public final AbstractC39922k<U> f145195d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.w3$a$a, reason: collision with other inner class name */
        public final class C42308a extends AbstractC39922k<U> {
            public C42308a() {
            }

            @Override // p933rx.AbstractC39922k
            /* renamed from: g */
            public void mo135905g(U u11) {
                onError(new CancellationException("Single::takeUntil(Single) - Stream was canceled before emitting a terminal event."));
            }

            @Override // p933rx.AbstractC39922k
            public void onError(Throwable th2) {
                a.this.onError(th2);
            }
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            if (this.f145194c.compareAndSet(false, true)) {
                unsubscribe();
                this.f145193b.mo135905g(t11);
            }
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            if (!this.f145194c.compareAndSet(false, true)) {
                C33015c.m134136I(th2);
            } else {
                unsubscribe();
                this.f145193b.onError(th2);
            }
        }

        public a(AbstractC39922k<? super T> abstractC39922k) {
            this.f145193b = abstractC39922k;
            C42308a c42308a = new C42308a();
            this.f145195d = c42308a;
            m162242f(c42308a);
        }
    }

    public C39843w3(C39673i.t<T> tVar, C39673i<? extends U> c39673i) {
        this.f145191a = tVar;
        this.f145192b = c39673i;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m162006f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m162006f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k);
        abstractC39922k.m162242f(aVar);
        this.f145192b.m161531j0(aVar.f145195d);
        this.f145191a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
