package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.producers.C39858a;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39831u1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super Throwable, ? extends C39625e<? extends T>> f145104a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.u1$a */
    public static class a implements InterfaceC39659o<Throwable, C39625e<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f145105a;

        public a(InterfaceC39659o interfaceC39659o) {
            this.f145105a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<? extends T> c39625eM161983f = m161983f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161983f;
        }

        /* renamed from: f */
        public C39625e<? extends T> m161983f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<? extends T> c39625eM161009K2 = C39625e.m161009K2(this.f145105a.call(th2));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161009K2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.u1$b */
    public static class b implements InterfaceC39659o<Throwable, C39625e<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ C39625e f145106a;

        public b(C39625e c39625e) {
            this.f145106a = c39625e;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<? extends T> c39625eM161984f = m161984f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161984f;
        }

        /* renamed from: f */
        public C39625e<? extends T> m161984f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<? extends T> c39625e = this.f145106a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.u1$c */
    public static class c implements InterfaceC39659o<Throwable, C39625e<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ C39625e f145107a;

        public c(C39625e c39625e) {
            this.f145107a = c39625e;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<? extends T> c39625eM161985f = m161985f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161985f;
        }

        /* renamed from: f */
        public C39625e<? extends T> m161985f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (th2 instanceof Exception) {
                C39625e<? extends T> c39625e = this.f145107a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return c39625e;
            }
            C39625e<? extends T> c39625eM161027R1 = C39625e.m161027R1(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161027R1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u1$d */
    public class d extends AbstractC39923l<T> {

        /* renamed from: f */
        public boolean f145108f;

        /* renamed from: g */
        public long f145109g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC39923l f145110h;

        /* renamed from: i */
        public final /* synthetic */ C39858a f145111i;

        /* renamed from: j */
        public final /* synthetic */ C39949d f145112j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.u1$d$a */
        public class a extends AbstractC39923l<T> {
            public a() {
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                d.this.f145110h.onCompleted();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                d.this.f145110h.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(T t11) {
                d.this.f145110h.onNext(t11);
            }

            @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
            public void setProducer(InterfaceC39671g interfaceC39671g) {
                d.this.f145111i.m162067c(interfaceC39671g);
            }
        }

        public d(AbstractC39923l abstractC39923l, C39858a c39858a, C39949d c39949d) {
            this.f145110h = abstractC39923l;
            this.f145111i = c39858a;
            this.f145112j = c39949d;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145108f) {
                return;
            }
            this.f145108f = true;
            this.f145110h.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f145108f) {
                C39630a.m161402e(th2);
                C33015c.m134136I(th2);
                return;
            }
            this.f145108f = true;
            try {
                unsubscribe();
                a aVar = new a();
                this.f145112j.m162409b(aVar);
                long j11 = this.f145109g;
                if (j11 != 0) {
                    this.f145111i.m162066b(j11);
                }
                C39831u1.this.f145104a.call(th2).m161157H6(aVar);
            } catch (Throwable th3) {
                C39630a.m161403f(th3, this.f145110h);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f145108f) {
                return;
            }
            this.f145109g++;
            this.f145110h.onNext(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f145111i.m162067c(interfaceC39671g);
        }
    }

    /* renamed from: g */
    public static <T> C39831u1<T> m161979g(C39625e<? extends T> c39625e) {
        return new C39831u1<>(new c(c39625e));
    }

    /* renamed from: k */
    public static <T> C39831u1<T> m161980k(C39625e<? extends T> c39625e) {
        return new C39831u1<>(new b(c39625e));
    }

    /* renamed from: l */
    public static <T> C39831u1<T> m161981l(InterfaceC39659o<? super Throwable, ? extends T> interfaceC39659o) {
        return new C39831u1<>(new a(interfaceC39659o));
    }

    public C39831u1(InterfaceC39659o<? super Throwable, ? extends C39625e<? extends T>> interfaceC39659o) {
        this.f145104a = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161982f = m161982f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161982f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161982f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39858a c39858a = new C39858a();
        C39949d c39949d = new C39949d();
        d dVar = new d(abstractC39923l, c39858a, c39949d);
        c39949d.m162409b(dVar);
        abstractC39923l.m162245l(c39949d);
        abstractC39923l.setProducer(c39858a);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return dVar;
    }
}
