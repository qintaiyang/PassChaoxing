package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.InterfaceC7138j;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6874m;
import p336rx.internal.subscriptions.CancellableSubscription;
import p336rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class SingleFromEmitter<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final InterfaceC6863b<InterfaceC7138j<T>> f21164a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SingleEmitterImpl<T> extends AtomicBoolean implements InterfaceC7138j<T>, InterfaceC7141m {
        private static final long serialVersionUID = 8082834163465882809L;
        final AbstractC7139k<? super T> actual;
        final SequentialSubscription resource = new SequentialSubscription();

        @Override // p336rx.InterfaceC7138j
        public void onSuccess(T t9) {
            if (compareAndSet(false, true)) {
                try {
                    this.actual.mo20180g(t9);
                } finally {
                    this.resource.unsubscribe();
                }
            }
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.resource.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC7138j
        public void onError(Throwable th) {
            if (th == null) {
                th = new NullPointerException();
            }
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

        @Override // p336rx.InterfaceC7138j
        public void setCancellation(InterfaceC6874m interfaceC6874m) {
            setSubscription(new CancellableSubscription(interfaceC6874m));
        }

        @Override // p336rx.InterfaceC7138j
        public void setSubscription(InterfaceC7141m interfaceC7141m) {
            this.resource.update(interfaceC7141m);
        }

        public SingleEmitterImpl(AbstractC7139k<? super T> abstractC7139k) {
            this.actual = abstractC7139k;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return get();
        }
    }

    public SingleFromEmitter(InterfaceC6863b<InterfaceC7138j<T>> interfaceC6863b) {
        this.f21164a = interfaceC6863b;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23291f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23291f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleEmitterImpl singleEmitterImpl = new SingleEmitterImpl(abstractC7139k);
        abstractC7139k.m23796f(singleEmitterImpl);
        try {
            this.f21164a.call(singleEmitterImpl);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            singleEmitterImpl.onError(th);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
