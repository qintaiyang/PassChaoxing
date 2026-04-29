package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorThrowable;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7018o1<T, U, R> implements C6842e.b<C6842e<? extends R>, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, ? extends C6842e<? extends U>> f21678a;

    /* renamed from: b */
    public final InterfaceC6877p<? super T, ? super U, ? extends R> f21679b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.o1$a */
    public static class a implements InterfaceC6876o<T, C6842e<U>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f21680a;

        public a(InterfaceC6876o interfaceC6876o) {
            this.f21680a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<U> c6842eM23473f = m23473f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23473f;
        }

        /* renamed from: f */
        public C6842e<U> m23473f(T t9) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<U> c6842eM22650s2 = C6842e.m22650s2((Iterable) this.f21680a.call(t9));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM22650s2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o1$b */
    public static final class b<T, U, R> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<? extends R>> f21681f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends C6842e<? extends U>> f21682g;

        /* renamed from: h */
        public final InterfaceC6877p<? super T, ? super U, ? extends R> f21683h;

        /* renamed from: i */
        public boolean f21684i;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21684i) {
                return;
            }
            this.f21681f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21684i) {
                C5874c.m19755I(th);
            } else {
                this.f21684i = true;
                this.f21681f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                this.f21681f.onNext(this.f21682g.call(t9).m22821a3(new c(t9, this.f21683h)));
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th, t9));
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21681f.setProducer(interfaceC6888g);
        }

        public b(AbstractC7140l<? super C6842e<? extends R>> abstractC7140l, InterfaceC6876o<? super T, ? extends C6842e<? extends U>> interfaceC6876o, InterfaceC6877p<? super T, ? super U, ? extends R> interfaceC6877p) {
            this.f21681f = abstractC7140l;
            this.f21682g = interfaceC6876o;
            this.f21683h = interfaceC6877p;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.o1$c */
    public static final class c<T, U, R> implements InterfaceC6876o<U, R> {

        /* renamed from: a */
        public final T f21685a;

        /* renamed from: b */
        public final InterfaceC6877p<? super T, ? super U, ? extends R> f21686b;

        public c(T t9, InterfaceC6877p<? super T, ? super U, ? extends R> interfaceC6877p) {
            this.f21685a = t9;
            this.f21686b = interfaceC6877p;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public R call(U u9) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R rMo19828j = this.f21686b.mo19828j(this.f21685a, u9);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return rMo19828j;
        }
    }

    /* renamed from: g */
    public static <T, U> InterfaceC6876o<T, C6842e<U>> m23471g(InterfaceC6876o<? super T, ? extends Iterable<? extends U>> interfaceC6876o) {
        return new a(interfaceC6876o);
    }

    public C7018o1(InterfaceC6876o<? super T, ? extends C6842e<? extends U>> interfaceC6876o, InterfaceC6877p<? super T, ? super U, ? extends R> interfaceC6877p) {
        this.f21678a = interfaceC6876o;
        this.f21679b = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23472f = m23472f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23472f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23472f(AbstractC7140l<? super C6842e<? extends R>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f21678a, this.f21679b);
        abstractC7140l.m23799l(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
