package retrofit2.adapter.rxjava;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33018f;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.exceptions.OnCompletedFailedException;
import p933rx.exceptions.OnErrorFailedException;
import p933rx.exceptions.OnErrorNotImplementedException;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: retrofit2.adapter.rxjava.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39522e<T> implements C39625e.a<C39521d<T>> {

    /* renamed from: a */
    public final C39625e.a<C39533e0<T>> f143358a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.adapter.rxjava.e$a */
    public static class a<R> extends AbstractC39923l<C39533e0<R>> {

        /* renamed from: f */
        public final AbstractC39923l<? super C39521d<R>> f143359f;

        @Override // p933rx.InterfaceC39631f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(C39533e0<R> c39533e0) {
            this.f143359f.onNext(C39521d.m160361e(c39533e0));
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f143359f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            try {
                this.f143359f.onNext(C39521d.m160360b(th2));
                this.f143359f.onCompleted();
            } catch (Throwable th3) {
                try {
                    this.f143359f.onError(th3);
                } catch (OnCompletedFailedException e11) {
                    e = e11;
                    C33018f.m134223c().m134227b().m134125a(e);
                } catch (OnErrorFailedException e12) {
                    e = e12;
                    C33018f.m134223c().m134227b().m134125a(e);
                } catch (OnErrorNotImplementedException e13) {
                    e = e13;
                    C33018f.m134223c().m134227b().m134125a(e);
                } catch (Throwable th4) {
                    C39630a.m161402e(th4);
                    C33018f.m134223c().m134227b().m134125a(new CompositeException(th3, th4));
                }
            }
        }

        public a(AbstractC39923l<? super C39521d<R>> abstractC39923l) {
            super(abstractC39923l);
            this.f143359f = abstractC39923l;
        }
    }

    public C39522e(C39625e.a<C39533e0<T>> aVar) {
        this.f143358a = aVar;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m160365f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m160365f(AbstractC39923l<? super C39521d<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f143358a.call(new a(abstractC39923l));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
