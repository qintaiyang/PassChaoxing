package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import e90.C5821h;
import java.util.ArrayList;
import java.util.List;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceCallableC6875n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7062x0<T, TClosing> implements C6842e.b<List<T>, T> {

    /* renamed from: a */
    public final InterfaceCallableC6875n<? extends C6842e<? extends TClosing>> f21990a;

    /* renamed from: b */
    public final int f21991b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.x0$a */
    public class a implements InterfaceCallableC6875n<C6842e<? extends TClosing>> {
        final /* synthetic */ C6842e val$bufferClosing;

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<? extends TClosing> c6842eCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eCall;
        }

        public a(C6842e c6842e) {
            this.val$bufferClosing = c6842e;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public C6842e<? extends TClosing> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<? extends TClosing> c6842e = this.val$bufferClosing;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x0$b */
    public class b extends AbstractC7140l<TClosing> {

        /* renamed from: f */
        public final /* synthetic */ c f21992f;

        public b(c cVar) {
            this.f21992f = cVar;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21992f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21992f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(TClosing tclosing) {
            this.f21992f.m23568J();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x0$c */
    public final class c extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super List<T>> f21994f;

        /* renamed from: g */
        public List<T> f21995g;

        /* renamed from: h */
        public boolean f21996h;

        /* renamed from: J */
        public void m23568J() {
            synchronized (this) {
                try {
                    if (this.f21996h) {
                        return;
                    }
                    List<T> list = this.f21995g;
                    this.f21995g = new ArrayList(C7062x0.this.f21991b);
                    try {
                        this.f21994f.onNext(list);
                    } catch (Throwable th) {
                        unsubscribe();
                        synchronized (this) {
                            try {
                                if (this.f21996h) {
                                    return;
                                }
                                this.f21996h = true;
                                C6847a.m22957f(th, this.f21994f);
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                synchronized (this) {
                    try {
                        if (this.f21996h) {
                            return;
                        }
                        this.f21996h = true;
                        List<T> list = this.f21995g;
                        this.f21995g = null;
                        this.f21994f.onNext(list);
                        this.f21994f.onCompleted();
                        unsubscribe();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                C6847a.m22957f(th2, this.f21994f);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            synchronized (this) {
                try {
                    if (this.f21996h) {
                        return;
                    }
                    this.f21996h = true;
                    this.f21995g = null;
                    this.f21994f.onError(th);
                    unsubscribe();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            synchronized (this) {
                try {
                    if (this.f21996h) {
                        return;
                    }
                    this.f21995g.add(t9);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public c(AbstractC7140l<? super List<T>> abstractC7140l) {
            this.f21994f = abstractC7140l;
            this.f21995g = new ArrayList(C7062x0.this.f21991b);
        }
    }

    public C7062x0(InterfaceCallableC6875n<? extends C6842e<? extends TClosing>> interfaceCallableC6875n, int i9) {
        this.f21990a = interfaceCallableC6875n;
        this.f21991b = i9;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23567f = m23567f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23567f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23567f(AbstractC7140l<? super List<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C6842e<? extends TClosing> c6842eCall = this.f21990a.call();
            c cVar = new c(new C5820g(abstractC7140l));
            b bVar = new b(cVar);
            abstractC7140l.m23799l(bVar);
            abstractC7140l.m23799l(cVar);
            c6842eCall.m22711H6(bVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cVar;
        } catch (Throwable th) {
            C6847a.m22957f(th, abstractC7140l);
            AbstractC7140l<? super T> abstractC7140lM19602d = C5821h.m19602d();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7140lM19602d;
        }
    }

    public C7062x0(C6842e<? extends TClosing> c6842e, int i9) {
        this.f21990a = new a(c6842e);
        this.f21991b = i9;
    }
}
