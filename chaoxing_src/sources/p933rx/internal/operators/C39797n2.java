package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.n2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39797n2<T, E> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final C39625e<? extends E> f144873a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f144874f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, boolean z11, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l, z11);
            this.f144874f = abstractC39923l2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                this.f144874f.onCompleted();
            } finally {
                this.f144874f.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            try {
                this.f144874f.onError(th2);
            } finally {
                this.f144874f.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144874f.onNext(t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n2$b */
    public class b extends AbstractC39923l<E> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f144876f;

        public b(AbstractC39923l abstractC39923l) {
            this.f144876f = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144876f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144876f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(E e11) {
            onCompleted();
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    public C39797n2(C39625e<? extends E> c39625e) {
        this.f144873a = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161912f = m161912f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161912f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161912f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32791g c32791g = new C32791g(abstractC39923l, false);
        a aVar = new a(c32791g, false, c32791g);
        b bVar = new b(aVar);
        c32791g.m162245l(aVar);
        c32791g.m162245l(bVar);
        abstractC39923l.m162245l(c32791g);
        this.f144873a.m161157H6(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
