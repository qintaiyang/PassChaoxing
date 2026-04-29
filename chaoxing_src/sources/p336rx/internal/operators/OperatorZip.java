package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.functions.C6887z;
import p336rx.functions.InterfaceC6877p;
import p336rx.functions.InterfaceC6878q;
import p336rx.functions.InterfaceC6879r;
import p336rx.functions.InterfaceC6880s;
import p336rx.functions.InterfaceC6881t;
import p336rx.functions.InterfaceC6882u;
import p336rx.functions.InterfaceC6883v;
import p336rx.functions.InterfaceC6884w;
import p336rx.functions.InterfaceC6885x;
import p336rx.internal.util.C7134j;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorZip<R> implements C6842e.b<R, C6842e<?>[]> {

    /* renamed from: a */
    public final InterfaceC6885x<? extends R> f21156a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Zip<R> extends AtomicLong {
        static final int THRESHOLD = (int) (C7134j.f22337d * 0.7d);
        private static final long serialVersionUID = 5995274816189928317L;
        final InterfaceC6848f<? super R> child;
        private final C7164b childSubscription;
        int emitted;
        private AtomicLong requested;
        private volatile Object[] subscribers;
        private final InterfaceC6885x<? extends R> zipFunction;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorZip$Zip$a */
        public final class C6944a extends AbstractC7140l {

            /* renamed from: f */
            public final C7134j f21157f = C7134j.m23766f();

            public C6944a() {
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                this.f21157f.m23768D();
                Zip.this.tick();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                Zip.this.child.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(Object obj) {
                try {
                    this.f21157f.m23770J(obj);
                } catch (MissingBackpressureException e10) {
                    onError(e10);
                }
                Zip.this.tick();
            }

            @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
            public void onStart() {
                m23798E(C7134j.f22337d);
            }

            /* renamed from: J */
            public void m23289J(long j9) {
                m23798E(j9);
            }
        }

        public void start(C6842e[] c6842eArr, AtomicLong atomicLong) {
            Object[] objArr = new Object[c6842eArr.length];
            for (int i9 = 0; i9 < c6842eArr.length; i9++) {
                C6944a c6944a = new C6944a();
                objArr[i9] = c6944a;
                this.childSubscription.m23955a(c6944a);
            }
            this.requested = atomicLong;
            this.subscribers = objArr;
            for (int i10 = 0; i10 < c6842eArr.length; i10++) {
                c6842eArr[i10].m22711H6((C6944a) objArr[i10]);
            }
        }

        public void tick() {
            Object[] objArr = this.subscribers;
            if (objArr == null || getAndIncrement() != 0) {
                return;
            }
            int length = objArr.length;
            InterfaceC6848f<? super R> interfaceC6848f = this.child;
            AtomicLong atomicLong = this.requested;
            while (true) {
                Object[] objArr2 = new Object[length];
                boolean z9 = true;
                for (int i9 = 0; i9 < length; i9++) {
                    C7134j c7134j = ((C6944a) objArr[i9]).f21157f;
                    Object objM23771K = c7134j.m23771K();
                    if (objM23771K == null) {
                        z9 = false;
                    } else {
                        if (c7134j.m23780i(objM23771K)) {
                            interfaceC6848f.onCompleted();
                            this.childSubscription.unsubscribe();
                            return;
                        }
                        objArr2[i9] = c7134j.m23779h(objM23771K);
                    }
                }
                if (z9 && atomicLong.get() > 0) {
                    try {
                        interfaceC6848f.onNext(this.zipFunction.call(objArr2));
                        atomicLong.decrementAndGet();
                        this.emitted++;
                        for (Object obj : objArr) {
                            C7134j c7134j2 = ((C6944a) obj).f21157f;
                            c7134j2.m23772Q();
                            if (c7134j2.m23780i(c7134j2.m23771K())) {
                                interfaceC6848f.onCompleted();
                                this.childSubscription.unsubscribe();
                                return;
                            }
                        }
                        if (this.emitted > THRESHOLD) {
                            for (Object obj2 : objArr) {
                                ((C6944a) obj2).m23289J(this.emitted);
                            }
                            this.emitted = 0;
                        }
                    } catch (Throwable th) {
                        C6847a.m22958g(th, interfaceC6848f, objArr2);
                        return;
                    }
                } else if (decrementAndGet() <= 0) {
                    return;
                }
            }
        }

        public Zip(AbstractC7140l<? super R> abstractC7140l, InterfaceC6885x<? extends R> interfaceC6885x) {
            C7164b c7164b = new C7164b();
            this.childSubscription = c7164b;
            this.child = abstractC7140l;
            this.zipFunction = interfaceC6885x;
            abstractC7140l.m23799l(c7164b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorZip$a */
    public final class C6945a extends AbstractC7140l<C6842e[]> {

        /* renamed from: f */
        public final AbstractC7140l<? super R> f21159f;

        /* renamed from: g */
        public final Zip<R> f21160g;

        /* renamed from: h */
        public final ZipProducer<R> f21161h;

        /* renamed from: i */
        public boolean f21162i;

        public C6945a(AbstractC7140l<? super R> abstractC7140l, Zip<R> zip, ZipProducer<R> zipProducer) {
            this.f21159f = abstractC7140l;
            this.f21160g = zip;
            this.f21161h = zipProducer;
        }

        @Override // p336rx.InterfaceC6848f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(C6842e[] c6842eArr) {
            if (c6842eArr == null || c6842eArr.length == 0) {
                this.f21159f.onCompleted();
            } else {
                this.f21162i = true;
                this.f21160g.start(c6842eArr, this.f21161h);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21162i) {
                return;
            }
            this.f21159f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21159f.onError(th);
        }
    }

    public OperatorZip(InterfaceC6885x<? extends R> interfaceC6885x) {
        this.f21156a = interfaceC6885x;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ZipProducer<R> extends AtomicLong implements InterfaceC6888g {
        private static final long serialVersionUID = -1216676403723546796L;
        final Zip<R> zipper;

        public ZipProducer(Zip<R> zip) {
            this.zipper = zip;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            C6946a.m23293b(this, j9);
            this.zipper.tick();
        }
    }

    public OperatorZip(InterfaceC6877p interfaceC6877p) {
        this.f21156a = C6887z.m23007g(interfaceC6877p);
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super C6842e[]> abstractC7140lM23288f = m23288f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23288f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super C6842e[]> m23288f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Zip zip = new Zip(abstractC7140l, this.f21156a);
        ZipProducer zipProducer = new ZipProducer(zip);
        C6945a c6945a = new C6945a(abstractC7140l, zip, zipProducer);
        abstractC7140l.m23799l(c6945a);
        abstractC7140l.setProducer(zipProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c6945a;
    }

    public OperatorZip(InterfaceC6878q interfaceC6878q) {
        this.f21156a = C6887z.m23008h(interfaceC6878q);
    }

    public OperatorZip(InterfaceC6879r interfaceC6879r) {
        this.f21156a = C6887z.m23009i(interfaceC6879r);
    }

    public OperatorZip(InterfaceC6880s interfaceC6880s) {
        this.f21156a = C6887z.m23010j(interfaceC6880s);
    }

    public OperatorZip(InterfaceC6881t interfaceC6881t) {
        this.f21156a = C6887z.m23011k(interfaceC6881t);
    }

    public OperatorZip(InterfaceC6882u interfaceC6882u) {
        this.f21156a = C6887z.m23012l(interfaceC6882u);
    }

    public OperatorZip(InterfaceC6883v interfaceC6883v) {
        this.f21156a = C6887z.m23013m(interfaceC6883v);
    }

    public OperatorZip(InterfaceC6884w interfaceC6884w) {
        this.f21156a = C6887z.m23014n(interfaceC6884w);
    }
}
