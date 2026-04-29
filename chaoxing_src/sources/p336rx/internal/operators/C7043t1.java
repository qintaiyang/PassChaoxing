package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7043t1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6863b<? super T> f21849a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t1$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ AtomicLong f21850a;

        public a(AtomicLong atomicLong) {
            this.f21850a = atomicLong;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            C6946a.m23293b(this.f21850a, j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t1$b */
    public class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f21852f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21853g;

        /* renamed from: h */
        public final /* synthetic */ AtomicLong f21854h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2, AtomicLong atomicLong) {
            super(abstractC7140l);
            this.f21853g = abstractC7140l2;
            this.f21854h = atomicLong;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21852f) {
                return;
            }
            this.f21852f = true;
            this.f21853g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21852f) {
                C5874c.m19755I(th);
            } else {
                this.f21852f = true;
                this.f21853g.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21852f) {
                return;
            }
            if (this.f21854h.get() > 0) {
                this.f21853g.onNext(t9);
                this.f21854h.decrementAndGet();
                return;
            }
            InterfaceC6863b<? super T> interfaceC6863b = C7043t1.this.f21849a;
            if (interfaceC6863b != null) {
                try {
                    interfaceC6863b.call(t9);
                } catch (Throwable th) {
                    C6847a.m22958g(th, this, t9);
                }
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t1$c */
    public static final class c {

        /* renamed from: a */
        public static final C7043t1<Object> f21856a = new C7043t1<>();
    }

    public C7043t1() {
        this(null);
    }

    public C7043t1(InterfaceC6863b<? super T> interfaceC6863b) {
        this.f21849a = interfaceC6863b;
    }

    /* renamed from: g */
    public static <T> C7043t1<T> m23525g() {
        return (C7043t1<T>) c.f21856a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23526f = m23526f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23526f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23526f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AtomicLong atomicLong = new AtomicLong();
        abstractC7140l.setProducer(new a(atomicLong));
        b bVar = new b(abstractC7140l, abstractC7140l, atomicLong);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
