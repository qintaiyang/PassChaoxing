package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6863b;
import p336rx.observables.AbstractC7150c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeAutoConnect<T> extends AtomicInteger implements C6842e.a<T> {
    final InterfaceC6863b<? super InterfaceC7141m> connection;
    final int numberOfSubscribers;
    final AbstractC7150c<? extends T> source;

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public void call(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.source.m22711H6(C5821h.m19604f(abstractC7140l));
        if (incrementAndGet() == this.numberOfSubscribers) {
            this.source.mo23251y7(this.connection);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public OnSubscribeAutoConnect(AbstractC7150c<? extends T> abstractC7150c, int i9, InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b) {
        if (i9 > 0) {
            this.source = abstractC7150c;
            this.numberOfSubscribers = i9;
            this.connection = interfaceC6863b;
            return;
        }
        throw new IllegalArgumentException("numberOfSubscribers > 0 required");
    }
}
