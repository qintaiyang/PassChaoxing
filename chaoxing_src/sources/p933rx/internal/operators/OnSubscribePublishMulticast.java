package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32508z;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.internal.util.atomic.C39905d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribePublishMulticast<T> extends AtomicInteger implements C39625e.a<T>, InterfaceC39631f<T>, InterfaceC39924m {
    static final PublishProducer<?>[] EMPTY = new PublishProducer[0];
    static final PublishProducer<?>[] TERMINATED = new PublishProducer[0];
    private static final long serialVersionUID = -3741892510772238743L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final C39694a<T> parent;
    final int prefetch;
    volatile InterfaceC39671g producer;
    final Queue<T> queue;
    volatile PublishProducer<T>[] subscribers;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublishProducer<T> extends AtomicLong implements InterfaceC39671g, InterfaceC39924m {
        private static final long serialVersionUID = 960704844171597367L;
        final AbstractC39923l<? super T> actual;
        final AtomicBoolean once = new AtomicBoolean();
        final OnSubscribePublishMulticast<T> parent;

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.once.get();
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
            if (j11 != 0) {
                C39729a.m161739b(this, j11);
                this.parent.drain();
            }
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.remove(this);
            }
        }

        public PublishProducer(AbstractC39923l<? super T> abstractC39923l, OnSubscribePublishMulticast<T> onSubscribePublishMulticast) {
            this.actual = abstractC39923l;
            this.parent = onSubscribePublishMulticast;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribePublishMulticast$a */
    public static final class C39694a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final OnSubscribePublishMulticast<T> f144167f;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144167f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144167f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144167f.onNext(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144167f.setProducer(interfaceC39671g);
        }

        public C39694a(OnSubscribePublishMulticast<T> onSubscribePublishMulticast) {
            this.f144167f = onSubscribePublishMulticast;
        }
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public boolean checkTerminated(boolean z11, boolean z12) {
        int i11 = 0;
        if (z11) {
            if (!this.delayError) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.queue.clear();
                    PublishProducer<T>[] publishProducerArrTerminate = terminate();
                    int length = publishProducerArrTerminate.length;
                    while (i11 < length) {
                        publishProducerArrTerminate[i11].actual.onError(th2);
                        i11++;
                    }
                    return true;
                }
                if (z12) {
                    PublishProducer<T>[] publishProducerArrTerminate2 = terminate();
                    int length2 = publishProducerArrTerminate2.length;
                    while (i11 < length2) {
                        publishProducerArrTerminate2[i11].actual.onCompleted();
                        i11++;
                    }
                    return true;
                }
            } else if (z12) {
                PublishProducer<T>[] publishProducerArrTerminate3 = terminate();
                Throwable th3 = this.error;
                if (th3 != null) {
                    int length3 = publishProducerArrTerminate3.length;
                    while (i11 < length3) {
                        publishProducerArrTerminate3[i11].actual.onError(th3);
                        i11++;
                    }
                } else {
                    int length4 = publishProducerArrTerminate3.length;
                    while (i11 < length4) {
                        publishProducerArrTerminate3[i11].actual.onCompleted();
                        i11++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p933rx.InterfaceC39631f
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
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void call(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        PublishProducer<T> publishProducer = new PublishProducer<>(abstractC39923l, this);
        abstractC39923l.m162245l(publishProducer);
        abstractC39923l.setProducer(publishProducer);
        if (!add(publishProducer)) {
            Throwable th2 = this.error;
            if (th2 != null) {
                abstractC39923l.onError(th2);
            } else {
                abstractC39923l.onCompleted();
            }
        } else if (publishProducer.isUnsubscribed()) {
            remove(publishProducer);
        } else {
            drain();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.parent.isUnsubscribed();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.error = th2;
        this.done = true;
        drain();
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        if (!this.queue.offer(t11)) {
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
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            i11 = -1;
                            break;
                        } else if (publishProducerArr5[i11] != publishProducer) {
                            i11++;
                        }
                    }
                    if (i11 < 0) {
                        return;
                    }
                    if (length == 1) {
                        publishProducerArr2 = EMPTY;
                    } else {
                        PublishProducer[] publishProducerArr6 = new PublishProducer[length - 1];
                        System.arraycopy(publishProducerArr5, 0, publishProducerArr6, 0, i11);
                        System.arraycopy(publishProducerArr5, i11 + 1, publishProducerArr6, i11, (length - i11) - 1);
                        publishProducerArr2 = publishProducerArr6;
                    }
                    this.subscribers = publishProducerArr2;
                }
            } finally {
            }
        }
    }

    public void setProducer(InterfaceC39671g interfaceC39671g) {
        this.producer = interfaceC39671g;
        interfaceC39671g.request(this.prefetch);
    }

    public AbstractC39923l<T> subscriber() {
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
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return publishProducerArr;
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        this.parent.unsubscribe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnSubscribePublishMulticast(int i11, boolean z11) {
        if (i11 > 0) {
            this.prefetch = i11;
            this.delayError = z11;
            if (C32496n0.m132333f()) {
                this.queue = new C32508z(i11);
            } else {
                this.queue = new C39905d(i11);
            }
            this.subscribers = (PublishProducer<T>[]) EMPTY;
            this.parent = new C39694a<>(this);
            return;
        }
        throw new IllegalArgumentException("prefetch > 0 required but it was " + i11);
    }

    public void drain() {
        boolean z11;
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
                    long j11 = 0;
                    while (j11 != jMin) {
                        boolean z12 = this.done;
                        T tPoll = queue.poll();
                        if (tPoll == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!checkTerminated(z12, z11)) {
                            if (z11) {
                                break;
                            }
                            for (PublishProducer<T> publishProducer2 : publishProducerArr) {
                                publishProducer2.actual.onNext(tPoll);
                            }
                            j11++;
                        } else {
                            return;
                        }
                    }
                    if (j11 != jMin || !checkTerminated(this.done, queue.isEmpty())) {
                        if (j11 != 0) {
                            InterfaceC39671g interfaceC39671g = this.producer;
                            if (interfaceC39671g != null) {
                                interfaceC39671g.request(j11);
                            }
                            for (PublishProducer<T> publishProducer3 : publishProducerArr) {
                                C39729a.m161746i(publishProducer3, j11);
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
