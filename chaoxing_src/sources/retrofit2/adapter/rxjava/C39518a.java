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
/* renamed from: retrofit2.adapter.rxjava.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39518a<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final C39625e.a<C39533e0<T>> f143349a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.adapter.rxjava.a$a */
    public static class a<R> extends AbstractC39923l<C39533e0<R>> {

        /* renamed from: f */
        public final AbstractC39923l<? super R> f143350f;

        /* renamed from: g */
        public boolean f143351g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f143351g) {
                return;
            }
            this.f143350f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (!this.f143351g) {
                this.f143350f.onError(th2);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a Retrofit bug with the full stacktrace.");
            assertionError.initCause(th2);
            C33018f.m134223c().m134227b().m134125a(assertionError);
        }

        public a(AbstractC39923l<? super R> abstractC39923l) {
            super(abstractC39923l);
            this.f143350f = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(C39533e0<R> c39533e0) {
            if (c39533e0.m160417g()) {
                this.f143350f.onNext(c39533e0.m160413a());
                return;
            }
            this.f143351g = true;
            HttpException httpException = new HttpException(c39533e0);
            try {
                this.f143350f.onError(httpException);
            } catch (OnCompletedFailedException e11) {
                e = e11;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (OnErrorFailedException e12) {
                e = e12;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (OnErrorNotImplementedException e13) {
                e = e13;
                C33018f.m134223c().m134227b().m134125a(e);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                C33018f.m134223c().m134227b().m134125a(new CompositeException(httpException, th2));
            }
        }
    }

    public C39518a(C39625e.a<C39533e0<T>> aVar) {
        this.f143349a = aVar;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m160356f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m160356f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f143349a.call(new a(abstractC39923l));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
