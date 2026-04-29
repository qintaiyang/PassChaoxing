package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.internal.producers.C39858a;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39780k0<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<? extends T> f144755a;

    /* renamed from: b */
    public final C39625e<? extends T> f144756b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k0$a */
    public static final class a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final C39858a f144757f;

        /* renamed from: g */
        public final AbstractC39923l<? super T> f144758g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144758g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144758g.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144758g.onNext(t11);
            this.f144757f.m162066b(1L);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144757f.m162067c(interfaceC39671g);
        }

        public a(AbstractC39923l<? super T> abstractC39923l, C39858a c39858a) {
            this.f144758g = abstractC39923l;
            this.f144757f = c39858a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k0$b */
    public static final class b<T> extends AbstractC39923l<T> {

        /* renamed from: g */
        public final AbstractC39923l<? super T> f144760g;

        /* renamed from: h */
        public final C39949d f144761h;

        /* renamed from: i */
        public final C39858a f144762i;

        /* renamed from: j */
        public final C39625e<? extends T> f144763j;

        /* renamed from: l */
        public volatile boolean f144765l;

        /* renamed from: f */
        public boolean f144759f = true;

        /* renamed from: k */
        public final AtomicInteger f144764k = new AtomicInteger();

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144759f = false;
            this.f144760g.onNext(t11);
            this.f144762i.m162066b(1L);
        }

        /* renamed from: J */
        public void m161880J(C39625e<? extends T> c39625e) {
            if (this.f144764k.getAndIncrement() == 0) {
                while (!this.f144760g.isUnsubscribed()) {
                    if (!this.f144765l) {
                        if (c39625e == null) {
                            a aVar = new a(this.f144760g, this.f144762i);
                            this.f144761h.m162409b(aVar);
                            this.f144765l = true;
                            this.f144763j.m161157H6(aVar);
                        } else {
                            this.f144765l = true;
                            c39625e.m161157H6(this);
                            c39625e = null;
                        }
                    }
                    if (this.f144764k.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (!this.f144759f) {
                this.f144760g.onCompleted();
            } else {
                if (this.f144760g.isUnsubscribed()) {
                    return;
                }
                this.f144765l = false;
                m161880J(null);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144760g.onError(th2);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144762i.m162067c(interfaceC39671g);
        }

        public b(AbstractC39923l<? super T> abstractC39923l, C39949d c39949d, C39858a c39858a, C39625e<? extends T> c39625e) {
            this.f144760g = abstractC39923l;
            this.f144761h = c39949d;
            this.f144762i = c39858a;
            this.f144763j = c39625e;
        }
    }

    public C39780k0(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2) {
        this.f144755a = c39625e;
        this.f144756b = c39625e2;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161879f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161879f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39949d c39949d = new C39949d();
        C39858a c39858a = new C39858a();
        b bVar = new b(abstractC39923l, c39949d, c39858a, this.f144756b);
        c39949d.m162409b(bVar);
        abstractC39923l.m162245l(c39949d);
        abstractC39923l.setProducer(c39858a);
        bVar.m161880J(this.f144755a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
