package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorElementAt<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final int f144209a;

    /* renamed from: b */
    public final boolean f144210b;

    /* renamed from: c */
    public final T f144211c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class InnerProducer extends AtomicBoolean implements InterfaceC39671g {
        private static final long serialVersionUID = 1;
        final InterfaceC39671g actual;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= 0 required");
            }
            if (j11 <= 0 || !compareAndSet(false, true)) {
                return;
            }
            this.actual.request(Long.MAX_VALUE);
        }

        public InnerProducer(InterfaceC39671g interfaceC39671g) {
            this.actual = interfaceC39671g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorElementAt$a */
    public class C39698a extends AbstractC39923l<T> {

        /* renamed from: f */
        public int f144212f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f144213g;

        public C39698a(AbstractC39923l abstractC39923l) {
            this.f144213g = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            int i11 = this.f144212f;
            OperatorElementAt operatorElementAt = OperatorElementAt.this;
            if (i11 <= operatorElementAt.f144209a) {
                if (operatorElementAt.f144210b) {
                    this.f144213g.onNext(operatorElementAt.f144211c);
                    this.f144213g.onCompleted();
                    return;
                }
                this.f144213g.onError(new IndexOutOfBoundsException(OperatorElementAt.this.f144209a + " is out of bounds"));
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144213g.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            int i11 = this.f144212f;
            this.f144212f = i11 + 1;
            if (i11 == OperatorElementAt.this.f144209a) {
                this.f144213g.onNext(t11);
                this.f144213g.onCompleted();
                unsubscribe();
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144213g.setProducer(new InnerProducer(interfaceC39671g));
        }
    }

    public OperatorElementAt(int i11) {
        this(i11, null, false);
    }

    public OperatorElementAt(int i11, T t11) {
        this(i11, t11, true);
    }

    public OperatorElementAt(int i11, T t11, boolean z11) {
        if (i11 >= 0) {
            this.f144209a = i11;
            this.f144211c = t11;
            this.f144210b = z11;
        } else {
            throw new IndexOutOfBoundsException(i11 + " is out of bounds");
        }
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161649f = m161649f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161649f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161649f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39698a c39698a = new C39698a(abstractC39923l);
        abstractC39923l.m162245l(c39698a);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c39698a;
    }
}
