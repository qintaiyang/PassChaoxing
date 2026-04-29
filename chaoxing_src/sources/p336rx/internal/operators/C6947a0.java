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
/* renamed from: rx.internal.operators.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6947a0<T, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<T> f21167a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends R> f21168b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.a0$a */
    public static final class a<T, R> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super R> f21169f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends R> f21170g;

        /* renamed from: h */
        public boolean f21171h;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21171h) {
                return;
            }
            this.f21169f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21171h) {
                C5874c.m19755I(th);
            } else {
                this.f21171h = true;
                this.f21169f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                this.f21169f.onNext(this.f21170g.call(t9));
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th, t9));
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21169f.setProducer(interfaceC6888g);
        }

        public a(AbstractC7140l<? super R> abstractC7140l, InterfaceC6876o<? super T, ? extends R> interfaceC6876o) {
            this.f21169f = abstractC7140l;
            this.f21170g = interfaceC6876o;
        }
    }

    public C6947a0(C6842e<T> c6842e, InterfaceC6876o<? super T, ? extends R> interfaceC6876o) {
        this.f21167a = c6842e;
        this.f21168b = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23302f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23302f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, this.f21168b);
        abstractC7140l.m23799l(aVar);
        this.f21167a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
