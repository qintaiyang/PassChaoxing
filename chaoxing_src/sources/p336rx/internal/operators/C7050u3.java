package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7139k;
import p336rx.C6839b;
import p336rx.C6890i;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7050u3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f21901a;

    /* renamed from: b */
    public final C6839b f21902b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u3$a */
    public static final class a<T> extends AbstractC7139k<T> implements InterfaceC6841d {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21903b;

        /* renamed from: c */
        public final AtomicBoolean f21904c = new AtomicBoolean();

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            if (this.f21904c.compareAndSet(false, true)) {
                unsubscribe();
                this.f21903b.mo20180g(t9);
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            onError(new CancellationException("Single::takeUntil(Completable) - Stream was canceled before emitting a terminal event."));
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            if (!this.f21904c.compareAndSet(false, true)) {
                C5874c.m19755I(th);
            } else {
                unsubscribe();
                this.f21903b.onError(th);
            }
        }

        public a(AbstractC7139k<? super T> abstractC7139k) {
            this.f21903b = abstractC7139k;
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            m23796f(interfaceC7141m);
        }
    }

    public C7050u3(C6890i.t<T> tVar, C6839b c6839b) {
        this.f21901a = tVar;
        this.f21902b = c6839b;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23541f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23541f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k);
        abstractC7139k.m23796f(aVar);
        this.f21902b.m22497q0(aVar);
        this.f21901a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
