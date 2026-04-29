package p336rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.internal.operators.C6946a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class PublishSubject<T> extends AbstractC7160d<T, T> {

    /* renamed from: b */
    public final PublishSubjectState<T> f22433b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublishSubjectProducer<T> extends AtomicLong implements InterfaceC6888g, InterfaceC7141m, InterfaceC6848f<T> {
        private static final long serialVersionUID = 6451806817170721536L;
        final AbstractC7140l<? super T> actual;
        final PublishSubjectState<T> parent;
        long produced;

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
            }
        }

        public PublishSubjectProducer(PublishSubjectState<T> publishSubjectState, AbstractC7140l<? super T> abstractC7140l) {
            this.parent = publishSubjectState;
            this.actual = abstractC7140l;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (get() != Long.MIN_VALUE) {
                this.actual.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.actual.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long j9 = get();
            if (j9 != Long.MIN_VALUE) {
                long j10 = this.produced;
                if (j9 != j10) {
                    this.produced = j10 + 1;
                    this.actual.onNext(t9);
                } else {
                    unsubscribe();
                    this.actual.onError(new MissingBackpressureException("PublishSubject: could not emit value due to lack of requests"));
                }
            }
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            long j10;
            if (C6946a.m23301j(j9)) {
                do {
                    j10 = get();
                    if (j10 == Long.MIN_VALUE) {
                        return;
                    }
                } while (!compareAndSet(j10, C6946a.m23292a(j10, j9)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class PublishSubjectState<T> extends AtomicReference<PublishSubjectProducer<T>[]> implements C6842e.a<T>, InterfaceC6848f<T> {
        static final PublishSubjectProducer[] EMPTY = new PublishSubjectProducer[0];
        static final PublishSubjectProducer[] TERMINATED = new PublishSubjectProducer[0];
        private static final long serialVersionUID = -7568940796666027140L;
        Throwable error;

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void call(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            PublishSubjectProducer<T> publishSubjectProducer = new PublishSubjectProducer<>(this, abstractC7140l);
            abstractC7140l.m23799l(publishSubjectProducer);
            abstractC7140l.setProducer(publishSubjectProducer);
            if (!add(publishSubjectProducer)) {
                Throwable th = this.error;
                if (th != null) {
                    abstractC7140l.onError(th);
                } else {
                    abstractC7140l.onCompleted();
                }
            } else if (publishSubjectProducer.isUnsubscribed()) {
                remove(publishSubjectProducer);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            for (PublishSubjectProducer<T> publishSubjectProducer : getAndSet(TERMINATED)) {
                publishSubjectProducer.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.error = th;
            ArrayList arrayList = null;
            for (PublishSubjectProducer<T> publishSubjectProducer : getAndSet(TERMINATED)) {
                try {
                    publishSubjectProducer.onError(th);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(th2);
                }
            }
            C6847a.m22955d(arrayList);
        }

        public PublishSubjectState() {
            lazySet(EMPTY);
        }

        public boolean add(PublishSubjectProducer<T> publishSubjectProducer) {
            PublishSubjectProducer<T>[] publishSubjectProducerArr;
            PublishSubjectProducer[] publishSubjectProducerArr2;
            do {
                publishSubjectProducerArr = get();
                if (publishSubjectProducerArr == TERMINATED) {
                    return false;
                }
                int length = publishSubjectProducerArr.length;
                publishSubjectProducerArr2 = new PublishSubjectProducer[length + 1];
                System.arraycopy(publishSubjectProducerArr, 0, publishSubjectProducerArr2, 0, length);
                publishSubjectProducerArr2[length] = publishSubjectProducer;
            } while (!compareAndSet(publishSubjectProducerArr, publishSubjectProducerArr2));
            return true;
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            for (PublishSubjectProducer<T> publishSubjectProducer : get()) {
                publishSubjectProducer.onNext(t9);
            }
        }

        public void remove(PublishSubjectProducer<T> publishSubjectProducer) {
            PublishSubjectProducer<T>[] publishSubjectProducerArr;
            PublishSubjectProducer[] publishSubjectProducerArr2;
            do {
                publishSubjectProducerArr = get();
                if (publishSubjectProducerArr != TERMINATED && publishSubjectProducerArr != EMPTY) {
                    int length = publishSubjectProducerArr.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length) {
                            if (publishSubjectProducerArr[i9] == publishSubjectProducer) {
                                break;
                            } else {
                                i9++;
                            }
                        } else {
                            i9 = -1;
                            break;
                        }
                    }
                    if (i9 >= 0) {
                        if (length == 1) {
                            publishSubjectProducerArr2 = EMPTY;
                        } else {
                            PublishSubjectProducer[] publishSubjectProducerArr3 = new PublishSubjectProducer[length - 1];
                            System.arraycopy(publishSubjectProducerArr, 0, publishSubjectProducerArr3, 0, i9);
                            System.arraycopy(publishSubjectProducerArr, i9 + 1, publishSubjectProducerArr3, i9, (length - i9) - 1);
                            publishSubjectProducerArr2 = publishSubjectProducerArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(publishSubjectProducerArr, publishSubjectProducerArr2));
        }
    }

    /* renamed from: w7 */
    public static <T> PublishSubject<T> m23879w7() {
        return new PublishSubject<>(new PublishSubjectState());
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f22433b.onCompleted();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f22433b.onError(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22433b.onNext(t9);
    }

    @Override // p336rx.subjects.AbstractC7160d
    /* renamed from: u7 */
    public boolean mo23122u7() {
        return this.f22433b.get().length != 0;
    }

    /* renamed from: x7 */
    public Throwable m23880x7() {
        if (this.f22433b.get() == PublishSubjectState.TERMINATED) {
            return this.f22433b.error;
        }
        return null;
    }

    /* renamed from: y7 */
    public boolean m23881y7() {
        return this.f22433b.get() == PublishSubjectState.TERMINATED && this.f22433b.error == null;
    }

    /* renamed from: z7 */
    public boolean m23882z7() {
        return this.f22433b.get() == PublishSubjectState.TERMINATED && this.f22433b.error != null;
    }

    public PublishSubject(PublishSubjectState<T> publishSubjectState) {
        super(publishSubjectState);
        this.f22433b = publishSubjectState;
    }
}
