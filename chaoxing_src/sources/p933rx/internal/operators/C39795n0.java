package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.operators.C39800o0;
import p933rx.internal.producers.C39858a;
import p933rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39795n0<T, U, V> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<T> f144842a;

    /* renamed from: b */
    public final C39625e<U> f144843b;

    /* renamed from: c */
    public final InterfaceC39659o<? super T, ? extends C39625e<V>> f144844c;

    /* renamed from: d */
    public final C39625e<? extends T> f144845d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n0$a */
    public static final class a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144846f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends C39625e<?>> f144847g;

        /* renamed from: h */
        public final C39625e<? extends T> f144848h;

        /* renamed from: i */
        public final C39858a f144849i = new C39858a();

        /* renamed from: j */
        public final AtomicLong f144850j = new AtomicLong();

        /* renamed from: k */
        public final SequentialSubscription f144851k;

        /* renamed from: l */
        public final SequentialSubscription f144852l;

        /* renamed from: m */
        public long f144853m;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.n0$a$a, reason: collision with other inner class name */
        public final class C42302a extends AbstractC39923l<Object> {

            /* renamed from: f */
            public final long f144854f;

            /* renamed from: g */
            public boolean f144855g;

            public C42302a(long j11) {
                this.f144854f = j11;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                if (this.f144855g) {
                    return;
                }
                this.f144855g = true;
                a.this.m161905J(this.f144854f);
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                if (this.f144855g) {
                    C33015c.m134136I(th2);
                } else {
                    this.f144855g = true;
                    a.this.m161906K(this.f144854f, th2);
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(Object obj) {
                if (this.f144855g) {
                    return;
                }
                this.f144855g = true;
                unsubscribe();
                a.this.m161905J(this.f144854f);
            }
        }

        /* renamed from: J */
        public void m161905J(long j11) {
            if (this.f144850j.compareAndSet(j11, Long.MAX_VALUE)) {
                unsubscribe();
                if (this.f144848h == null) {
                    this.f144846f.onError(new TimeoutException());
                    return;
                }
                long j12 = this.f144853m;
                if (j12 != 0) {
                    this.f144849i.m162066b(j12);
                }
                C39800o0.a aVar = new C39800o0.a(this.f144846f, this.f144849i);
                if (this.f144852l.replace(aVar)) {
                    this.f144848h.m161348p5(aVar);
                }
            }
        }

        /* renamed from: K */
        public void m161906K(long j11, Throwable th2) {
            if (!this.f144850j.compareAndSet(j11, Long.MAX_VALUE)) {
                C33015c.m134136I(th2);
            } else {
                unsubscribe();
                this.f144846f.onError(th2);
            }
        }

        /* renamed from: Q */
        public void m161907Q(C39625e<?> c39625e) {
            if (c39625e != null) {
                C42302a c42302a = new C42302a(0L);
                if (this.f144851k.replace(c42302a)) {
                    c39625e.m161348p5(c42302a);
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144850j.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f144851k.unsubscribe();
                this.f144846f.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144850j.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C33015c.m134136I(th2);
            } else {
                this.f144851k.unsubscribe();
                this.f144846f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long j11 = this.f144850j.get();
            if (j11 != Long.MAX_VALUE) {
                long j12 = j11 + 1;
                if (this.f144850j.compareAndSet(j11, j12)) {
                    InterfaceC39924m interfaceC39924m = this.f144851k.get();
                    if (interfaceC39924m != null) {
                        interfaceC39924m.unsubscribe();
                    }
                    this.f144846f.onNext(t11);
                    this.f144853m++;
                    try {
                        C39625e<?> c39625eCall = this.f144847g.call(t11);
                        if (c39625eCall == null) {
                            throw new NullPointerException("The itemTimeoutIndicator returned a null Observable");
                        }
                        C42302a c42302a = new C42302a(j12);
                        if (this.f144851k.replace(c42302a)) {
                            c39625eCall.m161348p5(c42302a);
                        }
                    } catch (Throwable th2) {
                        C39630a.m161402e(th2);
                        unsubscribe();
                        this.f144850j.getAndSet(Long.MAX_VALUE);
                        this.f144846f.onError(th2);
                    }
                }
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144849i.m162067c(interfaceC39671g);
        }

        public a(AbstractC39923l<? super T> abstractC39923l, InterfaceC39659o<? super T, ? extends C39625e<?>> interfaceC39659o, C39625e<? extends T> c39625e) {
            this.f144846f = abstractC39923l;
            this.f144847g = interfaceC39659o;
            this.f144848h = c39625e;
            SequentialSubscription sequentialSubscription = new SequentialSubscription();
            this.f144851k = sequentialSubscription;
            this.f144852l = new SequentialSubscription(this);
            m162245l(sequentialSubscription);
        }
    }

    public C39795n0(C39625e<T> c39625e, C39625e<U> c39625e2, InterfaceC39659o<? super T, ? extends C39625e<V>> interfaceC39659o, C39625e<? extends T> c39625e3) {
        this.f144842a = c39625e;
        this.f144843b = c39625e2;
        this.f144844c = interfaceC39659o;
        this.f144845d = c39625e3;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161904f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161904f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, this.f144844c, this.f144845d);
        abstractC39923l.m162245l(aVar.f144852l);
        abstractC39923l.setProducer(aVar.f144849i);
        aVar.m161907Q(this.f144843b);
        this.f144842a.m161348p5(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
