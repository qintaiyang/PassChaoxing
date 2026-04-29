package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32508z;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39923l;
import p933rx.C39622b;
import p933rx.C39625e;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CompletableOnSubscribeConcat implements C39622b.j0 {

    /* renamed from: a */
    public final C39625e<C39622b> f144064a;

    /* renamed from: b */
    public final int f144065b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CompletableConcatSubscriber extends AbstractC39923l<C39622b> {

        /* renamed from: f */
        public final InterfaceC39624d f144066f;

        /* renamed from: g */
        public final SequentialSubscription f144067g;

        /* renamed from: h */
        public final C32508z<C39622b> f144068h;

        /* renamed from: i */
        public final ConcatInnerSubscriber f144069i;

        /* renamed from: j */
        public final AtomicBoolean f144070j;

        /* renamed from: k */
        public volatile boolean f144071k;

        /* renamed from: l */
        public volatile boolean f144072l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class ConcatInnerSubscriber extends AtomicInteger implements InterfaceC39624d {
            private static final long serialVersionUID = 7233503139645205620L;

            public ConcatInnerSubscriber() {
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                CompletableConcatSubscriber.this.m161582K();
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                CompletableConcatSubscriber.this.m161583Q(th2);
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                CompletableConcatSubscriber.this.f144067g.set(interfaceC39924m);
            }
        }

        /* renamed from: K */
        public void m161582K() {
            this.f144072l = false;
            m161581J();
        }

        /* renamed from: J */
        public void m161581J() {
            ConcatInnerSubscriber concatInnerSubscriber = this.f144069i;
            if (concatInnerSubscriber.getAndIncrement() != 0) {
                return;
            }
            while (!isUnsubscribed()) {
                if (!this.f144072l) {
                    boolean z11 = this.f144071k;
                    C39622b c39622bPoll = this.f144068h.poll();
                    boolean z12 = c39622bPoll == null;
                    if (z11 && z12) {
                        this.f144066f.onCompleted();
                        return;
                    } else if (!z12) {
                        this.f144072l = true;
                        c39622bPoll.m160943q0(concatInnerSubscriber);
                        m162244E(1L);
                    }
                }
                if (concatInnerSubscriber.decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public void onNext(C39622b c39622b) {
            if (this.f144068h.offer(c39622b)) {
                m161581J();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144071k) {
                return;
            }
            this.f144071k = true;
            m161581J();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144070j.compareAndSet(false, true)) {
                this.f144066f.onError(th2);
            } else {
                C33015c.m134136I(th2);
            }
        }

        public CompletableConcatSubscriber(InterfaceC39624d interfaceC39624d, int i11) {
            this.f144066f = interfaceC39624d;
            this.f144068h = new C32508z<>(i11);
            SequentialSubscription sequentialSubscription = new SequentialSubscription();
            this.f144067g = sequentialSubscription;
            this.f144069i = new ConcatInnerSubscriber();
            this.f144070j = new AtomicBoolean();
            m162245l(sequentialSubscription);
            m162244E(i11);
        }

        /* renamed from: Q */
        public void m161583Q(Throwable th2) {
            unsubscribe();
            onError(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CompletableOnSubscribeConcat(C39625e<? extends C39622b> c39625e, int i11) {
        this.f144064a = c39625e;
        this.f144065b = i11;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161580f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161580f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        CompletableConcatSubscriber completableConcatSubscriber = new CompletableConcatSubscriber(interfaceC39624d, this.f144065b);
        interfaceC39624d.onSubscribe(completableConcatSubscriber);
        this.f144064a.m161157H6(completableConcatSubscriber);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
