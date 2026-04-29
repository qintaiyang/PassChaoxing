package retrofit2.adapter.rxjava;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5877f;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;
import p336rx.exceptions.OnCompletedFailedException;
import p336rx.exceptions.OnErrorFailedException;
import p336rx.exceptions.OnErrorNotImplementedException;
import retrofit2.C6807e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: retrofit2.adapter.rxjava.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6792a<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e.a<C6807e0<T>> f20363a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.adapter.rxjava.a$a */
    public static class a<R> extends AbstractC7140l<C6807e0<R>> {

        /* renamed from: f */
        public final AbstractC7140l<? super R> f20364f;

        /* renamed from: g */
        public boolean f20365g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f20365g) {
                return;
            }
            this.f20364f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (!this.f20365g) {
                this.f20364f.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a Retrofit bug with the full stacktrace.");
            assertionError.initCause(th);
            C5877f.m19842c().m19846b().m19744a(assertionError);
        }

        public a(AbstractC7140l<? super R> abstractC7140l) {
            super(abstractC7140l);
            this.f20364f = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(C6807e0<R> c6807e0) {
            if (c6807e0.m22286g()) {
                this.f20364f.onNext(c6807e0.m22282a());
                return;
            }
            this.f20365g = true;
            HttpException httpException = new HttpException(c6807e0);
            try {
                this.f20364f.onError(httpException);
            } catch (OnCompletedFailedException e10) {
                e = e10;
                C5877f.m19842c().m19846b().m19744a(e);
            } catch (OnErrorFailedException e11) {
                e = e11;
                C5877f.m19842c().m19846b().m19744a(e);
            } catch (OnErrorNotImplementedException e12) {
                e = e12;
                C5877f.m19842c().m19846b().m19744a(e);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                C5877f.m19842c().m19846b().m19744a(new CompositeException(httpException, th));
            }
        }
    }

    public C6792a(C6842e.a<C6807e0<T>> aVar) {
        this.f20363a = aVar;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m22222f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m22222f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f20363a.call(new a(abstractC7140l));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
