package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5773z;
import f90.C5874c;
import g90.C5930c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.schedulers.C7086e;
import p336rx.internal.schedulers.C7092k;
import p336rx.internal.util.C7134j;
import p336rx.internal.util.atomic.C7122d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7033r1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final AbstractC6889h f21790a;

    /* renamed from: b */
    public final boolean f21791b;

    /* renamed from: c */
    public final int f21792c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.r1$a */
    public static class a implements C6842e.b<T, T> {

        /* renamed from: a */
        public final /* synthetic */ int f21793a;

        public a(int i9) {
            this.f21793a = i9;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7140l<? super T> abstractC7140lM23503f = m23503f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7140lM23503f;
        }

        /* renamed from: f */
        public AbstractC7140l<? super T> m23503f(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            b bVar = new b(C5930c.m19983d(), abstractC7140l, false, this.f21793a);
            bVar.m23505K();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.r1$b */
    public static final class b<T> extends AbstractC7140l<T> implements InterfaceC6862a {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21794f;

        /* renamed from: g */
        public final AbstractC6889h.a f21795g;

        /* renamed from: h */
        public final boolean f21796h;

        /* renamed from: i */
        public final Queue<Object> f21797i;

        /* renamed from: j */
        public final int f21798j;

        /* renamed from: k */
        public volatile boolean f21799k;

        /* renamed from: l */
        public final AtomicLong f21800l = new AtomicLong();

        /* renamed from: m */
        public final AtomicLong f21801m = new AtomicLong();

        /* renamed from: n */
        public Throwable f21802n;

        /* renamed from: o */
        public long f21803o;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.r1$b$a */
        public class a implements InterfaceC6888g {
            public a() {
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (j9 > 0) {
                    C6946a.m23293b(b.this.f21800l, j9);
                    b.this.m23506Q();
                }
            }
        }

        /* renamed from: K */
        public void m23505K() {
            AbstractC7140l<? super T> abstractC7140l = this.f21794f;
            abstractC7140l.setProducer(new a());
            abstractC7140l.m23799l(this.f21795g);
            abstractC7140l.m23799l(this);
        }

        /* renamed from: Q */
        public void m23506Q() {
            if (this.f21801m.getAndIncrement() == 0) {
                this.f21795g.schedule(this);
            }
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            long j9 = this.f21803o;
            Queue<Object> queue = this.f21797i;
            AbstractC7140l<? super T> abstractC7140l = this.f21794f;
            long jAddAndGet = 1;
            do {
                long j10 = this.f21800l.get();
                while (j10 != j9) {
                    boolean z9 = this.f21799k;
                    Object objPoll = queue.poll();
                    boolean z10 = objPoll == null;
                    if (m23504J(z9, z10, abstractC7140l, queue)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (z10) {
                        break;
                    }
                    abstractC7140l.onNext((Object) NotificationLite.m23145e(objPoll));
                    j9++;
                    if (j9 == this.f21798j) {
                        long jM23300i = C6946a.m23300i(this.f21800l, j9);
                        m23798E(j9);
                        j10 = jM23300i;
                        j9 = 0;
                    }
                }
                if (j10 == j9 && m23504J(this.f21799k, queue.isEmpty(), abstractC7140l, queue)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    this.f21803o = j9;
                    jAddAndGet = this.f21801m.addAndGet(-jAddAndGet);
                }
            } while (jAddAndGet != 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public b(AbstractC6889h abstractC6889h, AbstractC7140l<? super T> abstractC7140l, boolean z9, int i9) {
            this.f21794f = abstractC7140l;
            this.f21795g = abstractC6889h.mo19979a();
            this.f21796h = z9;
            i9 = i9 <= 0 ? C7134j.f22337d : i9;
            this.f21798j = i9 - (i9 >> 2);
            if (C5761n0.m19315f()) {
                this.f21797i = new C5773z(i9);
            } else {
                this.f21797i = new C7122d(i9);
            }
            m23798E(i9);
        }

        /* renamed from: J */
        public boolean m23504J(boolean z9, boolean z10, AbstractC7140l<? super T> abstractC7140l, Queue<Object> queue) {
            if (abstractC7140l.isUnsubscribed()) {
                queue.clear();
                return true;
            }
            if (z9) {
                if (this.f21796h) {
                    if (z10) {
                        Throwable th = this.f21802n;
                        try {
                            if (th != null) {
                                abstractC7140l.onError(th);
                            } else {
                                abstractC7140l.onCompleted();
                            }
                            return false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return false;
                }
                Throwable th3 = this.f21802n;
                if (th3 != null) {
                    queue.clear();
                    try {
                        abstractC7140l.onError(th3);
                        return true;
                    } finally {
                    }
                }
                if (z10) {
                    try {
                        abstractC7140l.onCompleted();
                        return true;
                    } finally {
                    }
                }
                return false;
            }
            return false;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (!isUnsubscribed() && !this.f21799k) {
                this.f21799k = true;
                m23506Q();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (!isUnsubscribed() && !this.f21799k) {
                this.f21802n = th;
                this.f21799k = true;
                m23506Q();
                return;
            }
            C5874c.m19755I(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (!isUnsubscribed() && !this.f21799k) {
                if (!this.f21797i.offer(NotificationLite.m23150j(t9))) {
                    onError(new MissingBackpressureException());
                } else {
                    m23506Q();
                }
            }
        }
    }

    public C7033r1(AbstractC6889h abstractC6889h, boolean z9) {
        this(abstractC6889h, z9, C7134j.f22337d);
    }

    public C7033r1(AbstractC6889h abstractC6889h, boolean z9, int i9) {
        this.f21790a = abstractC6889h;
        this.f21791b = z9;
        this.f21792c = i9 <= 0 ? C7134j.f22337d : i9;
    }

    /* renamed from: g */
    public static <T> C6842e.b<T, T> m23501g(int i9) {
        return new a(i9);
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23502f = m23502f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23502f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23502f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h abstractC6889h = this.f21790a;
        if (abstractC6889h instanceof C7086e) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7140l;
        }
        if (abstractC6889h instanceof C7092k) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7140l;
        }
        b bVar = new b(abstractC6889h, abstractC7140l, this.f21791b, this.f21792c);
        bVar.m23505K();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
