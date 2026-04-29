package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5773z;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.internal.util.atomic.C7122d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribePublishMulticast<T> extends AtomicInteger implements C6842e.a<T>, InterfaceC6848f<T>, InterfaceC7141m {
    static final PublishProducer<?>[] EMPTY = new PublishProducer[0];
    static final PublishProducer<?>[] TERMINATED = new PublishProducer[0];
    private static final long serialVersionUID = -3741892510772238743L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final C6911a<T> parent;
    final int prefetch;
    volatile InterfaceC6888g producer;
    final Queue<T> queue;
    volatile PublishProducer<T>[] subscribers;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublishProducer<T> extends AtomicLong implements InterfaceC6888g, InterfaceC7141m {
        private static final long serialVersionUID = 960704844171597367L;
        final AbstractC7140l<? super T> actual;
        final AtomicBoolean once = new AtomicBoolean();
        final OnSubscribePublishMulticast<T> parent;

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.once.get();
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
            if (j9 != 0) {
                C6946a.m23293b(this, j9);
                this.parent.drain();
            }
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.remove(this);
            }
        }

        public PublishProducer(AbstractC7140l<? super T> abstractC7140l, OnSubscribePublishMulticast<T> onSubscribePublishMulticast) {
            this.actual = abstractC7140l;
            this.parent = onSubscribePublishMulticast;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribePublishMulticast$a */
    public static final class C6911a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final OnSubscribePublishMulticast<T> f20943f;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f20943f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f20943f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f20943f.onNext(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f20943f.setProducer(interfaceC6888g);
        }

        public C6911a(OnSubscribePublishMulticast<T> onSubscribePublishMulticast) {
            this.f20943f = onSubscribePublishMulticast;
        }
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public boolean checkTerminated(boolean z9, boolean z10) {
        int i9 = 0;
        if (z9) {
            if (!this.delayError) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.clear();
                    PublishProducer<T>[] publishProducerArrTerminate = terminate();
                    int length = publishProducerArrTerminate.length;
                    while (i9 < length) {
                        publishProducerArrTerminate[i9].actual.onError(th);
                        i9++;
                    }
                    return true;
                }
                if (z10) {
                    PublishProducer<T>[] publishProducerArrTerminate2 = terminate();
                    int length2 = publishProducerArrTerminate2.length;
                    while (i9 < length2) {
                        publishProducerArrTerminate2[i9].actual.onCompleted();
                        i9++;
                    }
                    return true;
                }
            } else if (z10) {
                PublishProducer<T>[] publishProducerArrTerminate3 = terminate();
                Throwable th2 = this.error;
                if (th2 != null) {
                    int length3 = publishProducerArrTerminate3.length;
                    while (i9 < length3) {
                        publishProducerArrTerminate3[i9].actual.onError(th2);
                        i9++;
                    }
                } else {
                    int length4 = publishProducerArrTerminate3.length;
                    while (i9 < length4) {
                        publishProducerArrTerminate3[i9].actual.onCompleted();
                        i9++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.done = true;
        drain();
    }

    public boolean add(PublishProducer<T> publishProducer) {
        PublishProducer<T>[] publishProducerArr = this.subscribers;
        PublishProducer<?>[] publishProducerArr2 = TERMINATED;
        if (publishProducerArr == publishProducerArr2) {
            return false;
        }
        synchronized (this) {
            try {
                PublishProducer<T>[] publishProducerArr3 = this.subscribers;
                if (publishProducerArr3 == publishProducerArr2) {
                    return false;
                }
                int length = publishProducerArr3.length;
                PublishProducer<T>[] publishProducerArr4 = new PublishProducer[length + 1];
                System.arraycopy(publishProducerArr3, 0, publishProducerArr4, 0, length);
                publishProducerArr4[length] = publishProducer;
                this.subscribers = publishProducerArr4;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void call(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        PublishProducer<T> publishProducer = new PublishProducer<>(abstractC7140l, this);
        abstractC7140l.m23799l(publishProducer);
        abstractC7140l.setProducer(publishProducer);
        if (!add(publishProducer)) {
            Throwable th = this.error;
            if (th != null) {
                abstractC7140l.onError(th);
            } else {
                abstractC7140l.onCompleted();
            }
        } else if (publishProducer.isUnsubscribed()) {
            remove(publishProducer);
        } else {
            drain();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.parent.isUnsubscribed();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        if (!this.queue.offer(t9)) {
            this.parent.unsubscribe();
            this.error = new MissingBackpressureException("Queue full?!");
            this.done = true;
        }
        drain();
    }

    public void remove(PublishProducer<T> publishProducer) {
        PublishProducer<?>[] publishProducerArr;
        PublishProducer[] publishProducerArr2;
        PublishProducer<T>[] publishProducerArr3 = this.subscribers;
        PublishProducer<?>[] publishProducerArr4 = TERMINATED;
        if (publishProducerArr3 == publishProducerArr4 || publishProducerArr3 == (publishProducerArr = EMPTY)) {
            return;
        }
        synchronized (this) {
            try {
                PublishProducer<T>[] publishProducerArr5 = this.subscribers;
                if (publishProducerArr5 != publishProducerArr4 && publishProducerArr5 != publishProducerArr) {
                    int length = publishProducerArr5.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            i9 = -1;
                            break;
                        } else if (publishProducerArr5[i9] != publishProducer) {
                            i9++;
                        }
                    }
                    if (i9 < 0) {
                        return;
                    }
                    if (length == 1) {
                        publishProducerArr2 = EMPTY;
                    } else {
                        PublishProducer[] publishProducerArr6 = new PublishProducer[length - 1];
                        System.arraycopy(publishProducerArr5, 0, publishProducerArr6, 0, i9);
                        System.arraycopy(publishProducerArr5, i9 + 1, publishProducerArr6, i9, (length - i9) - 1);
                        publishProducerArr2 = publishProducerArr6;
                    }
                    this.subscribers = publishProducerArr2;
                }
            } finally {
            }
        }
    }

    public void setProducer(InterfaceC6888g interfaceC6888g) {
        this.producer = interfaceC6888g;
        interfaceC6888g.request(this.prefetch);
    }

    public AbstractC7140l<T> subscriber() {
        return this.parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublishProducer<T>[] terminate() {
        PublishProducer<T>[] publishProducerArr;
        PublishProducer<T>[] publishProducerArr2 = this.subscribers;
        PublishProducer<T>[] publishProducerArr3 = (PublishProducer<T>[]) TERMINATED;
        if (publishProducerArr2 == publishProducerArr3) {
            return publishProducerArr2;
        }
        synchronized (this) {
            try {
                publishProducerArr = this.subscribers;
                if (publishProducerArr != publishProducerArr3) {
                    this.subscribers = publishProducerArr3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return publishProducerArr;
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        this.parent.unsubscribe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnSubscribePublishMulticast(int i9, boolean z9) {
        if (i9 > 0) {
            this.prefetch = i9;
            this.delayError = z9;
            if (C5761n0.m19315f()) {
                this.queue = new C5773z(i9);
            } else {
                this.queue = new C7122d(i9);
            }
            this.subscribers = (PublishProducer<T>[]) EMPTY;
            this.parent = new C6911a<>(this);
            return;
        }
        throw new IllegalArgumentException("prefetch > 0 required but it was " + i9);
    }

    public void drain() {
        boolean z9;
        if (getAndIncrement() == 0) {
            Queue<T> queue = this.queue;
            int iAddAndGet = 0;
            do {
                PublishProducer<T>[] publishProducerArr = this.subscribers;
                int length = publishProducerArr.length;
                long jMin = Long.MAX_VALUE;
                for (PublishProducer<T> publishProducer : publishProducerArr) {
                    jMin = Math.min(jMin, publishProducer.get());
                }
                if (length != 0) {
                    long j9 = 0;
                    while (j9 != jMin) {
                        boolean z10 = this.done;
                        T tPoll = queue.poll();
                        if (tPoll == null) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!checkTerminated(z10, z9)) {
                            if (z9) {
                                break;
                            }
                            for (PublishProducer<T> publishProducer2 : publishProducerArr) {
                                publishProducer2.actual.onNext(tPoll);
                            }
                            j9++;
                        } else {
                            return;
                        }
                    }
                    if (j9 != jMin || !checkTerminated(this.done, queue.isEmpty())) {
                        if (j9 != 0) {
                            InterfaceC6888g interfaceC6888g = this.producer;
                            if (interfaceC6888g != null) {
                                interfaceC6888g.request(j9);
                            }
                            for (PublishProducer<T> publishProducer3 : publishProducerArr) {
                                C6946a.m23300i(publishProducer3, j9);
                            }
                        }
                    } else {
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }
}
