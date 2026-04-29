package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.producers.C7075a;
import p336rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7017o0<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<T> f21659a;

    /* renamed from: b */
    public final long f21660b;

    /* renamed from: c */
    public final TimeUnit f21661c;

    /* renamed from: d */
    public final AbstractC6889h f21662d;

    /* renamed from: e */
    public final C6842e<? extends T> f21663e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o0$a */
    public static final class a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21664f;

        /* renamed from: g */
        public final C7075a f21665g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21664f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21664f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21664f.onNext(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21665g.m23621c(interfaceC6888g);
        }

        public a(AbstractC7140l<? super T> abstractC7140l, C7075a c7075a) {
            this.f21664f = abstractC7140l;
            this.f21665g = c7075a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o0$b */
    public static final class b<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21666f;

        /* renamed from: g */
        public final long f21667g;

        /* renamed from: h */
        public final TimeUnit f21668h;

        /* renamed from: i */
        public final AbstractC6889h.a f21669i;

        /* renamed from: j */
        public final C6842e<? extends T> f21670j;

        /* renamed from: k */
        public final C7075a f21671k = new C7075a();

        /* renamed from: l */
        public final AtomicLong f21672l = new AtomicLong();

        /* renamed from: m */
        public final SequentialSubscription f21673m;

        /* renamed from: n */
        public final SequentialSubscription f21674n;

        /* renamed from: o */
        public long f21675o;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.o0$b$a */
        public final class a implements InterfaceC6862a {

            /* renamed from: a */
            public final long f21676a;

            public a(long j9) {
                this.f21676a = j9;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.m23469J(this.f21676a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: J */
        public void m23469J(long j9) {
            if (this.f21672l.compareAndSet(j9, Long.MAX_VALUE)) {
                unsubscribe();
                if (this.f21670j == null) {
                    this.f21666f.onError(new TimeoutException());
                    return;
                }
                long j10 = this.f21675o;
                if (j10 != 0) {
                    this.f21671k.m23620b(j10);
                }
                a aVar = new a(this.f21666f, this.f21671k);
                if (this.f21674n.replace(aVar)) {
                    this.f21670j.m22902p5(aVar);
                }
            }
        }

        /* renamed from: K */
        public void m23470K(long j9) {
            this.f21673m.replace(this.f21669i.schedule(new a(j9), this.f21667g, this.f21668h));
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21672l.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f21673m.unsubscribe();
                this.f21666f.onCompleted();
                this.f21669i.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21672l.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C5874c.m19755I(th);
                return;
            }
            this.f21673m.unsubscribe();
            this.f21666f.onError(th);
            this.f21669i.unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long j9 = this.f21672l.get();
            if (j9 != Long.MAX_VALUE) {
                long j10 = j9 + 1;
                if (this.f21672l.compareAndSet(j9, j10)) {
                    InterfaceC7141m interfaceC7141m = this.f21673m.get();
                    if (interfaceC7141m != null) {
                        interfaceC7141m.unsubscribe();
                    }
                    this.f21675o++;
                    this.f21666f.onNext(t9);
                    m23470K(j10);
                }
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21671k.m23621c(interfaceC6888g);
        }

        public b(AbstractC7140l<? super T> abstractC7140l, long j9, TimeUnit timeUnit, AbstractC6889h.a aVar, C6842e<? extends T> c6842e) {
            this.f21666f = abstractC7140l;
            this.f21667g = j9;
            this.f21668h = timeUnit;
            this.f21669i = aVar;
            this.f21670j = c6842e;
            SequentialSubscription sequentialSubscription = new SequentialSubscription();
            this.f21673m = sequentialSubscription;
            this.f21674n = new SequentialSubscription(this);
            m23799l(aVar);
            m23799l(sequentialSubscription);
        }
    }

    public C7017o0(C6842e<T> c6842e, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h, C6842e<? extends T> c6842e2) {
        this.f21659a = c6842e;
        this.f21660b = j9;
        this.f21661c = timeUnit;
        this.f21662d = abstractC6889h;
        this.f21663e = c6842e2;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23468f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23468f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f21660b, this.f21661c, this.f21662d.mo19979a(), this.f21663e);
        abstractC7140l.m23799l(bVar.f21674n);
        abstractC7140l.setProducer(bVar.f21671k);
        bVar.m23470K(0L);
        this.f21659a.m22902p5(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
