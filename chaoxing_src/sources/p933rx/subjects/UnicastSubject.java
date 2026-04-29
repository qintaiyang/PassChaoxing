package p933rx.subjects;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32482g0;
import d90.C32484h0;
import d90.C32496n0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.AbstractC0000a;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorThrowable;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.operators.C39729a;
import p933rx.internal.operators.NotificationLite;
import p933rx.internal.util.atomic.C39907f;
import p933rx.internal.util.atomic.C39908g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class UnicastSubject<T> extends AbstractC39943d<T, T> {

    /* renamed from: b */
    public final State<T> f145695b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class State<T> extends AtomicLong implements InterfaceC39671g, InterfaceC39631f<T>, C39625e.a<T>, InterfaceC39924m {
        private static final long serialVersionUID = -9044104859202255786L;
        volatile boolean caughtUp;
        final boolean delayError;
        volatile boolean done;
        boolean emitting;
        Throwable error;
        boolean missed;
        final Queue<Object> queue;
        final AtomicReference<AbstractC39923l<? super T>> subscriber = new AtomicReference<>();
        final AtomicReference<InterfaceC39645a> terminateOnce;

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC39923l) obj);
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
            boolean z11;
            synchronized (this) {
                try {
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    Queue<Object> queue = this.queue;
                    boolean z12 = this.delayError;
                    while (true) {
                        AbstractC39923l<? super T> abstractC39923l = this.subscriber.get();
                        if (abstractC39923l == null) {
                            z11 = false;
                        } else {
                            if (checkTerminated(this.done, queue.isEmpty(), z12, abstractC39923l)) {
                                return;
                            }
                            long j11 = get();
                            z11 = j11 == Long.MAX_VALUE;
                            long j12 = 0;
                            while (j11 != 0) {
                                boolean z13 = this.done;
                                Object objPoll = queue.poll();
                                boolean z14 = objPoll == null;
                                if (checkTerminated(z13, z14, z12, abstractC39923l)) {
                                    return;
                                }
                                if (z14) {
                                    break;
                                }
                                AbstractC0000a.a aVar = (Object) NotificationLite.m161591e(objPoll);
                                try {
                                    abstractC39923l.onNext(aVar);
                                    j11--;
                                    j12++;
                                } catch (Throwable th2) {
                                    queue.clear();
                                    C39630a.m161402e(th2);
                                    abstractC39923l.onError(OnErrorThrowable.addValueAsLastCause(th2, aVar));
                                    return;
                                }
                            }
                            if (!z11 && j12 != 0) {
                                addAndGet(-j12);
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

        public void call(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C0959k.m1530a(this.subscriber, null, abstractC39923l)) {
                abstractC39923l.m162245l(this);
                abstractC39923l.setProducer(this);
            } else {
                abstractC39923l.onError(new IllegalStateException("Only a single subscriber is allowed"));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void doTerminate() {
            InterfaceC39645a interfaceC39645a;
            AtomicReference<InterfaceC39645a> atomicReference = this.terminateOnce;
            if (atomicReference == null || (interfaceC39645a = atomicReference.get()) == null || !C0959k.m1530a(atomicReference, interfaceC39645a, null)) {
                return;
            }
            interfaceC39645a.call();
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.done;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            boolean z11;
            if (this.done) {
                return;
            }
            doTerminate();
            this.done = true;
            if (!this.caughtUp) {
                synchronized (this) {
                    z11 = this.caughtUp;
                }
                if (!z11) {
                    replay();
                    return;
                }
            }
            this.subscriber.get().onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            boolean z11;
            if (this.done) {
                return;
            }
            doTerminate();
            this.error = th2;
            this.done = true;
            if (!this.caughtUp) {
                synchronized (this) {
                    z11 = this.caughtUp;
                }
                if (!z11) {
                    replay();
                    return;
                }
            }
            this.subscriber.get().onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            boolean z11;
            if (this.done) {
                return;
            }
            if (!this.caughtUp) {
                synchronized (this) {
                    try {
                        if (this.caughtUp) {
                            z11 = false;
                        } else {
                            this.queue.offer(NotificationLite.m161596j(t11));
                            z11 = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z11) {
                    replay();
                    return;
                }
            }
            AbstractC39923l<? super T> abstractC39923l = this.subscriber.get();
            try {
                abstractC39923l.onNext(t11);
            } catch (Throwable th3) {
                C39630a.m161404g(th3, abstractC39923l, t11);
            }
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= 0 required");
            }
            if (j11 > 0) {
                C39729a.m161739b(this, j11);
                replay();
            } else if (this.done) {
                replay();
            }
        }

        public State(int i11, boolean z11, InterfaceC39645a interfaceC39645a) {
            AtomicReference<InterfaceC39645a> atomicReference;
            Queue<Object> c39907f;
            Queue<Object> c39908g;
            if (interfaceC39645a != null) {
                atomicReference = new AtomicReference<>(interfaceC39645a);
            } else {
                atomicReference = null;
            }
            this.terminateOnce = atomicReference;
            this.delayError = z11;
            if (i11 > 1) {
                if (C32496n0.m132333f()) {
                    c39908g = new C32484h0<>(i11);
                } else {
                    c39908g = new C39908g<>(i11);
                }
            } else {
                if (C32496n0.m132333f()) {
                    c39907f = new C32482g0<>();
                } else {
                    c39907f = new C39907f<>();
                }
                c39908g = c39907f;
            }
            this.queue = c39908g;
        }

        public boolean checkTerminated(boolean z11, boolean z12, boolean z13, AbstractC39923l<? super T> abstractC39923l) {
            if (abstractC39923l.isUnsubscribed()) {
                this.queue.clear();
                return true;
            }
            if (z11) {
                Throwable th2 = this.error;
                if (th2 != null && !z13) {
                    this.queue.clear();
                    abstractC39923l.onError(th2);
                    return true;
                }
                if (z12) {
                    if (th2 != null) {
                        abstractC39923l.onError(th2);
                    } else {
                        abstractC39923l.onCompleted();
                    }
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // p933rx.InterfaceC39924m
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
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: A7 */
    public static <T> UnicastSubject<T> m162358A7(boolean z11) {
        return new UnicastSubject<>(new State(16, z11, null));
    }

    /* renamed from: w7 */
    public static <T> UnicastSubject<T> m162359w7() {
        return m162360x7(16);
    }

    /* renamed from: x7 */
    public static <T> UnicastSubject<T> m162360x7(int i11) {
        return new UnicastSubject<>(new State(i11, false, null));
    }

    /* renamed from: y7 */
    public static <T> UnicastSubject<T> m162361y7(int i11, InterfaceC39645a interfaceC39645a) {
        return new UnicastSubject<>(new State(i11, false, interfaceC39645a));
    }

    /* renamed from: z7 */
    public static <T> UnicastSubject<T> m162362z7(int i11, InterfaceC39645a interfaceC39645a, boolean z11) {
        return new UnicastSubject<>(new State(i11, z11, interfaceC39645a));
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f145695b.onCompleted();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f145695b.onError(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145695b.onNext(t11);
    }

    @Override // p933rx.subjects.AbstractC39943d
    /* renamed from: u7 */
    public boolean mo161568u7() {
        return this.f145695b.subscriber.get() != null;
    }

    public UnicastSubject(State<T> state) {
        super(state);
        this.f145695b = state;
    }
}
