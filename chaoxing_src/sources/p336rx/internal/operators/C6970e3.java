package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.e3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6970e3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i<T> f21360a;

    /* renamed from: b */
    public final InterfaceC6862a f21361b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e3$a */
    public static final class a<T> extends AbstractC7139k<T> {

        /* renamed from: b */
        public final AbstractC7139k<? super T> f21362b;

        /* renamed from: c */
        public final InterfaceC6862a f21363c;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            try {
                this.f21362b.mo20180g(t9);
            } finally {
                m23364l();
            }
        }

        /* renamed from: l */
        public void m23364l() {
            try {
                this.f21363c.call();
            } catch (Throwable th) {
                C6847a.m22956e(th);
                C5874c.m19755I(th);
            }
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            try {
                this.f21362b.onError(th);
            } finally {
                m23364l();
            }
        }

        public a(AbstractC7139k<? super T> abstractC7139k, InterfaceC6862a interfaceC6862a) {
            this.f21362b = abstractC7139k;
            this.f21363c = interfaceC6862a;
        }
    }

    public C6970e3(C6890i<T> c6890i, InterfaceC6862a interfaceC6862a) {
        this.f21360a = c6890i;
        this.f21361b = interfaceC6862a;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23363f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23363f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7139k, this.f21361b);
        abstractC7139k.m23796f(aVar);
        this.f21360a.m23085j0(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
