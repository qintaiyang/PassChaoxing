package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceCallableC39658n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39796n1<T, R> implements C39625e.b<R, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, ? extends R> f144857a;

    /* renamed from: b */
    public final InterfaceC39659o<? super Throwable, ? extends R> f144858b;

    /* renamed from: c */
    public final InterfaceCallableC39658n<? extends R> f144859c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n1$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ b f144860a;

        public a(b bVar) {
            this.f144860a = bVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144860a.m161910K(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n1$b */
    public static final class b<T, R> extends AbstractC39923l<T> {

        /* renamed from: o */
        public static final long f144862o = Long.MIN_VALUE;

        /* renamed from: p */
        public static final long f144863p = Long.MAX_VALUE;

        /* renamed from: f */
        public final AbstractC39923l<? super R> f144864f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends R> f144865g;

        /* renamed from: h */
        public final InterfaceC39659o<? super Throwable, ? extends R> f144866h;

        /* renamed from: i */
        public final InterfaceCallableC39658n<? extends R> f144867i;

        /* renamed from: j */
        public final AtomicLong f144868j = new AtomicLong();

        /* renamed from: k */
        public final AtomicLong f144869k = new AtomicLong();

        /* renamed from: l */
        public final AtomicReference<InterfaceC39671g> f144870l = new AtomicReference<>();

        /* renamed from: m */
        public long f144871m;

        /* renamed from: n */
        public R f144872n;

        /* renamed from: J */
        public void m161909J() {
            long j11 = this.f144871m;
            if (j11 == 0 || this.f144870l.get() == null) {
                return;
            }
            C39729a.m161746i(this.f144868j, j11);
        }

        /* renamed from: K */
        public void m161910K(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
            if (j11 == 0) {
                return;
            }
            while (true) {
                long j12 = this.f144868j.get();
                if ((j12 & Long.MIN_VALUE) != 0) {
                    long j13 = Long.MAX_VALUE & j12;
                    if (this.f144868j.compareAndSet(j12, Long.MIN_VALUE | C39729a.m161738a(j13, j11))) {
                        if (j13 == 0) {
                            if (!this.f144864f.isUnsubscribed()) {
                                this.f144864f.onNext(this.f144872n);
                            }
                            if (this.f144864f.isUnsubscribed()) {
                                return;
                            }
                            this.f144864f.onCompleted();
                            return;
                        }
                        return;
                    }
                } else {
                    if (this.f144868j.compareAndSet(j12, C39729a.m161738a(j12, j11))) {
                        AtomicReference<InterfaceC39671g> atomicReference = this.f144870l;
                        InterfaceC39671g interfaceC39671g = atomicReference.get();
                        if (interfaceC39671g != null) {
                            interfaceC39671g.request(j11);
                            return;
                        }
                        C39729a.m161739b(this.f144869k, j11);
                        InterfaceC39671g interfaceC39671g2 = atomicReference.get();
                        if (interfaceC39671g2 != null) {
                            long andSet = this.f144869k.getAndSet(0L);
                            if (andSet != 0) {
                                interfaceC39671g2.request(andSet);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }

        /* renamed from: Q */
        public void m161911Q() {
            long j11;
            do {
                j11 = this.f144868j.get();
                if ((j11 & Long.MIN_VALUE) != 0) {
                    return;
                }
            } while (!this.f144868j.compareAndSet(j11, Long.MIN_VALUE | j11));
            if (j11 != 0 || this.f144870l.get() == null) {
                if (!this.f144864f.isUnsubscribed()) {
                    this.f144864f.onNext(this.f144872n);
                }
                if (this.f144864f.isUnsubscribed()) {
                    return;
                }
                this.f144864f.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                this.f144871m++;
                this.f144864f.onNext(this.f144865g.call(t11));
            } catch (Throwable th2) {
                C39630a.m161404g(th2, this.f144864f, t11);
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            if (!C0959k.m1530a(this.f144870l, null, interfaceC39671g)) {
                throw new IllegalStateException("Producer already set!");
            }
            long andSet = this.f144869k.getAndSet(0L);
            if (andSet != 0) {
                interfaceC39671g.request(andSet);
            }
        }

        public b(AbstractC39923l<? super R> abstractC39923l, InterfaceC39659o<? super T, ? extends R> interfaceC39659o, InterfaceC39659o<? super Throwable, ? extends R> interfaceC39659o2, InterfaceCallableC39658n<? extends R> interfaceCallableC39658n) {
            this.f144864f = abstractC39923l;
            this.f144865g = interfaceC39659o;
            this.f144866h = interfaceC39659o2;
            this.f144867i = interfaceCallableC39658n;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            m161909J();
            try {
                this.f144872n = this.f144867i.call();
            } catch (Throwable th2) {
                C39630a.m161403f(th2, this.f144864f);
            }
            m161911Q();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            m161909J();
            try {
                this.f144872n = this.f144866h.call(th2);
            } catch (Throwable th3) {
                C39630a.m161404g(th3, this.f144864f, th2);
            }
            m161911Q();
        }
    }

    public C39796n1(InterfaceC39659o<? super T, ? extends R> interfaceC39659o, InterfaceC39659o<? super Throwable, ? extends R> interfaceC39659o2, InterfaceCallableC39658n<? extends R> interfaceCallableC39658n) {
        this.f144857a = interfaceC39659o;
        this.f144858b = interfaceC39659o2;
        this.f144859c = interfaceCallableC39658n;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161908f = m161908f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161908f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161908f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f144857a, this.f144858b, this.f144859c);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.setProducer(new a(bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
