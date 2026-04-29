package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorThrowable;
import p933rx.internal.util.C39913f;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CachedObservable<T> extends C39625e<T> {

    /* renamed from: b */
    public final C39676a<T> f144055b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class CachedSubscribe<T> extends AtomicBoolean implements C39625e.a<T> {
        private static final long serialVersionUID = -2817751667698696782L;
        final C39676a<T> state;

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void call(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ReplayProducer<T> replayProducer = new ReplayProducer<>(abstractC39923l, this.state);
            this.state.m161575h(replayProducer);
            abstractC39923l.m162245l(replayProducer);
            abstractC39923l.setProducer(replayProducer);
            if (!get() && compareAndSet(false, true)) {
                this.state.m161576i();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public CachedSubscribe(C39676a<T> c39676a) {
            this.state = c39676a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.CachedObservable$a */
    public static final class C39676a<T> extends C39913f implements InterfaceC39631f<T> {

        /* renamed from: k */
        public static final ReplayProducer<?>[] f144056k = new ReplayProducer[0];

        /* renamed from: f */
        public final C39625e<? extends T> f144057f;

        /* renamed from: g */
        public final C39949d f144058g;

        /* renamed from: h */
        public volatile ReplayProducer<?>[] f144059h;

        /* renamed from: i */
        public volatile boolean f144060i;

        /* renamed from: j */
        public boolean f144061j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.CachedObservable$a$a */
        public class a extends AbstractC39923l<T> {
            public a() {
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() throws Throwable {
                C39676a.this.onCompleted();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) throws Throwable {
                C39676a.this.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(T t11) throws Throwable {
                C39676a.this.onNext(t11);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: h */
        public void m161575h(ReplayProducer<T> replayProducer) {
            synchronized (this.f144058g) {
                ReplayProducer<?>[] replayProducerArr = this.f144059h;
                int length = replayProducerArr.length;
                ReplayProducer<?>[] replayProducerArr2 = new ReplayProducer[length + 1];
                System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, length);
                replayProducerArr2[length] = replayProducer;
                this.f144059h = replayProducerArr2;
            }
        }

        /* renamed from: i */
        public void m161576i() {
            a aVar = new a();
            this.f144058g.m162409b(aVar);
            this.f144057f.m161157H6(aVar);
            this.f144060i = true;
        }

        /* renamed from: j */
        public void m161577j() throws Throwable {
            for (ReplayProducer<?> replayProducer : this.f144059h) {
                replayProducer.replay();
            }
        }

        /* renamed from: l */
        public void m161578l(ReplayProducer<T> replayProducer) {
            synchronized (this.f144058g) {
                try {
                    ReplayProducer<?>[] replayProducerArr = this.f144059h;
                    int length = replayProducerArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            i11 = -1;
                            break;
                        } else if (!replayProducerArr[i11].equals(replayProducer)) {
                            i11++;
                        }
                    }
                    if (i11 < 0) {
                        return;
                    }
                    if (length == 1) {
                        this.f144059h = f144056k;
                        return;
                    }
                    ReplayProducer<?>[] replayProducerArr2 = new ReplayProducer[length - 1];
                    System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, i11);
                    System.arraycopy(replayProducerArr, i11 + 1, replayProducerArr2, i11, (length - i11) - 1);
                    this.f144059h = replayProducerArr2;
                } finally {
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() throws Throwable {
            if (this.f144061j) {
                return;
            }
            this.f144061j = true;
            m162193a(NotificationLite.m161588b());
            this.f144058g.unsubscribe();
            m161577j();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) throws Throwable {
            if (this.f144061j) {
                return;
            }
            this.f144061j = true;
            m162193a(NotificationLite.m161589c(th2));
            this.f144058g.unsubscribe();
            m161577j();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            if (this.f144061j) {
                return;
            }
            m162193a(NotificationLite.m161596j(t11));
            m161577j();
        }

        public C39676a(C39625e<? extends T> c39625e, int i11) {
            super(i11);
            this.f144057f = c39625e;
            this.f144059h = f144056k;
            this.f144058g = new C39949d();
        }
    }

    /* renamed from: v7 */
    public static <T> CachedObservable<T> m161572v7(C39625e<? extends T> c39625e, int i11) {
        if (i11 < 1) {
            throw new IllegalArgumentException("capacityHint > 0 required");
        }
        C39676a c39676a = new C39676a(c39625e, i11);
        return new CachedObservable<>(new CachedSubscribe(c39676a), c39676a);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ReplayProducer<T> extends AtomicLong implements InterfaceC39671g, InterfaceC39924m {
        private static final long serialVersionUID = -2557562030197141021L;
        final AbstractC39923l<? super T> child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        boolean emitting;
        int index;
        boolean missed;
        final C39676a<T> state;

        public long produced(long j11) {
            return addAndGet(-j11);
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void replay() throws Throwable {
            boolean z11;
            AbstractC39923l<? super T> abstractC39923l;
            synchronized (this) {
                try {
                    boolean z12 = true;
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    try {
                        abstractC39923l = this.child;
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = false;
                    }
                    while (true) {
                        long j11 = get();
                        if (j11 < 0) {
                            return;
                        }
                        int iM162197e = this.state.m162197e();
                        if (iM162197e != 0) {
                            Object[] objArrM162195c = this.currentBuffer;
                            if (objArrM162195c == null) {
                                objArrM162195c = this.state.m162195c();
                                this.currentBuffer = objArrM162195c;
                            }
                            int length = objArrM162195c.length - 1;
                            int i11 = this.index;
                            int i12 = this.currentIndexInBuffer;
                            try {
                                if (j11 == 0) {
                                    Object obj = objArrM162195c[i12];
                                    if (NotificationLite.m161592f(obj)) {
                                        abstractC39923l.onCompleted();
                                        unsubscribe();
                                        return;
                                    } else if (NotificationLite.m161593g(obj)) {
                                        abstractC39923l.onError(NotificationLite.m161590d(obj));
                                        unsubscribe();
                                        return;
                                    }
                                } else if (j11 > 0) {
                                    int i13 = 0;
                                    while (i11 < iM162197e && j11 > 0) {
                                        if (abstractC39923l.isUnsubscribed()) {
                                            return;
                                        }
                                        if (i12 == length) {
                                            objArrM162195c = (Object[]) objArrM162195c[length];
                                            i12 = 0;
                                        }
                                        Object obj2 = objArrM162195c[i12];
                                        try {
                                            if (NotificationLite.m161587a(abstractC39923l, obj2)) {
                                                try {
                                                    unsubscribe();
                                                    return;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z11 = true;
                                                    try {
                                                        C39630a.m161402e(th);
                                                        unsubscribe();
                                                        if (NotificationLite.m161593g(obj2) || NotificationLite.m161592f(obj2)) {
                                                            return;
                                                        }
                                                        abstractC39923l.onError(OnErrorThrowable.addValueAsLastCause(th, NotificationLite.m161591e(obj2)));
                                                        return;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                }
                                            } else {
                                                i12++;
                                                i11++;
                                                j11--;
                                                i13++;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            z11 = false;
                                        }
                                    }
                                    if (abstractC39923l.isUnsubscribed()) {
                                        return;
                                    }
                                    this.index = i11;
                                    this.currentIndexInBuffer = i12;
                                    this.currentBuffer = objArrM162195c;
                                    produced(i13);
                                }
                                synchronized (this) {
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                z11 = true;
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
                                } catch (Throwable th7) {
                                    th = th7;
                                    z12 = false;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                        }
                        try {
                            throw th;
                        } catch (Throwable th9) {
                            z11 = z12;
                            th = th9;
                        }
                        if (!z11) {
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

        public ReplayProducer(AbstractC39923l<? super T> abstractC39923l, C39676a<T> c39676a) {
            this.child = abstractC39923l;
            this.state = c39676a;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            if (get() < 0) {
                return true;
            }
            return false;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) throws Throwable {
            long j12;
            long j13;
            do {
                j12 = get();
                if (j12 < 0) {
                    return;
                }
                j13 = j12 + j11;
                if (j13 < 0) {
                    j13 = Long.MAX_VALUE;
                }
            } while (!compareAndSet(j12, j13));
            replay();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (get() >= 0 && getAndSet(-1L) >= 0) {
                this.state.m161578l(this);
            }
        }
    }

    /* renamed from: u7 */
    public static <T> CachedObservable<T> m161571u7(C39625e<? extends T> c39625e) {
        return m161572v7(c39625e, 16);
    }

    /* renamed from: w7 */
    public boolean m161573w7() {
        return this.f144055b.f144059h.length != 0;
    }

    /* renamed from: x7 */
    public boolean m161574x7() {
        return this.f144055b.f144060i;
    }

    public CachedObservable(C39625e.a<T> aVar, C39676a<T> c39676a) {
        super(aVar);
        this.f144055b = c39676a;
    }
}
