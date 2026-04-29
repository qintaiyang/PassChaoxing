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
/* renamed from: retrofit2.adapter.rxjava.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6796e<T> implements C6842e.a<C6795d<T>> {

    /* renamed from: a */
    public final C6842e.a<C6807e0<T>> f20372a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.adapter.rxjava.e$a */
    public static class a<R> extends AbstractC7140l<C6807e0<R>> {

        /* renamed from: f */
        public final AbstractC7140l<? super C6795d<R>> f20373f;

        @Override // p336rx.InterfaceC6848f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(C6807e0<R> c6807e0) {
            this.f20373f.onNext(C6795d.m22227e(c6807e0));
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f20373f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            try {
                this.f20373f.onNext(C6795d.m22226b(th));
                this.f20373f.onCompleted();
            } catch (Throwable th2) {
                try {
                    this.f20373f.onError(th2);
                } catch (OnCompletedFailedException e10) {
                    e = e10;
                    C5877f.m19842c().m19846b().m19744a(e);
                } catch (OnErrorFailedException e11) {
                    e = e11;
                    C5877f.m19842c().m19846b().m19744a(e);
                } catch (OnErrorNotImplementedException e12) {
                    e = e12;
                    C5877f.m19842c().m19846b().m19744a(e);
                } catch (Throwable th3) {
                    C6847a.m22956e(th3);
                    C5877f.m19842c().m19846b().m19744a(new CompositeException(th2, th3));
                }
            }
        }

        public a(AbstractC7140l<? super C6795d<R>> abstractC7140l) {
            super(abstractC7140l);
            this.f20373f = abstractC7140l;
        }
    }

    public C6796e(C6842e.a<C6807e0<T>> aVar) {
        this.f20372a = aVar;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m22231f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m22231f(AbstractC7140l<? super C6795d<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f20372a.call(new a(abstractC7140l));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
