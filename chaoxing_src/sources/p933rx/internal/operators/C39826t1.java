package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39826t1<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39646b<? super T> f145073a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t1$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ AtomicLong f145074a;

        public a(AtomicLong atomicLong) {
            this.f145074a = atomicLong;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            C39729a.m161739b(this.f145074a, j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t1$b */
    public class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public boolean f145076f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f145077g;

        /* renamed from: h */
        public final /* synthetic */ AtomicLong f145078h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2, AtomicLong atomicLong) {
            super(abstractC39923l);
            this.f145077g = abstractC39923l2;
            this.f145078h = atomicLong;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145076f) {
                return;
            }
            this.f145076f = true;
            this.f145077g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f145076f) {
                C33015c.m134136I(th2);
            } else {
                this.f145076f = true;
                this.f145077g.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f145076f) {
                return;
            }
            if (this.f145078h.get() > 0) {
                this.f145077g.onNext(t11);
                this.f145078h.decrementAndGet();
                return;
            }
            InterfaceC39646b<? super T> interfaceC39646b = C39826t1.this.f145073a;
            if (interfaceC39646b != null) {
                try {
                    interfaceC39646b.call(t11);
                } catch (Throwable th2) {
                    C39630a.m161404g(th2, this, t11);
                }
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t1$c */
    public static final class c {

        /* renamed from: a */
        public static final C39826t1<Object> f145080a = new C39826t1<>();
    }

    public C39826t1() {
        this(null);
    }

    public C39826t1(InterfaceC39646b<? super T> interfaceC39646b) {
        this.f145073a = interfaceC39646b;
    }

    /* renamed from: g */
    public static <T> C39826t1<T> m161971g() {
        return (C39826t1<T>) c.f145080a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161972f = m161972f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161972f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161972f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AtomicLong atomicLong = new AtomicLong();
        abstractC39923l.setProducer(new a(atomicLong));
        b bVar = new b(abstractC39923l, abstractC39923l, atomicLong);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
