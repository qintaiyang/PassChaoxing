package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7139k;
import p336rx.C6890i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.w3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7060w3<T, U> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i.t<T> f21967a;

    /* renamed from: b */
    public final C6890i<? extends U> f21968b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w3$a */
    public static final class a<T, U> extends AbstractC7139k<T> {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21969b;

        /* renamed from: c */
        public final AtomicBoolean f21970c = new AtomicBoolean();

        /* renamed from: d */
        public final AbstractC7139k<U> f21971d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.w3$a$a, reason: collision with other inner class name */
        public final class C8020a extends AbstractC7139k<U> {
            public C8020a() {
            }

            @Override // p336rx.AbstractC7139k
            /* renamed from: g */
            public void mo20180g(U u9) {
                onError(new CancellationException("Single::takeUntil(Single) - Stream was canceled before emitting a terminal event."));
            }

            @Override // p336rx.AbstractC7139k
            public void onError(Throwable th) {
                a.this.onError(th);
            }
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            if (this.f21970c.compareAndSet(false, true)) {
                unsubscribe();
                this.f21969b.mo20180g(t9);
            }
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            if (!this.f21970c.compareAndSet(false, true)) {
                C5874c.m19755I(th);
            } else {
                unsubscribe();
                this.f21969b.onError(th);
            }
        }

        public a(AbstractC7139k<? super T> abstractC7139k) {
            this.f21969b = abstractC7139k;
            C8020a c8020a = new C8020a();
            this.f21971d = c8020a;
            m23796f(c8020a);
        }
    }

    public C7060w3(C6890i.t<T> tVar, C6890i<? extends U> c6890i) {
        this.f21967a = tVar;
        this.f21968b = c6890i;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23560f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23560f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k);
        abstractC7139k.m23796f(aVar);
        this.f21968b.m23085j0(aVar.f21971d);
        this.f21967a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
