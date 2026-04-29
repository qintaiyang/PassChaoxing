package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7139k;
import p336rx.C6839b;
import p336rx.C6890i;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6976g<T> implements C6839b.j0 {

    /* renamed from: a */
    public final C6890i<T> f21395a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends C6839b> f21396b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g$a */
    public static final class a<T> extends AbstractC7139k<T> implements InterfaceC6841d {

        /* renamed from: b */
        public final InterfaceC6841d f21397b;

        /* renamed from: c */
        public final InterfaceC6876o<? super T, ? extends C6839b> f21398c;

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            try {
                C6839b c6839bCall = this.f21398c.call(t9);
                if (c6839bCall == null) {
                    onError(new NullPointerException("The mapper returned a null Completable"));
                } else {
                    c6839bCall.m22497q0(this);
                }
            } catch (Throwable th) {
                C6847a.m22956e(th);
                onError(th);
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            this.f21397b.onCompleted();
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            this.f21397b.onError(th);
        }

        public a(InterfaceC6841d interfaceC6841d, InterfaceC6876o<? super T, ? extends C6839b> interfaceC6876o) {
            this.f21397b = interfaceC6841d;
            this.f21398c = interfaceC6876o;
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            m23796f(interfaceC7141m);
        }
    }

    public C6976g(C6890i<T> c6890i, InterfaceC6876o<? super T, ? extends C6839b> interfaceC6876o) {
        this.f21395a = c6890i;
        this.f21396b = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23375f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23375f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(interfaceC6841d, this.f21396b);
        interfaceC6841d.onSubscribe(aVar);
        this.f21395a.m23085j0(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
