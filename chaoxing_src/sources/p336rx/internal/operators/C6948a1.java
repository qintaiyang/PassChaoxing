package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorThrowable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6948a1<T, R> implements C6842e.b<R, T> {

    /* renamed from: a */
    public final Class<R> f21172a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.a1$a */
    public static final class a<T, R> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super R> f21173f;

        /* renamed from: g */
        public final Class<R> f21174g;

        /* renamed from: h */
        public boolean f21175h;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21175h) {
                return;
            }
            this.f21173f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21175h) {
                C5874c.m19755I(th);
            } else {
                this.f21175h = true;
                this.f21173f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                this.f21173f.onNext(this.f21174g.cast(t9));
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th, t9));
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21173f.setProducer(interfaceC6888g);
        }

        public a(AbstractC7140l<? super R> abstractC7140l, Class<R> cls) {
            this.f21173f = abstractC7140l;
            this.f21174g = cls;
        }
    }

    public C6948a1(Class<R> cls) {
        this.f21172a = cls;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23303f = m23303f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23303f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23303f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, this.f21172a);
        abstractC7140l.m23799l(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
