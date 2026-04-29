package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7024p2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6877p<? super T, ? super Integer, Boolean> f21718a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.p2$a */
    public class a implements InterfaceC6877p<T, Integer, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f21719a;

        public a(InterfaceC6876o interfaceC6876o) {
            this.f21719a = interfaceC6876o;
        }

        /* renamed from: f */
        public Boolean m23485f(T t9, Integer num) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean bool = (Boolean) this.f21719a.call(t9);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Boolean mo19828j(Object obj, Integer num) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM23485f = m23485f(obj, num);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM23485f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p2$b */
    public class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public int f21720f;

        /* renamed from: g */
        public boolean f21721g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f21722h;

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                InterfaceC6877p<? super T, ? super Integer, Boolean> interfaceC6877p = C7024p2.this.f21718a;
                int i9 = this.f21720f;
                this.f21720f = i9 + 1;
                if (interfaceC6877p.mo19828j(t9, Integer.valueOf(i9)).booleanValue()) {
                    this.f21722h.onNext(t9);
                    return;
                }
                this.f21721g = true;
                this.f21722h.onCompleted();
                unsubscribe();
            } catch (Throwable th) {
                this.f21721g = true;
                C6847a.m22958g(th, this.f21722h, t9);
                unsubscribe();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC7140l abstractC7140l, boolean z9, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l, z9);
            this.f21722h = abstractC7140l2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21721g) {
                return;
            }
            this.f21722h.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21721g) {
                return;
            }
            this.f21722h.onError(th);
        }
    }

    public C7024p2(InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        this(new a(interfaceC6876o));
    }

    public C7024p2(InterfaceC6877p<? super T, ? super Integer, Boolean> interfaceC6877p) {
        this.f21718a = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23484f = m23484f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23484f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23484f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, false, abstractC7140l);
        abstractC7140l.m23799l(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
