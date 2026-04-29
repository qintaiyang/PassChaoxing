package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39835v0<T> implements C39625e.b<Boolean, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, Boolean> f145134a;

    /* renamed from: b */
    public final boolean f145135b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v0$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public boolean f145136f;

        /* renamed from: g */
        public boolean f145137g;

        /* renamed from: h */
        public final /* synthetic */ SingleDelayedProducer f145138h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC39923l f145139i;

        public a(SingleDelayedProducer singleDelayedProducer, AbstractC39923l abstractC39923l) {
            this.f145138h = singleDelayedProducer;
            this.f145139i = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145137g) {
                return;
            }
            this.f145137g = true;
            if (this.f145136f) {
                this.f145138h.setValue(Boolean.FALSE);
            } else {
                this.f145138h.setValue(Boolean.valueOf(C39835v0.this.f145135b));
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f145137g) {
                C33015c.m134136I(th2);
            } else {
                this.f145137g = true;
                this.f145139i.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f145137g) {
                return;
            }
            this.f145136f = true;
            try {
                if (C39835v0.this.f145134a.call(t11).booleanValue()) {
                    this.f145137g = true;
                    this.f145138h.setValue(Boolean.valueOf(true ^ C39835v0.this.f145135b));
                    unsubscribe();
                }
            } catch (Throwable th2) {
                C39630a.m161404g(th2, this, t11);
            }
        }
    }

    public C39835v0(InterfaceC39659o<? super T, Boolean> interfaceC39659o, boolean z11) {
        this.f145134a = interfaceC39659o;
        this.f145135b = z11;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161989f = m161989f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161989f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161989f(AbstractC39923l<? super Boolean> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC39923l);
        a aVar = new a(singleDelayedProducer, abstractC39923l);
        abstractC39923l.m162245l(aVar);
        abstractC39923l.setProducer(singleDelayedProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
