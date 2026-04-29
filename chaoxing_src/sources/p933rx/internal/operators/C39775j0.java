package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39775j0<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final long f144728a;

    /* renamed from: b */
    public final TimeUnit f144729b;

    /* renamed from: c */
    public final AbstractC39672h f144730c;

    /* renamed from: d */
    public final C39625e<T> f144731d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.j0$a */
    public static final class a<T> extends AbstractC39923l<T> implements InterfaceC39645a {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144732f;

        /* renamed from: g */
        public volatile boolean f144733g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                this.f144732f.onCompleted();
            } finally {
                unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            try {
                this.f144732f.onError(th2);
            } finally {
                unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144733g) {
                this.f144732f.onNext(t11);
            }
        }

        public a(AbstractC39923l<? super T> abstractC39923l) {
            this.f144732f = abstractC39923l;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f144733g = true;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39775j0(C39625e<T> c39625e, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144731d = c39625e;
        this.f144728a = j11;
        this.f144729b = timeUnit;
        this.f144730c = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161871f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161871f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f144730c.mo135074a();
        a aVar = new a(abstractC39923l);
        aVar.m162245l(aVarMo135074a);
        abstractC39923l.m162245l(aVar);
        aVarMo135074a.schedule(aVar, this.f144728a, this.f144729b);
        this.f144731d.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
