package p336rx.observables;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.C6842e;
import p336rx.InterfaceC7141m;
import p336rx.functions.Actions;
import p336rx.functions.InterfaceC6863b;
import p336rx.internal.operators.C6982h0;
import p336rx.internal.operators.OnSubscribeAutoConnect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.observables.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7150c<T> extends C6842e<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.c$a */
    public class a implements InterfaceC6863b<InterfaceC7141m> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC7141m[] f22429a;

        public a(InterfaceC7141m[] interfaceC7141mArr) {
            this.f22429a = interfaceC7141mArr;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC7141m interfaceC7141m) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23874f(interfaceC7141m);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23874f(InterfaceC7141m interfaceC7141m) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22429a[0] = interfaceC7141m;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: u7 */
    public C6842e<T> m23869u7() {
        return m23870v7(1);
    }

    /* renamed from: x7 */
    public final InterfaceC7141m m23872x7() {
        InterfaceC7141m[] interfaceC7141mArr = new InterfaceC7141m[1];
        mo23251y7(new a(interfaceC7141mArr));
        return interfaceC7141mArr[0];
    }

    /* renamed from: y7 */
    public abstract void mo23251y7(InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b);

    /* renamed from: w7 */
    public C6842e<T> m23871w7(int i9, InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b) {
        if (i9 > 0) {
            return C6842e.m22556G6(new OnSubscribeAutoConnect(this, i9, interfaceC6863b));
        }
        mo23251y7(interfaceC6863b);
        return this;
    }

    /* renamed from: z7 */
    public C6842e<T> m23873z7() {
        return C6842e.m22556G6(new C6982h0(this));
    }

    public AbstractC7150c(C6842e.a<T> aVar) {
        super(aVar);
    }

    /* renamed from: v7 */
    public C6842e<T> m23870v7(int i9) {
        return m23871w7(i9, Actions.m22961a());
    }
}
