package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.C39622b;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CompletableOnSubscribeConcatArray implements C39622b.j0 {

    /* renamed from: a */
    public final C39622b[] f144073a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatInnerSubscriber extends AtomicInteger implements InterfaceC39624d {
        private static final long serialVersionUID = -7965400327305809232L;
        final InterfaceC39624d actual;
        int index;

        /* renamed from: sd */
        final SequentialSubscription f144074sd = new SequentialSubscription();
        final C39622b[] sources;

        public void next() {
            if (!this.f144074sd.isUnsubscribed() && getAndIncrement() == 0) {
                C39622b[] c39622bArr = this.sources;
                while (!this.f144074sd.isUnsubscribed()) {
                    int i11 = this.index;
                    this.index = i11 + 1;
                    if (i11 == c39622bArr.length) {
                        this.actual.onCompleted();
                        return;
                    } else {
                        c39622bArr[i11].m160911G0(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.actual.onError(th2);
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f144074sd.replace(interfaceC39924m);
        }

        public ConcatInnerSubscriber(InterfaceC39624d interfaceC39624d, C39622b[] c39622bArr) {
            this.actual = interfaceC39624d;
            this.sources = c39622bArr;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            next();
        }
    }

    public CompletableOnSubscribeConcatArray(C39622b[] c39622bArr) {
        this.f144073a = c39622bArr;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161585f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161585f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ConcatInnerSubscriber concatInnerSubscriber = new ConcatInnerSubscriber(interfaceC39624d, this.f144073a);
        interfaceC39624d.onSubscribe(concatInnerSubscriber.f144074sd);
        concatInnerSubscriber.next();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
