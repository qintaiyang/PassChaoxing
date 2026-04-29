package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceCallableC39658n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeUsing<T, Resource> implements C39625e.a<T> {

    /* renamed from: a */
    public final InterfaceCallableC39658n<Resource> f144170a;

    /* renamed from: b */
    public final InterfaceC39659o<? super Resource, ? extends C39625e<? extends T>> f144171b;

    /* renamed from: c */
    public final InterfaceC39646b<? super Resource> f144172c;

    /* renamed from: d */
    public final boolean f144173d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class DisposeAction<Resource> extends AtomicBoolean implements InterfaceC39645a, InterfaceC39924m {
        private static final long serialVersionUID = 4262875056400218316L;
        private InterfaceC39646b<? super Resource> dispose;
        private Resource resource;

        public DisposeAction(InterfaceC39646b<? super Resource> interfaceC39646b, Resource resource) {
            this.dispose = interfaceC39646b;
            this.resource = resource;
            lazySet(false);
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (compareAndSet(false, true)) {
                try {
                    this.dispose.call(this.resource);
                    this.resource = null;
                    this.dispose = null;
                } catch (Throwable th2) {
                    this.resource = null;
                    this.dispose = null;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return get();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            call();
        }
    }

    public OnSubscribeUsing(InterfaceCallableC39658n<Resource> interfaceCallableC39658n, InterfaceC39659o<? super Resource, ? extends C39625e<? extends T>> interfaceC39659o, InterfaceC39646b<? super Resource> interfaceC39646b, boolean z11) {
        this.f144170a = interfaceCallableC39658n;
        this.f144171b = interfaceC39659o;
        this.f144172c = interfaceC39646b;
        this.f144173d = z11;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161633f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161633f(AbstractC39923l<? super T> abstractC39923l) {
        C39625e<? extends T> c39625eM161140E1;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Resource resourceCall = this.f144170a.call();
            DisposeAction disposeAction = new DisposeAction(this.f144172c, resourceCall);
            abstractC39923l.m162245l(disposeAction);
            try {
                C39625e<? extends T> c39625eCall = this.f144171b.call(resourceCall);
                if (this.f144173d) {
                    c39625eM161140E1 = c39625eCall.m161178M1(disposeAction);
                } else {
                    c39625eM161140E1 = c39625eCall.m161140E1(disposeAction);
                }
                try {
                    c39625eM161140E1.m161157H6(C32792h.m133291f(abstractC39923l));
                } catch (Throwable th2) {
                    Throwable thM161634g = m161634g(disposeAction);
                    C39630a.m161402e(th2);
                    C39630a.m161402e(thM161634g);
                    if (thM161634g != null) {
                        abstractC39923l.onError(new CompositeException(th2, thM161634g));
                    } else {
                        abstractC39923l.onError(th2);
                    }
                }
            } catch (Throwable th3) {
                Throwable thM161634g2 = m161634g(disposeAction);
                C39630a.m161402e(th3);
                C39630a.m161402e(thM161634g2);
                if (thM161634g2 != null) {
                    abstractC39923l.onError(new CompositeException(th3, thM161634g2));
                } else {
                    abstractC39923l.onError(th3);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        } catch (Throwable th4) {
            C39630a.m161403f(th4, abstractC39923l);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: g */
    public final Throwable m161634g(InterfaceC39645a interfaceC39645a) {
        try {
            interfaceC39645a.call();
            return null;
        } catch (Throwable th2) {
            return th2;
        }
    }
}
