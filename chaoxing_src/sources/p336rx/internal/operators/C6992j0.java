package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6992j0<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final long f21504a;

    /* renamed from: b */
    public final TimeUnit f21505b;

    /* renamed from: c */
    public final AbstractC6889h f21506c;

    /* renamed from: d */
    public final C6842e<T> f21507d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.j0$a */
    public static final class a<T> extends AbstractC7140l<T> implements InterfaceC6862a {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21508f;

        /* renamed from: g */
        public volatile boolean f21509g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                this.f21508f.onCompleted();
            } finally {
                unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            try {
                this.f21508f.onError(th);
            } finally {
                unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21509g) {
                this.f21508f.onNext(t9);
            }
        }

        public a(AbstractC7140l<? super T> abstractC7140l) {
            this.f21508f = abstractC7140l;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f21509g = true;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C6992j0(C6842e<T> c6842e, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21507d = c6842e;
        this.f21504a = j9;
        this.f21505b = timeUnit;
        this.f21506c = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23425f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23425f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21506c.mo19979a();
        a aVar = new a(abstractC7140l);
        aVar.m23799l(aVarMo19979a);
        abstractC7140l.m23799l(aVar);
        aVarMo19979a.schedule(aVar, this.f21504a, this.f21505b);
        this.f21507d.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
