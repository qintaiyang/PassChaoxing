package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5773z;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.util.C7134j;
import p336rx.internal.util.atomic.C7122d;
import p336rx.observables.AbstractC7150c;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorPublish<T> extends AbstractC7150c<T> {

    /* renamed from: b */
    public final C6842e<? extends T> f21076b;

    /* renamed from: c */
    public final AtomicReference<C6933c<T>> f21077c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerProducer<T> extends AtomicLong implements InterfaceC6888g, InterfaceC7141m {
        static final long NOT_REQUESTED = -4611686018427387904L;
        static final long UNSUBSCRIBED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        final AbstractC7140l<? super T> child;
        final C6933c<T> parent;

        public long produced(long j9) {
            long j10;
            long j11;
            if (j9 <= 0) {
                throw new IllegalArgumentException("Cant produce zero or less");
            }
            do {
                j10 = get();
                if (j10 == NOT_REQUESTED) {
                    throw new IllegalStateException("Produced without request");
                }
                if (j10 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j11 = j10 - j9;
                if (j11 < 0) {
                    throw new IllegalStateException("More produced (" + j9 + ") than requested (" + j10 + ")");
                }
            } while (!compareAndSet(j10, j11));
            return j11;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) throws Throwable {
            long j10;
            long j11;
            if (j9 < 0) {
                return;
            }
            do {
                j10 = get();
                if (j10 == Long.MIN_VALUE) {
                    return;
                }
                if (j10 >= 0 && j9 == 0) {
                    return;
                }
                if (j10 == NOT_REQUESTED) {
                    j11 = j9;
                } else {
                    j11 = j10 + j9;
                    if (j11 < 0) {
                        j11 = Long.MAX_VALUE;
                    }
                }
            } while (!compareAndSet(j10, j11));
            this.parent.m23256Q();
        }

        public InnerProducer(C6933c<T> c6933c, AbstractC7140l<? super T> abstractC7140l) {
            this.parent = c6933c;
            this.child = abstractC7140l;
            lazySet(NOT_REQUESTED);
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() throws Throwable {
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m23258T(this);
                this.parent.m23256Q();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorPublish$a */
    public static class C6931a implements C6842e.a<T> {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f21078a;

        public C6931a(AtomicReference atomicReference) {
            this.f21078a = atomicReference;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23252f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23252f(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (true) {
                C6933c c6933c = (C6933c) this.f21078a.get();
                if (c6933c == null || c6933c.isUnsubscribed()) {
                    C6933c c6933c2 = new C6933c(this.f21078a);
                    c6933c2.m23257S();
                    if (C0764k.m594a(this.f21078a, c6933c, c6933c2)) {
                        c6933c = c6933c2;
                    } else {
                        continue;
                    }
                }
                InnerProducer<T> innerProducer = new InnerProducer<>(c6933c, abstractC7140l);
                if (c6933c.m23254J(innerProducer)) {
                    abstractC7140l.m23799l(innerProducer);
                    abstractC7140l.setProducer(innerProducer);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorPublish$b */
    public static class C6932b<R> implements C6842e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ boolean f21079a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6876o f21080b;

        /* renamed from: c */
        public final /* synthetic */ C6842e f21081c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorPublish$b$a */
        public class a extends AbstractC7140l<R> {

            /* renamed from: f */
            public final /* synthetic */ AbstractC7140l f21082f;

            /* renamed from: g */
            public final /* synthetic */ OnSubscribePublishMulticast f21083g;

            public a(AbstractC7140l abstractC7140l, OnSubscribePublishMulticast onSubscribePublishMulticast) {
                this.f21082f = abstractC7140l;
                this.f21083g = onSubscribePublishMulticast;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                this.f21083g.unsubscribe();
                this.f21082f.onCompleted();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                this.f21083g.unsubscribe();
                this.f21082f.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(R r9) {
                this.f21082f.onNext(r9);
            }

            @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
            public void setProducer(InterfaceC6888g interfaceC6888g) {
                this.f21082f.setProducer(interfaceC6888g);
            }
        }

        public C6932b(boolean z9, InterfaceC6876o interfaceC6876o, C6842e c6842e) {
            this.f21079a = z9;
            this.f21080b = interfaceC6876o;
            this.f21081c = c6842e;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23253f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23253f(AbstractC7140l<? super R> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            OnSubscribePublishMulticast onSubscribePublishMulticast = new OnSubscribePublishMulticast(C7134j.f22337d, this.f21079a);
            a aVar = new a(abstractC7140l, onSubscribePublishMulticast);
            abstractC7140l.m23799l(onSubscribePublishMulticast);
            abstractC7140l.m23799l(aVar);
            ((C6842e) this.f21080b.call(C6842e.m22556G6(onSubscribePublishMulticast))).m22711H6(aVar);
            this.f21081c.m22711H6(onSubscribePublishMulticast.subscriber());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorPublish$c */
    public static final class C6933c<T> extends AbstractC7140l<T> implements InterfaceC7141m {

        /* renamed from: m */
        public static final InnerProducer[] f21085m = new InnerProducer[0];

        /* renamed from: n */
        public static final InnerProducer[] f21086n = new InnerProducer[0];

        /* renamed from: f */
        public final Queue<Object> f21087f;

        /* renamed from: g */
        public final AtomicReference<C6933c<T>> f21088g;

        /* renamed from: h */
        public volatile Object f21089h;

        /* renamed from: i */
        public final AtomicReference<InnerProducer[]> f21090i;

        /* renamed from: j */
        public final AtomicBoolean f21091j;

        /* renamed from: k */
        public boolean f21092k;

        /* renamed from: l */
        public boolean f21093l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorPublish$c$a */
        public class a implements InterfaceC6862a {
            public a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6933c.this.f21090i.getAndSet(C6933c.f21086n);
                C6933c c6933c = C6933c.this;
                C0764k.m594a(c6933c.f21088g, c6933c, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: K */
        public boolean m23255K(Object obj, boolean z9) {
            int i9 = 0;
            if (obj != null) {
                if (!NotificationLite.m23146f(obj)) {
                    Throwable thM23144d = NotificationLite.m23144d(obj);
                    C0764k.m594a(this.f21088g, this, null);
                    try {
                        InnerProducer[] andSet = this.f21090i.getAndSet(f21086n);
                        int length = andSet.length;
                        while (i9 < length) {
                            andSet[i9].child.onError(thM23144d);
                            i9++;
                        }
                        return true;
                    } finally {
                    }
                }
                if (z9) {
                    C0764k.m594a(this.f21088g, this, null);
                    try {
                        InnerProducer[] andSet2 = this.f21090i.getAndSet(f21086n);
                        int length2 = andSet2.length;
                        while (i9 < length2) {
                            andSet2[i9].child.onCompleted();
                            i9++;
                        }
                        return true;
                    } finally {
                    }
                }
            }
            return false;
        }

        /* renamed from: Q */
        public void m23256Q() throws Throwable {
            boolean z9;
            long j9;
            synchronized (this) {
                try {
                    if (this.f21092k) {
                        this.f21093l = true;
                        return;
                    }
                    this.f21092k = true;
                    this.f21093l = false;
                    while (true) {
                        try {
                            Object obj = this.f21089h;
                            boolean zIsEmpty = this.f21087f.isEmpty();
                            if (m23255K(obj, zIsEmpty)) {
                                return;
                            }
                            if (!zIsEmpty) {
                                InnerProducer[] innerProducerArr = this.f21090i.get();
                                int length = innerProducerArr.length;
                                long jMin = Long.MAX_VALUE;
                                int i9 = 0;
                                for (InnerProducer innerProducer : innerProducerArr) {
                                    long j10 = innerProducer.get();
                                    if (j10 >= 0) {
                                        jMin = Math.min(jMin, j10);
                                    } else if (j10 == Long.MIN_VALUE) {
                                        i9++;
                                    }
                                }
                                if (length != i9) {
                                    int i10 = 0;
                                    while (true) {
                                        j9 = i10;
                                        if (j9 >= jMin) {
                                            break;
                                        }
                                        Object obj2 = this.f21089h;
                                        Object objPoll = this.f21087f.poll();
                                        boolean z10 = objPoll == null;
                                        if (m23255K(obj2, z10)) {
                                            return;
                                        }
                                        if (z10) {
                                            zIsEmpty = z10;
                                            break;
                                        }
                                        Object objM23145e = NotificationLite.m23145e(objPoll);
                                        for (InnerProducer innerProducer2 : innerProducerArr) {
                                            if (innerProducer2.get() > 0) {
                                                try {
                                                    innerProducer2.child.onNext(objM23145e);
                                                    innerProducer2.produced(1L);
                                                } catch (Throwable th) {
                                                    innerProducer2.unsubscribe();
                                                    C6847a.m22958g(th, innerProducer2.child, objM23145e);
                                                }
                                            }
                                        }
                                        i10++;
                                        zIsEmpty = z10;
                                    }
                                    if (i10 > 0) {
                                        m23798E(j9);
                                    }
                                    if (jMin == 0 || zIsEmpty) {
                                    }
                                } else if (m23255K(this.f21089h, this.f21087f.poll() == null)) {
                                    return;
                                } else {
                                    m23798E(1L);
                                }
                            }
                            synchronized (this) {
                                try {
                                    if (this.f21093l) {
                                        this.f21093l = false;
                                    } else {
                                        this.f21092k = false;
                                        try {
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z9 = true;
                                            while (true) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z9 = false;
                                }
                            }
                            try {
                                throw th;
                            } catch (Throwable th5) {
                                th = th5;
                                if (!z9) {
                                    synchronized (this) {
                                        this.f21092k = false;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            z9 = false;
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: S */
        public void m23257S() {
            m23799l(C7167e.m23964a(new a()));
        }

        /* renamed from: T */
        public void m23258T(InnerProducer<T> innerProducer) {
            InnerProducer[] innerProducerArr;
            InnerProducer[] innerProducerArr2;
            do {
                innerProducerArr = this.f21090i.get();
                if (innerProducerArr == f21085m || innerProducerArr == f21086n) {
                    return;
                }
                int length = innerProducerArr.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        i9 = -1;
                        break;
                    } else if (innerProducerArr[i9].equals(innerProducer)) {
                        break;
                    } else {
                        i9++;
                    }
                }
                if (i9 < 0) {
                    return;
                }
                if (length == 1) {
                    innerProducerArr2 = f21085m;
                } else {
                    InnerProducer[] innerProducerArr3 = new InnerProducer[length - 1];
                    System.arraycopy(innerProducerArr, 0, innerProducerArr3, 0, i9);
                    System.arraycopy(innerProducerArr, i9 + 1, innerProducerArr3, i9, (length - i9) - 1);
                    innerProducerArr2 = innerProducerArr3;
                }
            } while (!C0764k.m594a(this.f21090i, innerProducerArr, innerProducerArr2));
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() throws Throwable {
            if (this.f21089h == null) {
                this.f21089h = NotificationLite.m23142b();
                m23256Q();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) throws Throwable {
            if (this.f21089h == null) {
                this.f21089h = NotificationLite.m23143c(th);
                m23256Q();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            if (this.f21087f.offer(NotificationLite.m23150j(t9))) {
                m23256Q();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(C7134j.f22337d);
        }

        public C6933c(AtomicReference<C6933c<T>> atomicReference) {
            Queue<Object> c7122d;
            if (C5761n0.m19315f()) {
                c7122d = new C5773z<>(C7134j.f22337d);
            } else {
                c7122d = new C7122d<>(C7134j.f22337d);
            }
            this.f21087f = c7122d;
            this.f21090i = new AtomicReference<>(f21085m);
            this.f21088g = atomicReference;
            this.f21091j = new AtomicBoolean();
        }

        /* renamed from: J */
        public boolean m23254J(InnerProducer<T> innerProducer) {
            InnerProducer[] innerProducerArr;
            InnerProducer[] innerProducerArr2;
            innerProducer.getClass();
            do {
                innerProducerArr = this.f21090i.get();
                if (innerProducerArr == f21086n) {
                    return false;
                }
                int length = innerProducerArr.length;
                innerProducerArr2 = new InnerProducer[length + 1];
                System.arraycopy(innerProducerArr, 0, innerProducerArr2, 0, length);
                innerProducerArr2[length] = innerProducer;
            } while (!C0764k.m594a(this.f21090i, innerProducerArr, innerProducerArr2));
            return true;
        }
    }

    /* renamed from: A7 */
    public static <T, R> C6842e<R> m23248A7(C6842e<? extends T> c6842e, InterfaceC6876o<? super C6842e<T>, ? extends C6842e<R>> interfaceC6876o) {
        return m23249B7(c6842e, interfaceC6876o, false);
    }

    /* renamed from: B7 */
    public static <T, R> C6842e<R> m23249B7(C6842e<? extends T> c6842e, InterfaceC6876o<? super C6842e<T>, ? extends C6842e<R>> interfaceC6876o, boolean z9) {
        return C6842e.m22556G6(new C6932b(z9, interfaceC6876o, c6842e));
    }

    /* renamed from: C7 */
    public static <T> AbstractC7150c<T> m23250C7(C6842e<? extends T> c6842e) {
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorPublish(new C6931a(atomicReference), c6842e, atomicReference);
    }

    @Override // p336rx.observables.AbstractC7150c
    /* renamed from: y7 */
    public void mo23251y7(InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b) {
        C6933c<T> c6933c;
        while (true) {
            c6933c = this.f21077c.get();
            if (c6933c != null && !c6933c.isUnsubscribed()) {
                break;
            }
            C6933c<T> c6933c2 = new C6933c<>(this.f21077c);
            c6933c2.m23257S();
            if (C0764k.m594a(this.f21077c, c6933c, c6933c2)) {
                c6933c = c6933c2;
                break;
            }
        }
        boolean z9 = false;
        if (!c6933c.f21091j.get() && c6933c.f21091j.compareAndSet(false, true)) {
            z9 = true;
        }
        interfaceC6863b.call(c6933c);
        if (z9) {
            this.f21076b.m22711H6(c6933c);
        }
    }

    public OperatorPublish(C6842e.a<T> aVar, C6842e<? extends T> c6842e, AtomicReference<C6933c<T>> atomicReference) {
        super(aVar);
        this.f21076b = c6842e;
        this.f21077c = atomicReference;
    }
}
