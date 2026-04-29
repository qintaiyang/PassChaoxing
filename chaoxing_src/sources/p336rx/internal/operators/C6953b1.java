package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.operators.C6958c1;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6953b1<T, U> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, ? extends C6842e<U>> f21197a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b1$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final C6958c1.b<T> f21198f;

        /* renamed from: g */
        public final AbstractC7140l<?> f21199g;

        /* renamed from: h */
        public final /* synthetic */ C5820g f21200h;

        /* renamed from: i */
        public final /* synthetic */ C7166d f21201i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.b1$a$a, reason: collision with other inner class name */
        public class C8004a extends AbstractC7140l<U> {

            /* renamed from: f */
            public final /* synthetic */ int f21203f;

            public C8004a(int i9) {
                this.f21203f = i9;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                a aVar = a.this;
                aVar.f21198f.m23323b(this.f21203f, aVar.f21200h, aVar.f21199g);
                unsubscribe();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                a.this.f21199g.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(U u9) {
                onCompleted();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, C5820g c5820g, C7166d c7166d) {
            super(abstractC7140l);
            this.f21200h = c5820g;
            this.f21201i = c7166d;
            this.f21198f = new C6958c1.b<>();
            this.f21199g = this;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21198f.m23324c(this.f21200h, this);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21200h.onError(th);
            unsubscribe();
            this.f21198f.m23322a();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                C6842e<U> c6842eCall = C6953b1.this.f21197a.call(t9);
                C8004a c8004a = new C8004a(this.f21198f.m23325d(t9));
                this.f21201i.m23963b(c8004a);
                c6842eCall.m22711H6(c8004a);
            } catch (Throwable th) {
                C6847a.m22957f(th, this);
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    public C6953b1(InterfaceC6876o<? super T, ? extends C6842e<U>> interfaceC6876o) {
        this.f21197a = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23311f = m23311f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23311f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23311f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C5820g c5820g = new C5820g(abstractC7140l);
        C7166d c7166d = new C7166d();
        abstractC7140l.m23799l(c7166d);
        a aVar = new a(abstractC7140l, c5820g, c7166d);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
