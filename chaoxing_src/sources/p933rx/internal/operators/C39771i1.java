package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39771i1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39645a f144698a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i1$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f144699f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144699f = abstractC39923l2;
        }

        /* renamed from: J */
        public void m161852J() {
            try {
                C39771i1.this.f144698a.call();
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                C33015c.m134136I(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                this.f144699f.onCompleted();
            } finally {
                m161852J();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            try {
                this.f144699f.onError(th2);
            } finally {
                m161852J();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144699f.onNext(t11);
        }
    }

    public C39771i1(InterfaceC39645a interfaceC39645a) {
        if (interfaceC39645a != null) {
            this.f144698a = interfaceC39645a;
            return;
        }
        throw new NullPointerException("Action can not be null");
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161851f = m161851f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161851f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161851f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
