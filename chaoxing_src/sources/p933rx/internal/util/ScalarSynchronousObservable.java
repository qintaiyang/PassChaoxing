package p933rx.internal.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.producers.SingleProducer;
import p933rx.internal.schedulers.C39866b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ScalarSynchronousObservable<T> extends C39625e<T> {

    /* renamed from: c */
    public static final boolean f145484c = Boolean.valueOf(System.getProperty("rx.just.strong-mode", "false")).booleanValue();

    /* renamed from: b */
    public final T f145485b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class ScalarAsyncProducer<T> extends AtomicBoolean implements InterfaceC39671g, InterfaceC39645a {
        private static final long serialVersionUID = -2466317989629281651L;
        final AbstractC39923l<? super T> actual;
        final InterfaceC39659o<InterfaceC39645a, InterfaceC39924m> onSchedule;
        final T value;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
            if (j11 == 0 || !compareAndSet(false, true)) {
                return;
            }
            this.actual.m162245l(this.onSchedule.call(this));
        }

        @Override // java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "ScalarAsyncProducer[" + this.value + ", " + get() + "]";
        }

        public ScalarAsyncProducer(AbstractC39923l<? super T> abstractC39923l, T t11, InterfaceC39659o<InterfaceC39645a, InterfaceC39924m> interfaceC39659o) {
            this.actual = abstractC39923l;
            this.value = t11;
            this.onSchedule = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39923l<? super T> abstractC39923l = this.actual;
            if (abstractC39923l.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            T t11 = this.value;
            try {
                abstractC39923l.onNext(t11);
                if (abstractC39923l.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    abstractC39923l.onCompleted();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th2) {
                C39630a.m161404g(th2, abstractC39923l, t11);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$a */
    public class C39895a implements InterfaceC39659o<InterfaceC39645a, InterfaceC39924m> {

        /* renamed from: a */
        public final /* synthetic */ C39866b f145486a;

        public C39895a(C39866b c39866b) {
            this.f145486a = c39866b;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ InterfaceC39924m call(InterfaceC39645a interfaceC39645a) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC39924m interfaceC39924mM162111f = m162111f(interfaceC39645a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC39924mM162111f;
        }

        /* renamed from: f */
        public InterfaceC39924m m162111f(InterfaceC39645a interfaceC39645a) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC39924m interfaceC39924mM162078d = this.f145486a.m162078d(interfaceC39645a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC39924mM162078d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$b */
    public class C39896b implements InterfaceC39659o<InterfaceC39645a, InterfaceC39924m> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h f145488a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.util.ScalarSynchronousObservable$b$a */
        public class a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39645a f145490a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC39672h.a f145491b;

            public a(InterfaceC39645a interfaceC39645a, AbstractC39672h.a aVar) {
                this.f145490a = interfaceC39645a;
                this.f145491b = aVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    this.f145490a.call();
                } finally {
                    this.f145491b.unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C39896b(AbstractC39672h abstractC39672h) {
            this.f145488a = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ InterfaceC39924m call(InterfaceC39645a interfaceC39645a) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC39924m interfaceC39924mM162112f = m162112f(interfaceC39645a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC39924mM162112f;
        }

        /* renamed from: f */
        public InterfaceC39924m m162112f(InterfaceC39645a interfaceC39645a) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39672h.a aVarMo135074a = this.f145488a.mo135074a();
            aVarMo135074a.schedule(new a(interfaceC39645a, aVarMo135074a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVarMo135074a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$c */
    public class C39897c<R> implements C39625e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f145493a;

        public C39897c(InterfaceC39659o interfaceC39659o) {
            this.f145493a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162113f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162113f(AbstractC39923l<? super R> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e c39625e = (C39625e) this.f145493a.call(ScalarSynchronousObservable.this.f145485b);
            if (c39625e instanceof ScalarSynchronousObservable) {
                abstractC39923l.setProducer(ScalarSynchronousObservable.m162107v7(abstractC39923l, ((ScalarSynchronousObservable) c39625e).f145485b));
            } else {
                c39625e.m161157H6(C32792h.m133291f(abstractC39923l));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$f */
    public static final class C39900f<T> implements InterfaceC39671g {

        /* renamed from: a */
        public final AbstractC39923l<? super T> f145498a;

        /* renamed from: b */
        public final T f145499b;

        /* renamed from: c */
        public boolean f145500c;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (this.f145500c) {
                return;
            }
            if (j11 < 0) {
                throw new IllegalStateException("n >= required but it was " + j11);
            }
            if (j11 == 0) {
                return;
            }
            this.f145500c = true;
            AbstractC39923l<? super T> abstractC39923l = this.f145498a;
            if (abstractC39923l.isUnsubscribed()) {
                return;
            }
            T t11 = this.f145499b;
            try {
                abstractC39923l.onNext(t11);
                if (abstractC39923l.isUnsubscribed()) {
                    return;
                }
                abstractC39923l.onCompleted();
            } catch (Throwable th2) {
                C39630a.m161404g(th2, abstractC39923l, t11);
            }
        }

        public C39900f(AbstractC39923l<? super T> abstractC39923l, T t11) {
            this.f145498a = abstractC39923l;
            this.f145499b = t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$d */
    public static final class C39898d<T> implements C39625e.a<T> {

        /* renamed from: a */
        public final T f145495a;

        public C39898d(T t11) {
            this.f145495a = t11;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162114f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162114f(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC39923l.setProducer(ScalarSynchronousObservable.m162107v7(abstractC39923l, this.f145495a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.ScalarSynchronousObservable$e */
    public static final class C39899e<T> implements C39625e.a<T> {

        /* renamed from: a */
        public final T f145496a;

        /* renamed from: b */
        public final InterfaceC39659o<InterfaceC39645a, InterfaceC39924m> f145497b;

        public C39899e(T t11, InterfaceC39659o<InterfaceC39645a, InterfaceC39924m> interfaceC39659o) {
            this.f145496a = t11;
            this.f145497b = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162115f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162115f(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            abstractC39923l.setProducer(new ScalarAsyncProducer(abstractC39923l, this.f145496a, this.f145497b));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public ScalarSynchronousObservable(T t11) {
        super(C33015c.m134134G(new C39898d(t11)));
        this.f145485b = t11;
    }

    /* renamed from: u7 */
    public static <T> ScalarSynchronousObservable<T> m162106u7(T t11) {
        return new ScalarSynchronousObservable<>(t11);
    }

    /* renamed from: v7 */
    public static <T> InterfaceC39671g m162107v7(AbstractC39923l<? super T> abstractC39923l, T t11) {
        return f145484c ? new SingleProducer(abstractC39923l, t11) : new C39900f(abstractC39923l, t11);
    }

    /* renamed from: w7 */
    public T m162108w7() {
        return this.f145485b;
    }

    /* renamed from: x7 */
    public <R> C39625e<R> m162109x7(InterfaceC39659o<? super T, ? extends C39625e<? extends R>> interfaceC39659o) {
        return C39625e.m161002G6(new C39897c(interfaceC39659o));
    }

    /* renamed from: y7 */
    public C39625e<T> m162110y7(AbstractC39672h abstractC39672h) {
        return C39625e.m161002G6(new C39899e(this.f145485b, abstractC39672h instanceof C39866b ? new C39895a((C39866b) abstractC39672h) : new C39896b(abstractC39672h)));
    }
}
