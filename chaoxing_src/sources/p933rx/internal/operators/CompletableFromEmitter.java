package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.C39622b;
import p933rx.InterfaceC39623c;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39657m;
import p933rx.internal.subscriptions.CancellableSubscription;
import p933rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CompletableFromEmitter implements C39622b.j0 {

    /* renamed from: a */
    public final InterfaceC39646b<InterfaceC39623c> f144063a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FromEmitter extends AtomicBoolean implements InterfaceC39623c, InterfaceC39924m {
        private static final long serialVersionUID = 5539301318568668881L;
        final InterfaceC39624d actual;
        final SequentialSubscription resource = new SequentialSubscription();

        @Override // p933rx.InterfaceC39623c
        public void onCompleted() {
            if (compareAndSet(false, true)) {
                try {
                    this.actual.onCompleted();
                } finally {
                    this.resource.unsubscribe();
                }
            }
        }

        @Override // p933rx.InterfaceC39623c
        public void onError(Throwable th2) {
            if (!compareAndSet(false, true)) {
                C33015c.m134136I(th2);
                return;
            }
            try {
                this.actual.onError(th2);
            } finally {
                this.resource.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.resource.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39623c
        public void setCancellation(InterfaceC39657m interfaceC39657m) {
            setSubscription(new CancellableSubscription(interfaceC39657m));
        }

        @Override // p933rx.InterfaceC39623c
        public void setSubscription(InterfaceC39924m interfaceC39924m) {
            this.resource.update(interfaceC39924m);
        }

        public FromEmitter(InterfaceC39624d interfaceC39624d) {
            this.actual = interfaceC39624d;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return get();
        }
    }

    public CompletableFromEmitter(InterfaceC39646b<InterfaceC39623c> interfaceC39646b) {
        this.f144063a = interfaceC39646b;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161579f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161579f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        FromEmitter fromEmitter = new FromEmitter(interfaceC39624d);
        interfaceC39624d.onSubscribe(fromEmitter);
        try {
            this.f144063a.call(fromEmitter);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            fromEmitter.onError(th2);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
