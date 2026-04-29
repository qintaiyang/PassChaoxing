package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceCallableC6875n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7013n1<T, R> implements C6842e.b<R, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, ? extends R> f21633a;

    /* renamed from: b */
    public final InterfaceC6876o<? super Throwable, ? extends R> f21634b;

    /* renamed from: c */
    public final InterfaceCallableC6875n<? extends R> f21635c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n1$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ b f21636a;

        public a(b bVar) {
            this.f21636a = bVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21636a.m23464K(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n1$b */
    public static final class b<T, R> extends AbstractC7140l<T> {

        /* renamed from: o */
        public static final long f21638o = Long.MIN_VALUE;

        /* renamed from: p */
        public static final long f21639p = Long.MAX_VALUE;

        /* renamed from: f */
        public final AbstractC7140l<? super R> f21640f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends R> f21641g;

        /* renamed from: h */
        public final InterfaceC6876o<? super Throwable, ? extends R> f21642h;

        /* renamed from: i */
        public final InterfaceCallableC6875n<? extends R> f21643i;

        /* renamed from: j */
        public final AtomicLong f21644j = new AtomicLong();

        /* renamed from: k */
        public final AtomicLong f21645k = new AtomicLong();

        /* renamed from: l */
        public final AtomicReference<InterfaceC6888g> f21646l = new AtomicReference<>();

        /* renamed from: m */
        public long f21647m;

        /* renamed from: n */
        public R f21648n;

        /* renamed from: J */
        public void m23463J() {
            long j9 = this.f21647m;
            if (j9 == 0 || this.f21646l.get() == null) {
                return;
            }
            C6946a.m23300i(this.f21644j, j9);
        }

        /* renamed from: K */
        public void m23464K(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
            if (j9 == 0) {
                return;
            }
            while (true) {
                long j10 = this.f21644j.get();
                if ((j10 & Long.MIN_VALUE) != 0) {
                    long j11 = Long.MAX_VALUE & j10;
                    if (this.f21644j.compareAndSet(j10, Long.MIN_VALUE | C6946a.m23292a(j11, j9))) {
                        if (j11 == 0) {
                            if (!this.f21640f.isUnsubscribed()) {
                                this.f21640f.onNext(this.f21648n);
                            }
                            if (this.f21640f.isUnsubscribed()) {
                                return;
                            }
                            this.f21640f.onCompleted();
                            return;
                        }
                        return;
                    }
                } else {
                    if (this.f21644j.compareAndSet(j10, C6946a.m23292a(j10, j9))) {
                        AtomicReference<InterfaceC6888g> atomicReference = this.f21646l;
                        InterfaceC6888g interfaceC6888g = atomicReference.get();
                        if (interfaceC6888g != null) {
                            interfaceC6888g.request(j9);
                            return;
                        }
                        C6946a.m23293b(this.f21645k, j9);
                        InterfaceC6888g interfaceC6888g2 = atomicReference.get();
                        if (interfaceC6888g2 != null) {
                            long andSet = this.f21645k.getAndSet(0L);
                            if (andSet != 0) {
                                interfaceC6888g2.request(andSet);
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
        public void m23465Q() {
            long j9;
            do {
                j9 = this.f21644j.get();
                if ((j9 & Long.MIN_VALUE) != 0) {
                    return;
                }
            } while (!this.f21644j.compareAndSet(j9, Long.MIN_VALUE | j9));
            if (j9 != 0 || this.f21646l.get() == null) {
                if (!this.f21640f.isUnsubscribed()) {
                    this.f21640f.onNext(this.f21648n);
                }
                if (this.f21640f.isUnsubscribed()) {
                    return;
                }
                this.f21640f.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                this.f21647m++;
                this.f21640f.onNext(this.f21641g.call(t9));
            } catch (Throwable th) {
                C6847a.m22958g(th, this.f21640f, t9);
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            if (!C0764k.m594a(this.f21646l, null, interfaceC6888g)) {
                throw new IllegalStateException("Producer already set!");
            }
            long andSet = this.f21645k.getAndSet(0L);
            if (andSet != 0) {
                interfaceC6888g.request(andSet);
            }
        }

        public b(AbstractC7140l<? super R> abstractC7140l, InterfaceC6876o<? super T, ? extends R> interfaceC6876o, InterfaceC6876o<? super Throwable, ? extends R> interfaceC6876o2, InterfaceCallableC6875n<? extends R> interfaceCallableC6875n) {
            this.f21640f = abstractC7140l;
            this.f21641g = interfaceC6876o;
            this.f21642h = interfaceC6876o2;
            this.f21643i = interfaceCallableC6875n;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            m23463J();
            try {
                this.f21648n = this.f21643i.call();
            } catch (Throwable th) {
                C6847a.m22957f(th, this.f21640f);
            }
            m23465Q();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            m23463J();
            try {
                this.f21648n = this.f21642h.call(th);
            } catch (Throwable th2) {
                C6847a.m22958g(th2, this.f21640f, th);
            }
            m23465Q();
        }
    }

    public C7013n1(InterfaceC6876o<? super T, ? extends R> interfaceC6876o, InterfaceC6876o<? super Throwable, ? extends R> interfaceC6876o2, InterfaceCallableC6875n<? extends R> interfaceCallableC6875n) {
        this.f21633a = interfaceC6876o;
        this.f21634b = interfaceC6876o2;
        this.f21635c = interfaceCallableC6875n;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23462f = m23462f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23462f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23462f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f21633a, this.f21634b, this.f21635c);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.setProducer(new a(bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
