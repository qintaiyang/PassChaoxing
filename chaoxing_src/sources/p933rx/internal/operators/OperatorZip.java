package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.functions.C39670z;
import p933rx.functions.InterfaceC39660p;
import p933rx.functions.InterfaceC39661q;
import p933rx.functions.InterfaceC39662r;
import p933rx.functions.InterfaceC39663s;
import p933rx.functions.InterfaceC39664t;
import p933rx.functions.InterfaceC39665u;
import p933rx.functions.InterfaceC39666v;
import p933rx.functions.InterfaceC39667w;
import p933rx.functions.InterfaceC39668x;
import p933rx.internal.util.C39917j;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorZip<R> implements C39625e.b<R, C39625e<?>[]> {

    /* renamed from: a */
    public final InterfaceC39668x<? extends R> f144380a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Zip<R> extends AtomicLong {
        static final int THRESHOLD = (int) (C39917j.f145561d * 0.7d);
        private static final long serialVersionUID = 5995274816189928317L;
        final InterfaceC39631f<? super R> child;
        private final C39947b childSubscription;
        int emitted;
        private AtomicLong requested;
        private volatile Object[] subscribers;
        private final InterfaceC39668x<? extends R> zipFunction;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorZip$Zip$a */
        public final class C39727a extends AbstractC39923l {

            /* renamed from: f */
            public final C39917j f144381f = C39917j.m162212f();

            public C39727a() {
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                this.f144381f.m162214D();
                Zip.this.tick();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                Zip.this.child.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(Object obj) {
                try {
                    this.f144381f.m162216J(obj);
                } catch (MissingBackpressureException e11) {
                    onError(e11);
                }
                Zip.this.tick();
            }

            @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
            public void onStart() {
                m162244E(C39917j.f145561d);
            }

            /* renamed from: J */
            public void m161735J(long j11) {
                m162244E(j11);
            }
        }

        public void start(C39625e[] c39625eArr, AtomicLong atomicLong) {
            Object[] objArr = new Object[c39625eArr.length];
            for (int i11 = 0; i11 < c39625eArr.length; i11++) {
                C39727a c39727a = new C39727a();
                objArr[i11] = c39727a;
                this.childSubscription.m162401a(c39727a);
            }
            this.requested = atomicLong;
            this.subscribers = objArr;
            for (int i12 = 0; i12 < c39625eArr.length; i12++) {
                c39625eArr[i12].m161157H6((C39727a) objArr[i12]);
            }
        }

        public void tick() {
            Object[] objArr = this.subscribers;
            if (objArr == null || getAndIncrement() != 0) {
                return;
            }
            int length = objArr.length;
            InterfaceC39631f<? super R> interfaceC39631f = this.child;
            AtomicLong atomicLong = this.requested;
            while (true) {
                Object[] objArr2 = new Object[length];
                boolean z11 = true;
                for (int i11 = 0; i11 < length; i11++) {
                    C39917j c39917j = ((C39727a) objArr[i11]).f144381f;
                    Object objM162217K = c39917j.m162217K();
                    if (objM162217K == null) {
                        z11 = false;
                    } else {
                        if (c39917j.m162226i(objM162217K)) {
                            interfaceC39631f.onCompleted();
                            this.childSubscription.unsubscribe();
                            return;
                        }
                        objArr2[i11] = c39917j.m162225h(objM162217K);
                    }
                }
                if (z11 && atomicLong.get() > 0) {
                    try {
                        interfaceC39631f.onNext(this.zipFunction.call(objArr2));
                        atomicLong.decrementAndGet();
                        this.emitted++;
                        for (Object obj : objArr) {
                            C39917j c39917j2 = ((C39727a) obj).f144381f;
                            c39917j2.m162218Q();
                            if (c39917j2.m162226i(c39917j2.m162217K())) {
                                interfaceC39631f.onCompleted();
                                this.childSubscription.unsubscribe();
                                return;
                            }
                        }
                        if (this.emitted > THRESHOLD) {
                            for (Object obj2 : objArr) {
                                ((C39727a) obj2).m161735J(this.emitted);
                            }
                            this.emitted = 0;
                        }
                    } catch (Throwable th2) {
                        C39630a.m161404g(th2, interfaceC39631f, objArr2);
                        return;
                    }
                } else if (decrementAndGet() <= 0) {
                    return;
                }
            }
        }

        public Zip(AbstractC39923l<? super R> abstractC39923l, InterfaceC39668x<? extends R> interfaceC39668x) {
            C39947b c39947b = new C39947b();
            this.childSubscription = c39947b;
            this.child = abstractC39923l;
            this.zipFunction = interfaceC39668x;
            abstractC39923l.m162245l(c39947b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorZip$a */
    public final class C39728a extends AbstractC39923l<C39625e[]> {

        /* renamed from: f */
        public final AbstractC39923l<? super R> f144383f;

        /* renamed from: g */
        public final Zip<R> f144384g;

        /* renamed from: h */
        public final ZipProducer<R> f144385h;

        /* renamed from: i */
        public boolean f144386i;

        public C39728a(AbstractC39923l<? super R> abstractC39923l, Zip<R> zip, ZipProducer<R> zipProducer) {
            this.f144383f = abstractC39923l;
            this.f144384g = zip;
            this.f144385h = zipProducer;
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(C39625e[] c39625eArr) {
            if (c39625eArr == null || c39625eArr.length == 0) {
                this.f144383f.onCompleted();
            } else {
                this.f144386i = true;
                this.f144384g.start(c39625eArr, this.f144385h);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144386i) {
                return;
            }
            this.f144383f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144383f.onError(th2);
        }
    }

    public OperatorZip(InterfaceC39668x<? extends R> interfaceC39668x) {
        this.f144380a = interfaceC39668x;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ZipProducer<R> extends AtomicLong implements InterfaceC39671g {
        private static final long serialVersionUID = -1216676403723546796L;
        final Zip<R> zipper;

        public ZipProducer(Zip<R> zip) {
            this.zipper = zip;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            C39729a.m161739b(this, j11);
            this.zipper.tick();
        }
    }

    public OperatorZip(InterfaceC39660p interfaceC39660p) {
        this.f144380a = C39670z.m161453g(interfaceC39660p);
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super C39625e[]> abstractC39923lM161734f = m161734f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161734f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super C39625e[]> m161734f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Zip zip = new Zip(abstractC39923l, this.f144380a);
        ZipProducer zipProducer = new ZipProducer(zip);
        C39728a c39728a = new C39728a(abstractC39923l, zip, zipProducer);
        abstractC39923l.m162245l(c39728a);
        abstractC39923l.setProducer(zipProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c39728a;
    }

    public OperatorZip(InterfaceC39661q interfaceC39661q) {
        this.f144380a = C39670z.m161454h(interfaceC39661q);
    }

    public OperatorZip(InterfaceC39662r interfaceC39662r) {
        this.f144380a = C39670z.m161455i(interfaceC39662r);
    }

    public OperatorZip(InterfaceC39663s interfaceC39663s) {
        this.f144380a = C39670z.m161456j(interfaceC39663s);
    }

    public OperatorZip(InterfaceC39664t interfaceC39664t) {
        this.f144380a = C39670z.m161457k(interfaceC39664t);
    }

    public OperatorZip(InterfaceC39665u interfaceC39665u) {
        this.f144380a = C39670z.m161458l(interfaceC39665u);
    }

    public OperatorZip(InterfaceC39666v interfaceC39666v) {
        this.f144380a = C39670z.m161459m(interfaceC39666v);
    }

    public OperatorZip(InterfaceC39667w interfaceC39667w) {
        this.f144380a = C39670z.m161460n(interfaceC39667w);
    }
}
