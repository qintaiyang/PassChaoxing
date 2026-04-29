package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7139k;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.C6890i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7055v3<T, U> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f21936a;

    /* renamed from: b */
    public final C6842e<? extends U> f21937b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v3$a */
    public static final class a<T, U> extends AbstractC7139k<T> {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21938b;

        /* renamed from: c */
        public final AtomicBoolean f21939c = new AtomicBoolean();

        /* renamed from: d */
        public final AbstractC7140l<U> f21940d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.v3$a$a, reason: collision with other inner class name */
        public final class C8019a extends AbstractC7140l<U> {
            public C8019a() {
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                onError(new CancellationException("Single::takeUntil(Observable) - Stream was canceled before emitting a terminal event."));
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                a.this.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(U u9) {
                onCompleted();
            }
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            if (this.f21939c.compareAndSet(false, true)) {
                unsubscribe();
                this.f21938b.mo20180g(t9);
            }
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            if (!this.f21939c.compareAndSet(false, true)) {
                C5874c.m19755I(th);
            } else {
                unsubscribe();
                this.f21938b.onError(th);
            }
        }

        public a(AbstractC7139k<? super T> abstractC7139k) {
            this.f21938b = abstractC7139k;
            C8019a c8019a = new C8019a();
            this.f21940d = c8019a;
            m23796f(c8019a);
        }
    }

    public C7055v3(C6890i.t<T> tVar, C6842e<? extends U> c6842e) {
        this.f21936a = tVar;
        this.f21937b = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23547f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23547f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k);
        abstractC7139k.m23796f(aVar);
        this.f21937b.m22902p5(aVar.f21940d);
        this.f21936a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
