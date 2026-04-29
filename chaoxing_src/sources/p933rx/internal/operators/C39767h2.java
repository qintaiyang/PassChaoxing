package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39767h2<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final AbstractC39672h f144672a;

    /* renamed from: b */
    public final C39625e<T> f144673b;

    /* renamed from: c */
    public final boolean f144674c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.h2$a */
    public static final class a<T> extends AbstractC39923l<T> implements InterfaceC39645a {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144675f;

        /* renamed from: g */
        public final boolean f144676g;

        /* renamed from: h */
        public final AbstractC39672h.a f144677h;

        /* renamed from: i */
        public C39625e<T> f144678i;

        /* renamed from: j */
        public Thread f144679j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.h2$a$a, reason: collision with other inner class name */
        public class C42298a implements InterfaceC39671g {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39671g f144680a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.internal.operators.h2$a$a$a, reason: collision with other inner class name */
            public class C42299a implements InterfaceC39645a {

                /* renamed from: a */
                public final /* synthetic */ long f144682a;

                public C42299a(long j11) {
                    this.f144682a = j11;
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C42298a.this.f144680a.request(this.f144682a);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public C42298a(InterfaceC39671g interfaceC39671g) {
                this.f144680a = interfaceC39671g;
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (a.this.f144679j != Thread.currentThread()) {
                    a aVar = a.this;
                    if (aVar.f144676g) {
                        aVar.f144677h.schedule(new C42299a(j11));
                        return;
                    }
                }
                this.f144680a.request(j11);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                this.f144675f.onCompleted();
            } finally {
                this.f144677h.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            try {
                this.f144675f.onError(th2);
            } finally {
                this.f144677h.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144675f.onNext(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144675f.setProducer(new C42298a(interfaceC39671g));
        }

        public a(AbstractC39923l<? super T> abstractC39923l, boolean z11, AbstractC39672h.a aVar, C39625e<T> c39625e) {
            this.f144675f = abstractC39923l;
            this.f144676g = z11;
            this.f144677h = aVar;
            this.f144678i = c39625e;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<T> c39625e = this.f144678i;
            this.f144678i = null;
            this.f144679j = Thread.currentThread();
            c39625e.m161157H6(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39767h2(C39625e<T> c39625e, AbstractC39672h abstractC39672h, boolean z11) {
        this.f144672a = abstractC39672h;
        this.f144673b = c39625e;
        this.f144674c = z11;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161846f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161846f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144672a.mo135074a();
        a aVar = new a(abstractC39923l, this.f144674c, aVarMo135074a, this.f144673b);
        abstractC39923l.m162245l(aVar);
        abstractC39923l.m162245l(aVarMo135074a);
        aVarMo135074a.schedule(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
