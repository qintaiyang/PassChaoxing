package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6988i1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6862a f21474a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i1$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f21475f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21475f = abstractC7140l2;
        }

        /* renamed from: J */
        public void m23406J() {
            try {
                C6988i1.this.f21474a.call();
            } catch (Throwable th) {
                C6847a.m22956e(th);
                C5874c.m19755I(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                this.f21475f.onCompleted();
            } finally {
                m23406J();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            try {
                this.f21475f.onError(th);
            } finally {
                m23406J();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21475f.onNext(t9);
        }
    }

    public C6988i1(InterfaceC6862a interfaceC6862a) {
        if (interfaceC6862a != null) {
            this.f21474a = interfaceC6862a;
            return;
        }
        throw new NullPointerException("Action can not be null");
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23405f = m23405f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23405f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23405f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
