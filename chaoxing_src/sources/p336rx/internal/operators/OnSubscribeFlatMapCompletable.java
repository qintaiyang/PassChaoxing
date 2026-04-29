package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6839b;
import p336rx.C6842e;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.util.ExceptionsUtils;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeFlatMapCompletable<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<T> f20880a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends C6839b> f20881b;

    /* renamed from: c */
    public final boolean f20882c;

    /* renamed from: d */
    public final int f20883d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapCompletableSubscriber<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f20884f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends C6839b> f20885g;

        /* renamed from: h */
        public final boolean f20886h;

        /* renamed from: i */
        public final int f20887i;

        /* renamed from: j */
        public final AtomicInteger f20888j = new AtomicInteger(1);

        /* renamed from: l */
        public final AtomicReference<Throwable> f20890l = new AtomicReference<>();

        /* renamed from: k */
        public final C7164b f20889k = new C7164b();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class InnerSubscriber extends AtomicReference<InterfaceC7141m> implements InterfaceC6841d, InterfaceC7141m {
            private static final long serialVersionUID = -8588259593722659900L;

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                if (compareAndSet(null, interfaceC7141m)) {
                    return;
                }
                interfaceC7141m.unsubscribe();
                if (get() != this) {
                    C5874c.m19755I(new IllegalStateException("Subscription already set!"));
                }
            }

            public InnerSubscriber() {
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                FlatMapCompletableSubscriber.this.m23173K(this);
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                FlatMapCompletableSubscriber.this.m23174Q(this, th);
            }

            @Override // p336rx.InterfaceC7141m
            public boolean isUnsubscribed() {
                if (get() == this) {
                    return true;
                }
                return false;
            }

            @Override // p336rx.InterfaceC7141m
            public void unsubscribe() {
                InterfaceC7141m andSet = getAndSet(this);
                if (andSet != null && andSet != this) {
                    andSet.unsubscribe();
                }
            }
        }

        /* renamed from: J */
        public boolean m23172J() {
            if (this.f20888j.decrementAndGet() != 0) {
                return false;
            }
            Throwable thTerminate = ExceptionsUtils.terminate(this.f20890l);
            if (thTerminate != null) {
                this.f20884f.onError(thTerminate);
                return true;
            }
            this.f20884f.onCompleted();
            return true;
        }

        /* renamed from: K */
        public void m23173K(FlatMapCompletableSubscriber<T>.InnerSubscriber innerSubscriber) {
            this.f20889k.m23959e(innerSubscriber);
            if (m23172J() || this.f20887i == Integer.MAX_VALUE) {
                return;
            }
            m23798E(1L);
        }

        /* renamed from: Q */
        public void m23174Q(FlatMapCompletableSubscriber<T>.InnerSubscriber innerSubscriber, Throwable th) {
            this.f20889k.m23959e(innerSubscriber);
            if (this.f20886h) {
                ExceptionsUtils.addThrowable(this.f20890l, th);
                if (m23172J() || this.f20887i == Integer.MAX_VALUE) {
                    return;
                }
                m23798E(1L);
                return;
            }
            this.f20889k.unsubscribe();
            unsubscribe();
            if (C0764k.m594a(this.f20890l, null, th)) {
                this.f20884f.onError(ExceptionsUtils.terminate(this.f20890l));
            } else {
                C5874c.m19755I(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f20886h) {
                ExceptionsUtils.addThrowable(this.f20890l, th);
                onCompleted();
                return;
            }
            this.f20889k.unsubscribe();
            if (C0764k.m594a(this.f20890l, null, th)) {
                this.f20884f.onError(ExceptionsUtils.terminate(this.f20890l));
            } else {
                C5874c.m19755I(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                C6839b c6839bCall = this.f20885g.call(t9);
                if (c6839bCall == null) {
                    throw new NullPointerException("The mapper returned a null Completable");
                }
                InnerSubscriber innerSubscriber = new InnerSubscriber();
                this.f20889k.m23955a(innerSubscriber);
                this.f20888j.getAndIncrement();
                c6839bCall.m22465G0(innerSubscriber);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(th);
            }
        }

        public FlatMapCompletableSubscriber(AbstractC7140l<? super T> abstractC7140l, InterfaceC6876o<? super T, ? extends C6839b> interfaceC6876o, boolean z9, int i9) {
            long j9;
            this.f20884f = abstractC7140l;
            this.f20885g = interfaceC6876o;
            this.f20886h = z9;
            this.f20887i = i9;
            if (i9 != Integer.MAX_VALUE) {
                j9 = i9;
            } else {
                j9 = Long.MAX_VALUE;
            }
            m23798E(j9);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            m23172J();
        }
    }

    public OnSubscribeFlatMapCompletable(C6842e<T> c6842e, InterfaceC6876o<? super T, ? extends C6839b> interfaceC6876o, boolean z9, int i9) {
        if (interfaceC6876o != null) {
            if (i9 > 0) {
                this.f20880a = c6842e;
                this.f20881b = interfaceC6876o;
                this.f20882c = z9;
                this.f20883d = i9;
                return;
            }
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i9);
        }
        throw new NullPointerException("mapper is null");
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23171f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23171f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        FlatMapCompletableSubscriber flatMapCompletableSubscriber = new FlatMapCompletableSubscriber(abstractC7140l, this.f20881b, this.f20882c, this.f20883d);
        abstractC7140l.m23799l(flatMapCompletableSubscriber);
        abstractC7140l.m23799l(flatMapCompletableSubscriber.f20889k);
        this.f20880a.m22711H6(flatMapCompletableSubscriber);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
