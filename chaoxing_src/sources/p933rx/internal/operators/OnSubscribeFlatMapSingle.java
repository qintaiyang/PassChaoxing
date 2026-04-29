package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32497o;
import f90.C33015c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39922k;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.C39673i;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.util.ExceptionsUtils;
import p933rx.internal.util.atomic.C39904c;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeFlatMapSingle<T, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<T> f144115a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends C39673i<? extends R>> f144116b;

    /* renamed from: c */
    public final boolean f144117c;

    /* renamed from: d */
    public final int f144118d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapSingleSubscriber<T, R> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super R> f144119f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends C39673i<? extends R>> f144120g;

        /* renamed from: h */
        public final boolean f144121h;

        /* renamed from: i */
        public final int f144122i;

        /* renamed from: n */
        public final Queue<Object> f144127n;

        /* renamed from: p */
        public volatile boolean f144129p;

        /* renamed from: q */
        public volatile boolean f144130q;

        /* renamed from: j */
        public final AtomicInteger f144123j = new AtomicInteger();

        /* renamed from: m */
        public final AtomicReference<Throwable> f144126m = new AtomicReference<>();

        /* renamed from: o */
        public final FlatMapSingleSubscriber<T, R>.Requested f144128o = new Requested();

        /* renamed from: l */
        public final C39947b f144125l = new C39947b();

        /* renamed from: k */
        public final AtomicInteger f144124k = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class Requested extends AtomicLong implements InterfaceC39671g, InterfaceC39924m {
            private static final long serialVersionUID = -887187595446742742L;

            public Requested() {
            }

            @Override // p933rx.InterfaceC39924m
            public boolean isUnsubscribed() {
                return FlatMapSingleSubscriber.this.f144130q;
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (j11 > 0) {
                    C39729a.m161739b(this, j11);
                    FlatMapSingleSubscriber.this.m161622J();
                }
            }

            @Override // p933rx.InterfaceC39924m
            public void unsubscribe() {
                FlatMapSingleSubscriber.this.f144130q = true;
                FlatMapSingleSubscriber.this.unsubscribe();
                if (FlatMapSingleSubscriber.this.f144123j.getAndIncrement() == 0) {
                    FlatMapSingleSubscriber.this.f144127n.clear();
                }
            }

            public void produced(long j11) {
                C39729a.m161746i(this, j11);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeFlatMapSingle$FlatMapSingleSubscriber$a */
        public final class C39686a extends AbstractC39922k<R> {
            public C39686a() {
            }

            @Override // p933rx.AbstractC39922k
            /* renamed from: g */
            public void mo135905g(R r11) {
                FlatMapSingleSubscriber.this.m161624Q(this, r11);
            }

            @Override // p933rx.AbstractC39922k
            public void onError(Throwable th2) {
                FlatMapSingleSubscriber.this.m161623K(this, th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144129p = true;
            m161622J();
        }

        /* renamed from: J */
        public void m161622J() {
            if (this.f144123j.getAndIncrement() != 0) {
                return;
            }
            AbstractC39923l<? super R> abstractC39923l = this.f144119f;
            Queue<Object> queue = this.f144127n;
            boolean z11 = this.f144121h;
            AtomicInteger atomicInteger = this.f144124k;
            int iAddAndGet = 1;
            do {
                long j11 = this.f144128o.get();
                long j12 = 0;
                while (j12 != j11) {
                    if (this.f144130q) {
                        queue.clear();
                        return;
                    }
                    boolean z12 = this.f144129p;
                    if (!z11 && z12 && this.f144126m.get() != null) {
                        queue.clear();
                        abstractC39923l.onError(ExceptionsUtils.terminate(this.f144126m));
                        return;
                    }
                    Object objPoll = queue.poll();
                    boolean z13 = objPoll == null;
                    if (z12 && atomicInteger.get() == 0 && z13) {
                        if (this.f144126m.get() != null) {
                            abstractC39923l.onError(ExceptionsUtils.terminate(this.f144126m));
                            return;
                        } else {
                            abstractC39923l.onCompleted();
                            return;
                        }
                    }
                    if (z13) {
                        break;
                    }
                    abstractC39923l.onNext((Object) NotificationLite.m161591e(objPoll));
                    j12++;
                }
                if (j12 == j11) {
                    if (this.f144130q) {
                        queue.clear();
                        return;
                    }
                    if (this.f144129p) {
                        if (z11) {
                            if (atomicInteger.get() == 0 && queue.isEmpty()) {
                                if (this.f144126m.get() != null) {
                                    abstractC39923l.onError(ExceptionsUtils.terminate(this.f144126m));
                                    return;
                                } else {
                                    abstractC39923l.onCompleted();
                                    return;
                                }
                            }
                        } else if (this.f144126m.get() != null) {
                            queue.clear();
                            abstractC39923l.onError(ExceptionsUtils.terminate(this.f144126m));
                            return;
                        } else if (atomicInteger.get() == 0 && queue.isEmpty()) {
                            abstractC39923l.onCompleted();
                            return;
                        }
                    }
                }
                if (j12 != 0) {
                    this.f144128o.produced(j12);
                    if (!this.f144129p && this.f144122i != Integer.MAX_VALUE) {
                        m162244E(j12);
                    }
                }
                iAddAndGet = this.f144123j.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        /* renamed from: K */
        public void m161623K(FlatMapSingleSubscriber<T, R>.C39686a c39686a, Throwable th2) {
            if (this.f144121h) {
                ExceptionsUtils.addThrowable(this.f144126m, th2);
                this.f144125l.m162405e(c39686a);
                if (!this.f144129p && this.f144122i != Integer.MAX_VALUE) {
                    m162244E(1L);
                }
            } else {
                this.f144125l.unsubscribe();
                unsubscribe();
                if (!C0959k.m1530a(this.f144126m, null, th2)) {
                    C33015c.m134136I(th2);
                    return;
                }
                this.f144129p = true;
            }
            this.f144124k.decrementAndGet();
            m161622J();
        }

        /* renamed from: Q */
        public void m161624Q(FlatMapSingleSubscriber<T, R>.C39686a c39686a, R r11) {
            this.f144127n.offer(NotificationLite.m161596j(r11));
            this.f144125l.m162405e(c39686a);
            this.f144124k.decrementAndGet();
            m161622J();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144121h) {
                ExceptionsUtils.addThrowable(this.f144126m, th2);
            } else {
                this.f144125l.unsubscribe();
                if (!C0959k.m1530a(this.f144126m, null, th2)) {
                    C33015c.m134136I(th2);
                    return;
                }
            }
            this.f144129p = true;
            m161622J();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                C39673i<? extends R> c39673iCall = this.f144120g.call(t11);
                if (c39673iCall == null) {
                    throw new NullPointerException("The mapper returned a null Single");
                }
                C39686a c39686a = new C39686a();
                this.f144125l.m162401a(c39686a);
                this.f144124k.incrementAndGet();
                c39673iCall.m161531j0(c39686a);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(th2);
            }
        }

        public FlatMapSingleSubscriber(AbstractC39923l<? super R> abstractC39923l, InterfaceC39659o<? super T, ? extends C39673i<? extends R>> interfaceC39659o, boolean z11, int i11) {
            long j11;
            this.f144119f = abstractC39923l;
            this.f144120g = interfaceC39659o;
            this.f144121h = z11;
            this.f144122i = i11;
            if (C32496n0.m132333f()) {
                this.f144127n = new C32497o();
            } else {
                this.f144127n = new C39904c();
            }
            if (i11 != Integer.MAX_VALUE) {
                j11 = i11;
            } else {
                j11 = Long.MAX_VALUE;
            }
            m162244E(j11);
        }
    }

    public OnSubscribeFlatMapSingle(C39625e<T> c39625e, InterfaceC39659o<? super T, ? extends C39673i<? extends R>> interfaceC39659o, boolean z11, int i11) {
        if (interfaceC39659o != null) {
            if (i11 > 0) {
                this.f144115a = c39625e;
                this.f144116b = interfaceC39659o;
                this.f144117c = z11;
                this.f144118d = i11;
                return;
            }
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i11);
        }
        throw new NullPointerException("mapper is null");
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161621f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161621f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        FlatMapSingleSubscriber flatMapSingleSubscriber = new FlatMapSingleSubscriber(abstractC39923l, this.f144116b, this.f144117c, this.f144118d);
        abstractC39923l.m162245l(flatMapSingleSubscriber.f144125l);
        abstractC39923l.m162245l(flatMapSingleSubscriber.f144128o);
        abstractC39923l.setProducer(flatMapSingleSubscriber.f144128o);
        this.f144115a.m161157H6(flatMapSingleSubscriber);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
