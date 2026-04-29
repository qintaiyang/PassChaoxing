package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.NoSuchElementException;
import p933rx.AbstractC39922k;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.C39673i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39770i0<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39625e<T> f144692a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i0$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public boolean f144693f;

        /* renamed from: g */
        public boolean f144694g;

        /* renamed from: h */
        public T f144695h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC39922k f144696i;

        public a(AbstractC39922k abstractC39922k) {
            this.f144696i = abstractC39922k;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144693f) {
                return;
            }
            if (this.f144694g) {
                this.f144696i.mo135905g(this.f144695h);
            } else {
                this.f144696i.onError(new NoSuchElementException("Observable emitted no items"));
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144696i.onError(th2);
            unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (!this.f144694g) {
                this.f144694g = true;
                this.f144695h = t11;
            } else {
                this.f144693f = true;
                this.f144696i.onError(new IllegalArgumentException("Observable emitted too many elements"));
                unsubscribe();
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(2L);
        }
    }

    /* renamed from: g */
    public static <T> C39770i0<T> m161849g(C39625e<T> c39625e) {
        return new C39770i0<>(c39625e);
    }

    public C39770i0(C39625e<T> c39625e) {
        this.f144692a = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161850f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161850f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k);
        abstractC39922k.m162242f(aVar);
        this.f144692a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
