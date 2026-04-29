package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.CompositeException;
import p336rx.functions.InterfaceC6885x;
import p336rx.internal.util.C7134j;
import p336rx.internal.util.atomic.C7123e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeCombineLatest<T, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<? extends T>[] f20864a;

    /* renamed from: b */
    public final Iterable<? extends C6842e<? extends T>> f20865b;

    /* renamed from: c */
    public final InterfaceC6885x<? extends R> f20866c;

    /* renamed from: d */
    public final int f20867d;

    /* renamed from: e */
    public final boolean f20868e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LatestCoordinator<T, R> extends AtomicInteger implements InterfaceC6888g, InterfaceC7141m {
        static final Object MISSING = new Object();
        private static final long serialVersionUID = 8567835998786448817L;
        int active;
        final AbstractC7140l<? super R> actual;
        final int bufferSize;
        volatile boolean cancelled;
        final InterfaceC6885x<? extends R> combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final AtomicReference<Throwable> error;
        final Object[] latest;
        final C7123e<Object> queue;
        final AtomicLong requested;
        final C6899a<T, R>[] subscribers;

        public boolean checkTerminated(boolean z9, boolean z10, AbstractC7140l<?> abstractC7140l, Queue<?> queue, boolean z11) {
            if (this.cancelled) {
                cancel(queue);
                return true;
            }
            if (!z9) {
                return false;
            }
            if (z11) {
                if (!z10) {
                    return false;
                }
                Throwable th = this.error.get();
                if (th != null) {
                    abstractC7140l.onError(th);
                } else {
                    abstractC7140l.onCompleted();
                }
                return true;
            }
            Throwable th2 = this.error.get();
            if (th2 != null) {
                cancel(queue);
                abstractC7140l.onError(th2);
                return true;
            }
            if (!z10) {
                return false;
            }
            abstractC7140l.onCompleted();
            return true;
        }

        public void combine(Object obj, int i9) {
            boolean z9;
            C6899a<T, R> c6899a = this.subscribers[i9];
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    int length = objArr.length;
                    Object obj2 = objArr[i9];
                    int i10 = this.active;
                    Object obj3 = MISSING;
                    if (obj2 == obj3) {
                        i10++;
                        this.active = i10;
                    }
                    int i11 = this.complete;
                    if (obj == null) {
                        i11++;
                        this.complete = i11;
                    } else {
                        objArr[i9] = NotificationLite.m23145e(obj);
                    }
                    z9 = i10 == length;
                    if (i11 == length || (obj == null && obj2 == obj3)) {
                        this.done = true;
                    } else if (obj != null && z9) {
                        this.queue.m23707o(c6899a, this.latest.clone());
                    } else if (obj == null && this.error.get() != null && (obj2 == obj3 || !this.delayError)) {
                        this.done = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z9 || obj == null) {
                drain();
            } else {
                c6899a.m23166J(1L);
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            C7123e<Object> c7123e = this.queue;
            AbstractC7140l<? super R> abstractC7140l = this.actual;
            boolean z9 = this.delayError;
            AtomicLong atomicLong = this.requested;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, c7123e.isEmpty(), abstractC7140l, c7123e, z9)) {
                long j9 = atomicLong.get();
                long j10 = 0;
                while (j10 != j9) {
                    boolean z10 = this.done;
                    C6899a c6899a = (C6899a) c7123e.peek();
                    boolean z11 = c6899a == null;
                    if (checkTerminated(z10, z11, abstractC7140l, c7123e, z9)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    c7123e.poll();
                    Object[] objArr = (Object[]) c7123e.poll();
                    if (objArr == null) {
                        this.cancelled = true;
                        cancel(c7123e);
                        abstractC7140l.onError(new IllegalStateException("Broken queue?! Sender received but not the array."));
                        return;
                    }
                    try {
                        abstractC7140l.onNext(this.combiner.call(objArr));
                        c6899a.m23166J(1L);
                        j10++;
                    } catch (Throwable th) {
                        this.cancelled = true;
                        cancel(c7123e);
                        abstractC7140l.onError(th);
                        return;
                    }
                }
                if (j10 != 0 && j9 != Long.MAX_VALUE) {
                    C6946a.m23300i(atomicLong, j10);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.cancelled;
        }

        public void onError(Throwable th) {
            Throwable th2;
            Throwable compositeException;
            AtomicReference<Throwable> atomicReference = this.error;
            do {
                th2 = atomicReference.get();
                if (th2 == null) {
                    compositeException = th;
                } else if (th2 instanceof CompositeException) {
                    ArrayList arrayList = new ArrayList(((CompositeException) th2).getExceptions());
                    arrayList.add(th);
                    compositeException = new CompositeException(arrayList);
                } else {
                    compositeException = new CompositeException(Arrays.asList(th2, th));
                }
            } while (!C0764k.m594a(atomicReference, th2, compositeException));
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j9);
            }
            if (j9 != 0) {
                C6946a.m23293b(this.requested, j9);
                drain();
            }
        }

        public void subscribe(C6842e<? extends T>[] c6842eArr) {
            C6899a<T, R>[] c6899aArr = this.subscribers;
            int length = c6899aArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                c6899aArr[i9] = new C6899a<>(this, i9);
            }
            lazySet(0);
            this.actual.m23799l(this);
            this.actual.setProducer(this);
            for (int i10 = 0; i10 < length && !this.cancelled; i10++) {
                c6842eArr[i10].m22902p5(c6899aArr[i10]);
            }
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            if (getAndIncrement() == 0) {
                cancel(this.queue);
            }
        }

        public LatestCoordinator(AbstractC7140l<? super R> abstractC7140l, InterfaceC6885x<? extends R> interfaceC6885x, int i9, int i10, boolean z9) {
            this.actual = abstractC7140l;
            this.combiner = interfaceC6885x;
            this.bufferSize = i10;
            this.delayError = z9;
            Object[] objArr = new Object[i9];
            this.latest = objArr;
            Arrays.fill(objArr, MISSING);
            this.subscribers = new C6899a[i9];
            this.queue = new C7123e<>(i10);
            this.requested = new AtomicLong();
            this.error = new AtomicReference<>();
        }

        public void cancel(Queue<?> queue) {
            queue.clear();
            for (C6899a<T, R> c6899a : this.subscribers) {
                c6899a.unsubscribe();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeCombineLatest$a */
    public static final class C6899a<T, R> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final LatestCoordinator<T, R> f20869f;

        /* renamed from: g */
        public final int f20870g;

        /* renamed from: h */
        public boolean f20871h;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f20871h) {
                return;
            }
            this.f20871h = true;
            this.f20869f.combine(null, this.f20870g);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f20871h) {
                C5874c.m19755I(th);
                return;
            }
            this.f20869f.onError(th);
            this.f20871h = true;
            this.f20869f.combine(null, this.f20870g);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f20871h) {
                return;
            }
            this.f20869f.combine(NotificationLite.m23150j(t9), this.f20870g);
        }

        public C6899a(LatestCoordinator<T, R> latestCoordinator, int i9) {
            this.f20869f = latestCoordinator;
            this.f20870g = i9;
            m23798E(latestCoordinator.bufferSize);
        }

        /* renamed from: J */
        public void m23166J(long j9) {
            m23798E(j9);
        }
    }

    public OnSubscribeCombineLatest(Iterable<? extends C6842e<? extends T>> iterable, InterfaceC6885x<? extends R> interfaceC6885x) {
        this(null, iterable, interfaceC6885x, C7134j.f22337d, false);
    }

    public OnSubscribeCombineLatest(C6842e<? extends T>[] c6842eArr, Iterable<? extends C6842e<? extends T>> iterable, InterfaceC6885x<? extends R> interfaceC6885x, int i9, boolean z9) {
        this.f20864a = c6842eArr;
        this.f20865b = iterable;
        this.f20866c = interfaceC6885x;
        this.f20867d = i9;
        this.f20868e = z9;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23165f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m23165f(AbstractC7140l<? super R> abstractC7140l) {
        int length;
        int i9;
        NBSRunnableInstrumentation.preRunMethod(this);
        C6842e<? extends T>[] c6842eArr = this.f20864a;
        if (c6842eArr == null) {
            Iterable<? extends C6842e<? extends T>> iterable = this.f20865b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                c6842eArr = (C6842e[]) list.toArray(new C6842e[list.size()]);
                length = c6842eArr.length;
            } else {
                C6842e<? extends T>[] c6842eArr2 = new C6842e[8];
                int i10 = 0;
                for (C6842e<? extends T> c6842e : iterable) {
                    if (i10 == c6842eArr2.length) {
                        C6842e<? extends T>[] c6842eArr3 = new C6842e[(i10 >> 2) + i10];
                        System.arraycopy(c6842eArr2, 0, c6842eArr3, 0, i10);
                        c6842eArr2 = c6842eArr3;
                    }
                    c6842eArr2[i10] = c6842e;
                    i10++;
                }
                c6842eArr = c6842eArr2;
                i9 = i10;
                if (i9 != 0) {
                    abstractC7140l.onCompleted();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    new LatestCoordinator(abstractC7140l, this.f20866c, i9, this.f20867d, this.f20868e).subscribe(c6842eArr);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
        } else {
            length = c6842eArr.length;
        }
        i9 = length;
        if (i9 != 0) {
        }
    }
}
