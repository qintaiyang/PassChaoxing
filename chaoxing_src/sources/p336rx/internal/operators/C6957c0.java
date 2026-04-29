package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.C6839b;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.AssemblyStackTraceException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6957c0<T> implements C6839b.j0 {

    /* renamed from: c */
    public static volatile boolean f21231c;

    /* renamed from: a */
    public final C6839b.j0 f21232a;

    /* renamed from: b */
    public final String f21233b = C6952b0.m23309g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c0$a */
    public static final class a implements InterfaceC6841d {

        /* renamed from: a */
        public final InterfaceC6841d f21234a;

        /* renamed from: b */
        public final String f21235b;

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            this.f21234a.onCompleted();
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            new AssemblyStackTraceException(this.f21235b).attachTo(th);
            this.f21234a.onError(th);
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f21234a.onSubscribe(interfaceC7141m);
        }

        public a(InterfaceC6841d interfaceC6841d, String str) {
            this.f21234a = interfaceC6841d;
            this.f21235b = str;
        }
    }

    public C6957c0(C6839b.j0 j0Var) {
        this.f21232a = j0Var;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23320f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23320f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f21232a.call(new a(interfaceC6841d, this.f21233b));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
