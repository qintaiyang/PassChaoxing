package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32484h0;
import d90.C32496n0;
import f90.C33015c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.Emitter;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39657m;
import p933rx.internal.subscriptions.CancellableSubscription;
import p933rx.internal.util.C39917j;
import p933rx.internal.util.atomic.C39908g;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeCreate<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final InterfaceC39646b<Emitter<T>> f144096a;

    /* renamed from: b */
    public final Emitter.BackpressureMode f144097b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BaseEmitter<T> extends AtomicLong implements Emitter<T>, InterfaceC39671g, InterfaceC39924m {
        private static final long serialVersionUID = 7326289992464377023L;
        final AbstractC39923l<? super T> actual;
        final C39949d serial = new C39949d();

        @Override // p933rx.InterfaceC39924m
        public final boolean isUnsubscribed() {
            return this.serial.isUnsubscribed();
        }

        @Override // p933rx.InterfaceC39631f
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

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            try {
                this.actual.onError(th2);
            } finally {
                this.serial.unsubscribe();
            }
        }

        @Override // p933rx.Emitter
        public final void setCancellation(InterfaceC39657m interfaceC39657m) {
            setSubscription(new CancellableSubscription(interfaceC39657m));
        }

        @Override // p933rx.Emitter
        public final void setSubscription(InterfaceC39924m interfaceC39924m) {
            this.serial.m162409b(interfaceC39924m);
        }

        @Override // p933rx.InterfaceC39924m
        public final void unsubscribe() {
            this.serial.unsubscribe();
            onUnsubscribed();
        }

        public BaseEmitter(AbstractC39923l<? super T> abstractC39923l) {
            this.actual = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39671g
        public final void request(long j11) {
            if (C39729a.m161747j(j11)) {
                C39729a.m161739b(this, j11);
                onRequested();
            }
        }

        @Override // p933rx.Emitter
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

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p933rx.InterfaceC39631f
        public void onCompleted() {
            this.done = true;
            drain();
        }

        public void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            AbstractC39923l<? super T> abstractC39923l = this.actual;
            Queue<Object> queue = this.queue;
            int iAddAndGet = 1;
            do {
                long j11 = get();
                long j12 = 0;
                while (j12 != j11) {
                    if (abstractC39923l.isUnsubscribed()) {
                        queue.clear();
                        return;
                    }
                    boolean z11 = this.done;
                    Object objPoll = queue.poll();
                    boolean z12 = objPoll == null;
                    if (z11 && z12) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            super.onError(th2);
                            return;
                        } else {
                            super.onCompleted();
                            return;
                        }
                    }
                    if (z12) {
                        break;
                    }
                    abstractC39923l.onNext((Object) NotificationLite.m161591e(objPoll));
                    j12++;
                }
                if (j12 == j11) {
                    if (abstractC39923l.isUnsubscribed()) {
                        queue.clear();
                        return;
                    }
                    boolean z13 = this.done;
                    boolean zIsEmpty = queue.isEmpty();
                    if (z13 && zIsEmpty) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            super.onError(th3);
                            return;
                        } else {
                            super.onCompleted();
                            return;
                        }
                    }
                }
                if (j12 != 0) {
                    C39729a.m161746i(this, j12);
                }
                iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.queue.offer(NotificationLite.m161596j(t11));
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public BufferEmitter(AbstractC39923l<? super T> abstractC39923l, int i11) {
            Queue<Object> c39908g;
            super(abstractC39923l);
            if (C32496n0.m132333f()) {
                c39908g = new C32484h0<>(i11);
            } else {
                c39908g = new C39908g<>(i11);
            }
            this.queue = c39908g;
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

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.done) {
                return;
            }
            this.done = true;
            super.onCompleted();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.done) {
                C33015c.m134136I(th2);
            } else {
                this.done = true;
                super.onError(th2);
            }
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter, p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            super.onNext(t11);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter
        public void onOverflow() {
            onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }

        public ErrorEmitter(AbstractC39923l<? super T> abstractC39923l) {
            super(abstractC39923l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LatestEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 4023437720691792495L;
        volatile boolean done;
        Throwable error;
        final AtomicReference<Object> queue;
        final AtomicInteger wip;

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p933rx.InterfaceC39631f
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
        
            p933rx.internal.operators.C39729a.m161746i(r17, r9);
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
            AbstractC39923l<? super T> abstractC39923l = this.actual;
            AtomicReference<Object> atomicReference = this.queue;
            int iAddAndGet = 1;
            do {
                long j11 = get();
                long j12 = 0;
                while (true) {
                    boolean z11 = false;
                    if (j12 == j11) {
                        break;
                    }
                    if (abstractC39923l.isUnsubscribed()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z12 = this.done;
                    Object andSet = atomicReference.getAndSet(null);
                    boolean z13 = andSet == null;
                    if (z12 && z13) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            super.onError(th2);
                            return;
                        } else {
                            super.onCompleted();
                            return;
                        }
                    }
                    if (z13) {
                        break;
                    }
                    abstractC39923l.onNext((Object) NotificationLite.m161591e(andSet));
                    j12++;
                }
            } while (iAddAndGet != 0);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.queue.set(NotificationLite.m161596j(t11));
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }

        public LatestEmitter(AbstractC39923l<? super T> abstractC39923l) {
            super(abstractC39923l);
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

        public void onNext(T t11) {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            if (get() == 0) {
                onOverflow();
            } else {
                this.actual.onNext(t11);
                C39729a.m161746i(this, 1L);
            }
        }

        public NoOverflowBaseEmitter(AbstractC39923l<? super T> abstractC39923l) {
            super(abstractC39923l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class NoneEmitter<T> extends BaseEmitter<T> {
        private static final long serialVersionUID = 3776720187248809713L;

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long j11;
            if (this.actual.isUnsubscribed()) {
                return;
            }
            this.actual.onNext(t11);
            do {
                j11 = get();
                if (j11 == 0) {
                    return;
                }
            } while (!compareAndSet(j11, j11 - 1));
        }

        public NoneEmitter(AbstractC39923l<? super T> abstractC39923l) {
            super(abstractC39923l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DropEmitter<T> extends NoOverflowBaseEmitter<T> {
        private static final long serialVersionUID = 8360058422307496563L;

        public DropEmitter(AbstractC39923l<? super T> abstractC39923l) {
            super(abstractC39923l);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter
        public void onOverflow() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeCreate$a */
    public static /* synthetic */ class C39683a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f144098a;

        static {
            int[] iArr = new int[Emitter.BackpressureMode.values().length];
            f144098a = iArr;
            try {
                iArr[Emitter.BackpressureMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f144098a[Emitter.BackpressureMode.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f144098a[Emitter.BackpressureMode.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f144098a[Emitter.BackpressureMode.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public OnSubscribeCreate(InterfaceC39646b<Emitter<T>> interfaceC39646b, Emitter.BackpressureMode backpressureMode) {
        this.f144096a = interfaceC39646b;
        this.f144097b = backpressureMode;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161613f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161613f(AbstractC39923l<? super T> abstractC39923l) {
        BaseEmitter noneEmitter;
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = C39683a.f144098a[this.f144097b.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        noneEmitter = new BufferEmitter(abstractC39923l, C39917j.f145561d);
                    } else {
                        noneEmitter = new LatestEmitter(abstractC39923l);
                    }
                } else {
                    noneEmitter = new DropEmitter(abstractC39923l);
                }
            } else {
                noneEmitter = new ErrorEmitter(abstractC39923l);
            }
        } else {
            noneEmitter = new NoneEmitter(abstractC39923l);
        }
        abstractC39923l.m162245l(noneEmitter);
        abstractC39923l.setProducer(noneEmitter);
        this.f144096a.call(noneEmitter);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
