package p933rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.internal.operators.C39729a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class PublishSubject<T> extends AbstractC39943d<T, T> {

    /* renamed from: b */
    public final PublishSubjectState<T> f145657b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class PublishSubjectProducer<T> extends AtomicLong implements InterfaceC39671g, InterfaceC39924m, InterfaceC39631f<T> {
        private static final long serialVersionUID = 6451806817170721536L;
        final AbstractC39923l<? super T> actual;
        final PublishSubjectState<T> parent;
        long produced;

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
            }
        }

        public PublishSubjectProducer(PublishSubjectState<T> publishSubjectState, AbstractC39923l<? super T> abstractC39923l) {
            this.parent = publishSubjectState;
            this.actual = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (get() != Long.MIN_VALUE) {
                this.actual.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (get() != Long.MIN_VALUE) {
                this.actual.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long j11 = get();
            if (j11 != Long.MIN_VALUE) {
                long j12 = this.produced;
                if (j11 != j12) {
                    this.produced = j12 + 1;
                    this.actual.onNext(t11);
                } else {
                    unsubscribe();
                    this.actual.onError(new MissingBackpressureException("PublishSubject: could not emit value due to lack of requests"));
                }
            }
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            long j12;
            if (C39729a.m161747j(j11)) {
                do {
                    j12 = get();
                    if (j12 == Long.MIN_VALUE) {
                        return;
                    }
                } while (!compareAndSet(j12, C39729a.m161738a(j12, j11)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static final class PublishSubjectState<T> extends AtomicReference<PublishSubjectProducer<T>[]> implements C39625e.a<T>, InterfaceC39631f<T> {
        static final PublishSubjectProducer[] EMPTY = new PublishSubjectProducer[0];
        static final PublishSubjectProducer[] TERMINATED = new PublishSubjectProducer[0];
        private static final long serialVersionUID = -7568940796666027140L;
        Throwable error;

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            call((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void call(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            PublishSubjectProducer<T> publishSubjectProducer = new PublishSubjectProducer<>(this, abstractC39923l);
            abstractC39923l.m162245l(publishSubjectProducer);
            abstractC39923l.setProducer(publishSubjectProducer);
            if (!add(publishSubjectProducer)) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    abstractC39923l.onError(th2);
                } else {
                    abstractC39923l.onCompleted();
                }
            } else if (publishSubjectProducer.isUnsubscribed()) {
                remove(publishSubjectProducer);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            for (PublishSubjectProducer<T> publishSubjectProducer : getAndSet(TERMINATED)) {
                publishSubjectProducer.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.error = th2;
            ArrayList arrayList = null;
            for (PublishSubjectProducer<T> publishSubjectProducer : getAndSet(TERMINATED)) {
                try {
                    publishSubjectProducer.onError(th2);
                } catch (Throwable th3) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(th3);
                }
            }
            C39630a.m161401d(arrayList);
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

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            for (PublishSubjectProducer<T> publishSubjectProducer : get()) {
                publishSubjectProducer.onNext(t11);
            }
        }

        public void remove(PublishSubjectProducer<T> publishSubjectProducer) {
            PublishSubjectProducer<T>[] publishSubjectProducerArr;
            PublishSubjectProducer[] publishSubjectProducerArr2;
            do {
                publishSubjectProducerArr = get();
                if (publishSubjectProducerArr != TERMINATED && publishSubjectProducerArr != EMPTY) {
                    int length = publishSubjectProducerArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            if (publishSubjectProducerArr[i11] == publishSubjectProducer) {
                                break;
                            } else {
                                i11++;
                            }
                        } else {
                            i11 = -1;
                            break;
                        }
                    }
                    if (i11 >= 0) {
                        if (length == 1) {
                            publishSubjectProducerArr2 = EMPTY;
                        } else {
                            PublishSubjectProducer[] publishSubjectProducerArr3 = new PublishSubjectProducer[length - 1];
                            System.arraycopy(publishSubjectProducerArr, 0, publishSubjectProducerArr3, 0, i11);
                            System.arraycopy(publishSubjectProducerArr, i11 + 1, publishSubjectProducerArr3, i11, (length - i11) - 1);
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
    public static <T> PublishSubject<T> m162325w7() {
        return new PublishSubject<>(new PublishSubjectState());
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f145657b.onCompleted();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f145657b.onError(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145657b.onNext(t11);
    }

    @Override // p933rx.subjects.AbstractC39943d
    /* renamed from: u7 */
    public boolean mo161568u7() {
        return this.f145657b.get().length != 0;
    }

    /* renamed from: x7 */
    public Throwable m162326x7() {
        if (this.f145657b.get() == PublishSubjectState.TERMINATED) {
            return this.f145657b.error;
        }
        return null;
    }

    /* renamed from: y7 */
    public boolean m162327y7() {
        return this.f145657b.get() == PublishSubjectState.TERMINATED && this.f145657b.error == null;
    }

    /* renamed from: z7 */
    public boolean m162328z7() {
        return this.f145657b.get() == PublishSubjectState.TERMINATED && this.f145657b.error != null;
    }

    public PublishSubject(PublishSubjectState<T> publishSubjectState) {
        super(publishSubjectState);
        this.f145657b = publishSubjectState;
    }
}
