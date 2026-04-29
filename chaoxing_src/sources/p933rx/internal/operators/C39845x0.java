package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import e90.C32792h;
import java.util.ArrayList;
import java.util.List;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceCallableC39658n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39845x0<T, TClosing> implements C39625e.b<List<T>, T> {

    /* renamed from: a */
    public final InterfaceCallableC39658n<? extends C39625e<? extends TClosing>> f145214a;

    /* renamed from: b */
    public final int f145215b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.x0$a */
    public class a implements InterfaceCallableC39658n<C39625e<? extends TClosing>> {
        final /* synthetic */ C39625e val$bufferClosing;

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<? extends TClosing> c39625eCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eCall;
        }

        public a(C39625e c39625e) {
            this.val$bufferClosing = c39625e;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public C39625e<? extends TClosing> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<? extends TClosing> c39625e = this.val$bufferClosing;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x0$b */
    public class b extends AbstractC39923l<TClosing> {

        /* renamed from: f */
        public final /* synthetic */ c f145216f;

        public b(c cVar) {
            this.f145216f = cVar;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145216f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145216f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(TClosing tclosing) {
            this.f145216f.m162014J();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x0$c */
    public final class c extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super List<T>> f145218f;

        /* renamed from: g */
        public List<T> f145219g;

        /* renamed from: h */
        public boolean f145220h;

        /* renamed from: J */
        public void m162014J() {
            synchronized (this) {
                try {
                    if (this.f145220h) {
                        return;
                    }
                    List<T> list = this.f145219g;
                    this.f145219g = new ArrayList(C39845x0.this.f145215b);
                    try {
                        this.f145218f.onNext(list);
                    } catch (Throwable th2) {
                        unsubscribe();
                        synchronized (this) {
                            try {
                                if (this.f145220h) {
                                    return;
                                }
                                this.f145220h = true;
                                C39630a.m161403f(th2, this.f145218f);
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                synchronized (this) {
                    try {
                        if (this.f145220h) {
                            return;
                        }
                        this.f145220h = true;
                        List<T> list = this.f145219g;
                        this.f145219g = null;
                        this.f145218f.onNext(list);
                        this.f145218f.onCompleted();
                        unsubscribe();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C39630a.m161403f(th3, this.f145218f);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            synchronized (this) {
                try {
                    if (this.f145220h) {
                        return;
                    }
                    this.f145220h = true;
                    this.f145219g = null;
                    this.f145218f.onError(th2);
                    unsubscribe();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            synchronized (this) {
                try {
                    if (this.f145220h) {
                        return;
                    }
                    this.f145219g.add(t11);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public c(AbstractC39923l<? super List<T>> abstractC39923l) {
            this.f145218f = abstractC39923l;
            this.f145219g = new ArrayList(C39845x0.this.f145215b);
        }
    }

    public C39845x0(InterfaceCallableC39658n<? extends C39625e<? extends TClosing>> interfaceCallableC39658n, int i11) {
        this.f145214a = interfaceCallableC39658n;
        this.f145215b = i11;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM162013f = m162013f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM162013f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m162013f(AbstractC39923l<? super List<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C39625e<? extends TClosing> c39625eCall = this.f145214a.call();
            c cVar = new c(new C32791g(abstractC39923l));
            b bVar = new b(cVar);
            abstractC39923l.m162245l(bVar);
            abstractC39923l.m162245l(cVar);
            c39625eCall.m161157H6(bVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cVar;
        } catch (Throwable th2) {
            C39630a.m161403f(th2, abstractC39923l);
            AbstractC39923l<? super T> abstractC39923lM133289d = C32792h.m133289d();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39923lM133289d;
        }
    }

    public C39845x0(C39625e<? extends TClosing> c39625e, int i11) {
        this.f145214a = new a(c39625e);
        this.f145215b = i11;
    }
}
