package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorElementAt<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final int f20985a;

    /* renamed from: b */
    public final boolean f20986b;

    /* renamed from: c */
    public final T f20987c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class InnerProducer extends AtomicBoolean implements InterfaceC6888g {
        private static final long serialVersionUID = 1;
        final InterfaceC6888g actual;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= 0 required");
            }
            if (j9 <= 0 || !compareAndSet(false, true)) {
                return;
            }
            this.actual.request(Long.MAX_VALUE);
        }

        public InnerProducer(InterfaceC6888g interfaceC6888g) {
            this.actual = interfaceC6888g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorElementAt$a */
    public class C6915a extends AbstractC7140l<T> {

        /* renamed from: f */
        public int f20988f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f20989g;

        public C6915a(AbstractC7140l abstractC7140l) {
            this.f20989g = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            int i9 = this.f20988f;
            OperatorElementAt operatorElementAt = OperatorElementAt.this;
            if (i9 <= operatorElementAt.f20985a) {
                if (operatorElementAt.f20986b) {
                    this.f20989g.onNext(operatorElementAt.f20987c);
                    this.f20989g.onCompleted();
                    return;
                }
                this.f20989g.onError(new IndexOutOfBoundsException(OperatorElementAt.this.f20985a + " is out of bounds"));
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f20989g.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            int i9 = this.f20988f;
            this.f20988f = i9 + 1;
            if (i9 == OperatorElementAt.this.f20985a) {
                this.f20989g.onNext(t9);
                this.f20989g.onCompleted();
                unsubscribe();
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f20989g.setProducer(new InnerProducer(interfaceC6888g));
        }
    }

    public OperatorElementAt(int i9) {
        this(i9, null, false);
    }

    public OperatorElementAt(int i9, T t9) {
        this(i9, t9, true);
    }

    public OperatorElementAt(int i9, T t9, boolean z9) {
        if (i9 >= 0) {
            this.f20985a = i9;
            this.f20987c = t9;
            this.f20986b = z9;
        } else {
            throw new IndexOutOfBoundsException(i9 + " is out of bounds");
        }
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23203f = m23203f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23203f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23203f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C6915a c6915a = new C6915a(abstractC7140l);
        abstractC7140l.m23799l(c6915a);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c6915a;
    }
}
