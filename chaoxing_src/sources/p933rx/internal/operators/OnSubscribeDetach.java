package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeDetach<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<T> f144099a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeDetach$a */
    public static final class C39684a<T> implements InterfaceC39671g, InterfaceC39924m {

        /* renamed from: a */
        public final C39685b<T> f144100a;

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f144100a.isUnsubscribed();
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144100a.m161615J(j11);
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.f144100a.m161616K();
        }

        public C39684a(C39685b<T> c39685b) {
            this.f144100a = c39685b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeDetach$b */
    public static final class C39685b<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AtomicReference<AbstractC39923l<? super T>> f144101f;

        /* renamed from: g */
        public final AtomicReference<InterfaceC39671g> f144102g = new AtomicReference<>();

        /* renamed from: h */
        public final AtomicLong f144103h = new AtomicLong();

        /* renamed from: J */
        public void m161615J(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
            InterfaceC39671g interfaceC39671g = this.f144102g.get();
            if (interfaceC39671g != null) {
                interfaceC39671g.request(j11);
                return;
            }
            C39729a.m161739b(this.f144103h, j11);
            InterfaceC39671g interfaceC39671g2 = this.f144102g.get();
            if (interfaceC39671g2 == null || interfaceC39671g2 == TerminatedProducer.INSTANCE) {
                return;
            }
            interfaceC39671g2.request(this.f144103h.getAndSet(0L));
        }

        /* renamed from: K */
        public void m161616K() {
            this.f144102g.lazySet(TerminatedProducer.INSTANCE);
            this.f144101f.lazySet(null);
            unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144102g.lazySet(TerminatedProducer.INSTANCE);
            AbstractC39923l<? super T> andSet = this.f144101f.getAndSet(null);
            if (andSet != null) {
                andSet.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144102g.lazySet(TerminatedProducer.INSTANCE);
            AbstractC39923l<? super T> andSet = this.f144101f.getAndSet(null);
            if (andSet != null) {
                andSet.onError(th2);
            } else {
                C33015c.m134136I(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            AbstractC39923l<? super T> abstractC39923l = this.f144101f.get();
            if (abstractC39923l != null) {
                abstractC39923l.onNext(t11);
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            if (C0959k.m1530a(this.f144102g, null, interfaceC39671g)) {
                interfaceC39671g.request(this.f144103h.getAndSet(0L));
            } else if (this.f144102g.get() != TerminatedProducer.INSTANCE) {
                throw new IllegalStateException("Producer already set!");
            }
        }

        public C39685b(AbstractC39923l<? super T> abstractC39923l) {
            this.f144101f = new AtomicReference<>(abstractC39923l);
        }
    }

    public OnSubscribeDetach(C39625e<T> c39625e) {
        this.f144099a = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161614f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161614f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39685b c39685b = new C39685b(abstractC39923l);
        C39684a c39684a = new C39684a(c39685b);
        abstractC39923l.m162245l(c39684a);
        abstractC39923l.setProducer(c39684a);
        this.f144099a.m161157H6(c39685b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TerminatedProducer implements InterfaceC39671g {
        INSTANCE;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
        }
    }
}
