package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorThrowable;
import p336rx.internal.util.C7130f;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CachedObservable<T> extends C6842e<T> {

    /* renamed from: b */
    public final C6893a<T> f20831b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class CachedSubscribe<T> extends AtomicBoolean implements C6842e.a<T> {
        private static final long serialVersionUID = -2817751667698696782L;
        final C6893a<T> state;

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void call(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ReplayProducer<T> replayProducer = new ReplayProducer<>(abstractC7140l, this.state);
            this.state.m23129h(replayProducer);
            abstractC7140l.m23799l(replayProducer);
            abstractC7140l.setProducer(replayProducer);
            if (!get() && compareAndSet(false, true)) {
                this.state.m23130i();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public CachedSubscribe(C6893a<T> c6893a) {
            this.state = c6893a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.CachedObservable$a */
    public static final class C6893a<T> extends C7130f implements InterfaceC6848f<T> {

        /* renamed from: k */
        public static final ReplayProducer<?>[] f20832k = new ReplayProducer[0];

        /* renamed from: f */
        public final C6842e<? extends T> f20833f;

        /* renamed from: g */
        public final C7166d f20834g;

        /* renamed from: h */
        public volatile ReplayProducer<?>[] f20835h;

        /* renamed from: i */
        public volatile boolean f20836i;

        /* renamed from: j */
        public boolean f20837j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.CachedObservable$a$a */
        public class a extends AbstractC7140l<T> {
            public a() {
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() throws Throwable {
                C6893a.this.onCompleted();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) throws Throwable {
                C6893a.this.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(T t9) throws Throwable {
                C6893a.this.onNext(t9);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: h */
        public void m23129h(ReplayProducer<T> replayProducer) {
            synchronized (this.f20834g) {
                ReplayProducer<?>[] replayProducerArr = this.f20835h;
                int length = replayProducerArr.length;
                ReplayProducer<?>[] replayProducerArr2 = new ReplayProducer[length + 1];
                System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, length);
                replayProducerArr2[length] = replayProducer;
                this.f20835h = replayProducerArr2;
            }
        }

        /* renamed from: i */
        public void m23130i() {
            a aVar = new a();
            this.f20834g.m23963b(aVar);
            this.f20833f.m22711H6(aVar);
            this.f20836i = true;
        }

        /* renamed from: j */
        public void m23131j() throws Throwable {
            for (ReplayProducer<?> replayProducer : this.f20835h) {
                replayProducer.replay();
            }
        }

        /* renamed from: l */
        public void m23132l(ReplayProducer<T> replayProducer) {
            synchronized (this.f20834g) {
                try {
                    ReplayProducer<?>[] replayProducerArr = this.f20835h;
                    int length = replayProducerArr.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            i9 = -1;
                            break;
                        } else if (!replayProducerArr[i9].equals(replayProducer)) {
                            i9++;
                        }
                    }
                    if (i9 < 0) {
                        return;
                    }
                    if (length == 1) {
                        this.f20835h = f20832k;
                        return;
                    }
                    ReplayProducer<?>[] replayProducerArr2 = new ReplayProducer[length - 1];
                    System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, i9);
                    System.arraycopy(replayProducerArr, i9 + 1, replayProducerArr2, i9, (length - i9) - 1);
                    this.f20835h = replayProducerArr2;
                } finally {
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() throws Throwable {
            if (this.f20837j) {
                return;
            }
            this.f20837j = true;
            m23747a(NotificationLite.m23142b());
            this.f20834g.unsubscribe();
            m23131j();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) throws Throwable {
            if (this.f20837j) {
                return;
            }
            this.f20837j = true;
            m23747a(NotificationLite.m23143c(th));
            this.f20834g.unsubscribe();
            m23131j();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            if (this.f20837j) {
                return;
            }
            m23747a(NotificationLite.m23150j(t9));
            m23131j();
        }

        public C6893a(C6842e<? extends T> c6842e, int i9) {
            super(i9);
            this.f20833f = c6842e;
            this.f20835h = f20832k;
            this.f20834g = new C7166d();
        }
    }

    /* renamed from: v7 */
    public static <T> CachedObservable<T> m23126v7(C6842e<? extends T> c6842e, int i9) {
        if (i9 < 1) {
            throw new IllegalArgumentException("capacityHint > 0 required");
        }
        C6893a c6893a = new C6893a(c6842e, i9);
        return new CachedObservable<>(new CachedSubscribe(c6893a), c6893a);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplayProducer<T> extends AtomicLong implements InterfaceC6888g, InterfaceC7141m {
        private static final long serialVersionUID = -2557562030197141021L;
        final AbstractC7140l<? super T> child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        boolean emitting;
        int index;
        boolean missed;
        final C6893a<T> state;

        public long produced(long j9) {
            return addAndGet(-j9);
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void replay() throws Throwable {
            boolean z9;
            AbstractC7140l<? super T> abstractC7140l;
            synchronized (this) {
                try {
                    boolean z10 = true;
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    try {
                        abstractC7140l = this.child;
                    } catch (Throwable th) {
                        th = th;
                        z9 = false;
                    }
                    while (true) {
                        long j9 = get();
                        if (j9 < 0) {
                            return;
                        }
                        int iM23751e = this.state.m23751e();
                        if (iM23751e != 0) {
                            Object[] objArrM23749c = this.currentBuffer;
                            if (objArrM23749c == null) {
                                objArrM23749c = this.state.m23749c();
                                this.currentBuffer = objArrM23749c;
                            }
                            int length = objArrM23749c.length - 1;
                            int i9 = this.index;
                            int i10 = this.currentIndexInBuffer;
                            try {
                                if (j9 == 0) {
                                    Object obj = objArrM23749c[i10];
                                    if (NotificationLite.m23146f(obj)) {
                                        abstractC7140l.onCompleted();
                                        unsubscribe();
                                        return;
                                    } else if (NotificationLite.m23147g(obj)) {
                                        abstractC7140l.onError(NotificationLite.m23144d(obj));
                                        unsubscribe();
                                        return;
                                    }
                                } else if (j9 > 0) {
                                    int i11 = 0;
                                    while (i9 < iM23751e && j9 > 0) {
                                        if (abstractC7140l.isUnsubscribed()) {
                                            return;
                                        }
                                        if (i10 == length) {
                                            objArrM23749c = (Object[]) objArrM23749c[length];
                                            i10 = 0;
                                        }
                                        Object obj2 = objArrM23749c[i10];
                                        try {
                                            if (NotificationLite.m23141a(abstractC7140l, obj2)) {
                                                try {
                                                    unsubscribe();
                                                    return;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    z9 = true;
                                                    try {
                                                        C6847a.m22956e(th);
                                                        unsubscribe();
                                                        if (NotificationLite.m23147g(obj2) || NotificationLite.m23146f(obj2)) {
                                                            return;
                                                        }
                                                        abstractC7140l.onError(OnErrorThrowable.addValueAsLastCause(th, NotificationLite.m23145e(obj2)));
                                                        return;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                }
                                            } else {
                                                i10++;
                                                i9++;
                                                j9--;
                                                i11++;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            z9 = false;
                                        }
                                    }
                                    if (abstractC7140l.isUnsubscribed()) {
                                        return;
                                    }
                                    this.index = i9;
                                    this.currentIndexInBuffer = i10;
                                    this.currentBuffer = objArrM23749c;
                                    produced(i11);
                                }
                                synchronized (this) {
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                z9 = true;
                            }
                            throw th;
                        }
                        try {
                            synchronized (this) {
                                try {
                                    if (!this.missed) {
                                        this.emitting = false;
                                        return;
                                    }
                                    this.missed = false;
                                } catch (Throwable th6) {
                                    th = th6;
                                    z10 = false;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        try {
                            throw th;
                        } catch (Throwable th8) {
                            z9 = z10;
                            th = th8;
                        }
                        if (!z9) {
                            synchronized (this) {
                                this.emitting = false;
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            }
        }

        public ReplayProducer(AbstractC7140l<? super T> abstractC7140l, C6893a<T> c6893a) {
            this.child = abstractC7140l;
            this.state = c6893a;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            if (get() < 0) {
                return true;
            }
            return false;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) throws Throwable {
            long j10;
            long j11;
            do {
                j10 = get();
                if (j10 < 0) {
                    return;
                }
                j11 = j10 + j9;
                if (j11 < 0) {
                    j11 = Long.MAX_VALUE;
                }
            } while (!compareAndSet(j10, j11));
            replay();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (get() >= 0 && getAndSet(-1L) >= 0) {
                this.state.m23132l(this);
            }
        }
    }

    /* renamed from: u7 */
    public static <T> CachedObservable<T> m23125u7(C6842e<? extends T> c6842e) {
        return m23126v7(c6842e, 16);
    }

    /* renamed from: w7 */
    public boolean m23127w7() {
        return this.f20831b.f20835h.length != 0;
    }

    /* renamed from: x7 */
    public boolean m23128x7() {
        return this.f20831b.f20836i;
    }

    public CachedObservable(C6842e.a<T> aVar, C6893a<T> c6893a) {
        super(aVar);
        this.f20831b = c6893a;
    }
}
