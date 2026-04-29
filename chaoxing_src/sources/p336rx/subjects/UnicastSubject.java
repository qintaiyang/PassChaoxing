package p336rx.subjects;

import android.R;
import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5747g0;
import d90.C5749h0;
import d90.C5761n0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorThrowable;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.operators.C6946a;
import p336rx.internal.operators.NotificationLite;
import p336rx.internal.util.atomic.C7124f;
import p336rx.internal.util.atomic.C7125g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class UnicastSubject<T> extends AbstractC7160d<T, T> {

    /* renamed from: b */
    public final State<T> f22471b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class State<T> extends AtomicLong implements InterfaceC6888g, InterfaceC6848f<T>, C6842e.a<T>, InterfaceC7141m {
        private static final long serialVersionUID = -9044104859202255786L;
        volatile boolean caughtUp;
        final boolean delayError;
        volatile boolean done;
        boolean emitting;
        Throwable error;
        boolean missed;
        final Queue<Object> queue;
        final AtomicReference<AbstractC7140l<? super T>> subscriber = new AtomicReference<>();
        final AtomicReference<InterfaceC6862a> terminateOnce;

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0084, code lost:
        
            if (r7 == false) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x008a, code lost:
        
            if (r0.isEmpty() == false) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x008c, code lost:
        
            r15.caughtUp = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
        
            r15.emitting = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0094, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void replay() {
            boolean z9;
            synchronized (this) {
                try {
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    Queue<Object> queue = this.queue;
                    boolean z10 = this.delayError;
                    while (true) {
                        AbstractC7140l<? super T> abstractC7140l = this.subscriber.get();
                        if (abstractC7140l == null) {
                            z9 = false;
                        } else {
                            if (checkTerminated(this.done, queue.isEmpty(), z10, abstractC7140l)) {
                                return;
                            }
                            long j9 = get();
                            z9 = j9 == Long.MAX_VALUE;
                            long j10 = 0;
                            while (j9 != 0) {
                                boolean z11 = this.done;
                                Object objPoll = queue.poll();
                                boolean z12 = objPoll == null;
                                if (checkTerminated(z11, z12, z10, abstractC7140l)) {
                                    return;
                                }
                                if (z12) {
                                    break;
                                }
                                R.attr attrVar = (Object) NotificationLite.m23145e(objPoll);
                                try {
                                    abstractC7140l.onNext(attrVar);
                                    j9--;
                                    j10++;
                                } catch (Throwable th) {
                                    queue.clear();
                                    C6847a.m22956e(th);
                                    abstractC7140l.onError(OnErrorThrowable.addValueAsLastCause(th, attrVar));
                                    return;
                                }
                            }
                            if (!z9 && j10 != 0) {
                                addAndGet(-j10);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (!this.missed) {
                                    break;
                                } else {
                                    this.missed = false;
                                }
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        public void call(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C0764k.m594a(this.subscriber, null, abstractC7140l)) {
                abstractC7140l.m23799l(this);
                abstractC7140l.setProducer(this);
            } else {
                abstractC7140l.onError(new IllegalStateException("Only a single subscriber is allowed"));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void doTerminate() {
            InterfaceC6862a interfaceC6862a;
            AtomicReference<InterfaceC6862a> atomicReference = this.terminateOnce;
            if (atomicReference == null || (interfaceC6862a = atomicReference.get()) == null || !C0764k.m594a(atomicReference, interfaceC6862a, null)) {
                return;
            }
            interfaceC6862a.call();
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.done;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            boolean z9;
            if (this.done) {
                return;
            }
            doTerminate();
            this.done = true;
            if (!this.caughtUp) {
                synchronized (this) {
                    z9 = this.caughtUp;
                }
                if (!z9) {
                    replay();
                    return;
                }
            }
            this.subscriber.get().onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            boolean z9;
            if (this.done) {
                return;
            }
            doTerminate();
            this.error = th;
            this.done = true;
            if (!this.caughtUp) {
                synchronized (this) {
                    z9 = this.caughtUp;
                }
                if (!z9) {
                    replay();
                    return;
                }
            }
            this.subscriber.get().onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            boolean z9;
            if (this.done) {
                return;
            }
            if (!this.caughtUp) {
                synchronized (this) {
                    try {
                        if (this.caughtUp) {
                            z9 = false;
                        } else {
                            this.queue.offer(NotificationLite.m23150j(t9));
                            z9 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z9) {
                    replay();
                    return;
                }
            }
            AbstractC7140l<? super T> abstractC7140l = this.subscriber.get();
            try {
                abstractC7140l.onNext(t9);
            } catch (Throwable th2) {
                C6847a.m22958g(th2, abstractC7140l, t9);
            }
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= 0 required");
            }
            if (j9 > 0) {
                C6946a.m23293b(this, j9);
                replay();
            } else if (this.done) {
                replay();
            }
        }

        public State(int i9, boolean z9, InterfaceC6862a interfaceC6862a) {
            AtomicReference<InterfaceC6862a> atomicReference;
            Queue<Object> c7124f;
            Queue<Object> c7125g;
            if (interfaceC6862a != null) {
                atomicReference = new AtomicReference<>(interfaceC6862a);
            } else {
                atomicReference = null;
            }
            this.terminateOnce = atomicReference;
            this.delayError = z9;
            if (i9 > 1) {
                if (C5761n0.m19315f()) {
                    c7125g = new C5749h0<>(i9);
                } else {
                    c7125g = new C7125g<>(i9);
                }
            } else {
                if (C5761n0.m19315f()) {
                    c7124f = new C5747g0<>();
                } else {
                    c7124f = new C7124f<>();
                }
                c7125g = c7124f;
            }
            this.queue = c7125g;
        }

        public boolean checkTerminated(boolean z9, boolean z10, boolean z11, AbstractC7140l<? super T> abstractC7140l) {
            if (abstractC7140l.isUnsubscribed()) {
                this.queue.clear();
                return true;
            }
            if (z9) {
                Throwable th = this.error;
                if (th != null && !z11) {
                    this.queue.clear();
                    abstractC7140l.onError(th);
                    return true;
                }
                if (z10) {
                    if (th != null) {
                        abstractC7140l.onError(th);
                    } else {
                        abstractC7140l.onCompleted();
                    }
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            doTerminate();
            this.done = true;
            synchronized (this) {
                try {
                    if (this.emitting) {
                        return;
                    }
                    this.emitting = true;
                    this.queue.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: A7 */
    public static <T> UnicastSubject<T> m23912A7(boolean z9) {
        return new UnicastSubject<>(new State(16, z9, null));
    }

    /* renamed from: w7 */
    public static <T> UnicastSubject<T> m23913w7() {
        return m23914x7(16);
    }

    /* renamed from: x7 */
    public static <T> UnicastSubject<T> m23914x7(int i9) {
        return new UnicastSubject<>(new State(i9, false, null));
    }

    /* renamed from: y7 */
    public static <T> UnicastSubject<T> m23915y7(int i9, InterfaceC6862a interfaceC6862a) {
        return new UnicastSubject<>(new State(i9, false, interfaceC6862a));
    }

    /* renamed from: z7 */
    public static <T> UnicastSubject<T> m23916z7(int i9, InterfaceC6862a interfaceC6862a, boolean z9) {
        return new UnicastSubject<>(new State(i9, z9, interfaceC6862a));
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f22471b.onCompleted();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f22471b.onError(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22471b.onNext(t9);
    }

    @Override // p336rx.subjects.AbstractC7160d
    /* renamed from: u7 */
    public boolean mo23122u7() {
        return this.f22471b.subscriber.get() != null;
    }

    public UnicastSubject(State<T> state) {
        super(state);
        this.f22471b = state;
    }
}
