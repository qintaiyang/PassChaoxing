package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39922k;
import p933rx.C39622b;
import p933rx.C39673i;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39833u3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39673i.t<T> f145125a;

    /* renamed from: b */
    public final C39622b f145126b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u3$a */
    public static final class a<T> extends AbstractC39922k<T> implements InterfaceC39624d {

        /* renamed from: b */
        public final AbstractC39922k<? super T> f145127b;

        /* renamed from: c */
        public final AtomicBoolean f145128c = new AtomicBoolean();

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            if (this.f145128c.compareAndSet(false, true)) {
                unsubscribe();
                this.f145127b.mo135905g(t11);
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            onError(new CancellationException("Single::takeUntil(Completable) - Stream was canceled before emitting a terminal event."));
        }

        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            if (!this.f145128c.compareAndSet(false, true)) {
                C33015c.m134136I(th2);
            } else {
                unsubscribe();
                this.f145127b.onError(th2);
            }
        }

        public a(AbstractC39922k<? super T> abstractC39922k) {
            this.f145127b = abstractC39922k;
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            m162242f(interfaceC39924m);
        }
    }

    public C39833u3(C39673i.t<T> tVar, C39622b c39622b) {
        this.f145125a = tVar;
        this.f145126b = c39622b;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161987f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161987f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k);
        abstractC39922k.m162242f(aVar);
        this.f145126b.m160943q0(aVar);
        this.f145125a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
