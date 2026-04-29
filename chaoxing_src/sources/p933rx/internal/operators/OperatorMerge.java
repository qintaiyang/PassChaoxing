package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32498p;
import d90.C32508z;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.exceptions.OnErrorThrowable;
import p933rx.internal.util.C39917j;
import p933rx.internal.util.ScalarSynchronousObservable;
import p933rx.internal.util.atomic.C39905d;
import p933rx.internal.util.atomic.C39908g;
import p933rx.internal.util.atomic.SpscExactAtomicArrayQueue;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorMerge<T> implements C39625e.b<T, C39625e<? extends T>> {

    /* renamed from: a */
    public final boolean f144270a;

    /* renamed from: b */
    public final int f144271b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeProducer<T> extends AtomicLong implements InterfaceC39671g {
        private static final long serialVersionUID = -1214379189873595503L;
        final C39711d<T> subscriber;

        public long produced(int i11) {
            return addAndGet(-i11);
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) throws Throwable {
            if (j11 <= 0) {
                if (j11 < 0) {
                    throw new IllegalArgumentException("n >= 0 required");
                }
            } else {
                if (get() == Long.MAX_VALUE) {
                    return;
                }
                C39729a.m161739b(this, j11);
                this.subscriber.m161676Q();
            }
        }

        public MergeProducer(C39711d<T> c39711d) {
            this.subscriber = c39711d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorMerge$a */
    public static final class C39708a {

        /* renamed from: a */
        public static final OperatorMerge<Object> f144272a = new OperatorMerge<>(true, Integer.MAX_VALUE);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorMerge$b */
    public static final class C39709b {

        /* renamed from: a */
        public static final OperatorMerge<Object> f144273a = new OperatorMerge<>(false, Integer.MAX_VALUE);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorMerge$c */
    public static final class C39710c<T> extends AbstractC39923l<T> {

        /* renamed from: k */
        public static final int f144274k = C39917j.f145561d / 4;

        /* renamed from: f */
        public final C39711d<T> f144275f;

        /* renamed from: g */
        public final long f144276g;

        /* renamed from: h */
        public volatile boolean f144277h;

        /* renamed from: i */
        public volatile C39917j f144278i;

        /* renamed from: j */
        public int f144279j;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() throws Throwable {
            this.f144277h = true;
            this.f144275f.m161676Q();
        }

        /* renamed from: J */
        public void m161673J(long j11) {
            int i11 = this.f144279j - ((int) j11);
            if (i11 > f144274k) {
                this.f144279j = i11;
                return;
            }
            int i12 = C39917j.f145561d;
            this.f144279j = i12;
            int i13 = i12 - i11;
            if (i13 > 0) {
                m162244E(i13);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) throws Throwable {
            this.f144275f.m161682X().offer(th2);
            this.f144277h = true;
            this.f144275f.m161676Q();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            this.f144275f.m161690f0(this, t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            int i11 = C39917j.f145561d;
            this.f144279j = i11;
            m162244E(i11);
        }

        public C39710c(C39711d<T> c39711d, long j11) {
            this.f144275f = c39711d;
            this.f144276g = j11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorMerge$d */
    public static final class C39711d<T> extends AbstractC39923l<C39625e<? extends T>> {

        /* renamed from: w */
        public static final C39710c<?>[] f144280w = new C39710c[0];

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144281f;

        /* renamed from: g */
        public final boolean f144282g;

        /* renamed from: h */
        public final int f144283h;

        /* renamed from: i */
        public MergeProducer<T> f144284i;

        /* renamed from: j */
        public volatile Queue<Object> f144285j;

        /* renamed from: k */
        public volatile C39947b f144286k;

        /* renamed from: l */
        public volatile ConcurrentLinkedQueue<Throwable> f144287l;

        /* renamed from: m */
        public volatile boolean f144288m;

        /* renamed from: n */
        public boolean f144289n;

        /* renamed from: o */
        public boolean f144290o;

        /* renamed from: p */
        public final Object f144291p = new Object();

        /* renamed from: q */
        public volatile C39710c<?>[] f144292q = f144280w;

        /* renamed from: r */
        public long f144293r;

        /* renamed from: s */
        public long f144294s;

        /* renamed from: t */
        public int f144295t;

        /* renamed from: u */
        public final int f144296u;

        /* renamed from: v */
        public int f144297v;

        /* renamed from: Q */
        public void m161676Q() throws Throwable {
            synchronized (this) {
                try {
                    if (this.f144289n) {
                        this.f144290o = true;
                    } else {
                        this.f144289n = true;
                        m161678T();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
        /* renamed from: U */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m161679U(T t11, long j11) throws Throwable {
            boolean z11 = true;
            try {
                try {
                    this.f144281f.onNext(t11);
                } catch (Throwable th2) {
                    try {
                        if (!this.f144282g) {
                            C39630a.m161402e(th2);
                            unsubscribe();
                            onError(th2);
                            return;
                        }
                        m161682X().offer(th2);
                    } catch (Throwable th3) {
                        th = th3;
                        z11 = false;
                        if (!z11) {
                        }
                        throw th;
                    }
                }
                if (j11 != Long.MAX_VALUE) {
                    this.f144284i.produced(1);
                }
                int i11 = this.f144297v + 1;
                if (i11 == this.f144296u) {
                    this.f144297v = 0;
                    m161688d0(i11);
                } else {
                    this.f144297v = i11;
                }
                synchronized (this) {
                    try {
                        if (!this.f144290o) {
                            this.f144289n = false;
                        } else {
                            this.f144290o = false;
                            m161678T();
                        }
                    } finally {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (!z11) {
                    synchronized (this) {
                        this.f144289n = false;
                    }
                }
                throw th;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x004c  */
        /* renamed from: V */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m161680V(C39710c<T> c39710c, T t11, long j11) throws Throwable {
            boolean z11 = true;
            try {
                try {
                    this.f144281f.onNext(t11);
                } catch (Throwable th2) {
                    try {
                        if (!this.f144282g) {
                            C39630a.m161402e(th2);
                            c39710c.unsubscribe();
                            c39710c.onError(th2);
                            return;
                        }
                        m161682X().offer(th2);
                    } catch (Throwable th3) {
                        th = th3;
                        z11 = false;
                        if (!z11) {
                        }
                        throw th;
                    }
                }
                if (j11 != Long.MAX_VALUE) {
                    this.f144284i.produced(1);
                }
                c39710c.m161673J(1L);
                synchronized (this) {
                    try {
                        if (!this.f144290o) {
                            this.f144289n = false;
                        } else {
                            this.f144290o = false;
                            m161678T();
                        }
                    } finally {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (!z11) {
                    synchronized (this) {
                        this.f144289n = false;
                    }
                }
                throw th;
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() throws Throwable {
            this.f144288m = true;
            m161676Q();
        }

        /* renamed from: K */
        public boolean m161675K() {
            if (this.f144281f.isUnsubscribed()) {
                return true;
            }
            ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue = this.f144287l;
            if (this.f144282g || concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
                return false;
            }
            try {
                m161687c0();
                return true;
            } finally {
                unsubscribe();
            }
        }

        /* renamed from: S */
        public void m161677S() {
            int i11 = this.f144297v + 1;
            if (i11 != this.f144296u) {
                this.f144297v = i11;
            } else {
                this.f144297v = 0;
                m161688d0(i11);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x0075, code lost:
        
            if (r6 <= 0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0077, code lost:
        
            if (r10 == false) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0079, code lost:
        
            r16 = Long.MAX_VALUE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007f, code lost:
        
            r16 = r22.f144284i.produced(r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
        
            if (r16 == 0) goto L194;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x008b, code lost:
        
            if (r0 != null) goto L45;
         */
        /* JADX WARN: Removed duplicated region for block: B:157:0x01a6  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x00f9 A[Catch: all -> 0x005c, TryCatch #9 {all -> 0x005c, blocks: (B:3:0x0003, B:4:0x0005, B:7:0x000c, B:17:0x0030, B:22:0x0040, B:36:0x0067, B:26:0x0049, B:28:0x004d, B:35:0x0060, B:40:0x007f, B:47:0x009a, B:50:0x00a5, B:53:0x00ad, B:55:0x00b1, B:58:0x00b8, B:59:0x00bc, B:62:0x00c2, B:64:0x00c9, B:72:0x00dc, B:75:0x00e5, B:78:0x00ea, B:79:0x00ed, B:82:0x00f9, B:85:0x0100, B:89:0x0108, B:92:0x010f, B:95:0x0114, B:98:0x011b, B:110:0x013b, B:112:0x0147, B:116:0x0151, B:119:0x0159, B:121:0x015f, B:124:0x0169, B:127:0x016f, B:130:0x0174, B:131:0x0177, B:134:0x0183, B:137:0x018b), top: B:181:0x0003 }] */
        /* renamed from: T */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m161678T() throws Throwable {
            boolean z11;
            long jProduced;
            int i11;
            boolean z12;
            long j11;
            int i12;
            try {
                AbstractC39923l<? super T> abstractC39923l = this.f144281f;
                while (!m161675K()) {
                    Queue<Object> queue = this.f144285j;
                    long j12 = this.f144284i.get();
                    boolean z13 = j12 == Long.MAX_VALUE;
                    if (queue != null) {
                        int i13 = 0;
                        while (true) {
                            jProduced = j12;
                            int i14 = 0;
                            i11 = i13;
                            Object obj = null;
                            while (true) {
                                if (jProduced <= 0) {
                                    break;
                                }
                                Object objPoll = queue.poll();
                                if (m161675K()) {
                                    return;
                                }
                                if (objPoll == null) {
                                    obj = objPoll;
                                    break;
                                }
                                try {
                                    abstractC39923l.onNext((Object) NotificationLite.m161591e(objPoll));
                                } catch (Throwable th2) {
                                    if (!this.f144282g) {
                                        C39630a.m161402e(th2);
                                        unsubscribe();
                                        abstractC39923l.onError(th2);
                                        return;
                                    }
                                    m161682X().offer(th2);
                                }
                                i11++;
                                i14++;
                                jProduced--;
                                obj = objPoll;
                            }
                            i13 = i11;
                            j12 = jProduced;
                        }
                    } else {
                        jProduced = j12;
                        i11 = 0;
                    }
                    boolean z14 = this.f144288m;
                    Queue<Object> queue2 = this.f144285j;
                    C39710c<?>[] c39710cArr = this.f144292q;
                    int length = c39710cArr.length;
                    if (z14 && ((queue2 == null || queue2.isEmpty()) && length == 0)) {
                        ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue = this.f144287l;
                        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                            m161687c0();
                            return;
                        }
                        abstractC39923l.onCompleted();
                        return;
                    }
                    if (length > 0) {
                        boolean z15 = z13;
                        long j13 = this.f144294s;
                        int i15 = this.f144295t;
                        if (length > i15) {
                            j11 = 1;
                            if (c39710cArr[i15].f144276g != j13) {
                            }
                            z12 = false;
                            for (i12 = 0; i12 < length; i12++) {
                                if (m161675K()) {
                                    return;
                                }
                                C39710c<?> c39710c = c39710cArr[i15];
                                Object objM162218Q = null;
                                do {
                                    int i16 = 0;
                                    while (jProduced > 0) {
                                        if (m161675K()) {
                                            return;
                                        }
                                        C39917j c39917j = c39710c.f144278i;
                                        if (c39917j != null && (objM162218Q = c39917j.m162218Q()) != null) {
                                            try {
                                                try {
                                                    abstractC39923l.onNext((Object) NotificationLite.m161591e(objM162218Q));
                                                    jProduced -= j11;
                                                    i16++;
                                                } catch (Throwable th3) {
                                                    C39630a.m161402e(th3);
                                                    try {
                                                        abstractC39923l.onError(th3);
                                                        unsubscribe();
                                                        return;
                                                    } catch (Throwable th4) {
                                                        unsubscribe();
                                                        throw th4;
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                z11 = true;
                                                if (!z11) {
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    if (i16 > 0) {
                                        jProduced = !z15 ? this.f144284i.produced(i16) : Long.MAX_VALUE;
                                        c39710c.m161673J(i16);
                                    }
                                    if (jProduced == 0) {
                                        break;
                                    }
                                } while (objM162218Q != null);
                                boolean z16 = c39710c.f144277h;
                                C39917j c39917j2 = c39710c.f144278i;
                                if (z16 && (c39917j2 == null || c39917j2.m162227j())) {
                                    m161686b0(c39710c);
                                    if (m161675K()) {
                                        return;
                                    }
                                    i11++;
                                    z12 = true;
                                }
                                if (jProduced == 0) {
                                    break;
                                }
                                i15++;
                                if (i15 == length) {
                                    i15 = 0;
                                }
                            }
                            this.f144295t = i15;
                            this.f144294s = c39710cArr[i15].f144276g;
                        } else {
                            j11 = 1;
                        }
                        if (length <= i15) {
                            i15 = 0;
                        }
                        for (int i17 = 0; i17 < length && c39710cArr[i15].f144276g != j13; i17++) {
                            i15++;
                            if (i15 == length) {
                                i15 = 0;
                            }
                        }
                        this.f144295t = i15;
                        this.f144294s = c39710cArr[i15].f144276g;
                        z12 = false;
                        while (i12 < length) {
                        }
                        this.f144295t = i15;
                        this.f144294s = c39710cArr[i15].f144276g;
                    } else {
                        z12 = false;
                    }
                    if (i11 > 0) {
                        m162244E(i11);
                    }
                    if (!z12) {
                        synchronized (this) {
                            try {
                                if (!this.f144290o) {
                                    try {
                                        this.f144289n = false;
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        z11 = true;
                                        while (true) {
                                            try {
                                                break;
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                this.f144290o = false;
                            } catch (Throwable th8) {
                                th = th8;
                                z11 = false;
                            }
                        }
                        try {
                            break;
                            throw th;
                        } catch (Throwable th9) {
                            th = th9;
                            if (!z11) {
                                synchronized (this) {
                                    this.f144289n = false;
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                z11 = false;
            }
        }

        /* renamed from: W */
        public C39947b m161681W() {
            C39947b c39947b;
            boolean z11;
            C39947b c39947b2 = this.f144286k;
            if (c39947b2 != null) {
                return c39947b2;
            }
            synchronized (this) {
                try {
                    c39947b = this.f144286k;
                    if (c39947b == null) {
                        c39947b = new C39947b();
                        this.f144286k = c39947b;
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z11) {
                m162245l(c39947b);
            }
            return c39947b;
        }

        /* renamed from: X */
        public Queue<Throwable> m161682X() {
            ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue;
            ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue2 = this.f144287l;
            if (concurrentLinkedQueue2 != null) {
                return concurrentLinkedQueue2;
            }
            synchronized (this) {
                try {
                    concurrentLinkedQueue = this.f144287l;
                    if (concurrentLinkedQueue == null) {
                        concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                        this.f144287l = concurrentLinkedQueue;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return concurrentLinkedQueue;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.InterfaceC39631f
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public void onNext(C39625e<? extends T> c39625e) throws Throwable {
            if (c39625e == null) {
                return;
            }
            if (c39625e == C39625e.m161024Q1()) {
                m161677S();
                return;
            }
            if (c39625e instanceof ScalarSynchronousObservable) {
                m161689e0(((ScalarSynchronousObservable) c39625e).m162108w7());
                return;
            }
            long j11 = this.f144293r;
            this.f144293r = 1 + j11;
            C39710c c39710c = new C39710c(this, j11);
            m161674J(c39710c);
            c39625e.m161157H6(c39710c);
            m161676Q();
        }

        /* renamed from: Z */
        public void m161684Z(T t11) throws Throwable {
            Queue<Object> c32508z = this.f144285j;
            if (c32508z == null) {
                int i11 = this.f144283h;
                if (i11 == Integer.MAX_VALUE) {
                    c32508z = new C39908g<>(C39917j.f145561d);
                } else {
                    c32508z = C32498p.m132335a(i11) ? C32496n0.m132333f() ? new C32508z<>(i11) : new C39905d<>(i11) : new SpscExactAtomicArrayQueue<>(i11);
                }
                this.f144285j = c32508z;
            }
            if (c32508z.offer(NotificationLite.m161596j(t11))) {
                return;
            }
            unsubscribe();
            onError(OnErrorThrowable.addValueAsLastCause(new MissingBackpressureException(), t11));
        }

        /* renamed from: a0 */
        public void m161685a0(C39710c<T> c39710c, T t11) throws Throwable {
            C39917j c39917jM162213g = c39710c.f144278i;
            if (c39917jM162213g == null) {
                c39917jM162213g = C39917j.m162213g();
                c39710c.m162245l(c39917jM162213g);
                c39710c.f144278i = c39917jM162213g;
            }
            try {
                c39917jM162213g.m162216J(NotificationLite.m161596j(t11));
            } catch (IllegalStateException e11) {
                if (c39710c.isUnsubscribed()) {
                    return;
                }
                c39710c.unsubscribe();
                c39710c.onError(e11);
            } catch (MissingBackpressureException e12) {
                c39710c.unsubscribe();
                c39710c.onError(e12);
            }
        }

        /* renamed from: b0 */
        public void m161686b0(C39710c<T> c39710c) {
            C39917j c39917j = c39710c.f144278i;
            if (c39917j != null) {
                c39917j.m162219S();
            }
            this.f144286k.m162405e(c39710c);
            synchronized (this.f144291p) {
                try {
                    C39710c<?>[] c39710cArr = this.f144292q;
                    int length = c39710cArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            i11 = -1;
                            break;
                        } else if (!c39710c.equals(c39710cArr[i11])) {
                            i11++;
                        }
                    }
                    if (i11 < 0) {
                        return;
                    }
                    if (length == 1) {
                        this.f144292q = f144280w;
                        return;
                    }
                    C39710c<?>[] c39710cArr2 = new C39710c[length - 1];
                    System.arraycopy(c39710cArr, 0, c39710cArr2, 0, i11);
                    System.arraycopy(c39710cArr, i11 + 1, c39710cArr2, i11, (length - i11) - 1);
                    this.f144292q = c39710cArr2;
                } finally {
                }
            }
        }

        /* renamed from: c0 */
        public final void m161687c0() {
            ArrayList arrayList = new ArrayList(this.f144287l);
            if (arrayList.size() == 1) {
                this.f144281f.onError((Throwable) arrayList.get(0));
            } else {
                this.f144281f.onError(new CompositeException(arrayList));
            }
        }

        /* renamed from: e0 */
        public void m161689e0(T t11) throws Throwable {
            long j11 = this.f144284i.get();
            boolean z11 = false;
            if (j11 != 0) {
                synchronized (this) {
                    try {
                        j11 = this.f144284i.get();
                        if (!this.f144289n && j11 != 0) {
                            z11 = true;
                            this.f144289n = true;
                        }
                    } finally {
                    }
                }
            }
            if (!z11) {
                m161684Z(t11);
                m161676Q();
                return;
            }
            Queue<Object> queue = this.f144285j;
            if (queue == null || queue.isEmpty()) {
                m161679U(t11, j11);
            } else {
                m161684Z(t11);
                m161678T();
            }
        }

        /* renamed from: f0 */
        public void m161690f0(C39710c<T> c39710c, T t11) throws Throwable {
            long j11 = this.f144284i.get();
            boolean z11 = false;
            if (j11 != 0) {
                synchronized (this) {
                    try {
                        j11 = this.f144284i.get();
                        if (!this.f144289n && j11 != 0) {
                            z11 = true;
                            this.f144289n = true;
                        }
                    } finally {
                    }
                }
            }
            if (!z11) {
                m161685a0(c39710c, t11);
                m161676Q();
                return;
            }
            C39917j c39917j = c39710c.f144278i;
            if (c39917j == null || c39917j.m162227j()) {
                m161680V(c39710c, t11, j11);
            } else {
                m161685a0(c39710c, t11);
                m161678T();
            }
        }

        public C39711d(AbstractC39923l<? super T> abstractC39923l, boolean z11, int i11) {
            this.f144281f = abstractC39923l;
            this.f144282g = z11;
            this.f144283h = i11;
            if (i11 == Integer.MAX_VALUE) {
                this.f144296u = Integer.MAX_VALUE;
                m162244E(Long.MAX_VALUE);
            } else {
                this.f144296u = Math.max(1, i11 >> 1);
                m162244E(i11);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: J */
        public void m161674J(C39710c<T> c39710c) {
            m161681W().m162401a(c39710c);
            synchronized (this.f144291p) {
                C39710c<?>[] c39710cArr = this.f144292q;
                int length = c39710cArr.length;
                C39710c<?>[] c39710cArr2 = new C39710c[length + 1];
                System.arraycopy(c39710cArr, 0, c39710cArr2, 0, length);
                c39710cArr2[length] = c39710c;
                this.f144292q = c39710cArr2;
            }
        }

        /* renamed from: d0 */
        public void m161688d0(long j11) {
            m162244E(j11);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) throws Throwable {
            m161682X().offer(th2);
            this.f144288m = true;
            m161676Q();
        }
    }

    /* renamed from: g */
    public static <T> OperatorMerge<T> m161670g(boolean z11) {
        return z11 ? (OperatorMerge<T>) C39708a.f144272a : (OperatorMerge<T>) C39709b.f144273a;
    }

    /* renamed from: k */
    public static <T> OperatorMerge<T> m161671k(boolean z11, int i11) {
        if (i11 > 0) {
            return i11 == Integer.MAX_VALUE ? m161670g(z11) : new OperatorMerge<>(z11, i11);
        }
        throw new IllegalArgumentException("maxConcurrent > 0 required but it was " + i11);
    }

    public OperatorMerge(boolean z11, int i11) {
        this.f144270a = z11;
        this.f144271b = i11;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<C39625e<? extends T>> abstractC39923lM161672f = m161672f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161672f;
    }

    /* renamed from: f */
    public AbstractC39923l<C39625e<? extends T>> m161672f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39711d c39711d = new C39711d(abstractC39923l, this.f144270a, this.f144271b);
        MergeProducer<T> mergeProducer = new MergeProducer<>(c39711d);
        c39711d.f144284i = mergeProducer;
        abstractC39923l.m162245l(c39711d);
        abstractC39923l.setProducer(mergeProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c39711d;
    }
}
