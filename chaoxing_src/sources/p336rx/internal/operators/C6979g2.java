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
/* renamed from: rx.internal.operators.g2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6979g2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6877p<? super T, Integer, Boolean> f21408a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f21409f;

        /* renamed from: g */
        public int f21410g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f21411h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21411h = abstractC7140l2;
            this.f21409f = true;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21411h.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21411h.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (!this.f21409f) {
                this.f21411h.onNext(t9);
                return;
            }
            try {
                InterfaceC6877p<? super T, Integer, Boolean> interfaceC6877p = C6979g2.this.f21408a;
                int i9 = this.f21410g;
                this.f21410g = i9 + 1;
                if (interfaceC6877p.mo19828j(t9, Integer.valueOf(i9)).booleanValue()) {
                    m23798E(1L);
                } else {
                    this.f21409f = false;
                    this.f21411h.onNext(t9);
                }
            } catch (Throwable th) {
                C6847a.m22958g(th, this.f21411h, t9);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.g2$b */
    public static class b implements InterfaceC6877p<T, Integer, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f21413a;

        public b(InterfaceC6876o interfaceC6876o) {
            this.f21413a = interfaceC6876o;
        }

        /* renamed from: f */
        public Boolean m23381f(T t9, Integer num) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean bool = (Boolean) this.f21413a.call(t9);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Boolean mo19828j(Object obj, Integer num) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM23381f = m23381f(obj, num);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM23381f;
        }
    }

    /* renamed from: g */
    public static <T> InterfaceC6877p<T, Integer, Boolean> m23379g(InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        return new b(interfaceC6876o);
    }

    public C6979g2(InterfaceC6877p<? super T, Integer, Boolean> interfaceC6877p) {
        this.f21408a = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23380f = m23380f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23380f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23380f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
