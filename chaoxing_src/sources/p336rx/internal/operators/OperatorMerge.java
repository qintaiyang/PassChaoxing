package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5763p;
import d90.C5773z;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.exceptions.OnErrorThrowable;
import p336rx.internal.util.C7134j;
import p336rx.internal.util.ScalarSynchronousObservable;
import p336rx.internal.util.atomic.C7122d;
import p336rx.internal.util.atomic.C7125g;
import p336rx.internal.util.atomic.SpscExactAtomicArrayQueue;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorMerge<T> implements C6842e.b<T, C6842e<? extends T>> {

    /* renamed from: a */
    public final boolean f21046a;

    /* renamed from: b */
    public final int f21047b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeProducer<T> extends AtomicLong implements InterfaceC6888g {
        private static final long serialVersionUID = -1214379189873595503L;
        final C6928d<T> subscriber;

        public long produced(int i9) {
            return addAndGet(-i9);
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) throws Throwable {
            if (j9 <= 0) {
                if (j9 < 0) {
                    throw new IllegalArgumentException("n >= 0 required");
                }
            } else {
                if (get() == Long.MAX_VALUE) {
                    return;
                }
                C6946a.m23293b(this, j9);
                this.subscriber.m23230Q();
            }
        }

        public MergeProducer(C6928d<T> c6928d) {
            this.subscriber = c6928d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorMerge$a */
    public static final class C6925a {

        /* renamed from: a */
        public static final OperatorMerge<Object> f21048a = new OperatorMerge<>(true, Integer.MAX_VALUE);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorMerge$b */
    public static final class C6926b {

        /* renamed from: a */
        public static final OperatorMerge<Object> f21049a = new OperatorMerge<>(false, Integer.MAX_VALUE);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorMerge$c */
    public static final class C6927c<T> extends AbstractC7140l<T> {

        /* renamed from: k */
        public static final int f21050k = C7134j.f22337d / 4;

        /* renamed from: f */
        public final C6928d<T> f21051f;

        /* renamed from: g */
        public final long f21052g;

        /* renamed from: h */
        public volatile boolean f21053h;

        /* renamed from: i */
        public volatile C7134j f21054i;

        /* renamed from: j */
        public int f21055j;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() throws Throwable {
            this.f21053h = true;
            this.f21051f.m23230Q();
        }

        /* renamed from: J */
        public void m23227J(long j9) {
            int i9 = this.f21055j - ((int) j9);
            if (i9 > f21050k) {
                this.f21055j = i9;
                return;
            }
            int i10 = C7134j.f22337d;
            this.f21055j = i10;
            int i11 = i10 - i9;
            if (i11 > 0) {
                m23798E(i11);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) throws Throwable {
            this.f21051f.m23236X().offer(th);
            this.f21053h = true;
            this.f21051f.m23230Q();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            this.f21051f.m23244f0(this, t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            int i9 = C7134j.f22337d;
            this.f21055j = i9;
            m23798E(i9);
        }

        public C6927c(C6928d<T> c6928d, long j9) {
            this.f21051f = c6928d;
            this.f21052g = j9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorMerge$d */
    public static final class C6928d<T> extends AbstractC7140l<C6842e<? extends T>> {

        /* renamed from: w */
        public static final C6927c<?>[] f21056w = new C6927c[0];

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21057f;

        /* renamed from: g */
        public final boolean f21058g;

        /* renamed from: h */
        public final int f21059h;

        /* renamed from: i */
        public MergeProducer<T> f21060i;

        /* renamed from: j */
        public volatile Queue<Object> f21061j;

        /* renamed from: k */
        public volatile C7164b f21062k;

        /* renamed from: l */
        public volatile ConcurrentLinkedQueue<Throwable> f21063l;

        /* renamed from: m */
        public volatile boolean f21064m;

        /* renamed from: n */
        public boolean f21065n;

        /* renamed from: o */
        public boolean f21066o;

        /* renamed from: p */
        public final Object f21067p = new Object();

        /* renamed from: q */
        public volatile C6927c<?>[] f21068q = f21056w;

        /* renamed from: r */
        public long f21069r;

        /* renamed from: s */
        public long f21070s;

        /* renamed from: t */
        public int f21071t;

        /* renamed from: u */
        public final int f21072u;

        /* renamed from: v */
        public int f21073v;

        /* renamed from: Q */
        public void m23230Q() throws Throwable {
            synchronized (this) {
                try {
                    if (this.f21065n) {
                        this.f21066o = true;
                    } else {
                        this.f21065n = true;
                        m23232T();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
        /* renamed from: U */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m23233U(T t9, long j9) throws Throwable {
            boolean z9 = true;
            try {
                try {
                    this.f21057f.onNext(t9);
                } catch (Throwable th) {
                    try {
                        if (!this.f21058g) {
                            C6847a.m22956e(th);
                            unsubscribe();
                            onError(th);
                            return;
                        }
                        m23236X().offer(th);
                    } catch (Throwable th2) {
                        th = th2;
                        z9 = false;
                        if (!z9) {
                        }
                        throw th;
                    }
                }
                if (j9 != Long.MAX_VALUE) {
                    this.f21060i.produced(1);
                }
                int i9 = this.f21073v + 1;
                if (i9 == this.f21072u) {
                    this.f21073v = 0;
                    m23242d0(i9);
                } else {
                    this.f21073v = i9;
                }
                synchronized (this) {
                    try {
                        if (!this.f21066o) {
                            this.f21065n = false;
                        } else {
                            this.f21066o = false;
                            m23232T();
                        }
                    } finally {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (!z9) {
                    synchronized (this) {
                        this.f21065n = false;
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
        public void m23234V(C6927c<T> c6927c, T t9, long j9) throws Throwable {
            boolean z9 = true;
            try {
                try {
                    this.f21057f.onNext(t9);
                } catch (Throwable th) {
                    try {
                        if (!this.f21058g) {
                            C6847a.m22956e(th);
                            c6927c.unsubscribe();
                            c6927c.onError(th);
                            return;
                        }
                        m23236X().offer(th);
                    } catch (Throwable th2) {
                        th = th2;
                        z9 = false;
                        if (!z9) {
                        }
                        throw th;
                    }
                }
                if (j9 != Long.MAX_VALUE) {
                    this.f21060i.produced(1);
                }
                c6927c.m23227J(1L);
                synchronized (this) {
                    try {
                        if (!this.f21066o) {
                            this.f21065n = false;
                        } else {
                            this.f21066o = false;
                            m23232T();
                        }
                    } finally {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (!z9) {
                    synchronized (this) {
                        this.f21065n = false;
                    }
                }
                throw th;
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() throws Throwable {
            this.f21064m = true;
            m23230Q();
        }

        /* renamed from: K */
        public boolean m23229K() {
            if (this.f21057f.isUnsubscribed()) {
                return true;
            }
            ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue = this.f21063l;
            if (this.f21058g || concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
                return false;
            }
            try {
                m23241c0();
                return true;
            } finally {
                unsubscribe();
            }
        }

        /* renamed from: S */
        public void m23231S() {
            int i9 = this.f21073v + 1;
            if (i9 != this.f21072u) {
                this.f21073v = i9;
            } else {
                this.f21073v = 0;
                m23242d0(i9);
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
        
            r16 = r22.f21060i.produced(r6);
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
        public void m23232T() throws Throwable {
            boolean z9;
            long jProduced;
            int i9;
            boolean z10;
            long j9;
            int i10;
            try {
                AbstractC7140l<? super T> abstractC7140l = this.f21057f;
                while (!m23229K()) {
                    Queue<Object> queue = this.f21061j;
                    long j10 = this.f21060i.get();
                    boolean z11 = j10 == Long.MAX_VALUE;
                    if (queue != null) {
                        int i11 = 0;
                        while (true) {
                            jProduced = j10;
                            int i12 = 0;
                            i9 = i11;
                            Object obj = null;
                            while (true) {
                                if (jProduced <= 0) {
                                    break;
                                }
                                Object objPoll = queue.poll();
                                if (m23229K()) {
                                    return;
                                }
                                if (objPoll == null) {
                                    obj = objPoll;
                                    break;
                                }
                                try {
                                    abstractC7140l.onNext((Object) NotificationLite.m23145e(objPoll));
                                } catch (Throwable th) {
                                    if (!this.f21058g) {
                                        C6847a.m22956e(th);
                                        unsubscribe();
                                        abstractC7140l.onError(th);
                                        return;
                                    }
                                    m23236X().offer(th);
                                }
                                i9++;
                                i12++;
                                jProduced--;
                                obj = objPoll;
                            }
                            i11 = i9;
                            j10 = jProduced;
                        }
                    } else {
                        jProduced = j10;
                        i9 = 0;
                    }
                    boolean z12 = this.f21064m;
                    Queue<Object> queue2 = this.f21061j;
                    C6927c<?>[] c6927cArr = this.f21068q;
                    int length = c6927cArr.length;
                    if (z12 && ((queue2 == null || queue2.isEmpty()) && length == 0)) {
                        ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue = this.f21063l;
                        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                            m23241c0();
                            return;
                        }
                        abstractC7140l.onCompleted();
                        return;
                    }
                    if (length > 0) {
                        boolean z13 = z11;
                        long j11 = this.f21070s;
                        int i13 = this.f21071t;
                        if (length > i13) {
                            j9 = 1;
                            if (c6927cArr[i13].f21052g != j11) {
                            }
                            z10 = false;
                            for (i10 = 0; i10 < length; i10++) {
                                if (m23229K()) {
                                    return;
                                }
                                C6927c<?> c6927c = c6927cArr[i13];
                                Object objM23772Q = null;
                                do {
                                    int i14 = 0;
                                    while (jProduced > 0) {
                                        if (m23229K()) {
                                            return;
                                        }
                                        C7134j c7134j = c6927c.f21054i;
                                        if (c7134j != null && (objM23772Q = c7134j.m23772Q()) != null) {
                                            try {
                                                try {
                                                    abstractC7140l.onNext((Object) NotificationLite.m23145e(objM23772Q));
                                                    jProduced -= j9;
                                                    i14++;
                                                } catch (Throwable th2) {
                                                    C6847a.m22956e(th2);
                                                    try {
                                                        abstractC7140l.onError(th2);
                                                        unsubscribe();
                                                        return;
                                                    } catch (Throwable th3) {
                                                        unsubscribe();
                                                        throw th3;
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                z9 = true;
                                                if (!z9) {
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    if (i14 > 0) {
                                        jProduced = !z13 ? this.f21060i.produced(i14) : Long.MAX_VALUE;
                                        c6927c.m23227J(i14);
                                    }
                                    if (jProduced == 0) {
                                        break;
                                    }
                                } while (objM23772Q != null);
                                boolean z14 = c6927c.f21053h;
                                C7134j c7134j2 = c6927c.f21054i;
                                if (z14 && (c7134j2 == null || c7134j2.m23781j())) {
                                    m23240b0(c6927c);
                                    if (m23229K()) {
                                        return;
                                    }
                                    i9++;
                                    z10 = true;
                                }
                                if (jProduced == 0) {
                                    break;
                                }
                                i13++;
                                if (i13 == length) {
                                    i13 = 0;
                                }
                            }
                            this.f21071t = i13;
                            this.f21070s = c6927cArr[i13].f21052g;
                        } else {
                            j9 = 1;
                        }
                        if (length <= i13) {
                            i13 = 0;
                        }
                        for (int i15 = 0; i15 < length && c6927cArr[i13].f21052g != j11; i15++) {
                            i13++;
                            if (i13 == length) {
                                i13 = 0;
                            }
                        }
                        this.f21071t = i13;
                        this.f21070s = c6927cArr[i13].f21052g;
                        z10 = false;
                        while (i10 < length) {
                        }
                        this.f21071t = i13;
                        this.f21070s = c6927cArr[i13].f21052g;
                    } else {
                        z10 = false;
                    }
                    if (i9 > 0) {
                        m23798E(i9);
                    }
                    if (!z10) {
                        synchronized (this) {
                            try {
                                if (!this.f21066o) {
                                    try {
                                        this.f21065n = false;
                                        return;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        z9 = true;
                                        while (true) {
                                            try {
                                                break;
                                            } catch (Throwable th6) {
                                                th = th6;
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                this.f21066o = false;
                            } catch (Throwable th7) {
                                th = th7;
                                z9 = false;
                            }
                        }
                        try {
                            break;
                            throw th;
                        } catch (Throwable th8) {
                            th = th8;
                            if (!z9) {
                                synchronized (this) {
                                    this.f21065n = false;
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                z9 = false;
            }
        }

        /* renamed from: W */
        public C7164b m23235W() {
            C7164b c7164b;
            boolean z9;
            C7164b c7164b2 = this.f21062k;
            if (c7164b2 != null) {
                return c7164b2;
            }
            synchronized (this) {
                try {
                    c7164b = this.f21062k;
                    if (c7164b == null) {
                        c7164b = new C7164b();
                        this.f21062k = c7164b;
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z9) {
                m23799l(c7164b);
            }
            return c7164b;
        }

        /* renamed from: X */
        public Queue<Throwable> m23236X() {
            ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue;
            ConcurrentLinkedQueue<Throwable> concurrentLinkedQueue2 = this.f21063l;
            if (concurrentLinkedQueue2 != null) {
                return concurrentLinkedQueue2;
            }
            synchronized (this) {
                try {
                    concurrentLinkedQueue = this.f21063l;
                    if (concurrentLinkedQueue == null) {
                        concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                        this.f21063l = concurrentLinkedQueue;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return concurrentLinkedQueue;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.InterfaceC6848f
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public void onNext(C6842e<? extends T> c6842e) throws Throwable {
            if (c6842e == null) {
                return;
            }
            if (c6842e == C6842e.m22578Q1()) {
                m23231S();
                return;
            }
            if (c6842e instanceof ScalarSynchronousObservable) {
                m23243e0(((ScalarSynchronousObservable) c6842e).m23662w7());
                return;
            }
            long j9 = this.f21069r;
            this.f21069r = 1 + j9;
            C6927c c6927c = new C6927c(this, j9);
            m23228J(c6927c);
            c6842e.m22711H6(c6927c);
            m23230Q();
        }

        /* renamed from: Z */
        public void m23238Z(T t9) throws Throwable {
            Queue<Object> c5773z = this.f21061j;
            if (c5773z == null) {
                int i9 = this.f21059h;
                if (i9 == Integer.MAX_VALUE) {
                    c5773z = new C7125g<>(C7134j.f22337d);
                } else {
                    c5773z = C5763p.m19317a(i9) ? C5761n0.m19315f() ? new C5773z<>(i9) : new C7122d<>(i9) : new SpscExactAtomicArrayQueue<>(i9);
                }
                this.f21061j = c5773z;
            }
            if (c5773z.offer(NotificationLite.m23150j(t9))) {
                return;
            }
            unsubscribe();
            onError(OnErrorThrowable.addValueAsLastCause(new MissingBackpressureException(), t9));
        }

        /* renamed from: a0 */
        public void m23239a0(C6927c<T> c6927c, T t9) throws Throwable {
            C7134j c7134jM23767g = c6927c.f21054i;
            if (c7134jM23767g == null) {
                c7134jM23767g = C7134j.m23767g();
                c6927c.m23799l(c7134jM23767g);
                c6927c.f21054i = c7134jM23767g;
            }
            try {
                c7134jM23767g.m23770J(NotificationLite.m23150j(t9));
            } catch (IllegalStateException e10) {
                if (c6927c.isUnsubscribed()) {
                    return;
                }
                c6927c.unsubscribe();
                c6927c.onError(e10);
            } catch (MissingBackpressureException e11) {
                c6927c.unsubscribe();
                c6927c.onError(e11);
            }
        }

        /* renamed from: b0 */
        public void m23240b0(C6927c<T> c6927c) {
            C7134j c7134j = c6927c.f21054i;
            if (c7134j != null) {
                c7134j.m23773S();
            }
            this.f21062k.m23959e(c6927c);
            synchronized (this.f21067p) {
                try {
                    C6927c<?>[] c6927cArr = this.f21068q;
                    int length = c6927cArr.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            i9 = -1;
                            break;
                        } else if (!c6927c.equals(c6927cArr[i9])) {
                            i9++;
                        }
                    }
                    if (i9 < 0) {
                        return;
                    }
                    if (length == 1) {
                        this.f21068q = f21056w;
                        return;
                    }
                    C6927c<?>[] c6927cArr2 = new C6927c[length - 1];
                    System.arraycopy(c6927cArr, 0, c6927cArr2, 0, i9);
                    System.arraycopy(c6927cArr, i9 + 1, c6927cArr2, i9, (length - i9) - 1);
                    this.f21068q = c6927cArr2;
                } finally {
                }
            }
        }

        /* renamed from: c0 */
        public final void m23241c0() {
            ArrayList arrayList = new ArrayList(this.f21063l);
            if (arrayList.size() == 1) {
                this.f21057f.onError((Throwable) arrayList.get(0));
            } else {
                this.f21057f.onError(new CompositeException(arrayList));
            }
        }

        /* renamed from: e0 */
        public void m23243e0(T t9) throws Throwable {
            long j9 = this.f21060i.get();
            boolean z9 = false;
            if (j9 != 0) {
                synchronized (this) {
                    try {
                        j9 = this.f21060i.get();
                        if (!this.f21065n && j9 != 0) {
                            z9 = true;
                            this.f21065n = true;
                        }
                    } finally {
                    }
                }
            }
            if (!z9) {
                m23238Z(t9);
                m23230Q();
                return;
            }
            Queue<Object> queue = this.f21061j;
            if (queue == null || queue.isEmpty()) {
                m23233U(t9, j9);
            } else {
                m23238Z(t9);
                m23232T();
            }
        }

        /* renamed from: f0 */
        public void m23244f0(C6927c<T> c6927c, T t9) throws Throwable {
            long j9 = this.f21060i.get();
            boolean z9 = false;
            if (j9 != 0) {
                synchronized (this) {
                    try {
                        j9 = this.f21060i.get();
                        if (!this.f21065n && j9 != 0) {
                            z9 = true;
                            this.f21065n = true;
                        }
                    } finally {
                    }
                }
            }
            if (!z9) {
                m23239a0(c6927c, t9);
                m23230Q();
                return;
            }
            C7134j c7134j = c6927c.f21054i;
            if (c7134j == null || c7134j.m23781j()) {
                m23234V(c6927c, t9, j9);
            } else {
                m23239a0(c6927c, t9);
                m23232T();
            }
        }

        public C6928d(AbstractC7140l<? super T> abstractC7140l, boolean z9, int i9) {
            this.f21057f = abstractC7140l;
            this.f21058g = z9;
            this.f21059h = i9;
            if (i9 == Integer.MAX_VALUE) {
                this.f21072u = Integer.MAX_VALUE;
                m23798E(Long.MAX_VALUE);
            } else {
                this.f21072u = Math.max(1, i9 >> 1);
                m23798E(i9);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: J */
        public void m23228J(C6927c<T> c6927c) {
            m23235W().m23955a(c6927c);
            synchronized (this.f21067p) {
                C6927c<?>[] c6927cArr = this.f21068q;
                int length = c6927cArr.length;
                C6927c<?>[] c6927cArr2 = new C6927c[length + 1];
                System.arraycopy(c6927cArr, 0, c6927cArr2, 0, length);
                c6927cArr2[length] = c6927c;
                this.f21068q = c6927cArr2;
            }
        }

        /* renamed from: d0 */
        public void m23242d0(long j9) {
            m23798E(j9);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) throws Throwable {
            m23236X().offer(th);
            this.f21064m = true;
            m23230Q();
        }
    }

    /* renamed from: g */
    public static <T> OperatorMerge<T> m23224g(boolean z9) {
        return z9 ? (OperatorMerge<T>) C6925a.f21048a : (OperatorMerge<T>) C6926b.f21049a;
    }

    /* renamed from: k */
    public static <T> OperatorMerge<T> m23225k(boolean z9, int i9) {
        if (i9 > 0) {
            return i9 == Integer.MAX_VALUE ? m23224g(z9) : new OperatorMerge<>(z9, i9);
        }
        throw new IllegalArgumentException("maxConcurrent > 0 required but it was " + i9);
    }

    public OperatorMerge(boolean z9, int i9) {
        this.f21046a = z9;
        this.f21047b = i9;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<C6842e<? extends T>> abstractC7140lM23226f = m23226f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23226f;
    }

    /* renamed from: f */
    public AbstractC7140l<C6842e<? extends T>> m23226f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C6928d c6928d = new C6928d(abstractC7140l, this.f21046a, this.f21047b);
        MergeProducer<T> mergeProducer = new MergeProducer<>(c6928d);
        c6928d.f21060i = mergeProducer;
        abstractC7140l.m23799l(c6928d);
        abstractC7140l.setProducer(mergeProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c6928d;
    }
}
