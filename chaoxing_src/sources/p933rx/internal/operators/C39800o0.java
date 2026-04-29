package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.producers.C39858a;
import p933rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39800o0<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<T> f144883a;

    /* renamed from: b */
    public final long f144884b;

    /* renamed from: c */
    public final TimeUnit f144885c;

    /* renamed from: d */
    public final AbstractC39672h f144886d;

    /* renamed from: e */
    public final C39625e<? extends T> f144887e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o0$a */
    public static final class a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144888f;

        /* renamed from: g */
        public final C39858a f144889g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144888f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144888f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144888f.onNext(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144889g.m162067c(interfaceC39671g);
        }

        public a(AbstractC39923l<? super T> abstractC39923l, C39858a c39858a) {
            this.f144888f = abstractC39923l;
            this.f144889g = c39858a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o0$b */
    public static final class b<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144890f;

        /* renamed from: g */
        public final long f144891g;

        /* renamed from: h */
        public final TimeUnit f144892h;

        /* renamed from: i */
        public final AbstractC39672h.a f144893i;

        /* renamed from: j */
        public final C39625e<? extends T> f144894j;

        /* renamed from: k */
        public final C39858a f144895k = new C39858a();

        /* renamed from: l */
        public final AtomicLong f144896l = new AtomicLong();

        /* renamed from: m */
        public final SequentialSubscription f144897m;

        /* renamed from: n */
        public final SequentialSubscription f144898n;

        /* renamed from: o */
        public long f144899o;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.o0$b$a */
        public final class a implements InterfaceC39645a {

            /* renamed from: a */
            public final long f144900a;

            public a(long j11) {
                this.f144900a = j11;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.m161915J(this.f144900a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: J */
        public void m161915J(long j11) {
            if (this.f144896l.compareAndSet(j11, Long.MAX_VALUE)) {
                unsubscribe();
                if (this.f144894j == null) {
                    this.f144890f.onError(new TimeoutException());
                    return;
                }
                long j12 = this.f144899o;
                if (j12 != 0) {
                    this.f144895k.m162066b(j12);
                }
                a aVar = new a(this.f144890f, this.f144895k);
                if (this.f144898n.replace(aVar)) {
                    this.f144894j.m161348p5(aVar);
                }
            }
        }

        /* renamed from: K */
        public void m161916K(long j11) {
            this.f144897m.replace(this.f144893i.schedule(new a(j11), this.f144891g, this.f144892h));
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144896l.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f144897m.unsubscribe();
                this.f144890f.onCompleted();
                this.f144893i.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144896l.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C33015c.m134136I(th2);
                return;
            }
            this.f144897m.unsubscribe();
            this.f144890f.onError(th2);
            this.f144893i.unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long j11 = this.f144896l.get();
            if (j11 != Long.MAX_VALUE) {
                long j12 = j11 + 1;
                if (this.f144896l.compareAndSet(j11, j12)) {
                    InterfaceC39924m interfaceC39924m = this.f144897m.get();
                    if (interfaceC39924m != null) {
                        interfaceC39924m.unsubscribe();
                    }
                    this.f144899o++;
                    this.f144890f.onNext(t11);
                    m161916K(j12);
                }
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144895k.m162067c(interfaceC39671g);
        }

        public b(AbstractC39923l<? super T> abstractC39923l, long j11, TimeUnit timeUnit, AbstractC39672h.a aVar, C39625e<? extends T> c39625e) {
            this.f144890f = abstractC39923l;
            this.f144891g = j11;
            this.f144892h = timeUnit;
            this.f144893i = aVar;
            this.f144894j = c39625e;
            SequentialSubscription sequentialSubscription = new SequentialSubscription();
            this.f144897m = sequentialSubscription;
            this.f144898n = new SequentialSubscription(this);
            m162245l(aVar);
            m162245l(sequentialSubscription);
        }
    }

    public C39800o0(C39625e<T> c39625e, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h, C39625e<? extends T> c39625e2) {
        this.f144883a = c39625e;
        this.f144884b = j11;
        this.f144885c = timeUnit;
        this.f144886d = abstractC39672h;
        this.f144887e = c39625e2;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161914f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161914f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f144884b, this.f144885c, this.f144886d.mo135074a(), this.f144887e);
        abstractC39923l.m162245l(bVar.f144898n);
        abstractC39923l.setProducer(bVar.f144895k);
        bVar.m161916K(0L);
        this.f144883a.m161348p5(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
