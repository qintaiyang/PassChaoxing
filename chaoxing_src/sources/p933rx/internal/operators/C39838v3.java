package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39922k;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.C39673i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39838v3<T, U> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i.t<T> f145160a;

    /* renamed from: b */
    public final C39625e<? extends U> f145161b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v3$a */
    public static final class a<T, U> extends AbstractC39922k<T> {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f145162b;

        /* renamed from: c */
        public final AtomicBoolean f145163c = new AtomicBoolean();

        /* renamed from: d */
        public final AbstractC39923l<U> f145164d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.v3$a$a, reason: collision with other inner class name */
        public final class C42307a extends AbstractC39923l<U> {
            public C42307a() {
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                onError(new CancellationException("Single::takeUntil(Observable) - Stream was canceled before emitting a terminal event."));
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                a.this.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(U u11) {
                onCompleted();
            }
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            if (this.f145163c.compareAndSet(false, true)) {
                unsubscribe();
                this.f145162b.mo135905g(t11);
            }
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            if (!this.f145163c.compareAndSet(false, true)) {
                C33015c.m134136I(th2);
            } else {
                unsubscribe();
                this.f145162b.onError(th2);
            }
        }

        public a(AbstractC39922k<? super T> abstractC39922k) {
            this.f145162b = abstractC39922k;
            C42307a c42307a = new C42307a();
            this.f145164d = c42307a;
            m162242f(c42307a);
        }
    }

    public C39838v3(C39673i.t<T> tVar, C39625e<? extends U> c39625e) {
        this.f145160a = tVar;
        this.f145161b = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161993f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161993f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k);
        abstractC39922k.m162242f(aVar);
        this.f145161b.m161348p5(aVar.f145164d);
        this.f145160a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
