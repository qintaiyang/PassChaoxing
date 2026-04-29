package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.f2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6974f2<T, U> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final C6842e<U> f21382a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f2$a */
    public class a extends AbstractC7140l<U> {

        /* renamed from: f */
        public final /* synthetic */ AtomicBoolean f21383f;

        /* renamed from: g */
        public final /* synthetic */ C5820g f21384g;

        public a(AtomicBoolean atomicBoolean, C5820g c5820g) {
            this.f21383f = atomicBoolean;
            this.f21384g = c5820g;
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21384g.onError(th);
            this.f21384g.unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(U u9) {
            this.f21383f.set(true);
            unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            unsubscribe();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f2$b */
    public class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AtomicBoolean f21386f;

        /* renamed from: g */
        public final /* synthetic */ C5820g f21387g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC7140l abstractC7140l, AtomicBoolean atomicBoolean, C5820g c5820g) {
            super(abstractC7140l);
            this.f21386f = atomicBoolean;
            this.f21387g = c5820g;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21387g.onCompleted();
            unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21387g.onError(th);
            unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21386f.get()) {
                this.f21387g.onNext(t9);
            } else {
                m23798E(1L);
            }
        }
    }

    public C6974f2(C6842e<U> c6842e) {
        this.f21382a = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23373f = m23373f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23373f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23373f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C5820g c5820g = new C5820g(abstractC7140l);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        a aVar = new a(atomicBoolean, c5820g);
        abstractC7140l.m23799l(aVar);
        this.f21382a.m22711H6(aVar);
        b bVar = new b(abstractC7140l, atomicBoolean, c5820g);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
