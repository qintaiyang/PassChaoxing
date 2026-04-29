package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.operators.C7017o0;
import p336rx.internal.producers.C7075a;
import p336rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7012n0<T, U, V> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<T> f21618a;

    /* renamed from: b */
    public final C6842e<U> f21619b;

    /* renamed from: c */
    public final InterfaceC6876o<? super T, ? extends C6842e<V>> f21620c;

    /* renamed from: d */
    public final C6842e<? extends T> f21621d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n0$a */
    public static final class a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21622f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends C6842e<?>> f21623g;

        /* renamed from: h */
        public final C6842e<? extends T> f21624h;

        /* renamed from: i */
        public final C7075a f21625i = new C7075a();

        /* renamed from: j */
        public final AtomicLong f21626j = new AtomicLong();

        /* renamed from: k */
        public final SequentialSubscription f21627k;

        /* renamed from: l */
        public final SequentialSubscription f21628l;

        /* renamed from: m */
        public long f21629m;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.n0$a$a, reason: collision with other inner class name */
        public final class C8014a extends AbstractC7140l<Object> {

            /* renamed from: f */
            public final long f21630f;

            /* renamed from: g */
            public boolean f21631g;

            public C8014a(long j9) {
                this.f21630f = j9;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                if (this.f21631g) {
                    return;
                }
                this.f21631g = true;
                a.this.m23459J(this.f21630f);
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                if (this.f21631g) {
                    C5874c.m19755I(th);
                } else {
                    this.f21631g = true;
                    a.this.m23460K(this.f21630f, th);
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(Object obj) {
                if (this.f21631g) {
                    return;
                }
                this.f21631g = true;
                unsubscribe();
                a.this.m23459J(this.f21630f);
            }
        }

        /* renamed from: J */
        public void m23459J(long j9) {
            if (this.f21626j.compareAndSet(j9, Long.MAX_VALUE)) {
                unsubscribe();
                if (this.f21624h == null) {
                    this.f21622f.onError(new TimeoutException());
                    return;
                }
                long j10 = this.f21629m;
                if (j10 != 0) {
                    this.f21625i.m23620b(j10);
                }
                C7017o0.a aVar = new C7017o0.a(this.f21622f, this.f21625i);
                if (this.f21628l.replace(aVar)) {
                    this.f21624h.m22902p5(aVar);
                }
            }
        }

        /* renamed from: K */
        public void m23460K(long j9, Throwable th) {
            if (!this.f21626j.compareAndSet(j9, Long.MAX_VALUE)) {
                C5874c.m19755I(th);
            } else {
                unsubscribe();
                this.f21622f.onError(th);
            }
        }

        /* renamed from: Q */
        public void m23461Q(C6842e<?> c6842e) {
            if (c6842e != null) {
                C8014a c8014a = new C8014a(0L);
                if (this.f21627k.replace(c8014a)) {
                    c6842e.m22902p5(c8014a);
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21626j.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f21627k.unsubscribe();
                this.f21622f.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21626j.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C5874c.m19755I(th);
            } else {
                this.f21627k.unsubscribe();
                this.f21622f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long j9 = this.f21626j.get();
            if (j9 != Long.MAX_VALUE) {
                long j10 = j9 + 1;
                if (this.f21626j.compareAndSet(j9, j10)) {
                    InterfaceC7141m interfaceC7141m = this.f21627k.get();
                    if (interfaceC7141m != null) {
                        interfaceC7141m.unsubscribe();
                    }
                    this.f21622f.onNext(t9);
                    this.f21629m++;
                    try {
                        C6842e<?> c6842eCall = this.f21623g.call(t9);
                        if (c6842eCall == null) {
                            throw new NullPointerException("The itemTimeoutIndicator returned a null Observable");
                        }
                        C8014a c8014a = new C8014a(j10);
                        if (this.f21627k.replace(c8014a)) {
                            c6842eCall.m22902p5(c8014a);
                        }
                    } catch (Throwable th) {
                        C6847a.m22956e(th);
                        unsubscribe();
                        this.f21626j.getAndSet(Long.MAX_VALUE);
                        this.f21622f.onError(th);
                    }
                }
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21625i.m23621c(interfaceC6888g);
        }

        public a(AbstractC7140l<? super T> abstractC7140l, InterfaceC6876o<? super T, ? extends C6842e<?>> interfaceC6876o, C6842e<? extends T> c6842e) {
            this.f21622f = abstractC7140l;
            this.f21623g = interfaceC6876o;
            this.f21624h = c6842e;
            SequentialSubscription sequentialSubscription = new SequentialSubscription();
            this.f21627k = sequentialSubscription;
            this.f21628l = new SequentialSubscription(this);
            m23799l(sequentialSubscription);
        }
    }

    public C7012n0(C6842e<T> c6842e, C6842e<U> c6842e2, InterfaceC6876o<? super T, ? extends C6842e<V>> interfaceC6876o, C6842e<? extends T> c6842e3) {
        this.f21618a = c6842e;
        this.f21619b = c6842e2;
        this.f21620c = interfaceC6876o;
        this.f21621d = c6842e3;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23458f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23458f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, this.f21620c, this.f21621d);
        abstractC7140l.m23799l(aVar.f21628l);
        abstractC7140l.setProducer(aVar.f21625i);
        aVar.m23461Q(this.f21619b);
        this.f21618a.m22902p5(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
