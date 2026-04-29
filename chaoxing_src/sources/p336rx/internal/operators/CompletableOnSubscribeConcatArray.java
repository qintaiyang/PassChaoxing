package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.C6839b;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CompletableOnSubscribeConcatArray implements C6839b.j0 {

    /* renamed from: a */
    public final C6839b[] f20849a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatInnerSubscriber extends AtomicInteger implements InterfaceC6841d {
        private static final long serialVersionUID = -7965400327305809232L;
        final InterfaceC6841d actual;
        int index;

        /* renamed from: sd */
        final SequentialSubscription f20850sd = new SequentialSubscription();
        final C6839b[] sources;

        public void next() {
            if (!this.f20850sd.isUnsubscribed() && getAndIncrement() == 0) {
                C6839b[] c6839bArr = this.sources;
                while (!this.f20850sd.isUnsubscribed()) {
                    int i9 = this.index;
                    this.index = i9 + 1;
                    if (i9 == c6839bArr.length) {
                        this.actual.onCompleted();
                        return;
                    } else {
                        c6839bArr[i9].m22465G0(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f20850sd.replace(interfaceC7141m);
        }

        public ConcatInnerSubscriber(InterfaceC6841d interfaceC6841d, C6839b[] c6839bArr) {
            this.actual = interfaceC6841d;
            this.sources = c6839bArr;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            next();
        }
    }

    public CompletableOnSubscribeConcatArray(C6839b[] c6839bArr) {
        this.f20849a = c6839bArr;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23139f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23139f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ConcatInnerSubscriber concatInnerSubscriber = new ConcatInnerSubscriber(interfaceC6841d, this.f20849a);
        interfaceC6841d.onSubscribe(concatInnerSubscriber.f20850sd);
        concatInnerSubscriber.next();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
