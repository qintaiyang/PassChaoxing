package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C33322c;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39660p;
import p933rx.internal.producers.C39858a;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39836v1<T> implements C39625e.b<T, C39625e<T>> {

    /* renamed from: a */
    public final InterfaceC39660p<Integer, Throwable, Boolean> f145141a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v1$a */
    public static final class a<T> extends AbstractC39923l<C39625e<T>> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f145142f;

        /* renamed from: g */
        public final InterfaceC39660p<Integer, Throwable, Boolean> f145143g;

        /* renamed from: h */
        public final AbstractC39672h.a f145144h;

        /* renamed from: i */
        public final C39949d f145145i;

        /* renamed from: j */
        public final C39858a f145146j;

        /* renamed from: k */
        public final AtomicInteger f145147k = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.v1$a$a, reason: collision with other inner class name */
        public class C42305a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ C39625e f145148a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.internal.operators.v1$a$a$a, reason: collision with other inner class name */
            public class C42306a extends AbstractC39923l<T> {

                /* renamed from: f */
                public boolean f145150f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC39645a f145151g;

                public C42306a(InterfaceC39645a interfaceC39645a) {
                    this.f145151g = interfaceC39645a;
                }

                @Override // p933rx.InterfaceC39631f
                public void onCompleted() {
                    if (this.f145150f) {
                        return;
                    }
                    this.f145150f = true;
                    a.this.f145142f.onCompleted();
                }

                @Override // p933rx.InterfaceC39631f
                public void onError(Throwable th2) {
                    if (this.f145150f) {
                        return;
                    }
                    this.f145150f = true;
                    a aVar = a.this;
                    if (!aVar.f145143g.mo134209j(Integer.valueOf(aVar.f145147k.get()), th2).booleanValue() || a.this.f145144h.isUnsubscribed()) {
                        a.this.f145142f.onError(th2);
                    } else {
                        a.this.f145144h.schedule(this.f145151g);
                    }
                }

                @Override // p933rx.InterfaceC39631f
                public void onNext(T t11) {
                    if (this.f145150f) {
                        return;
                    }
                    a.this.f145142f.onNext(t11);
                    a.this.f145146j.m162066b(1L);
                }

                @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
                public void setProducer(InterfaceC39671g interfaceC39671g) {
                    a.this.f145146j.m162067c(interfaceC39671g);
                }
            }

            public C42305a(C39625e c39625e) {
                this.f145148a = c39625e;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f145147k.incrementAndGet();
                C42306a c42306a = new C42306a(this);
                a.this.f145145i.m162409b(c42306a);
                this.f145148a.m161157H6(c42306a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(C39625e<T> c39625e) {
            this.f145144h.schedule(new C42305a(c39625e));
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145142f.onError(th2);
        }

        public a(AbstractC39923l<? super T> abstractC39923l, InterfaceC39660p<Integer, Throwable, Boolean> interfaceC39660p, AbstractC39672h.a aVar, C39949d c39949d, C39858a c39858a) {
            this.f145142f = abstractC39923l;
            this.f145143g = interfaceC39660p;
            this.f145144h = aVar;
            this.f145145i = c39949d;
            this.f145146j = c39858a;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
        }
    }

    public C39836v1(InterfaceC39660p<Integer, Throwable, Boolean> interfaceC39660p) {
        this.f145141a = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super C39625e<T>> abstractC39923lM161990f = m161990f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161990f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super C39625e<T>> m161990f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = C33322c.m135085m().mo135074a();
        abstractC39923l.m162245l(aVarMo135074a);
        C39949d c39949d = new C39949d();
        abstractC39923l.m162245l(c39949d);
        C39858a c39858a = new C39858a();
        abstractC39923l.setProducer(c39858a);
        a aVar = new a(abstractC39923l, this.f145141a, aVarMo135074a, c39949d, c39858a);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
