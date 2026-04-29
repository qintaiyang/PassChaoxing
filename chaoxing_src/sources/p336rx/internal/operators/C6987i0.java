package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.NoSuchElementException;
import p336rx.AbstractC7139k;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.C6890i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6987i0<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6842e<T> f21468a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i0$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f21469f;

        /* renamed from: g */
        public boolean f21470g;

        /* renamed from: h */
        public T f21471h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC7139k f21472i;

        public a(AbstractC7139k abstractC7139k) {
            this.f21472i = abstractC7139k;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21469f) {
                return;
            }
            if (this.f21470g) {
                this.f21472i.mo20180g(this.f21471h);
            } else {
                this.f21472i.onError(new NoSuchElementException("Observable emitted no items"));
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21472i.onError(th);
            unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (!this.f21470g) {
                this.f21470g = true;
                this.f21471h = t9;
            } else {
                this.f21469f = true;
                this.f21472i.onError(new IllegalArgumentException("Observable emitted too many elements"));
                unsubscribe();
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(2L);
        }
    }

    /* renamed from: g */
    public static <T> C6987i0<T> m23403g(C6842e<T> c6842e) {
        return new C6987i0<>(c6842e);
    }

    public C6987i0(C6842e<T> c6842e) {
        this.f21468a = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23404f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23404f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k);
        abstractC7139k.m23796f(aVar);
        this.f21468a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
