package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39924m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39841w1<T, U> implements C39625e.b<T, T> {

    /* renamed from: b */
    public static final Object f145172b = new Object();

    /* renamed from: a */
    public final C39625e<U> f145173a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w1$a */
    public class a extends AbstractC39923l<U> {

        /* renamed from: f */
        public final /* synthetic */ AtomicReference f145174f;

        /* renamed from: g */
        public final /* synthetic */ C32791g f145175g;

        /* renamed from: h */
        public final /* synthetic */ AtomicReference f145176h;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            onNext(null);
            this.f145175g.onCompleted();
            ((InterfaceC39924m) this.f145176h.get()).unsubscribe();
        }

        public a(AtomicReference atomicReference, C32791g c32791g, AtomicReference atomicReference2) {
            this.f145174f = atomicReference;
            this.f145175g = c32791g;
            this.f145176h = atomicReference2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145175g.onError(th2);
            ((InterfaceC39924m) this.f145176h.get()).unsubscribe();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.InterfaceC39631f
        public void onNext(U u11) {
            AtomicReference atomicReference = this.f145174f;
            Object obj = C39841w1.f145172b;
            Object andSet = atomicReference.getAndSet(obj);
            if (andSet != obj) {
                this.f145175g.onNext(andSet);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w1$b */
    public class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AtomicReference f145178f;

        /* renamed from: g */
        public final /* synthetic */ C32791g f145179g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC39923l f145180h;

        public b(AtomicReference atomicReference, C32791g c32791g, AbstractC39923l abstractC39923l) {
            this.f145178f = atomicReference;
            this.f145179g = c32791g;
            this.f145180h = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145180h.onNext(null);
            this.f145179g.onCompleted();
            this.f145180h.unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145179g.onError(th2);
            this.f145180h.unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145178f.set(t11);
        }
    }

    public C39841w1(C39625e<U> c39625e) {
        this.f145173a = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161997f = m161997f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161997f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161997f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32791g c32791g = new C32791g(abstractC39923l);
        AtomicReference atomicReference = new AtomicReference(f145172b);
        AtomicReference atomicReference2 = new AtomicReference();
        a aVar = new a(atomicReference, c32791g, atomicReference2);
        b bVar = new b(atomicReference, c32791g, aVar);
        atomicReference2.lazySet(bVar);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.m162245l(aVar);
        this.f145173a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
