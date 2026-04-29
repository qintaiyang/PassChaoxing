package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5773z;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC7140l;
import p336rx.C6839b;
import p336rx.C6842e;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CompletableOnSubscribeConcat implements C6839b.j0 {

    /* renamed from: a */
    public final C6842e<C6839b> f20840a;

    /* renamed from: b */
    public final int f20841b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CompletableConcatSubscriber extends AbstractC7140l<C6839b> {

        /* renamed from: f */
        public final InterfaceC6841d f20842f;

        /* renamed from: g */
        public final SequentialSubscription f20843g;

        /* renamed from: h */
        public final C5773z<C6839b> f20844h;

        /* renamed from: i */
        public final ConcatInnerSubscriber f20845i;

        /* renamed from: j */
        public final AtomicBoolean f20846j;

        /* renamed from: k */
        public volatile boolean f20847k;

        /* renamed from: l */
        public volatile boolean f20848l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class ConcatInnerSubscriber extends AtomicInteger implements InterfaceC6841d {
            private static final long serialVersionUID = 7233503139645205620L;

            public ConcatInnerSubscriber() {
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                CompletableConcatSubscriber.this.m23136K();
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                CompletableConcatSubscriber.this.m23137Q(th);
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                CompletableConcatSubscriber.this.f20843g.set(interfaceC7141m);
            }
        }

        /* renamed from: K */
        public void m23136K() {
            this.f20848l = false;
            m23135J();
        }

        /* renamed from: J */
        public void m23135J() {
            ConcatInnerSubscriber concatInnerSubscriber = this.f20845i;
            if (concatInnerSubscriber.getAndIncrement() != 0) {
                return;
            }
            while (!isUnsubscribed()) {
                if (!this.f20848l) {
                    boolean z9 = this.f20847k;
                    C6839b c6839bPoll = this.f20844h.poll();
                    boolean z10 = c6839bPoll == null;
                    if (z9 && z10) {
                        this.f20842f.onCompleted();
                        return;
                    } else if (!z10) {
                        this.f20848l = true;
                        c6839bPoll.m22497q0(concatInnerSubscriber);
                        m23798E(1L);
                    }
                }
                if (concatInnerSubscriber.decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public void onNext(C6839b c6839b) {
            if (this.f20844h.offer(c6839b)) {
                m23135J();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f20847k) {
                return;
            }
            this.f20847k = true;
            m23135J();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f20846j.compareAndSet(false, true)) {
                this.f20842f.onError(th);
            } else {
                C5874c.m19755I(th);
            }
        }

        public CompletableConcatSubscriber(InterfaceC6841d interfaceC6841d, int i9) {
            this.f20842f = interfaceC6841d;
            this.f20844h = new C5773z<>(i9);
            SequentialSubscription sequentialSubscription = new SequentialSubscription();
            this.f20843g = sequentialSubscription;
            this.f20845i = new ConcatInnerSubscriber();
            this.f20846j = new AtomicBoolean();
            m23799l(sequentialSubscription);
            m23798E(i9);
        }

        /* renamed from: Q */
        public void m23137Q(Throwable th) {
            unsubscribe();
            onError(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CompletableOnSubscribeConcat(C6842e<? extends C6839b> c6842e, int i9) {
        this.f20840a = c6842e;
        this.f20841b = i9;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23134f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23134f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        CompletableConcatSubscriber completableConcatSubscriber = new CompletableConcatSubscriber(interfaceC6841d, this.f20841b);
        interfaceC6841d.onSubscribe(completableConcatSubscriber);
        this.f20840a.m22711H6(completableConcatSubscriber);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
