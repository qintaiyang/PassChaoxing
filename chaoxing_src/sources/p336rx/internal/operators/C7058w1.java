package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC7141m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7058w1<T, U> implements C6842e.b<T, T> {

    /* renamed from: b */
    public static final Object f21948b = new Object();

    /* renamed from: a */
    public final C6842e<U> f21949a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w1$a */
    public class a extends AbstractC7140l<U> {

        /* renamed from: f */
        public final /* synthetic */ AtomicReference f21950f;

        /* renamed from: g */
        public final /* synthetic */ C5820g f21951g;

        /* renamed from: h */
        public final /* synthetic */ AtomicReference f21952h;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            onNext(null);
            this.f21951g.onCompleted();
            ((InterfaceC7141m) this.f21952h.get()).unsubscribe();
        }

        public a(AtomicReference atomicReference, C5820g c5820g, AtomicReference atomicReference2) {
            this.f21950f = atomicReference;
            this.f21951g = c5820g;
            this.f21952h = atomicReference2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21951g.onError(th);
            ((InterfaceC7141m) this.f21952h.get()).unsubscribe();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.InterfaceC6848f
        public void onNext(U u9) {
            AtomicReference atomicReference = this.f21950f;
            Object obj = C7058w1.f21948b;
            Object andSet = atomicReference.getAndSet(obj);
            if (andSet != obj) {
                this.f21951g.onNext(andSet);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w1$b */
    public class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AtomicReference f21954f;

        /* renamed from: g */
        public final /* synthetic */ C5820g f21955g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f21956h;

        public b(AtomicReference atomicReference, C5820g c5820g, AbstractC7140l abstractC7140l) {
            this.f21954f = atomicReference;
            this.f21955g = c5820g;
            this.f21956h = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21956h.onNext(null);
            this.f21955g.onCompleted();
            this.f21956h.unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21955g.onError(th);
            this.f21956h.unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21954f.set(t9);
        }
    }

    public C7058w1(C6842e<U> c6842e) {
        this.f21949a = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23551f = m23551f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23551f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23551f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C5820g c5820g = new C5820g(abstractC7140l);
        AtomicReference atomicReference = new AtomicReference(f21948b);
        AtomicReference atomicReference2 = new AtomicReference();
        a aVar = new a(atomicReference, c5820g, atomicReference2);
        b bVar = new b(atomicReference, c5820g, aVar);
        atomicReference2.lazySet(bVar);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.m23799l(aVar);
        this.f21949a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
