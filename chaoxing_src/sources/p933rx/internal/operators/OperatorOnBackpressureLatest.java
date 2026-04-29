package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorOnBackpressureLatest<T> implements C39625e.b<T, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LatestEmitter<T> extends AtomicLong implements InterfaceC39671g, InterfaceC39924m, InterfaceC39631f<T> {
        static final Object EMPTY = new Object();
        static final long NOT_REQUESTED = -4611686018427387904L;
        private static final long serialVersionUID = -1364393685005146274L;
        final AbstractC39923l<? super T> child;
        volatile boolean done;
        boolean emitting;
        boolean missed;
        C39713b<? super T> parent;
        Throwable terminal;
        final AtomicReference<Object> value = new AtomicReference<>(EMPTY);

        public void emit() throws Throwable {
            boolean z11;
            Object obj;
            synchronized (this) {
                try {
                    boolean z12 = true;
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    this.missed = false;
                    while (true) {
                        try {
                            long j11 = get();
                            if (j11 == Long.MIN_VALUE) {
                                return;
                            }
                            Object obj2 = this.value.get();
                            if (j11 > 0 && obj2 != (obj = EMPTY)) {
                                this.child.onNext(obj2);
                                C0959k.m1530a(this.value, obj2, obj);
                                produced(1L);
                                obj2 = obj;
                            }
                            if (obj2 == EMPTY && this.done) {
                                Throwable th2 = this.terminal;
                                if (th2 != null) {
                                    this.child.onError(th2);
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
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z12 = false;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            try {
                                throw th;
                            } catch (Throwable th5) {
                                z11 = z12;
                                th = th5;
                                if (z11) {
                                    throw th;
                                }
                                synchronized (this) {
                                    this.emitting = false;
                                }
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            z11 = false;
                        }
                    }
                } finally {
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() throws Throwable {
            this.done = true;
            emit();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) throws Throwable {
            this.terminal = th2;
            this.done = true;
            emit();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            this.value.lazySet(t11);
            emit();
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) throws Throwable {
            long j12;
            long j13;
            if (j11 >= 0) {
                do {
                    j12 = get();
                    if (j12 == Long.MIN_VALUE) {
                        return;
                    }
                    if (j12 == NOT_REQUESTED) {
                        j13 = j11;
                    } else {
                        j13 = j12 + j11;
                        if (j13 < 0) {
                            j13 = Long.MAX_VALUE;
                        }
                    }
                } while (!compareAndSet(j12, j13));
                if (j12 == NOT_REQUESTED) {
                    this.parent.m161693J(Long.MAX_VALUE);
                }
                emit();
            }
        }

        public LatestEmitter(AbstractC39923l<? super T> abstractC39923l) {
            this.child = abstractC39923l;
            lazySet(NOT_REQUESTED);
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        public long produced(long j11) {
            long j12;
            long j13;
            do {
                j12 = get();
                if (j12 < 0) {
                    return j12;
                }
                j13 = j12 - j11;
            } while (!compareAndSet(j12, j13));
            return j13;
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (get() >= 0) {
                getAndSet(Long.MIN_VALUE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorOnBackpressureLatest$a */
    public static final class C39712a {

        /* renamed from: a */
        public static final OperatorOnBackpressureLatest<Object> f144298a = new OperatorOnBackpressureLatest<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorOnBackpressureLatest$b */
    public static final class C39713b<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final LatestEmitter<T> f144299f;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() throws Throwable {
            this.f144299f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) throws Throwable {
            this.f144299f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            this.f144299f.onNext(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(0L);
        }

        public C39713b(LatestEmitter<T> latestEmitter) {
            this.f144299f = latestEmitter;
        }

        /* renamed from: J */
        public void m161693J(long j11) {
            m162244E(j11);
        }
    }

    /* renamed from: g */
    public static <T> OperatorOnBackpressureLatest<T> m161691g() {
        return (OperatorOnBackpressureLatest<T>) C39712a.f144298a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161692f = m161692f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161692f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161692f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        LatestEmitter latestEmitter = new LatestEmitter(abstractC39923l);
        C39713b<? super T> c39713b = new C39713b<>(latestEmitter);
        latestEmitter.parent = c39713b;
        abstractC39923l.m162245l(c39713b);
        abstractC39923l.m162245l(latestEmitter);
        abstractC39923l.setProducer(latestEmitter);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c39713b;
    }
}
