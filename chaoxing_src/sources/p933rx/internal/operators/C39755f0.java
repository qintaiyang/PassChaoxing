package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.NoSuchElementException;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39660p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39755f0<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e<T> f144592a;

    /* renamed from: b */
    public final InterfaceC39660p<T, T, T> f144593b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f0$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ b f144594a;

        public a(b bVar) {
            this.f144594a = bVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144594a.m161815J(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f0$b */
    public static final class b<T> extends AbstractC39923l<T> {

        /* renamed from: j */
        public static final Object f144596j = new Object();

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144597f;

        /* renamed from: g */
        public final InterfaceC39660p<T, T, T> f144598g;

        /* renamed from: h */
        public T f144599h = (T) f144596j;

        /* renamed from: i */
        public boolean f144600i;

        /* renamed from: J */
        public void m161815J(long j11) {
            if (j11 >= 0) {
                if (j11 != 0) {
                    m162244E(Long.MAX_VALUE);
                }
            } else {
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144600i) {
                return;
            }
            this.f144600i = true;
            T t11 = this.f144599h;
            if (t11 == f144596j) {
                this.f144597f.onError(new NoSuchElementException());
            } else {
                this.f144597f.onNext(t11);
                this.f144597f.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144600i) {
                C33015c.m134136I(th2);
            } else {
                this.f144600i = true;
                this.f144597f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144600i) {
                return;
            }
            T t12 = this.f144599h;
            if (t12 == f144596j) {
                this.f144599h = t11;
                return;
            }
            try {
                this.f144599h = this.f144598g.mo134209j(t12, t11);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(th2);
            }
        }

        public b(AbstractC39923l<? super T> abstractC39923l, InterfaceC39660p<T, T, T> interfaceC39660p) {
            this.f144597f = abstractC39923l;
            this.f144598g = interfaceC39660p;
            m162244E(0L);
        }
    }

    public C39755f0(C39625e<T> c39625e, InterfaceC39660p<T, T, T> interfaceC39660p) {
        this.f144592a = c39625e;
        this.f144593b = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161814f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161814f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f144593b);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.setProducer(new a(bVar));
        this.f144592a.m161157H6(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
