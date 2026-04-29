package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6975f3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i<T> f21389a;

    /* renamed from: b */
    public final InterfaceC6863b<? super T> f21390b;

    /* renamed from: c */
    public final InterfaceC6863b<Throwable> f21391c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f3$a */
    public static final class a<T> extends AbstractC7139k<T> {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21392b;

        /* renamed from: c */
        public final InterfaceC6863b<? super T> f21393c;

        /* renamed from: d */
        public final InterfaceC6863b<Throwable> f21394d;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            try {
                this.f21393c.call(t9);
                this.f21392b.mo20180g(t9);
            } catch (Throwable th) {
                C6847a.m22960i(th, this, t9);
            }
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            try {
                this.f21394d.call(th);
                this.f21392b.onError(th);
            } catch (Throwable th2) {
                C6847a.m22956e(th2);
                this.f21392b.onError(new CompositeException(th, th2));
            }
        }

        public a(AbstractC7139k<? super T> abstractC7139k, InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<Throwable> interfaceC6863b2) {
            this.f21392b = abstractC7139k;
            this.f21393c = interfaceC6863b;
            this.f21394d = interfaceC6863b2;
        }
    }

    public C6975f3(C6890i<T> c6890i, InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<Throwable> interfaceC6863b2) {
        this.f21389a = c6890i;
        this.f21390b = interfaceC6863b;
        this.f21391c = interfaceC6863b2;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23374f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23374f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k, this.f21390b, this.f21391c);
        abstractC7139k.m23796f(aVar);
        this.f21389a.m23085j0(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
