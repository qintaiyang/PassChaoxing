package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorOnBackpressureLatest<T> implements C6842e.b<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LatestEmitter<T> extends AtomicLong implements InterfaceC6888g, InterfaceC7141m, InterfaceC6848f<T> {
        static final Object EMPTY = new Object();
        static final long NOT_REQUESTED = -4611686018427387904L;
        private static final long serialVersionUID = -1364393685005146274L;
        final AbstractC7140l<? super T> child;
        volatile boolean done;
        boolean emitting;
        boolean missed;
        C6930b<? super T> parent;
        Throwable terminal;
        final AtomicReference<Object> value = new AtomicReference<>(EMPTY);

        public void emit() throws Throwable {
            boolean z9;
            Object obj;
            synchronized (this) {
                try {
                    boolean z10 = true;
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    this.missed = false;
                    while (true) {
                        try {
                            long j9 = get();
                            if (j9 == Long.MIN_VALUE) {
                                return;
                            }
                            Object obj2 = this.value.get();
                            if (j9 > 0 && obj2 != (obj = EMPTY)) {
                                this.child.onNext(obj2);
                                C0764k.m594a(this.value, obj2, obj);
                                produced(1L);
                                obj2 = obj;
                            }
                            if (obj2 == EMPTY && this.done) {
                                Throwable th = this.terminal;
                                if (th != null) {
                                    this.child.onError(th);
                                } else {
                                    this.child.onCompleted();
                                }
                            }
                            try {
                                synchronized (this) {
                                    try {
                                        if (!this.missed) {
                                            this.emitting = false;
                                            return;
                                        }
                                        this.missed = false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z10 = false;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                z9 = z10;
                                th = th4;
                                if (z9) {
                                    throw th;
                                }
                                synchronized (this) {
                                    this.emitting = false;
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z9 = false;
                        }
                    }
                } finally {
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() throws Throwable {
            this.done = true;
            emit();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) throws Throwable {
            this.terminal = th;
            this.done = true;
            emit();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            this.value.lazySet(t9);
            emit();
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) throws Throwable {
            long j10;
            long j11;
            if (j9 >= 0) {
                do {
                    j10 = get();
                    if (j10 == Long.MIN_VALUE) {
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
                if (j10 == NOT_REQUESTED) {
                    this.parent.m23247J(Long.MAX_VALUE);
                }
                emit();
            }
        }

        public LatestEmitter(AbstractC7140l<? super T> abstractC7140l) {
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

        public long produced(long j9) {
            long j10;
            long j11;
            do {
                j10 = get();
                if (j10 < 0) {
                    return j10;
                }
                j11 = j10 - j9;
            } while (!compareAndSet(j10, j11));
            return j11;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (get() >= 0) {
                getAndSet(Long.MIN_VALUE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorOnBackpressureLatest$a */
    public static final class C6929a {

        /* renamed from: a */
        public static final OperatorOnBackpressureLatest<Object> f21074a = new OperatorOnBackpressureLatest<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorOnBackpressureLatest$b */
    public static final class C6930b<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final LatestEmitter<T> f21075f;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() throws Throwable {
            this.f21075f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) throws Throwable {
            this.f21075f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            this.f21075f.onNext(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(0L);
        }

        public C6930b(LatestEmitter<T> latestEmitter) {
            this.f21075f = latestEmitter;
        }

        /* renamed from: J */
        public void m23247J(long j9) {
            m23798E(j9);
        }
    }

    /* renamed from: g */
    public static <T> OperatorOnBackpressureLatest<T> m23245g() {
        return (OperatorOnBackpressureLatest<T>) C6929a.f21074a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23246f = m23246f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23246f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23246f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        LatestEmitter latestEmitter = new LatestEmitter(abstractC7140l);
        C6930b<? super T> c6930b = new C6930b<>(latestEmitter);
        latestEmitter.parent = c6930b;
        abstractC7140l.m23799l(c6930b);
        abstractC7140l.m23799l(latestEmitter);
        abstractC7140l.setProducer(latestEmitter);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c6930b;
    }
}
