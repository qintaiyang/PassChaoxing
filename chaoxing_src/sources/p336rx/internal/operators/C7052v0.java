package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7052v0<T> implements C6842e.b<Boolean, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, Boolean> f21910a;

    /* renamed from: b */
    public final boolean f21911b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v0$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f21912f;

        /* renamed from: g */
        public boolean f21913g;

        /* renamed from: h */
        public final /* synthetic */ SingleDelayedProducer f21914h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC7140l f21915i;

        public a(SingleDelayedProducer singleDelayedProducer, AbstractC7140l abstractC7140l) {
            this.f21914h = singleDelayedProducer;
            this.f21915i = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21913g) {
                return;
            }
            this.f21913g = true;
            if (this.f21912f) {
                this.f21914h.setValue(Boolean.FALSE);
            } else {
                this.f21914h.setValue(Boolean.valueOf(C7052v0.this.f21911b));
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21913g) {
                C5874c.m19755I(th);
            } else {
                this.f21913g = true;
                this.f21915i.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21913g) {
                return;
            }
            this.f21912f = true;
            try {
                if (C7052v0.this.f21910a.call(t9).booleanValue()) {
                    this.f21913g = true;
                    this.f21914h.setValue(Boolean.valueOf(true ^ C7052v0.this.f21911b));
                    unsubscribe();
                }
            } catch (Throwable th) {
                C6847a.m22958g(th, this, t9);
            }
        }
    }

    public C7052v0(InterfaceC6876o<? super T, Boolean> interfaceC6876o, boolean z9) {
        this.f21910a = interfaceC6876o;
        this.f21911b = z9;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23543f = m23543f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23543f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23543f(AbstractC7140l<? super Boolean> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC7140l);
        a aVar = new a(singleDelayedProducer, abstractC7140l);
        abstractC7140l.m23799l(aVar);
        abstractC7140l.setProducer(singleDelayedProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
