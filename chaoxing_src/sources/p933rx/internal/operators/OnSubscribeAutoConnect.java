package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39646b;
import p933rx.observables.AbstractC39933c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeAutoConnect<T> extends AtomicInteger implements C39625e.a<T> {
    final InterfaceC39646b<? super InterfaceC39924m> connection;
    final int numberOfSubscribers;
    final AbstractC39933c<? extends T> source;

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public void call(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.source.m161157H6(C32792h.m133291f(abstractC39923l));
        if (incrementAndGet() == this.numberOfSubscribers) {
            this.source.mo161697y7(this.connection);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public OnSubscribeAutoConnect(AbstractC39933c<? extends T> abstractC39933c, int i11, InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b) {
        if (i11 > 0) {
            this.source = abstractC39933c;
            this.numberOfSubscribers = i11;
            this.connection = interfaceC39646b;
            return;
        }
        throw new IllegalArgumentException("numberOfSubscribers > 0 required");
    }
}
