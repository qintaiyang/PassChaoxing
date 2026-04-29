package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorThrowable;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39730a0<T, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<T> f144391a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends R> f144392b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.a0$a */
    public static final class a<T, R> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super R> f144393f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends R> f144394g;

        /* renamed from: h */
        public boolean f144395h;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144395h) {
                return;
            }
            this.f144393f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144395h) {
                C33015c.m134136I(th2);
            } else {
                this.f144395h = true;
                this.f144393f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                this.f144393f.onNext(this.f144394g.call(t11));
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th2, t11));
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144393f.setProducer(interfaceC39671g);
        }

        public a(AbstractC39923l<? super R> abstractC39923l, InterfaceC39659o<? super T, ? extends R> interfaceC39659o) {
            this.f144393f = abstractC39923l;
            this.f144394g = interfaceC39659o;
        }
    }

    public C39730a0(C39625e<T> c39625e, InterfaceC39659o<? super T, ? extends R> interfaceC39659o) {
        this.f144391a = c39625e;
        this.f144392b = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161748f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161748f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, this.f144392b);
        abstractC39923l.m162245l(aVar);
        this.f144391a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
