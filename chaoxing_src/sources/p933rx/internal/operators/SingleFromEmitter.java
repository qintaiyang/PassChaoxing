package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.InterfaceC39921j;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39657m;
import p933rx.internal.subscriptions.CancellableSubscription;
import p933rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class SingleFromEmitter<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final InterfaceC39646b<InterfaceC39921j<T>> f144388a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SingleEmitterImpl<T> extends AtomicBoolean implements InterfaceC39921j<T>, InterfaceC39924m {
        private static final long serialVersionUID = 8082834163465882809L;
        final AbstractC39922k<? super T> actual;
        final SequentialSubscription resource = new SequentialSubscription();

        @Override // p933rx.InterfaceC39921j
        public void onSuccess(T t11) {
            if (compareAndSet(false, true)) {
                try {
                    this.actual.mo135905g(t11);
                } finally {
                    this.resource.unsubscribe();
                }
            }
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.resource.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39921j
        public void onError(Throwable th2) {
            if (th2 == null) {
                th2 = new NullPointerException();
            }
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

        @Override // p933rx.InterfaceC39921j
        public void setCancellation(InterfaceC39657m interfaceC39657m) {
            setSubscription(new CancellableSubscription(interfaceC39657m));
        }

        @Override // p933rx.InterfaceC39921j
        public void setSubscription(InterfaceC39924m interfaceC39924m) {
            this.resource.update(interfaceC39924m);
        }

        public SingleEmitterImpl(AbstractC39922k<? super T> abstractC39922k) {
            this.actual = abstractC39922k;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return get();
        }
    }

    public SingleFromEmitter(InterfaceC39646b<InterfaceC39921j<T>> interfaceC39646b) {
        this.f144388a = interfaceC39646b;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161737f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161737f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleEmitterImpl singleEmitterImpl = new SingleEmitterImpl(abstractC39922k);
        abstractC39922k.m162242f(singleEmitterImpl);
        try {
            this.f144388a.call(singleEmitterImpl);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            singleEmitterImpl.onError(th2);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
