package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorThrowable;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7056w<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<T> f21942a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, Boolean> f21943b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w$a */
    public static final class a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21944f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, Boolean> f21945g;

        /* renamed from: h */
        public boolean f21946h;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21946h) {
                return;
            }
            this.f21944f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21946h) {
                C5874c.m19755I(th);
            } else {
                this.f21946h = true;
                this.f21944f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                if (this.f21945g.call(t9).booleanValue()) {
                    this.f21944f.onNext(t9);
                } else {
                    m23798E(1L);
                }
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th, t9));
            }
        }

        public a(AbstractC7140l<? super T> abstractC7140l, InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
            this.f21944f = abstractC7140l;
            this.f21945g = interfaceC6876o;
            m23798E(0L);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            super.setProducer(interfaceC6888g);
            this.f21944f.setProducer(interfaceC6888g);
        }
    }

    public C7056w(C6842e<T> c6842e, InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        this.f21942a = c6842e;
        this.f21943b = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23548f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23548f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, this.f21943b);
        abstractC7140l.m23799l(aVar);
        this.f21942a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
