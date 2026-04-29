package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.NoSuchElementException;
import p933rx.AbstractC39922k;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.C39673i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39783k3<T> implements C39673i.t<T> {

    /* renamed from: a */
    public final C39625e.a<T> f144774a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k3$a */
    public static final class a<T> extends AbstractC39923l<T> {

        /* renamed from: i */
        public static final int f144775i = 0;

        /* renamed from: j */
        public static final int f144776j = 1;

        /* renamed from: k */
        public static final int f144777k = 2;

        /* renamed from: f */
        public final AbstractC39922k<? super T> f144778f;

        /* renamed from: g */
        public T f144779g;

        /* renamed from: h */
        public int f144780h;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            int i11 = this.f144780h;
            if (i11 == 0) {
                this.f144778f.onError(new NoSuchElementException());
            } else if (i11 == 1) {
                this.f144780h = 2;
                T t11 = this.f144779g;
                this.f144779g = null;
                this.f144778f.mo135905g(t11);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144780h == 2) {
                C33015c.m134136I(th2);
            } else {
                this.f144779g = null;
                this.f144778f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            int i11 = this.f144780h;
            if (i11 == 0) {
                this.f144780h = 1;
                this.f144779g = t11;
            } else if (i11 == 1) {
                this.f144780h = 2;
                this.f144778f.onError(new IndexOutOfBoundsException("The upstream produced more than one value"));
            }
        }

        public a(AbstractC39922k<? super T> abstractC39922k) {
            this.f144778f = abstractC39922k;
        }
    }

    public C39783k3(C39625e.a<T> aVar) {
        this.f144774a = aVar;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161884f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161884f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39922k);
        abstractC39922k.m162242f(aVar);
        this.f144774a.call(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
