package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceCallableC6875n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeUsing<T, Resource> implements C6842e.a<T> {

    /* renamed from: a */
    public final InterfaceCallableC6875n<Resource> f20946a;

    /* renamed from: b */
    public final InterfaceC6876o<? super Resource, ? extends C6842e<? extends T>> f20947b;

    /* renamed from: c */
    public final InterfaceC6863b<? super Resource> f20948c;

    /* renamed from: d */
    public final boolean f20949d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class DisposeAction<Resource> extends AtomicBoolean implements InterfaceC6862a, InterfaceC7141m {
        private static final long serialVersionUID = 4262875056400218316L;
        private InterfaceC6863b<? super Resource> dispose;
        private Resource resource;

        public DisposeAction(InterfaceC6863b<? super Resource> interfaceC6863b, Resource resource) {
            this.dispose = interfaceC6863b;
            this.resource = resource;
            lazySet(false);
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (compareAndSet(false, true)) {
                try {
                    this.dispose.call(this.resource);
                    this.resource = null;
                    this.dispose = null;
                } catch (Throwable th) {
                    this.resource = null;
                    this.dispose = null;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return get();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            call();
        }
    }

    public OnSubscribeUsing(InterfaceCallableC6875n<Resource> interfaceCallableC6875n, InterfaceC6876o<? super Resource, ? extends C6842e<? extends T>> interfaceC6876o, InterfaceC6863b<? super Resource> interfaceC6863b, boolean z9) {
        this.f20946a = interfaceCallableC6875n;
        this.f20947b = interfaceC6876o;
        this.f20948c = interfaceC6863b;
        this.f20949d = z9;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23187f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23187f(AbstractC7140l<? super T> abstractC7140l) {
        C6842e<? extends T> c6842eM22694E1;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Resource resourceCall = this.f20946a.call();
            DisposeAction disposeAction = new DisposeAction(this.f20948c, resourceCall);
            abstractC7140l.m23799l(disposeAction);
            try {
                C6842e<? extends T> c6842eCall = this.f20947b.call(resourceCall);
                if (this.f20949d) {
                    c6842eM22694E1 = c6842eCall.m22732M1(disposeAction);
                } else {
                    c6842eM22694E1 = c6842eCall.m22694E1(disposeAction);
                }
                try {
                    c6842eM22694E1.m22711H6(C5821h.m19604f(abstractC7140l));
                } catch (Throwable th) {
                    Throwable thM23188g = m23188g(disposeAction);
                    C6847a.m22956e(th);
                    C6847a.m22956e(thM23188g);
                    if (thM23188g != null) {
                        abstractC7140l.onError(new CompositeException(th, thM23188g));
                    } else {
                        abstractC7140l.onError(th);
                    }
                }
            } catch (Throwable th2) {
                Throwable thM23188g2 = m23188g(disposeAction);
                C6847a.m22956e(th2);
                C6847a.m22956e(thM23188g2);
                if (thM23188g2 != null) {
                    abstractC7140l.onError(new CompositeException(th2, thM23188g2));
                } else {
                    abstractC7140l.onError(th2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        } catch (Throwable th3) {
            C6847a.m22957f(th3, abstractC7140l);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: g */
    public final Throwable m23188g(InterfaceC6862a interfaceC6862a) {
        try {
            interfaceC6862a.call();
            return null;
        } catch (Throwable th) {
            return th;
        }
    }
}
