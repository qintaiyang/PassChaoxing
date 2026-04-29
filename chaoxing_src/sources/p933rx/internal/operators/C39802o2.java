package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.o2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39802o2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, Boolean> f144911a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o2$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ b f144912a;

        public a(b bVar) {
            this.f144912a = bVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144912a.m161921J(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o2$b */
    public final class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144914f;

        /* renamed from: g */
        public boolean f144915g;

        public b(AbstractC39923l<? super T> abstractC39923l) {
            this.f144914f = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144915g) {
                return;
            }
            this.f144914f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144915g) {
                return;
            }
            this.f144914f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144914f.onNext(t11);
            try {
                if (C39802o2.this.f144911a.call(t11).booleanValue()) {
                    this.f144915g = true;
                    this.f144914f.onCompleted();
                    unsubscribe();
                }
            } catch (Throwable th2) {
                this.f144915g = true;
                C39630a.m161404g(th2, this.f144914f, t11);
                unsubscribe();
            }
        }

        /* renamed from: J */
        public void m161921J(long j11) {
            m162244E(j11);
        }
    }

    public C39802o2(InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        this.f144911a = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161920f = m161920f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161920f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161920f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.setProducer(new a(bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
