package p933rx.observables;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.C39625e;
import p933rx.InterfaceC39924m;
import p933rx.functions.Actions;
import p933rx.functions.InterfaceC39646b;
import p933rx.internal.operators.C39765h0;
import p933rx.internal.operators.OnSubscribeAutoConnect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.observables.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39933c<T> extends C39625e<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.c$a */
    public class a implements InterfaceC39646b<InterfaceC39924m> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39924m[] f145653a;

        public a(InterfaceC39924m[] interfaceC39924mArr) {
            this.f145653a = interfaceC39924mArr;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39924m interfaceC39924m) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162320f(interfaceC39924m);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162320f(InterfaceC39924m interfaceC39924m) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145653a[0] = interfaceC39924m;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: u7 */
    public C39625e<T> m162315u7() {
        return m162316v7(1);
    }

    /* renamed from: x7 */
    public final InterfaceC39924m m162318x7() {
        InterfaceC39924m[] interfaceC39924mArr = new InterfaceC39924m[1];
        mo161697y7(new a(interfaceC39924mArr));
        return interfaceC39924mArr[0];
    }

    /* renamed from: y7 */
    public abstract void mo161697y7(InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b);

    /* renamed from: w7 */
    public C39625e<T> m162317w7(int i11, InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b) {
        if (i11 > 0) {
            return C39625e.m161002G6(new OnSubscribeAutoConnect(this, i11, interfaceC39646b));
        }
        mo161697y7(interfaceC39646b);
        return this;
    }

    /* renamed from: z7 */
    public C39625e<T> m162319z7() {
        return C39625e.m161002G6(new C39765h0(this));
    }

    public AbstractC39933c(C39625e.a<T> aVar) {
        super(aVar);
    }

    /* renamed from: v7 */
    public C39625e<T> m162316v7(int i11) {
        return m162317w7(i11, Actions.m161407a());
    }
}
