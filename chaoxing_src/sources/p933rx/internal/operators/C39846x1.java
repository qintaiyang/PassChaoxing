package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39846x1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final long f145222a;

    /* renamed from: b */
    public final TimeUnit f145223b;

    /* renamed from: c */
    public final AbstractC39672h f145224c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.x1$a */
    public static final class a<T> extends AbstractC39923l<T> implements InterfaceC39645a {

        /* renamed from: h */
        public static final Object f145225h = new Object();

        /* renamed from: f */
        public final AbstractC39923l<? super T> f145226f;

        /* renamed from: g */
        public final AtomicReference<Object> f145227g = new AtomicReference<>(f145225h);

        /* renamed from: J */
        public final void m162016J() {
            AtomicReference<Object> atomicReference = this.f145227g;
            Object obj = f145225h;
            Object andSet = atomicReference.getAndSet(obj);
            if (andSet != obj) {
                try {
                    this.f145226f.onNext(andSet);
                } catch (Throwable th2) {
                    C39630a.m161403f(th2, this);
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145226f.onError(th2);
            unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145227g.set(t11);
        }

        public a(AbstractC39923l<? super T> abstractC39923l) {
            this.f145226f = abstractC39923l;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162016J();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            m162016J();
            this.f145226f.onCompleted();
            unsubscribe();
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    public C39846x1(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f145222a = j11;
        this.f145223b = timeUnit;
        this.f145224c = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM162015f = m162015f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM162015f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m162015f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32791g c32791g = new C32791g(abstractC39923l);
        AbstractC39672h.a aVarMo135074a = this.f145224c.mo135074a();
        abstractC39923l.m162245l(aVarMo135074a);
        a aVar = new a(c32791g);
        abstractC39923l.m162245l(aVar);
        long j11 = this.f145222a;
        aVarMo135074a.schedulePeriodically(aVar, j11, j11, this.f145223b);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
