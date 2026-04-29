package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.C34875e;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34532q<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final long f130586b;

    /* renamed from: c */
    public final TimeUnit f130587c;

    /* renamed from: d */
    public final AbstractC34354h0 f130588d;

    /* renamed from: e */
    public final boolean f130589e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.q$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f130590a;

        /* renamed from: b */
        public final long f130591b;

        /* renamed from: c */
        public final TimeUnit f130592c;

        /* renamed from: d */
        public final AbstractC34354h0.c f130593d;

        /* renamed from: e */
        public final boolean f130594e;

        /* renamed from: f */
        public Subscription f130595f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.flowable.q$a$a, reason: collision with other inner class name */
        public final class RunnableC42237a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42237a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    a.this.f130590a.onComplete();
                } finally {
                    a.this.f130593d.dispose();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.flowable.q$a$b */
        public final class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* renamed from: t */
            private final Throwable f130596t;

            public b(Throwable th2) {
                this.f130596t = th2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    a.this.f130590a.onError(this.f130596t);
                } finally {
                    a.this.f130593d.dispose();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.flowable.q$a$c */
        public final class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* renamed from: t */
            private final T f130597t;

            public c(T t11) {
                this.f130597t = t11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f130590a.onNext(this.f130597t);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130595f.cancel();
            this.f130593d.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130593d.schedule(new RunnableC42237a(), this.f130591b, this.f130592c);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130593d.schedule(new b(th2), this.f130594e ? this.f130591b : 0L, this.f130592c);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f130593d.schedule(new c(t11), this.f130591b, this.f130592c);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130595f, subscription)) {
                this.f130595f = subscription;
                this.f130590a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130595f.request(j11);
        }

        public a(Subscriber<? super T> subscriber, long j11, TimeUnit timeUnit, AbstractC34354h0.c cVar, boolean z11) {
            this.f130590a = subscriber;
            this.f130591b = j11;
            this.f130592c = timeUnit;
            this.f130593d = cVar;
            this.f130594e = z11;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(this.f130589e ? subscriber : new C34875e(subscriber), this.f130586b, this.f130587c, this.f130588d.mo137964d(), this.f130589e));
    }

    public C34532q(AbstractC34821j<T> abstractC34821j, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        super(abstractC34821j);
        this.f130586b = j11;
        this.f130587c = timeUnit;
        this.f130588d = abstractC34354h0;
        this.f130589e = z11;
    }
}
