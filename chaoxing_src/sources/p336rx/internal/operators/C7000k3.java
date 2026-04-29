package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.NoSuchElementException;
import p336rx.AbstractC7139k;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.C6890i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7000k3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6842e.a<T> f21550a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k3$a */
    public static final class a<T> extends AbstractC7140l<T> {

        /* renamed from: i */
        public static final int f21551i = 0;

        /* renamed from: j */
        public static final int f21552j = 1;

        /* renamed from: k */
        public static final int f21553k = 2;

        /* renamed from: f */
        public final AbstractC7139k<? super T> f21554f;

        /* renamed from: g */
        public T f21555g;

        /* renamed from: h */
        public int f21556h;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            int i9 = this.f21556h;
            if (i9 == 0) {
                this.f21554f.onError(new NoSuchElementException());
            } else if (i9 == 1) {
                this.f21556h = 2;
                T t9 = this.f21555g;
                this.f21555g = null;
                this.f21554f.mo20180g(t9);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21556h == 2) {
                C5874c.m19755I(th);
            } else {
                this.f21555g = null;
                this.f21554f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            int i9 = this.f21556h;
            if (i9 == 0) {
                this.f21556h = 1;
                this.f21555g = t9;
            } else if (i9 == 1) {
                this.f21556h = 2;
                this.f21554f.onError(new IndexOutOfBoundsException("The upstream produced more than one value"));
            }
        }

        public a(AbstractC7139k<? super T> abstractC7139k) {
            this.f21554f = abstractC7139k;
        }
    }

    public C7000k3(C6842e.a<T> aVar) {
        this.f21550a = aVar;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23438f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23438f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k);
        abstractC7139k.m23796f(aVar);
        this.f21550a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
