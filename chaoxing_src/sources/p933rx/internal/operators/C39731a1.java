package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorThrowable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39731a1<T, R> implements C39625e.b<R, T> {

    /* renamed from: a */
    public final Class<R> f144396a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.a1$a */
    public static final class a<T, R> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super R> f144397f;

        /* renamed from: g */
        public final Class<R> f144398g;

        /* renamed from: h */
        public boolean f144399h;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144399h) {
                return;
            }
            this.f144397f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144399h) {
                C33015c.m134136I(th2);
            } else {
                this.f144399h = true;
                this.f144397f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                this.f144397f.onNext(this.f144398g.cast(t11));
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th2, t11));
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144397f.setProducer(interfaceC39671g);
        }

        public a(AbstractC39923l<? super R> abstractC39923l, Class<R> cls) {
            this.f144397f = abstractC39923l;
            this.f144398g = cls;
        }
    }

    public C39731a1(Class<R> cls) {
        this.f144396a = cls;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161749f = m161749f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161749f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161749f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, this.f144396a);
        abstractC39923l.m162245l(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
