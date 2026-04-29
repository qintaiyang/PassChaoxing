package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.CompositeException;
import p933rx.functions.InterfaceC39668x;
import p933rx.internal.util.C39917j;
import p933rx.internal.util.atomic.C39906e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeCombineLatest<T, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<? extends T>[] f144088a;

    /* renamed from: b */
    public final Iterable<? extends C39625e<? extends T>> f144089b;

    /* renamed from: c */
    public final InterfaceC39668x<? extends R> f144090c;

    /* renamed from: d */
    public final int f144091d;

    /* renamed from: e */
    public final boolean f144092e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LatestCoordinator<T, R> extends AtomicInteger implements InterfaceC39671g, InterfaceC39924m {
        static final Object MISSING = new Object();
        private static final long serialVersionUID = 8567835998786448817L;
        int active;
        final AbstractC39923l<? super R> actual;
        final int bufferSize;
        volatile boolean cancelled;
        final InterfaceC39668x<? extends R> combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final AtomicReference<Throwable> error;
        final Object[] latest;
        final C39906e<Object> queue;
        final AtomicLong requested;
        final C39682a<T, R>[] subscribers;

        public boolean checkTerminated(boolean z11, boolean z12, AbstractC39923l<?> abstractC39923l, Queue<?> queue, boolean z13) {
            if (this.cancelled) {
                cancel(queue);
                return true;
            }
            if (!z11) {
                return false;
            }
            if (z13) {
                if (!z12) {
                    return false;
                }
                Throwable th2 = this.error.get();
                if (th2 != null) {
                    abstractC39923l.onError(th2);
                } else {
                    abstractC39923l.onCompleted();
                }
                return true;
            }
            Throwable th3 = this.error.get();
            if (th3 != null) {
                cancel(queue);
                abstractC39923l.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            abstractC39923l.onCompleted();
            return true;
        }

        public void combine(Object obj, int i11) {
            boolean z11;
            C39682a<T, R> c39682a = this.subscribers[i11];
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    int length = objArr.length;
                    Object obj2 = objArr[i11];
                    int i12 = this.active;
                    Object obj3 = MISSING;
                    if (obj2 == obj3) {
                        i12++;
                        this.active = i12;
                    }
                    int i13 = this.complete;
                    if (obj == null) {
                        i13++;
                        this.complete = i13;
                    } else {
                        objArr[i11] = NotificationLite.m161591e(obj);
                    }
                    z11 = i12 == length;
                    if (i13 == length || (obj == null && obj2 == obj3)) {
                        this.done = true;
                    } else if (obj != null && z11) {
                        this.queue.m162153o(c39682a, this.latest.clone());
                    } else if (obj == null && this.error.get() != null && (obj2 == obj3 || !this.delayError)) {
                        this.done = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z11 || obj == null) {
                drain();
            } else {
                c39682a.m161612J(1L);
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            C39906e<Object> c39906e = this.queue;
            AbstractC39923l<? super R> abstractC39923l = this.actual;
            boolean z11 = this.delayError;
            AtomicLong atomicLong = this.requested;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, c39906e.isEmpty(), abstractC39923l, c39906e, z11)) {
                long j11 = atomicLong.get();
                long j12 = 0;
                while (j12 != j11) {
                    boolean z12 = this.done;
                    C39682a c39682a = (C39682a) c39906e.peek();
                    boolean z13 = c39682a == null;
                    if (checkTerminated(z12, z13, abstractC39923l, c39906e, z11)) {
                        return;
                    }
                    if (z13) {
                        break;
                    }
                    c39906e.poll();
                    Object[] objArr = (Object[]) c39906e.poll();
                    if (objArr == null) {
                        this.cancelled = true;
                        cancel(c39906e);
                        abstractC39923l.onError(new IllegalStateException("Broken queue?! Sender received but not the array."));
                        return;
                    }
                    try {
                        abstractC39923l.onNext(this.combiner.call(objArr));
                        c39682a.m161612J(1L);
                        j12++;
                    } catch (Throwable th2) {
                        this.cancelled = true;
                        cancel(c39906e);
                        abstractC39923l.onError(th2);
                        return;
                    }
                }
                if (j12 != 0 && j11 != Long.MAX_VALUE) {
                    C39729a.m161746i(atomicLong, j12);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.cancelled;
        }

        public void onError(Throwable th2) {
            Throwable th3;
            Throwable compositeException;
            AtomicReference<Throwable> atomicReference = this.error;
            do {
                th3 = atomicReference.get();
                if (th3 == null) {
                    compositeException = th2;
                } else if (th3 instanceof CompositeException) {
                    ArrayList arrayList = new ArrayList(((CompositeException) th3).getExceptions());
                    arrayList.add(th2);
                    compositeException = new CompositeException(arrayList);
                } else {
                    compositeException = new CompositeException(Arrays.asList(th3, th2));
                }
            } while (!C0959k.m1530a(atomicReference, th3, compositeException));
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j11);
            }
            if (j11 != 0) {
                C39729a.m161739b(this.requested, j11);
                drain();
            }
        }

        public void subscribe(C39625e<? extends T>[] c39625eArr) {
            C39682a<T, R>[] c39682aArr = this.subscribers;
            int length = c39682aArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                c39682aArr[i11] = new C39682a<>(this, i11);
            }
            lazySet(0);
            this.actual.m162245l(this);
            this.actual.setProducer(this);
            for (int i12 = 0; i12 < length && !this.cancelled; i12++) {
                c39625eArr[i12].m161348p5(c39682aArr[i12]);
            }
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            if (getAndIncrement() == 0) {
                cancel(this.queue);
            }
        }

        public LatestCoordinator(AbstractC39923l<? super R> abstractC39923l, InterfaceC39668x<? extends R> interfaceC39668x, int i11, int i12, boolean z11) {
            this.actual = abstractC39923l;
            this.combiner = interfaceC39668x;
            this.bufferSize = i12;
            this.delayError = z11;
            Object[] objArr = new Object[i11];
            this.latest = objArr;
            Arrays.fill(objArr, MISSING);
            this.subscribers = new C39682a[i11];
            this.queue = new C39906e<>(i12);
            this.requested = new AtomicLong();
            this.error = new AtomicReference<>();
        }

        public void cancel(Queue<?> queue) {
            queue.clear();
            for (C39682a<T, R> c39682a : this.subscribers) {
                c39682a.unsubscribe();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeCombineLatest$a */
    public static final class C39682a<T, R> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final LatestCoordinator<T, R> f144093f;

        /* renamed from: g */
        public final int f144094g;

        /* renamed from: h */
        public boolean f144095h;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144095h) {
                return;
            }
            this.f144095h = true;
            this.f144093f.combine(null, this.f144094g);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144095h) {
                C33015c.m134136I(th2);
                return;
            }
            this.f144093f.onError(th2);
            this.f144095h = true;
            this.f144093f.combine(null, this.f144094g);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144095h) {
                return;
            }
            this.f144093f.combine(NotificationLite.m161596j(t11), this.f144094g);
        }

        public C39682a(LatestCoordinator<T, R> latestCoordinator, int i11) {
            this.f144093f = latestCoordinator;
            this.f144094g = i11;
            m162244E(latestCoordinator.bufferSize);
        }

        /* renamed from: J */
        public void m161612J(long j11) {
            m162244E(j11);
        }
    }

    public OnSubscribeCombineLatest(Iterable<? extends C39625e<? extends T>> iterable, InterfaceC39668x<? extends R> interfaceC39668x) {
        this(null, iterable, interfaceC39668x, C39917j.f145561d, false);
    }

    public OnSubscribeCombineLatest(C39625e<? extends T>[] c39625eArr, Iterable<? extends C39625e<? extends T>> iterable, InterfaceC39668x<? extends R> interfaceC39668x, int i11, boolean z11) {
        this.f144088a = c39625eArr;
        this.f144089b = iterable;
        this.f144090c = interfaceC39668x;
        this.f144091d = i11;
        this.f144092e = z11;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161611f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m161611f(AbstractC39923l<? super R> abstractC39923l) {
        int length;
        int i11;
        NBSRunnableInstrumentation.preRunMethod(this);
        C39625e<? extends T>[] c39625eArr = this.f144088a;
        if (c39625eArr == null) {
            Iterable<? extends C39625e<? extends T>> iterable = this.f144089b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                c39625eArr = (C39625e[]) list.toArray(new C39625e[list.size()]);
                length = c39625eArr.length;
            } else {
                C39625e<? extends T>[] c39625eArr2 = new C39625e[8];
                int i12 = 0;
                for (C39625e<? extends T> c39625e : iterable) {
                    if (i12 == c39625eArr2.length) {
                        C39625e<? extends T>[] c39625eArr3 = new C39625e[(i12 >> 2) + i12];
                        System.arraycopy(c39625eArr2, 0, c39625eArr3, 0, i12);
                        c39625eArr2 = c39625eArr3;
                    }
                    c39625eArr2[i12] = c39625e;
                    i12++;
                }
                c39625eArr = c39625eArr2;
                i11 = i12;
                if (i11 != 0) {
                    abstractC39923l.onCompleted();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    new LatestCoordinator(abstractC39923l, this.f144090c, i11, this.f144091d, this.f144092e).subscribe(c39625eArr);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
        } else {
            length = c39625eArr.length;
        }
        i11 = length;
        if (i11 != 0) {
        }
    }
}
