package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.operators.C39741c1;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39736b1<T, U> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, ? extends C39625e<U>> f144421a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b1$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final C39741c1.b<T> f144422f;

        /* renamed from: g */
        public final AbstractC39923l<?> f144423g;

        /* renamed from: h */
        public final /* synthetic */ C32791g f144424h;

        /* renamed from: i */
        public final /* synthetic */ C39949d f144425i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.b1$a$a, reason: collision with other inner class name */
        public class C42292a extends AbstractC39923l<U> {

            /* renamed from: f */
            public final /* synthetic */ int f144427f;

            public C42292a(int i11) {
                this.f144427f = i11;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                a aVar = a.this;
                aVar.f144422f.m161769b(this.f144427f, aVar.f144424h, aVar.f144423g);
                unsubscribe();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                a.this.f144423g.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(U u11) {
                onCompleted();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, C32791g c32791g, C39949d c39949d) {
            super(abstractC39923l);
            this.f144424h = c32791g;
            this.f144425i = c39949d;
            this.f144422f = new C39741c1.b<>();
            this.f144423g = this;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144422f.m161770c(this.f144424h, this);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144424h.onError(th2);
            unsubscribe();
            this.f144422f.m161768a();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                C39625e<U> c39625eCall = C39736b1.this.f144421a.call(t11);
                C42292a c42292a = new C42292a(this.f144422f.m161771d(t11));
                this.f144425i.m162409b(c42292a);
                c39625eCall.m161157H6(c42292a);
            } catch (Throwable th2) {
                C39630a.m161403f(th2, this);
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    public C39736b1(InterfaceC39659o<? super T, ? extends C39625e<U>> interfaceC39659o) {
        this.f144421a = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161757f = m161757f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161757f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161757f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32791g c32791g = new C32791g(abstractC39923l);
        C39949d c39949d = new C39949d();
        abstractC39923l.m162245l(c39949d);
        a aVar = new a(abstractC39923l, c32791g, c39949d);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
