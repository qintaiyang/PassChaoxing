package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.m2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7009m2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final long f21599a;

    /* renamed from: b */
    public final TimeUnit f21600b;

    /* renamed from: c */
    public final AbstractC6889h f21601c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.m2$a */
    public static final class a<T> extends AbstractC7140l<T> implements InterfaceC6862a {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21602f;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21602f.onCompleted();
            unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21602f.onError(th);
            unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21602f.onNext(t9);
        }

        public a(AbstractC7140l<? super T> abstractC7140l) {
            super(abstractC7140l);
            this.f21602f = abstractC7140l;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            onCompleted();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C7009m2(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21599a = j9;
        this.f21600b = timeUnit;
        this.f21601c = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23451f = m23451f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23451f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23451f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21601c.mo19979a();
        abstractC7140l.m23799l(aVarMo19979a);
        a aVar = new a(new C5820g(abstractC7140l));
        aVarMo19979a.schedule(aVar, this.f21599a, this.f21600b);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
