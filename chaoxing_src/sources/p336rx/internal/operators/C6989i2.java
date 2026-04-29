package p336rx.internal.operators;

import android.R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.CompositeException;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.util.C7134j;
import p336rx.internal.util.atomic.C7123e;
import p336rx.subscriptions.C7166d;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.i2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6989i2<T> implements C6842e.b<T, C6842e<? extends T>> {

    /* renamed from: a */
    public final boolean f21477a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i2$a */
    public static final class a {

        /* renamed from: a */
        public static final C6989i2<Object> f21478a = new C6989i2<>(false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i2$b */
    public static final class b {

        /* renamed from: a */
        public static final C6989i2<Object> f21479a = new C6989i2<>(true);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i2$c */
    public static final class c<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final long f21480f;

        /* renamed from: g */
        public final d<T> f21481g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21481g.m23413S(this.f21480f);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21481g.m23416V(th, this.f21480f);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21481g.m23415U(t9, this);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21481g.m23418X(interfaceC6888g, this.f21480f);
        }

        public c(long j9, d<T> dVar) {
            this.f21480f = j9;
            this.f21481g = dVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i2$d */
    public static final class d<T> extends AbstractC7140l<C6842e<? extends T>> {

        /* renamed from: r */
        public static final Throwable f21482r = new Throwable("Terminal error");

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21483f;

        /* renamed from: h */
        public final boolean f21485h;

        /* renamed from: k */
        public boolean f21488k;

        /* renamed from: l */
        public boolean f21489l;

        /* renamed from: m */
        public long f21490m;

        /* renamed from: n */
        public InterfaceC6888g f21491n;

        /* renamed from: o */
        public volatile boolean f21492o;

        /* renamed from: p */
        public Throwable f21493p;

        /* renamed from: q */
        public boolean f21494q;

        /* renamed from: g */
        public final C7166d f21484g = new C7166d();

        /* renamed from: i */
        public final AtomicLong f21486i = new AtomicLong();

        /* renamed from: j */
        public final C7123e<Object> f21487j = new C7123e<>(C7134j.f22337d);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.i2$d$a */
        public class a implements InterfaceC6862a {
            public a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                d.this.m23412Q();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.i2$d$b */
        public class b implements InterfaceC6888g {
            public b() {
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (j9 > 0) {
                    d.this.m23411K(j9);
                } else {
                    if (j9 >= 0) {
                        return;
                    }
                    throw new IllegalArgumentException("n >= 0 expected but it was " + j9);
                }
            }
        }

        /* renamed from: K */
        public void m23411K(long j9) {
            InterfaceC6888g interfaceC6888g;
            synchronized (this) {
                interfaceC6888g = this.f21491n;
                this.f21490m = C6946a.m23292a(this.f21490m, j9);
            }
            if (interfaceC6888g != null) {
                interfaceC6888g.request(j9);
            }
            m23414T();
        }

        /* renamed from: Q */
        public void m23412Q() {
            synchronized (this) {
                this.f21491n = null;
            }
        }

        /* renamed from: S */
        public void m23413S(long j9) {
            synchronized (this) {
                try {
                    if (this.f21486i.get() != j9) {
                        return;
                    }
                    this.f21494q = false;
                    this.f21491n = null;
                    m23414T();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: U */
        public void m23415U(T t9, c<T> cVar) {
            synchronized (this) {
                try {
                    if (this.f21486i.get() != cVar.f21480f) {
                        return;
                    }
                    this.f21487j.m23707o(cVar, NotificationLite.m23150j(t9));
                    m23414T();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: V */
        public void m23416V(Throwable th, long j9) {
            boolean zM23421a0;
            synchronized (this) {
                try {
                    if (this.f21486i.get() == j9) {
                        zM23421a0 = m23421a0(th);
                        this.f21494q = false;
                        this.f21491n = null;
                    } else {
                        zM23421a0 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (zM23421a0) {
                m23414T();
            } else {
                m23420Z(th);
            }
        }

        /* renamed from: X */
        public void m23418X(InterfaceC6888g interfaceC6888g, long j9) {
            synchronized (this) {
                try {
                    if (this.f21486i.get() != j9) {
                        return;
                    }
                    long j10 = this.f21490m;
                    this.f21491n = interfaceC6888g;
                    interfaceC6888g.request(j10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21492o = true;
            m23414T();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            boolean zM23421a0;
            synchronized (this) {
                zM23421a0 = m23421a0(th);
            }
            if (!zM23421a0) {
                m23420Z(th);
            } else {
                this.f21492o = true;
                m23414T();
            }
        }

        /* renamed from: J */
        public boolean m23410J(boolean z9, boolean z10, Throwable th, C7123e<Object> c7123e, AbstractC7140l<? super T> abstractC7140l, boolean z11) {
            if (this.f21485h) {
                if (!z9 || z10 || !z11) {
                    return false;
                }
                if (th != null) {
                    abstractC7140l.onError(th);
                } else {
                    abstractC7140l.onCompleted();
                }
                return true;
            }
            if (th != null) {
                c7123e.clear();
                abstractC7140l.onError(th);
                return true;
            }
            if (!z9 || z10 || !z11) {
                return false;
            }
            abstractC7140l.onCompleted();
            return true;
        }

        /* renamed from: T */
        public void m23414T() {
            Throwable th;
            Throwable th2;
            synchronized (this) {
                try {
                    if (this.f21488k) {
                        this.f21489l = true;
                        return;
                    }
                    this.f21488k = true;
                    boolean z9 = this.f21494q;
                    long j9 = this.f21490m;
                    Throwable th3 = this.f21493p;
                    if (th3 != null && th3 != (th2 = f21482r) && !this.f21485h) {
                        this.f21493p = th2;
                    }
                    C7123e<Object> c7123e = this.f21487j;
                    AtomicLong atomicLong = this.f21486i;
                    AbstractC7140l<? super T> abstractC7140l = this.f21483f;
                    long j10 = j9;
                    boolean z10 = this.f21492o;
                    boolean z11 = z9;
                    while (true) {
                        long j11 = 0;
                        while (j11 != j10) {
                            if (abstractC7140l.isUnsubscribed()) {
                                return;
                            }
                            boolean zIsEmpty = c7123e.isEmpty();
                            if (m23410J(z10, z11, th3, c7123e, abstractC7140l, zIsEmpty)) {
                                return;
                            }
                            if (zIsEmpty) {
                                break;
                            }
                            c cVar = (c) c7123e.poll();
                            R.bool boolVar = (Object) NotificationLite.m23145e(c7123e.poll());
                            if (atomicLong.get() == cVar.f21480f) {
                                abstractC7140l.onNext(boolVar);
                                j11++;
                            }
                        }
                        if (j11 == j10 && (abstractC7140l.isUnsubscribed() || m23410J(this.f21492o, z11, th3, c7123e, abstractC7140l, c7123e.isEmpty()))) {
                            return;
                        }
                        synchronized (this) {
                            try {
                                long j12 = this.f21490m;
                                if (j12 != Long.MAX_VALUE) {
                                    j12 -= j11;
                                    this.f21490m = j12;
                                }
                                j10 = j12;
                                if (!this.f21489l) {
                                    this.f21488k = false;
                                    return;
                                }
                                this.f21489l = false;
                                z10 = this.f21492o;
                                z11 = this.f21494q;
                                th3 = this.f21493p;
                                if (th3 != null && th3 != (th = f21482r) && !this.f21485h) {
                                    this.f21493p = th;
                                }
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: W */
        public void m23417W() {
            this.f21483f.m23799l(this.f21484g);
            this.f21483f.m23799l(C7167e.m23964a(new a()));
            this.f21483f.setProducer(new b());
        }

        @Override // p336rx.InterfaceC6848f
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public void onNext(C6842e<? extends T> c6842e) {
            c cVar;
            long jIncrementAndGet = this.f21486i.incrementAndGet();
            InterfaceC7141m interfaceC7141mM23962a = this.f21484g.m23962a();
            if (interfaceC7141mM23962a != null) {
                interfaceC7141mM23962a.unsubscribe();
            }
            synchronized (this) {
                cVar = new c(jIncrementAndGet, this);
                this.f21494q = true;
                this.f21491n = null;
            }
            this.f21484g.m23963b(cVar);
            c6842e.m22711H6(cVar);
        }

        /* renamed from: a0 */
        public boolean m23421a0(Throwable th) {
            Throwable th2 = this.f21493p;
            if (th2 == f21482r) {
                return false;
            }
            if (th2 == null) {
                this.f21493p = th;
            } else if (th2 instanceof CompositeException) {
                ArrayList arrayList = new ArrayList(((CompositeException) th2).getExceptions());
                arrayList.add(th);
                this.f21493p = new CompositeException(arrayList);
            } else {
                this.f21493p = new CompositeException(th2, th);
            }
            return true;
        }

        public d(AbstractC7140l<? super T> abstractC7140l, boolean z9) {
            this.f21483f = abstractC7140l;
            this.f21485h = z9;
        }

        /* renamed from: Z */
        public void m23420Z(Throwable th) {
            C5874c.m19755I(th);
        }
    }

    /* renamed from: g */
    public static <T> C6989i2<T> m23407g(boolean z9) {
        return z9 ? (C6989i2<T>) b.f21479a : (C6989i2<T>) a.f21478a;
    }

    public C6989i2(boolean z9) {
        this.f21477a = z9;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super C6842e<? extends T>> abstractC7140lM23408f = m23408f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23408f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super C6842e<? extends T>> m23408f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        d dVar = new d(abstractC7140l, this.f21477a);
        abstractC7140l.m23799l(dVar);
        dVar.m23417W();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return dVar;
    }
}
