package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import p336rx.AbstractC7140l;
import p336rx.C6842e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.n2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7014n2<T, E> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final C6842e<? extends E> f21649a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f21650f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, boolean z9, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l, z9);
            this.f21650f = abstractC7140l2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                this.f21650f.onCompleted();
            } finally {
                this.f21650f.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            try {
                this.f21650f.onError(th);
            } finally {
                this.f21650f.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21650f.onNext(t9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n2$b */
    public class b extends AbstractC7140l<E> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f21652f;

        public b(AbstractC7140l abstractC7140l) {
            this.f21652f = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21652f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21652f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(E e10) {
            onCompleted();
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    public C7014n2(C6842e<? extends E> c6842e) {
        this.f21649a = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23466f = m23466f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23466f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23466f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C5820g c5820g = new C5820g(abstractC7140l, false);
        a aVar = new a(c5820g, false, c5820g);
        b bVar = new b(aVar);
        c5820g.m23799l(aVar);
        c5820g.m23799l(bVar);
        abstractC7140l.m23799l(c5820g);
        this.f21649a.m22711H6(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
