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
/* renamed from: rx.internal.operators.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39839w<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<T> f145166a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, Boolean> f145167b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w$a */
    public static final class a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f145168f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, Boolean> f145169g;

        /* renamed from: h */
        public boolean f145170h;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145170h) {
                return;
            }
            this.f145168f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f145170h) {
                C33015c.m134136I(th2);
            } else {
                this.f145170h = true;
                this.f145168f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                if (this.f145169g.call(t11).booleanValue()) {
                    this.f145168f.onNext(t11);
                } else {
                    m162244E(1L);
                }
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th2, t11));
            }
        }

        public a(AbstractC39923l<? super T> abstractC39923l, InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
            this.f145168f = abstractC39923l;
            this.f145169g = interfaceC39659o;
            m162244E(0L);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            super.setProducer(interfaceC39671g);
            this.f145168f.setProducer(interfaceC39671g);
        }
    }

    public C39839w(C39625e<T> c39625e, InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        this.f145166a = c39625e;
        this.f145167b = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161994f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161994f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, this.f145167b);
        abstractC39923l.m162245l(aVar);
        this.f145166a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
