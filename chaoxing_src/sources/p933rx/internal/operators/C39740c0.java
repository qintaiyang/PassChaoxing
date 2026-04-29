package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.C39622b;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.AssemblyStackTraceException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39740c0<T> implements C39622b.j0 {

    /* renamed from: c */
    public static volatile boolean f144455c;

    /* renamed from: a */
    public final C39622b.j0 f144456a;

    /* renamed from: b */
    public final String f144457b = C39735b0.m161755g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c0$a */
    public static final class a implements InterfaceC39624d {

        /* renamed from: a */
        public final InterfaceC39624d f144458a;

        /* renamed from: b */
        public final String f144459b;

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            this.f144458a.onCompleted();
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            new AssemblyStackTraceException(this.f144459b).attachTo(th2);
            this.f144458a.onError(th2);
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f144458a.onSubscribe(interfaceC39924m);
        }

        public a(InterfaceC39624d interfaceC39624d, String str) {
            this.f144458a = interfaceC39624d;
            this.f144459b = str;
        }
    }

    public C39740c0(C39622b.j0 j0Var) {
        this.f144456a = j0Var;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161766f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161766f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f144456a.call(new a(interfaceC39624d, this.f144457b));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
