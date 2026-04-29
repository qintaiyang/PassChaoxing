package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7063x1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final long f21998a;

    /* renamed from: b */
    public final TimeUnit f21999b;

    /* renamed from: c */
    public final AbstractC6889h f22000c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.x1$a */
    public static final class a<T> extends AbstractC7140l<T> implements InterfaceC6862a {

        /* renamed from: h */
        public static final Object f22001h = new Object();

        /* renamed from: f */
        public final AbstractC7140l<? super T> f22002f;

        /* renamed from: g */
        public final AtomicReference<Object> f22003g = new AtomicReference<>(f22001h);

        /* renamed from: J */
        public final void m23570J() {
            AtomicReference<Object> atomicReference = this.f22003g;
            Object obj = f22001h;
            Object andSet = atomicReference.getAndSet(obj);
            if (andSet != obj) {
                try {
                    this.f22002f.onNext(andSet);
                } catch (Throwable th) {
                    C6847a.m22957f(th, this);
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22002f.onError(th);
            unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22003g.set(t9);
        }

        public a(AbstractC7140l<? super T> abstractC7140l) {
            this.f22002f = abstractC7140l;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23570J();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            m23570J();
            this.f22002f.onCompleted();
            unsubscribe();
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    public C7063x1(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21998a = j9;
        this.f21999b = timeUnit;
        this.f22000c = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23569f = m23569f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23569f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23569f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C5820g c5820g = new C5820g(abstractC7140l);
        AbstractC6889h.a aVarMo19979a = this.f22000c.mo19979a();
        abstractC7140l.m23799l(aVarMo19979a);
        a aVar = new a(c5820g);
        abstractC7140l.m23799l(aVar);
        long j9 = this.f21998a;
        aVarMo19979a.schedulePeriodically(aVar, j9, j9, this.f21999b);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
