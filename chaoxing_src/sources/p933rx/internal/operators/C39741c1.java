package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39741c1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final long f144460a;

    /* renamed from: b */
    public final TimeUnit f144461b;

    /* renamed from: c */
    public final AbstractC39672h f144462c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c1$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final b<T> f144463f;

        /* renamed from: g */
        public final AbstractC39923l<?> f144464g;

        /* renamed from: h */
        public final /* synthetic */ C39949d f144465h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC39672h.a f144466i;

        /* renamed from: j */
        public final /* synthetic */ C32791g f144467j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.c1$a$a, reason: collision with other inner class name */
        public class C42293a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ int f144469a;

            public C42293a(int i11) {
                this.f144469a = i11;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                aVar.f144463f.m161769b(this.f144469a, aVar.f144467j, aVar.f144464g);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, C39949d c39949d, AbstractC39672h.a aVar, C32791g c32791g) {
            super(abstractC39923l);
            this.f144465h = c39949d;
            this.f144466i = aVar;
            this.f144467j = c32791g;
            this.f144463f = new b<>();
            this.f144464g = this;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144463f.m161770c(this.f144467j, this);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144467j.onError(th2);
            unsubscribe();
            this.f144463f.m161768a();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            int iM161771d = this.f144463f.m161771d(t11);
            C39949d c39949d = this.f144465h;
            AbstractC39672h.a aVar = this.f144466i;
            C42293a c42293a = new C42293a(iM161771d);
            C39741c1 c39741c1 = C39741c1.this;
            c39949d.m162409b(aVar.schedule(c42293a, c39741c1.f144460a, c39741c1.f144461b));
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c1$b */
    public static final class b<T> {

        /* renamed from: a */
        public int f144471a;

        /* renamed from: b */
        public T f144472b;

        /* renamed from: c */
        public boolean f144473c;

        /* renamed from: d */
        public boolean f144474d;

        /* renamed from: e */
        public boolean f144475e;

        /* renamed from: a */
        public synchronized void m161768a() {
            this.f144471a++;
            this.f144472b = null;
            this.f144473c = false;
        }

        /* renamed from: b */
        public void m161769b(int i11, AbstractC39923l<T> abstractC39923l, AbstractC39923l<?> abstractC39923l2) {
            synchronized (this) {
                if (!this.f144475e && this.f144473c && i11 == this.f144471a) {
                    T t11 = this.f144472b;
                    this.f144472b = null;
                    this.f144473c = false;
                    this.f144475e = true;
                    try {
                        abstractC39923l.onNext(t11);
                        synchronized (this) {
                            try {
                                if (this.f144474d) {
                                    abstractC39923l.onCompleted();
                                } else {
                                    this.f144475e = false;
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th2) {
                        C39630a.m161404g(th2, abstractC39923l2, t11);
                    }
                }
            }
        }

        /* renamed from: c */
        public void m161770c(AbstractC39923l<T> abstractC39923l, AbstractC39923l<?> abstractC39923l2) {
            synchronized (this) {
                try {
                    if (this.f144475e) {
                        this.f144474d = true;
                        return;
                    }
                    T t11 = this.f144472b;
                    boolean z11 = this.f144473c;
                    this.f144472b = null;
                    this.f144473c = false;
                    this.f144475e = true;
                    if (z11) {
                        try {
                            abstractC39923l.onNext(t11);
                        } catch (Throwable th2) {
                            C39630a.m161404g(th2, abstractC39923l2, t11);
                            return;
                        }
                    }
                    abstractC39923l.onCompleted();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        /* renamed from: d */
        public synchronized int m161771d(T t11) {
            int i11;
            this.f144472b = t11;
            this.f144473c = true;
            i11 = this.f144471a + 1;
            this.f144471a = i11;
            return i11;
        }
    }

    public C39741c1(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144460a = j11;
        this.f144461b = timeUnit;
        this.f144462c = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161767f = m161767f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161767f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161767f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144462c.mo135074a();
        C32791g c32791g = new C32791g(abstractC39923l);
        C39949d c39949d = new C39949d();
        c32791g.m162245l(aVarMo135074a);
        c32791g.m162245l(c39949d);
        a aVar = new a(abstractC39923l, c39949d, aVarMo135074a, c32791g);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
