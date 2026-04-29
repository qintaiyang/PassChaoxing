package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39622b;
import p933rx.C39625e;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.util.ExceptionsUtils;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeFlatMapCompletable<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<T> f144104a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends C39622b> f144105b;

    /* renamed from: c */
    public final boolean f144106c;

    /* renamed from: d */
    public final int f144107d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapCompletableSubscriber<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144108f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends C39622b> f144109g;

        /* renamed from: h */
        public final boolean f144110h;

        /* renamed from: i */
        public final int f144111i;

        /* renamed from: j */
        public final AtomicInteger f144112j = new AtomicInteger(1);

        /* renamed from: l */
        public final AtomicReference<Throwable> f144114l = new AtomicReference<>();

        /* renamed from: k */
        public final C39947b f144113k = new C39947b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class InnerSubscriber extends AtomicReference<InterfaceC39924m> implements InterfaceC39624d, InterfaceC39924m {
            private static final long serialVersionUID = -8588259593722659900L;

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                if (compareAndSet(null, interfaceC39924m)) {
                    return;
                }
                interfaceC39924m.unsubscribe();
                if (get() != this) {
                    C33015c.m134136I(new IllegalStateException("Subscription already set!"));
                }
            }

            public InnerSubscriber() {
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                FlatMapCompletableSubscriber.this.m161619K(this);
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                FlatMapCompletableSubscriber.this.m161620Q(this, th2);
            }

            @Override // p933rx.InterfaceC39924m
            public boolean isUnsubscribed() {
                if (get() == this) {
                    return true;
                }
                return false;
            }

            @Override // p933rx.InterfaceC39924m
            public void unsubscribe() {
                InterfaceC39924m andSet = getAndSet(this);
                if (andSet != null && andSet != this) {
                    andSet.unsubscribe();
                }
            }
        }

        /* renamed from: J */
        public boolean m161618J() {
            if (this.f144112j.decrementAndGet() != 0) {
                return false;
            }
            Throwable thTerminate = ExceptionsUtils.terminate(this.f144114l);
            if (thTerminate != null) {
                this.f144108f.onError(thTerminate);
                return true;
            }
            this.f144108f.onCompleted();
            return true;
        }

        /* renamed from: K */
        public void m161619K(FlatMapCompletableSubscriber<T>.InnerSubscriber innerSubscriber) {
            this.f144113k.m162405e(innerSubscriber);
            if (m161618J() || this.f144111i == Integer.MAX_VALUE) {
                return;
            }
            m162244E(1L);
        }

        /* renamed from: Q */
        public void m161620Q(FlatMapCompletableSubscriber<T>.InnerSubscriber innerSubscriber, Throwable th2) {
            this.f144113k.m162405e(innerSubscriber);
            if (this.f144110h) {
                ExceptionsUtils.addThrowable(this.f144114l, th2);
                if (m161618J() || this.f144111i == Integer.MAX_VALUE) {
                    return;
                }
                m162244E(1L);
                return;
            }
            this.f144113k.unsubscribe();
            unsubscribe();
            if (C0959k.m1530a(this.f144114l, null, th2)) {
                this.f144108f.onError(ExceptionsUtils.terminate(this.f144114l));
            } else {
                C33015c.m134136I(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144110h) {
                ExceptionsUtils.addThrowable(this.f144114l, th2);
                onCompleted();
                return;
            }
            this.f144113k.unsubscribe();
            if (C0959k.m1530a(this.f144114l, null, th2)) {
                this.f144108f.onError(ExceptionsUtils.terminate(this.f144114l));
            } else {
                C33015c.m134136I(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                C39622b c39622bCall = this.f144109g.call(t11);
                if (c39622bCall == null) {
                    throw new NullPointerException("The mapper returned a null Completable");
                }
                InnerSubscriber innerSubscriber = new InnerSubscriber();
                this.f144113k.m162401a(innerSubscriber);
                this.f144112j.getAndIncrement();
                c39622bCall.m160911G0(innerSubscriber);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(th2);
            }
        }

        public FlatMapCompletableSubscriber(AbstractC39923l<? super T> abstractC39923l, InterfaceC39659o<? super T, ? extends C39622b> interfaceC39659o, boolean z11, int i11) {
            long j11;
            this.f144108f = abstractC39923l;
            this.f144109g = interfaceC39659o;
            this.f144110h = z11;
            this.f144111i = i11;
            if (i11 != Integer.MAX_VALUE) {
                j11 = i11;
            } else {
                j11 = Long.MAX_VALUE;
            }
            m162244E(j11);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            m161618J();
        }
    }

    public OnSubscribeFlatMapCompletable(C39625e<T> c39625e, InterfaceC39659o<? super T, ? extends C39622b> interfaceC39659o, boolean z11, int i11) {
        if (interfaceC39659o != null) {
            if (i11 > 0) {
                this.f144104a = c39625e;
                this.f144105b = interfaceC39659o;
                this.f144106c = z11;
                this.f144107d = i11;
                return;
            }
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i11);
        }
        throw new NullPointerException("mapper is null");
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161617f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161617f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        FlatMapCompletableSubscriber flatMapCompletableSubscriber = new FlatMapCompletableSubscriber(abstractC39923l, this.f144105b, this.f144106c, this.f144107d);
        abstractC39923l.m162245l(flatMapCompletableSubscriber);
        abstractC39923l.m162245l(flatMapCompletableSubscriber.f144113k);
        this.f144104a.m161157H6(flatMapCompletableSubscriber);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
