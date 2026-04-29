package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5749h0;
import d90.C5761n0;
import f90.C5874c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.Emitter;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6874m;
import p336rx.internal.subscriptions.CancellableSubscription;
import p336rx.internal.util.C7134j;
import p336rx.internal.util.atomic.C7125g;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeCreate<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final InterfaceC6863b<Emitter<T>> f20872a;

    /* renamed from: b */
    public final Emitter.BackpressureMode f20873b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BaseEmitter<T> extends AtomicLong implements Emitter<T>, InterfaceC6888g, InterfaceC7141m {
        private static final long serialVersionUID = 7326289992464377023L;
        final AbstractC7140l<? super T> actual;
        final C7166d serial = new C7166d();

        @Override // p336rx.InterfaceC7141m
        public final boolean isUnsubscribed() {
            return this.serial.isUnsubscribed();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            try {
                this.actual.onCompleted();
            } finally {
                this.serial.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            try {
                this.actual.onError(th);
            } finally {
                this.serial.unsubscribe();
            }
        }

        @Override // p336rx.Emitter
        public final void setCancellation(InterfaceC6874m interfaceC6874m) {
            setSubscription(new CancellableSubscription(interfaceC6874m));
        }

        @Override // p336rx.Emitter
        public final void setSubscription(InterfaceC7141m interfaceC7141m) {
            this.serial.m23963b(interfaceC7141m);
        }

        @Override // p336rx.InterfaceC7141m
        public final void unsubscribe() {
            this.serial.unsubscribe();
            onUnsubscribed();
        }

        public BaseEmitter(AbstractC7140l<? super T> abstractC7140l) {
            this.actual = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6888g
        public final void request(long j9) {
            if (C6946a.m23301j(j9)) {
                C6946a.m23293b(this, j9);
                onRequested();
            }
        }

        @Override // p336rx.Emitter
        public final long requested() {
            return get();
        }

        public void onRequested() {
        }

        public void onUnsubscribed() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BufferEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 2427151001689639875L;
        volatile boolean done;
        Throwable error;
        final Queue<Object> queue;
        final AtomicInteger wip;

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p336rx.InterfaceC6848f
        public void onCompleted() {
            this.done = true;
            drain();
        }

        public void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            AbstractC7140l<? super T> abstractC7140l = this.actual;
            Queue<Object> queue = this.queue;
            int iAddAndGet = 1;
            do {
                long j9 = get();
                long j10 = 0;
                while (j10 != j9) {
                    if (abstractC7140l.isUnsubscribed()) {
                        queue.clear();
                        return;
                    }
                    boolean z9 = this.done;
                    Object objPoll = queue.poll();
                    boolean z10 = objPoll == null;
                    if (z9 && z10) {
                        Throwable th = this.error;
                        if (th != null) {
                            super.onError(th);
                            return;
                        } else {
                            super.onCompleted();
                            return;
                        }
                    }
                    if (z10) {
                        break;
                    }
                    abstractC7140l.onNext((Object) NotificationLite.m23145e(objPoll));
                    j10++;
                }
                if (j10 == j9) {
                    if (abstractC7140l.isUnsubscribed()) {
                        queue.clear();
                        return;
                    }
                    boolean z11 = this.done;
                    boolean zIsEmpty = queue.isEmpty();
                    if (z11 && zIsEmpty) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            super.onError(th2);
                            return;
                        } else {
                            super.onCompleted();
                            return;
                        }
                    }
                }
                if (j10 != 0) {
                    C6946a.m23300i(this, j10);
                }
                iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.queue.offer(NotificationLite.m23150j(t9));
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public BufferEmitter(AbstractC7140l<? super T> abstractC7140l, int i9) {
            Queue<Object> c7125g;
            super(abstractC7140l);
            if (C5761n0.m19315f()) {
                c7125g = new C5749h0<>(i9);
            } else {
                c7125g = new C7125g<>(i9);
            }
            this.queue = c7125g;
            this.wip = new AtomicInteger();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onRequested() {
            drain();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ErrorEmitter<T> extends NoOverflowBaseEmitter<T> {
        private static final long serialVersionUID = 338953216916120960L;
        private boolean done;

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.done) {
                return;
            }
            this.done = true;
            super.onCompleted();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.done) {
                C5874c.m19755I(th);
            } else {
                this.done = true;
                super.onError(th);
            }
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter, p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.done) {
                return;
            }
            super.onNext(t9);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter
        public void onOverflow() {
            onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }

        public ErrorEmitter(AbstractC7140l<? super T> abstractC7140l) {
            super(abstractC7140l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LatestEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4023437720691792495L;
        volatile boolean done;
        Throwable error;
        final AtomicReference<Object> queue;
        final AtomicInteger wip;

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p336rx.InterfaceC6848f
        public void onCompleted() {
            this.done = true;
            drain();
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
        
            if (r9 != r5) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
        
            if (r1.isUnsubscribed() == false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r2.lazySet(null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
        
            r5 = r17.done;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
        
            if (r2.get() != null) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
        
            r11 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0069, code lost:
        
            if (r5 == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
        
            if (r11 == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
        
            r1 = r17.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x006f, code lost:
        
            if (r1 == null) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
        
            super.onError(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0075, code lost:
        
            super.onCompleted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0078, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x007b, code lost:
        
            if (r9 == 0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x007d, code lost:
        
            p336rx.internal.operators.C6946a.m23300i(r17, r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0080, code lost:
        
            r4 = r17.wip.addAndGet(-r4);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            AbstractC7140l<? super T> abstractC7140l = this.actual;
            AtomicReference<Object> atomicReference = this.queue;
            int iAddAndGet = 1;
            do {
                long j9 = get();
                long j10 = 0;
                while (true) {
                    boolean z9 = false;
                    if (j10 == j9) {
                        break;
                    }
                    if (abstractC7140l.isUnsubscribed()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z10 = this.done;
                    Object andSet = atomicReference.getAndSet(null);
                    boolean z11 = andSet == null;
                    if (z10 && z11) {
                        Throwable th = this.error;
                        if (th != null) {
                            super.onError(th);
                            return;
                        } else {
                            super.onCompleted();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    abstractC7140l.onNext((Object) NotificationLite.m23145e(andSet));
                    j10++;
                }
            } while (iAddAndGet != 0);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.queue.set(NotificationLite.m23150j(t9));
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }

        public LatestEmitter(AbstractC7140l<? super T> abstractC7140l) {
            super(abstractC7140l);
            this.queue = new AtomicReference<>();
            this.wip = new AtomicInteger();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onRequested() {
            drain();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class NoOverflowBaseEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4127754106204442833L;

        public abstract void onOverflow();

        public void onNext(T t9) {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            if (get() == 0) {
                onOverflow();
            } else {
                this.actual.onNext(t9);
                C6946a.m23300i(this, 1L);
            }
        }

        public NoOverflowBaseEmitter(AbstractC7140l<? super T> abstractC7140l) {
            super(abstractC7140l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class NoneEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long j9;
            if (this.actual.isUnsubscribed()) {
                return;
            }
            this.actual.onNext(t9);
            do {
                j9 = get();
                if (j9 == 0) {
                    return;
                }
            } while (!compareAndSet(j9, j9 - 1));
        }

        public NoneEmitter(AbstractC7140l<? super T> abstractC7140l) {
            super(abstractC7140l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DropEmitter<T> extends NoOverflowBaseEmitter<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        public DropEmitter(AbstractC7140l<? super T> abstractC7140l) {
            super(abstractC7140l);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter
        public void onOverflow() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeCreate$a */
    public static /* synthetic */ class C6900a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20874a;

        static {
            int[] iArr = new int[Emitter.BackpressureMode.values().length];
            f20874a = iArr;
            try {
                iArr[Emitter.BackpressureMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20874a[Emitter.BackpressureMode.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20874a[Emitter.BackpressureMode.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20874a[Emitter.BackpressureMode.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public OnSubscribeCreate(InterfaceC6863b<Emitter<T>> interfaceC6863b, Emitter.BackpressureMode backpressureMode) {
        this.f20872a = interfaceC6863b;
        this.f20873b = backpressureMode;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23167f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23167f(AbstractC7140l<? super T> abstractC7140l) {
        BaseEmitter noneEmitter;
        NBSRunnableInstrumentation.preRunMethod(this);
        int i9 = C6900a.f20874a[this.f20873b.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        noneEmitter = new BufferEmitter(abstractC7140l, C7134j.f22337d);
                    } else {
                        noneEmitter = new LatestEmitter(abstractC7140l);
                    }
                } else {
                    noneEmitter = new DropEmitter(abstractC7140l);
                }
            } else {
                noneEmitter = new ErrorEmitter(abstractC7140l);
            }
        } else {
            noneEmitter = new NoneEmitter(abstractC7140l);
        }
        abstractC7140l.m23799l(noneEmitter);
        abstractC7140l.setProducer(noneEmitter);
        this.f20872a.call(noneEmitter);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
