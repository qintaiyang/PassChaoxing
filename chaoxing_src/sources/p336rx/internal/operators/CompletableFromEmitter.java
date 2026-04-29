package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.C6839b;
import p336rx.InterfaceC6840c;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6874m;
import p336rx.internal.subscriptions.CancellableSubscription;
import p336rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CompletableFromEmitter implements C6839b.j0 {

    /* renamed from: a */
    public final InterfaceC6863b<InterfaceC6840c> f20839a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FromEmitter extends AtomicBoolean implements InterfaceC6840c, InterfaceC7141m {
        private static final long serialVersionUID = 5539301318568668881L;
        final InterfaceC6841d actual;
        final SequentialSubscription resource = new SequentialSubscription();

        @Override // p336rx.InterfaceC6840c
        public void onCompleted() {
            if (compareAndSet(false, true)) {
                try {
                    this.actual.onCompleted();
                } finally {
                    this.resource.unsubscribe();
                }
            }
        }

        @Override // p336rx.InterfaceC6840c
        public void onError(Throwable th) {
            if (!compareAndSet(false, true)) {
                C5874c.m19755I(th);
                return;
            }
            try {
                this.actual.onError(th);
            } finally {
                this.resource.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.resource.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6840c
        public void setCancellation(InterfaceC6874m interfaceC6874m) {
            setSubscription(new CancellableSubscription(interfaceC6874m));
        }

        @Override // p336rx.InterfaceC6840c
        public void setSubscription(InterfaceC7141m interfaceC7141m) {
            this.resource.update(interfaceC7141m);
        }

        public FromEmitter(InterfaceC6841d interfaceC6841d) {
            this.actual = interfaceC6841d;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return get();
        }
    }

    public CompletableFromEmitter(InterfaceC6863b<InterfaceC6840c> interfaceC6863b) {
        this.f20839a = interfaceC6863b;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23133f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23133f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        FromEmitter fromEmitter = new FromEmitter(interfaceC6841d);
        interfaceC6841d.onSubscribe(fromEmitter);
        try {
            this.f20839a.call(fromEmitter);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            fromEmitter.onError(th);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
